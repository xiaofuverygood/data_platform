package com.fsy.data_platform.modules.channel.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.modules.channel.config.ServerConfig;
import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import com.fsy.data_platform.modules.channel.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.channel.service.ElementService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import static com.fsy.data_platform.modules.channel.constant.RequestConst.ElementServlet.URL;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/10/21 15:07
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class ElementServiceImpl implements ElementService {

      private final SysRestTemplate sysRestTemplate;

      private final ServerConfig serverConfig;

      @Override
      @SneakyThrows
      public List<Element> getElements() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
             Path path = Paths.get(serverConfig.getFilePath() + "/wangguan-yq/光通道/光通道-查询网元信息.txt");
             String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------
            return new ObjectMapper().readValue(result, new TypeReference<ResponseResult<Element>>() {
            }).getData();
      }

      @Override
      @Cacheable(value = "element", key = "#id")
      public Element getElement(String id) {
            List<Element> elements = getElements();
            List<Element> collect = elements.stream().filter(element -> element.getId().equals(id)).collect(Collectors.toList());
            return !collect.isEmpty() ? collect.get(0) : null;
      }
}
