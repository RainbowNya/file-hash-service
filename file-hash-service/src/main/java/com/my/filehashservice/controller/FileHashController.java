package com.my.filehashservice.controller;

import com.my.filehashservice.service.SysFileInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 文件哈希计算REST API控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/file-hash")
public class FileHashController {
    
    @Autowired
    private SysFileInfoService sysFileInfoService;
    
    /**
     * 触发文件SHA-256计算
     * @param filePath 文件路径
     * @return 计算结果
     */
    @PostMapping("/calculate")
    public Map<String, Object> calculateFileHash(@RequestParam String filePath) {
        log.info("收到文件Hash计算请求: {}", filePath);
        
        Map<String, Object> result = new HashMap<>();
        try {
            String response = sysFileInfoService.triggerFileHashCalculation(filePath);
            result.put("success", true);
            result.put("message", response);
            result.put("filePath", filePath);
        } catch (Exception e) {
            log.error("文件Hash计算请求失败: {}", filePath, e);
            result.put("success", false);
            result.put("message", "计算失败: " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 触发异步计算
     * @param filePath 文件路径
     * @return 触发结果
     */
    @PostMapping("/async-calculate")
    public Map<String, Object> asyncCalculate(@RequestParam String filePath) {
        log.info("收到异步Hash计算请求: {}", filePath);
        
        Map<String, Object> result = new HashMap<>();
        try {
            sysFileInfoService.triggerAsyncCalculation(filePath);
            result.put("success", true);
            result.put("message", "异步计算任务已提交");
            result.put("filePath", filePath);
        } catch (Exception e) {
            log.error("异步Hash计算请求失败: {}", filePath, e);
            result.put("success", false);
            result.put("message", "异步计算失败: " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 健康检查
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("service", "file-hash-service");
        return result;
    }
}
