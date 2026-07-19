package com.kangjia.modules.service.suggest.service;

import com.kangjia.modules.service.suggest.entity.TsRelation;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-20
 * @Version: V1.0
 */
public interface ITsRelationService extends IService<TsRelation> {

	List<TsRelation> queryList(TsRelation tsRelation);

}
