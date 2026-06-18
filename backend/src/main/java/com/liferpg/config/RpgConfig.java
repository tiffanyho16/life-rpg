package com.liferpg.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "life-rpg")
@Getter
@Setter
public class RpgConfig implements WebMvcConfigurer {

    private String dataDir = "../data";
    private double xpCurveBase = 100;
    private double xpCurveMultiplier = 1.6;
    private int dailyQuestCount = 3;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
