package com.kangjia.modules.service.suggest.service;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;

/**
 * @Description: saas化指标建议适用范围
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface ITsIndexResSaasService extends IService<TsIndexResSaas> {
	List<TsIndexResSaas> queryPageList(Map<String, Object> map);

	int queryPageListTotal(Map<String, Object> map);
    Integer queryMaxId();

	TsIndexResSaas queryByResId(Integer resId);
}
