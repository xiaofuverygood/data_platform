package com.fsy.data_platform.modules.channel.pojo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fsy.data_platform.modules.channel.serializer.ElementNameDeserializer;
import lombok.Data;

import java.util.Date;

/**
 * @Description 异常信息实体类
 * @Author fsy
 * @Date 2024/10/21 13:20
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Alarm {
      /**
       * 告警时间
       */
      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
      private Date retrievalTime;

      /**
       * 源端ID
       */
      @JsonDeserialize(using = ElementNameDeserializer.class)
      @JsonProperty("srcneid")
      private String srcID;

      /**
       * 宿端ID
       */
      @JsonDeserialize(using = ElementNameDeserializer.class)
      @JsonProperty("snkneid")
      private String snkID;

      /**
       * 光路唯一标识
       */
      @JsonProperty("topologicalLinkid")
      private String id;

      /**
       * 异常信息
       */
      @JsonProperty("abnormal")
      private String abnormal;
}
