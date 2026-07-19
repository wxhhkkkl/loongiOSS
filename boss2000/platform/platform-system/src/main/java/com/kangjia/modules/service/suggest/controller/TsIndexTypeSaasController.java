package com.kangjia.modules.service.suggest.controller;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.suggest.entity.TsIndexType;
import com.kangjia.modules.service.suggest.entity.TsIndexTypeSaas;
import com.kangjia.modules.service.suggest.entity.TsRelation;
import com.kangjia.modules.service.suggest.entity.TsRelationSaas;
import com.kangjia.modules.service.suggest.service.ITsIndexTypeSaasService;
import com.kangjia.modules.service.suggest.service.ITsIndexTypeService;
import com.kangjia.modules.service.suggest.service.ITsRelationSaasService;
import com.kangjia.modules.service.suggest.service.ITsRelationService;
import com.kangjia.modules.service.suggest.util.InitRedisSuggestUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: saas化指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Slf4j
@Api(tags="saas化指标建议")
@RestController
@RequestMapping("/suggest/tsIndexTypeSaas")
public class TsIndexTypeSaasController {
	@Autowired
	private ITsIndexTypeSaasService tsIndexTypeSaasService;
	@Autowired
	private ITsIndexTypeService tsIndexTypeService;
	@Autowired
	private ITsRelationSaasService tsRelationSaasService;
	@Autowired
	private ITsRelationService tsRelationService;
	@Autowired
	private InitRedisSuggestUtil initRedisSuggestUtil;
	
	
	/**
	  * 分页列表查询
	 * @param tsIndexTypeSaas
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="saas化指标建议-分页列表查询", notes="saas化指标建议-分页列表查询")
	@PostMapping(value = "/list")
	public Result<Map<String,Object>> queryPageList(TsIndexTypeSaas tsIndexTypeSaas,
									  @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<Map<String,Object>> result = new Result<Map<String,Object>>();
		Map<String, Object> datas = new HashMap<String, Object>();
		
		
		Integer resId = tsIndexTypeSaas.getSaasResId();
		int queryTotal = 0;
		if(resId==1) {//默认
			LambdaQueryWrapper<TsIndexType> querySd = Wrappers.lambdaQuery();
			if(tsIndexTypeSaas.getIndexType()!=null) {
				querySd.eq(TsIndexType::getIndexType, tsIndexTypeSaas.getIndexType());
			}
			if(StringUtils.isNotBlank(tsIndexTypeSaas.getIndexName())) {
				querySd.like(TsIndexType::getIndexName, tsIndexTypeSaas.getIndexName());
			}
			if(StringUtils.isNotBlank(tsIndexTypeSaas.getSimpleDescription())) {
				querySd.like(TsIndexType::getSimpleDescription, tsIndexTypeSaas.getSimpleDescription());
			}
			queryTotal = tsIndexTypeService.count(querySd);
			querySd.orderByAsc(TsIndexType::getIndexType);
			querySd.orderByAsc(TsIndexType::getIndexCode);
			querySd.last("limit "+pageNo+","+pageSize);
			List<TsIndexType> pageList = tsIndexTypeService.list(querySd);
			datas.put("records", pageList);
		}else {
			LambdaQueryWrapper<TsIndexTypeSaas> querySd = Wrappers.lambdaQuery();
			querySd.eq(TsIndexTypeSaas::getSaasResId, resId);
			if(tsIndexTypeSaas.getIndexType()!=null) {
				querySd.eq(TsIndexTypeSaas::getIndexType, tsIndexTypeSaas.getIndexType());
			}
			if(StringUtils.isNotBlank(tsIndexTypeSaas.getIndexName())) {
				querySd.like(TsIndexTypeSaas::getIndexName, tsIndexTypeSaas.getIndexName());
			}
			if(StringUtils.isNotBlank(tsIndexTypeSaas.getSimpleDescription())) {
				querySd.like(TsIndexTypeSaas::getSimpleDescription, tsIndexTypeSaas.getSimpleDescription());
			}
			queryTotal = tsIndexTypeSaasService.count(querySd);
			querySd.orderByAsc(TsIndexTypeSaas::getSaasResId);
			querySd.orderByAsc(TsIndexTypeSaas::getIndexType);
			querySd.orderByAsc(TsIndexTypeSaas::getIndexCode);
			querySd.last("limit "+pageNo+","+pageSize);
			List<TsIndexTypeSaas> pageList = tsIndexTypeSaasService.list(querySd);
			datas.put("records", pageList);
		}
		datas.put("total", queryTotal);
		result.setSuccess(true);
		result.setResult(datas);
		return result;
	}
	
	/**
	  *   添加
	 * @param tsIndexTypeSaas
	 * @return
	 */
	@ApiOperation(value="saas化指标建议-添加", notes="saas化指标建议-添加")
	@PostMapping(value = "/add")
	public Result<TsIndexTypeSaas> add(@RequestBody TsIndexTypeSaas tsIndexTypeSaas) {
		Result<TsIndexTypeSaas> result = new Result<TsIndexTypeSaas>();
		try {
			boolean ok = tsIndexTypeSaasService.save(tsIndexTypeSaas);
			if(ok) {
				initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
			}
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param tsIndexTypeSaas
	 * @return
	 */
	@ApiOperation(value="saas化指标建议-编辑", notes="saas化指标建议-编辑")
	@PostMapping(value = "/edit")
	public Result<TsIndexTypeSaas> edit(@RequestBody TsIndexTypeSaas tsIndexTypeSaas) {
		Result<TsIndexTypeSaas> result = new Result<TsIndexTypeSaas>();
		TsIndexTypeSaas tsIndexTypeSaasEntity = tsIndexTypeSaasService.getById(tsIndexTypeSaas.getIndexTypeId());
		if(tsIndexTypeSaasEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = tsIndexTypeSaasService.updateById(tsIndexTypeSaas);
			if(ok) {
				initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
				result.success("修改成功!");
			}else {
				result.success("修改异常!");
			}
		}
		
		return result;
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
	@ApiOperation(value="saas化指标建议-通过id删除", notes="saas化指标建议-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) Integer id,@RequestParam(name="saasResId",required=true) Integer saasResId) {
		try {
			boolean isDel = true;
			if(saasResId==1) {
				isDel = tsIndexTypeService.removeById(id);
				if(!isDel) {
					return Result.error("删除出现错误，请刷新后从新操作!");
				}
				LambdaQueryWrapper<TsRelation> queryWrapper = Wrappers.lambdaQuery();
				queryWrapper.eq(TsRelation::getIndexTypeId, id);
				tsRelationService.remove(queryWrapper);
			}else {
				isDel = tsIndexTypeSaasService.removeById(id);
				if(!isDel) {
					return Result.error("删除出现错误，请刷新后从新操作!");
				}
				LambdaQueryWrapper<TsRelationSaas> queryWrapper = Wrappers.lambdaQuery();
				queryWrapper.eq(TsRelationSaas::getSaasResId, saasResId).eq(TsRelationSaas::getIndexTypeId, id);
				tsRelationSaasService.remove(queryWrapper);
			}
			initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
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
	@AutoLog(value = "saas化指标建议-批量删除")
	@ApiOperation(value="saas化指标建议-批量删除", notes="saas化指标建议-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<TsIndexTypeSaas> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<TsIndexTypeSaas> result = new Result<TsIndexTypeSaas>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.tsIndexTypeSaasService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "saas化指标建议-通过id查询")
	@ApiOperation(value="saas化指标建议-通过id查询", notes="saas化指标建议-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<TsIndexTypeSaas> queryById(@RequestParam(name="id",required=true) String id) {
		Result<TsIndexTypeSaas> result = new Result<TsIndexTypeSaas>();
		TsIndexTypeSaas tsIndexTypeSaas = tsIndexTypeSaasService.getById(id);
		if(tsIndexTypeSaas==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(tsIndexTypeSaas);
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
      QueryWrapper<TsIndexTypeSaas> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              TsIndexTypeSaas tsIndexTypeSaas = JSON.parseObject(deString, TsIndexTypeSaas.class);
              queryWrapper = QueryGenerator.initQueryWrapper(tsIndexTypeSaas, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<TsIndexTypeSaas> pageList = tsIndexTypeSaasService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "saas化指标建议列表");
      mv.addObject(NormalExcelConstants.CLASS, TsIndexTypeSaas.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("saas化指标建议列表数据", "导出人:Jeecg", "导出信息"));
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
              List<TsIndexTypeSaas> listTsIndexTypeSaass = ExcelImportUtil.importExcel(file.getInputStream(), TsIndexTypeSaas.class, params);
              tsIndexTypeSaasService.saveBatch(listTsIndexTypeSaass);
              return Result.ok("文件导入成功！数据行数:" + listTsIndexTypeSaass.size());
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
