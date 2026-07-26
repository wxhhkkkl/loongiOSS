package com.kangjia.modules.service.erp.erpStockRecord.service;

import com.kangjia.modules.service.erp.erpStockRecord.entity.ErpStockRecord;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: ERP发货/退货记录
 * @Author: jeecg-boot
 * @Date:   2021-07-23
 * @Version: V1.0
 */
public interface IErpStockRecordService extends IService<ErpStockRecord> {

	List<ErpStockRecord> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
