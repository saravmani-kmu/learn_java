package com.student.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI studentOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Student API")
                .description("Simple REST API for Student Management - Student Project")
                .version("1.0.0")
                .contact(new Contact()
                    .name("Student Developer")
                    .email("student@example.com")));
    }
}
