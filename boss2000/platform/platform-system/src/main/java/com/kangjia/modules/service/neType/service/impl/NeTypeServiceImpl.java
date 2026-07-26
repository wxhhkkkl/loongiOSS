package com.kangjia.modules.service.neType.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.neType.entity.NeType;
import com.kangjia.modules.service.neType.mapper.NeTypeMapper;
import com.kangjia.modules.service.neType.service.INeTypeService;

/**
 * @Description: 设备类型
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Service
public class NeTypeServiceImpl extends ServiceImpl<NeTypeMapper, NeType> implements INeTypeService {

	@Override
	public NeType getByName(String name) {
		LambdaQueryWrapper<NeType> queryT = new LambdaQueryWrapper<NeType>();
		queryT.eq(NeType::getNetypeName,name);
		queryT.last("LIMIT 1");
		NeType neTypeInDb = this.getOne(queryT);
		return neTypeInDb;
	}

}
