package com.kangjia.modules.service.finance.account.neCard.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.aspect.annotation.AutoLog;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountConfig;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountConfigVo;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountConfigService;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.service.INeService;

import io.micrometer.core.instrument.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 4G卡结算配置
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Slf4j
@Api(tags="4G卡结算配置")
@RestController
@RequestMapping("/finance/account/neCardAccountConfig")
public class NeCardAccountConfigController {
	@Autowired
	private INeCardAccountConfigService neCardAccountConfigService;
	@Autowired
	private ICompanyService companyService;
	@Autowired
	private INeService neService;
	
	/**
	  * 分页列表查询
	 * @param neCardAccountConfigVo
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="4G卡结算配置-分页列表查询", notes="4G卡结算配置-分页列表查询")
	@GetMapping(value = "/list")
	public Result<Map<String, Object>> queryPageList(NeCardAccountConfigVo neCardAccountConfigVo,
									 @RequestParam(name="start", defaultValue="0") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<Map<String, Object>> result = new Result<Map<String, Object>>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("start", pageNo);
		map.put("limit", pageSize);
		Company company = companyService.getById(neCardAccountConfigVo.getCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		map.put("select_hierarchy", company.getHierarchy());
		if(StringUtils.isNotBlank(neCardAccountConfigVo.getSnNum())) {
			map.put("sn_num", neCardAccountConfigVo.getSnNum());
		}
		if(StringUtils.isNotBlank(neCardAccountConfigVo.getDeviceIccid())) {
			map.put("device_iccid", neCardAccountConfigVo.getDeviceIccid());//4G 卡号
		}
		
		List<Map<String, Object>> pageList = neCardAccountConfigService.queryPageList(map);
		int queryTotal =neCardAccountConfigService.queryPageListCount(map);
		Map<String, Object> datas = new HashMap<String, Object>();
		datas.put("records", pageList);
		datas.put("total", queryTotal);
		result.setResult(datas);
		result.setSuccess(true);
		return result;
	}
	
	
	
	
	/**
	  *   添加
	 * @param neCardAccountConfig
	 * @return
	 */
	@ApiOperation(value="4G卡结算配置", notes="4G卡结算配置")
	@PostMapping(value = "/saveOrUpdate")
	public Result<NeCardAccountConfig> saveOrUpdate(@RequestBody NeCardAccountConfigVo vo) {
		Result<NeCardAccountConfig> result = new Result<NeCardAccountConfig>();
		try {
			List<NeCardAccountConfig> nacList = new ArrayList<NeCardAccountConfig>();
			Integer aCompanyId = vo.getAccountCompanyId();
			Company aCompany = companyService.getById(aCompanyId);//结算代理商
			if(aCompany==null) {
				return result.error500("配置失败:未找到结算机构，"+aCompanyId);
			}
			Integer orgGlobalUsed = vo.getOrgGlobalUsed();
			if(orgGlobalUsed!=null && orgGlobalUsed==1) {//全组织
				//遍历设备
				List<Ne> neList = neService.getNeByHierarchy(aCompany.getHierarchy());
				if(neList==null || neList.size()==0) {
					return result.error500("结算机构名下无设备");
				}
				for(int i=0;i<neList.size();i++) {
					NeCardAccountConfig nac=vo2Entity(vo,neList.get(i),aCompany);
					nacList.add(nac);
				}
			}else {//设备
				String neNos = vo.getNeNos();
				if(StringUtils.isBlank(neNos)) {
					return result.error500("未选择设备");
				}
				String[] neNoArr = neNos.split(",");
				for(int i=0;i<neNoArr.length;i++) {
					String neNo = neNoArr[i];
					if(StringUtils.isBlank(neNo)) {
						continue;
					}
					Ne ne = neService.getNeBySn(neNo);
					if(ne==null) {
						return result.error500("未找到设备，sn="+neNo);
					}
					NeCardAccountConfig nac=vo2Entity(vo,ne,aCompany);
					nacList.add(nac);
				}
			}
			if(nacList.size()>0) {
				neCardAccountConfigService.saveOrUpdateBatch(nacList);
			}else {
				log.error("配置失败：无满足结算条件的设备");
				return result.error500("添加失败：无满足结算条件的设备");
			}
			result.success("配置成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("添加失败:"+e.getMessage());
		}
		return result;
	}

	public NeCardAccountConfig vo2Entity(NeCardAccountConfigVo vo,Ne ne,Company aCompany) throws Exception{
		NeCardAccountConfig nac=new NeCardAccountConfig();
		
		nac.setSnNum(ne.getNeNo());
		NeCardAccountConfig nacInDb = neCardAccountConfigService.getNeCardAccountConfig(nac);
		if(nacInDb!=null) {
			if(!nacInDb.getAccountCompanyId().equals(aCompany.getCompanyId())) {//删除
				neCardAccountConfigService.removeById(nacInDb.getAccountConfigId());
				nac.setAccountCompanyId(aCompany.getCompanyId());
				nac.setCreateDate(new Date());
			}else {//修改
				nac = nacInDb;
				nac.setUpdateDate(new Date());
			}
		}else {
			nac.setCreateDate(new Date());
		}
		nac.setAccountCompanyId(aCompany.getCompanyId());
		nac.setAccountHierarchy(aCompany.getHierarchy());
		nac.setAccountPeriod(vo.getAccountPeriod());
		nac.setAccountPrice(vo.getAccountPrice());
		nac.setStartDate(vo.getStartDate());
		nac.setEndDate(vo.getEndDate());
		//设备属性
		nac.setNeId(ne.getNeId());
		nac.setNeCompanyId(ne.getCompanyId());
		nac.setNeHierarchy(ne.getHierarchy());
		return nac;
	}
	
	
	/**
	  *   添加
	 * @param neCardAccountConfig
	 * @return
	 */
	@ApiOperation(value="4G卡结算配置-添加", notes="4G卡结算配置-添加")
	@PostMapping(value = "/add")
	public Result<NeCardAccountConfig> add(@RequestBody NeCardAccountConfig neCardAccountConfig) {
		Result<NeCardAccountConfig> result = new Result<NeCardAccountConfig>();
		try {
			neCardAccountConfigService.save(neCardAccountConfig);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param neCardAccountConfig
	 * @return
	 */
	@AutoLog(value = "4G卡结算配置-编辑")
	@ApiOperation(value="4G卡结算配置-编辑", notes="4G卡结算配置-编辑")
	@PutMapping(value = "/edit")
	public Result<NeCardAccountConfig> edit(@RequestBody NeCardAccountConfig neCardAccountConfig) {
		Result<NeCardAccountConfig> result = new Result<NeCardAccountConfig>();
		NeCardAccountConfig neCardAccountConfigEntity = neCardAccountConfigService.getById(neCardAccountConfig.getAccountConfigId());
		if(neCardAccountConfigEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = neCardAccountConfigService.updateById(neCardAccountConfig);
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
	@ApiOperation(value="4G卡结算配置-通过id删除", notes="4G卡结算配置-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			neCardAccountConfigService.removeById(id);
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
	@AutoLog(value = "4G卡结算配置-批量删除")
	@ApiOperation(value="4G卡结算配置-批量删除", notes="4G卡结算配置-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<NeCardAccountConfig> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<NeCardAccountConfig> result = new Result<NeCardAccountConfig>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.neCardAccountConfigService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@AutoLog(value = "4G卡结算配置-通过id查询")
	@ApiOperation(value="4G卡结算配置-通过id查询", notes="4G卡结算配置-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<NeCardAccountConfig> queryById(@RequestParam(name="id",required=true) String id) {
		Result<NeCardAccountConfig> result = new Result<NeCardAccountConfig>();
		NeCardAccountConfig neCardAccountConfig = neCardAccountConfigService.getById(id);
		if(neCardAccountConfig==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(neCardAccountConfig);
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
      QueryWrapper<NeCardAccountConfig> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              NeCardAccountConfig neCardAccountConfig = JSON.parseObject(deString, NeCardAccountConfig.class);
              queryWrapper = QueryGenerator.initQueryWrapper(neCardAccountConfig, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<NeCardAccountConfig> pageList = neCardAccountConfigService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "4G卡结算配置列表");
      mv.addObject(NormalExcelConstants.CLASS, NeCardAccountConfig.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("4G卡结算配置列表数据", "导出人:Jeecg", "导出信息"));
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
              List<NeCardAccountConfig> listNeCardAccountConfigs = ExcelImportUtil.importExcel(file.getInputStream(), NeCardAccountConfig.class, params);
              neCardAccountConfigService.saveBatch(listNeCardAccountConfigs);
              return Result.ok("文件导入成功！数据行数:" + listNeCardAccountConfigs.size());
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
