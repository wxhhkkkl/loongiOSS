package com.kangjia.modules.service.suggest.service;

import com.kangjia.modules.service.suggest.entity.TsRelationSaas;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: saas化指标建议关系
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface ITsRelationSaasService extends IService<TsRelationSaas> {

	List<TsRelationSaas> queryList(TsRelationSaas tsRelationSaas);

}
