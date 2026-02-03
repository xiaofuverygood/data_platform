package com.fsy.data_platform.common.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestTemplate;
import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;

import java.nio.charset.StandardCharsets;

/**
 * @Description 系统配置类
 * @Author fsy
 * @Date 2023/12/22 13:51
 */
@Configuration
@EnableCaching
@EnableScheduling
@EnableSwagger2WebMvc
@EnableAspectJAutoProxy(exposeProxy = true)
public class ApplicationContextConfig {

    @Bean
    public RestTemplate getRestTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getMessageConverters().add(0, new StringHttpMessageConverter(StandardCharsets.UTF_8));

        return restTemplate;
    }
}
