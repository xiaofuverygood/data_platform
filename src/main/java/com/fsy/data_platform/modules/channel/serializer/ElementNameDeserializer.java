package com.fsy.data_platform.modules.channel.serializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fsy.data_platform.modules.channel.cache.ElementCache;
import com.fsy.data_platform.modules.channel.pojo.entity.Element;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description 自定义异常信息反序列化
 * @Author fsy
 * @Date 2024/10/21 14:52
 */

@Slf4j
public class ElementNameDeserializer extends JsonDeserializer<String> {

      @Override
      @SneakyThrows
      public String deserialize(JsonParser p, DeserializationContext ctx) {
            Element element = ElementCache.getElement(p.getText());
            if (element != null) {
                  return element.getName();
            } else return p.getText();
      }
}
