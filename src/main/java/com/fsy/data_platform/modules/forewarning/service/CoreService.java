package com.fsy.data_platform.modules.forewarning.service;

import com.fsy.data_platform.modules.forewarning.pojo.entity.Core;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreIdleVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreLengthVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreVO;

import java.util.List;

/**
 * @Description 纤芯数接口
 * @Author fsy
 * @Date 2024/10/31 14:31
 */
public interface CoreService {

      /**
       * 查询所有纤芯信息
       * @return 所有纤芯信息
       */
      List<Core> getCoreAll();

      /**
       * 根据光缆 ID 查询纤芯信息
       * @param pid 光缆 ID
       * @return 纤芯信息
       */
      Core getCore(Long pid);

      /**
       * 查询纤芯数范围内的纤芯
       * @param start 开始纤芯数值
       * @param end 结束纤芯数值
       * @return 纤芯列表
       */
      List<CoreVO> getCoresByNumber(Integer start, Integer end);

      /**
       * 通过光缆类型查询纤芯
       * @param type 光缆类型
       * @return 纤芯列表和总长度
       */
      CoreLengthVO getCoresByType(String type);

      /**
       * 查询纤芯使用率范围内的纤芯
       * @param start 开始使用率值
       * @param end 结束使用率值
       * @return 纤芯列表
       */
      List<CoreVO> getCoresByUseRate(Double start, Double end);

      /**
       * 查询范围内的空余纤芯
       * @param start 范围开始值
       * @param end 范围结束值
       * @return 纤芯列表
       */
      List<CoreIdleVO> getCoresByIdle(Integer start, Integer end);
}
