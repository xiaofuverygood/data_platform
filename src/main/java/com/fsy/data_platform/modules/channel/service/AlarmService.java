package com.fsy.data_platform.modules.channel.service;

import com.fsy.data_platform.modules.channel.pojo.entity.Alarm;
import com.fsy.data_platform.modules.channel.pojo.vo.OpticalAlarmVO;

import java.util.List;
import java.util.Optional;

/**
 * @Description 告警接口
 * @Author fsy
 * @Date 2024/10/21 13:11
 */
public interface AlarmService {

      /**
       * 查询所有告警信息
       * @return 告警信息集合
       */
      List<Alarm> getAlarm();

      /**
       * 查询光路告警信息和光路附加信息
       * @return 光路告警信息和光路附加信息集合
       */
      List<OpticalAlarmVO> getOpticalAlarm();
}
