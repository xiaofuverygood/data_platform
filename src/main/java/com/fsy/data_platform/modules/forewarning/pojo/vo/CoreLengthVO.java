package com.fsy.data_platform.modules.forewarning.pojo.vo;

import lombok.Data;

import java.util.List;

/**
 * @Description 纤芯列表和长度实体类
 * @Author fsy
 * @Date 2024/11/22 15:08
 */

@Data
public class CoreLengthVO {

      /** 类型纤芯总长度 */
      private Double length;

      /** 纤芯列表 */
      private List<Core> cores;

      @Data
      public static class Core {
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
}
