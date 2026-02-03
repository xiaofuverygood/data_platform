package com.fsy.data_platform.modules.batteryroom.controller;

import com.fsy.data_platform.modules.batteryroom.pojo.entity.Room;
import com.fsy.data_platform.modules.batteryroom.service.RoomService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description 机房信息接口
 * @Author fsy
 * @Date 2024/12/25 09:41
 */

@Api(tags = "机房模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/room")
public class RoomController {

      private final RoomService roomService;

      @ApiOperation("查询所有机房信息")
      @GetMapping("/get-room-all")
      public List<Room> getRoomAll() {
            return roomService.getRoomAll();
      }
}
