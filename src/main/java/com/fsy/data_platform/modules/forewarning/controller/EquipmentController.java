package com.fsy.data_platform.modules.forewarning.controller;

import com.fsy.data_platform.modules.forewarning.pojo.entity.Equipment;
import com.fsy.data_platform.modules.forewarning.pojo.entity.OpticalCable;
import com.fsy.data_platform.modules.forewarning.service.EquipmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description 设备信息接口
 * @Author fsy
 * @Date 2024/8/26 13:33
 */

@Api(tags = "设备模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/equipment")
public class EquipmentController {

      private final EquipmentService equipmentService;

      @ApiOperation("查询所有设备")
      @GetMapping("/get-equipment-all")
      public List<Equipment> getEquipmentAll() {
            return equipmentService.getEquipmentAll();
      }

      @ApiOperation("根据站点位置获取位置下的设备")
      @GetMapping("/get-equipments-location/{location}")
      public List<Equipment> getEquipmentByLocation(@ApiParam(value = "站点位置", required = true) @PathVariable("location") String location) {
            return equipmentService.getEquipmentByLocation(location);
      }
}
