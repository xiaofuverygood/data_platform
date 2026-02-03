package com.fsy.data_platform.modules.forewarning.pojo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Date;

/**
 * @Description 光缆实体类
 * @Author fsy
 * @Date 2024/8/26 14:35
 */

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OpticalCable {
      private Long longId;

      private Long longParentId;

      private String name;

      private String globalName;

      private String shortenedForm;

      private String region;

      private String startResource;

      private String endResource;

      private String schedulingLevel;

      private String producers;

      private String isSuccess;

      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
      private String putDate;

      private String kv;

      private String status;

      private String code;

      private String glzydj;

      private String jurisdictionUnit;

      private String propertyRightUnit;

      private String operationalUnits;

      private String accendant;

      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
      private Date returnedTime;

      private String glType;

      private String ycxlName;

      private String glLength;

      private String dtAddUserName;

      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
      private Date dtAddTime;

      private String delState;

      private String rejectionInformation;

      private String towerState;

      private String residueA;

      private String residueB;
}
