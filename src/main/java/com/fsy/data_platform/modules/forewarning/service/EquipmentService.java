package com.fsy.data_platform.modules.forewarning.service;

import com.fsy.data_platform.modules.forewarning.pojo.entity.Equipment;

import java.util.List;

/**
 * @Description 设备接口
 * @Author fsy
 * @Date 2024/10/29 09:26
 */
public interface EquipmentService {


      /**
       * 查询所有设备信息
       * @return 设备集合
       */
      List<Equipment> getEquipmentAll();

      /**
       * 根据站点 id 查询站点下的所有设备
       * @param pid 站点 id
       * @return 设备集合
       */
      List<Equipment> getEquipmentByPid(Long pid);

      /**
       * 根据站点位置获取位置下的设备
       * @param location 站点位置
       * @return 设备集合
       */
      List<Equipment> getEquipmentByLocation(String location);
}