package com.kangjia.modules.service.suggest.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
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
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.suggest.entity.TsRelationSaas;
import com.kangjia.modules.service.suggest.service.ITsRelationSaasService;
import com.kangjia.modules.service.suggest.util.InitRedisSuggestUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: saas化指标建议关系
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Slf4j
@Api(tags="saas化指标建议关系")
@RestController
@RequestMapping("/suggest/tsRelationSaas")
public class TsRelationSaasController {
	@Autowired
	private ITsRelationSaasService tsRelationSaasService;
	@Autowired
	private InitRedisSuggestUtil initRedisSuggestUtil;
	/**
	  * 分页列表查询
	 * @param tsRelationSaas
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系-分页列表查询", notes="saas化指标建议关系-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<TsRelationSaas>> queryPageList(TsRelationSaas tsRelationSaas,
									  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
									  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<IPage<TsRelationSaas>> result = new Result<IPage<TsRelationSaas>>();
		QueryWrapper<TsRelationSaas> queryWrapper = QueryGenerator.initQueryWrapper(tsRelationSaas, req.getParameterMap());
		Page<TsRelationSaas> page = new Page<TsRelationSaas>(pageNo, pageSize);
		IPage<TsRelationSaas> pageList = tsRelationSaasService.page(page, queryWrapper);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	/**
	  * saas化指标建议关系
	 * @param tsRelationSaas
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系", notes="saas化指标建议关系")
	@PostMapping(value = "/query")
	public Result<List<TsRelationSaas>> queryList(@RequestBody TsRelationSaas tsRelationSaas) {
		Result<List<TsRelationSaas>> result = new Result<List<TsRelationSaas>>();
		List<TsRelationSaas> list= tsRelationSaasService.queryList(tsRelationSaas);
		result.setResult(list);
		result.success("获取成功");
		return result;
	}
	
	/**
	  *   添加
	 * @param tsRelationSaas
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系-添加", notes="saas化指标建议关系-添加")
	@PostMapping(value = "/add")
	public Result<TsRelationSaas> add(@RequestBody TsRelationSaas tsRelationSaas) {
		Result<TsRelationSaas> result = new Result<TsRelationSaas>();
		try {
			tsRelationSaasService.save(tsRelationSaas);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param tsRelationSaas
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系-编辑", notes="saas化指标建议关系-编辑")
	@PostMapping(value = "/edit")
	public Result<TsRelationSaas> edit(@RequestBody TsRelationSaas tsRelationSaas) {
		Result<TsRelationSaas> result = new Result<TsRelationSaas>();
		LambdaQueryWrapper<TsRelationSaas> querySd = Wrappers.lambdaQuery(tsRelationSaas);
		tsRelationSaasService.remove(querySd);//全部删除
		List<TsRelationSaas> list = new ArrayList<TsRelationSaas>();
		getSaveEntity(tsRelationSaas, list, tsRelationSaas.getTargetNameU(),2);
		getSaveEntity(tsRelationSaas, list, tsRelationSaas.getTargetNameL(),3);
		if(list.size()>0) {
			tsRelationSaasService.saveBatch(list);
		}
		initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
		result.success("修改成功!");
		return result;
	}

	public void getSaveEntity(TsRelationSaas tsRelationSaas, List<TsRelationSaas> list, String targetIds,int is) {
		if(StringUtils.isBlank(targetIds)) {
			return;
		}
		String[] uArr = targetIds.split(",");
		for(String targetId:uArr) {
			if(StringUtils.isBlank(targetId)) {
				continue;
			}
			TsRelationSaas ts = new TsRelationSaas();
			ts.setClassify(tsRelationSaas.getIndexType());
			ts.setIndexTypeId(tsRelationSaas.getIndexTypeId());
			ts.setSaasResId(tsRelationSaas.getSaasResId());
			ts.setInspectStandard(is);
			ts.setTargetId(Integer.valueOf(targetId.split("-")[0]));
			list.add(ts);
		}
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系-通过id删除", notes="saas化指标建议关系-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			tsRelationSaasService.removeById(id);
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
	@AutoLog(value = "saas化指标建议关系-批量删除")
	@ApiOperation(value="saas化指标建议关系-批量删除", notes="saas化指标建议关系-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<TsRelationSaas> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<TsRelationSaas> result = new Result<TsRelationSaas>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.tsRelationSaasService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系-通过id查询", notes="saas化指标建议关系-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<TsRelationSaas> queryById(@RequestParam(name="id",required=true) String id) {
		Result<TsRelationSaas> result = new Result<TsRelationSaas>();
		TsRelationSaas tsRelationSaas = tsRelationSaasService.getById(id);
		if(tsRelationSaas==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(tsRelationSaas);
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
      QueryWrapper<TsRelationSaas> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              TsRelationSaas tsRelationSaas = JSON.parseObject(deString, TsRelationSaas.class);
              queryWrapper = QueryGenerator.initQueryWrapper(tsRelationSaas, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<TsRelationSaas> pageList = tsRelationSaasService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "saas化指标建议关系列表");
      mv.addObject(NormalExcelConstants.CLASS, TsRelationSaas.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("saas化指标建议关系列表数据", "导出人:Jeecg", "导出信息"));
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
              List<TsRelationSaas> listTsRelationSaass = ExcelImportUtil.importExcel(file.getInputStream(), TsRelationSaas.class, params);
              tsRelationSaasService.saveBatch(listTsRelationSaass);
              return Result.ok("文件导入成功！数据行数:" + listTsRelationSaass.size());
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
