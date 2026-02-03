package com.fsy.data_platform.modules.channel.constant;

/**
 * @Description 光通道
 * @Author fsy
 * @Date 2023/12/22 16:23
 */
public interface RequestConst {

      interface AlarmServlet {
            String URL = "get-alarm";

            /** 请求参数 */
            interface Args {
            }
      }

      interface ElementServlet {
            String URL = "get-element";

            /** 请求参数 */
            interface Args {
            }
      }

      interface PerformanceServlet {
            String URL = "get-performance";

            /** 请求参数 */
            interface Args {
            }
      }
}
