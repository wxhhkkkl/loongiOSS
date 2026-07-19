package com.kangjia.modules.service.erp.erpAckOrder.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.erp.erpAckOrder.entity.ErpAckOrder;

/**
 * @Description: 设备流确认单
 * @Author: jeecg-boot
 * @Date:   2021-06-25
 * @Version: V1.0
 */
public interface ErpAckOrderMapper extends BaseMapper<ErpAckOrder> {

	List<ErpAckOrder> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
