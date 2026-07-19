package com.plat.action.api;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.alibaba.fastjson.JSONObject;
import com.plat.service.IDeviceService;
import com.plat.service.impl.DeviceServiceImpl;
import com.plat.util.AppContextAware;
import com.plat.util.SMSUtil;

@Controller
@Scope(value = "prototype")
public class DesktopSettiongAction extends HttpServlet{
	private static final long serialVersionUID = 100000000011111L;
	private Logger logger = Logger.getLogger(DesktopSettiongAction.class);  
	
//	HttpServletRequest request = ServletActionContext.getRequest();
//	HttpServletResponse response = ServletActionContext.getResponse();
	
//	public static HttpServletRequest getHttpServletRequest(){
//		HttpServletRequest request=ServletActionContext.getRequest();
//		return request;
//	}
//	public static HttpServletResponse getHttpServletResponse(){
//		HttpServletResponse response=ServletActionContext.getResponse();
//		return response;
//	}
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DesktopSettiongAction() {
        super();
    }

//    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		logger.info("aaaaa");
//		String  sn = request.getParameter("sn");
//		String  exinfo = request.getParameter("exinfo");
//		if (StringUtils.isNotBlank(sn) || StringUtils.isNotBlank(exinfo)) {
//			request.setAttribute("msg", "参数错误");
//			response.sendRedirect("desktop/wifi/error");
//		}
//    }
    
    
	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("DesktopSettiongAction");
		String  sn = request.getParameter("sn");
		String  exinfo = request.getParameter("exinfo");
		if (StringUtils.isBlank(sn) || StringUtils.isBlank(exinfo)) {
			request.setAttribute("msg", "参数错误");
			getServletContext().getRequestDispatcher("/jsp/desktop/setting/wifi/error.jsp").forward(request,response);
			return ;
		}
		
		if ( !"KJ_DESKTOP".equals(exinfo) ) {
			request.setAttribute("msg", "参数错误");
			getServletContext().getRequestDispatcher("/jsp/desktop/setting/wifi/error.jsp").forward(request,response);
			return;
		}
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("ne_no", sn);
		Map<String, Object> deviceMap = getDeviceService() .findNeByNeNo(map);
		
		if (deviceMap == null || MapUtils.getString(deviceMap, "deviceType") != "2" ) {
			request.setAttribute("msg", "设备未激活");
			getServletContext().getRequestDispatcher("/jsp/desktop/setting/wifi/error.jsp").forward(request,response);
			return;
		}
		
		try {
			 request.getSession().setAttribute("sn", sn);
			 getServletContext().getRequestDispatcher("/jsp/desktop/setting/wifi/index.jsp").forward(request,response);
			 return;
		} catch (IOException e) {
			logger.error(e);
			return;
		}
	}
	
//	public void findDeviceByUser(){
	public void findDeviceByUser(HttpServletRequest request, HttpServletResponse response){
		logger.info("findDeviceByUser");
		String  wifiName = request.getParameter("wifiName");
		String  wifiPassword = request.getParameter("wifiPassword");
		String  sn = request.getParameter("sn");
		
		if (sn == null) {
			String failMesg = "等待时间过长，请重新设置";
			response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			try {
				response.getWriter().write(failMesg);
				return;
			} catch (IOException e) {
				logger.error(e);
				return;
			}
		}
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("ne_no", sn);
		
		Map<String, Object> deviceMap = null;
		try {
			deviceMap = getDeviceService().findNeByNeNo(map);
		} catch (Exception e1) {
			String failMesg = "系统内部错误";
			response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			try {
				response.getWriter().write(failMesg);
				return;
			} catch (IOException e) {
				logger.error(e);
				return;
			}
		}
		
		if (deviceMap == null) {
			String failMesg = "设备未激活";
			response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			try {
				response.getWriter().write(failMesg);
				return;
			} catch (IOException e) {
				logger.error(e);
				return;
			}
		}
		
		// 发送设置WIFI短信
		try {
			String result = getSMSUtil().sendWXSMS(MapUtils.getString(deviceMap, "ne_simcard_no"), "北康加科技京类型:A001,数据1:"+wifiName+",数据2:"+wifiPassword);
			
			if (result != null) {
				JSONObject resJson = JSONObject.parseObject(result);
				
				if ("true".equals(resJson.getString("success"))) {
					String msg = "设置请求已发送";
					response.setContentType("application/json;charset=UTF-8");
					response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
					response.getWriter().write(msg);
					return;
				}
			}
		} catch (Exception e) {
			logger.error("短信发送异常："+e.getMessage());
			String failMesg = "设备异常";
			response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			try {
				response.getWriter().write(failMesg);
				return;
			} catch (IOException e1) {
				logger.error(e1);
				return;
			}
		}
		
		logger.error("短信发送失败");
		String failMesg = "设置WIFI失败";
		response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
		try {
			response.getWriter().write(failMesg);
			return;
		} catch (IOException e1) {
			logger.error(e1);
			return;
		}
	}
	
	private IDeviceService getDeviceService() {
//		OrgUserServiceImpl orgUserservice = (OrgUserServiceImpl)AppContextAware.getBean("orgUserServiceImpl");
		DeviceServiceImpl ds = (DeviceServiceImpl)AppContextAware.getBean("deviceServiceImpl");
		return ds;
	}

	private SMSUtil getSMSUtil() {
		SMSUtil ds = (SMSUtil)AppContextAware.getBeanByType(com.plat.util.SMSUtil.class);//getBean("sMSUtil");
		return ds;
	}
//	private void returnSuccess(String msg) {
//		try {
//			httpServletResponse .setContentType("application/json;charset=UTF-8");
//			this.httpServletResponse.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
//			httpServletResponse.getWriter().write("{success:true,msg:'" + msg + "'}");
//		} catch (IOException e) {
//			logger.error(e);
//		}
//	}

//	private void returnFailur(String failMesg) {
//		try {
////			httpServletResponse.setContentType("text/json;charset=UTF-8");
//			response.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
//			response.getWriter().write(failMesg);
//		} catch (IOException e) {
//			logger.error(e);
//		}
//	}
}
