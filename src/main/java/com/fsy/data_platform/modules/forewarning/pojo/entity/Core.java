package com.fsy.data_platform.modules.forewarning.pojo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Description 纤芯实体类
 * @Author fsy
 * @Date 2024/10/31 14:07
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Core {

      @JsonProperty("zhu")
      private Group group;

      @Data
      @JsonIgnoreProperties(ignoreUnknown = true)
      public static class Group {

            /** ID */
            @JsonProperty("longId")
            private Long id;

            /** 光缆 ID */
            @JsonProperty("longParentId")
            private Long parentId;

            /** 名称 */
            @JsonProperty("glName")
            private String name;

            /** 纤芯数 */
            @JsonProperty("glNumber")
            private String coreNumber;

            /** 长度 */
            @JsonProperty("glLength")
            private String length;

            /** 空余纤芯数 */
            @JsonProperty("residue")
            private String residue;

            /** 使用率 */
            @JsonProperty("usageRate")
            private String usageRate;

            /** 类型 */
            @JsonProperty("glType")
            private String type;
      }
}
