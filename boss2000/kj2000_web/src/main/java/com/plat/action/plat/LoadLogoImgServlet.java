package com.plat.action.plat;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;

import com.plat.service.IOrgUserService;
import com.plat.service.impl.OrgUserServiceImpl;
import com.plat.util.AppContextAware;

/**
 * Servlet implementation class LoadLogoImgServlet
 */
public class LoadLogoImgServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Logger log = Logger.getLogger(getClass());
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoadLogoImgServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String serverName = request.getServerName();
		log.info("serverName="+serverName);
		IOrgUserService orgUserservice = (OrgUserServiceImpl)AppContextAware.getBean("orgUserServiceImpl");
		Map<String,String> map = new HashMap<String,String>();
		map.put("domain_name", serverName);
		List<Map<String,Object>> saasList = orgUserservice.loadSaasInfo(map);
		Map<String,String> saas = new HashMap<String,String>();
		String saasLogo = "";
		String saasName = "";
		String icpNo = "";
		String copyright = "";
		if(saasList.size()!=0){
			Map<String,Object> firstSaas = saasList.get(0);
			saasLogo = firstSaas.get("saas_logo")==null?"":firstSaas.get("saas_logo").toString();
			saasName = firstSaas.get("saas_name")==null?"":firstSaas.get("saas_name").toString();
			icpNo = firstSaas.get("icp_no")==null?"":firstSaas.get("icp_no").toString();
			copyright = firstSaas.get("copyright")==null?"":firstSaas.get("copyright").toString();
		}
		if(StringUtils.isBlank(saasName)){
			saasName = "康加";
		}
		if(StringUtils.isBlank(saasLogo)){
			saasLogo = "http://image.jiankangzhan.com/kangjia/1/20190613/d4439b5e-6728-4015-ae1b-2bdaee37ecf3.tmp";
		}
		saas.put("saas_logo", saasLogo);
		saas.put("saas_name", saasName);
		saas.put("icp_no", icpNo);
		saas.put("copyright", copyright);
		JSONObject jsonObj = JSONObject.fromObject(saas);
		response.setContentType("application/json;charset=UTF-8");
		try {
			response.getWriter().print(jsonObj);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
