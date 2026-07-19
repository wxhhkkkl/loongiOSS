package com.kangjia.modules.service.tariffPackageInfo.service.impl;

import com.kangjia.modules.service.tariffPackageInfo.entity.TariffPackageInfo;
import com.kangjia.modules.service.tariffPackageInfo.mapper.TariffPackageInfoMapper;
import com.kangjia.modules.service.tariffPackageInfo.service.ITariffPackageInfoService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 套餐
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Service
public class TariffPackageInfoServiceImpl extends ServiceImpl<TariffPackageInfoMapper, TariffPackageInfo> implements ITariffPackageInfoService {

	@Override
	public TariffPackageInfo getByName(String tpName) {
		LambdaQueryWrapper<TariffPackageInfo> queryT = new LambdaQueryWrapper<TariffPackageInfo>();
		queryT.eq(TariffPackageInfo::getName,tpName);
		queryT.last("limit 1");
		TariffPackageInfo tpi = this.getOne(queryT);
		return tpi;
	}
	
}
