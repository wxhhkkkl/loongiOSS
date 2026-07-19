package com.kangjia.modules.service.neReportver.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.neReportver.entity.NeReportver;
import com.kangjia.modules.service.neReportver.mapper.NeReportverMapper;
import com.kangjia.modules.service.neReportver.service.INeReportverService;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;

/**
 * @Description: 报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Service
public class NeReportverServiceImpl extends ServiceImpl<NeReportverMapper, NeReportver> implements INeReportverService {

	@Override
	public NeReportver getByName(String reportName) {
		LambdaQueryWrapper<NeReportver> queryT = new LambdaQueryWrapper<NeReportver>();
		queryT.eq(NeReportver::getReportName,reportName);
		queryT.last("limit 1");
		NeReportver nr = this.getOne(queryT);
		return nr;
	}

	@Override
	public List<NeReportver> queryList(NeTypeReportver neReportver) {
		return baseMapper.queryList(neReportver);
	}
}
