package com.kangjia.modules.service.erp.erpSupplier.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.erp.erpSupplier.service.ISupplierService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description:ERP控制层
 * @Author: nz
 * @Date:   2021-06-25
 * @Version: V1.0
 */
@Slf4j
@Api(tags="ERP厂商控制器")
@RestController
@RequestMapping("/erp/erpSupplier")
public class ErpSupplierController {
	@Autowired
	private ISupplierService supplierService;
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="获取添加客户ID", notes="获取添加客户ID")
	@GetMapping(value = "/getCustomerId")
	public Result<Object> getCustomerId() {
		supplierService.getCustomerId();
		return Result.ok();
	}


}
