package com.kangjia.modules.service.neReportver.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.neReportver.entity.NeReportver;
import com.kangjia.modules.service.neReportver.service.INeReportverService;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 报告版本
 * @Author: nz
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags="报告版本")
@RestController
@RequestMapping("/neReportver")
public class NeReportverController {
	@Autowired
	private INeReportverService neReportverService;
	
	/**
	  * 分页列表查询
	 * @param neReportver
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
//	@AutoLog(value = "报告版本-分页列表查询")
	@ApiOperation(value="报告版本-分页列表查询", notes="报告版本-分页列表查询")
	@PostMapping(value = "/list")
	public Result<IPage<NeReportver>> queryPageList(NeReportver neReportver,
									  @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		if(StringUtils.isNotBlank(neReportver.getReportName())) {
			neReportver.setReportName("*"+neReportver.getReportName()+"*");
		}
		Result<IPage<NeReportver>> result = new Result<IPage<NeReportver>>();
		QueryWrapper<NeReportver> queryWrapper = QueryGenerator.initQueryWrapper(neReportver, req.getParameterMap());
		
		Page<NeReportver> page = new Page<NeReportver>((int)(pageNo/pageSize)+1, pageSize);
		IPage<NeReportver> pageList = neReportverService.page(page, queryWrapper);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	@ApiOperation(value="报告版本查询", notes="报告版本查询")
	@PostMapping(value = "/queryList")
	public Result<List<NeReportver>> queryList(NeTypeReportver neTypeReportver,
									  HttpServletRequest req) {
		
		Result<List<NeReportver>> result = new Result<List<NeReportver>>();
		List<NeReportver> list = neReportverService.queryList(neTypeReportver);
		result.setSuccess(true);
		result.setResult(list);
		return result;
	}
	
	/**
	  *   添加
	 * @param neReportver
	 * @return
	 */
//	@AutoLog(value = "报告版本-添加")
	@ApiOperation(value="报告版本-添加", notes="报告版本-添加")
	@PostMapping(value = "/add")
	public Result<NeReportver> add(@RequestBody NeReportver neReportver) {
		Result<NeReportver> result = new Result<NeReportver>();
		try {
			NeReportver nrInDb = neReportverService.getByName(neReportver.getReportName());
			if(nrInDb!=null) {
				result.error500("名称重复");
				return result;
			}
			neReportverService.save(neReportver);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param neReportver
	 * @return
	 */
//	@AutoLog(value = "报告版本-编辑")
	@ApiOperation(value="报告版本-编辑", notes="报告版本-编辑")
	@PostMapping(value = "/edit")
	public Result<NeReportver> edit(@RequestBody NeReportver neReportver) {
		Result<NeReportver> result = new Result<NeReportver>();
		NeReportver neReportverEntity = neReportverService.getById(neReportver.getReportverId());
		if(neReportverEntity==null) {
			result.error500("未找到对应实体");
		}else {
			if(!neReportver.getReportName().equals(neReportverEntity.getReportName())) {
				NeReportver nrInDb = neReportverService.getByName(neReportver.getReportName());
				if(nrInDb!=null) {
					result.error500("名称重复");
					return result;
				}
			}
			boolean ok = neReportverService.updateById(neReportver);
			if(ok) {
				result.success("修改成功!");
			}else {
				result.success("修改失败!");
			}
		}
		
		return result;
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
//	@AutoLog(value = "报告版本-通过id删除")
	@ApiOperation(value="报告版本-通过id删除", notes="报告版本-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="reportverId",required=true) String reportverId) {
		try {
			neReportverService.removeById(reportverId);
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
	@AutoLog(value = "报告版本-批量删除")
	@ApiOperation(value="报告版本-批量删除", notes="报告版本-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<NeReportver> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<NeReportver> result = new Result<NeReportver>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.neReportverService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "报告版本-通过id查询")
	@ApiOperation(value="报告版本-通过id查询", notes="报告版本-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<NeReportver> queryById(@RequestParam(name="id",required=true) String id) {
		Result<NeReportver> result = new Result<NeReportver>();
		NeReportver neReportver = neReportverService.getById(id);
		if(neReportver==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(neReportver);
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
      QueryWrapper<NeReportver> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              NeReportver neReportver = JSON.parseObject(deString, NeReportver.class);
              queryWrapper = QueryGenerator.initQueryWrapper(neReportver, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<NeReportver> pageList = neReportverService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "报告版本列表");
      mv.addObject(NormalExcelConstants.CLASS, NeReportver.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("报告版本列表数据", "导出人:Jeecg", "导出信息"));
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
              List<NeReportver> listNeReportvers = ExcelImportUtil.importExcel(file.getInputStream(), NeReportver.class, params);
              neReportverService.saveBatch(listNeReportvers);
              return Result.ok("文件导入成功！数据行数:" + listNeReportvers.size());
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
