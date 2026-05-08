package com.my.filehashservice.service.impl;

import com.my.filehashservice.constant.MqConstant;
import com.my.filehashservice.dto.FileHashMessage;
import com.my.filehashservice.service.SysFileInfoService;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 系统文件信息服务实现类
 */
@Slf4j
@Service
public class SysFileInfoServiceImpl implements SysFileInfoService {
    
    @Autowired
    private RocketMQTemplate rocketMQTemplate;
    
    @Override
    public String triggerFileHashCalculation(String filePath) {
        log.info("触发异步计算文件SHA-256: {}", filePath);
        
        // 创建消息对象
        FileHashMessage message = new FileHashMessage();
        message.setFilePath(filePath);
        message.setFileId(generateFileId(filePath));
        message.setRequestId(generateRequestId());
        message.setAlgorithm("SHA-256");
        
        // 发送MQ消息
        String destination = MqConstant.FILE_HASH_TOPIC + ":" + MqConstant.FILE_HASH_TAG;
        rocketMQTemplate.convertAndSend(destination, message);
        
        log.info("消息已发送到MQ: Topic={}, Tag={}, FileId={}", 
                MqConstant.FILE_HASH_TOPIC, MqConstant.FILE_HASH_TAG, message.getFileId());
        
        return "计算任务已提交，FileId: " + message.getFileId();
    }
    
    @Override
    public void triggerAsyncCalculation(String filePath) {
        triggerFileHashCalculation(filePath);
    }
    
    /**
     * 生成文件ID
     */
    private String generateFileId(String filePath) {
        return filePath.hashCode() + "_" + System.currentTimeMillis();
    }
    
    /**
     * 生成请求ID
     */
    private String generateRequestId() {
        return "REQ_" + System.currentTimeMillis() + "_" + Math.random();
    }
}
