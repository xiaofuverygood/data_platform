package com.fsy.data_platform.modules.batteryroom.pojo.result;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseResult<T> {

      /** 状态码 */
      private Integer code;

      /** 数据 */
      private Page<T> data;

      /** 返回信息 */
      private String msg;

      @Data
      @JsonIgnoreProperties(ignoreUnknown = true)
      public static class Page<T> {
            private List<T> list;
      }
}
