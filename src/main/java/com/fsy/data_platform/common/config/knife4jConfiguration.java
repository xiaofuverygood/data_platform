package com.fsy.data_platform.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

/**
 * @Description 接口文档配置类
 * @Author fsy
 * @Date 2024/11/22 10:51
 */

@Configuration
public class knife4jConfiguration {

      @Bean
      public Docket forewarningGroup() {
            return docket("预警平台", "com.fsy.data_platform.modules.forewarning");
      }

      @Bean
      public Docket monitoringGroup() {
            return docket("光通道平台", "com.fsy.data_platform.modules.channel");
      }

      @Bean
      public Docket batteryGroup() {
            return docket("蓄电池充放电平台", "com.fsy.data_platform.modules.battery");
      }

      /**
       * 创建 docket 实例
       * @param groupName 分组名称
       * @param basePackages 包路径
       * @return docket实例
       */
      private Docket docket(String groupName, String basePackages) {
            return new Docket(DocumentationType.SWAGGER_2)
                    .groupName(groupName)
                    .apiInfo(apiInfo(groupName, "描述" + groupName + "的 API 文档"))
                    .select()
                    .apis(RequestHandlerSelectors.basePackage(basePackages))
                    .paths(PathSelectors.any())
                    .build();
      }

      private ApiInfo apiInfo(String title, String description) {
            return new ApiInfoBuilder()
                    .title(title)
                    .description(description)
                    .termsOfServiceUrl("http://localhost:8080/doc.html")
                    .contact(new Contact("fsy", "", ""))
                    .version("1.0")
                    .build();
      }
}
