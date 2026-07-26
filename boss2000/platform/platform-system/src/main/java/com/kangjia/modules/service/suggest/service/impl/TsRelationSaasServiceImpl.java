package com.kangjia.modules.service.suggest.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.suggest.entity.TsRelationSaas;
import com.kangjia.modules.service.suggest.mapper.TsRelationSaasMapper;
import com.kangjia.modules.service.suggest.service.ITsRelationSaasService;

/**
 * @Description: saas化指标建议关系
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Service
public class TsRelationSaasServiceImpl extends ServiceImpl<TsRelationSaasMapper, TsRelationSaas> implements ITsRelationSaasService {
	@Autowired
	private TsRelationSaasMapper tsrelationSaasMapper;
	@Override
	public List<TsRelationSaas> queryList(TsRelationSaas tsRelationSaas) {
		return tsrelationSaasMapper.queryList(tsRelationSaas);
	}

}
