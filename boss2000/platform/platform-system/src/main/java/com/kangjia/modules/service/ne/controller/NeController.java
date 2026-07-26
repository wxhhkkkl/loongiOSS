package com.kangjia.modules.service.ne.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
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
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.FileUtil;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.importFileHis.entity.ImportFileHis;
import com.kangjia.modules.service.importFileHis.service.IImportFileHisService;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.entity.NeImportEntity;
import com.kangjia.modules.service.ne.service.INeService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 设备
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags="设备")
@RestController
@RequestMapping("/ne/ne")
public class NeController {
	@Autowired
	private INeService neService;

	@Autowired
	private FileUtil fileUtil;
	
	@Autowired
	private IImportFileHisService importFileHisService;

	/**
	  * 分页列表查询
	 * @param ne
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "设备-分页列表查询")
	@ApiOperation(value="设备-分页列表查询", notes="设备-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<Ne>> queryPageList(Ne ne,
									  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
									  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<IPage<Ne>> result = new Result<IPage<Ne>>();
		QueryWrapper<Ne> queryWrapper = QueryGenerator.initQueryWrapper(ne, req.getParameterMap());
		Page<Ne> page = new Page<Ne>(pageNo, pageSize);
		IPage<Ne> pageList = neService.page(page, queryWrapper);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	/**
	  *   添加
	 * @param ne
	 * @return
	 */
	@AutoLog(value = "设备-添加")
	@ApiOperation(value="设备-添加", notes="设备-添加")
	@PostMapping(value = "/add")
	public Result<Ne> add(@RequestBody Ne ne) {
		Result<Ne> result = new Result<Ne>();
		try {
			neService.save(ne);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param ne
	 * @return
	 */
	@AutoLog(value = "设备-编辑")
	@ApiOperation(value="设备-编辑", notes="设备-编辑")
	@PutMapping(value = "/edit")
	public Result<Ne> edit(@RequestBody Ne ne) {
		Result<Ne> result = new Result<Ne>();
		Ne neEntity = neService.getById(ne.getNeId());
		if(neEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = neService.updateById(ne);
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
	@AutoLog(value = "设备-通过id删除")
	@ApiOperation(value="设备-通过id删除", notes="设备-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			neService.removeById(id);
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
	@AutoLog(value = "设备-批量删除")
	@ApiOperation(value="设备-批量删除", notes="设备-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<Ne> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<Ne> result = new Result<Ne>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.neService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "设备-通过id查询")
	@ApiOperation(value="设备-通过id查询", notes="设备-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<Ne> queryById(@RequestParam(name="id",required=true) String id) {
		Result<Ne> result = new Result<Ne>();
		Ne ne = neService.getById(id);
		if(ne==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(ne);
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
      QueryWrapper<Ne> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              Ne ne = JSON.parseObject(deString, Ne.class);
              queryWrapper = QueryGenerator.initQueryWrapper(ne, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<Ne> pageList = neService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "设备列表");
      mv.addObject(NormalExcelConstants.CLASS, Ne.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("设备列表数据", "导出人:Jeecg", "导出信息"));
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
              List<Ne> listNes = ExcelImportUtil.importExcel(file.getInputStream(), Ne.class, params);
              neService.saveBatch(listNes);
              return Result.ok("文件导入成功！数据行数:" + listNes.size());
          } catch (Exception e) {
              log.error(e.getMessage(),e);
              return Result.error("文件导入失败:"+e.getMessage());
          } finally {
              try {
                  file.getInputStream().close();
              } catch (IOException e) {
                  log.error("文件流关闭失败", e);
              }
          }
      }
      return Result.ok("文件导入失败！");
  }
  

	@ApiOperation(value = "上传设备激活信息", notes = "上传文件")
	@PostMapping(value = "/importNeActiveInfo", consumes = "multipart/*", headers = "content-type=multipart/form-data")//
	public Result<Object> importNeActiveInfo(@ApiParam(value = "上传文件", required = true) MultipartFile multipartFile,
			@RequestParam(name="type",required=false) String type,@RequestParam(name="userId",required=true) String userId,
			HttpServletRequest request, HttpServletResponse response) {// 
		
		//记时
		long start = new Date().getTime();
//		LoginUser sysUser = (LoginUser)SecurityUtils.getSubject().getPrincipal();
//		if(sysUser==null) {
//			return Result.error("登陆信息错误");
//		}
//		MultipartFile multipartFile = null
		if(multipartFile==null) {
			MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
			Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
			multipartFile = fileMap.get("import_file");
		}
		
		log.info("导入基础数据开始");
		if (multipartFile==null || multipartFile.isEmpty()) {
			return Result.error("上传文件不可为空");
		}
		String fileName = multipartFile.getOriginalFilename();// 获取文件名
		String uploadUrl = null;
		String desc = null;
		int size =0;
		int flag = 1;
		//解析数据
		List<NeImportEntity> list = new ArrayList<NeImportEntity>();
		try {
			ImportParams params = new ImportParams();
			params.setTitleRows(1);
			params.setHeadRows(1);
			list = ExcelImportUtil.importExcel(multipartFile.getInputStream(), NeImportEntity.class, params);
			size = list.size();
		} catch (Exception e) {
			flag=0;
			desc = "解析文件失败"+e.getMessage();
			log.error("解析文件失败", e);
			return Result.error(desc);
		} finally {
			try {
				multipartFile.getInputStream().close();
			} catch (Exception e) {
				log.error("导入基础数据时关闭流异常", e);
			}
		}
		
		try {
			uploadUrl = fileUtil.upload(multipartFile, "company", "dm");
		} catch (Exception e1) {
			desc = "保存文件到OSS异常"+e1.getMessage();
			log.error(desc, e1);
			return Result.error(desc);
		}
		if(StringUtils.isBlank(uploadUrl)) {
			desc = "保存文件到OSS失败,无法获取地址";
			log.error(desc);
			return Result.error(desc);
		}
		ImportFileHis ifh = new ImportFileHis(1, uploadUrl, fileName, size, flag, desc, type,userId==null?0:Integer.valueOf(userId), new Date());
		boolean isSave = importFileHisService.save(ifh);
		if(isSave) {
			//处理数据
			neService.dealImportNeInfo(list,ifh);
		}else {
			desc = "文件记录保存失败！";
			log.error(desc);
			return Result.error(desc);
		}
		log.info("导入基础数据结束，耗时："+(new Date().getTime()-start)+"ms");
		return Result.ok("上传成功");
	}
}
