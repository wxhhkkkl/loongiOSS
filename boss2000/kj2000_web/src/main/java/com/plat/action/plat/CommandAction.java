package com.plat.action.plat;

import java.io.File;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jodd.util.StringUtil;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFHeader;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.model.plat.CommandModel;
import com.plat.model.plat.PlatNeModel;
import com.plat.service.ICommandService;
import com.plat.service.IDeviceService;
import com.plat.service.IOrgUserService;
import com.plat.service.plat.INeReportverService;
import com.plat.service.plat.PlatNeModelService;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;
import com.plat.util.DateUtil;
import com.plat.util.HtmlToPdfUtil;
import com.plat.util.XTBMUtil;
import com.plat.util.ZipFileUtil;

/**
 * 命令
 */
@Controller
@Scope("prototype")
public class CommandAction extends BaseAction  implements ModelDriven<CommandModel>{
	private Logger logger = Logger.getLogger(CommandAction.class);
	@Resource
	private ICommandService cmdservice;
	@Resource
	private PlatNeModelService platNeModelService;
	@Resource
	private IOrgUserService orgUserservice;
	@Resource
	private XTBMUtil xTBMUtil;
	
	private CommandModel commandModel;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private ReportAction reportAction;
	@Resource
	private HtmlToPdfUtil htmlToPdfUtil;
	@Resource
	private ZipFileUtil zipFileUtil;
	@Resource
	private IDeviceService deviceService;
	@Resource
	private INeReportverService neReportverService;
	
