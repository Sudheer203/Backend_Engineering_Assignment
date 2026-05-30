package com.sudheer.booking_system.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Booking APIs", description = "Booking operations")
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI bookingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Booking System API")
                        .version("1.0")
                        .description("Clean Spring Boot Booking System"));
    }
}