package com.fsy.data_platform.modules.forewarning;

import com.fsy.data_platform.modules.forewarning.pojo.entity.Core;
import com.fsy.data_platform.modules.forewarning.service.CoreService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/10/31 14:59
 */

@SpringBootTest
public class ForewarningTest {

      @Autowired
      private CoreService coreService;

      @Test
      public void testContextLoads() {
            Core core = coreService.getCore(117L);
            System.out.println(core);
      }
}
