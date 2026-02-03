package com.fsy.data_platform.modules.channel.pojo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Description 性能实体类
 * @Author fsy
 * @Date 2024/10/23 09:23
 */

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Performance {
      @JsonProperty("linkId")
      private String id;

      @JsonProperty("pmvalueRpl")
      private Double inPower;

      @JsonProperty("pmvalueTpl")
      private Double outPower;

      @JsonProperty("pmvaluePmpOptLtemp")
      private Double temperature;

      @JsonProperty("pmvaluePmpOptLbias")
      private Double electricity;

      @JsonProperty("subtract")
      private Double subtract;
}
