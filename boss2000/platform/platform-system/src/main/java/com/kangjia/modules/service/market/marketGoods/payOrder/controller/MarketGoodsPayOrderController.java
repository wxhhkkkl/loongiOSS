package com.kangjia.modules.service.market.marketGoods.payOrder.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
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
import org.springframework.cglib.beans.BeanMap;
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
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.kangjia.common.api.vo.PageData;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.system.query.QueryGenerator;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.market.marketGoods.payOrder.entity.MarketGoodsPayOrder;
import com.kangjia.modules.service.market.marketGoods.payOrder.service.IMarketGoodsPayOrderService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 营销商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-06-21
 * @Version: V1.0
 */
@Slf4j
@Api(tags="营销商品订单表")
@RestController
@RequestMapping("/market/marketGoods/payOrder/marketGoodsPayOrder")
public class MarketGoodsPayOrderController {
	@Autowired
	private IMarketGoodsPayOrderService marketGoodsPayOrderService;
	@Autowired
	private ICompanyService companyService;
	/**
	  * 分页列表查询
	 * @param marketGoodsPayOrder
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="营销商品订单表-分页列表查询", notes="营销商品订单表-分页列表查询")
	@PostMapping(value = "/list")
	public Result<PageData> queryPageList(MarketGoodsPayOrder marketGoodsPayOrder,
									  @RequestParam(name="start", defaultValue="1") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<PageData> result = new Result<PageData>();
		Map<String, Object> map = getQueryByPageListParams(marketGoodsPayOrder);
		map.put("start", pageNo);
		map.put("limit", pageSize);
		Company company = companyService.getById(marketGoodsPayOrder.getBuyerCompanyId());
		if(company==null){
			return result.error500("机构不存在");
		}
		map.put("buyerHierarchy", company.getHierarchy());
		map.remove("buyerCompanyId");
		List<Map<String, Object>> pageList = marketGoodsPayOrderService.queryPageList(map);
		int queryTotal =marketGoodsPayOrderService.queryPageListCount(map);
		
		
		PageData pd = new PageData(pageList,queryTotal);
		result.setResult(pd);
		result.setSuccess(true);
		return result;
	}
	/**
	  * 分页列表查询
	 * @param paymentGoodsPayOrder
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="汇总查询", notes="汇总查询")
	@PostMapping(value = "/totalCount")
	public Result<Object> totalCount(MarketGoodsPayOrder marketGoodsPayOrder,
									  HttpServletRequest req) {
		Map<String, Object> map = getQueryByPageListParams(marketGoodsPayOrder);
		Company company = companyService.getById(marketGoodsPayOrder.getBuyerCompanyId());
		if(company==null){
			return Result.error("机构不存在");
		}
		map.put("hierarchy", company.getHierarchy());
		Map<String, Object> pageList = marketGoodsPayOrderService.totalCount(map);
		return Result.ok(pageList);
	}
	private Map<String, Object> getQueryByPageListParams(MarketGoodsPayOrder marketGoodsPayOrder) {
		Map<String,Object> map = new HashMap<String,Object>();
		map.putAll(BeanMap.create(marketGoodsPayOrder));
		map.put("startDate", marketGoodsPayOrder.getStartDate());
		map.put("endDate", marketGoodsPayOrder.getEndDate());
		return map;
	}
	
	@ApiOperation(value="营销商品订单表-根据订单查询", notes="营销商品订单表-根据订单查询")
	@PostMapping(value = "/queryByGoodsNo")
	public Result<List<MarketGoodsPayOrder>> queryByGoodsNo(@RequestBody MarketGoodsPayOrder marketGoodsPayOrder,HttpServletRequest req) {
		Result<List<MarketGoodsPayOrder>> result = new Result<List<MarketGoodsPayOrder>>();
		LambdaQueryWrapper<MarketGoodsPayOrder> query = Wrappers.lambdaQuery(marketGoodsPayOrder);
		
		
		List<MarketGoodsPayOrder> pageList = marketGoodsPayOrderService.list(query);
		result.setSuccess(true);
		result.setResult(pageList);
		return result;
	}
	
	/**
	  *   添加
	 * @param marketGoodsPayOrder
	 * @return
	 */
	@ApiOperation(value="营销商品订单表-添加", notes="营销商品订单表-添加")
	@PostMapping(value = "/add")
	public Result<MarketGoodsPayOrder> add(@RequestBody MarketGoodsPayOrder marketGoodsPayOrder) {
		Result<MarketGoodsPayOrder> result = new Result<MarketGoodsPayOrder>();
		try {
			boolean isSave = marketGoodsPayOrderService.save(marketGoodsPayOrder);
			if(isSave) {
				result.setResult(marketGoodsPayOrder);
				result.success("添加成功！");
			}else {
				result.error500("添加失败");
			}
			
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败:"+e.getMessage());
		}
		return result;
	}
	
