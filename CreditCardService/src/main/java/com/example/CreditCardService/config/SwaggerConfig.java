package com.example.CreditCardService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI creditCardOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Credit Card Management API")
                        .version("v1")
                        .description("REST API to manage credit cards and transactions"));
    }
}