	@Override
	public CommandModel getModel() {
		if(commandModel == null){
				commandModel = new CommandModel();
		}
		return commandModel;
	}
	/**
	 * 历史命令
	 */
	public void findCommandHis(){
		List<Map<String, Object>> cmdlist = new ArrayList<Map<String, Object>>();
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		int cnt = 0;
		if("search".equals(nextPageType)){
			String company_name   = request.getParameter("company_name");
			String company_id = request.getParameter("company_id");
			String  operator  = request.getParameter("operator");
//			String  ne_no  = request.getParameter("ne_no");
			String starttime  = request.getParameter("starttime");
			String  endtime = request.getParameter("endtime");
/*			String  ne_no_min = request.getParameter("ne_no_min");
			String  ne_no_max = request.getParameter("ne_no_max");*/
			Map<String,String> map = new HashMap<String , String>();
			map.put("company_name", company_name );
			map.put("operator", operator );
/*			map.put("ne_no",  ne_no);
			map.put("ne_no_min", ne_no_min );
			map.put("ne_no_max", ne_no_max );*/
			map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : null );
			map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : null );
			map.put("u_company_id",  u_company_id);
			map.put("hierarchy", hierarchy); 
			map.put("company_id",  company_id);
			map.put("start", start );
			map.put("limit",  limit);
			 cnt = cmdservice.findCommandHisCnt(map);
			cmdlist = cmdservice.findCommandHis(map);
		}else{
			String ne_id = request.getParameter("ne_id");
			//String company_id = request.getParameter("company_id");
			Map<String, String>  paramap = new HashMap<String, String>();
			paramap.put("ne_id", ne_id);
			//paramap.put("company_id", company_id);
			paramap.put("hierarchy", hierarchy); 
			paramap.put("start", start);
			paramap.put("limit", limit);
			 cnt = cmdservice.findCommandHisCnt(paramap);
			cmdlist = cmdservice.findCommandHis(paramap);
		}
		this.returnJsonData(cmdlist, cnt);
	}
	
	
	/**
	 * 
	 */
	public void findCarInfo(){
			HttpServletRequest request = this.getHttpServletRequest();
			String company_id = request.getParameter("company_id");
			String ne_no = request.getParameter("ne_no");
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId");
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String userId = userIdobj != null ? userIdobj.toString() : "-1";
			String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			Object hierarchyobj = session.getAttribute("hierarchy"); 
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
			Map<String, String> map = new HashMap<String, String>();
			map.put("hierarchy", hierarchy); 
			if (ne_no != null && ne_no != "")
				map.put("ne_no", ne_no);
			else
				map.put("company_id", company_id);
			
			List<Map<String, Object>> cmdlist = cmdservice.findCarInfo(map);
			this.returnJsonDataNoCount(cmdlist);
	}
	/**
	 * 历史轨迹
	 */
	public void findCarStrack(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String  nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String car_number = request.getParameter("car_number");
		String ne_no = request.getParameter("ne_no");
		String track_time = request.getParameter("track_time");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		
		
		String ne_model_id = request.getParameter("ne_model_id");
		String trackTable = "";
 
		if(ne_model_id != null && !"".equals(ne_model_id) ){
			PlatNeModel platNeModel = platNeModelService.find(ne_model_id);
			if(platNeModel != null)
				trackTable = platNeModel.getTrackTable();
		}
		
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy); 
		map.put("car_number", car_number);
		
		map.put("ne_no", ne_no); 
		if("search".equals(nextPageType)){
			if(StringUtils.isNotBlank(track_time)){
				int day = 0;
				if("0".equals(track_time)){
					day=0;
				}else if("1".equals(track_time)){
					day = -2;
				}else if("2".equals(track_time)){
					day = -6;
				}else if("3".equals(track_time)){
					day = -30;
				}else if("4".equals(track_time)){
					day = -90;
				}else if("5".equals(track_time)){
					day = -365;
				}
				Date date = DateUtil.addDate(new Date(), day);
//				map.put("starttime", DateUtils.formatDate(date,"yyyy-MM-dd") + " 23:59:59");
			}
			else{
				map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
				map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
			}
		}
		map.put("start", start );
		map.put("limit",  limit);
		
		List<Map<String, Object>> list = null;
		int cnt = 0;
 
		map.put("trackTableName", trackTable);
		//map.put("OtherFields", ",'--' as stop_time,'--' as move_status");
		cnt = cmdservice.findCarStrackCnt(map);
		list = cmdservice.findCarStrack(map);
			
 
		this.returnJsonData(list,cnt);
	}
 
	

	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportxecelCarsTrack(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String  nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String car_number = request.getParameter("car_number");
		String ne_no = request.getParameter("ne_no");
		String track_time = request.getParameter("track_time");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		
		
		String ne_model_id = request.getParameter("ne_model_id");
		String trackTable = "";
 
		if(ne_model_id != null && !"".equals(ne_model_id) ){
	 
			PlatNeModel platNeModel = platNeModelService.find(ne_model_id);
			if(platNeModel != null)
				trackTable = platNeModel.getTrackTable();
		}
		
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy); 
		map.put("car_number", car_number);
		map.put("ne_no", ne_no); 
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		
		if("search".equals(nextPageType) && StringUtils.isNotBlank(track_time)){
			int day = 0;
			if("0".equals(track_time)){
				day=0;
			}else if("1".equals(track_time)){
				day = -2;
			}else if("2".equals(track_time)){
				day = -6;
			}else if("3".equals(track_time)){
				day = -30;
			}else if("4".equals(track_time)){
				day = -90;
			}else if("5".equals(track_time)){
				day = -365;
			}
			Date date = DateUtil.addDate(new Date(), day);
//			map.put("endtime", DateUtils.formatDate(date,"yyyy-MM-dd") + " 23:59:59");
		}
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> list = null;
		
		map.put("trackTableName", trackTable);
		//map.put("OtherFields", ",'--' as stop_time,'--' as move_status");
 
		list = cmdservice.findCarStrack(map);
 
		//获取问题列表
		 
				//创建一个新的Excel
				HSSFWorkbook workBook = new HSSFWorkbook();
				//创建sheet页
				HSSFSheet sheet = workBook.createSheet();
				//sheet页名称
				workBook.setSheetName(0, "轨迹列表");
				//创建header页
				HSSFHeader header = sheet.getHeader();
				//设置标题居中
				header.setCenter("轨迹");
				
				//设置第一行为Header
				HSSFRow row = sheet.createRow(0);
				HSSFCell cell0 = row.createCell(Short.valueOf("0"));
				HSSFCell cell1 = row.createCell(Short.valueOf("1"));
				HSSFCell cell2 = row.createCell(Short.valueOf("2"));
				HSSFCell cell3 = row.createCell(Short.valueOf("3"));
				HSSFCell cell4 = row.createCell(Short.valueOf("4"));
				HSSFCell cell5 = row.createCell(Short.valueOf("5"));
				HSSFCell cell6 = row.createCell(Short.valueOf("6"));
				HSSFCell cell7 = row.createCell(Short.valueOf("7"));
				HSSFCell cell8 = row.createCell(Short.valueOf("8"));
				HSSFCell cell9 = row.createCell(Short.valueOf("9"));
				HSSFCell cell10 = row.createCell(Short.valueOf("10"));
				HSSFCell cell11 = row.createCell(Short.valueOf("11"));
				HSSFCell cell12 = row.createCell(Short.valueOf("12"));
				HSSFCell cell13 = row.createCell(Short.valueOf("13"));
				HSSFCell cell14 = row.createCell(Short.valueOf("14"));
				HSSFCell cell15 = row.createCell(Short.valueOf("15"));
 
				cell0.setCellValue("编号");
				cell1.setCellValue("所属企业");
				cell2.setCellValue("终端编号");
				cell3.setCellValue("地理位置");
				cell4.setCellValue("工作模式");
				cell5.setCellValue("经度");
				cell6.setCellValue("纬度");
				cell7.setCellValue("定位方式");
				cell8.setCellValue("定位时间");
				cell9.setCellValue("设备状态");
				cell10.setCellValue("盲区");
				cell11.setCellValue("启停状态");
				cell12.setCellValue("停止时间(分)");
				cell13.setCellValue("运动时间(分)");
				cell14.setCellValue("总运动时间(分)");
				cell15.setCellValue("电池电量");
				

				
				
				if(list != null && !list.isEmpty()) {
					for(int i = 0; i < list.size(); i++) {
						Map<String, Object> map2 = list.get(i);
						row = sheet.createRow(i + 1);
						cell0 = row.createCell(Short.valueOf("0"));
						cell1 = row.createCell(Short.valueOf("1"));
						cell2 = row.createCell(Short.valueOf("2"));
						cell3 = row.createCell(Short.valueOf("3"));
						cell4 = row.createCell(Short.valueOf("4"));
						cell5 = row.createCell(Short.valueOf("5"));
						cell6 = row.createCell(Short.valueOf("6"));
						cell7 = row.createCell(Short.valueOf("7"));
						cell8 = row.createCell(Short.valueOf("8"));
						cell9 = row.createCell(Short.valueOf("9"));
						cell10 = row.createCell(Short.valueOf("10"));
						cell11 = row.createCell(Short.valueOf("11"));
						cell12 = row.createCell(Short.valueOf("12"));
						cell13 = row.createCell(Short.valueOf("13"));
						cell14 = row.createCell(Short.valueOf("14"));
						cell15 = row.createCell(Short.valueOf("15"));

						cell0.setCellValue(ConvertUtil.conertTOstring(map2.get("car_number")));
						cell1.setCellValue(ConvertUtil.conertTOstring(map2.get("company_name")));
						cell2.setCellValue(ConvertUtil.conertTOstring(map2.get("ne_no")));
						cell3.setCellValue(ConvertUtil.conertTOstring(map2.get("geographical_address")));
						cell4.setCellValue(xTBMUtil.device_mode_renderer(ConvertUtil.conertTOstring(map2.get("device_mode"))));
						cell5.setCellValue(ConvertUtil.conertTOstring(map2.get("gps_lon")));
						cell6.setCellValue(ConvertUtil.conertTOstring(map2.get("gps_lat")));				
						cell7.setCellValue(xTBMUtil.locate_way_render(ConvertUtil.conertTOstring(map2.get("locate_way"))));
						cell8.setCellValue(ConvertUtil.conertTOstring(map2.get("device_locate_time")));
						cell9.setCellValue(xTBMUtil.device_status_renderer(ConvertUtil.conertTOstring(map2.get("device_status"))));
						cell10.setCellValue(xTBMUtil.blind_mark_renderer(ConvertUtil.conertTOstring(map2.get("device_blind_mark"))));
						cell11.setCellValue(xTBMUtil.move_status_renderer(ConvertUtil.conertTOstring(map2.get("move_status"))));
						cell12.setCellValue(ConvertUtil.conertTOstring(map2.get("stop_time")));
						cell13.setCellValue(ConvertUtil.conertTOstring(map2.get("move_time")));
						cell14.setCellValue(ConvertUtil.conertTOstring(map2.get("total_move_time")));
						cell15.setCellValue(ConvertUtil.conertTOstring(map2.get("device_batterypower")));
						
						sheet.setColumnWidth((short) 0, (short) 3000);
						sheet.setColumnWidth((short) 1, (short) 6000);
						sheet.setColumnWidth((short) 2, (short) 4000);
						sheet.setColumnWidth((short) 3, (short) 13500);
						sheet.setColumnWidth((short) 4, (short) 3000);
						sheet.setColumnWidth((short) 5, (short) 3000);
						sheet.setColumnWidth((short) 6, (short) 3000);
						sheet.setColumnWidth((short) 7, (short) 3000);
						sheet.setColumnWidth((short) 8, (short) 4000);
						sheet.setColumnWidth((short) 9, (short) 4000);
						sheet.setColumnWidth((short) 10, (short) 4000);
						sheet.setColumnWidth((short) 11, (short) 4000);
						sheet.setColumnWidth((short) 12, (short) 4000);
						sheet.setColumnWidth((short) 13, (short) 4000);
						sheet.setColumnWidth((short) 14, (short) 4000);
						sheet.setColumnWidth((short) 15, (short) 4000);
 
 
					}
				}
				
				//通过Response把数据以Excel格式保存
				HttpServletResponse response = this.getHttpServletResponse();
				response.reset();
				response.setContentType("application/msexcel;charset=UTF-8");
				try {
					response.addHeader("Content-Disposition", "attachment;filename=\""
							+ new String(("历史轨迹" + ".xls").getBytes("GBK"),
									"ISO8859_1") + "\"");
					OutputStream out = response.getOutputStream();
					workBook.write(out);
					out.flush();
					out.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
	}
	
 
	/**
	 * 发送命令
	 */
	public void sendCommand(){
		Object username = this.getHttpServletRequest().getSession().getAttribute("username");
		commandModel.setCreate_user(username != null ? username.toString() : "");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		commandModel.setCreate_time(sdf.format(new Date()));
		String msg = cmdservice.insertCommand(commandModel);
		this.returnSuccess(msg);
	}
	/**
	 * 批量发送命令
	 */
	public void batchSendCommand(){
		String msg = cmdservice.updateBatchCommand(commandModel);
		this.returnSuccess(msg);
	}
	
	/**
	 * 历史报告查询
	 */
	public void findInspectReport() {
		Map<String, String> map = getInspectReportMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		thelogin = cmdservice.findInspectReport(map);
		Integer cnt = cmdservice.findInspectReportCnt(map);
		this.returnJsonData(thelogin,cnt);
	}
	/**
	 * 报告详单查询
	 */
	public void findRentSalesmanHis() {	
		Map<String, String> map = getInspectReportMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		thelogin = cmdservice.findRentSalesmanHis(map);
		Integer cnt = cmdservice.findRentSalesmanHisCnt(map);
		this.returnJsonData(thelogin,cnt);
	}
	/**
	 * 报告详单 参数
	 * @return
	 */
	@Deprecated
	private Map<String, String> getRentSalesmanHisMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String mobile = request.getParameter("mobile");
		String related_no = request.getParameter("related_no");
		String device_name = encodeString(request.getParameter("device_name"));
		String company_id = request.getParameter("company_id");
		String company_name = encodeString(request.getParameter("company_name"));
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String inspect_base_ids = request.getParameter("inspect_base_ids");
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("related_no", StringUtils.isNotBlank(related_no) ? related_no : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
			}
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		if(StringUtils.isNotBlank(device_name)){
			map.put("ne_no", StringUtils.isNotBlank(device_name) ? device_name : "");
			Map<String,String> neSelectMap = new HashMap<String,String>();
			neSelectMap.put("ne_no", StringUtils.isNotBlank(device_name) ? device_name : "");
			List<Map<String, Object>> neMap = deviceService.findCarNeInfo(neSelectMap);
			if(neMap==null || neMap.size()==0){
				map.put("neIds", "-100");
			}else if(neMap.size()>50){
				map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
			}else {
				List<String> neIdList = new ArrayList<String>();
				for(Map<String, Object> ne : neMap){
					String neId = ne.get("ne_id").toString();
					neIdList.add(neId);
				}
				String neIds = ConvertUtil.transListToString(neIdList);
				map.put("neIds", neIds);
			}
		}
		map.put("startInspectDate", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endInspectDate", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("mobile", StringUtils.isNotBlank(mobile) ? mobile : "");
		map.put("inspect_base_ids", inspect_base_ids);
		String number = request.getParameter("number");
		map.put("number", StringUtils.isNotBlank(number) ? number : "");
		String company_report_type = request.getParameter("company_report_type");//定制界面 3保险行业定制 2企业用户
		map.put("company_report_type", StringUtils.isNotBlank(company_report_type) ? company_report_type : "");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		map.put("start", start);
		map.put("limit", limit);
		return map;
	}
	
	/**
	 * 报告详单 导出pdf
	 * 
	 */
	public void pdfsInspectDC() {
		long startT = new Date().getTime();
		int size = 0;
		Map<String, String> map = getInspectReportMap();
		List<Map<String, Object>>  thelogin =  cmdservice.findRentSalesmanHis(map);
		int inspectSize = 0;
		Map<String,String> reportUrlMap = new HashMap<String,String>();
		if(thelogin!=null && thelogin.size()>0){
			inspectSize = thelogin.size();
			List<File> pdfFile = new ArrayList<File>();
			for(int i=0;i<inspectSize;i++){
				Map<String, Object> inspectBase = thelogin.get(i);
				Object reportTypeObj = inspectBase.get("report_type");
				if(reportTypeObj==null|| StringUtils.isBlank(reportTypeObj.toString())){
					logger.info("too old report or report is null,reportCode="+inspectBase.get("report_code"));
					continue;
				}
				String reportType = reportTypeObj.toString();
				int reportTypeInt = Integer.valueOf(reportType);
				if(reportTypeInt<=2){
					logger.info("too old report or report is null,reportCode="+inspectBase.get("report_code"));
					continue;
				}
				if ("2".equals(inspectBase.get("is_charge").toString())) { // 判断是否是收费版2
					Object payStatusObj=inspectBase.get("pay_status");
					if(payStatusObj==null || !"2".equals(payStatusObj.toString())){ // 是否支付成功
						logger.info("未支付的报告，不支持打印,reportCode="+inspectBase.get("report_code"));
						continue;
					}
				}
				
				String reportUrl = "";
				if(reportUrlMap.containsKey(reportType)){
					reportUrl = reportUrlMap.get(reportType);
				}else{
					List<Map<String,Object>> list = neReportverService.getNeReportByReportId(Integer.valueOf(reportType));
					if(list==null || list.size()==0 ){
						reportUrlMap.put(reportType, reportUrl);
						logger.info("报告类型["+reportType+"]不支持打印,reportCode="+inspectBase.get("report_code"));
						continue;
					}
					if(list.get(0).get("print_url")!=null){
						reportUrl = list.get(0).get("print_url").toString();
					}
					reportUrlMap.put(reportType, reportUrl);
				}
				if(StringUtils.isBlank(reportUrl)){
					logger.info("报告类型["+reportType+"]不支持打印,reportCode="+inspectBase.get("report_code"));
					continue;
				}
				String[] arrUrl = reportUrl.split(";");
				reportUrl = arrUrl[arrUrl.length-1];//最后一个
				reportUrl+=("?reportId="+inspectBase.get("report_code")+"&viewType=2");
				Object reserve_field1 = inspectBase.get("reserve_field1");
				if(reserve_field1!=null && StringUtils.isNotBlank( reserve_field1.toString())){
					reportUrl+=("&userCode="+reserve_field1.toString());
				}
				reportUrl+=("&reportType="+reportType);
				
				if(arrUrl.length>1){
					reportUrl+=("&printReportType="+arrUrl.length);
				}
				//获取pdf
				String filePath = htmlToPdfUtil.SyncConvert(reportType,reportUrl, getPdfFilePath(map.get("username")+"")+getPdfFileName(inspectBase.get("nick_name")+"", inspectBase.get("mobile")+"",i));
				if(StringUtils.isNotBlank(filePath)){
					File file =new File(filePath);
					if(file.exists()){
						pdfFile.add(file);
					}
				}
			}
			size = pdfFile.size();
			if(size==1){
				zipFileUtil.ZipFile(this.getHttpServletRequest(), this.getHttpServletResponse(), pdfFile.get(0));
			}else{
				zipFileUtil.ZipFiles(this.getHttpServletRequest(), this.getHttpServletResponse(), pdfFile, DateUtil.getCurrentTimeWithMS()+".ZIP");
			}
		}
		long endT = new Date().getTime();
		logger.info("查询报告总"+inspectSize+"条，生成pdf文件"+size+"条，用时"+(endT-startT));
	}
	
	private String getPdfFileName(String username,String userTel,int i){
		username+=userTel;
		
		if(StringUtils.isBlank(username)|| "null".equals(username)){
			username = "report";
		}
		return userTel+"_"+(i+1)+".pdf";
	}
	
	private String getPdfFilePath(String username){
		return DateUtil.getCurrentDate()+"-"+username+File.separator;
	}
	
	/**
	 * 报告详单导出Excel
	 * 
	 */
	public void findRentSalesmanHisDC() {
		Map<String, String> map = getInspectReportMap();
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		thelogin = cmdservice.findRentSalesmanHis(map);
		for (int i = 0; i < thelogin.size(); i++) {
			if (thelogin.get(i).get("gender") != null) {
				if (thelogin.get(i).get("gender").toString().equals("0")) {
					thelogin.get(i).put("gender","女");
				}else if (thelogin.get(i).get("gender").toString().equals("1")) {
					thelogin.get(i).put("gender","男");
				}else{
					thelogin.get(i).put("gender","未知");
				}
			}else {
				thelogin.get(i).put("gender","未知");
			}
			if (thelogin.get(i).get("report_customer_type") != null) {
				if (thelogin.get(i).get("report_customer_type").toString().equals("1")) {
					thelogin.get(i).put("report_customer_type","普通用户");
				}else if (thelogin.get(i).get("report_customer_type").toString().equals("2")) {
					thelogin.get(i).put("report_customer_type","受邀用户");
				}else if (thelogin.get(i).get("report_customer_type").toString().equals("3")) {
					thelogin.get(i).put("report_customer_type","业务员");
				}else{
					thelogin.get(i).put("report_customer_type","未知");
				}
			}
		}
		//默认版本
		String[] columnNames = {"机构","sn码","设备别名","报告ID","电话号码","昵称","性别","生理年龄","报告总分",
				"支付流水号/检测码","业务经理号","检测时间","检测人来源"};
		
		String[] columnFields = {"company_name","ne_no","device_name","report_code","mobile","nick_name","gender","age","total_score",
				"pay_num","salesman_code","inspect_date","report_customer_type"};	
		
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "报告详单", "列表", "信息");
		
	}
	/**
	 * 历史报告查询
	 * 
	 */
	public void findInspectReportDC() {
		Map<String, String> map = getInspectReportMap();
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>>  thelogin = cmdservice.findInspectReport(map);

        for (int i = 0; i < thelogin.size(); i++) {
			
			if (thelogin.get(i).get("gender") != null) {
				if (thelogin.get(i).get("gender").toString().equals("0")) {
					thelogin.get(i).put("gender","女");
				}else if (thelogin.get(i).get("gender").toString().equals("1")) {
					thelogin.get(i).put("gender","男");
				}else{
					thelogin.get(i).put("gender","未知");
				}
			}else {
				thelogin.get(i).put("gender","未知");
			}
			if(thelogin.get(i).get("pay_status") != null && thelogin.get(i).get("pay_status").toString().equals("2")){
				thelogin.get(i).put("pay_status","已支付");
			}else{
				thelogin.get(i).put("pay_status","未支付");
			}
		}
        //默认版本1
        String[] columnNames = {"设备所属组织","设备别名","sn码","电话号码","昵称","生理年龄",
				"性别","报告ID","报告支付流水号","支付状态","检测日期","报告总分"};
		
		String[] columnFields = {"company_name","device_name","ne_no","mobile","nick_name","age",
		"gender","report_code","pay_num","pay_status","inspect_date","total_score"};	
	
        
        
        String company_report_type = map.get("company_report_type");
        if(StringUtil.isNotBlank(company_report_type)){
        	if("3".equals(company_report_type)){//保险行业
        		columnNames = new String[]{"设备所属组织","设备别名","sn码","电话号码","昵称","生理年龄",
        					"性别","报告ID","业务员号","身份证号","报告支付流水号","支付状态","检测日期","总分"};
        			
        		columnFields = new String[]{"company_name","device_name","ne_no","mobile","nick_name","age",
        			"gender","report_code","related_no","idcard_no","pay_num","pay_status","inspect_date","total_score"};	
        		
        	}else if("2".equals(company_report_type)){
        		columnNames = new String[] {"设备所属组织","设备别名","sn码","编号","年龄",
        				"性别","报告ID","检测日期","总分"};
    			
        		columnFields = new String[]{"company_name","device_name","ne_no","reserve_field1","age",
            		"gender","report_code","inspect_date","total_score"};	
        	}
        }
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "历史报告查询", "列表", "信息");
		
	}
	/**
	 * 受邀用户
	 * 
	 */
	public void findSalesmanRelationDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String mobile = request.getParameter("mobile");
		String salesman_code = request.getParameter("salesman_code");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("salesman_code", salesman_code);
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
			}
		}
		map.put("mobile", StringUtils.isNotBlank(mobile) ? mobile : "");
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("start", "0");
		map.put("limit", "65535");
		thelogin = cmdservice.findSalesmanRelation(map);
		
		for (int i = 0; i < thelogin.size(); i++) {
			
			if (thelogin.get(i).get("gender") != null) {
				if (thelogin.get(i).get("gender").toString().equals("2")) {
					thelogin.get(i).put("gender","女");
				}else if (thelogin.get(i).get("gender").toString().equals("1")) {
					thelogin.get(i).put("gender","男");
				}else{
					thelogin.get(i).put("gender","未知");
				}
			}else {
				thelogin.get(i).put("gender","未知");
			}
			
		}
		//默认版本
		String[] columnNames = {"机构","业务经理姓名","业务经理编码","用户昵称","用户手机号","用户性别","年龄","受邀时间","用户最后一次检测时间","检测码账号","检测码"};
		
		String[] columnFields = {"company_name","username","salesman_code","nick_name","mobile","gender","age","create_date","last_inspect_date","card_number","passwd_val"};	
		
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "受邀用户", "列表", "信息");
	}
	
	/**
	 * 历史报告查询参数
	 * @return
	 */
	private Map<String, String> getInspectReportMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String username = (String) this.getSession().get("username");
		String nextPageType = request.getParameter("nextPageType");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String mobile = request.getParameter("mobile");
		String related_no = request.getParameter("related_no");
		String device_name = encodeString(request.getParameter("device_name"));
		String company_id = request.getParameter("company_id");
		String company_name = encodeString(request.getParameter("company_name"));
		String isQueryChildren = request.getParameter("isQueryChildren")==null?"1":request.getParameter("isQueryChildren");
		String inspect_base_ids = request.getParameter("inspect_base_ids");
		String inspect_base_id = request.getParameter("inspect_base_id");
		String netype_group = request.getParameter("netypeGroup");
		
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("related_no", StringUtils.isNotBlank(related_no) ? related_no : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
			}
		}
		
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		if(StringUtils.isNotBlank(device_name)){
			map.put("ne_no", StringUtils.isNotBlank(device_name) ? device_name : "");
			Map<String,String> neSelectMap = new HashMap<String,String>();
			neSelectMap.put("ne_no", StringUtils.isNotBlank(device_name) ? device_name : "");
			List<Map<String, Object>> neMap = deviceService.findCarNeInfo(neSelectMap);
			if(neMap==null || neMap.size()==0){
				map.put("neIds", "-100");
			}else if(neMap.size()>50){
				map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
			}else {
				List<String> neIdList = new ArrayList<String>();
				for(Map<String, Object> ne : neMap){
					String neId = ne.get("ne_id").toString();
					neIdList.add(neId);
				}
				String neIds = ConvertUtil.transListToString(neIdList);
				map.put("neIds", neIds);
			}
		}
		map.put("startInspectDate", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endInspectDate", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("mobile", StringUtils.isNotBlank(mobile) ? mobile : "");
		map.put("related_no", StringUtils.isNotBlank(related_no) ? related_no : "");
		String number = request.getParameter("number");
		map.put("number", StringUtils.isNotBlank(number) ? number : "");
		String company_report_type = request.getParameter("company_report_type");//定制界面 3保险行业定制 2企业用户
		map.put("company_report_type", StringUtils.isNotBlank(company_report_type) ? company_report_type : "");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		map.put("start", start);
		map.put("limit", limit);
		map.put("username", username);
		map.put("report_code_like", request.getParameter("report_code"));
		map.put("nick_name", request.getParameter("nick_name"));
		
		map.put("inspect_base_ids", inspect_base_ids);
		map.put("inspect_base_id", inspect_base_id);
		map.put("netype_group", netype_group);
		return map;
	}
	
	
	
	/**
	 * 检测客户管理
	 */
	public void findCustomerManagement() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String userTel = request.getParameter("userTel");
	
		Integer cnt = 0 ;
		Map<String,String> map = new HashMap<String , String>();
		
		map.put("start", start);
		map.put("limit", limit);
		map.put("userTel", StringUtils.isNotBlank(userTel) ? userTel : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");


		String ageBegin = request.getParameter("ageBegin");
		String ageEnd = request.getParameter("ageEnd");
		String sex = request.getParameter("sex");
		String nick_name = request.getParameter("nick_name");
		String province = request.getParameter("province");
		String city = request.getParameter("city");
		if(StringUtils.isNotBlank(ageBegin)){
			map.put("ageBegin", ageBegin);
		}
		if(StringUtils.isNotBlank(ageEnd)){
			map.put("ageEnd", ageEnd);
		}
		if(StringUtils.isNotBlank(sex)){
			map.put("sex", sex);
		}
		if(StringUtils.isNotBlank(nick_name)){
			map.put("nice_name", nick_name);
		}
		if(StringUtils.isNotBlank(province)){
			map.put("province", province);
		}
		if(StringUtils.isNotBlank(city)){
			map.put("city", city);
		}

		
		
		
		thelogin = cmdservice.findCustomerManagement(map);
		cnt = cmdservice.findCustomerManagementCnt(map);
		
		for (int i = 0; i < thelogin.size(); i++) {
			
			if (thelogin.get(i).get("sex") !=null && thelogin.get(i).get("sex") != "") {
				if (thelogin.get(i).get("sex").toString().equals("0")) {
					thelogin.get(i).put("sex", "女");
				}
				if (thelogin.get(i).get("sex").toString().equals("1")) {
					thelogin.get(i).put("sex", "男");
				}
				if (thelogin.get(i).get("sex").toString().equals("2")) {
					thelogin.get(i).put("sex", "女");
				}
			}else {
				thelogin.get(i).put("sex", "未知");
			}
		}
		this.returnJsonData(thelogin,cnt);
	}
	
	
	/**
	 * 检测客户管理dc
	 */
	public void findCustomerManagementDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String nextPageType = request.getParameter("nextPageType");
		String userTel = request.getParameter("userTel");
		String company_name = encodeString(request.getParameter("company_name"));
		String company_id = request.getParameter("company_id");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		
		Map<String,String> map = new HashMap<String , String>();
		if (nextPageType.equals("treesearch")) {
			map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
		}else {
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
			map.put("userTel", StringUtils.isNotBlank(userTel) ? userTel : "");
			map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
			map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		}
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		
		thelogin = cmdservice.findCustomerManagement(map);
		
		String[] columnNames = {"用户编号","性别","手机号码","昵称",
				"创建时间","省","市"};
		
		String[] columnFields = {"customer_id","sex","userTel","nick_name",
		"create_date","province","city"};	
	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "检测客户管理", "列表", "信息");
		}
	
	
	/**
	 * 增加 select_hierarchy
	 * @param company_id
	 * @param map
	 */
	private void getSelectHierarchy(String company_id,Map<String, String> map){
		if(StringUtils.isBlank(company_id)){
			return;
		}
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
	}
	
	
	/**
	 * 特殊客户管理 查询
	 */
	public void findSpecificReport() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String starttime = request.getParameter("startDate");
		String endtime = request.getParameter("endDate");
		String number = request.getParameter("number");
		String device_name = request.getParameter("device_name");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			map.put("company_id", company_id);
		}
		Integer cnt = 0 ;
		map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
		map.put("number", StringUtils.isNotBlank(number) ? number : "");
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("start", start);
		map.put("limit", limit);
		thelogin = cmdservice.findSpecificReport(map);
		cnt = cmdservice.findSpecificReportCnt(map);
		this.returnJsonData(thelogin,cnt);
	}
	/**
	 * 受邀用户关系 查询
	 */
	public void findSalesmanRelation(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String mobile = request.getParameter("mobile");
		String salesman_code = request.getParameter("salesman_code");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		Integer cnt = 0 ;
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("salesman_code", salesman_code);
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
			}
		}
		map.put("mobile", StringUtils.isNotBlank(mobile) ? mobile : "");
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("start", start);
		map.put("limit", limit);
		thelogin = cmdservice.findSalesmanRelation(map);
		cnt = cmdservice.findSalesmanRelationCnt(map);
		this.returnJsonData(thelogin,cnt);
	}
	/**
	 *findSpecificReport 导出
	 */
	public void findSpecificReportDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String starttime = request.getParameter("startDate");
		String endtime = request.getParameter("endDate");
		String number = request.getParameter("number");
		String device_name = request.getParameter("device_name");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			map.put("company_id", company_id);
		}
		Integer cnt = 0 ;
		map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
		map.put("number", StringUtils.isNotBlank(number) ? number : "");
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("start", "0");
		map.put("limit", "65535");
		thelogin = cmdservice.findSpecificReport(map);
		int theloginSize = thelogin.size();
		for (int i = 0; i < theloginSize; i++) {
			String sex = thelogin.get(i).get("sex")==null?"":thelogin.get(i).get("sex").toString();
			if (sex.toString().equals("1")) {
				thelogin.get(i).put("sex", "男");
			}else if (sex.equals("2")) {
				thelogin.get(i).put("sex", "女");
			}
		}
			String[] columnNames = {"所属企业","编号","性别","年龄","身高(cm)","体重(kg)","备注",
					"创建时间"};
			
			String[] columnFields = {"company_name","number","sex","age","height","weight","remark",
			"create_date"};	
		
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "用户管理", "列表", "信息");
			
	}
	

	/**
	 * 添加组织信息
	 */
	public void addSpecificCus(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String creator = (String) this.getSession().get("username");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy");
		String uhierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String  remark = request.getParameter("remark");
		String  company_id = request.getParameter("company_id");
		String  number = request.getParameter("number");
		String  sex = request.getParameter("sex");
		String  age = request.getParameter("age");
		String  height = request.getParameter("height");
		String  weight = request.getParameter("weight");
		String  p_company_id = company_id;
		Map<String, String> map = new HashMap<String, String>();
		Map<String, Object> hieMap = cmdservice.findHierarchyByCid(company_id);
		if (hieMap !=null) {
		String hierarchy = hieMap.get("hierarchy").toString();	
		map.put("hierarchy", hierarchy );
		}
		Map<String, Object> coreMap = orgUserservice.findSeachCodeByPid(p_company_id);
		if (coreMap !=null) {
		String company_seachcode = coreMap.get("company_seachcode").toString();	
		map.put("company_seachcode", company_seachcode );
		map.put("company_id", company_id);
		map.put("remark", remark);
		map.put("reserve_field1", number);
		map.put("nick_name", number);
		map.put("user_name", number);
		map.put("company_id", company_id);
		map.put("sex", sex);
		map.put("age", age);
		map.put("height", height);
		map.put("weight", weight);
		map.put("create_date",  DateUtil.getCurrentTime());
		map.put("create_user",creator);
		Integer cnt = cmdservice.findAddSpecificCnt(map);
		if (cnt > 0) {
			String msg = "此编号已存在,不可重复!";
			this.returnFailur(msg);
		}else {
		String msg = cmdservice.addSpecificCus(map);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
		
		}
		}else{
		String msg = "非企业不可添加用户!";
		this.returnFailur(msg);
		}
	}

	/**
	 * 修改信息
	 */
	public void updSpecificCus(){
		HttpServletRequest request = this.getHttpServletRequest();
		String  remark = request.getParameter("remark");
		String  number = request.getParameter("number");
		String  sex = request.getParameter("sex");
		String  age = request.getParameter("age");
		String  height = request.getParameter("height");
		String  weight = request.getParameter("weight");
		Map<String, String> map = new HashMap<String, String>();
		map.put("remark", remark);
		map.put("reserve_field1", number);
		map.put("sex", sex);
		map.put("age", age);
		map.put("height", height);
		map.put("weight", weight);
		map.put("update_time",  DateUtil.getCurrentTime());
		String msg = cmdservice.updSpecificCus(map);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
		
	}
}
