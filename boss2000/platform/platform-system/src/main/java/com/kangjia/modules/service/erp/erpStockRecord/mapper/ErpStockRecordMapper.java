package com.kangjia.modules.service.erp.erpStockRecord.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.erp.erpStockRecord.entity.ErpStockRecord;

/**
 * @Description: ERP发货/退货记录
 * @Author: jeecg-boot
 * @Date:   2021-07-23
 * @Version: V1.0
 */
public interface ErpStockRecordMapper extends BaseMapper<ErpStockRecord> {

	List<ErpStockRecord> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
