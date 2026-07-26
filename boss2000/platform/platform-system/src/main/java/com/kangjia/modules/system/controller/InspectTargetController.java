package com.kangjia.modules.system.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.system.entity.InspectTarget;
import com.kangjia.modules.system.service.IInspectTargetService;
import lombok.extern.slf4j.Slf4j;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

 /**
 * @Description: qwqw
 * @Author: jeecg-boot
 * @Date:   2021-04-13
 * @Version: V1.0
 */
@Slf4j
@Api(tags="qwqw")
@RestController
@RequestMapping("/com.kh/inspectTarget")
public class InspectTargetController {
	@Autowired
	private IInspectTargetService inspectTargetService;
	
	/**
	  * 分页列表查询
	 * @param inspectTarget
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "qwqw-分页列表查询")
	@ApiOperation(value="qwqw-分页列表查询", notes="qwqw-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<InspectTarget>> queryPageList(InspectTarget inspectTarget,
													  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
													  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
													  HttpServletRequest req) {
		Result<IPage<InspectTarget>> result = new Result<IPage<InspectTarget>>();
		QueryWrapper<InspectTarget> queryWrapper = QueryGenerator.initQueryWrapper(inspectTarget, req.getParameterMap());
		Page<InspectTarget> page = new Page<InspectTarget>(pageNo, pageSize);
		IPage<InspectTarget> pageList = inspectTargetService.page(page, queryWrapper);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	/**
	  *   添加
	 * @param inspectTarget
	 * @return
	 */
	@AutoLog(value = "qwqw-添加")
	@ApiOperation(value="qwqw-添加", notes="qwqw-添加")
	@PostMapping(value = "/add")
	public Result<InspectTarget> add(@RequestBody InspectTarget inspectTarget) {
		Result<InspectTarget> result = new Result<InspectTarget>();
		try {
			inspectTargetService.save(inspectTarget);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param inspectTarget
	 * @return
	 */
	@AutoLog(value = "qwqw-编辑")
	@ApiOperation(value="qwqw-编辑", notes="qwqw-编辑")
	@PutMapping(value = "/edit")
	public Result<InspectTarget> edit(@RequestBody InspectTarget inspectTarget) {
		Result<InspectTarget> result = new Result<InspectTarget>();
		InspectTarget inspectTargetEntity = inspectTargetService.getById(inspectTarget.getTargetId());
		if(inspectTargetEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = inspectTargetService.updateById(inspectTarget);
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
	@AutoLog(value = "qwqw-通过id删除")
	@ApiOperation(value="qwqw-通过id删除", notes="qwqw-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			inspectTargetService.removeById(id);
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
	@AutoLog(value = "qwqw-批量删除")
	@ApiOperation(value="qwqw-批量删除", notes="qwqw-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<InspectTarget> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<InspectTarget> result = new Result<InspectTarget>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.inspectTargetService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "qwqw-通过id查询")
	@ApiOperation(value="qwqw-通过id查询", notes="qwqw-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<InspectTarget> queryById(@RequestParam(name="id",required=true) String id) {
		Result<InspectTarget> result = new Result<InspectTarget>();
		InspectTarget inspectTarget = inspectTargetService.getById(id);
		if(inspectTarget==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(inspectTarget);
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
      QueryWrapper<InspectTarget> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              InspectTarget inspectTarget = JSON.parseObject(deString, InspectTarget.class);
              queryWrapper = QueryGenerator.initQueryWrapper(inspectTarget, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<InspectTarget> pageList = inspectTargetService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "qwqw列表");
      mv.addObject(NormalExcelConstants.CLASS, InspectTarget.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("qwqw列表数据", "导出人:Jeecg", "导出信息"));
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
              List<InspectTarget> listInspectTargets = ExcelImportUtil.importExcel(file.getInputStream(), InspectTarget.class, params);
              inspectTargetService.saveBatch(listInspectTargets);
              return Result.ok("文件导入成功！数据行数:" + listInspectTargets.size());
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
