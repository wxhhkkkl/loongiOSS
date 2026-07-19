package com.plat.action.quantz;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.github.binarywang.wxpay.bean.result.WxPayBillBaseResult;
import com.github.binarywang.wxpay.bean.result.WxPayBillResult;
import com.plat.service.IPayOrderService;
import com.plat.util.DateUtil;
import com.plat.util.WxUtil;

public class WxWorkJob {

	Logger logger = Logger.getLogger(WxWorkJob.class);
	
	/**
	 *该定时任务默认查询当前日期前一天的对账单进行核对 
	 *
	 */
	
	@Autowired
	private IPayOrderService payOrderServiceImpl;
	
	public synchronized void wxDownBillList(Date date){
		
		Date findDate = date;
		
		List<WxPayBillBaseResult> refundlist = new ArrayList<WxPayBillBaseResult>(); //获取退单列表
		List<WxPayBillBaseResult> successlist = new ArrayList<WxPayBillBaseResult>(); //支付成功列表
		List<String> outTradeNolist = new ArrayList<String>();
		
		List<Map<String,Object>> payChanel = payOrderServiceImpl.findPayChanel();
		for (Map<String, Object> map2 : payChanel) {
			Map<String,String> wxmap = new HashMap<String,String>();
			Object appId =  map2.get("wx_app_id");
			if(appId==null){
				continue;
			}
			wxmap.put("wxAppId",appId.toString());
			wxmap.put("wxMchId", map2.get("pay_tenant_no").toString());
			wxmap.put("wxMchKey", map2.get("pay_secret").toString());
		
			Map<String,Object> strmap = new HashMap<String,Object>();
		//使用接口下载微信对账单
			
		WxPayBillResult wxPayBillResult=null;
		try {
			wxPayBillResult = WxUtil.downBillList(findDate,wxmap);
		} catch (Exception e1) {
			logger.error(map2.get("wx_app_id")+"请求微信对账出错");
			logger.error(e1);
		}
		if(wxPayBillResult==null) {
			continue;
		}
		//根据对账单，查询退单列表
		for(WxPayBillBaseResult result:wxPayBillResult.getWxPayBillBaseResultLst()){
			if (StringUtils.equals(result.getTradeState(), "SUCCESS")) {
				successlist.add(result); //支付成功
				outTradeNolist.add(result.getOutTradeNo());
			}
			
			if (StringUtils.equals(result.getTradeState(), "REFUND")) {
				refundlist.add(result); //退单列表
			}
		}
		
		logger.info(refundlist.size());
		//插入退单表数据
		
		if (null != refundlist &&refundlist.size()>0) {
			for(WxPayBillBaseResult wp : refundlist){ 
				// 由于每次插入退单表的数据很少，所以使用循环插入方式，为了避免插入失败的情况，不使用批量插入的方式
				Map<String,Object> refundMap = new HashMap<String,Object>();
				refundMap.put("tradeTime", DateUtil.getDateString(findDate, "yyyy-MM-dd HH:mm:ss"));
				refundMap.put("transationId", wp.getTransactionId());
				refundMap.put("outTradeNo", wp.getOutTradeNo());
				refundMap.put("refundId", wp.getRefundId());
				refundMap.put("outRefundNo", wp.getOutRefundNo());
				refundMap.put("settlementRefundFree",Double.valueOf(wp.getSettlementRefundFee()));
				refundMap.put("refundState", wp.getRefundState());
				refundMap.put("remark", wp.getBody());
				refundMap.put("pay_channel_id", map2.get("pay_channel_id"));
				try {
					payOrderServiceImpl.refundInsert(refundMap);
				} catch (Exception e) {
					// TODO: handle exception
					logger.info("退款单号为："+refundMap.get("outRefundNo")+"的微信退款单插入数据库失败");
					logger.error(e);
					continue;
				}
				
			}
		}
		
		
		//更新未支付的微信单据，先查找到微信对账单中成功的订单号，并在数据库中执行查找这些订单号中，
		//是否有未支付的订单，如果有查找出来进行更新
		
		
//		if (null!=outTradeNolist && outTradeNolist.size()>0) {
//			if (outTradeNolist.size()<=2000) {
//				strmap.put("0", outTradeNolist);
//			}
//
//			if (outTradeNolist.size()>2000) { //进行分组
//				int k = outTradeNolist.size()/2000;
//				int y = outTradeNolist.size()%2000;
//
//				for (int i = 0; i < k; i++) {
//					strmap.put(i+"", outTradeNolist.subList(i*2000, (i+1)*2000));
//				}
//
//				if (y>0) {
//					strmap.put(k+"", outTradeNolist.subList(k*2000, outTradeNolist.size()));
//				}
//
//			}
//		}
//
//		List<Map<String,Object>> poNopaylist = new ArrayList<Map<String,Object>>();
//		//直接批量更新了
//		if (strmap.size()>0) {
//			for(Map.Entry<String,Object> entry : strmap.entrySet()){
//				List<String> strings = (List<String>) entry.getValue();
//				if (strings.size()>0) {
//					List<Map<String,Object>> finds = payOrderServiceImpl.findNoPayOrderByList(strings);
//					poNopaylist.addAll(finds);
//				}
//
//			}
//		}
		
		//同步已经成功支付的订单的支付时间，流水号，支付状态
//		if (poNopaylist.size()>0) {
//			for(Map<String,Object> map: poNopaylist){
//				for(int j=0;j<successlist.size();j++){
//					if (StringUtils.equals(successlist.get(j).getOutTradeNo(), (String)map.get("order_num"))) {
//						map.put("payTime",DateUtil.parseDate(successlist.get(j).getTradeTime(),"yyyy-MM-dd HH:mm:ss"));
//						map.put("payStatus", "1");
//						map.put("payNum", successlist.get(j).getTransactionId());
//						map.put("payType", "1");
//						map.put("pay_channel_id", "1");
//						map.put("remark", "微信支付成功");
//						break;
//					}
//
//				}
//			}
//		}
//
		//选择逐条更新订单数据（防止由于单一数据更新失败而导致整体失败）
//		logger.info("未支付订单数:"+poNopaylist.size());
//		for (int i = 0; i < poNopaylist.size(); i++) {
//			try {
//				payOrderServiceImpl.payOrderUpdate(poNopaylist.get(i));
//				logger.info("更新成功订单数:"+(i+1));
//			} catch (Exception e) {
//				// TODO: handle exception
//				continue;
//			}
//		}
	}
	}
	
	/**
	 *该方法用于定时方法进行调用，用来定期获取当前日期前一天的对账单
	 * 
	 */
//	public void wxDownBillList(){
//		logger.info("start wxworkjob");
//		Date now = new Date();
//		long ni = now.getTime();
//		ni=(ni-(1* 1000 * 60 * 60 * 24));
//		logger.info(new Date(ni));
//		Date findDate = new Date(ni);
//		wxDownBillList(findDate);	
//		logger.info("end wxworkjob");
//		
//	}
	public void wxDownBillList(){
		logger.info("start wxworkjob");
		Date now = new Date();
		long ni = now.getTime();
//		for(int i=2;i<30;i++) {
			ni=(ni-(2* 1000 * 60 * 60 * 24));
			logger.info(DateUtil.format(new Date(ni)));
			Date findDate = new Date(ni);
			wxDownBillList(findDate);	
//		}
		logger.info("end wxworkjob");
		
	}
	
	public static void main(String[] args) {
		Date now = new Date();
		long ni = now.getTime();

		for(int i=1;i<365;i++) {
			ni=(ni-(1 * 1000 * 60 * 60 * 24));
			System.out.println(new Date(ni));
		}
	}
//	
	
}
