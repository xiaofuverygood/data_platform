package com.fsy.data_platform.modules.forewarning.converter;

import com.fsy.data_platform.modules.forewarning.pojo.vo.SiteVO;
import com.fsy.data_platform.modules.forewarning.pojo.entity.Site;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

/**
 * @Description 站点转换类
 * @Author fsy
 * @Date 2022/12/1 09:49
 */
@Mapper(componentModel = "spring")
public interface SiteConverter {

      @Mappings({
              @Mapping(source = "name", target = "name"),
              @Mapping(source = "grade", target = "lv"),
              @Mapping(source = ".", target = "location", qualifiedByName = "concatLocation")
      })
      SiteVO toSiteVO(Site site);

      @Named("concatLocation")
      default String concatLocation(Site site) {
            return site.getLongitude() + "," + site.getLatitude();
      }
}