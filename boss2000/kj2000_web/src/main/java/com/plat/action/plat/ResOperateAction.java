package com.plat.action.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.IResOperateService;
import com.plat.util.Common;
import com.plat.util.export.ExcelUtil;


@Controller
@Scope(value="prototype")
public class ResOperateAction extends BaseAction {

	@Resource
	private IResOperateService service;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private ExcelUtil excelUtil;

	private Map<String, String> getResMap(){
		Map<String, String> map = new HashMap<String, String>();
		map.put("res.findResCnt", "");
		map.put("res.findRes", "");
		map.put("res.findResBySearchCnt", "");
		map.put("res.findResBySearch", ""); 
		map.put("res.exportExcel", "");
		map.put("res.addRes", "");
		map.put("res.updateRes", "");
		map.put("res.deleteRes", "");
		
		map.put("res.table", "ne_model");
		
		return map;
	}
	
	public void findResCnt(){
		Map<String, String> map = getResMap();
		
		Integer cnt = service.findResCnt(map);
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();// carservice.findCarBySearch(map);
		this.returnJsonData(list, cnt);
	}
	
	

	public void findRes() {
		Map<String, String> map = getResMap();
		List<Map<String, Object>> reslist = service.findRes(map);
		this.returnObjectToJSONArray(reslist);
	}
	
	
	public void findResBySearchCnt(){
		Map<String, String> map = getResMap();
		map.put("res.resid", "123");
		Integer cnt = service.findResBySearchCnt(map);
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();// carservice.findCarBySearch(map);
		this.returnJsonData(list, cnt);
	}
	
	

	public void findResBySearch() {
		Map<String, String> map = getResMap();
		map.put("res.resid", "123");
		
		List<Map<String, Object>> reslist = service.findRes(map);
		this.returnObjectToJSONArray(reslist);
	}

 
 
	
 
	
	
	public void addRes() {
		Map<String, String> map = getResMap();
		map.put("res.fields", "id,name,remark");
		map.put("res.fieldValues", "1,'name1','c'");
 
	 
		Map<String, String> msg = service.addRes(map);
		if(! msg.get("errorcode").equals("-1")){
			this.returnSuccess(Common.SUCCESS,"id:" + msg.get("errorcode"));
		} else {
			this.returnFailur(Common.FAILURE);
		}
 
	}

	/**
	 * 
	 */
	public void updateRes() {
 
		Map<String, String> map = getResMap();
		
		Map<String, String> msg = service.updateRes(map);
		if(msg.get("errorcode").equals("0")){
			this.returnSuccess(Common.SUCCESS);
		} else {
			this.returnFailur(Common.FAILURE);
		}
 
	}

	/**
	 * 根据终端id删除终端
	 */
	public void deleteCar() {
		Map<String, String> map = getResMap();
		
		HttpServletRequest request = this.getHttpServletRequest();
		String car_id = request.getParameter("car_id");
		map.put("car_id", car_id);
		
		String msg = service.deleteRes(map);
		
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportExcelRes(){

		Map<String, String> map = getResMap();
		
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = service.exportExcel(map);
		
		/*
		 SELECT v.company_id,v.company_name,v.remark,v.create_user,v.create_time,
		 	v.device_status,v.move_status,v.stop_time,
		 	v.owner,v.car_number,v.car_id,
		 	v.car_model,v.motor_type,v.motor_number,v.owner_company,v.owner_tel,v.owner_address,
		 	v.geographical_address,v.gps_lat,v.gps_lon,v.locate_way,v.device_locate_time,v.reply_time,v.offline_time
*/
		
		String[] columnNames = {"车ID","编号","所属企业","地理位置",
								"定位时间","离线时间(天)","启停状态","启停时间(分)","定位方式",
								"设备状态","机主单位","车类型","发动机编号","车架号",
								"机主","机主电话","机主地址","创建人","创建时间"};
		String[] columnFields = {"car_id","car_number","company_name","geographical_address",
								"device_locate_time","offline_time","move_status","stop_time","locate_way",
								"device_status","owner_company","car_model","motor_type","motor_number","owner",
								"owner_tel","owner_address","create_user","create_time"};				
 
		//String[] mergeFields ={"car_id","car_number"};
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, columnNames, columnFields, mergeFields, hiddenFields, 3, 1, "列表", "信息");
		this.returnExcel(workBook,"信息");
//		this.returnExcel(nelist, columnNames, columnFields,mergeFields, hiddenFields,
//				3, 1, "信息", "列表", "信息");
				
	}
	
	
	
	
	
	
}
