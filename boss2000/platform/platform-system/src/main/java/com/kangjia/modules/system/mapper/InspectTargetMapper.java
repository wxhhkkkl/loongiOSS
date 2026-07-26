package com.kangjia.modules.system.mapper;

import java.util.List;

import com.kangjia.modules.system.entity.InspectTarget;
import org.apache.ibatis.annotations.Param;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;

/**
 * @Description: qwqw
 * @Author: jeecg-boot
 * @Date:   2021-04-13
 * @Version: V1.0
 */
@Component
public interface InspectTargetMapper extends BaseMapper<InspectTarget> {

    InspectTarget queryByInspectName(String inspectName);
}
