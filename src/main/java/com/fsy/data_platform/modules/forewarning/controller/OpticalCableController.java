package com.fsy.data_platform.modules.forewarning.controller;


import com.fsy.data_platform.modules.forewarning.pojo.entity.OpticalCable;
import com.fsy.data_platform.modules.forewarning.service.OpticalCableService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description 获取所有光缆
 * @Author fsy
 * @Date 2024/8/26 13:33
 */

@Api(tags = "光缆模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/optical-cable")
public class OpticalCableController {

      private final OpticalCableService opticalCableService;

      @ApiOperation("获取光缆集合")
      @GetMapping("/get-optical-cable-all")
      public List<OpticalCable> getOpticalCableAll() {
            return opticalCableService.getOpticalCableAll();
      }

      @ApiOperation("根据地理位置获取光缆集合")
      @GetMapping("/get-optical-cables-location/{location}")
      public List<OpticalCable> getOpticalCablesByLocation(@ApiParam(value = "地理位置", required = true) @PathVariable("location") String location) {
            return opticalCableService.getOpticalCablesByLocation(location);
      }
}
