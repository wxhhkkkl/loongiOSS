package com.plat.service.impl.plat;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.Resource;

import net.sf.json.JSONObject;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.ErpStockRecordDao;
import com.plat.service.IDeviceService;
import com.plat.service.INeDefaultConfigService;
import com.plat.service.IOrgUserService;
import com.plat.service.plat.ErpService;
import com.plat.service.plat.IErpAckOrderService;
import com.plat.util.Common;
import com.plat.util.DataUtil;
import com.plat.util.DateUtil;
import com.plat.util.redis.RedisUtil;
import com.plat.util.sys.SysProperty;
@Service
public class ErpServiceImpl implements ErpService {
	private Logger logger = LoggerFactory.getLogger(ErpServiceImpl.class);
	@Resource
	private ErpStockRecordDao erpStockRecordDao;
	@Resource
	private IOrgUserService orgUserService;
	@Resource
	private IDeviceService deviceService;
	@Resource
	private INeDefaultConfigService neDefaultConfigService;
	@Autowired
	private SysProperty sysProperty;
	@Resource
	private RedisUtil redisUtil;
	@Resource
	private IErpAckOrderService erpAckOrderService;
	
	
	
	// 登出
	@Override
	public void logOutUser(String sessionCode) {
		logger.info("登出ERP系统" + DateUtil.getCurrentTime());
		String json = "{session:\"" + sessionCode + "\"}"; // 本接口只需附加上会话凭证即可，没有额外参数。
		try {
			URL url = new URL(
					"http://39.105.193.238:81/SYSA/mobilephone/logout.asp");
			HttpURLConnection cn = (HttpURLConnection) url.openConnection();
			cn.setDoOutput(true);
			cn.setDoInput(true);
			cn.setUseCaches(false);
			cn.setInstanceFollowRedirects(true);
			cn.setRequestMethod("POST");
			// 接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
			cn.setRequestProperty("Content-Type",
					"application/zsml; charset=utf-8");
			cn.connect();
			OutputStreamWriter out = new OutputStreamWriter(
					cn.getOutputStream(), "UTF-8");
			out.append(json);
			out.flush();
			out.close();
			int length = (int) cn.getContentLength();
			InputStream is = cn.getInputStream();
			if (length != -1) {
				byte[] data = new byte[length];
				byte[] temp = new byte[512];
				int readLen = 0;
				int destPos = 0;
				while ((readLen = is.read(temp)) > 0) {
					System.arraycopy(temp, 0, data, destPos, readLen);
					destPos += readLen;
				}
				String result = new String(data, "UTF-8");
				logger.info("result="+result);
			}
			redisUtil.del(Common.REDIS_ERP_SESSION_KEY_NAME);
		} catch (Exception e) {
			logger.error("登出重置session失败", e);
		}
	}
	// 登入
	@Override
	public  String getSessionCode(String userName, String password){
		logger.info("登录获取session：" + DateUtil.getCurrentTime());
		Object objInRedis = redisUtil.get(Common.REDIS_ERP_SESSION_KEY_NAME);
		if(objInRedis==null){
			String sessionCode = getSessionCodeByHttp(userName, password);
			redisUtil.set(Common.REDIS_ERP_SESSION_KEY_NAME, sessionCode,24*60*60);
			return sessionCode;
		}else{
			return objInRedis.toString();
		}
	}	
	//获取登陆sessioncode
	private String getSessionCodeByHttp(String userName, String password) {
		String sessionCode = null;
		String json = "{session:\"******\", datas:[";
		json += " {id:\"user\", val:\"txt:" + userName + "\"},"; // 用户名
		json += " {id:\"password\", val:\"txt:" + password + "\"},"; // 密码
																		// txt=文本模式
		json += " {id:\"serialnum\", val:\"\"},"; //
		json += " {id:\"rndcode\", val:\"\"}"; // 随机验证码
		json += "]}";
		
		try {
			URL url = new URL(
					"http://39.105.193.238:81/SYSA/mobilephone/login.asp");
			HttpURLConnection cn = (HttpURLConnection) url.openConnection();
			cn.setDoOutput(true);
			cn.setDoInput(true);
			cn.setUseCaches(false);
			cn.setInstanceFollowRedirects(true);
			cn.setRequestMethod("POST");
			// 接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
			cn.setRequestProperty("Content-Type",
					"application/zsml; charset=utf-8");
			cn.connect();
			OutputStreamWriter out = new OutputStreamWriter(
					cn.getOutputStream(), "UTF-8");
			out.append(json);
			out.flush();
			out.close();
			int length = (int) cn.getContentLength();
			InputStream is = cn.getInputStream();
			if (length != -1) {
				byte[] data = new byte[length];
				byte[] temp = new byte[512];
				int readLen = 0;
				int destPos = 0;
				while ((readLen = is.read(temp)) > 0) {
					System.arraycopy(temp, 0, data, destPos, readLen);
					destPos += readLen;
				}
				String result = new String(data, "UTF-8");
				JSONObject json_test = JSONObject.fromObject(result);
				JSONObject jsonw = JSONObject.fromObject(json_test
						.get("header"));
				sessionCode = (String) jsonw.get("session");
			}
		} catch (Exception e) {
			logger.error("登录获取session失败", e);
		}
		return sessionCode;
	}

	
	/**
	 * 发货详情
	 * @param orderId
	 * @param sessionCode
	 */
	@Override
	 public Map<String,String> sendDetail(String orderId,String sessionCode) {
	        String json = "{session:\""+sessionCode+"\", datas:[";
	        json += " {id:\"ord\", val:\""+orderId+"\"},";		//数据唯一标识
	        json += " {id:\"_insert_rowindex\", val:\"\"},";		//
	        json += " {id:\"debug\", val:\"\"}";		//
	        json += "]}";
	        String urls = "http://39.105.193.238:81/SYSA/mobilephone/storemanage/sent/detail.asp";
	        Map<String,String> retMap = new HashMap<String,String>();
	        try {
				List list = sendDetailErp(json, urls);
				
				if(list==null || list.size()==0){
					logger.info("发货单："+orderId+",未查询到发货详情");
					return null;
				}
				retMap.put("orderId", orderId);
				logger.info("发货单："+orderId+",详情"+list.size()+"条");
	            for (Object value : list) {
	            	if(value==null){
	            		logger.info("异常订单,无发货详情");
						continue;
	            	}
	            	Map<String,Object> map = (Map<String, Object>) value;
	            	Object id = map.get("id");
	            	if(id!=null && ("baseInfo".equals(id)|| "sendInfo".equals(id))){
	            		List fields = (List)map.get("fields");
	            		 for (Object fvalue : fields) {
	     	            	if(fvalue==null){
	     						continue;
	     	            	}
	     	            	Map<String,Object> fmap = (Map<String, Object>) fvalue;
	     	            	Object fid = fmap.get("id");
	     	            	Object ftext = fmap.get("text");
	     	            	if(fid==null || ftext==null){
	     	            		continue;
	     	            	}
	     	            	retMap.put(fid.toString(), fmap.get("text").toString());
	     	            }
	            	}
	            	
	            }
	        } catch (Exception e) {
				logger.error("发货单："+orderId+",发货详情查询失败", e);
			}	
	        return retMap;
	    }
	
