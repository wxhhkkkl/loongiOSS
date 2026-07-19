package com.kangjia.modules.openApi.erp.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.erp.erpAckOrder.entity.ErpAckOrder;
import com.kangjia.modules.service.erp.erpAckOrder.service.IErpAckOrderService;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.service.INeService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 设备流确认单
 * @Author: jeecg-boot
 * @Date:   2021-06-25
 * @Version: V1.0
 */
@Slf4j
@Api(tags="设备流确认单")
@RestController
@RequestMapping("/openApi/erp/returnOrder")
public class ErpReturnOrderController {
	@Autowired
	private IErpAckOrderService erpAckOrderService;
	@Autowired
	private ICompanyService companyService;
	@Autowired
	private INeService neService;

	 @ApiOperation(value="设备退货单生成", notes="设备退货单生成")
	 @PostMapping(value = "/addReturnOrderInfo")
	 public Result<Object> addReturnOrderInfo(@RequestBody ErpAckOrder erpAckOrder) {
		 log.info("设备退货申请单生成 erpAckOrder="+erpAckOrder);
		 Result<Object> result = new Result<Object>();
		 if (erpAckOrder.getBelongCompanyId() == null){
			 return result.error500("合作机构ID不能为空");
		 }
		 if (erpAckOrder.getSnNum() == null){
			 return result.error500("设备SN不能为空");
		 }
		 try {
			 Company company = companyService.getById(erpAckOrder.getBelongCompanyId());
			 if (company == null){
				 return result.error500("未查到该企业信息");
			 }
			 Ne ne = neService.getNeByHierarchyAndNum(company.getHierarchy(), erpAckOrder.getSnNum());
			 if(ne==null) {
				 return result.error500("未查到该设备信息");
			 }
			 erpAckOrder.setBelongHierarchy(company.getHierarchy());
			 erpAckOrder.setReverseType(1);//退货
			 if (StringUtils.isNotBlank(erpAckOrder.getCompanyName())){
				 Company com = companyService.getCompanyByNameAndHierarchy(company.getHierarchy(), erpAckOrder.getCompanyName());
				 if (com != null){
					 erpAckOrder.setCompanyId(com.getCompanyId());
					 erpAckOrder.setHierarchy(com.getHierarchy());
					 if (StringUtils.isNotBlank(erpAckOrder.getShopName())){
						 Company shop = companyService.getCompanyByNameAndHierarchy(com.getHierarchy(), erpAckOrder.getShopName());
						 if (shop != null){
							 erpAckOrder.setShopId(shop.getCompanyId());
							 erpAckOrder.setShopHierarchy(shop.getHierarchy());
						 }
					 }
				 }
			 }
			 
			 boolean isSave = erpAckOrderService.addErpAckOrder(erpAckOrder);
			
			 if(isSave) {
				 result.success("操作成功");
				 Map<String,String> map = new HashMap<String,String>();
				 map.put("orderNo", erpAckOrder.getOrderNo());
				 result.setResult(map);
			 }else {
				 result.error500("操作失败");
			 }
		 }catch (Exception e){
			 log.error("设备退货单生成失败",e);
			 result.error500("设备退货单生成失败");
		 }
		 return result;
	 }

}
