package com.fsy.data_platform.modules.batteryroom.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.modules.batteryroom.pojo.entity.Room;
import com.fsy.data_platform.modules.batteryroom.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.batteryroom.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * @Description 实现类
 * @Author fsy
 * @Date 2024/12/25 09:45
 */

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

      private final SysRestTemplate sysRestTemplate;
@Override
      @SneakyThrows
      public List<Room> getRoomAll() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
            Path path = Paths.get("/home/fusiyi/wangguan-yq/蓄电池/新建 文本文档.txt");
            String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------

            ResponseResult<Room> roomResponseResult = new ObjectMapper().readValue(result, new TypeReference<ResponseResult<Room>>() {
            });
            return roomResponseResult.getData().getList();
      }
}
