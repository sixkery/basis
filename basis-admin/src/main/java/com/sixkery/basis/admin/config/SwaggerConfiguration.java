package com.sixkery.basis.admin.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * API 文档配置
 *
 * @author sixkery
 * @date 2020/4/14
 */
@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("xxx后台管理系统")
                        .description("nine-admin")
                        .version("1.0")
                        .contact(new Contact()
                                .name("sixkery")
                                .url("http://sixkery.top")
                                .email("sixkery@163.com")));
    }
}
