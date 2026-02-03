package com.fsy.data_platform.modules.forewarning.service;


import com.fsy.data_platform.modules.forewarning.pojo.entity.OpticalCable;

import java.util.List;

/**
 * @Description 光缆信息服务
 * @Author fsy
 * @Date 2024/8/26 14:28
 */
public interface OpticalCableService {

      /**
       * 获取光缆集合
       * @return 光缆集合
       */
      List<OpticalCable> getOpticalCableAll();

      /**
       * 根据地理位置获取光缆集合
       * @param location 地理位置
       * @return 光缆集合
       */
      List<OpticalCable> getOpticalCablesByLocation(String location);

      /**
       * 根据光缆 ID 获取光缆信息
       * @param id 光缆 ID
       * @return 光缆信息
       */
      OpticalCable getOpticalCableByID(Long id);
}
