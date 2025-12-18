package com.humanorai.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI appOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Human or AI Detection API")
                        .description("Metin sınıflandırma sistemi - İnsan vs AI Tespiti")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Project Team")
                                .email("yunus@gmail.com")
                                .url("https://yunus.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}