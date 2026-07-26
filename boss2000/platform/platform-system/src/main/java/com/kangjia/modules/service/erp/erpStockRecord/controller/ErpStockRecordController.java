package com.kangjia.modules.service.erp.erpStockRecord.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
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
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.erp.erpStockRecord.entity.ErpStockRecord;
import com.kangjia.modules.service.erp.erpStockRecord.service.IErpStockRecordService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: ERP发货/退货记录
 * @Author: jeecg-boot
 * @Date:   2021-07-23
 * @Version: V1.0
 */
@Slf4j
@Api(tags="ERP发货/退货记录")
@RestController
@RequestMapping("/erp/erpStockRecord")
public class ErpStockRecordController {
	@Autowired
	private IErpStockRecordService erpStockRecordService;
	@Autowired
	private ICompanyService companyService;
	/**
	  * 分页列表查询
	 * @param erpStockRecord
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="ERP发货/退货记录-分页列表查询", notes="ERP发货/退货记录-分页列表查询")
	@PostMapping(value = "/list")
	public Result<PageData> queryPageList(ErpStockRecord erpStockRecord,
			 @RequestParam(name="start", defaultValue="0") Integer pageNo,
			  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<PageData> result = new Result<PageData>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("start", pageNo);
		map.put("limit", pageSize);
		Company company = companyService.getById(erpStockRecord.getCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		erpStockRecord.setHierarchy(company.getHierarchy());
		map.put("erpStockRecord",erpStockRecord);
		List<ErpStockRecord> pageList = erpStockRecordService.queryPageList(map);
		int queryTotal =erpStockRecordService.queryPageListCount(map);
		PageData pd = new PageData(pageList,queryTotal);
		result.setResult(pd);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param erpStockRecord
	 * @return
	 */
	@ApiOperation(value="ERP发货/退货记录-添加", notes="ERP发货/退货记录-添加")
	@PostMapping(value = "/add")
	public Result<ErpStockRecord> add(@RequestBody ErpStockRecord erpStockRecord) {
		Result<ErpStockRecord> result = new Result<ErpStockRecord>();
		try {
			erpStockRecordService.save(erpStockRecord);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param erpStockRecord
	 * @return
	 */
	@ApiOperation(value="ERP发货/退货记录-编辑", notes="ERP发货/退货记录-编辑")
	@PutMapping(value = "/edit")
	public Result<ErpStockRecord> edit(@RequestBody ErpStockRecord erpStockRecord) {
		Result<ErpStockRecord> result = new Result<ErpStockRecord>();
		ErpStockRecord erpStockRecordEntity = erpStockRecordService.getById(erpStockRecord.getRecordId());
		if(erpStockRecordEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = erpStockRecordService.updateById(erpStockRecord);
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
	@ApiOperation(value="ERP发货/退货记录-通过id删除", notes="ERP发货/退货记录-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			erpStockRecordService.removeById(id);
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
	@ApiOperation(value="ERP发货/退货记录-批量删除", notes="ERP发货/退货记录-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<ErpStockRecord> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<ErpStockRecord> result = new Result<ErpStockRecord>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.erpStockRecordService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="ERP发货/退货记录-通过id查询", notes="ERP发货/退货记录-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<ErpStockRecord> queryById(@RequestParam(name="id",required=true) String id) {
		Result<ErpStockRecord> result = new Result<ErpStockRecord>();
		ErpStockRecord erpStockRecord = erpStockRecordService.getById(id);
		if(erpStockRecord==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(erpStockRecord);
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
      QueryWrapper<ErpStockRecord> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              ErpStockRecord erpStockRecord = JSON.parseObject(deString, ErpStockRecord.class);
              queryWrapper = QueryGenerator.initQueryWrapper(erpStockRecord, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<ErpStockRecord> pageList = erpStockRecordService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "ERP发货/退货记录列表");
      mv.addObject(NormalExcelConstants.CLASS, ErpStockRecord.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("ERP发货/退货记录列表数据", "导出人:Jeecg", "导出信息"));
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
              List<ErpStockRecord> listErpStockRecords = ExcelImportUtil.importExcel(file.getInputStream(), ErpStockRecord.class, params);
              erpStockRecordService.saveBatch(listErpStockRecords);
              return Result.ok("文件导入成功！数据行数:" + listErpStockRecords.size());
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
