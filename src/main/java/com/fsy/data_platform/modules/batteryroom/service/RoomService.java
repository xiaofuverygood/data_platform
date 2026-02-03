package com.fsy.data_platform.modules.batteryroom.service;

import com.fsy.data_platform.modules.batteryroom.pojo.entity.Room;

import java.util.List;

/**
 * @Description 机房信息接口
 * @Author fsy
 * @Date 2024/12/25 09:42
 */
public interface RoomService {

      /**
       * 获取所有机房信息
       * @return 机房信息集合
       */
      List<Room> getRoomAll();
}
