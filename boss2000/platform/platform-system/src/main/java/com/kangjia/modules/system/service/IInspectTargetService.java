package com.kangjia.modules.system.service;

import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.modules.system.entity.InspectTarget;

/**
 * @Description: qwqw
 * @Author: jeecg-boot
 * @Date:   2021-04-13
 * @Version: V1.0
 */
public interface IInspectTargetService extends IService<InspectTarget> {

    InspectTarget queryByInspectName(String inspectName);

	Map<Integer, InspectTarget> selectTarget2IdKeyMaps();

	Map<String, InspectTarget> selectTarget2NameKeyMaps();
}