	/**
	 * 找到真正的分销机构/门店
	 * @param companyMap
	 * @param htTypeHierarchy
	 * @return
	 */
	private Map<String,Object> getRealCompany(Map<String, String> companyMap,String htTypeHierarchy,String zdy2,String companyCode){
		Map<String,Object> realCompany = null;
		//一级机构
		if(StringUtils.isNotBlank(companyCode)){
			List<Map<String, Object>> companyMaps = orgUserService.findCompanyByCode(companyMap);
			if (companyMaps != null && companyMaps.size() > 0) {// 创建company
				for (int i = 0; i < companyMaps.size(); i++) {
					Map<String, Object> company = companyMaps.get(i);
					String hierarchy = company.get("hierarchy").toString();
					if (hierarchy.startsWith(",0," + htTypeHierarchy + ",")) {
						realCompany = company;
						break;
					}
				}
			}
			logger.info("查找客户信息：company_name="+companyMap.get("company_name")+",company_code="+companyCode+",结果:"+(realCompany!=null));
			if (realCompany == null) {
				companyMap.put("p_company_id", htTypeHierarchy);
				orgUserService.addOrgInfo(companyMap);
				companyMap.put("operate_desc", "insert success 新增company:" + companyCode + "," + companyMap.get("htTypes") + "," + companyMap.get("company_name"));
				String comId = String.valueOf(companyMap.get("company_id"));
				Map<String, Object> newCompany = orgUserService.loadOrginfo(comId);
				realCompany = newCompany;
			} else {
				companyMap.put("company_id", realCompany.get("company_id").toString());
				companyMap.put("operate_desc", "company:" + companyCode + "," + companyMap.get("htTypes") + "," + companyMap.get("company_name"));
			}
		}
//		logger.info("自定义2："+zdy2);
//		//自定义位置
//		if(zdy2!=null && !"".equals(zdy2.trim())){
//			//外部订单号
//			if(zdy2.trim().indexOf("BFH_")>-1){
//				realCompany = dealErpAckOrder(companyMap, zdy2);
//			}else{
//				String[] companArr = zdy2.split("|");
//				int length = companArr.length;
//				String pId = companyMap.get("company_id");
//				if(length==1){//只有一级
//					String name = companArr[0];
//					name = name.trim();
//					Map<String,String> cmap=new HashMap<String,String>();
//					if(realCompany!=null){
//						cmap.put("hierarchy", realCompany.get("hierarchy").toString());
//					}
//					cmap.put("company_name", name);
//					//按机构名称查询
//					List<Map<String,Object>> companyList = orgUserService.findCompanyByName(cmap);
//					if(companyList!=null && companyList.size()==1){//机构存在
//						realCompany=companyList.get(0);
//					}else if(companyList==null){
//						logger.info("自定义2：未找到机构,名称："+name+",hierarchy="+cmap.get("hierarchy"));
//					}
//				}
//			}
//			logger.info("自定义2："+zdy2);
//		}
		return realCompany;
	}
	/**
	 * 解析确认单号,找到最终要分销的终端机构
	 * @param neMap
	 * @param bz
	 * @return
	 */
	private Map<String, Object> dealErpAckOrder(Map<String, String> neMap,String bz) {
		if(bz.indexOf("BFH_")<0){//确认单号，有确认单，按照确认单走
			 logger.info("无确认单信息");
			 return null;
		}
		String orderNo = "BFH_"+DataUtil.getIntFromStr(bz.split("BFH_")[1]);
//		orderNo=""; 测试使用
		logger.info("ERP确认单号："+orderNo);
		Map<String,Object> eao = erpAckOrderService.getByOrderNo(orderNo);
		if(eao!=null){//有订单
			neMap.put("ack_order_no", orderNo);
			String shopId = eao.get("shop_id")==null?"":eao.get("shop_id").toString();
			String companyId = eao.get("company_id")==null?"":eao.get("company_id").toString();
			String belongCompanyId = eao.get("belong_company_id").toString();
			String searchId = StringUtils.isNotBlank(shopId)?shopId:(StringUtils.isNotBlank(companyId)?companyId:belongCompanyId);
			Map<String,String> cmap=new HashMap<String,String>();
			cmap.put("company_id", searchId);
			List<Map<String,Object>> companyList = orgUserService.findCompanyByName(cmap);
			if(companyList==null || companyList.size()==0){
				logger.info("订单："+orderNo+",searchId="+searchId+",未找到对应机构");
			}else{
				Map<String,Object> company =companyList.get(0);
				neMap.put("hierarchy",company.get("hierarchy").toString());
				neMap.put("company_id", searchId);
				if(StringUtils.isBlank(neMap.get("belong_company_id"))){
					neMap.put("belong_company_id", belongCompanyId);
					neMap.put("company_name", company.get("company_name").toString());
				}
				return company;
			}
		}else{
			logger.info("未查询到ERP确认单信息");
		}
		return null;
	}
	//发货明细
	private List<Map<String,String>> getNeList(String orderNum,String orderId,String sessionCode){
		List<Map<String,String>> checkNeList = new ArrayList<Map<String,String>>();
		List<List> neList = payOrderDetailsErp(orderId,sessionCode);// 发货单明细 SN
		if (neList == null || neList.size() == 0) {
			logger.info("发货单=" + orderNum + "明细中不存在设备");
			return checkNeList;
		}
		logger.info("发货单=" + orderNum + ",详情"+neList.size()+"条");
		
		
		for (int i = 0; i < neList.size(); i++) {
			List ne = neList.get(i);
			if(ne==null || ne.size()<15){
				logger.info("发货单=" + orderNum + "中第"+i+"个详情格式错误,此数据放弃");
				continue;
			}
            String snString =  ne.get(15)==null?"": ne.get(15).toString();//sn
            String neType = ne.get(4)==null?"": ne.get(4).toString();//设备类型
            String bz = ne.get(10)==null?"":ne.get(10).toString();//备注
            if(StringUtils.isBlank(snString) || StringUtils.isBlank(neType)){
            	logger.info("发货单=" + orderNum + "中第"+i+"个详情非设备明细(sn="+snString+",neType="+neType+"),此数据放弃");
				continue;
            }
            
            Map<String,String> map = new HashMap<>();
            map.put("sn_num", snString);
            map.put("ne_type", neType);
            map.put("neDetailBz", bz);
            checkNeList.add(map);
		}
		return checkNeList;
	}
	
	
	/**
	 * 发货单
	 * */
	@Override
	public void payOrderDeliverService(String sessionCode,String fhbh) {
		
		String dataNew = getPayOrderDeliverSearchDate();
		String json = getPayOrderDeliverRequestParams(sessionCode, fhbh, dataNew);
		String urls = "http://39.105.193.238:81/SYSA/mobilephone/storemanage/sent/list.asp";
		
		try {
			List<List> list = commandErp(json, urls);
			if(list==null){
				logger.info(dataNew+",未查询到发货单");
				return;
			}
			logger.info("查询到发货单"+list.size()+"条");
            for (List value :list) {
            	if(value==null){
            		logger.info("异常订单,无发货内容");
					continue;
            	}
//            	if(value.size()<14){
//            		logger.info("异常订单,缺少关键信息[客户/合同],size="+value.size());
//					continue;
//            	}
            	
            	if(value.get(0)==null || StringUtils.isBlank(value.get(0).toString())){
            		logger.info("未获取到订单ID");
					continue;
            	}
            	String orderId = value.get(0).toString();//订单ID
            	String orderNum = (String) value.get(2);//订单号
            	if(isFHInDb(orderNum)){
					logger.info("发单号=" + orderNum+",为历史订单，不需同步");
					continue;
				}
            	
            	if (StringUtils.isBlank((String) value.get(13)) || StringUtils.isBlank((String) value.get(2))) {// 客户编码
					logger.info("订单号=" + orderNum+",未关联客户");
//					continue;
				}
				Map<String,String> sendInfoMap = sendDetail(orderId, sessionCode);//发货详情
				//获取发货明细
				List<Map<String,String>> checkNeList = getNeList(orderNum, orderId, sessionCode);
				if(checkNeList.size()==0){
					logger.info("发货单=" + orderNum + "详情中不存在设备,此订单放弃");
					continue;
				}
				//ERP解析订单信息
				Map<String, String> ErpMap = new HashMap<>();
				
				//合同信息
				String htId = (String) value.get(8);
				String htTypes = getHtInfo(sessionCode, orderNum, htId);
				String htTypeHierarchy = getHtTypeHierarchy(htTypes);
				
				ErpMap.put("order_id", orderId);
				ErpMap.put("order_num", orderNum);
				ErpMap.put("operate_user", (String) value.get(5));
				ErpMap.put("erp_time", sendInfoMap.get("dateSF"));
				ErpMap.put("create_date", DateUtil.getCurrentTime());
				ErpMap.put("create_by", "5");
				ErpMap.put("is_return_goods", "0");
				ErpMap.put("htTypes", htTypes);
				//自定义2--门店
				String record_info = sendInfoMap.get("zdy2");
				ErpMap.put("record_info", record_info);
				//物流信息
				String kdCompany = sendInfoMap.get("kdCompany");//物流公司
				String WaybillNumber = sendInfoMap.get("WaybillNumber");//物流单号
				ErpMap.put("express_name", kdCompany);
				ErpMap.put("express_no", WaybillNumber);
				//客户信息
				Map<String,Object> realCompany = null;
				//客户编码
				logger.info("客户={},编码={}",value.get(13),value.get(12));
				if(value.get(13)!=null && StringUtils.isNotBlank(value.get(13).toString())){
					String companyCode = value.get(13).toString().trim();
					ErpMap.put("company_name", (String) value.get(12));//暂存客户名，如果有确认单ID，则存最终设备归属机构名称
					ErpMap.put("company_code", companyCode);
					logger.info("company_name="+value.get(12)+",company_code="+companyCode);
					realCompany = getRealCompany(ErpMap, htTypeHierarchy,record_info,companyCode);
					if(realCompany==null){//没有找到客户信息
						logger.info("未查询到客户信息code="+companyCode+"，订单已丢弃");
					}else{
						String realCompanyHierarchy = realCompany.get("hierarchy").toString();//
						ErpMap.put("hierarchy",realCompanyHierarchy);
						ErpMap.put("company_id", realCompany.get("company_id").toString());
						ErpMap.put("belong_company_id",  realCompany.get("company_id").toString());
					}
				}
				
				//设备信息
				Map<String, String> commonMap = new HashMap<String,String>();
				//备注
				String remark = sendInfoMap.get("bz");
				remark = dealRemark(ErpMap, commonMap, remark);
				//地址信息	
				String jhdz = sendInfoMap.get("jhdz");
				dealAddress(ErpMap, commonMap, jhdz);
				//ERP确认单
				if(StringUtils.isNotBlank(ErpMap.get("ack_order_no"))){
					commonMap.put("ack_order_no", ErpMap.get("ack_order_no"));
				}
				for (int i = 0; i < checkNeList.size(); i++) {
					Map<String, String> neMap = checkNeList.get(i);
					String neDetailBz = neMap.get("neDetailBz");//确认单
					dealErpAckOrder(neMap, neDetailBz);//处理备注信息
					Map<String, String> erpStockRecord = new HashMap<String, String>();
					erpStockRecord.putAll(ErpMap);
					erpStockRecord.putAll(neMap);
                    String snString = neMap.get("sn_num");//sn
                    String neType = neMap.get("ne_type");//设备类型kj_device_type
                    
                    logger.info("处理设备,SN={},neType={},备注={}",snString,neType,neDetailBz);
                   
                    if(StringUtils.isBlank(erpStockRecord.get("company_id"))){//找不到分销机构和客户
                    	erpStockRecord.put("operate_result", "0");
                    	erpStockRecord.put("remark", "无客户信息和确认单信息");
                    }else{
                    	 //查库里有没有这个SN
    					Map<String, Object> snMaps = erpStockRecordDao.selectSnDevice(neMap);
                        if (snMaps==null) {
                        	logger.info("订单号=" + orderNum+",SN="+snString+"设备不存在");
                        	erpStockRecord.put("operate_result", "0");
                        	erpStockRecord.put("remark", "设备不存在,SN="+snString);
    					}else{
    						String neId = String.valueOf(snMaps.get("ne_id"));
    	                    String o_companyId = String.valueOf(snMaps.get("company_id"));
    	                    erpStockRecord.put("o_company_id", o_companyId);
    	                    erpStockRecord.put("o_hierarchy",(String) snMaps.get("hierarchy"));
    	                    erpStockRecord.put("operate_result", "1");
    	                    erpStockRecord.put("ne_id", neId);
    						if(snMaps.get("hierarchy").toString().startsWith( erpStockRecord.get("hierarchy"))){//本来就在该组织下了
    							erpStockRecord.put("remark", erpStockRecord.get("remark")+",设备已经在客户名下，不再分销");
    						}else{
    							dealMapParam(neMap, neType,erpStockRecord.get("hierarchy"));
    							neMap.put("ne_type", neType);
    							neMap.put("oper_type", "3");
    							neMap.put("ne_id_batch", neId);
    							neMap.put("is_hq", "true");
    							neMap.put("target_company_id", erpStockRecord.get("company_id"));
    							neMap.put("source_company_id", o_companyId);
    							neMap.put("realname", "ERP系统用户");
    							neMap.put("update_by", "5");
    							neMap.put("update_date", DateUtil.getCurrentTime());
    							neMap.putAll(commonMap);
    	                    	deviceService.reverseNeToCmp(neMap);//发货
    						}
    					}
                    }
					erpStockRecordDao.insertRecord(erpStockRecord);
				}
            }
		} catch (Exception e) {
			logger.error("ERP发货单同步失败", e);
		}
	}


