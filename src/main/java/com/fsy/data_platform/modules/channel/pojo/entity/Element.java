package com.fsy.data_platform.modules.channel.pojo.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Description 设备实体类
 * @Author fsy
 * @Date 2024/10/21 15:01
 */

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Element {
      @JsonProperty("neid")
      private String id;

      @JsonProperty("nename")
      private String name;

      @JsonProperty("productName")
      private String type;

      @JsonProperty("productfactory")
      private String factory;

      @JsonProperty("version")
      private String version;

      @JsonProperty("ems")
      private String ems;

      @JsonProperty("kind")
      private String kind;
}
