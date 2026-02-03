package com.fsy.data_platform.modules.forewarning.controller;

import com.fsy.data_platform.modules.forewarning.pojo.vo.SiteVO;
import com.fsy.data_platform.modules.forewarning.service.SiteService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description 站点信息接口
 * @Author fsy
 * @Date 2024/8/26 13:34
 */
@Api(tags = "站点模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/site")
public class SiteController {

      private final SiteService siteService;

      @ApiOperation("根据电压获取站点集合")
      @GetMapping("/get-sites/{lv}")
      public List<SiteVO> getSitesByLv(@ApiParam(value = "电压等级", required = true) @PathVariable("lv") String lv) {
            return siteService.getSitesByLv(lv);
      }
}
