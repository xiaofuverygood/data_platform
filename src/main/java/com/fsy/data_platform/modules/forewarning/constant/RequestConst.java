package com.fsy.data_platform.modules.forewarning.constant;

/**
 * @Description 请求预警平台 API
 * @Author fsy
 * @Date 2023/12/22 16:23
 */
public interface RequestConst {

      interface PageEquipmenServlet {
            String URL = "get-equipment";

            /** 请求参数 */
            interface Args {
                  String PAGE = "page";

                  String LIMIT = "limit";
            }
      }

      interface PageOpticalServlet {
            String URL = "get-optical";

            /** 请求参数 */
            interface Args {
                  String PAGE = "page";

                  String LIMIT = "limit";
            }
      }

      interface PageSiteServlet {
            String URL = "get-site";

            /** 请求参数 */
            interface Args {
                  String PAGE = "page";

                  String LIMIT = "limit";
            }
      }

      interface coreServlet {
            String URL = "get-core";

            /** 请求参数 */
            interface Args {
                  String PARENT_ID = "longParentId";

                  String TYPE = "type";
            }
      }
}
