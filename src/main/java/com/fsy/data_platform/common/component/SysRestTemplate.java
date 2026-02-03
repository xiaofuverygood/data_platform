package com.fsy.data_platform.common.component;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * @Description 封装 RestTemplate 请求
 * @Author fsy
 * @Date 2023/12/22 15:50
 */

@Component
@RequiredArgsConstructor
public class SysRestTemplate {

      private final RestTemplate restTemplate;

      /**
       * 自定义Get请求
       * @param url 请求路径
       * @return 返回值
       */
      public String getRequest(String url) {
            ResponseEntity<String> responseEntity = restTemplate.getForEntity(
                    url,
                    String.class
            );

            return responseEntity.getBody();
      }

      /**
       * 自定Post请求
       * @param url 请求路径
       * @param requestEntity 构造请求
       * @return
       */
      public String postRequest(String url, HttpEntity<?> requestEntity) {
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            return responseEntity.getBody();
      }
}
