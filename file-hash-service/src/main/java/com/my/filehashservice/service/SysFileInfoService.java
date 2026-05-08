package com.my.filehashservice.service;

/**
 * 系统文件信息服务接口
 */
public interface SysFileInfoService {
    
    /**
     * 触发文件SHA-256异步计算
     * @param filePath 文件路径
     * @return 响应信息
     */
    String triggerFileHashCalculation(String filePath);
    
    /**
     * 触发异步计算
     * @param filePath 文件路径
     */
    void triggerAsyncCalculation(String filePath);
}
