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
@RequestMapping("/openApi/erp/sendOrder")
public class ErpSendOrderController {
	@Autowired
	private IErpAckOrderService erpAckOrderService;
	@Autowired
	private ICompanyService companyService;

	 /**
	  *   添加
	  * @param
	  * @return
	  */
	 @ApiOperation(value="设备发货单生成", notes="设备发货单生成")
	 @PostMapping(value = "/addSendOrderInfo")
	 public Result<Object> addSendOrderInfo(@RequestBody ErpAckOrder erpAckOrder) {
		 log.info("设备发货申请单生成 erpAckOrder="+erpAckOrder);
		 Result<Object> result = new Result<Object>();
		 if (erpAckOrder.getBelongCompanyId() == null){
			 return result.error500("合作机构ID不能为空");
		 }
		 if (erpAckOrder.getCompanyName() == null){
			 log.error("企业信息不可为空："+erpAckOrder.getCompanyName());
			 return result.error500("企业名称不可为空");
		 }
		 if (erpAckOrder.getDeviceNum() == null){
			 return result.error500("设备台数不能为空");
		 }
//		 if (erpAckOrder.getAddress() == null){
//			 result.error500("收件地址不能为空");
//		 }
//		 if (erpAckOrder.getManagerPhone() == null){
//			 result.error500("收件人手机号不能为空");
//		 }
//		 if (erpAckOrder.getManager() == null){
//			 result.error500("收件人不能为空");
//		 }
		try {
			Company company = companyService.getById(erpAckOrder.getBelongCompanyId());
			if (company == null){
				log.error("未查到该企业信息："+erpAckOrder.getBelongCompanyId());
				return result.error500("未查到该企业信息");
				
			}
			erpAckOrder.setBelongHierarchy(company.getHierarchy());
			erpAckOrder.setReverseType(3);//发货
			Company com = dealCompanyName(company.getHierarchy(), erpAckOrder.getBelongCompanyId(),erpAckOrder.getCompanyName(),erpAckOrder);
			if(com==null) {
				log.error("未查到企业信息["+erpAckOrder.getCompanyName()+"]");
				return result.error500("未查到企业信息["+erpAckOrder.getCompanyName()+"]");
			}
			erpAckOrder.setCompanyId(com.getCompanyId());
			erpAckOrder.setHierarchy(com.getHierarchy());
			if (StringUtils.isNotBlank(erpAckOrder.getShopName())){
				//门店不为空时，企业名称也不能为空
				Company shop = dealCompanyName(com.getHierarchy(), com.getCompanyId(),erpAckOrder.getShopName(),erpAckOrder);
				if(shop==null) {
					log.error("未查到门店信息["+erpAckOrder.getShopName()+"]");
					return result.error500("未查到门店信息["+erpAckOrder.getShopName()+"]");
				}
				erpAckOrder.setShopId(com.getCompanyId());
				erpAckOrder.setShopHierarchy(com.getHierarchy());
			}
			boolean isSave = erpAckOrderService.addErpAckOrder(erpAckOrder);
			if (isSave) {
				result.success("操作成功");
				Map<String, String> map = new HashMap<String, String>();
				map.put("orderNo", erpAckOrder.getOrderNo());
				result.setResult(map);
			} else {
				result.error500("设备发货单生成失败");
			}
		}catch (Exception e){
			log.error("设备发货单生成异常",e);
			result.error500("设备发货单生成异常");
		}
		return result;
	 }

	public Company dealCompanyName(String pHierarchy, Integer pCompanyId,String companyName,ErpAckOrder eao) throws Exception {
		Company com = companyService.getCompanyByNameAndHierarchy(pHierarchy,companyName);
		if (com == null){
			com = new Company();
			com.setCompanyName(companyName);
			com.setPCompanyId(pCompanyId);
			com.setRemark("机构API-发货");
			com.setCreateUser("机构API");
			com.setCompanyAddress(eao.getAddress());
			com.setConnectUser(eao.getManager());
			com.setConnectMobile(eao.getManagerPhone());
			boolean isSave = companyService.addCompany(com);
			if(!isSave) {
				log.error("保存机构["+companyName+"]失败");
				throw new Exception("保存机构["+companyName+"]失败");
			}
			com = companyService.getById(com.getCompanyId());
		}else {
			companyService.sendAddCompany2Zhys(com);
		}
		
		return com;
	}
}
