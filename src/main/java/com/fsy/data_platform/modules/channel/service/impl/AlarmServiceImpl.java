package com.fsy.data_platform.modules.channel.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.modules.channel.config.ServerConfig;
import com.fsy.data_platform.modules.channel.converter.OpticalAlarmConverter;
import com.fsy.data_platform.modules.channel.pojo.entity.Alarm;
import com.fsy.data_platform.modules.channel.pojo.entity.Performance;
import com.fsy.data_platform.modules.channel.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.channel.pojo.vo.OpticalAlarmVO;
import com.fsy.data_platform.modules.channel.service.AlarmService;
import com.fsy.data_platform.modules.channel.service.PerformanceService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/10/21 13:12
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AlarmServiceImpl implements AlarmService {

      private final SysRestTemplate sysRestTemplate;

      private final ServerConfig serverConfig;

      private final PerformanceService performanceService;

      private final OpticalAlarmConverter converter;

      @Override
      @SneakyThrows

      public List<Alarm> getAlarm() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
            Path path = Paths.get(serverConfig.getFilePath() + "/wangguan-yq/光通道/光通道-查询异常信息.txt");
            String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------
            return new ObjectMapper().readValue(result, new TypeReference<ResponseResult<Alarm>>() {
            }).getData();
      }

      @Override
      public List<OpticalAlarmVO> getOpticalAlarm() {
            ArrayList<OpticalAlarmVO> vos = new ArrayList<>();
            List<Alarm> alarms = getAlarm();
            alarms.forEach(s -> {
                  if (s != null) {
                        Performance performance = performanceService.getPerformance(s.getId());
                        if (performance != null) {
                              vos.add(converter.toOpticalAlarm(s, performance));
                        }
                  }
            });

            return vos;
      }
}
