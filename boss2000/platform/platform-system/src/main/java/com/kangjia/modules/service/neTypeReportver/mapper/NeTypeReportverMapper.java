package com.kangjia.modules.service.neTypeReportver.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;

/**
 * @Description: 设备类型与报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface NeTypeReportverMapper extends BaseMapper<NeTypeReportver> {

	List<NeTypeReportver> queryPageList(NeTypeReportver neTypeReportver);

	int queryPageListTotal(NeTypeReportver neTypeReportver);

}
