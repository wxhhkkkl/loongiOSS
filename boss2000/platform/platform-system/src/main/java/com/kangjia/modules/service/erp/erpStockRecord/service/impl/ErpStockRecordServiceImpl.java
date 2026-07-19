package com.kangjia.modules.service.erp.erpStockRecord.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.erp.erpStockRecord.entity.ErpStockRecord;
import com.kangjia.modules.service.erp.erpStockRecord.mapper.ErpStockRecordMapper;
import com.kangjia.modules.service.erp.erpStockRecord.service.IErpStockRecordService;

/**
 * @Description: ERP发货/退货记录
 * @Author: jeecg-boot
 * @Date:   2021-07-23
 * @Version: V1.0
 */
@Service
public class ErpStockRecordServiceImpl extends ServiceImpl<ErpStockRecordMapper, ErpStockRecord> implements IErpStockRecordService {

	@Override
	public List<ErpStockRecord> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return baseMapper.queryPageListCount(map);
	}
}
