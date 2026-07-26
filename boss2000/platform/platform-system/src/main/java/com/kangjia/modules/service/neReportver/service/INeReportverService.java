package com.kangjia.modules.service.neReportver.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.modules.service.neReportver.entity.NeReportver;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;

/**
 * @Description: 报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface INeReportverService extends IService<NeReportver> {

	NeReportver getByName(String reportName);

	List<NeReportver> queryList(NeTypeReportver neTypeReportver);

}
