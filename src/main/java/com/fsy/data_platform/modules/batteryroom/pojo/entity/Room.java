package com.fsy.data_platform.modules.batteryroom.pojo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Description 机房实体类
 * @Author fsy
 * @Date 2024/12/25 09:22
 */

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Room {

      /**
       * 机房 ID
       */
      @JsonProperty("stationId")
      private String id;

      /**
       * 机房名称
       */
      @JsonProperty("stationName")
      private String name;

      /**
       * 设备名称
       */
      @JsonProperty("stationName4")
      private String equipmentName;

      /**
       * 电池型号
       */
      @JsonProperty("battModel")
      private String batteryType;

      /**
       * 容量
       */
      @JsonProperty("monCapStd")
      private String capacity;

      /**
       * 电压
       */
      @JsonProperty("monVolStd")
      private String voltage;

      /**
       * 品牌
       */
      @JsonProperty("battProducer")
      private String brand;

      /**
       * 生产日期
       */
      @JsonProperty("battProductDate")
      private String productionDate;

      /**
       * 生产日期
       */
      @JsonProperty("battInUseDate")
      private String UseData;
}
