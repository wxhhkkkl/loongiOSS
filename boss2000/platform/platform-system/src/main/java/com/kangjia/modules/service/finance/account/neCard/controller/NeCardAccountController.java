package com.kangjia.modules.service.finance.account.neCard.controller;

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
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccount;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 4G卡结算
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Slf4j
@Api(tags="4G卡结算")
@RestController
@RequestMapping("/finance/account/neCardAccount")
public class NeCardAccountController {
	@Autowired
	private INeCardAccountService neCardAccountService;
	@Autowired
	private ICompanyService companyService;
	
	
	/**
	  * 分页列表查询
	 * @param neCardAccount
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="4G卡结算-分页列表查询", notes="4G卡结算-分页列表查询")
	@GetMapping(value = "/list")
	public Result<Map<String, Object>> queryPageList(NeCardAccount neCardAccount,
									  @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<Map<String, Object>> result = new Result<Map<String, Object>>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("start", pageNo);
		map.put("limit", pageSize);
		Company company = companyService.getById(neCardAccount.getAccountCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		map.put("ack_status", neCardAccount.getAckStatus());
		
		map.put("account_company_id", company.getCompanyId());
		map.put("sn_num", neCardAccount.getSnNum());
		map.put("device_iccid", neCardAccount.getDeviceIccid());//4G 卡号
		
		List<Map<String, Object>> pageList = neCardAccountService.queryPageList(map);
		int queryTotal =neCardAccountService.queryPageListCount(map);
		Map<String, Object> datas = new HashMap<String, Object>();
		datas.put("records", pageList);
		datas.put("total", queryTotal);
		result.setResult(datas);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param neCardAccount
	 * @return
	 */
	@AutoLog(value = "4G卡结算-添加")
	@ApiOperation(value="4G卡结算-添加", notes="4G卡结算-添加")
	@PostMapping(value = "/add")
	public Result<NeCardAccount> add(@RequestBody NeCardAccount neCardAccount) {
		Result<NeCardAccount> result = new Result<NeCardAccount>();
		try {
			neCardAccountService.save(neCardAccount);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param neCardAccount
	 * @return
	 */
	@AutoLog(value = "4G卡结算-编辑")
	@ApiOperation(value="4G卡结算-编辑", notes="4G卡结算-编辑")
	@PutMapping(value = "/edit")
	public Result<NeCardAccount> edit(@RequestBody NeCardAccount neCardAccount) {
		Result<NeCardAccount> result = new Result<NeCardAccount>();
		NeCardAccount neCardAccountEntity = neCardAccountService.getById(neCardAccount.getAccountId());
		if(neCardAccountEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = neCardAccountService.updateById(neCardAccount);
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
	@ApiOperation(value="4G卡结算-通过id删除", notes="4G卡结算-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			neCardAccountService.removeById(id);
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
	@AutoLog(value = "4G卡结算-批量删除")
	@ApiOperation(value="4G卡结算-批量删除", notes="4G卡结算-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<NeCardAccount> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<NeCardAccount> result = new Result<NeCardAccount>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.neCardAccountService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "4G卡结算-通过id查询")
	@ApiOperation(value="4G卡结算-通过id查询", notes="4G卡结算-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<NeCardAccount> queryById(@RequestParam(name="id",required=true) String id) {
		Result<NeCardAccount> result = new Result<NeCardAccount>();
		NeCardAccount neCardAccount = neCardAccountService.getById(id);
		if(neCardAccount==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(neCardAccount);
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
      QueryWrapper<NeCardAccount> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              NeCardAccount neCardAccount = JSON.parseObject(deString, NeCardAccount.class);
              queryWrapper = QueryGenerator.initQueryWrapper(neCardAccount, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<NeCardAccount> pageList = neCardAccountService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "4G卡结算列表");
      mv.addObject(NormalExcelConstants.CLASS, NeCardAccount.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("4G卡结算列表数据", "导出人:Jeecg", "导出信息"));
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
              List<NeCardAccount> listNeCardAccounts = ExcelImportUtil.importExcel(file.getInputStream(), NeCardAccount.class, params);
              neCardAccountService.saveBatch(listNeCardAccounts);
              return Result.ok("文件导入成功！数据行数:" + listNeCardAccounts.size());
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
