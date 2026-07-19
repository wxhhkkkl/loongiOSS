package com.kangjia.modules.service.suggest.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.suggest.entity.TsRelationSaas;

/**
 * @Description: saas化指标建议关系
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface TsRelationSaasMapper extends BaseMapper<TsRelationSaas> {

	List<TsRelationSaas> queryList(TsRelationSaas tsRelationSaas);

}
