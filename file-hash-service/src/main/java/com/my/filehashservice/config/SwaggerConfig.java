package com.my.filehashservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI配置类
 */
@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("File Hash Service API")
                        .description("文件SHA-256哈希计算微服务API文档")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("File Hash Team")
                                .email("support@filehash.com")));
    }
}
