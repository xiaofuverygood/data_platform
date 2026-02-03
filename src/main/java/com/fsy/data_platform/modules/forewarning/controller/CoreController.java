package com.fsy.data_platform.modules.forewarning.controller;

import com.fsy.data_platform.modules.forewarning.pojo.entity.Core;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreIdleVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreLengthVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreVO;
import com.fsy.data_platform.modules.forewarning.service.CoreService;
import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description 纤芯接口
 * @Author fsy
 * @Date 2024/10/31 15:43
 */

@Api(tags = "纤芯模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/core")
public class CoreController {

      private final CoreService coreService;

      @ApiOperation("获取光缆的纤芯信息")
      @GetMapping("/get-core-pid/{pid}")
      public Core getCoreInfo(@ApiParam(value = "光缆 id", required = true) @PathVariable Long pid) {
            return coreService.getCore(pid);
      }

      @ApiOperation("获取所有纤芯列表")
      @GetMapping("/get-core-all")
      public List<Core> getCoreAll() {
            return coreService.getCoreAll();
      }

      @ApiOperation("通过纤芯数查询范围内的纤芯列表")
      @GetMapping("/get-cores-number")
      public List<CoreVO> getCoreByNum(
              @ApiParam(value = "开始纤芯数", required = true) @RequestParam("start") Integer start,
              @ApiParam(value = "结束纤芯数", required = true) @RequestParam("end") Integer end) {
            return coreService.getCoresByNumber(start, end);
      }

      @ApiOperation("通过光缆类型查询纤芯列表")
      @GetMapping("/get-cores-type")
      public CoreLengthVO getCoreByType(
              @ApiParam(value = "光缆类型") @RequestParam(value = "type", required = false) String type) {
            return coreService.getCoresByType(type);
      }

      @ApiOperation("查询纤芯使用率范围内的纤芯")
      @GetMapping("/get-cores-use")
      public List<CoreVO> getCoreByUse(
              @ApiParam(value = "开始使用率值", required = true) @RequestParam("start") Double start,
              @ApiParam(value = "结束使用率值", required = true) @RequestParam("end") Double end) {
            return coreService.getCoresByUseRate(start, end);
      }

      @ApiOperation("查询范围内的空余纤芯")
      @GetMapping("/get-cores-idle")
      public List<CoreIdleVO> getCoreByIdle(
              @ApiParam(value = "起始范围值") @RequestParam("start") Integer start,
              @ApiParam(value = "结束范围值") @RequestParam("end") Integer end) {
            return coreService.getCoresByIdle(start, end);
      }
}
