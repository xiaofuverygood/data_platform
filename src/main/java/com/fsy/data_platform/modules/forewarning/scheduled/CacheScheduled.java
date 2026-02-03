package com.fsy.data_platform.modules.forewarning.scheduled;

import com.fsy.data_platform.modules.forewarning.cache.CoreCache;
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
@Component("forewarning-scheduled")
public class CacheScheduled {

      /**
       * 每小时清空一次纤芯缓存
       */
      @Scheduled(cron = "0 0 * * * ?")
      public void clearElementCache() {
            CoreCache.clearCore();
            log.info("Clear core cache successful! ({})", LocalTime.now());
      }
}
