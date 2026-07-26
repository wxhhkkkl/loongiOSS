package com.kangjia.modules.service.neType.service;

import com.kangjia.modules.service.neType.entity.NeType;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 设备类型
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface INeTypeService extends IService<NeType> {
	NeType getByName(String name);
}
