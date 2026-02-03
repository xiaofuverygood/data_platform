package com.fsy.data_platform.modules.channel.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.modules.channel.config.ServerConfig;
import com.fsy.data_platform.modules.channel.pojo.entity.Performance;
import com.fsy.data_platform.modules.channel.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.channel.service.PerformanceService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import static com.fsy.data_platform.modules.channel.constant.RequestConst.PerformanceServlet.URL;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/10/22 17:22
 */

@Service
@RequiredArgsConstructor
public class PerformanceServiceImpl implements PerformanceService {

      private final SysRestTemplate sysRestTemplate;

      private final ServerConfig serverConfig;

      @Override
      @SneakyThrows
      public List<Performance> getPerformances() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
             Path path = Paths.get(serverConfig .getFilePath() + "/wangguan-yq/光通道/光通道-查询性能信息.txt");
             String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------

            return new ObjectMapper().readValue(result, new TypeReference<ResponseResult<Performance>>() {
            }).getData();
      }

      @Override
      @Cacheable(value = "performance", key = "#id")
      public Performance getPerformance(String id) {
            List<Performance> collect = getPerformances().stream().filter(performance -> performance.getId().equals(id)).collect(Collectors.toList());
            return !collect.isEmpty() ? collect.get(0) : null;
      }
}