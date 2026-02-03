package com.fsy.data_platform.modules.forewarning.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsy.data_platform.common.component.SysRestTemplate;
import com.fsy.data_platform.common.utils.HttpUtil;
import com.fsy.data_platform.common.utils.SpringUtil;
import com.fsy.data_platform.modules.forewarning.config.ServerConfig;
import com.fsy.data_platform.modules.forewarning.converter.CoreConverter;
import com.fsy.data_platform.modules.forewarning.pojo.entity.Core;
import com.fsy.data_platform.modules.forewarning.pojo.entity.OpticalCable;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreIdleVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreLengthVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreVO;
import com.fsy.data_platform.modules.forewarning.service.CoreService;
import com.fsy.data_platform.modules.forewarning.service.OpticalCableService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.coreServlet.Args.PARENT_ID;
import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.coreServlet.Args.TYPE;
import static com.fsy.data_platform.modules.forewarning.constant.RequestConst.coreServlet.URL;

/**
 * @Description 实现类
 * @Author fsy
 * @Date 2024/10/31 14:32
 */

@Service
@RequiredArgsConstructor
public class CoreServiceImpl implements CoreService {

      private final ServerConfig serverConfig;

      private final SysRestTemplate sysRestTemplate;

      private final OpticalCableService opticalCableService;

      private final CoreConverter coreConverter;

      @Override
      @Cacheable(value = "core", key = "'core-all'")
      public List<Core> getCoreAll() {
            List<OpticalCable> opticalCables = opticalCableService.getOpticalCableAll();
            return opticalCables.stream().map(s -> {
                  Core core = getCore(s.getLongId());
                  String lengthStr = core.getGroup().getLength();

                  if (StringUtils.isNotEmpty(lengthStr)) {
                        core.getGroup().setLength(stringRound(lengthStr));
                  }

                  return core;
            }).collect(Collectors.toList());
      }

      @Override
      @SneakyThrows
      public Core getCore(Long pid) {
            // ----------------------------------- 从文本中读取 --------------------------------------------
            Path path = Paths.get("/home/fusiyi/wangguan-yq/预警平台/A端纤芯测试表/" + pid + "A.txt");
            String result = new String(Files.readAllBytes(path));
            // -------------------------------------------------------------------------------------------
            Map<String, String> params = new LinkedHashMap<String, String>() {{
                  put(PARENT_ID, String.valueOf(pid));
                  put(TYPE, "day");
            }};
            String url = HttpUtil.buildUrl(serverConfig.getUrl().get(URL), params);
            // String result = sysRestTemplate.getRequest(url);

            return new ObjectMapper().readValue(result, Core.class);
      }

      @Override
      public List<CoreVO> getCoresByNumber(Integer start, Integer end) {
            CoreService self = SpringUtil.getProxy(this.getClass());
            return self.getCoreAll().stream().filter(core -> {
                  String coreNumber = core.getGroup().getCoreNumber();
                  Double number = !coreNumber.isEmpty() ? Double.parseDouble(coreNumber) : null;
                  return Objects.nonNull(number) && number >= start && number <= end;
            }).map(coreConverter::toCoreVO).collect(Collectors.toList());
      }

      @Override
      public CoreLengthVO getCoresByType(String type) {
            CoreService self = SpringUtil.getProxy(this.getClass());
            List<CoreLengthVO.Core> cores = self.getCoreAll().stream().filter(core -> (type == null || type.equals(core.getGroup().getType())) && !core.getGroup().getType().isEmpty()).map(coreConverter::toCoreLengthVOCore).collect(Collectors.toList());

            double totalLength = cores.stream().map(s -> extractNumeric(s.getLength())).filter(s -> !s.isEmpty()).mapToDouble(Double::parseDouble).sum();

            CoreLengthVO vo = new CoreLengthVO();
            vo.setCores(cores);
            vo.setLength(totalLength);
            return vo;
      }

      @Override
      public List<CoreVO> getCoresByUseRate(Double start, Double end) {
            CoreService self = SpringUtil.getProxy(this.getClass());

            return self.getCoreAll().stream().filter(core -> {
                  String spareStr = extractNumeric(core.getGroup().getResidue());
                  String countStr = extractNumeric(core.getGroup().getCoreNumber());

                  if (spareStr.isEmpty() || countStr.isEmpty()) {
                        return false;
                  }

                  try {
                        double spare = Double.parseDouble(spareStr);
                        double count = Double.parseDouble(countStr);
                        double use = count != 0 ? Math.round(spare / count * 100) : 0;
                        core.getGroup().setUsageRate((int) use + "%");
                        return use >= start && use <= end;

                  } catch (NumberFormatException e) {
                        return false;
                  }
            }).map(coreConverter::toCoreVO).collect(Collectors.toList());
      }

      @Override
      public List<CoreIdleVO> getCoresByIdle(Integer start, Integer end) {
            CoreService self = SpringUtil.getProxy(this.getClass());
            return self.getCoreAll().stream().filter(core -> {
                  String idleStr = extractNumeric(core.getGroup().getResidue());

                  if (idleStr.isEmpty()) {
                        return false;
                  }

                  try {
                        Integer idle = Integer.valueOf(idleStr);
                        return idle >= start && idle <= end;
                  } catch (NumberFormatException e) {
                        return false;
                  }
            }).map(coreConverter::toCoreIdleVO).collect(Collectors.toList());
      }

      private String extractNumeric(String str) {
            return str.replaceAll("[^\\d.]", "");
      }

      private String stringRound(String str) {
            str = str.replaceAll("[^\\d.]", "");
            try {
                  return Integer.toString((int) Double.parseDouble(str));
            } catch (NumberFormatException e) {
                  return "";
            }
      }
}