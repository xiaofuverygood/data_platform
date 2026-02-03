package com.fsy.data_platform.modules.channel.service;

import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import com.fsy.data_platform.modules.channel.pojo.entity.Performance;

import java.util.List;

/**
 * @Description 性能接口
 * @Author fsy
 * @Date 2024/10/22 13:50
 */
public interface PerformanceService {
      List<Performance> getPerformances();

      Performance getPerformance(String id);
}
