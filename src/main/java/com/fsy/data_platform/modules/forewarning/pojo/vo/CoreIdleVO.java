package com.fsy.data_platform.modules.forewarning.pojo.vo;

import lombok.Data;

/**
 * @Description 空余纤芯视图
 * @Author fsy
 * @Date 2025/1/8 16:01
 */

@Data
public class CoreIdleVO {
      /** 光缆名称 */
      private String name;

      /** 长度 */
      private String length;

      /** 纤芯数 */
      private String coreNumber;

      /** 空余纤芯 */
      private String Idle;

      /** 类型 */
      private String type;
}
