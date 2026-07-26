package com.kangjia.modules.service.suggest.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.suggest.entity.TsRelation;
import com.kangjia.modules.service.suggest.mapper.TsRelationMapper;
import com.kangjia.modules.service.suggest.service.ITsRelationService;

/**
 * @Description: 指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-20
 * @Version: V1.0
 */
@Service
public class TsRelationServiceImpl extends ServiceImpl<TsRelationMapper, TsRelation> implements ITsRelationService {
	@Autowired
	private TsRelationMapper tsrelationMapper;
	@Override
	public List<TsRelation> queryList(TsRelation tsRelation) {
		return tsrelationMapper.queryList(tsRelation);
	}
}
