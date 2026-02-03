package com.fsy.data_platform.modules.channel.converter;

import com.fsy.data_platform.modules.channel.pojo.entity.Alarm;
import com.fsy.data_platform.modules.channel.pojo.entity.Performance;
import com.fsy.data_platform.modules.channel.pojo.vo.OpticalAlarmVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * @Description 光路转换类
 * @Author fsy
 * @Date 2022/12/1 09:49
 */
@Mapper(componentModel = "spring")
public interface OpticalAlarmConverter {

    @Mappings({
            @Mapping(source = "alarm.srcID", target = "srcName"),
            @Mapping(source = "alarm.snkID", target = "snkName"),
            @Mapping(source = "alarm.retrievalTime", target = "alarmTime"),
            @Mapping(source = "performance.inPower", target = "inPower"),
            @Mapping(source = "performance.outPower", target = "outPower"),
            @Mapping(source = "performance.temperature", target = "temperature"),
            @Mapping(source = "performance.electricity", target = "electricity"),
            @Mapping(source = "performance.subtract", target = "subtract")
    })
    OpticalAlarmVO toOpticalAlarm(Alarm alarm, Performance performance);

}