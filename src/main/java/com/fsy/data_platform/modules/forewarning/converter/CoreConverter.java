package com.fsy.data_platform.modules.forewarning.converter;

import com.fsy.data_platform.modules.forewarning.pojo.entity.Core;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreLengthVO;
import com.fsy.data_platform.modules.forewarning.pojo.vo.CoreVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * @Description 纤芯转换类
 * @Author fsy
 * @Date 2024/11/4 09:49
 */
@Mapper(componentModel = "spring")
public interface CoreConverter {

      @Mappings({
              @Mapping(source = "core.group.name", target = "name"),
              @Mapping(source = "core.group.length", target = "length"),
              @Mapping(source = "core.group.coreNumber", target = "coreNumber"),
              @Mapping(source = "core.group.usageRate", target = "usageRate"),
              @Mapping(source = "core.group.type", target = "type"),
      })
      CoreVO toCoreVO(Core core);

      @Mappings({
              @Mapping(source = "core.group.name", target = "name"),
              @Mapping(source = "core.group.length", target = "length"),
              @Mapping(source = "core.group.coreNumber", target = "coreNumber"),
              @Mapping(source = "core.group.usageRate", target = "usageRate"),
              @Mapping(source = "core.group.type", target = "type"),
      })
      CoreLengthVO.Core toCoreLengthVOCore(Core core);
}