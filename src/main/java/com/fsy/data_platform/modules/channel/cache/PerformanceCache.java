
package com.fsy.data_platform.modules.channel.cache;

import com.fsy.data_platform.common.utils.CacheUtil;
import com.fsy.data_platform.common.utils.SpringUtil;
import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import com.fsy.data_platform.modules.channel.service.ElementService;
import com.fsy.data_platform.modules.channel.service.PerformanceService;

public class PerformanceCache {

      private static final String CACHE_NAME = "performance";

      private static final PerformanceService performanceService;


      static {
            performanceService = SpringUtil.getBean(PerformanceService.class);
      }

      public static void clearPerformance() {
            CacheUtil.clear(CACHE_NAME);
      }
}
