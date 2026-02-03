package com.fsy.data_platform.common.utils;

import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

/**
 * @Description 构建请求参数工具类
 * @Author fsy
 * @Date 2024/10/28 10:22
 */
public class HttpUtil {


      /**
       * 构建url请求参数
       * @param url 请求路径
       * @param queryParams 请求参数
       * @return url
       */
      public static String buildUrl(String url, Map<String, String> queryParams) {
            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url);
            queryParams.forEach(builder::queryParam);

            return builder.build().toUriString();
      }
}

