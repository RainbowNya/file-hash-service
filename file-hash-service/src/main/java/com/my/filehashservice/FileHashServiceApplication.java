package com.my.filehashservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.my.filehashservice")
public class FileHashServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileHashServiceApplication.class, args);
        System.out.println("========================================");
        System.out.println("File Hash Service 启动成功!");
        System.out.println("访问地址: http://localhost:8080/api/file-hash/health");
        System.out.println("Swagger文档: http://localhost:8080/swagger-ui.html");
        System.out.println("========================================");
    }

}
