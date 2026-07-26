package com.plat.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.github.binarywang.wxpay.bean.result.WxPayBillBaseResult;
import com.github.binarywang.wxpay.bean.result.WxPayBillResult;
import com.github.binarywang.wxpay.config.WxPayConfig;
import com.github.binarywang.wxpay.exception.WxPayException;
import com.github.binarywang.wxpay.service.WxPayService;
import com.github.binarywang.wxpay.service.impl.WxPayServiceImpl;

public class WxUtil {
	private static Logger logger = Logger.getLogger(WxUtil.class);
	
	private static WxPayService wxPayService = new WxPayServiceImpl();
	
	private static WxPayConfig payConfig = new WxPayConfig();
	
	public static void init(Map<String,String> map){
		payConfig.setAppId(map.get("wxAppId"));
		payConfig.setMchId(map.get("wxMchId"));
		payConfig.setMchKey(map.get("wxMchKey"));
//		payConfig.setAppId(SysProperty.getInstance().getWxappid());
//		payConfig.setMchId(SysProperty.getInstance().getWxmchid());
//		payConfig.setMchKey(SysProperty.getInstance().getWxmchkey());
		wxPayService.setConfig(payConfig);
	}
	
	public static WxPayService getInstince(Map<String,String> map){
		init(map);
		return wxPayService;
	}
	/**
	 *@param date

	 *@return WXPayBillResult  
	 *根据日期返回某天的微信对账单列表
	 * @throws Exception 
	 */
	public static WxPayBillResult downBillList(Date date,Map<String,String> map){
		//初始化
		getInstince(map);
		
		WxPayBillResult wxPayBillResult = null;
		SimpleDateFormat dateFormat = new  SimpleDateFormat("yyyyMMdd");
		String billDate = dateFormat.format(date);

		try {
			wxPayBillResult = wxPayService.downloadBill(billDate, "ALL", "GZIP", "WEB");
		} catch (WxPayException e) {
			logger.error(map.get("wxAppId")+"请求微信对账出错");
			logger.error(e);
		}
		return wxPayBillResult;
	};
	
	

	/**
	 *获取对账单详细列表
	 * @throws Exception 
	 * 
	 */
	public static List<WxPayBillBaseResult> downDetailBillList(Date date,Map<String,String> map) {
		
		WxPayBillResult wxPayBillResult = downBillList(date,map);
		
		List<WxPayBillBaseResult> list = wxPayBillResult.getWxPayBillBaseResultLst();
		
		return list;
		
	};
	
}
