package com.pari.ai;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override

    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/**")
                .allowedOrigins("*")
//                        "http://localhost:5173",
//
//                        "https://pari-ai-sand.vercel.app",
//                        "https://pari-f6h2xhqjz-masoom-paris-projects.vercel.app"
//                )
//                .allowedOriginPatterns("https://*.vercel.app")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*");
//                .allowCredentials(true);
    }
}