	/**
	  *  编辑
	 * @param marketGoodsPayOrder
	 * @return
	 */
	@ApiOperation(value="营销商品订单表-编辑", notes="营销商品订单表-编辑")
	@PostMapping(value = "/edit")
	public Result<MarketGoodsPayOrder> edit(@RequestBody MarketGoodsPayOrder marketGoodsPayOrder) {
		Result<MarketGoodsPayOrder> result = new Result<MarketGoodsPayOrder>();
		MarketGoodsPayOrder marketGoodsPayOrderEntity = marketGoodsPayOrderService.getById(marketGoodsPayOrder.getOrderId());
		if(marketGoodsPayOrderEntity==null) {
			result.error500("未找到对应实体");
		}else {
			boolean ok = marketGoodsPayOrderService.updateById(marketGoodsPayOrder);
			if(ok) {
				result.success("修改成功!");
			}else {
				result.error500("修改失败!");
			}
		}
		
		return result;
	}
	
	/**
	  *   通过id删除
	 * @param id
	 * @return
	 */
	@ApiOperation(value="营销商品订单表-通过id删除", notes="营销商品订单表-通过id删除")
	@GetMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		try {
			marketGoodsPayOrderService.removeById(id);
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
	@ApiOperation(value="营销商品订单表-批量删除", notes="营销商品订单表-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<MarketGoodsPayOrder> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		Result<MarketGoodsPayOrder> result = new Result<MarketGoodsPayOrder>();
		if(ids==null || "".equals(ids.trim())) {
			result.error500("参数不识别！");
		}else {
			this.marketGoodsPayOrderService.removeByIds(Arrays.asList(ids.split(",")));
			result.success("删除成功!");
		}
		return result;
	}
	
	/**
	  * 通过id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="营销商品订单表-通过id查询", notes="营销商品订单表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<MarketGoodsPayOrder> queryById(@RequestParam(name="id",required=true) String id) {
		Result<MarketGoodsPayOrder> result = new Result<MarketGoodsPayOrder>();
		MarketGoodsPayOrder marketGoodsPayOrder = marketGoodsPayOrderService.getById(id);
		if(marketGoodsPayOrder==null) {
			result.error500("未找到对应实体");
		}else {
			result.setResult(marketGoodsPayOrder);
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
      QueryWrapper<MarketGoodsPayOrder> queryWrapper = null;
      try {
          String paramsStr = request.getParameter("paramsStr");
          if (oConvertUtils.isNotEmpty(paramsStr)) {
              String deString = URLDecoder.decode(paramsStr, "UTF-8");
              MarketGoodsPayOrder marketGoodsPayOrder = JSON.parseObject(deString, MarketGoodsPayOrder.class);
              queryWrapper = QueryGenerator.initQueryWrapper(marketGoodsPayOrder, request.getParameterMap());
          }
      } catch (UnsupportedEncodingException e) {
          e.printStackTrace();
      }

      //Step.2 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      List<MarketGoodsPayOrder> pageList = marketGoodsPayOrderService.list(queryWrapper);
      //导出文件名称
      mv.addObject(NormalExcelConstants.FILE_NAME, "营销商品订单表列表");
      mv.addObject(NormalExcelConstants.CLASS, MarketGoodsPayOrder.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("营销商品订单表列表数据", "导出人:Jeecg", "导出信息"));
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
              List<MarketGoodsPayOrder> listMarketGoodsPayOrders = ExcelImportUtil.importExcel(file.getInputStream(), MarketGoodsPayOrder.class, params);
              marketGoodsPayOrderService.saveBatch(listMarketGoodsPayOrders);
              return Result.ok("文件导入成功！数据行数:" + listMarketGoodsPayOrders.size());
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
