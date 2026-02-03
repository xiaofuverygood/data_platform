package com.fsy.data_platform.modules.forewarning.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.common.utils.HttpUtil;
import com.fsy.data_platform.modules.forewarning.config.ServerConfig;
import com.fsy.data_platform.modules.forewarning.constant.RequestConst;
import com.fsy.data_platform.modules.forewarning.converter.SiteConverter;
import com.fsy.data_platform.modules.forewarning.pojo.vo.SiteVO;
import com.fsy.data_platform.modules.forewarning.pojo.entity.Site;
import com.fsy.data_platform.modules.forewarning.pojo.result.ResponseResult;
import com.fsy.data_platform.modules.forewarning.service.SiteService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageSiteServlet.Args.LIMIT;
import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageSiteServlet.Args.PAGE;
import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.PageSiteServlet.URL;

/**
 * @Description 实现类
 * @Author fsy
 * @Date 2024/8/26 13:42
 */
@Service
@RequiredArgsConstructor
public class SiteServiceImpl implements SiteService {

      private final SysRestTemplate sysRestTemplate;

      private final SiteConverter siteConverter;

      private final ServerConfig serverConfig;

      @Override
      @SneakyThrows
      public List<Site> getSites() {
            // ----------------------------------- 从文本中读取 --------------------------------------------
             Path path = Paths.get(serverConfig.getFilePath() + "/wangguan-yq/预警平台/data.txt");
             String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------
            Map<String, String> params = new LinkedHashMap<String, String>() {{
                  put(PAGE, "1");
                  put(LIMIT, "10000");
            }};

            return new ObjectMapper().readValue(result, new TypeReference<ResponseResult<Site>>() {
            }).getData();
      }

      @Override
      public List<SiteVO> getSitesByLv(String lv) {
            // 使用流处理并直接进行分组
            return getSites().stream()
                    .filter(site -> site.getGrade() != null)
                    .peek(site -> site.setGrade(site.getGrade().toUpperCase()))
                    .map(siteConverter::toSiteVO)
                    .collect(Collectors.groupingBy(SiteVO::getLv))
                    .getOrDefault(lv, Collections.emptyList());
      }

      @Override
      public Site getSiteByLocation(String location) {
            // 拆分经纬度
            String[] lngAndLat = location.split(",");
            List<Site> sites = getSites();
            return sites.stream().filter(s -> Objects.equals(s.getLongitude(), lngAndLat[0]) && Objects.equals(s.getLatitude(), lngAndLat[1]))
                    .findFirst()
                    .orElse(null);
      }
}
