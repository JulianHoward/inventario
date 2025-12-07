package com.example.inventario.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // Aplica a todos los endpoints
                .allowedOrigins("*")  // Permite todos los orígenes
                .allowedMethods("*")  // Permite todos los métodos
                .allowedHeaders("*")
                .allowCredentials(false)
                .maxAge(3600);
    }
}