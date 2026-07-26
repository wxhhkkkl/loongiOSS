package com.kangjia.modules.service.neType.controller;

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
import com.kangjia.modules.service.neType.entity.NeType;
import com.kangjia.modules.service.neType.service.INeTypeService;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;
import com.kangjia.modules.service.neTypeReportver.service.INeTypeReportverService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 设备类型
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags="设备类型")
@RestController
@RequestMapping("/neType")
public class NeTypeController {
	@Autowired
	private INeTypeService neTypeService;
	@Autowired
	private INeTypeReportverService neTypeReportverService;
	
	/**
	  * 分页列表查询
	 * @param neType
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
//	@AutoLog(value = "设备类型-分页列表查询")
	@ApiOperation(value="设备类型-分页列表查询", notes="设备类型-分页列表查询")
	@PostMapping(value = "/list")
	public Result<IPage<NeType>> queryPageList(NeType neType,
									  @RequestParam(name="start", defaultValue="1") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<IPage<NeType>> result = new Result<IPage<NeType>>();
		QueryWrapper<NeType> queryWrapper = QueryGenerator.initQueryWrapper(neType, req.getParameterMap());
		if(StringUtils.isNotBlank(neType.getNetypeName())) {
			neType.setNetypeName("*"+neType.getNetypeName()+"*");
		}
		Page<NeType> page = new Page<NeType>((int)(pageNo/pageSize)+1, pageSize);
		IPage<NeType> pageList = neTypeService.page(page, queryWrapper);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	@ApiOperation(value="设备类型查询", notes="设备类型查询")
	@PostMapping(value = "/queryList")
	public Result<List<NeType>> queryList(NeType neType,
									  HttpServletRequest req) {
		if(StringUtils.isNotBlank(neType.getNetypeName())) {
			neType.setNetypeName("*"+neType.getNetypeName()+"*");
		}
		Result<List<NeType>> result = new Result<List<NeType>>();
		QueryWrapper<NeType> queryWrapper = QueryGenerator.initQueryWrapper(neType, req.getParameterMap());
		
		List<NeType> list = neTypeService.list(queryWrapper);
		result.setSuccess(true);
		result.setResult(list);
		return result;
	}
	
	
	/**
	  *   添加
	 * @param neType
	 * @return
	 */
//	@AutoLog(value = "设备类型-添加")
	@ApiOperation(value="设备类型-添加", notes="设备类型-添加")
	@PostMapping(value = "/add")
	public Result<NeType> add(@RequestBody NeType neType) {
		Result<NeType> result = new Result<NeType>();
		try {
			NeType ntInDb = neTypeService.getByName(neType.getNetypeName());
			if(ntInDb!=null) {
				result.error500("名称重复");
				return result;
			}
			
			neTypeService.save(neType);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param neType
	 * @return
	 */
//	@AutoLog(value = "设备类型-编辑")
	@ApiOperation(value="设备类型-编辑", notes="设备类型-编辑")
	@PostMapping(value = "/edit")
	public Result<NeType> edit(@RequestBody NeType neType) {
		Result<NeType> result = new Result<NeType>();
		NeType neTypeEntity = neTypeService.getById(neType.getNetypeId());
		if(neTypeEntity==null) {
			result.error500("未找到对应实体");
		}else {
			if(!neTypeEntity.getNetypeName().equals(neType.getNetypeName())) {
				NeType ntInDb = neTypeService.getByName(neType.getNetypeName());
				if(ntInDb!=null) {
					result.error500("名称重复");
					return result;
				}
			}
			boolean ok = neTypeService.updateById(neType);
			if(ok) {
				result.success("修改成功!");
			}else {
				result.error500("修改失败");
			}
		}
		
		return result;
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
//	@AutoLog(value = "设备类型-通过id删除")
	@ApiOperation(value="设备类型-通过id删除", notes="设备类型-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="netypeId",required=true) Integer netypeId) {
		try {
			boolean isDel = neTypeService.removeById(netypeId);
			if(isDel) {
				NeTypeReportver ntr = new NeTypeReportver(netypeId);
				QueryWrapper<NeTypeReportver> queryWrapper = QueryGenerator.initQueryWrapper(ntr, null);
				neTypeReportverService.remove(queryWrapper);
			}
		} catch (Exception e) {
			log.error("删除失败",e);
			return Result.error("删除失败!");
		}
		return Result.ok("删除成功!");
	}
	
	/**
	  *  批量删除
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "设备类型-批量删除")
	@ApiOperation(value="设备类型-批量删除", notes="设备类型-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<NeType> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<NeType> result = new Result<NeType>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.neTypeService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
//	@AutoLog(value = "设备类型-通过id查询")
	@ApiOperation(value="设备类型-通过id查询", notes="设备类型-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<NeType> queryById(@RequestParam(name="id",required=true) String id) {
		Result<NeType> result = new Result<NeType>();
		NeType neType = neTypeService.getById(id);
		if(neType==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(neType);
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
      QueryWrapper<NeType> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              NeType neType = JSON.parseObject(deString, NeType.class);
              queryWrapper = QueryGenerator.initQueryWrapper(neType, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<NeType> pageList = neTypeService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "设备类型列表");
      mv.addObject(NormalExcelConstants.CLASS, NeType.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("设备类型列表数据", "导出人:Jeecg", "导出信息"));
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
              List<NeType> listNeTypes = ExcelImportUtil.importExcel(file.getInputStream(), NeType.class, params);
              neTypeService.saveBatch(listNeTypes);
              return Result.ok("文件导入成功！数据行数:" + listNeTypes.size());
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
