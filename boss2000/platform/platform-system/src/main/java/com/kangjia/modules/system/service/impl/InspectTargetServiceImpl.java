package com.kangjia.modules.system.service.impl;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.constant.CommonConstant;
import com.kangjia.modules.system.entity.InspectTarget;
import com.kangjia.modules.system.mapper.InspectTargetMapper;
import com.kangjia.modules.system.service.IInspectTargetService;

/**
 * @Description: qwqw
 * @Author: jeecg-boot
 * @Date:   2021-04-13
 * @Version: V1.0
 */
@Service
public class InspectTargetServiceImpl extends ServiceImpl<InspectTargetMapper, InspectTarget> implements IInspectTargetService {

    @Autowired
    private InspectTargetMapper inspectTargetMapper;
    @Override
    public InspectTarget queryByInspectName(String inspectName) {
        return inspectTargetMapper.queryByInspectName(inspectName);
    }
    /**
     * 一二三级指标使用name作为key的map集合
     */
    @Override
    public Map<Integer,InspectTarget> selectTarget2IdKeyMaps() {
    	LambdaQueryWrapper<InspectTarget> querySq = Wrappers.lambdaQuery();
    	querySq.eq(InspectTarget::getDelFlag, CommonConstant.DEL_FLAG_1);
    	List<InspectTarget> targetList = this.list(querySq);
    	Map<Integer,InspectTarget> map = new HashMap<Integer,InspectTarget>();
    	for(InspectTarget target:targetList) {
    		map.put(target.getTargetId(), target);
    	}
        return map;
    }
    
    @Override
    /**
     * 三级指标使用name作为key的map集合
     */
    public Map<String,InspectTarget> selectTarget2NameKeyMaps() {
    	
    	LambdaQueryWrapper<InspectTarget> querySq = Wrappers.lambdaQuery();
    	querySq.eq(InspectTarget::getDelFlag, CommonConstant.DEL_FLAG_1);
    	querySq.eq(InspectTarget::getInspectLevel, 3);
    	List<InspectTarget> targetList = this.list(querySq);
    	Map<String,InspectTarget> map = new HashMap<String,InspectTarget>();
    	for(InspectTarget target:targetList) {
    		map.put(target.getAnotherName(), target);
    	}
        return map;
    }
}
