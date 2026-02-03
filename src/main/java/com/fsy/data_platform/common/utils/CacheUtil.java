package com.fsy.data_platform.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;

import java.util.Map;

/**
 * @Description 缓存工具类
 * @Author fsy
 * @Date 2024/10/22 10:55
 */

@Slf4j
public class CacheUtil {

      private static final CacheManager cacheManager;

      static {
            cacheManager = SpringUtil.getBean(CacheManager.class);
      }

      public static <T> T getCache(String cacheName, String key, Class<T> clazz) {
            // 获取指定缓存
            Cache cache = cacheManager.getCache(cacheName);
            if (cache != null) {
                  Cache.ValueWrapper valueWrapper = cache.get(key);
                  if (valueWrapper != null) return clazz.cast(valueWrapper.get());
            }
            return null;
      }

      public static void setCache(String cacheName, String key, Object value) {
            Cache cache = cacheManager.getCache(cacheName);
            if (cache != null) cache.put(key, value);
            else log.error("缓存: {} 不存在", cacheName);
      }

      public static void clear(String cacheName) {
            Cache cache = cacheManager.getCache(cacheName);
            if (cache != null && cache.getNativeCache() instanceof Map) {
                  Map<?, ?> nativeCache = (Map<?, ?>) cache.getNativeCache();
                  if (!nativeCache.isEmpty()) cache.clear();
            }
      }
}
