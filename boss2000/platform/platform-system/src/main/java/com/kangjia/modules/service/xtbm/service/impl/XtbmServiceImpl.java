package com.kangjia.modules.service.xtbm.service.impl;

import com.kangjia.modules.service.xtbm.entity.Xtbm;
import com.kangjia.modules.service.xtbm.mapper.XtbmMapper;
import com.kangjia.modules.service.xtbm.service.IXtbmService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 字典
 * @Author: jeecg-boot
 * @Date:   2020-12-09
 * @Version: V1.0
 */
@Service
public class XtbmServiceImpl extends ServiceImpl<XtbmMapper, Xtbm> implements IXtbmService {
	@Override
	public Xtbm getByName(String name,String groupId) {
		LambdaQueryWrapper<Xtbm> queryT = new LambdaQueryWrapper<Xtbm>();
		queryT.eq(Xtbm::getName,name);
		queryT.eq(Xtbm::getGroupId, groupId);
		queryT.last("limit 1");
		return this.getOne(queryT);
	}
	
	@Override
	public Xtbm queryByGroupId(String groupId,Integer id) {
		return baseMapper.queryByGroupId(groupId,id);
	}


}
