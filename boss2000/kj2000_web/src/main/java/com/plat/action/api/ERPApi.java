package com.plat.action.api;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.service.IDeviceService;
import com.plat.service.plat.ErpService;
import com.plat.util.AppContextAware;
import com.plat.util.DateUtil;

@Controller
@Scope(value = "prototype")
public class ERPApi extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private Logger logger = Logger.getLogger(EnterpriseBrainApi.class);
	
	
	
	public ERPApi() {
		super();
	}

	// 以下
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		response.setHeader("Access-Control-Allow-Origin", "*");
		String sessionCode = getErpService().getSessionCode("system", "666666");
		String fhbh = request.getParameter("fhbh");
		String zdy2 = request.getParameter("zdy2");
		String type = request.getParameter("type");
		logger.info("ERPApi查询：fhbh=" + fhbh);
		getErpService().payOrderDeliverService(sessionCode, fhbh);
//		String snNum = request.getParameter("snNum");
//		addNeInfo(snNum);
		
		
	}
	

	/**
	 * 设备添加
	 */
	private void addNeInfo(String ne_no) {
		
		Map<String,String> nemap = new HashMap<String,String>();
		nemap .put("company_id", "5");
		nemap .put("ne_no", ne_no);
		nemap.put("ne_simcard_no", "");
		nemap.put("ne_model_id", "");
		nemap.put("max_locat_count", "");
		nemap.put("is_used", "0");
		
		nemap.put("remark", "");
		nemap.put("is_visible", "");
		nemap.put("device_status", "2");
		nemap.put("create_user","");
		nemap.put("create_time", DateUtil.getCurrentTime());
		String msg = getDeviceService().addNeInfo(nemap);
	}
	
	private IDeviceService getDeviceService() {
		IDeviceService ps = (IDeviceService) AppContextAware.getBean("deviceServiceImpl");
		return ps;
	}

	private ErpService getErpService() {
		ErpService ps = (ErpService) AppContextAware.getBean("erpServiceImpl");
		return ps;
	}
	
}
