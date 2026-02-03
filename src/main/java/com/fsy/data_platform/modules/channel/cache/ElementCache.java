
package com.fsy.data_platform.modules.channel.cache;

import com.fsy.data_platform.common.utils.CacheUtil;
import com.fsy.data_platform.common.utils.SpringUtil;
import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import com.fsy.data_platform.modules.channel.service.ElementService;

public class ElementCache {

      private static final String CACHE_NAME = "element";

      private static final ElementService elementService;

      static {
            elementService = SpringUtil.getBean(ElementService.class);
      }

      public static Element getElement(String key) {
            return elementService.getElement(key);
      }

      public static void clearElement() {
            CacheUtil.clear(CACHE_NAME);
      }
}