	private String dealRemark(Map<String, String> ErpMap,
			Map<String, String> commonMap, String bz) {
		ErpMap.put("remark", bz);
		if(StringUtils.isNotBlank(bz)){//备注,
			bz = bz.trim().replace("<p>", "").replace("</p>", "").replace("<br>", "").replace("</br>", "");
			commonMap.put("erp_bz", bz);
			
		}
		return bz;
	}


	private void dealAddress(Map<String, String> ErpMap,
			Map<String, String> commonMap, String jhdz) {
		ErpMap.put("address", jhdz);
		if(StringUtils.isNotBlank(jhdz)){//交货地址 样例：房志远 15506555569 华东 山东 菏泽市 山东菏泽东明县苹果小区东门富德生命人寿
			logger.info("交货地址解析："+jhdz);
			try {
				String[] dzArray = jhdz.replace("\t", " ").replace("\n", " ").trim().split(" ");
				int length = dzArray.length;
				commonMap.put("address", dzArray[length-1]);//最后一个是详细地址
				if(length>1){//手机号
					String manager = dzArray[0].trim();
					commonMap.put("manager", manager);
					String phone = dzArray[1].trim();
					if(phone.length()<18 && DataUtil.isStr2Num(phone)){
						commonMap.put("manager_phone", dzArray[1]);//手机号
					}
				}
			} catch (Exception e) {
				logger.error("解析地址错误："+jhdz,e);
			}
		}
	}


