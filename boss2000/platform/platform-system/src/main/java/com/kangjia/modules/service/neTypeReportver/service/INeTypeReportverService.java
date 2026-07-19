package com.kangjia.modules.service.neTypeReportver.service;

import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 设备类型与报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface INeTypeReportverService extends IService<NeTypeReportver> {

	List<NeTypeReportver> queryPageList(NeTypeReportver neTypeReportver);

	int queryPageListTotal(NeTypeReportver neTypeReportver);

}
