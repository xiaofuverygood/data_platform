package com.fsy.data_platform.modules.forewarning.pojo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * @Description 设备实体类
 * @Author fsy
 * @Date 2024/10/29 09:24
 */

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Equipment {

      private Long longId;

      private Long longParentId;

      private String name;

      private String globalName;

      private String forShort;

      private String inSystem;

      private String inSite;

      private String inRoom;

      private String schedulingLevel;

      private String technicalSystem;

      private String brand;

      private String brandEquipmentMode;

      private String putDate;

      private String status;

      private String code;

      private String accendant;

      private String jurisdictionUnit;

      private String propertyRightUnit;

      private String operationalUnit;

      private String model;

      private String sonModel;

      private String entityId;

      private String erpCode;

      private String erpLedger;

      private String addMode;

      private String cssbTableContext;

      private String equipmentCabinet;

      private String templateType;

      private String templateNumber;

      private String numberRows;

      private String numberColumns;

      private String mum;
}
