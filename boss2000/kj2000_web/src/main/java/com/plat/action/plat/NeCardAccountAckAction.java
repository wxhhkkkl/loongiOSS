package com.plat.action.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;

import com.alibaba.fastjson.JSONObject;
import com.plat.action.BaseAction;
import com.plat.service.IBannerService;
import com.plat.util.HttpUtils;
import com.plat.util.export.ExcelUtil;

@Controller
public class NeCardAccountAckAction extends BaseAction{

	@Resource
	private IBannerService bannerService; 
	
	@Resource
	private ExcelUtil excelUtil;
	
	
	
	
	//日志
	Logger log = Logger.getLogger(getClass());
	
	/**
	 * 查询banner列表DC   cl
	 */
	public void findNeCardAccountAckListDC(){
		log.info("开始导出结算单");
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String start_date = request.getParameter("startDate");
		String end_date = request.getParameter("endDate");
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", start_date);
		map.put("endDate", end_date);
		map.put("accountCompanyId", request.getParameter("accountCompanyId"));
		map.put("start", "0");
		map.put("limit", "65535"); 
		
		String js=null;
		try {
//			js = HttpUtils.sendGet("http://localhost:9199/platboot/finance/account/neCardAccountAck/list", map,new HashMap<String, String>());
			js = HttpUtils.sendGet("http://dm.jiankangzhan.com/platboot/finance/account/neCardAccountAck/list", map,new HashMap<String, String>());
		} catch (Exception e) {
			log.error(e);
		}
		log.info("请求返回数据："+js);
		if(StringUtils.isNotBlank(js)){
			JSONObject jsJson = JSONObject.parseObject(js);
			boolean isSuc = jsJson.getBoolean("success");
			if(!isSuc){//成功
				returnFailur(jsJson.getString("code="+jsJson.getIntValue("code")+",msg="+jsJson.getString("message")));
				return;
			}
			Map<String, Object> map1 = (Map<String, Object>)jsJson.get("result");
			mapList = (List<Map<String, Object>>)map1.get("records");
		}
		
		for (int i = 0; i < mapList.size(); i++) {
			if(mapList.get(i).get("accountPeriod") != null){
				if (mapList.get(i).get("accountPeriod").toString().equals("2")) {
					mapList.get(i).put("accountPeriod", "月");
				}if (mapList.get(i).get("accountPeriod").toString().equals("1")) {
					mapList.get(i).put("accountPeriod", "年");
				}
			}
			
		}
		String[] columnNames = {"结算机构","结算金额","结算时间","结算周期","设备数量"};

		String[] columnFields = {"accountCompanyName","accountPrice","ackDate","accountPeriod","deviceCount"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "4G卡结算", "列表", "信息");
		log.info("导出结算单结束");
	}
    
}
