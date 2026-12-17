package com.barberia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI barberiaOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Barbería SaaS API")
                        .version("v1")
                        .description("API para la gestión pública y administrativa de servicios, barberos, horarios y citas.")
                        .contact(new Contact().name("Barbería SaaS")));
    }
}