	private String getHtInfo(String sessionCode, String orderNum, String htId) {
		String htTypes = null;
		if(StringUtils.isBlank(htId)){
			logger.info("发货单=" + orderNum + "详情中不存在合同");
		}else{
			htTypes = htDetailsErp(htId,sessionCode);// 合同类型 康加/SAAS
		}	
		logger.info("htTypes="+htTypes);
		return htTypes;
	}


	private String getHtTypeHierarchy(String htTypes) {
		String htTypeHierarchy="1";
		if (StringUtils.isBlank(htTypes) || "康加".equals(htTypes)) {
			htTypeHierarchy = "1";
		} else if (htTypes.equals("SAAS")) {
			htTypeHierarchy = "2";
		} else {
			htTypeHierarchy = "3";
		}
		return htTypeHierarchy;
	}


	private String getPayOrderDeliverRequestParams(String sessionCode, String fhbh,
			String dataNew) {
		String json  = "{session:\""+sessionCode+"\",cmdkey:\"refresh\", datas:[";
        json += " {id:\"stype\", val:\"0\"},";		//列表模式
        json += " {id:\"datatype\", val:\"\"},";		//列表模式
        json += " {id:\"ord\", val:\"\"},";		//列表数据检索条件
        json += " {id:\"remind\", val:\"0\"},";		//提醒类型
        json += " {id:\"checktype\", val:\"radio\"},";		//关联单据选择模式
        json += " {id:\"title\", val:\"\"},";		//发货主题
        if(StringUtils.isNotBlank(fhbh)){
        	 json += " {id:\"fhbh\", val:\""+fhbh+"\"},";		//发货单号
        	 json += " {id:\"dateSF_0\", val:\"\"},";		//实发日期
        }else{
        	 json += " {id:\"fhbh\", val:\"\"},";		//发货单号
        	 json += " {id:\"dateSF_0\", val:\""+dataNew+"\"},";		//实发日期
        }
       
        json += " {id:\"dateYF_0\", val:\"\"},";		//应发日期
      
        json += " {id:\"fhfs\", val:\"\"},";		//发货方式
        json += " {id:\"khmc\", val:\"\"},";		//客户名称
        json += " {id:\"area\", val:\"\"},";		//客户区域
        json += " {id:\"cateid\", val:\"\"},";		//发货人
        json += " {id:\"searchKey\", val:\"\"},";		//快速检索条件
        json += " {id:\"pagesize\", val:\"200\"},";		//每页记录数
        json += " {id:\"pageindex\", val:\"1\"},";		//数据页标
        json += " {id:\"_rpt_sort\", val:\"\"}";		//排序字段
        json += "]}";
		return json;
	}


