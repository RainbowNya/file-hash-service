package com.my.filehashservice.listener;

import com.my.filehashservice.constant.MqConstant;
import com.my.filehashservice.dto.FileHashMessage;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * RocketMQ消费者监听器
 * 处理文件SHA-256计算
 */
@Slf4j
@Component
@RocketMQMessageListener(
    topic = MqConstant.FILE_HASH_TOPIC,
    consumerGroup = MqConstant.CONSUMER_GROUP,
    selectorExpression = MqConstant.FILE_HASH_TAG
)
public class FileHashCalculationConsumer implements RocketMQListener<FileHashMessage> {
    
    @Override
    public void onMessage(FileHashMessage message) {
        log.info("收到文件SHA-256计算消息: FileId={}, FilePath={}", 
                message.getFileId(), message.getFilePath());
        
        try {
            // 执行SHA-256计算
            String hashValue = calculateSHA256(message.getFilePath());
            
            log.info("SHA-256计算完成: FileId={}, Hash={}", message.getFileId(), hashValue);
            
            // TODO: 这里可以添加保存Hash值到数据库或其他业务逻辑
            saveHashResult(message, hashValue);
            
        } catch (Exception e) {
            log.error("SHA-256计算失败: FileId={}, FilePath={}", 
                    message.getFileId(), message.getFilePath(), e);
            // 根据业务需求决定是否重试
            throw new RuntimeException("SHA-256计算失败", e);
        }
    }
    
    /**
     * 保存Hash计算结果
     */
    private void saveHashResult(FileHashMessage message, String hashValue) {
        log.info("保存Hash结果: FileId={}, Hash={}, Algorithm={}", 
                message.getFileId(), hashValue, message.getAlgorithm());
        // 这里可以调用数据库服务保存结果
    }
    
    /**
     * 计算文件SHA-256值（核心计算逻辑）
     */
    private String calculateSHA256(String filePath) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            File file = new File(filePath);
            
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] buffer = new byte[8192];
                int bytesRead;
                
                while ((bytesRead = fis.read(buffer)) != -1) {
                    digest.update(buffer, 0, bytesRead);
                }
            }
            
            byte[] hashBytes = digest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
            
        } catch (IOException e) {
            log.error("读取文件失败: {}", filePath, e);
            throw new RuntimeException("文件读取失败", e);
        } catch (NoSuchAlgorithmException e) {
            log.error("SHA-256算法不可用", e);
            throw new RuntimeException("哈希算法不可用", e);
        }
    }
}
