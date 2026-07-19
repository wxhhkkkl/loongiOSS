package com.kangjia.modules.service.finance.account.neCard.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountConfig;
import com.kangjia.modules.service.finance.account.neCard.mapper.NeCardAccountConfigMapper;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountConfigService;

/**
 * @Description: 4G卡结算配置
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Service
public class NeCardAccountConfigServiceImpl extends ServiceImpl<NeCardAccountConfigMapper, NeCardAccountConfig> implements INeCardAccountConfigService {
	@Autowired
	private NeCardAccountConfigMapper neCardAccountConfigMapper;
	@Override
	public List<Map<String, Object>> queryPageList(Map<String,Object> map) {
		return neCardAccountConfigMapper.queryPageList(map);
	}
	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return neCardAccountConfigMapper.queryPageListCount(map);
	}
	
	@Override
	public NeCardAccountConfig getNeCardAccountConfig(NeCardAccountConfig nac) {
		LambdaQueryWrapper<NeCardAccountConfig> query = new LambdaQueryWrapper<NeCardAccountConfig>();
		query.eq(NeCardAccountConfig::getSnNum,nac.getSnNum());
		query.last("limit 1");
		NeCardAccountConfig ne = this.getOne(query);
		return ne;
	}
	
	

}
