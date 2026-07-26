package com.kangjia.modules.openApi.erp.market;

import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.util.IPUtils;
import com.kangjia.common.util.NewSMSUtils;
import com.kangjia.common.util.RedisUtil;
import com.kangjia.modules.service.erp.erpSupplier.service.ISupplierService;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;
import com.kangjia.modules.service.market.marketCustomer.service.IMarketCustomerInfoService;
import com.kangjia.modules.system.model.SmsModel;

import cn.hutool.core.util.RandomUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 营销客户
 * @Author: nz
 * @Date:   2021-09-13
 * @Version: V1.0
 */
@Slf4j
@Api(tags="营销客户")
@RestController
@RequestMapping("/openApi/market/marketCustomer")
public class MarketCustomerController {
	@Autowired
	private IMarketCustomerInfoService marketCustomerInfoService;
	@Autowired
	private ISupplierService supplierService;
	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	private NewSMSUtils newSmsUtils;
	@Value("${spring.profiles.active}")
	private String active;
	/**
	  *   添加
	 * @param marketCustomerInfo
	 * @return
	 */
	@ApiOperation(value="营销客户-添加", notes="营销客户-添加")
	@PostMapping(value = "/add")
	public Result<MarketCustomerInfo> add(@RequestBody MarketCustomerInfo marketCustomerInfo,HttpServletRequest req) {
		Result<MarketCustomerInfo> result = new Result<MarketCustomerInfo>();
		boolean isSave = false;
		boolean isCheckSmsCode = false;
		try {
			if(marketCustomerInfo.getSmsCode()==null) {
				return result.error500("验证码不可为空");
			}
			String ip = IPUtils.getIpAddr(req);
			log.info("营销客户-添加，IP={}",ip);
			if("prod".equals(active)) {
				isCheckSmsCode=true;
			}else if(!"0000".equals(marketCustomerInfo.getSmsCode())) {
				isCheckSmsCode=true;
			}
			if(isCheckSmsCode) {
				Object object = redisUtil.get(marketCustomerInfo.getMobile());
				if (object == null || !object.toString().equals(marketCustomerInfo.getSmsCode().toString())) {
					result.setMessage("验证码无效或已过期，请重新获取验证码！");
					result.setSuccess(false);
					return result;
				}
			}
			//判断是否重复
			MarketCustomerInfo mciInDb = marketCustomerInfoService.getMarketCustomerInfoByName(marketCustomerInfo);
			if(mciInDb!=null) {
				log.info("数据已存在，请勿重复提交！");
				result.error500("数据已存在，请勿重复提交！");
			}
			marketCustomerInfo.setSort1("3,7");
			marketCustomerInfo.setCreateDate(new Date());
			Map<String,String> ids = supplierService.getCustomerId();
			if(ids!=null && ids.containsKey("ord")) {
				marketCustomerInfo.setOrd(Integer.valueOf(ids.get("ord")));
				marketCustomerInfo.setKhid(ids.get("khid"));
			}
			isSave = marketCustomerInfoService.save(marketCustomerInfo);
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		if(isSave) {
			result.success("添加成功！");
			supplierService.saveCustomer(marketCustomerInfo);//不管有没有保存到ERP，都需要返成功
			if(isCheckSmsCode) {//提交成功后,打断连续不断的提交
				redisUtil.del(marketCustomerInfo.getMobile());
			}
		}else {
			result.error500("保存失败");
		}
		
		return result;
	}
	
	/**
	  * 获取客户行业
	 * @param id
	 * @return
	 */
	@ApiOperation(value="获取客户行业", notes="获取客户行业")
	@GetMapping(value = "/queryCustomerHy")
	public Result<Object> queryCustomerHy() {
		return supplierService.getCustomerHyList();
	}
	
	/**
	  *将客户保存到ERP
	 * @param id
	 * @return
	 */
	@ApiOperation(value="将客户保存到ERP", notes="将客户保存到ERP")
	@GetMapping(value = "/saveErpCustomer")
	public Result<Object> saveErpCustomer(@RequestParam(name="id",required=true) String id) {
		Result<Object> result = new Result<Object>();
		MarketCustomerInfo mci = marketCustomerInfoService.getById(id);
		if(mci==null) {
			result.error500("未找到对应实体");
		}else {
			if(mci.getOrd()==null) {
				Map<String,String> ids = supplierService.getCustomerId();
				if(ids!=null && ids.containsKey("ord")) {
					mci.setOrd(Integer.valueOf(ids.get("ord")));
					mci.setKhid(ids.get("khid"));
					marketCustomerInfoService.updateById(mci);
				}
			}
			supplierService.saveCustomer(mci);
			result.setMessage(mci.getOperateDesc());
			result.setSuccess(mci.getOperateResult()==1);
		}
		return result;
	}
	
	
	/**
	 * 短信登录接口
	 * 
	 * @param smsModel
	 * @return
	 */
	@ApiOperation("获取验证码")
	@PostMapping(value = "/getSmsCode")
	public Result<String> sms(@RequestBody SmsModel smsModel) {
		Result<String> result = new Result<String>();
		String mobile = smsModel.getMobile();
		log.info(mobile);	
		Object object = redisUtil.get(mobile);
		if (object != null) {
			result.error500("验证码10分钟内，仍然有效！");
			return result;
		}
		//随机数
		String captcha = RandomUtil.randomNumbers(4);
		JSONObject obj = new JSONObject();
    	obj.put("code", captcha);
		try {
			boolean b =newSmsUtils.sendCode(mobile, captcha);
			if (b == false) {
				result.error500("短信验证码发送失败,请稍后重试");
				return result;
			}
			//验证码10分钟内有效
			redisUtil.set(mobile, captcha, 600);
		} catch (Exception e) {
			log.error("发送短信失败",e);
			result.error500(" 短信接口未配置，请联系管理员！");
			return result;
		}
		return result.success("验证码已发送，请注意查收！");
	}

}
