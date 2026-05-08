package com.my.filehashservice.constant;

/**
 * MQ常量类
 */
public class MqConstant {
    
    /**
     * 文件SHA-256计算的Topic
     */
    public static final String FILE_HASH_TOPIC = "FILE_HASH_CALCULATION_TOPIC";
    
    /**
     * 文件SHA-256计算的Tag
     */
    public static final String FILE_HASH_TAG = "SHA256_CALCULATION";
    
    /**
     * 消费者组
     */
    public static final String CONSUMER_GROUP = "file-hash-consumer-group";
    
    /**
     * 生产者组
     */
    public static final String PRODUCER_GROUP = "file-hash-producer-group";
}
