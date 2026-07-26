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
import com.kangjia.modules.service.suggest.entity.TsRelation;
import com.kangjia.modules.service.suggest.service.ITsRelationService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-20
 * @Version: V1.0
 */
@Slf4j
@Api(tags="指标建议")
@RestController
@RequestMapping("/suggest/tsRelation")
public class TsRelationController {
	@Autowired
	private ITsRelationService tsRelationService;
	
	/**
	  * 分页列表查询
	 * @param tsRelation
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "指标建议-分页列表查询")
	@ApiOperation(value="指标建议-分页列表查询", notes="指标建议-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<TsRelation>> queryPageList(TsRelation tsRelation,
									  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
									  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<IPage<TsRelation>> result = new Result<IPage<TsRelation>>();
		QueryWrapper<TsRelation> queryWrapper = QueryGenerator.initQueryWrapper(tsRelation, req.getParameterMap());
		Page<TsRelation> page = new Page<TsRelation>(pageNo, pageSize);
		IPage<TsRelation> pageList = tsRelationService.page(page, queryWrapper);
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
	@ApiOperation(value="指标建议关系", notes="指标建议关系")
	@PostMapping(value = "/query")
	public Result<List<TsRelation>> queryList(@RequestBody TsRelation tsRelationSaas) {
		Result<List<TsRelation>> result = new Result<List<TsRelation>>();
		List<TsRelation> list= tsRelationService.queryList(tsRelationSaas);
		result.setResult(list);
		result.success("获取成功");
		return result;
	}
	
	/**
	  *   添加
	 * @param tsRelation
	 * @return
	 */
	@AutoLog(value = "指标建议-添加")
	@ApiOperation(value="指标建议-添加", notes="指标建议-添加")
	@PostMapping(value = "/add")
	public Result<TsRelation> add(@RequestBody TsRelation tsRelation) {
		Result<TsRelation> result = new Result<TsRelation>();
		try {
			tsRelationService.save(tsRelation);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param tsRelation
	 * @return
	 */
	@ApiOperation(value="saas化指标建议关系-编辑", notes="saas化指标建议关系-编辑")
	@PostMapping(value = "/edit")
	public Result<TsRelation> edit(@RequestBody TsRelation tsRelation) {
		Result<TsRelation> result = new Result<TsRelation>();
		LambdaQueryWrapper<TsRelation> querySd = Wrappers.lambdaQuery(tsRelation);
		tsRelationService.remove(querySd);//全部删除
		List<TsRelation> list = new ArrayList<TsRelation>();
		getSaveEntity(tsRelation, list, tsRelation.getTargetNameU(),2);
		getSaveEntity(tsRelation, list, tsRelation.getTargetNameL(),3);
		if(list.size()>0) {
			tsRelationService.saveBatch(list);
		}
		result.success("修改成功!");
		return result;
	}
	public void getSaveEntity(TsRelation tsRelation, List<TsRelation> list, String targetIds,int is) {
		if(StringUtils.isBlank(targetIds)) {
			return;
		}
		String[] uArr = targetIds.split(",");
		for(String targetId:uArr) {
			if(StringUtils.isBlank(targetId)) {
				continue;
			}
			TsRelation ts = new TsRelation();
			ts.setClassify(tsRelation.getIndexType());
			ts.setIndexTypeId(tsRelation.getIndexTypeId());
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
	@AutoLog(value = "指标建议-通过id删除")
	@ApiOperation(value="指标建议-通过id删除", notes="指标建议-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			tsRelationService.removeById(id);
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
	@AutoLog(value = "指标建议-批量删除")
	@ApiOperation(value="指标建议-批量删除", notes="指标建议-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<TsRelation> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<TsRelation> result = new Result<TsRelation>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.tsRelationService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "指标建议-通过id查询")
	@ApiOperation(value="指标建议-通过id查询", notes="指标建议-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<TsRelation> queryById(@RequestParam(name="id",required=true) String id) {
		Result<TsRelation> result = new Result<TsRelation>();
		TsRelation tsRelation = tsRelationService.getById(id);
		if(tsRelation==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(tsRelation);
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
      QueryWrapper<TsRelation> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              TsRelation tsRelation = JSON.parseObject(deString, TsRelation.class);
              queryWrapper = QueryGenerator.initQueryWrapper(tsRelation, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<TsRelation> pageList = tsRelationService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "指标建议列表");
      mv.addObject(NormalExcelConstants.CLASS, TsRelation.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("指标建议列表数据", "导出人:Jeecg", "导出信息"));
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
              List<TsRelation> listTsRelations = ExcelImportUtil.importExcel(file.getInputStream(), TsRelation.class, params);
              tsRelationService.saveBatch(listTsRelations);
              return Result.ok("文件导入成功！数据行数:" + listTsRelations.size());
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
