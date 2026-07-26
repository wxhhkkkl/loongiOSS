package com.kangjia.modules.service.suggest.mapper;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;

/**
 * @Description: saas化指标建议适用范围
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Component
public interface TsIndexResSaasMapper extends BaseMapper<TsIndexResSaas> {

	List<TsIndexResSaas> queryPageList(Map<String, Object> map);

	int queryPageListTotal(Map<String, Object> map);
	
    Integer queryMaxId();


}
