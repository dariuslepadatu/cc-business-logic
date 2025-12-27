package com.example.ccbusinesslogic.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CC Business Logic API")
                        .version("1.0.0")
                        .description("Task management (Producer) - Postgres + Kafka"));
    }
}
