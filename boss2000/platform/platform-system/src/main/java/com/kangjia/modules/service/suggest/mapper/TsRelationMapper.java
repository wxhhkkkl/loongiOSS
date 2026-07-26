package com.kangjia.modules.service.suggest.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.suggest.entity.TsRelation;

/**
 * @Description: 指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-20
 * @Version: V1.0
 */
public interface TsRelationMapper extends BaseMapper<TsRelation> {

	List<TsRelation> queryList(TsRelation tsRelation);

}
