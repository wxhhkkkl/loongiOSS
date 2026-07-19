package com.plat.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.model.plat.PlatXTBM;
import com.plat.service.plat.INeReportverService;
import com.plat.service.plat.PlatXTBMService;

@Controller
@Scope(value="prototype")
public class XTBMUtil {
	@Resource
	private PlatXTBMService platXTBMService;
	@Resource
	private INeReportverService neReportverService;
	
	
	private Logger logger = Logger.getLogger(XTBMUtil.class);
	
	public  String device_status_renderer(String value){
		return getXTBMName("DEVICE_STATUS",value,"");
	}
	
	public  String device_type_renderer(String value){
		return getXTBMName("DEVICE_TYPE",value,"");
	}
	public  String device_type_id_render(String value){
		return getXTBMName("DEVICE_TYPE_ID",value,"");
	}
	public  String scene1_id_render(String value){
		return getXTBMName("SCENE1",value,"");
	}
	public  String scene2_id_render(String value){
		return getXTBMName("SCENE2",value,"");
	}
	public  String is_blacklist_render(String value){
		return getXTBMName("IS_BLACKLIST",value,"");
	}
	public  String is_vip_render(String value){
		return getXTBMName("IS_VIP",value,"");
	}
	public  String device_report_render(String value){
//		return getXTBMName("DEVICE_REPORT",value,"");
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("reportver_id", value);
		List<Map<String,Object>> list = neReportverService.getNeReportList(map);
		if(list!=null && list.size()>0){
			return list.get(0).get("report_name").toString();
		}
		return "";
	}
	public  String payment_type_render(String value){
		return getXTBMName("PAYMENT_TYPE",value,"");
	}
	public  String guide_type_render(String value){
		return getXTBMName("GUIDE_TYPE",value,"");
	}
	
	public  String is_age_render(String value){
		return getXTBMName("IS_AGE",value,"");
	}
	public  String is_user_dimension_render(String value){
		return getXTBMName("IS_USER_DIMENSION",value,"");
	}
	public  String pay_type_render(String value){
		return getXTBMName("PAY_TYPE",value,"--");
	}
	public  String is_refund_render(String value){
		return getXTBMName("IS_REFUND",value,"--");
	}
	
	public  String device_mode_renderer(String value){
		return getXTBMName("DEVICE_MODE",value,"");
	}

	public String chek_bill_renderer(String value){
		return getXTBMName("CHECKBILL_STATUS",value,"");

	}

	public  String locate_way_render(String value){
		return getXTBMName("LOCATE_WAY",value,"");
	}
	
	public  String max_locate_count_render(String value){
		return getXTBMName("MAX_LOCATE_COUNT",value,"--");
	}
	
 
	public  String move_status_render(String value){
		return getXTBMName("MOVE_STATUS",value,"--");
	}
	
	public String ne_model_render(String value){
		
		return getXTBMRemark("NE_MODEL",value,value);
	}
	
	public String ne_model_render2(String value){
		return getXTBMName("NE_MODEL",value,value);
	}
	public String pay_channel_type_render(String value){
		return getXTBMName("PAY_CHANNEL_TYPE",value,value);
	}
	public String rent_status_render(String value){
		return getXTBMName("RENT_STATUS",value,value);
	}
	
	//运动状态
	public String move_status_renderer(String value){
		String move_status = "";
 
		if ("0".equals(value)) {
			move_status = "静止";
		} else if("1".equals(value)){
			move_status = "行驶中"; 
		} else {
			move_status = "--";
		}
		return move_status;
	}
	
	public String device_batterypower_renderer(String value){
 
		if(value == null || "".equals(value)) return "--";
		
		try {
			  return (int)(Double.parseDouble(value) * 100) + "%";
		} catch (Exception e) {
			logger.error("device_batterypower_renderer"+"-"+value+"---getXTBMName:" + e.toString());
		}
		return "--"; 
	}
	
	public String time_renderer(String value){
		
		return "--";
	}
	public String pay_status_render(String value){
		String pay_status="";
		if("1".equals(value)){
			pay_status="未支付";
		}else if("2".equals(value)){
			pay_status="已支付";
		}
		return pay_status;
	}

	public String ack_status_render(String value){
		String ack_status="";
		if("0".equals(value)){
			ack_status="未确认";
		}else if("1".equals(value)){
			ack_status="已确认";
		}
		return ack_status;
	}

	public String task_status_render(String value){
		String task_status="";
		if("1".equals(value)){
			task_status="成功";
		}else if("0".equals(value)){
			task_status="失败";
		}
		return task_status;
	}

	public String platForm_render(String value){
		String platform="KJBOSS2000";

		return platform;
	}

	public String blind_mark_renderer(String value){
		String blindmark = "";
		if ("0".equals(value)) {
			blindmark =  "否";
		} else if("1".equals(value)){
			blindmark = "是";
		}
		return blindmark;
	}
	
	
	
	private String getXTBMName(String Group, String value, String DefaultValue){
		String name = DefaultValue;
		if(value == null || "".equals(value)) return name;
		
		try {
			PlatXTBM px = platXTBMService.find(Group+"-"+value);
			if(px!=null){
				name = px.getName();
			}
		} catch (Exception e) {
			logger.error(Group+"-"+value+"---getXTBMName:" + e.toString());
		}
		return name;
	}
	
	private String getXTBMRemark(String Group, String value, String DefaultValue){
		String remark = DefaultValue;
		if(value == null || "".equals(value)) return remark;
		
		try {
			remark = platXTBMService.find(Group+"-"+value).getRemark();
		} catch (Exception e) {
			logger.error(Group+"-"+value+"---getXTBMRemark:" + e.toString());
		}
		return remark;
	}
	
}
