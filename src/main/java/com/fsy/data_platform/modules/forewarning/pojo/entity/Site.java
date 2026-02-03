package com.fsy.data_platform.modules.forewarning.pojo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * @Description 站点实体类
 * @Author fsy
 * @Date 2024/8/26 13:59
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Site {
      private long longId;

      private String name;

      private String globalName;

      private String forShort;

      private String region;

      private String type;

      private String grade;

      private String schedulingLevel;

      private String isSccusse;

      private String putDate;

      private String jurisdictionUnit;

      private String propertyRightUnit;

      private String operationalUnit;

      private String accendant;

      private String phone;

      private String phoneNumber;

      private String nature;

      private String assetRelationship;

      private String ddyczId;

      private String cswsldk;

      private String coverForm;

      private String longitude;

      private String latitude;

      private String stationLevel;
}
