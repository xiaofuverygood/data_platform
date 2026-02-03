package com.fsy.data_platform.modules.channel.pojo.result;

import lombok.Data;

import java.util.List;

@Data
public class ResponseResult<T> {
      /** 返回信息 */
      private String msg;

      /** 状态码 */
      private Integer code;

      /** 数据 */
      private List<T> data;
}
