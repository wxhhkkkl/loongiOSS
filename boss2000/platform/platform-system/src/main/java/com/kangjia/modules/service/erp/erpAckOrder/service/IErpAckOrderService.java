package com.kangjia.modules.service.erp.erpAckOrder.service;

import com.kangjia.modules.service.erp.erpAckOrder.entity.ErpAckOrder;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 设备流确认单
 * @Author: jeecg-boot
 * @Date:   2021-06-25
 * @Version: V1.0
 */
public interface IErpAckOrderService extends IService<ErpAckOrder> {

	List<ErpAckOrder> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);
	/**
	  * 添加发货/退货单，业务添加
	 * @param erpAckOrder
	 * @return
	 */
	boolean addErpAckOrder(ErpAckOrder erpAckOrder);

}