	private String getPayOrderDeliverSearchDate() {
		String dataNew="";
		int beforeDay = -1;
		if("2020-09-14".equals(DateUtil.getCurrentDate())){
			beforeDay=-4;
		}
        Date dt = DateUtil.dateDiff(new Date(), Calendar.DATE,beforeDay);;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        dataNew=sdf.format(dt);
		return dataNew;
	}
	
	
	private void dealMapParam(Map<String, String> neMap,String neType,String hierarchy){
		Map<String,String> paramMap = new HashMap<String,String>();
		paramMap.put("operator_type", "1");
		paramMap.put("kj_device_type", neType);
		paramMap.put("hierarchy", hierarchy);
		List<Map<String,Object>> configMapList = neDefaultConfigService.getNeDefaultConfig(paramMap);
		if(configMapList!=null && configMapList.size()>0){
			Map<String,Object> configMap = configMapList.get(0);
			putMapValue(neMap, configMap);
		}else{
			neMap.put("device_type_id", "2");
			neMap.put("device_status", "1");//待激活
			neMap.put("tariff_package_id", "2");
		}
	}

	private static final List<String> NoMatchKey = Arrays.asList("config_id","kj_device_type","operator_type","company_id","hierarchy");
	
	private void putMapValue(Map<String, String> neMap,Map<String, Object> configMap) {
		for(Entry<String, Object> entry: configMap.entrySet()){
			String key = entry.getKey();
			if(NoMatchKey.contains(key)){
				continue;
			}
			Object valObj = entry.getValue();
			if(valObj!=null){
				String valStr = valObj.toString();
				if(StringUtils.isNotBlank(valStr)){
					neMap.put(key, valStr);
				}
			}
		}
		
	}
	//发货明细
	private List<List> payOrderDetailsErp(String orderId,String sessionCode) {
		String json = "{session:\""+sessionCode+"\",cmdkey:\"refresh\", datas:[";
        json += " {id:\"ord\", val:\""+orderId+"\"},";		//
        json += " {id:\"pagesize\", val:\"200\"},";		//每页记录数
        json += " {id:\"pageindex\", val:\"1\"},";		//数据页标
        json += " {id:\"_rpt_sort\", val:\"\"}";		//排序字段
        json += "]}";
        Map<String, String> erpMap=new HashMap<String,String>();
        logger.info("发货单："+orderId+",明细请求报文："+json);
        try{
            URL url = new URL("http://39.105.193.238:81/SYSA/mobilephone/storemanage/sent/moresendlist.asp");
            HttpURLConnection cn = (HttpURLConnection) url.openConnection();
            cn.setDoOutput(true);
            cn.setDoInput(true);
            cn.setUseCaches(false);
            cn.setInstanceFollowRedirects(true);
            cn.setRequestMethod("POST");
            //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
            cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
            cn.connect();
            OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
            out.append(json);
            out.flush();
            out.close();
            int length = (int) cn.getContentLength();
            InputStream is = cn.getInputStream();
          
            if (length != -1) {
                byte[] data = new byte[length];
                byte[] temp = new byte[512];
                int readLen = 0;
                int destPos = 0;
                while ((readLen = is.read(temp)) > 0) {
                    System.arraycopy(temp, 0, data, destPos, readLen);
                    destPos += readLen;
                }
                String result = new String(data, "UTF-8");
                logger.info("发货单："+orderId+",明细响应报文："+result);
                JSONObject json_test = JSONObject.fromObject(result);
                JSONObject jsonw = JSONObject.fromObject(json_test.get("body"));
                JSONObject jsone = (JSONObject) jsonw.get("source");
                JSONObject jsonr = (JSONObject) jsone.get("table");
                List<List> list = (List<List>) jsonr.get("rows");
               return list;
         //       System.out.println();  //输出接口返回结果
            }
        } catch(Exception e) {
        	logger.error("ERP发货单详情同步失败", e);
        }
        return null;
		
	}

