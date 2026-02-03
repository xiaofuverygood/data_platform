package com.fsy.data_platform.modules.forewarning.pojo.result;

import lombok.Data;

import java.util.List;

@Data
public class ResponseResult<T> {

      /** 状态码 */
      private Integer code;

      /** 返回信息 */
      private String msg;

      /** 总数 */
      private Integer count;

      /** 数据 */
      private List<T> data;
}
