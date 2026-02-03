
package com.fsy.data_platform.modules.forewarning.cache;

import com.fsy.data_platform.common.utils.CacheUtil;
import com.fsy.data_platform.common.utils.SpringUtil;
import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import com.fsy.data_platform.modules.channel.service.ElementService;
import com.fsy.data_platform.modules.forewarning.service.CoreService;

public class CoreCache {

      private static final String CACHE_NAME = "core";

      private static final CoreService coreService;


      static {
            coreService = SpringUtil.getBean(CoreService.class);
      }

      public static void clearCore() {
            CacheUtil.clear(CACHE_NAME);
      }
}
