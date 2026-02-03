package com.fsy.data_platform.modules.channel.scheduled;

import com.fsy.data_platform.modules.channel.cache.ElementCache;
import com.fsy.data_platform.modules.channel.cache.PerformanceCache;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

/**
 * @Description 缓存定时任务
 * @Author fsy
 * @Date 2024/10/22 16:45
 */

@Slf4j
@Component("channel-scheduled")
public class CacheScheduled {

      /**
       * 每小时清空一次设备缓存
       */
      @Scheduled(cron = "0 0 * * * ?")
      public void clearElementCache() {
            ElementCache.clearElement();
            log.info("Clear element cache successful! ({})", LocalTime.now());
      }

      /**
       * 每小时清空一次性能缓存
       */
      @Scheduled(cron = "0 0 * * * ?")
      public void clearPerformancesCache() {
            PerformanceCache.clearPerformance();
            log.info("Clear performances cache successful! ({})", LocalTime.now());
      }
}
