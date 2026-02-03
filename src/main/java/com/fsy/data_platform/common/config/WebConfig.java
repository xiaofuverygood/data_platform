package com.fsy.data_platform.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @Description Web 配置类
 * @Author fsy
 * @Date 2024/1/9 15:18
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

      @Override
      public void addCorsMappings(CorsRegistry registry) {
            registry.addMapping("/**")
                    .allowedOriginPatterns("*")
                    .allowedMethods("GET", "HEAD", "POST", "PUT", "DELETE", "OPTIONS")
                    .allowedHeaders("*")
                    // .allowedHeaders("Origin", "X-Requested-With", "Content-Type", "Accept")
                    .allowCredentials(true)
                    .maxAge(3600);
      }
}
