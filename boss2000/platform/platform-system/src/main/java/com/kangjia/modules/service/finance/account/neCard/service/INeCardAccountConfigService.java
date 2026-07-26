package com.kangjia.modules.service.finance.account.neCard.service;

import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountConfig;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 4G卡结算配置
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface INeCardAccountConfigService extends IService<NeCardAccountConfig> {

	List<Map<String, Object>> queryPageList(Map<String,Object> map);

	int queryPageListCount(Map<String, Object> map);

	NeCardAccountConfig getNeCardAccountConfig(NeCardAccountConfig nac);

}
