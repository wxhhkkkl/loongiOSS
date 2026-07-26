package com.kangjia.modules.service.erp.erpAckOrder.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kangjia.common.api.vo.PageData;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.HttpUtils;
import com.kangjia.common.util.oConvertUtils;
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
@RequestMapping("/erp/erpAckOrder")
public class ErpAckOrderController {
	@Autowired
	private IErpAckOrderService erpAckOrderService;
	@Autowired
	private ICompanyService companyService;
	@Value("${api.zhys.sendErpAckOrderMsg}")
	private String sendErpAckOrderMsg;
	

	/**
	  * 分页列表查询
	 * @param erpAckOrder
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="设备流确认单-分页列表查询", notes="设备流确认单-分页列表查询")
	@PostMapping(value = "/list")
	public Result<PageData> queryPageList(ErpAckOrder erpAckOrder,
									 @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<PageData> result = new Result<PageData>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("start", pageNo);
		map.put("limit", pageSize);
		Company company = companyService.getById(erpAckOrder.getCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		erpAckOrder.setHierarchy(company.getHierarchy());
		map.put("erpAckOrder",erpAckOrder);
		List<ErpAckOrder> pageList = erpAckOrderService.queryPageList(map);
		int queryTotal =erpAckOrderService.queryPageListCount(map);
		PageData pd = new PageData(pageList,queryTotal);
		result.setResult(pd);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param erpAckOrder
	 * @return
	 */
	@ApiOperation(value="设备流确认单-添加", notes="设备流确认单-添加")
	@PostMapping(value = "/add")
	public Result<ErpAckOrder> add(@RequestBody ErpAckOrder erpAckOrder) {
		Result<ErpAckOrder> result = new Result<ErpAckOrder>();
		try {
			erpAckOrderService.save(erpAckOrder);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param erpAckOrder
	 * @return
	 */
	@ApiOperation(value="设备流确认单-编辑", notes="设备流确认单-编辑")
	@PutMapping(value = "/edit")
	public Result<ErpAckOrder> edit(@RequestBody ErpAckOrder erpAckOrder) {
		Result<ErpAckOrder> result = new Result<ErpAckOrder>();
		ErpAckOrder erpAckOrderEntity = erpAckOrderService.getById(erpAckOrder.getOrderId());
		if(erpAckOrderEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = erpAckOrderService.updateById(erpAckOrder);
			if(ok) {
				result.success("修改成功!");
			}
		}
		
		return result;
	}


	 /**
	  *  发货/退货单确认
	  * @param erpAckOrder
	  * @return
	  */
	 @ApiOperation(value="发货/退货单确认通知", notes="发货/退货单确认通知")
	 @PostMapping(value = "/ackOrder")
	 public Result<ErpAckOrder> ackOrder(@RequestBody ErpAckOrder erpAckOrder) {
		 Result<ErpAckOrder> result = new Result<ErpAckOrder>();
		 ErpAckOrder erpAckOrderEntity = erpAckOrderService.getById(erpAckOrder.getOrderId());
		 if(erpAckOrderEntity==null) {
			 result.error500("未找到对应实体");
		 }else {
			 erpAckOrder.setUpdateDate(new Date());
			 erpAckOrder.setAckTime(new Date());
			 boolean ok = erpAckOrderService.updateById(erpAckOrder);
			 if(ok) {
				 erpAckOrderEntity = erpAckOrderService.getById(erpAckOrder.getOrderId());
				 Company belongCompany = companyService.getById(erpAckOrderEntity.getBelongCompanyId());
				 if(belongCompany.getUserplatId()!=null) {
					 HttpUtils.sendPostCard(sendErpAckOrderMsg, JSONObject.toJSONString(erpAckOrderEntity));
				 }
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
	@ApiOperation(value="设备流确认单-通过id删除", notes="设备流确认单-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			erpAckOrderService.removeById(id);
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
	@ApiOperation(value="设备流确认单-批量删除", notes="设备流确认单-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<ErpAckOrder> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<ErpAckOrder> result = new Result<ErpAckOrder>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.erpAckOrderService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="设备流确认单-通过id查询", notes="设备流确认单-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<ErpAckOrder> queryById(@RequestParam(name="id",required=true) String id) {
		Result<ErpAckOrder> result = new Result<ErpAckOrder>();
		ErpAckOrder erpAckOrder = erpAckOrderService.getById(id);
		if(erpAckOrder==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(erpAckOrder);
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
      QueryWrapper<ErpAckOrder> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              ErpAckOrder erpAckOrder = JSON.parseObject(deString, ErpAckOrder.class);
              queryWrapper = QueryGenerator.initQueryWrapper(erpAckOrder, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<ErpAckOrder> pageList = erpAckOrderService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "设备流确认单列表");
      mv.addObject(NormalExcelConstants.CLASS, ErpAckOrder.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("设备流确认单列表数据", "导出人:Jeecg", "导出信息"));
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
              List<ErpAckOrder> listErpAckOrders = ExcelImportUtil.importExcel(file.getInputStream(), ErpAckOrder.class, params);
              erpAckOrderService.saveBatch(listErpAckOrders);
              return Result.ok("文件导入成功！数据行数:" + listErpAckOrders.size());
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
