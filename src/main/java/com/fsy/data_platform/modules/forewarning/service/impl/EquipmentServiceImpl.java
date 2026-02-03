package com.fsy.data_platform.modules.forewarning.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.common.utils.HttpUtil;
import com.fsy.data_platform.modules.forewarning.config.ServerConfig;
import com.fsy.data_platform.modules.forewarning.constant.RequestConst;
import com.fsy.data_platform.modules.forewarning.pojo.entity.Equipment;
import com.fsy.data_platform.modules.forewarning.pojo.entity.Site;
import com.fsy.data_platform.modules.forewarning.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.forewarning.service.EquipmentService;
import com.fsy.data_platform.modules.forewarning.service.SiteService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageEquipmenServlet.URL;

/**
 * @Description 实现类
 * @Author fsy
 * @Date 2024/10/29 09:26
 */

@Service
@RequiredArgsConstructor
public class EquipmentServiceImpl implements EquipmentService {

      private final SysRestTemplate sysRestTemplate;

      private final ServerConfig serverConfig;

      private final SiteService siteService;

      @Override
      @SneakyThrows
      public List<Equipment> getEquipmentAll() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
             Path path = Paths.get(serverConfig .getFilePath() + "/wangguan-yq/预警平台/设备.txt");
             String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------
            Map<String, String> params = new LinkedHashMap<String, String>() {{
                  put(RequestConst.PageEquipmenServlet.Args.PAGE, "1");
                  put(RequestConst.PageEquipmenServlet.Args.LIMIT, "10000");
            }};
            String url = HttpUtil.buildUrl(serverConfig.getUrl().get(URL), params);

            return new ObjectMapper().readValue(result, new TypeReference<ResponseResult<Equipment>>() {
            }).getData();
      }

      @Override
      public List<Equipment> getEquipmentByPid(Long pid) {
            return getEquipmentAll().stream().filter(s -> Objects.equals(s.getLongParentId(), pid)).collect(Collectors.toList());
      }

      @Override
      public List<Equipment> getEquipmentByLocation(String location) {
            Site site = siteService.getSiteByLocation(location);
            return site != null ? getEquipmentByPid(site.getLongId()) : null;
      }
}
