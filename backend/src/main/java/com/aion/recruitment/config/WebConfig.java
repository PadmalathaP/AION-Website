package com.aion.recruitment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
 private final String[] allowedOrigins;
 public WebConfig(@Value("${aion.cors.allowed-origins:http://localhost:5173}") String origins){this.allowedOrigins=origins.split(",");}
 @Override public void addCorsMappings(CorsRegistry registry){registry.addMapping("/api/**").allowedOrigins(allowedOrigins).allowedMethods("GET","POST","PUT","OPTIONS").allowedHeaders("*");}
}