	private String htDetailsErp(String htId,String sessionCode) {
		String json = "{session:\""+sessionCode+"\", datas:[";
        json += " {id:\"ord\", val:\""+htId+"\"},";		//数据唯一标识
        json += " {id:\"_insert_rowindex\", val:\"\"},";		//
        json += " {id:\"debug\", val:\"\"}";		//
        json += "]}";
        String htType = null;
        try{
            URL url = new URL("http://39.105.193.238:81/SYSA/mobilephone/salesmanage/contract/billservice.asp");
            HttpURLConnection cn = (HttpURLConnection) url.openConnection();
            cn.setDoOutput(true);
            cn.setDoInput(true);
            cn.setUseCaches(false);
            cn.setInstanceFollowRedirects(true);
            cn.setRequestMethod("POST");
            //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
            cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
            cn.connect();
            OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
            out.append(json);
            out.flush();
            out.close();
            int length = (int) cn.getContentLength();
            InputStream is = cn.getInputStream();
            if (length != -1) {
                byte[] data = new byte[length];
                byte[] temp = new byte[512];
                int readLen = 0;
                int destPos = 0;
                while ((readLen = is.read(temp)) > 0) {
                    System.arraycopy(temp, 0, data, destPos, readLen);
                    destPos += readLen;
                }
                String result = new String(data, "UTF-8");
                logger.info("查询合同["+htId+"]result="+result);
                JSONObject json_test = JSONObject.fromObject(result);
                JSONObject jsonw = JSONObject.fromObject(json_test.get("body"));
                JSONObject jsone = (JSONObject) jsonw.get("bill");
                List list = (List) jsone.get("groups");
                JSONObject jsonv = (JSONObject) list.get(4);
                List listv = (List) jsonv.get("fields");
                JSONObject jsonb = (JSONObject)listv.get(0);
                htType = (String) jsonb.get("text");
              //  System.out.println(htType);  //输出接口返回结果 康加/SAAS
            }
        } catch(Exception e) {
        	logger.error("ERP合同详情同步失败", e);
        }
		return htType;
		
	}
	
	private boolean isFHInDb(String orderNum){
		int orderNumCut = erpStockRecordDao.selectOrderNumCut(orderNum);
		return orderNumCut>0;
	}
	
	
	private boolean isTHInDb(String orderNum){
		Object objInRedis = redisUtil.get(Common.REDIS_ERP_TH_KEY_NAME+orderNum);
		if(objInRedis==null){
			int orderNumCut = erpStockRecordDao.selectOrderNumCut(orderNum);
			redisUtil.set(Common.REDIS_ERP_TH_KEY_NAME+orderNum, orderNum);
			if (orderNumCut >0) {
				return true;
			}
		}else{
			return true;
		}
		return false;
	}

