package com.kangjia.modules.service.erp.erpChangeNeOrder.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kangjia.common.api.vo.PageData;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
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
 * @Date:   2021-07-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags="ERP设备分销记录单")
@RestController
@RequestMapping("/erp/erpChangeNeOrder")
public class ErpChangeNeOrderController {
	@Autowired
	private IErpChangeNeOrderService erpChangeNeOrderService;
	@Autowired
	private ICompanyService iCompanyService;
	@Autowired
	private INeService neService;
	/**
	  * 分页列表查询
	 * @param erpChangeNeOrder
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="设备分销记录单-分页列表查询", notes="设备分销记录单-分页列表查询")
	@PostMapping(value = "/list")
	public Result<PageData> queryPageList(ErpChangeNeOrder erpChangeNeOrder,
									 @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<PageData> result = new Result<PageData>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("start",pageNo);
		map.put("limit", pageSize);
		Company company = iCompanyService.getById(erpChangeNeOrder.getNewCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		erpChangeNeOrder.setNewCompanyHierarchy(company.getHierarchy());
		map.put("erpChangeNeOrder",erpChangeNeOrder);
		List<ErpChangeNeOrder> pageList = erpChangeNeOrderService.queryPageList(map);
		int queryTotal =erpChangeNeOrderService.queryPageListCount(map);
		PageData pd = new PageData(pageList,queryTotal);
		result.setResult(pd);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param erpChangeNeOrder
	 * @return
	 */
	@AutoLog(value = "ERP设备分销记录单-添加")
	@ApiOperation(value="ERP设备分销记录单-添加", notes="ERP设备分销记录单-添加")
	@PostMapping(value = "/add")
	public Result<ErpChangeNeOrder> add(@RequestBody ErpChangeNeOrder erpChangeNeOrder) {
		Result<ErpChangeNeOrder> result = new Result<ErpChangeNeOrder>();
		try {
			erpChangeNeOrderService.save(erpChangeNeOrder);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}

	 @ApiOperation(value="设备更换门店", notes="设备更换门店")
	 @PostMapping(value = "/replaceNeSubCompany")
	 public Result<Object> replaceNeSubCompany(@RequestBody ErpChangeNeOrder erpChangeNeOrder) {
		 Result<Object> result = new Result<Object>();
		 Integer belongCompanyId = erpChangeNeOrder.getBelongCompanyId();
		 if (belongCompanyId == null){
			 result.error500("代理商ID不能为空！");
		 }
		 Company company = iCompanyService.getById(belongCompanyId);
		 if (company == null){
		 	result.error500("未查到该企业信息");
		 }

		 if (StringUtils.isNotBlank(erpChangeNeOrder.getNewCompanyName()) && StringUtils.isBlank(erpChangeNeOrder.getNewShopName())){
			 Company com = iCompanyService.getCompanyByNameAndHierarchy(company.getHierarchy(), erpChangeNeOrder.getNewCompanyName());
			 if (com == null){
				 com = new Company();
				 com.setCompanyName(erpChangeNeOrder.getNewCompanyName());
				 Integer companyId = iCompanyService.callprcGetSequence();
				 com.setCompanyId(companyId);
				 com.setPCompanyId(company.getCompanyId());
				 iCompanyService.save(com);
				 //更改设备信息
				 Ne ne = neService.getNeByHierarchyAndNum(company.getHierarchy(),erpChangeNeOrder.getSnNum());
				 if (ne == null){
					 result.error500("未查询到该设备信息");
				 }
				 erpChangeNeOrder.setOldCompanyId(ne.getCompanyId());
				 erpChangeNeOrder.setOldHierarchy(ne.getHierarchy());
				 erpChangeNeOrder.setNewCompanyId(com.getCompanyId());
				 erpChangeNeOrder.setNewCompanyHierarchy(com.getHierarchy());
				 ne.setCompanyId(com.getCompanyId());
				 ne.setHierarchy(com.getHierarchy());
				 neService.updateById(ne);
			 }else {
				 Ne ne = neService.getNeByHierarchyAndNum(company.getHierarchy(),erpChangeNeOrder.getSnNum());
				 erpChangeNeOrder.setOldCompanyId(ne.getCompanyId());
				 erpChangeNeOrder.setOldHierarchy(ne.getHierarchy());
				 erpChangeNeOrder.setNewCompanyId(com.getCompanyId());
				 erpChangeNeOrder.setNewCompanyHierarchy(com.getHierarchy());
				 ne.setCompanyId(com.getCompanyId());
				 ne.setHierarchy(com.getHierarchy());
				 neService.updateById(ne);
			 }
		 }else if (StringUtils.isNotBlank(erpChangeNeOrder.getNewCompanyName()) && StringUtils.isNotBlank(erpChangeNeOrder.getNewShopName())){
			 Company com = iCompanyService.getCompanyByNameAndHierarchy(company.getHierarchy(), erpChangeNeOrder.getNewShopName());
			 if (com == null){
				 com = new Company();
				 com.setCompanyName(erpChangeNeOrder.getNewShopName());
				 Integer companyId = iCompanyService.callprcGetSequence();
				 com.setCompanyId(companyId);
				 com.setPCompanyId(company.getCompanyId());
				 iCompanyService.save(com);
				 //更改设备信息
				 Ne ne = neService.getNeByHierarchyAndNum(company.getHierarchy(),erpChangeNeOrder.getSnNum());
				 if (ne == null){
					 result.error500("未查询到该设备信息");
				 }
				 erpChangeNeOrder.setOldCompanyId(ne.getCompanyId());
				 erpChangeNeOrder.setOldHierarchy(ne.getHierarchy());
				 erpChangeNeOrder.setNewCompanyId(com.getCompanyId());
				 erpChangeNeOrder.setNewCompanyHierarchy(com.getHierarchy());
				 ne.setCompanyId(com.getCompanyId());
				 ne.setHierarchy(com.getHierarchy());
				 neService.updateById(ne);
			 }else {
				 Ne ne = neService.getNeByHierarchyAndNum(company.getHierarchy(),erpChangeNeOrder.getSnNum());
				 erpChangeNeOrder.setOldCompanyId(ne.getCompanyId());
				 erpChangeNeOrder.setOldHierarchy(ne.getHierarchy());
				 erpChangeNeOrder.setNewCompanyId(com.getCompanyId());
				 erpChangeNeOrder.setNewCompanyHierarchy(com.getHierarchy());
				 ne.setCompanyId(com.getCompanyId());
				 ne.setHierarchy(com.getHierarchy());
				 neService.updateById(ne);
			 }

		 }

		//插入ERP设备分销记录单
		 erpChangeNeOrderService.save(erpChangeNeOrder);

		 return result;
	 }
	
	/**
	  *  编辑
	 * @param erpChangeNeOrder
	 * @return
	 */
	@AutoLog(value = "ERP设备分销记录单-编辑")
	@ApiOperation(value="ERP设备分销记录单-编辑", notes="ERP设备分销记录单-编辑")
	@PutMapping(value = "/edit")
	public Result<ErpChangeNeOrder> edit(@RequestBody ErpChangeNeOrder erpChangeNeOrder) {
		Result<ErpChangeNeOrder> result = new Result<ErpChangeNeOrder>();
		ErpChangeNeOrder erpChangeNeOrderEntity = erpChangeNeOrderService.getById(erpChangeNeOrder.getChangeOrderId());
		if(erpChangeNeOrderEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = erpChangeNeOrderService.updateById(erpChangeNeOrder);
			//TODO 返回false说明什么？
			if(ok) {
				result.success("修改成功!");
			}
		}
		
		return result;
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
	@AutoLog(value = "ERP设备分销记录单-通过id删除")
	@ApiOperation(value="ERP设备分销记录单-通过id删除", notes="ERP设备分销记录单-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			erpChangeNeOrderService.removeById(id);
		} catch (Exception e) {
			log.error("删除失败",e.getMessage());
			return Result.error("删除失败!");
		}
		return Result.ok("删除成功!");
	}
	
	/**
	  *  批量删除
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "ERP设备分销记录单-批量删除")
	@ApiOperation(value="ERP设备分销记录单-批量删除", notes="ERP设备分销记录单-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<ErpChangeNeOrder> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<ErpChangeNeOrder> result = new Result<ErpChangeNeOrder>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.erpChangeNeOrderService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	 * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "ERP设备分销记录单-通过id查询")
	@ApiOperation(value="ERP设备分销记录单-通过id查询", notes="ERP设备分销记录单-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<ErpChangeNeOrder> queryById(@RequestParam(name="id",required=true) String id) {
		Result<ErpChangeNeOrder> result = new Result<ErpChangeNeOrder>();
		ErpChangeNeOrder erpChangeNeOrder = erpChangeNeOrderService.getById(id);
		if(erpChangeNeOrder==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(erpChangeNeOrder);
			result.setSuccess(true);
		}
		return result;
	}

  /**
      * 导出excel
   *
   * @param request
   * @param response
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, HttpServletResponse response) {
      // Step.1 组装查询条件
      QueryWrapper<ErpChangeNeOrder> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              ErpChangeNeOrder erpChangeNeOrder = JSON.parseObject(deString, ErpChangeNeOrder.class);
              queryWrapper = QueryGenerator.initQueryWrapper(erpChangeNeOrder, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<ErpChangeNeOrder> pageList = erpChangeNeOrderService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "ERP设备分销记录单列表");
      mv.addObject(NormalExcelConstants.CLASS, ErpChangeNeOrder.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("ERP设备分销记录单列表数据", "导出人:Jeecg", "导出信息"));
      mv.addObject(NormalExcelConstants.DATA_LIST, pageList);
      return mv;
  }

  /**
      * 通过excel导入数据
   *
   * @param request
   * @param response
   * @return
   */
  @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
  public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
      MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
      Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
      for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
          MultipartFile file = entity.getValue();// 获取上传文件对象
          ImportParams params = new ImportParams();
          params.setTitleRows(2);
          params.setHeadRows(1);
          params.setNeedSave(true);
          try {
              List<ErpChangeNeOrder> listErpChangeNeOrders = ExcelImportUtil.importExcel(file.getInputStream(), ErpChangeNeOrder.class, params);
              erpChangeNeOrderService.saveBatch(listErpChangeNeOrders);
              return Result.ok("文件导入成功！数据行数:" + listErpChangeNeOrders.size());
          } catch (Exception e) {
              log.error(e.getMessage(),e);
              return Result.error("文件导入失败:"+e.getMessage());
          } finally {
              try {
                  file.getInputStream().close();
              } catch (IOException e) {
                  e.printStackTrace();
              }
          }
      }
      return Result.ok("文件导入失败！");
  }

}
