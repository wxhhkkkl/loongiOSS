package com.kangjia.modules.service.erp.erpChangeNeOrder.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.erp.erpChangeNeOrder.entity.ErpChangeNeOrder;

/**
 * @Description: ERP设备分销记录单
 * @Author: jeecg-boot
 * @Date:   2021-07-08
 * @Version: V1.0
 */
public interface ErpChangeNeOrderMapper extends BaseMapper<ErpChangeNeOrder> {

	List<ErpChangeNeOrder> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
