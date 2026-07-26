package com.kangjia.modules.service.areas.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.areas.entity.Areas;
import com.kangjia.modules.service.areas.service.IAreasService;
import java.util.Date;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
 * @Description: 区域
 * @Author: jeecg-boot
 * @Date:   2020-12-09
 * @Version: V1.0
 */
@Slf4j
@Api(tags="区域")
@RestController
@RequestMapping("/areas/areas")
public class AreasController {
	@Autowired
	private IAreasService areasService;
	
	/**
	  * 分页列表查询
	 * @param areas
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "区域-分页列表查询")
	@ApiOperation(value="区域-分页列表查询", notes="区域-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<Areas>> queryPageList(Areas areas,
									  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
									  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<IPage<Areas>> result = new Result<IPage<Areas>>();
		QueryWrapper<Areas> queryWrapper = QueryGenerator.initQueryWrapper(areas, req.getParameterMap());
		Page<Areas> page = new Page<Areas>(pageNo, pageSize);
		IPage<Areas> pageList = areasService.page(page, queryWrapper);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	/**
	  *   添加
	 * @param areas
	 * @return
	 */
	@AutoLog(value = "区域-添加")
	@ApiOperation(value="区域-添加", notes="区域-添加")
	@PostMapping(value = "/add")
	public Result<Areas> add(@RequestBody Areas areas) {
		Result<Areas> result = new Result<Areas>();
		try {
			areasService.save(areas);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param areas
	 * @return
	 */
	@AutoLog(value = "区域-编辑")
	@ApiOperation(value="区域-编辑", notes="区域-编辑")
	@PutMapping(value = "/edit")
	public Result<Areas> edit(@RequestBody Areas areas) {
		Result<Areas> result = new Result<Areas>();
		Areas areasEntity = areasService.getById(areas.getAreaId());
		if(areasEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = areasService.updateById(areas);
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
	@AutoLog(value = "区域-通过id删除")
	@ApiOperation(value="区域-通过id删除", notes="区域-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			areasService.removeById(id);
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
	@AutoLog(value = "区域-批量删除")
	@ApiOperation(value="区域-批量删除", notes="区域-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<Areas> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<Areas> result = new Result<Areas>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.areasService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "区域-通过id查询")
	@ApiOperation(value="区域-通过id查询", notes="区域-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<Areas> queryById(@RequestParam(name="id",required=true) String id) {
		Result<Areas> result = new Result<Areas>();
		Areas areas = areasService.getById(id);
		if(areas==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(areas);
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
      QueryWrapper<Areas> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              Areas areas = JSON.parseObject(deString, Areas.class);
              queryWrapper = QueryGenerator.initQueryWrapper(areas, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<Areas> pageList = areasService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "区域列表");
      mv.addObject(NormalExcelConstants.CLASS, Areas.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("区域列表数据", "导出人:Jeecg", "导出信息"));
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
              List<Areas> listAreass = ExcelImportUtil.importExcel(file.getInputStream(), Areas.class, params);
              areasService.saveBatch(listAreass);
              return Result.ok("文件导入成功！数据行数:" + listAreass.size());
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
