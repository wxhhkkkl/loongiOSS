package com.plat.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IDeviceDao;
import com.plat.dao.IOrgUserDao;
import com.plat.dao.IProfitDao;
import com.plat.dao.plat.IErpAckOrderDao;
import com.plat.dao.plat.TariffPackageDao;
import com.plat.service.IDeviceService;
import com.plat.util.Common;
import com.plat.util.DataUtil;
import com.plat.util.DateUtil;
import com.plat.util.HttpUtil;
import com.plat.util.sys.SysProperty;

@Service
public class DeviceServiceImpl implements IDeviceService {
	private Logger logger = Logger.getLogger(DeviceServiceImpl.class);
	@Resource
	private IDeviceDao deviceDao;
	@Resource
	private IOrgUserDao orgUserDao;
	@Resource
	private TariffPackageDao tariffPackageDao;
	@Resource
	private IProfitDao profitDao;
	@Resource
	private HttpUtil httpUtil;
	@Autowired
	private SysProperty sysProperty;
	@Resource
	private IErpAckOrderDao erpAckOrderDao;

	@Override
	public List<Map<String, Object>> findCarByCompanyId(String companyId) {
		return deviceDao.findCarByCompanyId(companyId);
	}
	@Override
	public Integer findCarCmdByCompanyIdCnt(Map<String, String> map) {
		return deviceDao.findCarCmdByCompanyIdCnt(map);
	}
	@Override
	public List<Map<String, Object>> findCarCmdByCompanyId(Map<String, String> map) {
		return deviceDao.findCarCmdByCompanyId(map);
	}
	@Override
	public List<Map<String, Object>> findCarByNeId(String neId) {
		List<Map<String, Object>> rtnlist = new ArrayList<Map<String, Object>>();
		if(StringUtils.isNotBlank(neId)){
			List<String> list = new ArrayList<String>();
			String[] ne_id_arr = neId.split("\\$");
			for (String ne_id : ne_id_arr) {
				list.add(ne_id);
			}
			 rtnlist = deviceDao.findCarByNeId(list);
		}
		
		return rtnlist;
	}
	/**
	 * 根据设备ID查询设备信息
	 * @author NIUZHEN
	 */
	@Override
	public Map<String, Object> findNeByNeId(String neId) {
		return deviceDao.findNeByNeId(neId);
	}
	@Override
	public Integer findNeByCompanyIdCnt(Map<String, String> map) {
		return deviceDao.findNeByCompanyIdCnt(map);
	}
	@Override
	public List<Map<String, Object>> findNeByCompanyId(Map<String, String> map) {
		return deviceDao.findNeByCompanyId(map);
	}
	@Override
	public List<Map<String, Object>> findNeByCmpId(String u_companyId) {
		return deviceDao.findNeByCmpId(u_companyId);
	}
	@Override
	public String addNeInfo(Map<String, String> nemap) {
		String nextid = "";
		HashMap<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		orgUserDao.callprcGetSequence(nextmap);
		nemap.put("ne_id", nextmap.get("nextid"));
		int rows = deviceDao.addNeInfo(nemap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String updateNeInfo(Map<String, String> nemap) {
		int rows = deviceDao.updateNeInfo(nemap);
//		if(rows>0){//回灌dtcenter
//			changeOldSys(nemap);
//		}
		
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}
	/**
	 * 设备发货
	 */
	@Override
	public String sendNe(Map<String, String> nemap) {
		int rows = deviceDao.sendNe(nemap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}
	/**
	 * 回灌1000 套餐信息和激活状态，版本类型通过触发器触发,已放弃回灌
	 * @param map
	 */
	@Deprecated
	private void changeOldSys(Map<String,String> map) {
		if(!map.containsKey("tariff_package_id") && StringUtils.isBlank(map.get("device_status"))){
			return;
		}
		Map<String, Object> ne = findNeByNeId(map.get("ne_id"));
		if(ne!=null){
			map.put("ne_no", (String)ne.get("ne_no"));
			map.put("mac_address", ne.get("mac_address")==null?"":ne.get("mac_address").toString());
			//先判断在不在
			try {
				if(map.containsKey("tariff_package_id")){
					List<Map<String, Object>> oldNeList = tariffPackageDao.findNeTariffPackageInfo(map);
					if(oldNeList==null || oldNeList.size()==0){
						logger.error("select ne in dtcenter sn="+ne.get("ne_no"));
					}else{
						for(int i=0;i<oldNeList.size();i++){
							Map<String,Object> oldNe = oldNeList.get(i);
							String oldId = oldNe.get("device_id")+"";
							map.put("device_id", oldId);
							Object oldPackageId = oldNe.get("package_id");
							if(StringUtils.isBlank(map.get("tariff_package_id"))){
								if(oldPackageId!=null) {
									tariffPackageDao.delete(map);
								}
								
							}else {

								if(oldPackageId==null || oldPackageId.equals("null")){
									//新增
									tariffPackageDao.addNeTariffPackageInfo(map);
								}else{
									//再更新
									tariffPackageDao.updateNeTariffPackageInfo(map);
								}
							}
							
							
						}
					}
				}
				//更新激活状态
				if(StringUtils.isNotBlank(map.get("device_status"))){
					deviceDao.activeNeStatus(map);
				}
			} catch (Exception e) {
				logger.error(e);
			}
		}
	
	

	}
	
	@Override
	public String addCarInfo(Map<String, String> carmap) {
		int rows = deviceDao.addCarInfo(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}
	/* (non-Javadoc)
	 * @see com.plat.service.IDeviceService#updateCarInfo(java.util.Map)
	 */
	@Override
	public String updateCarInfo(Map<String, String> carmap) {
		int rows = deviceDao.updateCarInfo(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}
	/* (non-Javadoc)
	 * @see com.plat.service.IDeviceService#findAlarmNe()
	 */
	@Override
	public Integer findAlarmNeCnt(Map<String, String> map) {
		return deviceDao.findAlarmNeCnt(map);
	}
	@Override
	public List<Map<String, Object>> findAlarmNe(Map<String, String> map) {
		return deviceDao.findAlarmNe(map);
	}
	@Override
	public Integer findCarNeInfoCnt(Map<String, String> map) {
		return deviceDao.findCarNeInfoCnt(map);
	}
	@Override
	/**
	 * 查询设备列表
	 * @author NIUZHEN
	 */
	public List<Map<String, Object>> findCarNeInfo(Map<String, String> map) {
		return deviceDao.findCarNeInfo(map);
	}
	@Override
	public Integer findNeInfoByAreaCnt(Map<String, String> map) {
		return deviceDao.findNeInfoByAreaCnt(map);
	}
	@Override
	public List<Map<String, Object>> findNeInfoByArea(Map<String, String> map) {
		return deviceDao.findNeInfoByArea(map);
	}
	@Override
	public Integer findCarNeInfoBySearchCnt( Map<String, String> map) {
		return deviceDao.findCarNeInfoBySearchCnt(map);
	}
	@Override
	public List<Map<String, Object>> findCarNeInfoBySearch( Map<String, String> map) {
		return deviceDao.findCarNeInfoBySearch(map);
	}
	@Override
	public Integer searchNeInfoCnt(Map<String, String> map) {
		return deviceDao.searchNeInfoCnt(map);
	}
	@Override
	public List<Map<String, Object>> searchNeInfo(Map<String, String> map) {
		return deviceDao.searchNeInfo(map);
	}
	@Override
	public String deleteNeByNeId(String ne_id) {
			String msg = Common.FAILURE;
			int delrows = deviceDao.deleteNeByNeId(ne_id);
			if(delrows > 0){
				msg = Common.SUCCESS;
			}
			return msg;
	}
	
	
	
	@Override
	public String delRelationNeAndUser(Map<String, String> map) {
		String msg =Common.FAILURE;
		int delrows = deviceDao.delRelationNeAndUser(map);
		if(delrows>0) {
			msg = Common.SUCCESS;
		}
		return msg;
	}
	@Override
	public Map<String, String> clearHistoryData(String neIDs) {
 
		Map<String, String> cmap = new HashMap<String, String>();
		cmap.put("neIDs", neIDs);
		cmap.put("errorcode ", "0");
		deviceDao.clearHistoryData(cmap);
		return cmap;
	} 
	
	
	@Override
	public String confirmAlarm(String batch_ne_no, String username) {
			String msg = Common.FAILURE;
			Map<String, Object> tempmap = new HashMap<String, Object>();
			List<String> ne_no_list = new ArrayList<String>();
			if(StringUtils.isNotBlank(batch_ne_no)){
				String[] ne_no_arr = batch_ne_no.split("\\$");
				for (String ne_no : ne_no_arr) {
					ne_no_list.add(ne_no);
				}
				tempmap.put("list", ne_no_list);
				tempmap.put("username", username);
				int delrows = deviceDao.confirmAlarm(tempmap);
				if(delrows > 0){
					msg = Common.SUCCESS;
				}
			}
			return msg;
	}
	@Override
	public Map<String, String> findNeStatusChart(String company_id) {
//		Map<String, String> rtnmap = new HashMap<String, String>();
		//List<Map<String, Object>> nelist = deviceDao.findNeStatusChart();
		Map<String, String> cmap = new HashMap<String, String>();
		cmap.put("company_id", company_id);
		cmap.put("neTotalCount", "0");
		cmap.put("neAlarmCount", "0"); 
		 deviceDao.prcGetCompanyNeAlarmCount(cmap);
		return cmap;
	} 
	@Override
	public Map<String, String> setNePassword(String platUserID,String neID,String NEPassword,String isDefaultPassword) {
		Map<String, String> cmap = new HashMap<String, String>();
		cmap.put("platUserID", platUserID);
		cmap.put("neID", neID);
		cmap.put("NEPassword", NEPassword); 
		cmap.put("isDefaultPassword", isDefaultPassword);
		cmap.put("errorcode", "0"); 
		deviceDao.setNePassword(cmap);
		return cmap;
	} 
	@Override
	@Transactional
	/**
	 * 
	 * 分销退货逻辑
	 * 
	 * 必填 map:
	 * 	ne_id_batch 设备id集合
	 * 	target_company_id 目标机构id
	 * 	oper_type 类型 1 系统退货 2系统分销 3ERP发货
	 *  is_hq 是否总部
	 *  update_by 操作用户id
	 * 	update_date 操作时间
	 * 
	 */
	public String reverseNeToCmp(Map<String, String> map){
		try {
			String oper_type = map.get("oper_type");
			String ne_id_batch = map.get("ne_id_batch");
			String isHq = map.get("is_hq");
			boolean is_hq=Boolean.valueOf(isHq);
			map.put("is_hq", String.valueOf(is_hq));
			String[] ids = ne_id_batch.split(",");
			String target_company_id = map.get("target_company_id");
			String source_company_id =map.get("source_company_id");
			map.put("company_id",source_company_id);
			
			Map<String,Object> target_company = orgUserDao.loadOrginfo(target_company_id);
			if(target_company==null){
				logger.error("未找到宿机构："+target_company_id);
				return Common.FAILURE;
			}
			map.put("target_hierarchy", target_company.get("hierarchy").toString());
			Map<String,Object> source_company = orgUserDao.loadOrginfo(source_company_id);
			if(source_company==null){
				logger.error("未找到源机构："+source_company_id);
				return Common.FAILURE;
			}
			
			String target_userplatId=getUserplatId(target_company_id);
			
			String source_userplatId =getUserplatId(source_company_id);
			
			boolean isChangeKjPlatform = false;//是否变更了康加平台用户体系
			logger.info("target_userplatId="+target_userplatId+",source_userplatId="+source_userplatId);
			if(StringUtils.isNotBlank(target_userplatId) || StringUtils.isNotBlank(source_userplatId)){//是康加平台设备
//				map.put("device_status", "2");
//				if(StringUtils.isNotBlank(target_userplatId)&& StringUtils.isNotBlank(source_userplatId) && target_userplatId.equals(source_userplatId)){//未变更用户体系
//				}else{
					isChangeKjPlatform = true;
//				}
			}else{
//				map.put("device_status", "1");
			}
			logger.info("更换平台 ："+isChangeKjPlatform);
			if(oper_type.equals("1") ){//退货：系统退货按钮
				if(is_hq){//总部退货，初始化
					map.put("device_status", "0");
				}
				//退货清除资源方
				clearUserNeByReturn(is_hq, ne_id_batch, source_company_id);
				map.put("hierarchy", source_company.get("hierarchy").toString());
				profitDao.deleteAllFeeNeByNeId(map);//清空分润配置
				deviceDao.deleteRentInfo(map);//退货租赁设备,查询用户名下子客户的租赁信息。将子客户的租赁信息清空
			}
			
			map.put("create_name", map.get("realname"));
			map.put("create_by", map.get("update_by"));
//			clearUserNe(map);//清除资源方关系
			int countflag=0;

			for(String id:ids) {
				if(StringUtils.isBlank(id)){
					continue;
				}
				
				Map<String,Object> neMap = deviceDao.findNeByNeId(id);
				if(neMap==null || neMap.size()==0){
					logger.error("ID="+id+"退货/分销未找到设备");
					continue;
				}
				map.put("sn_num", neMap.get("ne_no").toString());
				map.put("ne_id", id);
				if(isChangeKjPlatform){//康加平台
					logger.info("更换平台 sn_num="+neMap.get("ne_no").toString());
					map.put("isAdd", !oper_type.equals("1")+"");
					map.put("userplatId", target_userplatId);
					Map sendMap = new HashMap();
					
					//ERP确认单
					if(StringUtils.isNotBlank(map.get("ack_order_no"))){
						Map<String,Object> eao = erpAckOrderDao.getByOrderNo(map.get("ack_order_no"));
						if(eao!=null){
							Set<Entry<String, Object>> entries=eao.entrySet();
					        for (Map.Entry entry:entries){
					        	sendMap.put(DataUtil.camelName(entry.getKey().toString()), entry.getValue());
					        }
					        //设备属性
					        if("3".equals(eao.get("reverse_type").toString())){
					        	map.put("device_name", eao.get("shop_name")==null?"":eao.get("shop_name").toString());
					        	map.put("address", eao.get("address")==null?"":eao.get("address").toString());
					        	map.put("manager", eao.get("manager")==null?"":eao.get("manager").toString());
					        	map.put("manager_phone", eao.get("manager_phone")==null?"":eao.get("manager_phone").toString());
					        	map.put("address", eao.get("address")==null?"":eao.get("address").toString());
					        	map.put("tariff_package_id", "14");
					        	map.put("device_type_id", "2");
					        	map.put("device_report", "124");
					        	map.put("payment_type", "5");
					        	map.put("report_source", "1");
					        }
					        
						}
					}
					Object deviceTypeObj =neMap.get("kj_device_type");
					if(deviceTypeObj!=null){//@TODO 这里要获取设备大类，暂时使用设备SN做处理
						sendMap.put("deviceGroup", neMap.get("ne_no").toString().startsWith("MK")?1:0);	
					}
					
					sendMap.put("reverseType", oper_type);
					sendMap.put("deviceType", deviceTypeObj);
					
					sendMap.put("reverseTime", DateUtil.getCurrentTime());
					sendMap.put("targetCompanyId", target_company_id);
					sendMap.put("userplatId", target_userplatId);
					sendMap.put("snNum", neMap.get("ne_no").toString());
					sendNeToQpkj(sendMap,!oper_type.equals("1"));
				}
				
				if(oper_type.equals("3")) {
//					dealNeParam(neMap, is_hq, map);//康浩清除设备属性
					clearNeParam(map);
					//记录日志
					
					
				}else{//分销,考虑的是目标组织
					//口令，将res表的hierarchy变更为组织即可，这里不做逻辑
					
					//deleteRelationByNeId(id);//清除资源方设备,这块有问题，需要根据组织清除
					clearUserNeByReverse(source_company, target_company, id);
					//分润
					feesplitNeForReverse(map);
					if("1".equals(oper_type)){
						dealNeParam(neMap, true, map);
					}
				}
				if(oper_type.equals("3")) {//ERP 发货配置默认4G卡结算规则
					Object typeObj = neMap.get("kj_device_type");
					if(typeObj!=null){
						String type = typeObj.toString();
						if(deviceTypeArr.indexOf(","+type+",")>-1){
							addNeCardAccountConfig(map, true);	
						}
					}
				}
				//退货分销逻辑
				int row = deviceDao.updateNeReverse(map);
//				boolean flag = insertDeviceAfterSaleLog(map);// 已经废弃
				if(row>0){
					countflag++;
				}
			}
			if(countflag==ids.length){
				return Common.SUCCESS;
			}else{
				return Common.FAILURE;
			}
		} catch (Exception e) {
			logger.error(e);
			throw e;
		}

	}
	
	
	
	private static final String deviceTypeArr = ",KH503,KJ201,KJ202,KJ101,KJ103,";
	
	private String getUserplatId(String source_company_id,String target_company_id){
		String userplatId = getUserplatId(target_company_id);
		if(userplatId==""){
			userplatId = getUserplatId(source_company_id);
		}
		return userplatId;
	}
	
	private String getUserplatId(String company_id){
		String userplat_id = "";
		Map<String,Object> company = orgUserDao.findUserplatId(company_id);
		if(company!=null ){
			userplat_id = company.get("userplat_id")==null?"":company.get("userplat_id").toString();
		}
		return userplat_id;
		
	}
	
	/**
	 * 康加平台系统同步数据
	 * @param erpMap
	 * @param realCompany
	 * @param rnUr
	 */
	private void sendNeToQpkj(Map<String, String> params,boolean isAdd) {
		try {
			String urlPath = "";
			if(isAdd){
				urlPath = "/erp/erpRelation/addByErp";
			}else{
				urlPath = "/erp/erpRelation/returnByErp";
			}
			String targetCompanyId = params.get("targetCompanyId");

			if(StringUtils.isNotBlank(targetCompanyId)){
				String rnUrl = orgUserDao.selectRnUrlByCompanyId(targetCompanyId);//域名地址
				logger.info("获取私有化部署智慧药师域名地址 rnUrl="+rnUrl);
				if (StringUtils.isNotBlank(rnUrl)){
					httpUtil.sendAsyncPostCard(rnUrl+urlPath, params);
				}
			}

//			httpUtil.sendAsyncPostCard(sysProperty.getValue("qpkj.url")+urlPath, params);

//			JSONObject reqJson = JSONObject.fromObject(rep);
			
		} catch (Exception e) {
			logger.error(e);
		}
	}
	
	
	/**
	 * 4G卡结算
	 * @param erpMap
	 * @param realCompany
	 * @param snString
	 */
	private void addNeCardAccountConfig(Map<String, String> map,boolean isAdd) {
		
		
		try {
			Map<String,Object> ncacMap = new HashMap<String,Object>();
			ncacMap.put("accountCompanyId", map.get("target_company_id"));
			ncacMap.put("accountHierarchy", map.get("target_hierarchy"));
			ncacMap.put("neCompanyId", map.get("target_company_id"));
			ncacMap.put("neHierarchy", map.get("target_hierarchy"));
			ncacMap.put("neId", map.get("ne_id"));
			ncacMap.put("snNum", map.get("sn_num"));
			ncacMap.put("accountPeriod", 2);
			ncacMap.put("accountPrice", 0);
			ncacMap.put("startDate", new Date());
			ncacMap.put("createBy", map.get("create_by"));
			ncacMap.put("createDate", new Date());
			String urlPath = "";
			if(isAdd){
				urlPath = sysProperty.getValue("platboot.necardaccountconfig.add");
			}
			httpUtil.sendAsyncPostCardWithParams(urlPath, ncacMap);
//			JSONObject reqJson = JSONObject.fromObject(rep);
			
		} catch (Exception e) {
			logger.error(e);
		}
	}
	
	
	/**
	 * 退货清空属性
	 * @param neMap
	 * @param isZongBuTuiHuo
	 * @param map
	 */
	private void dealNeParam(Map<String,Object> neMap,boolean isZongBuTuiHuo,Map<String,String> map){
		String ne_no = neMap.get("ne_no").toString();
		if(isZongBuTuiHuo && ne_no.startsWith("KH503")){//康浩租赁设备清除设备信息
//			clearNeParam(map);
			map.put("device_status", "0");
			map.put("handle_mode", "2");
			map.put("device_report", "152");
			
		}
	}
	private void clearNeParam(Map<String, String> map) {
		map.put("recharge_insepect_count", "");
		map.put("inspected_count", "");
		map.put("expiry_date", "");
		map.put("rent_start_date", "");
		if(!map.containsKey("rent_status")){
			map.put("rent_status", "0");
		}
//			
		map.put("device_name", "");
		if(!map.containsKey("manager")){
			map.put("manager", "");
		}
		if(!map.containsKey("manager_phone")){
			map.put("manager_phone", "");
		}
		
		if(!map.containsKey("tariff_package_id")){
			map.put("tariff_package_id", "2");
		}
		map.put("report_delaysecond", "0");//不延时
		map.put("send_report_type", "1");//是否推送报告 1:推送
		map.put("is_report_visible", "1");//可查看
		map.put("on_time", "");
		map.put("off_time", "");
		if(!map.containsKey("remark")){
			map.put("remark", "");
		}
		if(!map.containsKey("device_type_id")){
			map.put("device_type_id", "2");//运营
		}
//			
		map.put("province_id", "");
		map.put("city_id", "");
		map.put("region_id", "");
		if(!map.containsKey("address")){
			map.put("address", "");
		}
		
		map.put("scene1_id", "");
		map.put("scene2_id", "");
		map.put("scene_main_img_url", "");
		map.put("scene_front_img_url", "");
		map.put("scene_side_img_url", "");
		map.put("handle_mode", "0");
		map.put("belong_hierarchy", "");
		map.put("belong_company_id", "");
	}
	
	
	
	/**
	 * 退货清除资源方
	 * @param is_hq
	 * @param ne_ids
	 * @param company_id
	 */
	private void clearUserNeByReturn(boolean is_hq,String ne_ids,String company_id){
		if("true".equals(is_hq)){
			Map<String,String> returnmap = new HashMap<>();
			returnmap.put("ne_ids",ne_ids);
			deviceDao.deleteRelationByNeId(returnmap);
		}else{
			Map<String,String> delmap = new HashMap<>();
			delmap.put("company_id",company_id);
			delmap.put("ne_ids",ne_ids);
			deviceDao.delUserNeForReturn(delmap);
		}
	}
	/**
	 * 分销清除资源方
	 * @param source_company_id
	 * @param target_company_id
	 * @param neId
	 */
	private void clearUserNeByReverse(Map<String,Object> source_company,Map<String,Object> target_company,String ne_id){
		String hierarchy_o = source_company.get("hierarchy").toString();
		String hierarchy_t = target_company.get("hierarchy").toString();
		String[] split_o = hierarchy_o.substring(1,hierarchy_o.length()-1).split(",");
		String[] split_t = hierarchy_t.substring(1,hierarchy_t.length()-1).split(",");
		int length=0;
		if(split_o.length>=split_t.length){
			length=split_t.length;
		}else{
			length= split_o.length;
		}
		String company_id_c="";
		for(int i=0;i<length;i++){
			if(split_o[i]!=null&&split_t[i]!=null){
				if(split_o[i].equals(split_t[i])){
					continue;
				}else{
					company_id_c=split_o[i];
				}
			}
		}
		if(company_id_c!=""){
			Map<String,String> delmap = new HashMap<>();
			delmap.put("company_id",company_id_c);
			delmap.put("ne_id",ne_id);
			deviceDao.delUserNeForRevers(delmap);
		}
	}
	
	
	/**
	 * 清除资源方
	 * @param map
	 */
	@Deprecated
	private void clearUserNe(Map<String,String> map){
		String oper_type = map.get("oper_type");
		String ne_ids = map.get("ne_id_batch");
		String is_hq = map.get("is_hq");
		String company_id = map.get("company_id");
		String target_company_id = map.get("target_company_id");
		if(oper_type.equals("1")){//退货
			if("true".equals(is_hq)){
				Map<String,String> returnmap = new HashMap<>();
				returnmap.put("ne_ids",ne_ids);
				deviceDao.deleteRelationByNeId(returnmap);
			}else{
				Map<String,String> delmap = new HashMap<>();
				delmap.put("company_id",company_id);
				delmap.put("ne_ids",ne_ids);
				deviceDao.delUserNeForReturn(delmap);
			}
		}else{//分销
			String[] split = ne_ids.split(",");
			for (String id:split) {
				Map<String, Object> neByNeId = deviceDao.findNeByNeId(id);
				String company_id_o = neByNeId.get("company_id").toString();
				Map<String, Object> source_company = orgUserDao.loadOrginfo(company_id_o);
				Map<String, Object> target_company = orgUserDao.loadOrginfo(target_company_id);
				String hierarchy_o = source_company.get("hierarchy").toString();
				String hierarchy_t = target_company.get("hierarchy").toString();
				String[] split_o = hierarchy_o.substring(1,hierarchy_o.length()-1).split(",");
				String[] split_t = hierarchy_t.substring(1,hierarchy_t.length()-1).split(",");
				int length=0;
				if(split_o.length>=split_t.length){
					length=split_t.length;
				}else{
					length= split_o.length;
				}
				String company_id_c="";
				for(int i=0;i<length;i++){
					if(split_o[i]!=null&&split_t[i]!=null){
						if(split_o[i].equals(split_t[i])){
							continue;
						}else{
							company_id_c=split_o[i];
						}
					}
				}
				if(company_id_c!=""){
					Map<String,String> delmap = new HashMap<>();
					delmap.put("company_id",company_id_c);
					delmap.put("ne_id",id);
					deviceDao.delUserNeForRevers(delmap);
				}
			}


		}
	}
	
	
	@Override
	public String importNeBatch(List<Map<String, String>> listne) {
 		String msg = "上传失败";
		deviceDao.delImportNe();
		deviceDao.insertBatchNe(listne);
		Map<String, String> map = new HashMap<String, String>();
		map.put("errorcode", "-2");
		deviceDao.prcImportNe(map );
		String errorcode = map.get("errorcode");
		if("0".equals(errorcode)){
			msg = "上传成功0条";
		}else if("-1".equals(errorcode)){
			
		}else{
			msg = "上传成功" + errorcode + "条";
		}
		return msg;
	}
	@Override
	public Map<String, Object> findNeDetailByNeNo(String ne_no) {
		return deviceDao.findNeDetailByNeNo(ne_no);
	}


	/**
	 * 根据指定的完整SN码和权限查询设备
	 * @param map
	 * @return
	 */
	@Override
	public Map<String, Object> findNeByNeNo(Map<String, String> map) {
		return deviceDao.findNeByNeNo(map);
	}
	/**
	 * 插入售后记录
	 * @author NIUZHEN
	 */
	@Override
	public boolean insertDeviceAfterSaleLog(Map<String, String> map) {
		int row = deviceDao.insertDeviceAfterSaleLog(map);
		return row>0;
	}
	/**
	 * 退货
	 * @author NIUZHEN
	 */
	@Override
	@Transactional(rollbackFor=Exception.class)
	public String returnNe(Map<String, String> map) {
		String msg = "";
		String ne_id=map.get("ne_id");
		String[] ids = ne_id.split(",");
		int count =0;
		for (String id : ids) {
			
			Map<String, Object> returnNeInDb = deviceDao.findNeByNeId(id);
			if(returnNeInDb==null || returnNeInDb.size()==0){
//				logger.error("ne_id="+ne_id+",is not exist");
//				return Common.FAILURE;
				continue;
			}
			Object delFlag = returnNeInDb.get("del_flag");
			if(delFlag==null || !"1".equals(delFlag.toString())){
//				logger.error("ne_id="+ne_id+",is delete");
//				return Common.FAILURE;
				continue;
			}
			String time = map.get("create_date");
			String userId = map.get("create_by");
			String realname = map.get("create_user");
			//将sn 修改为 sn+已退
			Map<String, String> oldNeUpdateMap = new HashMap<String, String>();
			oldNeUpdateMap.put("ne_id", id);
			oldNeUpdateMap.put("ne_no", returnNeInDb.get("ne_no")+"已退");
			oldNeUpdateMap.put("device_status", "4");//退货
			oldNeUpdateMap.put("del_flag", "0");//删除状态
			oldNeUpdateMap.put("update_by",userId);
			oldNeUpdateMap.put("update_date",  time);
			msg = updateNeInfo(oldNeUpdateMap);
			if(Common.FAILURE.equals(msg)){
				continue;
			}
			//插入新数据
			Map<String, String> newNe = new HashMap<String,String>();
			newNe.put("company_id", "0");//总部
			newNe.put("ne_no",  returnNeInDb.get("ne_no")+"");
			newNe.put("ne_simcard_no",  returnNeInDb.get("ne_simcard_no")+"");
			newNe.put("ne_imei",  returnNeInDb.get("ne_imei")+"");
			newNe.put("device_status",  "4");//退货
			newNe.put("device_iccid",  returnNeInDb.get("device_iccid")+"");
			newNe.put("device_name",  returnNeInDb.get("device_name")+"");
			newNe.put("device_type_id",  returnNeInDb.get("device_type_id")+"");
			newNe.put("device_type",  returnNeInDb.get("device_type")+"");
			newNe.put("kj_device_type",  returnNeInDb.get("kj_device_type")+"");
			newNe.put("mac_address",  returnNeInDb.get("mac_address")+"");
			newNe.put("create_user", realname);
			newNe.put("create_by", userId);
			newNe.put("create_date", time);
			newNe.put("on_time",  returnNeInDb.get("on_time")+"");
			newNe.put("off_time",  returnNeInDb.get("off_time")+"");
			msg=addNeInfo(newNe);
			if(Common.FAILURE.equals(msg)){
//				return msg;
				continue;
			}
			String newNeId = newNe.get("ne_id");
			//插入售后记录
			Map<String, String> afterSalelog = new HashMap<String, String>();
			afterSalelog.put("ne_id", id);
			afterSalelog.put("company_id", returnNeInDb.get("company_id")+"");
			afterSalelog.put("hierarchy", returnNeInDb.get("hierarchy")+"");
			afterSalelog.put("oper_type", "1");//2换货
			afterSalelog.put("new_ne_id", newNeId);
			afterSalelog.put("reason", map.get("reason"));
			afterSalelog.put("create_date", time);
			afterSalelog.put("create_user", realname);
			afterSalelog.put("create_by", userId);
			boolean flag = insertDeviceAfterSaleLog(afterSalelog);
			if(flag) {
				count++;
			}
		}
		if(ids.length==count) {
			return Common.SUCCESS;
		}else {
			int a = 100/0;
			return Common.FAILURE;
		}
	}

	@Override
	public List<Map<String, Object>> findNeByUserId(Map<String, String> map) {
		return deviceDao.findNeByUserId(map);
	}
	@Override
	public Integer findNeByUserIdCnt(Map<String, String> map) {
		return deviceDao.findNeByUserIdCnt(map);
	}
	@Override
	public List<Map<String, Object>> searchNeByUserId(Map<String, String> map) {
		return deviceDao.searchNeByUserId(map);
	}
	@Override
	public Integer searchNeByUserIdCnt(Map<String, String> map) {
		return deviceDao.searchNeByUserIdCnt(map);
	}
	@Override
	public List<Map<String, Object>> findDevicesByOrgid(Map<String, String> map) {
		return deviceDao.findDevicesByOrgid(map);
	}
	@Override
	public String addRelationNeAndUser(Map<String, String> map) {
		List<Map<String, Object>> relationList = deviceDao.findRelationByUserId(map.get("user_id"));
		for (Map<String, Object> relation : relationList) {
			if(relation.get("ne_id").equals(map.get("ne_id"))) {
				return "关联已存在";
			}
		}
		int rows = deviceDao.addRelationNeAndUser(map);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String findNeidByNeNo(Map<String, String> map) {
		String ne_id =  deviceDao.findNeidByNeNo(map);
		return ne_id;
	}
	@Override
	public List<Map<String, Object>> findPaySumByNeId(String ne_id) {
		return deviceDao.findPaySumByNeId(ne_id);
	}
	@Override
	public List<Map<String, Object>> findCarByCompanyIdOffline(Map<String, String> map) {
		return deviceDao.findCarByCompanyIdOffline(map);
	}
	
	@Override
	public List<Map<String, Object>> findLogInfoSelect(Map<String, String> map) {
		return deviceDao.findLogInfoSelect(map);
	}
	@Override
	public List<Map<String, Object>> findLoggingHistory(Map<String, String> map) {
		return deviceDao.findLoggingHistory(map);
	}
	@Override
	public Integer findLoggingHistoryCount(Map<String, String> map) {
		return deviceDao.findLoggingHistoryCount(map);
	}
	@Override
	public List<Map<String, Object>> findLogCirculationInfo(Map<String, String> map) {
		
		return deviceDao.findLogCirculationInfo(map);
	}
	@Override
	public List<Map<String, Object>> findLogOnlineInfo(Map<String, String> map) {
		
		return deviceDao.findLogOnlineInfo(map);
	}
	@Override
	public Integer findLogInfoSelectCnt(Map<String, String> map) {
		return deviceDao.findLogInfoSelectCnt(map);
	}
	@Override
	public List<Map<String, Object>> findLoggingSaasReportSendHistory(Map<String, String> map) {
		
		return deviceDao.findLoggingSaasReportSendHistory(map);
	}
	@Override
	public Integer findLoggingSaasReportSendHistoryCnt(Map<String, String> map) {
		return deviceDao.findLoggingSaasReportSendHistoryCnt(map);
	}
	@Override
	public Integer findLogOnlineInfoCnt(Map<String, String> map) {
		return deviceDao.findLogOnlineInfoCnt(map);
	}
	
	@Override
	public Integer findLogCirculationInfoCnt(Map<String, String> map) {
		return deviceDao.findLogCirculationInfoCnt(map);
	}
	@Override
	public List<Map<String, Object>> findLoggingOperation(Map<String, String> map) {
		List<Map<String,Object>> list = deviceDao.findLoggingOperation(map);
		for (Map<String, Object> operation:list) {
			String desc = "";
			String desc_o = (String) operation.get("OPER_DESC");
			String type = (String)operation.get("RES_TYPE_NAME");
			if(type.equals("ne_c")) {
				String[] split = desc_o.split(",");
				for (String string : split) {
					if(string==null||string=="") {
						continue;
					}else {
						String[] split2 = string.split(":");
						switch(split2[0]) {
						case "FUN_NAME":
							break;
						case "USER_NAME":
							break;
						case "COMPANY_ID":
							break;
						case "ne_id":
							break;
						case "update_date":
							break;
						case "IS_SUCCESS":
							break;
						case "update_by":
							break;
						case "ne_no":
							break;
						case "hierarchy":
							break;
						case "0":
							break;
						default:
							desc+=string+",";
						}
					}
				}
				operation.put("OPER_DESC", desc);
			}
		}
		
		return list;
	}
	@Override
	public Integer findLoggingOperationCount(Map<String, String> map) {
		return deviceDao.findLoggingOperationCount(map);
	}
	
	//indexPage（start）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
	@Override
	public List<Map<String, Object>> getCompanyStaticInfo(String companyId) {
		return deviceDao.getCompanyStaticInfo(companyId);
	}
	@Override
	public List<Map<String, Object>> getCompanyNeOfflineCount(String hierarchy) {
		return deviceDao.getCompanyNeOfflineCount(hierarchy);
	}
	@Override
	public List<Map<String, Object>> getCompanyTodayTop10(String hierarchy) {
		return deviceDao.getCompanyTodayTop10(hierarchy);
	}
	@Override
	public List<Map<String, Object>> getCompanyTomonthTop10(String hierarchy) {
		return deviceDao.getCompanyTomonthTop10(hierarchy);
	}
	@Override
	public List<Map<String, Object>> getCompanyInspectDataByDay(String companyId) {
		return deviceDao.getCompanyInspectDataByDay(companyId);
	}
	@Override
	public List<Map<String, Object>> getCompanyInspectDataByMonth(String companyId) {
		return deviceDao.getCompanyInspectDataByMonth(companyId);
	}
	@Override
	public List<Map<String, Object>> getDevicePayedByDay(Map<String, String> map) {
		return deviceDao.getDevicePayedByDay(map);
	}
	@Override
	public List<Map<String, Object>> getDevicePayedByMonth(Map<String, String> map) {
		return deviceDao.getDevicePayedByMonth(map);
	}
	@Override
	public List<Map<String, Object>> getScencePayedByDay(String companyId) {
		return deviceDao.getScencePayedByDay(companyId);
	}
	@Override
	public List<Map<String, Object>> getScencePayedByMonth(String companyId) {
		return deviceDao.getScencePayedByMonth(companyId);
	}
	@Override
	public List<Map<String, Object>> getAreaStatic1(String hierarchy) {
		return deviceDao.getAreaStatic1(hierarchy);
	}
	@Override
	public List<Map<String, Object>> getAreaStatic2(String hierarchy) {
		return deviceDao.getAreaStatic2(hierarchy);
	}
	//indexPage（end）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
	@Override
	public List<Map<String, Object>> getCompanyIncomeByDay(
			Map<String, String> map) {
		return deviceDao.getCompanyIncomeByDay(map);
	}
	@Override
	public List<Map<String, Object>> getCompanyIncomeByMonth(
			Map<String, String> map) {
		return deviceDao.getCompanyIncomeByMonth(map);
	}
//	@Override
//	public void deleteRelationByNeId(String id) {
//		deviceDao.deleteRelationByNeId(id);
//	}
	@Override
	public List<Map<String, Object>> findDevicesByhierachy(Map<String, String> map) {
		return deviceDao.findDevicesByhierachy(map);
	}
	@Override
	public void addDeviceOpreLog(Map<String, String> map) {
		Set<Entry<String,String>> entrySet = map.entrySet();
		String desc="";
		String update_time="";
		String ne_id="";
		String company_id="";
		String ne_no="";
		try {
			for (Entry<String, String> entry : entrySet) {
				String key = entry.getKey();
				String value= entry.getValue();
				desc+=","+key+":"+value;
				if(key.equals("update_date")){
					update_time=value;
				}else if(key.equals("ne_id")) {
					ne_id=value;
				}else if(key.equals("COMPANY_ID")) {
					company_id=value;
				}else if(key.equals("ne_no")) {
					ne_no=value;
				}
			}
		} catch (Exception e) {
			logger.error(e);
		}
		map.put("NE_NO", ne_no);
		map.put("COMPANY_ID", company_id);
		map.put("OPER_TIME", update_time);
		map.put("RES_ID", ne_id);
		map.put("RES_TYPE_NAME", "ne");
		map.put("OPER_DESC", desc);
		try {
			deviceDao.addDeviceOpreLog(map);
		} catch (Exception e) {
			logger.error(e);
		}
	}
	@Override
	public String reActive(String ne_id) {
		int rows = deviceDao.reActive(ne_id);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public List<Map<String, Object>> getCompanyNeOfflineCountagent(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.getCompanyNeOfflineCountagent(map);
	}
	@Override
	public Integer destroyNe(Map<String, String> map) {
		return deviceDao.updateNeReverse(map);
	}
	@Override
	public List<Map<String, Object>> selectSnMessage(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.selectSnMessage(map);
	}
	@Override
	public List<Map<String, Object>> findRentNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return  deviceDao.findRentNeInfo(map);
	}
	@Override
	public Integer findRentNeInfoCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentNeInfoCnt(map);
	}
	@Override
	public Integer findRentVosNeInfoCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentVosNeInfoCnt(map);
	}
	@Override
	public Integer findRentBusNeInfoCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentBusNeInfoCnt(map);
	}
	@Override
	public List<Map<String, Object>> findRentStatus(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentStatus(map);
	}
	@Override
	public List selectSncreate(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.selectSncreate(map);
	}
	@Override
	public int insertRentSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.insertRentSn(map);
	}
	@Override
	public int insertRentHisSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.insertRentHisSn(map);
	}
	@Override
	public int updateRentSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.updateRentSn(map);
	}
	@Override
	public int updateRentHisSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return deviceDao.updateRentHisSn(map);
	}
	@Override
	public List rentNeList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.rentNeList(map);
	}
	@Override
	public int findRentNe(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentNe(map);
	}
	@Override
	public List<Map<String, Object>> findcomList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findcomList(map);
	}
	@Override
	public List<Map<String, Object>> getDeviceWeekExpire(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.getDeviceWeekExpire(map);
	}
	@Override
	public List<Map<String, Object>> getDeviceChart(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.getDeviceChart(map);
	}
	@Override
	public List<Map<String, Object>> findRentVosNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentVosNeInfo(map);
	}
	@Override
	public List<Map<String, Object>> findRentBusNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findRentBusNeInfo(map);
	}
	@Override
	public List<Map<String, Object>> findGpsNeInfo() {
		// TODO Auto-generated method stub
		return deviceDao.findGpsNeInfo();
	}
	private void feesplitNeForReverse(Map<String,String> map){

		String ne_id_batch = map.get("ne_id_batch");
        String target_company_id = map.get("target_company_id");
        Map<String, Object> stringObjectMap1 = orgUserDao.loadOrginfo(target_company_id);
        String hierarchy_t = stringObjectMap1.get("hierarchy").toString();
        String hie_t = hierarchy_t.substring(1,hierarchy_t.length()-1);
        String[] split_t = hie_t.split(",");
		String id = map.get("ne_id");
		Map<String, Object> neByNeId = deviceDao.findNeByNeId(id);
		Object company_id = neByNeId.get("company_id");
		String companyId=company_id!=null?company_id.toString():"";
		Map<String, Object> stringObjectMap = orgUserDao.loadOrginfo(companyId);
		String hierarchy_o = stringObjectMap.get("hierarchy").toString();
		String hie_o = hierarchy_o.substring(1,hierarchy_o.length()-1);
		String[] split_o = hie_o.split(",");
		int length=0;
		if(split_o.length>=split_t.length){
			length=split_t.length;
		}else{
			length= split_o.length;
		}
		boolean flag=false;
		String company_id_c="";
		for(int i=0;i<length;i++){
			boolean equals = split_o[i].equals(split_t[i]);
			if(equals){
				continue;
			}else{
				flag=true;
				company_id_c=split_o[i];
			}
		}
		if(flag){
			Map<String,String> delmap = new HashMap<>();
			delmap.put("company_id",company_id_c);
			delmap.put("ne_id",id);
			profitDao.delFeeReverse(delmap);
		}

	}
	
	@Override
	public List<Map<String, Object>> findComNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.findComNeInfo(map);
	}
	
	@Override
	public String selectNeIdBySnNum(String ne_no) {
		return deviceDao.selectNeIdBySnNum(ne_no);
	}
	@Override
	public Integer leaseOrderJobRentWithdrawal(String sn_num) {
		return deviceDao.leaseOrderJobRentWithdrawal(sn_num);
	}
	@Override
	public String entrustLease(Map<String, String> leaseMap) {
		int rows = deviceDao.entrustLease(leaseMap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public void updateNeLeaseStatus(Map<String, String> map) {
		deviceDao.updateNeLeaseStatus(map);
	}
	@Override
	public String offRentDeviceById(Map<String, String> leaseMap) {
		int rows = deviceDao.offRentDeviceById(leaseMap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public List<Map<String, Object>> getRentCompanyNeOfflineCount(String string) {
		// TODO Auto-generated method stub
		return deviceDao.getRentCompanyNeOfflineCount(string);
	}
	@Override
	public List<Map<String, Object>> getRentCompanyTodayTop10(String string) {
		// TODO Auto-generated method stub
		return deviceDao.getRentCompanyTodayTop10(string);
	}
	@Override
	public List<Map<String, Object>> getRentCompanyNeOfflineCountagent(Map<String, Object> map) {
		return deviceDao.getRentCompanyNeOfflineCountagent(map);
	}
	@Override
	public void updateLeaseNeRentWithdrawal(String neid) {
		deviceDao.updateLeaseNeRentWithdrawal(neid);
	}
	@Override
	public List<Map<String, Object>> findTenantryNeInfo(Map<String, String> map) {
		return deviceDao.findTenantryNeInfo(map);
	}
	@Override
	public Integer getDeviceWeekExpireCount(Map<String, String> map) {
		return deviceDao.getDeviceWeekExpireCount(map);
	}
	@Override
	public List<Map<String,Object>> getNeQRCode(Map<String, String> map) {
		return deviceDao.getNeQRCode(map);
	}
	@Override
	public List<Map<String, Object>> findManagementNeInfo(
			Map<String, String> map) {
		return deviceDao.findManagementNeInfo(map);
	}
	@Override
	public String delSceneMainImgUrl(Map<String, String> map) {
		int rows = deviceDao.delSceneMainImgUrl(map);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String delSceneFrontImgUrl(Map<String, String> map) {
		int rows = deviceDao.delSceneFrontImgUrl(map);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String delSceneSideImgUrl(Map<String, String> map) {
		int rows = deviceDao.delSceneSideImgUrl(map);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public List<Map<String, Object>> findNeByNeIds(List<String> neIdList) {
		// TODO Auto-generated method stub
		return deviceDao.findNeByNeIds(neIdList);
	}
	
	@Override
	public int updateRentNeStatus(Map<String, String> map) {
		// TODO Auto-generated method stub
		return deviceDao.updateRentNeStatus(map);
	}
}
