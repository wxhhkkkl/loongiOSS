package com.kangjia.modules.openApi.erp.controller;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.erp.erpChangeNeOrder.entity.ErpChangeNeOrder;
import com.kangjia.modules.service.erp.erpChangeNeOrder.service.IErpChangeNeOrderService;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.service.INeService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: ERP设备分销记录单
 * @Author: nz
 * @Date: 2021-07-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "ERP设备分销记录单")
@RestController
@RequestMapping("/openApi/erp/erpChangeNeOrder")
public class ErpChangeNeController {
	@Autowired
	private IErpChangeNeOrderService erpChangeNeOrderService;
	@Autowired
	private ICompanyService companyService;
	@Autowired
	private INeService neService;

	@ApiOperation(value = "设备更换门店", notes = "设备更换门店")
	@PostMapping(value = "/replaceNeSubCompany")
	public Result<Object> replaceNeSubCompany(@RequestBody ErpChangeNeOrder erpChangeNeOrder) {
		Result<Object> result = new Result<Object>();
		log.info("接收设备更换门店消息：erpChangeNeOrder=" + erpChangeNeOrder);
		try {
			if (erpChangeNeOrder == null) {
				return result.error500("参数不可为空！");
			}
			Integer belongCompanyId = erpChangeNeOrder.getBelongCompanyId();
			if (belongCompanyId == null) {
				return result.error500("合作机构ID不能为空！");
			}

			String newCompanyName = erpChangeNeOrder.getNewCompanyName();
			if (newCompanyName == null) {
				return result.error500("企业名称不可为空！");
			}
			Company bCompany = companyService.getById(belongCompanyId);
			if (bCompany == null) {
				return result.error500("未查到该企业信息");
			}
			Ne neInDb = neService.getNeByHierarchyAndNum(bCompany.getHierarchy(), erpChangeNeOrder.getSnNum());
			if (neInDb == null) {
				return result.error500("未查询到该设备信息");
			}
			Ne updateNe = dealNe(erpChangeNeOrder, neInDb);
			
			erpChangeNeOrder.setBelongHierarchy(bCompany.getHierarchy());
			// 新企业
			Company newCompany = dealCompanyName(bCompany.getHierarchy(), belongCompanyId, newCompanyName, erpChangeNeOrder);
			dealErpChangeNeOrder(erpChangeNeOrder, newCompany, neInDb);
			//新门店
			if (StringUtils.isNotBlank(erpChangeNeOrder.getNewShopName())) {
				Company shop = dealCompanyName(newCompany.getHierarchy(), newCompany.getCompanyId(), erpChangeNeOrder.getNewShopName(), erpChangeNeOrder);
				erpChangeNeOrder.setNewShopId(shop.getCompanyId());
				erpChangeNeOrder.setNewShopHierarchy(shop.getHierarchy());
				updateNe.setCompanyId(shop.getCompanyId());
				updateNe.setDeviceName(erpChangeNeOrder.getNewShopName());
			} else {
				updateNe.setCompanyId(newCompany.getCompanyId());
			}
			boolean isSave = neService.updateById(updateNe);
			if (!isSave) {
				return result.error500("操作失败 ne");
			}
			// 插入ERP设备分销记录单
			isSave = erpChangeNeOrderService.save(erpChangeNeOrder);
			if (!isSave) {
				return result.error500("操作失败 erpChangeNeOrder");
			}
		} catch (Exception e) {
			log.error("设备更换门店错误", e);
			return result.error500("异常错误：" + e.getMessage());
		}
		return result.success("操作成功");
	}
	
	public Company dealCompanyName(String pHierarchy, Integer pCompanyId,String companyName,ErpChangeNeOrder eao) throws Exception {
		Company com = companyService.getCompanyByNameAndHierarchy(pHierarchy,companyName);
		if (com == null){
			com = new Company();
			com.setCompanyName(companyName);
			com.setPCompanyId(pCompanyId);
			com.setRemark("机构API-换货");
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
	

	public void dealErpChangeNeOrder(ErpChangeNeOrder erpChangeNeOrder, Company company, Ne ne) {
		erpChangeNeOrder.setOldCompanyId(ne.getCompanyId());
		erpChangeNeOrder.setOldHierarchy(ne.getHierarchy());
		Date date = new Date();
		erpChangeNeOrder.setCreateDate(date);
		if (erpChangeNeOrder.getOrderTime() == null) {
			erpChangeNeOrder.setOrderTime(date);
		}
		erpChangeNeOrder.setNewCompanyId(company.getCompanyId());
		erpChangeNeOrder.setNewCompanyHierarchy(company.getHierarchy());
	}

	public Ne dealNe(ErpChangeNeOrder erpChangeNeOrder, Ne neInDb) {
		Ne updateNe = new Ne();
		updateNe.setNeId(neInDb.getNeId());
		if (erpChangeNeOrder.getManager() != null) {
			updateNe.setManager(erpChangeNeOrder.getManager());
			updateNe.setManagerPhone(erpChangeNeOrder.getManagerPhone());
		}
		if (erpChangeNeOrder.getAddress() != null) {
			updateNe.setAddress(erpChangeNeOrder.getAddress());
		}
		updateNe.setUpdateDate(new Date());
		updateNe.setUpdateBy(erpChangeNeOrder.getBelongCompanyId());
		return updateNe;
	}

}
