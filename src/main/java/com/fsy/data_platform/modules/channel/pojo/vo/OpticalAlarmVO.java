package com.fsy.data_platform.modules.channel.pojo.vo;

import lombok.Data;

import java.util.Date;

/**
 * @Description 光路告警信息
 * @Author fsy
 * @Date 2024/10/23 10:34
 */

@Data
public class OpticalAlarmVO {
      /** 源端名称 */
      private String srcName;

      /** 宿端名称 */
      private String snkName;

      /** 输入功率 */
      private Double inPower;

      /** 输出功率 */
      private Double outPower;

      /** 温度 */
      private Double temperature;

      /** 电流 */
      private Double electricity;

      /** 损耗 */
      private Double subtract;

      /** 寿命 */
      // private Integer life;

      /** 异常原因 */
      private String abnormal;

      /** 告警时间 */
      private Date alarmTime;
}
