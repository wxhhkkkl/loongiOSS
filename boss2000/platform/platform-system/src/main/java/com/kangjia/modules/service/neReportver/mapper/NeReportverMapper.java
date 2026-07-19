package com.kangjia.modules.service.neReportver.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.neReportver.entity.NeReportver;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;

/**
 * @Description: 报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface NeReportverMapper extends BaseMapper<NeReportver> {

	List<NeReportver> queryList(NeTypeReportver neReportver);

}
