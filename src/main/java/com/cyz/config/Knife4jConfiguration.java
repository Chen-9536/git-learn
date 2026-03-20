package com.cyz.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfiguration {
    // 1. 全局文档信息配置 (标题、版本等)
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("我的系统 API 文档")
                        .version("1.0.0")
                        .description("基于 Spring Boot 3 + Knife4j 4.x")
                        .contact(new Contact().name("陈吟知").email("yao3037728760@gmail.com")));
    }
    // 2. 接口分组配置 (对应旧版 Docket 的 groupName)
    // 这样在页面上可以看到下拉菜单选择不同模块
    @Bean
    public GroupedOpenApi userApi() {
        return GroupedOpenApi.builder()
                .group("用户端模块")
                .packagesToScan("com.cyz.controller")
                .build();
    }
}
