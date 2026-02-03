package com.fsy.data_platform.modules.forewarning.service;

import com.fsy.data_platform.modules.forewarning.pojo.vo.SiteVO;
import com.fsy.data_platform.modules.forewarning.pojo.entity.Site;

import java.util.List;

/**
 * @Description 站点信息服务
 * @Author fsy
 * @Date 2024/8/26 13:41
 */
public interface SiteService {

      /**
       * 获取站点集合
       * @return 站点集合
       */
      List<Site> getSites();

      /**
       * 根据电压获取站点集合
       * @param lv 电压
       * @return 站点集合
       */
      List<SiteVO> getSitesByLv(String lv);

      /**
       * 根据地理位置获取站点信息
       * @param location 地理位置
       * @return 站点信息
       */
      Site getSiteByLocation(String location);
}