	/**
	 * 退货单
	 * */
	@Override
	public void salesReturnDeliverService(String sessionCode)  {
		Map<String,String> erpMap = new HashMap<>();
		String json = "{session:\""+sessionCode+"\",cmdkey:\"refresh\", datas:[";
        json += " {id:\"stype\", val:\"0\"},";		//列表模式
        json += " {id:\"datatype\", val:\"\"},";		//列表模式
        json += " {id:\"ord\", val:\"\"},";		//列表数据检索条件
        json += " {id:\"remind\", val:\"0\"},";		//提醒类型
        json += " {id:\"rkbh\", val:\"\"},";		//入库编号
        json += " {id:\"title\", val:\"\"},";		//入库主题
        json += " {id:\"rkzt\", val:\"3\"},";		//入库状态  待审批=1;未通过=2;已入库=3
        json += " {id:\"rklb\", val:\"2\"},";		//入库类别  2:退货入库
        json += " {id:\"glgys\", val:\"\"},";		//关联供应商
        json += " {id:\"glcg\", val:\"\"},";		//关联采购
        json += " {id:\"searchKey\", val:\"\"},";		//快速检索条件
        json += " {id:\"pagesize\", val:\"20\"},";		//每页记录数
        json += " {id:\"pageindex\", val:\"1\"},";		//数据页标
        json += " {id:\"_rpt_sort\", val:\"\"}";		//排序字段
        json += "]}";
        String urls = "http://39.105.193.238:81/SYSA/mobilephone/storemanage/kuin/list.asp";
        String dataNew=DateUtil.getSpecifiedDayString(-1,DateUtil.DATE_FORMAT_1);
//        Date dt = new Date();
//        dataNew="2019-11-26";
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        dataNew=sdf.format(dt);
		try {
			List<List> reList = commandErp(json,urls);
			if(reList==null){
				logger.info(dataNew+",未查询到退货单");
				return;
			}
			logger.info("查询到退货单"+reList.size()+"条");
//			List<String> stringList = new ArrayList<>();//
	        for (List value : reList) {
	            if (value.get(0)==null || StringUtils.isBlank(value.get(0).toString()) || value.get(2)==null || StringUtils.isBlank(value.get(2).toString())){
	            	logger.info("退单号没有ID");
	            	continue;
	            }
	            String orderNum = (String) value.get(2);
				String ord = (String) value.get(0);//退单ID
//            	String oDate = (String)value.get(8);
//            	Date date1 = sdf.parse(oDate);
//                Date date2 = sdf.parse(dataNew);
//                boolean after = date1.before(date2);//
//				if (after == true) {
//					logger.info("退单号=" + orderNum+",为历史订单，不需同步");
//					continue;
//				}
				
				
				if(isTHInDb(orderNum)){
					logger.info("退单号=" + orderNum+",为历史订单，不需同步");
					continue;
				}
				
				
				String returnJson = "{session:\""+sessionCode+"\",cmdkey:\"refresh\", datas:[";
            	returnJson += " {id:\"ord\", val:\""+ord+"\"},";		//
            	returnJson += " {id:\"pagesize\", val:\"200\"},";		//每页记录数
            	returnJson += " {id:\"pageindex\", val:\"1\"},";		//数据页标
            	returnJson += " {id:\"_rpt_sort\", val:\"\"}";		//排序字段
            	returnJson += "]}";
                String returnUrls = "http://39.105.193.238:81/SYSA/mobilephone/storemanage/kuin/MoreKuinList.asp";
                erpMap.put("erp_time", (String)value.get(8));
                erpMap.put("order_num", (String)value.get(2));
                erpMap.put("order_id", (String)value.get(0));
                URL afterUrl = new URL(returnUrls);
                HttpURLConnection cn = (HttpURLConnection) afterUrl.openConnection();
                cn.setDoOutput(true);
                cn.setDoInput(true);
                cn.setUseCaches(false);
                cn.setInstanceFollowRedirects(true);
                cn.setRequestMethod("POST");
                //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
                cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
                cn.connect();
                OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
                out.append(returnJson);
                out.flush();
                out.close();
                int length = (int) cn.getContentLength();
                InputStream is = cn.getInputStream();
                if (length != -1) {
                    byte[] data = new byte[length];
                    byte[] temp = new byte[512];
                    int readLen = 0;
                    int destPos = 0;
                    while ((readLen = is.read(temp)) > 0) {
                        System.arraycopy(temp, 0, data, destPos, readLen);
                        destPos += readLen;
                    }
                    String result = new String(data, "UTF-8");
                    JSONObject json_test = JSONObject.fromObject(result);
                    JSONObject jsonw = JSONObject.fromObject(json_test.get("body"));
                    JSONObject jsone = (JSONObject) jsonw.get("source");
                    JSONObject jsonr = (JSONObject) jsone.get("table");
                    List<List> list = (List<List>) jsonr.get("rows");
                    if(list==null || list.size()==0){
                    	logger.info("退单号=" + orderNum+",不包含设备，不需同步");
    					continue;
                    }
                    logger.info("退单号=" + orderNum+",包含"+list.size()+"条明细，result="+result);
	                for (List snValue : list) {
//	                    if (snValue.get(18)==null||StringUtils.isBlank(snValue.get(18).toString())) {
	                	if (snValue.get(22)==null||StringUtils.isBlank(snValue.get(22).toString())) {
	                    	logger.info("退单号=" + orderNum+",不包含设备SN，不需同步");
	    					continue;
	                    }
//	                    String sn_num = (String) snValue.get(18);
	                	String sn_num = (String) snValue.get(22);
	                	erpMap.put("sn_num", sn_num);
	                	erpMap.put("is_return_goods", "1");
	                	Map<String, Object> snMaps = deviceService.findNeDetailByNeNo(sn_num);
	                	if (snMaps==null) {//xinjianSN
	//                		int snId = erpStockRecordDao.selectSnId();
	//                		int nextSnId = snId+1;
	//                		erpMap.put("ne_id", String.valueOf(nextSnId));
	//                		erpMap.put("company_id", "4");
	//                		erpMap.put("create_date", dataNew);
	                	//	erpStockRecordDao.insertNe(erpMap);
	                    //	snMaps = erpStockRecordDao.selectSnDevice(snMap);
	                		logger.info("退单号=" + orderNum+",设备不存在,sn="+sn_num);
	                    	erpMap.put("operate_desc", "设备不存在,sn="+sn_num);
						}else{
							String kj_device_type = snMaps.get("kj_device_type")==null?"":snMaps.get("kj_device_type").toString();
							String returnCompanyId = "5";
							if(kj_device_type.startsWith("KH")){
								returnCompanyId = "8";
							}
							erpMap.put("company_id", returnCompanyId);
							erpMap.put("hierarchy", snMaps.get("hierarchy").toString());
	                    	String neId = String.valueOf(snMaps.get("ne_id"));
	                    	erpMap.put("ne_id", neId);
	                        String o_companyId = String.valueOf(snMaps.get("company_id"));
	                        erpMap.put("o_company_id", o_companyId);
	                        erpMap.put("o_hierarchy", (String) snMaps.get("hierarchy"));
	                        erpMap.put("update_date", dataNew);
	                        erpMap.put("operate_result", "1");
							erpMap.put("create_by", "5");
							
							Map<String,String> neMap = new HashMap<String,String>();
							neMap.put("oper_type", "1");
							neMap.put("ne_id_batch", neId);
							neMap.put("is_hq", "true");
							neMap.put("target_company_id", returnCompanyId);
							neMap.put("source_company_id", o_companyId);
							neMap.put("realname", "ERP系统用户");
							neMap.put("update_by", "5");
							neMap.put("update_date", DateUtil.getCurrentTime());
	                    	deviceService.reverseNeToCmp(neMap);
						}
	                	erpStockRecordDao.insertRecord(erpMap);
	                }
                }
	        }
		} catch (Exception e) {
			logger.error("ERP退货单同步失败", e);
		}
	}
	
	
	
	
	
	
	/**
	 * 发货/退货处理http返回消息
	 * @param json
	 * @param urls
	 * @return
	 * @throws IOException
	 */
	private List<List> commandErp(String json, String urls) throws IOException {
		logger.info("commandErp请求报文：" + json);
		List<List> list = new ArrayList<List>();
		String result = getResult(json, urls);
		logger.info("commandErp接收报文：" + result);
		JSONObject json_test = JSONObject.fromObject(result);
		JSONObject jsonw = JSONObject.fromObject(json_test.get("body"));
		JSONObject jsone = (JSONObject) jsonw.get("source");
		JSONObject jsonr = (JSONObject) jsone.get("table");
		list = (List<List>) jsonr.get("rows");
		return list;

	}
	
