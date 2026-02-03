package com.fsy.data_platform.modules.forewarning.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.common.utils.HttpUtil;
import com.fsy.data_platform.modules.forewarning.config.ServerConfig;
import com.fsy.data_platform.modules.forewarning.pojo.entity.OpticalCable;
import com.fsy.data_platform.modules.forewarning.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.forewarning.service.OpticalCableService;
import com.fsy.data_platform.modules.forewarning.service.SiteService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageEquipmenServlet.Args.PAGE;
import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageOpticalServlet.Args.LIMIT;
import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageOpticalServlet.URL;

/**
 * @Description 实现类
 * @Author fsy
 * @Date 2024/8/26 14:29
 */

@Service
@RequiredArgsConstructor
public class OpticalCableServiceImpl implements OpticalCableService {

      private final SysRestTemplate sysRestTemplate;

      private final ServerConfig serverConfig;
      private final SiteService siteService;

      @Override
      @SneakyThrows
      public List<OpticalCable> getOpticalCableAll() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
            Path path = Paths.get("/home/fusiyi/wangguan-yq/预警平台/光缆.txt");
            String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------
            Map<String, String> params = new LinkedHashMap<String, String>() {{
                  put(PAGE, "1");
                  put(LIMIT, "10000");
            }};
            String url = HttpUtil.buildUrl(serverConfig.getUrl().get(URL), params);
            // String result = sysRestTemplate.getRequest(url);

            List<OpticalCable> opts = new ObjectMapper().readValue(result, new TypeReference<ResponseResult<OpticalCable>>() {
            }).getData();
            opts.stream().filter(opt -> opt.getGlLength() != null).forEach(opt -> {
                  String length = opt.getGlLength();
                  int index = length.indexOf('.');
                  if (index != -1) {
                        opt.setGlLength(length.substring(0, index));
                  }
            });

            return opts;
      }

      @Override
      public List<OpticalCable> getOpticalCablesByLocation(String location) {
            return Optional.ofNullable(siteService.getSiteByLocation(location)).map(site -> getOpticalCableAll().stream().filter(s -> Objects.equals(s.getStartResource(), site.getName()) || Objects.equals(s.getEndResource(), site.getName())).collect(Collectors.toList())).orElse(Collections.emptyList());
      }

      @Override
      public OpticalCable getOpticalCableByID(Long id) {
            return getOpticalCableAll().stream().filter(opticalCable -> Objects.equals(opticalCable.getLongId(), id)).findFirst().orElse(null);
      }
}
