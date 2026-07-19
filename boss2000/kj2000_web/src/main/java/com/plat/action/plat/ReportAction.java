package com.plat.action.plat;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.ICommandService;
import com.plat.service.plat.INeReportverService;
import com.plat.service.plat.InspectBaseService;

@Controller
@Scope(value="prototype")
public class ReportAction extends BaseAction {
	private Logger logger = Logger.getLogger(ReportAction.class);
	
//	private static String print_path_pro="http://kj101.jiankangzhan.com/print/";
//	private static String print_path_pre="http://kj101-ysc.jiankangzhan.com/print/";
//	private static String print_path_dev="http://kj101-tt.jiankangzhan.com/print/";
	
	@Autowired
	private InspectBaseService inspectBaseServiceImpl;
	@Autowired
	private ICommandService commandServiceImpl;
	@Autowired
	private INeReportverService neReportverService;
	
	/**
	 * 根据报告ID，判断是否收费版，如果是收费版本，判断是否已支付
	 * @return
	 * @throws ServletException
	 * @throws IOException
	 */
	public void checkPrintReport() throws ServletException, IOException {
		HttpServletRequest request = ServletActionContext.getRequest();
		String reportCode = request.getParameter("report_code");
		String sign="";
		if (StringUtils.isBlank(reportCode)) {
			sign = "报告不存在";
			this.returnFailur(sign);
			return;
		}else {
			Map<String, String> cmdmap=new HashMap<String,String>();
			cmdmap.put("report_code", reportCode);
			List<Map<String, Object>> inspectBaseList= commandServiceImpl.findInspectReport(cmdmap);
			
			if(inspectBaseList==null || inspectBaseList.size()==0){
				sign = "报告不存在";
				this.returnFailur(sign);
				return;
			}
			Map<String, Object> inspectBase = inspectBaseList.get(0);
			Object reportTypeObj = inspectBase.get("report_type");
			
			if(reportTypeObj==null|| reportTypeObj.toString().equals("")){
				sign="报告类型未知";
				logger.info("too old report or report is null,reportCode="+reportCode);
				this.returnFailur(sign);
				return;
			}
			String report_type = reportTypeObj.toString();
			int reportType = Integer.valueOf(report_type);
			if(reportType<=2){
				sign="报告版本过旧,不支持打印";
				logger.info("too old report or report is null,reportCode="+reportCode);
				this.returnFailur(sign);
				return;
			}
			if ("2".equals(inspectBase.get("is_charge").toString())) { // 判断是否是收费版2
				Object payStatusObj=inspectBase.get("pay_status");
				if(payStatusObj==null || !"2".equals(payStatusObj.toString())){ // 是否支付成功
					sign = "未支付的报告，不支持打印";
					this.returnFailur(sign);
					return;
				}
			}
			sign = getReportUrl(report_type);
			this.returnSuccess(sign);
			return;
			
		}
	}
	

	
	public String getReportUrl(String report_type){
		List<Map<String,Object>> list = neReportverService.getNeReportByReportId(Integer.valueOf(report_type));
		return listObject2Json(list, list.size());
	}

}
