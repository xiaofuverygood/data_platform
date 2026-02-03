package com.fsy.data_platform.modules.channel.controller;


import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import com.fsy.data_platform.modules.channel.pojo.entity.Performance;
import com.fsy.data_platform.modules.channel.pojo.vo.OpticalAlarmVO;
import com.fsy.data_platform.modules.channel.service.AlarmService;
import com.fsy.data_platform.modules.channel.service.ElementService;
import com.fsy.data_platform.modules.channel.service.PerformanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description 获取所有异常信息
 * @Author fsy
 * @Date 2024/8/26 13:33
 */

@Api(tags = "异常信息模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/fore-warning")
public class AlarmController {

      private final AlarmService alarmService;

      private final ElementService elementService;

      private final PerformanceService performanceService;

      @ApiOperation("查询光路告警信息和光路附加信息")
      @GetMapping("/get-alarm")
      public List<OpticalAlarmVO> getAlarm() {
            return alarmService.getOpticalAlarm();
      }

   /*   @GetMapping("/get-element/{id}")
      public Element getElement(@PathVariable String id) {
            return elementService.getElement(id);
      }

      @GetMapping("/get-performance")
      public List<Performance> getElement() {
            return performanceService.getPerformances();
      }

      @GetMapping("/get-performance/{id}")
      public Performance getPerformance(@PathVariable String id) {
            return performanceService.getPerformance(id);
      }*/
}
