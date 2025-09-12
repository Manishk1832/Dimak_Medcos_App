package com.dimandigital.pharmacy.Dimank.Medicos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI pharmacyOpenApi(){
        return new OpenAPI().info(
                new Info()
                        .title("pharmacy Api")
                        .description("APIs for managing medicines, batches, stock, and reports")
                        .version("v1.0")
                        .contact(new Contact()
                                .name("Diman Digital")
                                .email("support@dimandigital.com")
                                .url("https://dimandigital.com"))
                        .license(new License().name("Apache 2.0")));

    }

}
