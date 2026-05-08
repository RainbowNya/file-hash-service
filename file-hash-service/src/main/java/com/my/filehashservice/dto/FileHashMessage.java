package com.my.filehashservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 文件SHA-256计算消息DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileHashMessage implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 文件路径
     */
    private String filePath;
    
    /**
     * 文件URL
     */
    private String fileUrl;
    
    /**
     * 文件ID
     */
    private String fileId;
    
    /**
     * 请求ID，用于追踪
     */
    private String requestId;
    
    /**
     * 计算算法
     */
    private String algorithm;
}
