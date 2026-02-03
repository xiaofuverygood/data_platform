package com.fsy.data_platform.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @Description 协议配置类
 * @Author fsy
 * @Date 2024/10/17 17:51
 */

@Getter
@Setter
@Configuration
public class ProtocolConfig {
      @Value("${protocol.http}")
      private String protocol;
}
