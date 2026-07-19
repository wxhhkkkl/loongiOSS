package com.plat.action.plat;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.util.Tools;

import net.sf.json.JSONObject;

@Controller
@Scope(value="prototype")
public class BaiduAction extends BaseAction {
	private Logger logger = Logger.getLogger(BaiduAction.class);
	private final static String BaseV2URL = "http://yingyan.baidu.com/api/v2/";
	private final static String BaseV3URL = "http://yingyan.baidu.com/api/v3/";
	private final static String PreURL = "track/";
	private final static String GetHistoryUrl = "gethistory";
	private final static int service_id = 131562;
	private final static String ak = "Mr1cA583xwtWzD0vn4rP2unoNsLTQtcP";
	
	//url : webPath+'mgr/baidu_doBaiduV2Request.action?baiduAction=gethistory&start_time=123123123&end_time=45645645&entity_name=023123123',
	public void doBaiduV2Request(){
		
		StringBuffer requestUrl = new StringBuffer();
		StringBuffer parameter = new StringBuffer();
		JSONObject jsonObject = null;
		
		requestUrl.append(BaseV2URL).append(PreURL);

		try{

			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId");
			Object u_companyIdobj = session.getAttribute("u_companyId");
			Object hierarchyobj = session.getAttribute("hierarchy"); 
			
			String user_id = userIdobj != null ? userIdobj.toString() : "-1";
			
			String queryString = request.getQueryString();
			String baiduAction = request.getParameter("baiduAction");
			String timeout = request.getParameter("timeout");
			
			//request.removeAttribute("baiduAction");
			
			if(timeout == null || "".equals(timeout)){
				timeout = "0";
			}else{
				queryString = queryString.replace("&timeout="+timeout, "").replace("timeout="+timeout, "");
			}
			queryString = queryString.replace("&baiduAction="+baiduAction, "").replace("baiduAction="+baiduAction, "");
			 
			requestUrl.append(baiduAction);

			//Thread.sleep(Integer.parseInt(timeout)*500+1);
			
		    parameter.append("ak=").append(ak);
		    parameter.append("&service_id=").append(service_id);
		    if(queryString.startsWith("&")){
		    	parameter.append(queryString);
		    }else{
		    	parameter.append("&").append(queryString);
		    }
		    
		    
			/*
			String userId = userIdobj != null ? userIdobj.toString() : "-1";
			String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
			
			String entity_name = request.getParameter("entity_name");
			String start_time = request.getParameter("starttime");
			String end_time = request.getParameter("end_time");
			String sort_type = request.getParameter("sort_type");
			String simple_return  = request.getParameter("simple_return");
			String supplement_mode  = request.getParameter("supplement_mode");
			
			String is_processed  = request.getParameter("is_processed");
			String process_option = request.getParameter("process_option");
			
			String need_denoise  = request.getParameter("need_denoise");
			String need_vacuate  = request.getParameter("need_vacuate");
			String need_mapmatch  = request.getParameter("need_mapmatch");
			String transport_mode  = request.getParameter("transport_mode");
			
			String page_index  = request.getParameter("page_index");
			String page_size  = request.getParameter("page_size");
	 
			
		    parameter.append("ak=").append(ak);
		    parameter.append("&service_id=").append(service_id);
		    
		    parameter.append("&entity_name=").append(entity_name);
			
			
			if(start_time != null && !"".equals(start_time)){
				parameter.append("&").append("start_time").append("=").append(start_time);
			}
			
			if(end_time != null && !"".equals(end_time)){
				parameter.append("&").append("end_time").append("=").append(end_time);
			}
	 

			if(sort_type != null && !"".equals(sort_type) && !"0".equals(sort_type)){
				parameter.append("&").append("sort_type").append("=").append(sort_type);
			}
			
			if(simple_return != null && !"".equals(simple_return) && !"0".equals(simple_return)){
				parameter.append("&").append("simple_return").append("=").append(simple_return);
			}
			
			if(supplement_mode != null && !"".equals(supplement_mode)){
				parameter.append("&").append("supplement_mode").append("=").append(supplement_mode);
			}
 
			
			if(is_processed != null && !"".equals(is_processed) && "1".equals(is_processed)){
				parameter.append("&").append("is_processed").append("=").append(is_processed);
		
				if(process_option != null && !"".equals(process_option)){
					parameter.append("&process_option=").append(process_option);
				}
				
				if(need_denoise == null || "".equals(need_denoise)){
					need_denoise = "1";
				}
				if(need_vacuate == null || "".equals(need_vacuate)){
					need_vacuate = "1";
				}
				if(need_mapmatch == null || "".equals(need_mapmatch)){
					need_mapmatch = "1";
				}
				if(transport_mode == null || "".equals(transport_mode)){
					transport_mode = "1";
				}
				//parameter.append("&process_option=").append(process_option);
				//	.append("need_denoise=").append(need_denoise)
				//	.append(",need_vacuate=").append(need_vacuate)
				//	.append(",need_mapmatch=").append(need_mapmatch)
				//	.append(",transport_mode=").append(transport_mode);
					
			}

			if(page_index != null && !"".equals(page_index) && !"0".equals(page_index)){
				page_index = "1";
			}
			if(page_size != null && !"".equals(page_size) && !"0".equals(page_size)){
				page_size = "5000";
			}
			
			parameter.append("&page_index=").append(page_index).append("&page_size=").append(page_size);
			*/
			
			requestUrl.append("?").append(parameter);
		    jsonObject = Tools.httpRequest(requestUrl.toString(), "GET", null);
			if(jsonObject == null){
				this.returnFailur("fail");
			}
			logger.error(requestUrl.toString() + "-------userid:" +user_id);
			//logger.info(jsonObject.toString());
			this.returnDirect(jsonObject.toString().replace("\"status\":", "\"timeout\":"+timeout+",\"status\":"));
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.toString());
		}
	}
	
}
