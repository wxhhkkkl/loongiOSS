package com.kangjia.modules.service.companyPackage.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Date;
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
import com.kangjia.common.api.vo.PageData;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.companyPackage.entity.CompanyPackage;
import com.kangjia.modules.service.companyPackage.service.ICompanyPackageService;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.service.INeService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 机构套餐
 * @Author: nz
 * @Date:   2021-09-24
 * @Version: V1.0
 */
@Slf4j
@Api(tags="机构套餐")
@RestController
@RequestMapping("/companyPackage")
public class CompanyPackageController {
	@Autowired
	private ICompanyPackageService companyPackageService;
	@Autowired
	private ICompanyService companyService;
	@Autowired
	private INeService neService;
	/**
	  * 分页列表查询
	 * @param companyPackage
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="机构套餐-分页列表查询", notes="机构套餐-分页列表查询")
	@PostMapping(value = "/list")
	public Result<PageData> queryPageList(CompanyPackage companyPackage,
			 @RequestParam(name="start", defaultValue="0") Integer pageNo,
			  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<PageData> result = new Result<PageData>();
		Map<String,Object> map = new HashMap<String,Object>();
		//map.putAll(BeanMap.create(companyPackage));
		Company company = companyService.getById(companyPackage.getCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		map.put("hierarchy",company.getHierarchy());
		map.put("start", pageNo);
		map.put("limit", pageSize);		
		List<MarketCustomerInfo> pageList = companyPackageService.queryPageList(map);
		int queryTotal =companyPackageService.queryPageListCount(map);
		PageData pd = new PageData(pageList,queryTotal);
		result.setResult(pd);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param companyPackage
	 * @return
	 */
	@ApiOperation(value="机构套餐-添加", notes="机构套餐-添加")
	@PostMapping(value = "/add")
	public Result<CompanyPackage> add(@RequestBody CompanyPackage companyPackage) {
		Result<CompanyPackage> result = new Result<CompanyPackage>();
		try {
			if(companyPackage==null||companyPackage.getResType()==null) {
				return result.error500("缺少必要参数！");
			}
			companyPackage.setCreateDate(new Date());
			Company company = companyService.getById(companyPackage.getCompanyId());
			if(company==null){
				return result.error500("机构不存在");
			}
			
			if(companyPackage.getResType()==1) {
				companyPackage.setHierarchy(company.getHierarchy());
				companyPackage.setResId(company.getCompanyId());
				companyPackageService.save(companyPackage);
			}else {
				String resName = companyPackage.getResName();
				if(StringUtils.isBlank(resName)) {
					return result.error500("缺少参数：设备");
				}
				String[] neNos = resName.split(",");
				for(String neNo : neNos) {
					Ne ne = neService.getNeBySn(neNo);
					if(ne==null) {
						return result.error500("设备SN不正确："+neNo);
					}
					companyPackage.setHierarchy(ne.getHierarchy());
					companyPackage.setResId(ne.getCompanyId());
					companyPackageService.save(companyPackage);
				}
				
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
	 * @param companyPackage
	 * @return
	 */
	@ApiOperation(value="机构套餐-编辑", notes="机构套餐-编辑")
	@PostMapping(value = "/edit")
	public Result<CompanyPackage> edit(@RequestBody CompanyPackage companyPackage) {
		Result<CompanyPackage> result = new Result<CompanyPackage>();
		CompanyPackage companyPackageEntity = companyPackageService.getById(companyPackage.getId());
		if(companyPackageEntity==null) {
			result.error500("未找到对应实体");
		}else {
			companyPackage.setUpdateDate(new Date());
			boolean ok = companyPackageService.updateById(companyPackage);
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
	@ApiOperation(value="机构套餐-通过id删除", notes="机构套餐-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) Integer id) {
		try {
			companyPackageService.removeById(id);
		} catch (Exception e) {
			log.error("删除失败",e.getMessage());
			return Result.error("删除失败!");
		}
		return Result.ok("删除成功!");
	}
	/**
	  *   通过id禁用启用
	 * @param id
	 * @return
	 */
	@ApiOperation(value="机构套餐-通过id删除", notes="机构套餐-通过id删除")
	@GetMapping(value = "/enable")
	public Result<?> enable(@RequestParam(name="id",required=true) Integer id,@RequestParam(name="id",required=true) Integer enableStatus) {
		try {
			CompanyPackage companyPackageEntity = new CompanyPackage();
			companyPackageEntity.setId(id);
			companyPackageEntity.setEnableStatus(enableStatus);
			companyPackageService.removeById(id);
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
	@ApiOperation(value="机构套餐-批量删除", notes="机构套餐-批量删除")
	@GetMapping(value = "/deleteBatch")
	public Result<CompanyPackage> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<CompanyPackage> result = new Result<CompanyPackage>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.companyPackageService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="机构套餐-通过id查询", notes="机构套餐-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<CompanyPackage> queryById(@RequestParam(name="id",required=true) String id) {
		Result<CompanyPackage> result = new Result<CompanyPackage>();
		CompanyPackage companyPackage = companyPackageService.getById(id);
		if(companyPackage==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(companyPackage);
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
      QueryWrapper<CompanyPackage> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              CompanyPackage companyPackage = JSON.parseObject(deString, CompanyPackage.class);
              queryWrapper = QueryGenerator.initQueryWrapper(companyPackage, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<CompanyPackage> pageList = companyPackageService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "机构套餐列表");
      mv.addObject(NormalExcelConstants.CLASS, CompanyPackage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("机构套餐列表数据", "导出人:Jeecg", "导出信息"));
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
              List<CompanyPackage> listcompanyPackages = ExcelImportUtil.importExcel(file.getInputStream(), CompanyPackage.class, params);
              companyPackageService.saveBatch(listcompanyPackages);
              return Result.ok("文件导入成功！数据行数:" + listcompanyPackages.size());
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
