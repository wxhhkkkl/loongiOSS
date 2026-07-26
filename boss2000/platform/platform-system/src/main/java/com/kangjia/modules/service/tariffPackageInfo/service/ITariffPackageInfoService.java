package com.kangjia.modules.service.tariffPackageInfo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.modules.service.tariffPackageInfo.entity.TariffPackageInfo;

/**
 * @Description: 套餐
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface ITariffPackageInfoService extends IService<TariffPackageInfo> {

	TariffPackageInfo getByName(String tpName);

}