	/**
	 * 发货详情处理http返回消息
	 * @param json
	 * @param urls
	 * @return
	 * @throws IOException
	 */
	private List sendDetailErp(String json, String urls) throws Exception {
		logger.info("sendDetailErp请求报文：" + json);
		List list = new ArrayList();
		String result = getResult(json, urls);
		if(StringUtils.isBlank(result)){
			return null;
		}
		logger.info("sendDetailErp接收报文：" + result);
		JSONObject jsonResult = JSONObject.fromObject(result);
		JSONObject jsonBody = JSONObject.fromObject(jsonResult.get("body"));
		JSONObject jsone = (JSONObject) jsonBody.get("bill");
		list = (List)jsone.get("groups");
		return list;

	}



	private String getResult(String json, String urls)
			throws MalformedURLException, IOException, ProtocolException,
			UnsupportedEncodingException {
		Map<Object, List> map = new HashMap<>();
		URL url = new URL(urls);
		HttpURLConnection cn = (HttpURLConnection) url.openConnection();
		cn.setDoOutput(true);
		cn.setDoInput(true);
		cn.setUseCaches(false);
		cn.setInstanceFollowRedirects(true);
		cn.setRequestMethod("POST");
		// 接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
		cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
		cn.connect();
		OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(),
				"UTF-8");
		out.append(json);
		out.flush();
		out.close();
		int length = (int) cn.getContentLength();
		InputStream is = cn.getInputStream();
		
		String result = "";
		if (length != -1) {
			byte[] data = new byte[length];
			byte[] temp = new byte[512];
			int readLen = 0;
			int destPos = 0;
			while ((readLen = is.read(temp)) > 0) {
				System.arraycopy(temp, 0, data, destPos, readLen);
				destPos += readLen;
			}
			result = new String(data, "UTF-8");
		}
		return result;
	}
	
	public static void main(String[] args) {
		String session="45b7bba131bf44960049cb659a6348e54c3f0d24c445ab46582d6067164617367b17525b1232d2fc524206f6d0d746c6d6f999438b27cf7f";
		String orderId= "3634";
		new ErpServiceImpl().sendDetail(orderId, session);
		new ErpServiceImpl().getNeList("FH_20210809004",orderId, session);
//		String jhdz = "李慧代新华人寿收	13688326180 西南 四川 成都 成都市成华区望平街滨河路8号亚朵酒店销售部";
//		String jhdz = sendInfoMap.get("jhdz");
//		if(StringUtils.isNotBlank(jhdz)){//交货地址 样例：房志远 15506555569 华东 山东 菏泽市 山东菏泽东明县苹果小区东门富德生命人寿
//			String[] dzArray = jhdz.replace("\t", " ").replace("\n", " ").trim().split(" ");
//			int length = dzArray.length;
//			String manager = dzArray[0].trim();
//			System.out.println(manager);
////			if(manager.length()<10){//以防不是名字
////			}
//			String address = dzArray[length-1];//最后一个是详细地址
//			System.out.println(address);
//			if(length>1){//手机号
//				String phone = dzArray[1].trim();
//				if(phone.length()<18){
//					String manager_phone= dzArray[1];//手机号
//					System.out.println(manager_phone);
//				}
//			}
//			System.out.println("");
//		}
		
	}
}
