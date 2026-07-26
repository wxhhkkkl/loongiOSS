package com.kangjia.modules.service.suggest.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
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
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;
import com.kangjia.modules.service.suggest.service.ITsIndexResSaasService;
import com.kangjia.modules.service.suggest.util.InitRedisSuggestUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: saas化指标建议适用范围
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Slf4j
@Api(tags="saas化指标建议适用范围")
@RestController
@RequestMapping("/suggest/tsIndexResSaas")
public class TsIndexResSaasController {
	@Autowired
	private ITsIndexResSaasService tsIndexResSaasService;
	@Autowired
	private InitRedisSuggestUtil initRedisSuggestUtil;
	/**
	  * 分页列表查询
	 * @param tsIndexResSaas
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="saas化指标建议适用范围-分页列表查询", notes="saas化指标建议适用范围-分页列表查询")
	@PostMapping(value = "/list")
	public Result<Map<String, Object>> queryPageList(TsIndexResSaas tsIndexResSaas,
									  @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<Map<String, Object>> result = new Result<Map<String, Object>>();
		Map<String, Object> datas = new HashMap<String, Object>();
		Map<String, Object> map = new HashMap<String, Object>();
		String resName = tsIndexResSaas.getResName();
		if(StringUtils.isNotBlank(resName)) {
			boolean isCompany =  resName.matches("^[\\u4e00-\\u9fa5]+$");
			boolean isNe = resName.matches("^[A-Z]{1,2}[A-Z0-9]+$");
			if(isCompany) {
				map.put("companyName", resName);
				isNe=false;
			}else if(isNe) {
				map.put("snNum", resName);
			}else {
				map.put("companyName", resName);
				isNe=false;
			}
		}
		
		
		
		map.put("limit", pageSize);
		
		List<TsIndexResSaas> pageList = new ArrayList<TsIndexResSaas>();
		if(pageNo==0) {
			TsIndexResSaas tirs = new TsIndexResSaas();
			tirs.setHierarchy(",0,");
			tirs.setRemark("系统默认");
			tirs.setResId(0);
			tirs.setResType(1);
			tirs.setResName("系统默认");
			tirs.setSaasResId(1);
			if(pageList==null || pageList.size()==0) {
				pageList.add(0,tirs);
			}
			map.put("start",0);
			map.put("limit", pageSize-1);
		}else {
			map.put("start", pageNo-1);
			map.put("limit", pageSize);
		}
		int queryTotal = tsIndexResSaasService.queryPageListTotal(map);
		if(StringUtils.isNotBlank(resName) && queryTotal>0) {//直接名称查询
			pageList = tsIndexResSaasService.queryPageList(map);
			datas.put("total", queryTotal);
		}else {
			pageList.addAll(tsIndexResSaasService.queryPageList(map));
			datas.put("total", queryTotal+1);
		}
		datas.put("records", pageList);
		result.setResult(datas);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param tsIndexResSaas
	 * @return
	 */
	@AutoLog(value = "saas化指标建议适用范围-添加")
	@ApiOperation(value="saas化指标建议适用范围-添加", notes="saas化指标建议适用范围-添加")
	@PostMapping(value = "/add")
	public Result<TsIndexResSaas> add(@RequestBody TsIndexResSaas tsIndexResSaas) {
		Result<TsIndexResSaas> result = new Result<TsIndexResSaas>();
		try {
			tsIndexResSaasService.save(tsIndexResSaas);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param tsIndexResSaas
	 * @return
	 */
	@ApiOperation(value="saas化指标建议适用范围-编辑", notes="saas化指标建议适用范围-编辑")
	@PostMapping(value = "/edit")
	public Result<TsIndexResSaas> edit(@RequestBody TsIndexResSaas tsIndexResSaas) {
		Result<TsIndexResSaas> result = new Result<TsIndexResSaas>();
		TsIndexResSaas tsIndexResSaasEntity = tsIndexResSaasService.getById(tsIndexResSaas.getSaasResId());
		if(tsIndexResSaasEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = tsIndexResSaasService.updateById(tsIndexResSaas);
			if(ok) {
				initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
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
	@ApiOperation(value="saas化指标建议适用范围-通过id删除", notes="saas化指标建议适用范围-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			boolean ok = tsIndexResSaasService.removeById(id);
			if(ok) {
				initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
			}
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
	@AutoLog(value = "saas化指标建议适用范围-批量删除")
	@ApiOperation(value="saas化指标建议适用范围-批量删除", notes="saas化指标建议适用范围-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<TsIndexResSaas> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<TsIndexResSaas> result = new Result<TsIndexResSaas>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.tsIndexResSaasService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "saas化指标建议适用范围-通过id查询")
	@ApiOperation(value="saas化指标建议适用范围-通过id查询", notes="saas化指标建议适用范围-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<TsIndexResSaas> queryById(@RequestParam(name="id",required=true) String id) {
		Result<TsIndexResSaas> result = new Result<TsIndexResSaas>();
		TsIndexResSaas tsIndexResSaas = tsIndexResSaasService.getById(id);
		if(tsIndexResSaas==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(tsIndexResSaas);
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
      QueryWrapper<TsIndexResSaas> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              TsIndexResSaas tsIndexResSaas = JSON.parseObject(deString, TsIndexResSaas.class);
              queryWrapper = QueryGenerator.initQueryWrapper(tsIndexResSaas, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<TsIndexResSaas> pageList = tsIndexResSaasService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "saas化指标建议适用范围列表");
      mv.addObject(NormalExcelConstants.CLASS, TsIndexResSaas.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("saas化指标建议适用范围列表数据", "导出人:Jeecg", "导出信息"));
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
              List<TsIndexResSaas> listTsIndexResSaass = ExcelImportUtil.importExcel(file.getInputStream(), TsIndexResSaas.class, params);
              tsIndexResSaasService.saveBatch(listTsIndexResSaass);
              return Result.ok("文件导入成功！数据行数:" + listTsIndexResSaass.size());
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
