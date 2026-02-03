package com.fsy.data_platform.common.utils;

import org.springframework.aop.framework.AopContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * @Description Spring 工具类
 * @Author fsy
 * @Date 2024/10/22 09:28
 */

@Component
public class SpringUtil implements ApplicationContextAware {

      private static ApplicationContext applicationContext;

      @Override
      public void setApplicationContext(ApplicationContext context) {
            SpringUtil.applicationContext = context;
      }

      /**
       * 通过类型获取 Bean 对象
       * @param clazz Bean 类型
       * @param <T> 类型
       * @return Bean 对象
       */
      public static <T> T getBean(Class<T> clazz) {
            return applicationContext.getBean(clazz);
      }

      /**
       * 通过名称获取 Bean 对象
       * @param beanName Bean 名称
       * @return Bean 对象
       */
      public static Object getBean(String beanName) {
            return applicationContext.getBean(beanName);
      }

      /**
       * 获取 Bean 代理对象
       * @param clazz 要获取的 Bean 类型
       * @param <T> 类型
       * @return 代理对象
       */
      public static <T> T getProxy(Class<T> clazz) {
            return clazz.cast(AopContext.currentProxy());
      }
}
