package com.kangjia.modules.service.suggest.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;
import com.kangjia.modules.service.suggest.mapper.TsIndexResSaasMapper;
import com.kangjia.modules.service.suggest.service.ITsIndexResSaasService;

/**
 * @Description: saas化指标建议适用范围
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Service
public class TsIndexResSaasServiceImpl extends ServiceImpl<TsIndexResSaasMapper, TsIndexResSaas> implements ITsIndexResSaasService {

    @Autowired
    private TsIndexResSaasMapper tsIndexResSaasMapper;
    @Override
    public Integer queryMaxId() {
        return tsIndexResSaasMapper.queryMaxId();
    }
  
	@Override
	public List<TsIndexResSaas> queryPageList(Map<String, Object> map) {
		return tsIndexResSaasMapper.queryPageList(map);
	}

	@Override
	public int queryPageListTotal(Map<String, Object> map) {
		return tsIndexResSaasMapper.queryPageListTotal(map);
	}

	@Override
	public TsIndexResSaas queryByResId(Integer resId) {
		LambdaQueryWrapper<TsIndexResSaas> querySd = Wrappers.lambdaQuery();
		querySd.eq(TsIndexResSaas::getResId, resId);
		querySd.eq(TsIndexResSaas::getDelFlag, 1);
		querySd.last("limit 1");
		return this.getOne(querySd);
	}
}
