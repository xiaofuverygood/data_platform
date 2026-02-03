package com.fsy.data_platform.modules.forewarning.pojo.vo;

import lombok.Data;

/**
 * @Description 纤芯实体类
 * @Author fsy
 * @Date 2024/11/4 11:32
 */

@Data
public class CoreVO {

      /** 光缆名称 */
      private String name;

      /** 长度 */
      private String length;

      /** 纤芯数 */
      private String coreNumber;

      /** 使用率 */
      private String usageRate;

      /** 类型 */
      private String type;
}
