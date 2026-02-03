package com.fsy.data_platform.modules.forewarning.pojo.vo;

import lombok.Data;

/**
 * @Description 站点实体类
 * @Author fsy
 * @Date 2024/10/28 15:48
 */

@Data
public class SiteVO {

      /** 名称 */
      private String name;

      /** 电压等级 */
      private String lv;

      /** 坐标 */
      private String location;
}
