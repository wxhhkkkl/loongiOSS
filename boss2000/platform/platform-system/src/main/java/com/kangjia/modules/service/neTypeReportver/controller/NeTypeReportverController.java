package com.kangjia.modules.service.neTypeReportver.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.modules.service.neTypeReportver.entity.NeTypeReportver;
import com.kangjia.modules.service.neTypeReportver.service.INeTypeReportverService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 设备类型与报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags="设备类型与报告版本")
@RestController
@RequestMapping("/neTypeReportver")
public class NeTypeReportverController {
	@Autowired
	private INeTypeReportverService neTypeReportverService;
	
	/**
	  * 分页列表查询
	 * @param neTypeReportver
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
//	@AutoLog(value = "设备类型与报告版本-分页列表查询")
	@ApiOperation(value="设备类型与报告版本-分页列表查询", notes="设备类型与报告版本-分页列表查询")
	@PostMapping(value = "/list")
	public Result<Map<String, Object>> queryPageList(NeTypeReportver neTypeReportver,
									  HttpServletRequest req) {
		Result<Map<String, Object>> result = new Result<Map<String, Object>>();
		Map<String, Object> datas = new HashMap<String, Object>();
		List<NeTypeReportver> pageList = neTypeReportverService.queryPageList(neTypeReportver);
		int queryTotal = neTypeReportverService.queryPageListTotal(neTypeReportver);
		
		datas.put("records", pageList);
		datas.put("total", queryTotal);
		result.setResult(datas);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  *   添加
	 * @param neTypeReportver
	 * @return
	 */
//	@AutoLog(value = "设备类型与报告版本-添加")
	@ApiOperation(value="设备类型与报告版本-添加", notes="设备类型与报告版本-添加")
	@PostMapping(value = "/add")
	public Result<NeTypeReportver> add(@RequestBody NeTypeReportver neTypeReportver, HttpServletRequest req) {
		Result<NeTypeReportver> result = new Result<NeTypeReportver>();
		try {
			QueryWrapper<NeTypeReportver> queryWrapper = null;
			//String remark =neTypeReportver.getRemark();
			NeTypeReportver ntr = new NeTypeReportver(neTypeReportver.getNetypeId(),neTypeReportver.getReportverId());
			queryWrapper = QueryGenerator.initQueryWrapper(ntr, req.getParameterMap());
			int ntrList = neTypeReportverService.count(queryWrapper);
			if(ntrList>0) {
				result.error500("已存在关联");
				return result;
			}
			neTypeReportverService.save(neTypeReportver);
			result.success("添加成功！");
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
//	@AutoLog(value = "设备类型与报告版本-通过id删除")
	@ApiOperation(value="设备类型与报告版本-通过id删除", notes="设备类型与报告版本-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="netypeId",required=true) Integer netypeId,@RequestParam(name="reportverId",required=true) Integer reportverId, HttpServletRequest req) {
		try {
			NeTypeReportver ntr = new NeTypeReportver(netypeId,reportverId);
			QueryWrapper<NeTypeReportver> queryWrapper = QueryGenerator.initQueryWrapper(ntr, req.getParameterMap());
			neTypeReportverService.remove(queryWrapper);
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
//	@AutoLog(value = "设备类型与报告版本-批量删除")
	@ApiOperation(value="设备类型与报告版本-批量删除", notes="设备类型与报告版本-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<NeTypeReportver> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<NeTypeReportver> result = new Result<NeTypeReportver>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.neTypeReportverService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	


}
