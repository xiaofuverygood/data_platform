package com.fsy.data_platform.modules.forewarning.config;

import com.fsy.data_platform.common.config.ProtocolConfig;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.Map;

/**
 * @Description 预警平台系统配置
 * @Author fsy
 * @Date 2024/10/17 14:37
 */
@Getter
@Setter
@Configuration("forewarning-server")
@ConfigurationProperties(prefix = "tripartite.forewarning")
public class ServerConfig extends ProtocolConfig {

      @Value("${tripartite.forewarning.ip}")
      private String ip;

      @Value("${tripartite.forewarning.port}")
      private String port;

      @Value("${file-path}")
      private String filePath;

      private Map<String, String> url;

      @PostConstruct
      public void init() {
            url.forEach((key, value) -> url.put(key, getProtocol() + ip + ":" + port + value));
      }
}
