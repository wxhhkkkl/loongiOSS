package com.kangjia.modules.service.neTypeReportver.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;
import com.kangjia.modules.service.neTypeReportver.mapper.NeTypeReportverMapper;
import com.kangjia.modules.service.neTypeReportver.service.INeTypeReportverService;

/**
 * @Description: 设备类型与报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Service
public class NeTypeReportverServiceImpl extends ServiceImpl<NeTypeReportverMapper, NeTypeReportver> implements INeTypeReportverService {
	
	@Override
	public List<NeTypeReportver> queryPageList(NeTypeReportver neTypeReportver) {
		return baseMapper.queryPageList(neTypeReportver);
	}

	@Override
	public int queryPageListTotal(NeTypeReportver neTypeReportver) {
		return baseMapper.queryPageListTotal(neTypeReportver);
	}

}
