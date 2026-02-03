package com.fsy.data_platform.modules.channel.service;

import com.fsy.data_platform.modules.channel.pojo.entity.Element;

import java.util.List;

/**
 * @Description 设备接口
 * @Author fsy
 * @Date 2024/10/21 13:11
 */
public interface ElementService {

      List<Element> getElements();

      Element getElement(String id);
}
