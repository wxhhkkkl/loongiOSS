package com.plat.action;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFHeader;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.struts2.interceptor.ApplicationAware;
import org.apache.struts2.interceptor.ParameterAware;
import org.apache.struts2.interceptor.RequestAware;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.ServletResponseAware;
import org.apache.struts2.interceptor.SessionAware;
import org.apache.struts2.util.ServletContextAware;

import com.plat.util.AreaUtil;
import com.plat.util.ConvertUtil;
import com.plat.util.JsonDateValueProcessor;
import com.plat.util.TariffPackageUtil;
import com.plat.util.XTBMUtil;

import freemarker.template.Template;
import freemarker.template.TemplateException;

public class BaseAction implements ParameterAware, RequestAware, SessionAware,
		ApplicationAware, ServletContextAware, ServletRequestAware,
		ServletResponseAware {
	private Map<String, String[]> parameters;
	private Map<String, Object> request;
	private Map<String, Object> session;
	private Map<String, Object> application;
	private ServletContext servletContext;
	private HttpServletRequest httpServletRequest;
	private HttpServletResponse httpServletResponse;
	@Resource
	private XTBMUtil xTBMUtil;
	@Resource
	protected TariffPackageUtil tariffPackageUtil;
	@Resource
	private AreaUtil areaUtil;
	

	// 分页参数
	private Integer start;
	private Integer limit;

	public Integer getStart() {
		return start;
	}

	public void setStart(int start) {
		this.start = start;
	}

	public Integer getLimit() {
		return limit;
	}

	public void setLimit(int limit) {
		this.limit = limit;
	}

	public String getBasePath() {
		return httpServletRequest.getScheme() + "://"
				+ httpServletRequest.getServerName() + ":"
				+ httpServletRequest.getServerPort()
				+ httpServletRequest.getContextPath() + "/";
	}

	public Map<String, String[]> getParameters() {
		return parameters;
	}

	public Map<String, Object> getRequest() {
		return request;
	}

	public Map<String, Object> getSession() {
		return session;
	}

	public Map<String, Object> getApplication() {
		return application;
	}

	public ServletContext getServletContext() {
		return servletContext;
	}

	public void setServletContext(ServletContext servletContext) {
		this.servletContext = servletContext;
	}

	public HttpServletRequest getHttpServletRequest() {
		return httpServletRequest;
	}

	public void setHttpServletRequest(HttpServletRequest httpServletRequest) {
		this.httpServletRequest = httpServletRequest;
	}

	public HttpServletResponse getHttpServletResponse() {
		return httpServletResponse;
	}

	public void setHttpServletResponse(HttpServletResponse httpServletResponse) {
		this.httpServletResponse = httpServletResponse;
	}

	@Override
	public void setServletResponse(HttpServletResponse httpServletResponse) {
		this.httpServletResponse = httpServletResponse;

	}

	@Override
	public void setServletRequest(HttpServletRequest httpServletRequest) {
		this.httpServletRequest = httpServletRequest;
	}

	@Override
	public void setApplication(Map<String, Object> application) {
		this.application = application;
	}

	@Override
	public void setSession(Map<String, Object> session) {
		this.session = session;
	}

	@Override
	public void setRequest(Map<String, Object> request) {
		this.request = request;
	}

	@Override
	public void setParameters(Map<String, String[]> parameters) {
		this.parameters = parameters;
	}

	/**
	 * 返回分页信息数据
	 * 
	 * @return
	 */
	public int[] getRowArr() {
		int[] row = null;
		if (null != this.getStart() && null != this.getLimit()) {
			row = new int[2];
			row[0] = this.getStart();
			row[1] = this.getLimit();
		}
		return row;
	}

	/**
	 * 返回带总条数的json数据
	 * 
	 * @param data
	 *            数据对应list
	 * @param count
	 *            数据总条数
	 */
	public void returnJsonData(List<?> data, int counts) {

		try {
			String jsonStr = listObject2Json(data.toArray(), counts);
			httpServletResponse.setContentType("application/json;charset=utf-8");
			httpServletResponse.getWriter().write(jsonStr);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	/**
	 * Object转json格式的string,带计数
	 * @param data
	 * @param counts
	 * @return
	 */
	public String listObject2Json(Object data, int counts) {
		Map<String, Object> datas = new HashMap<String, Object>();
		datas.put("data", data);
		datas.put("totalCount", counts);
		String jsonStr = JSONObject.fromObject(datas).toString();
		return jsonStr;
	}

	/**
	 * 返回不带总条数的json数据
	 * 
	 * @param data
	 */
	public void returnJsonDataNoCount(List<?> data) {
		try {
			String jsonStr = listObject2JsonNoCount(data);
			httpServletResponse.setContentType("application/json;charset=utf-8");
			httpServletResponse.getWriter().write(jsonStr);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * list转 json string格式
	 * @param data
	 * @return
	 */
	public String listObject2JsonNoCount(Object data) {
		JsonConfig jsonConfig = new JsonConfig();
		jsonConfig.registerJsonValueProcessor(Timestamp.class, new JsonDateValueProcessor());
		Map<String, Object> datas = new HashMap<String, Object>();
		datas.put("data", data);
		String jsonStr = JSONObject.fromObject(datas, jsonConfig).toString();
		return jsonStr;
	}

	/**
	 * 直接写到页面
	 * 
	 * @param jsonStr
	 */
	public void returnDirect(String jsonStr) {
		try {
			httpServletResponse.setContentType("text/josn; charset=UTF-8");
			httpServletResponse.getWriter().write(jsonStr);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 返回xml到页面
	 * 
	 * @param xmlStr
	 */
	public void returnXmlDirect(String xmlStr) {
		try {
			httpServletResponse.setContentType("text/xml; charset=UTF-8");
			httpServletResponse.getWriter().write(xmlStr);
			httpServletResponse.getWriter().flush();
			httpServletResponse.getWriter().close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void returnXmlDirect(String status, String desc) {
		try {
			httpServletResponse.setContentType("text/xml; charset=UTF-8");
			String xmlStr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
					+ "<response>\n<status>" + status + "</status>\n"
					+ "<resultdesc>" + desc + "</resultdesc>\n</response>";
			httpServletResponse.getWriter().write(xmlStr);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	@Deprecated
	public void returnObjectToJSONArray(Object o, int counts) {
		try {
			String jsonStr = listObject2Json( o, counts);
			httpServletResponse.setContentType("application/json; charset=UTF-8");
			httpServletResponse.getWriter().write(jsonStr);
			//System.out.println(jsonStr);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	// 返回的[]形式json串
	public void returnObjectToJSONArray(Object o) {
		JSONArray jsonArray = JSONArray.fromObject(o);
		httpServletResponse.setContentType("application/json; charset=UTF-8");
		try {
			httpServletResponse.getWriter().print(jsonArray);
			//System.out.println(jsonArray);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	// 返回的{}形式json串
	public void returnObjectToJSON(Object o) {
		JSONObject jsonObj = JSONObject.fromObject(o);
		httpServletResponse.setContentType("application/json;charset=UTF-8");
		try {
			httpServletResponse.getWriter().print(jsonObj);
			//System.out.println(jsonObj);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public void returnSuccess(String msg,String jsonStr) {
		try {
			httpServletResponse .setContentType("application/json;charset=UTF-8");
			this.httpServletResponse.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			httpServletResponse.getWriter().write("{success:true,msg:'" + msg + "',"+ jsonStr +"}");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}	
	
	public void returnSuccess(String msg) {
		try {
//			httpServletResponse .setContentType("application/json;charset=UTF-8");
			this.httpServletResponse.setContentType("text/html;charset=utf-8");
			this.httpServletResponse.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			httpServletResponse.getWriter().write("{success:true,msg:'" + msg + "'}");
//			httpServletResponse.getWriter().close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void returnFailur(String failMesg) {
		try {
//			httpServletResponse.setContentType("text/json;charset=UTF-8");
			this.httpServletResponse.setContentType("text/html;charset=utf-8");
			this.httpServletResponse.setHeader(   "Content-Type"   , "text/html;charset=utf-8" );
			httpServletResponse.getWriter().write(
					"{failure:true,msg:'" + failMesg + "'}");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void returnTemplateContent(Template template,
			Map<String, Object> data) throws TemplateException, IOException {
		StringWriter stringWriter = new StringWriter();
		BufferedWriter writer = new BufferedWriter(stringWriter);
		template.process(data, writer);
		String xml = stringWriter.getBuffer().toString();
		getHttpServletResponse().setContentType("text/xml;charset=UTF-8");
		getHttpServletResponse().setCharacterEncoding("UTF-8");
		PrintWriter out = getHttpServletResponse().getWriter();
		out.write(xml);
		writer.close();
		out.flush();
		out.close();
	}
	
	
	
	/**
	 * 导出EXCEL
	 * @param list
	 * @param columnNames
	 * @param columnFields
	 * @param mergeFields
	 * @param hiddenFields
	 * @param colSplit
	 * @param rowSplit
	 * @param fileName
	 * @param sheetName
	 * @param headerName
	 */
	@SuppressWarnings("unchecked")
	public void returnExcel(HSSFWorkbook workBook,
			String fileName){
		//通过Response把数据以Excel格式保存
		HttpServletResponse response = this.getHttpServletResponse();
		response.reset();
		response.setContentType("application/msexcel;charset=UTF-8");
		try {
			response.addHeader("Content-Disposition", "attachment;filename=\""
					+ new String((fileName + ".xls").getBytes("GBK"),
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

	 * 导出EXCEL  康加给的方法
	 * @param list
	 * @param columnNames
	 * @param columnFields
	 * @param mergeFields
	 * @param hiddenFields
	 * @param colSplit
	 * @param rowSplit
	 * @param fileName
	 * @param sheetName
	 * @param headerName
	 */
	public void returnExcelKJ(HSSFWorkbook workBook,
			String fileName){
		//通过Response把数据以Excel格式保存
		HttpServletResponse response = this.getHttpServletResponse();
		response.reset();
		response.setContentType("application/msexcel;charset=UTF-8");
		try {
			response.addHeader("Content-Disposition", "attachment;filename=\""
					+ new String((fileName + ".xls").getBytes("GBK"),
							"ISO8859_1") + "\"");
			OutputStream out = response.getOutputStream();
			workBook.write(out);
			out.flush();
			out.close();
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	
	@SuppressWarnings("unchecked")
	public void returnExcel(List<Map<String, Object>> list,
			String[] columnNames,String[] columnFields,String[] mergeFields,String[] hiddenFields,
			Integer colSplit,Integer rowSplit,
			String fileName,String sheetName,String headerName){
		//创建一个新的Excel
		@SuppressWarnings("resource")
		HSSFWorkbook workBook = new HSSFWorkbook();
		//创建sheet页
		HSSFSheet sheet = workBook.createSheet();
		//sheet页名称
		workBook.setSheetName(0, sheetName);
		//创建header页
		HSSFHeader header = sheet.getHeader();
		//设置标题居中
		header.setCenter(headerName);
		sheet.createFreezePane(colSplit, rowSplit);
		//设置第一行为Header
		int colsize = columnNames.length;
		HSSFRow row = sheet.createRow(0);
		HSSFCellStyle style = workBook.createCellStyle();   
		style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		style.setAlignment(XSSFCellStyle.ALIGN_CENTER); 
        Font ztFont = workBook.createFont();                 
        ztFont.setBold(true);
        style.setFont(ztFont);
        style.setFillForegroundColor(HSSFColor.SEA_GREEN.index);  
        style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);  
        HSSFCellStyle regionStyle = workBook.createCellStyle(); 
        regionStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);   
		Integer[] columnWidths = new Integer[colsize];
		List<String> lsthiddenFields = new ArrayList<String>();
		if(hiddenFields != null && hiddenFields.length>0){
			try{
				lsthiddenFields = Arrays.asList(hiddenFields);
			}catch(Exception e){
				e.printStackTrace();
			}
		}
	    Hashtable<Integer,List<String>> mergeCols = new Hashtable<Integer,List<String>>();
		List<String> lstMergeFields = new ArrayList<String>();
		if(mergeFields != null && mergeFields.length>0){
			try{
				lstMergeFields = Arrays.asList(mergeFields);
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		for(int col=0;col<colsize;col++){
			HSSFCell[] cell = new HSSFCell[colsize];
			cell[col] = row.createCell(col);
			cell[col].setCellValue(columnNames[col]);
			cell[col].setCellStyle(style);
			columnWidths[col] = ConvertUtil.chineseLength(columnNames[col]);
			if(lsthiddenFields.contains(columnFields[col])){
				sheet.setColumnHidden(col, true);
			}
			if(lstMergeFields.contains(columnFields[col])){
				mergeCols.put(col, new ArrayList<String>());
			}
		}
		if(list != null && !list.isEmpty()) {
			Map<String, Object> mapFirst = null;
			Integer[] mergeRows = new Integer[colsize];
			for(int i = 0; i < list.size(); i++) {
				Map<String, Object> map = list.get(i);
				row = sheet.createRow(i + 1);
				String value = "";
				String transVaule = "";
				
				for(int col=0;col<colsize;col++){
					HSSFCell[] cell = new HSSFCell[colsize];
					cell[col] = row.createCell(col);
					String fields = columnFields[col];
				    value = ConvertUtil.conertTOstring(map.get(columnFields[col]));
				   
				    if("device_status".equalsIgnoreCase(fields) ){
						transVaule = xTBMUtil.device_status_renderer(value);
					}else if("device_type".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.device_type_renderer(value);
					}else if("device_type_id".equalsIgnoreCase(fields) ){
						transVaule = xTBMUtil.device_type_id_render(value);
					}else if("scene1_id".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.scene1_id_render(value);
					}else if("scene2_id".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.scene2_id_render(value);
					}else if("tariff_package_id".equalsIgnoreCase(fields)){
						transVaule = tariffPackageUtil.tariff_package_render(value);
					}else if("is_blacklist".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.is_blacklist_render(value);
					}else if("is_vip".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.is_vip_render(value);
					}else if("device_report".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.device_report_render(value);
					}else if("payment_type".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.payment_type_render(value);
					}else if("guide_type".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.guide_type_render(value);
					}else if("is_age".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.is_age_render(value);
					}else if("is_user_dimension".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.is_user_dimension_render(value);
					}else if("province_id".equalsIgnoreCase(fields)){
						transVaule = areaUtil.area_render(value);
					}else if("city_id".equalsIgnoreCase(fields)){
						transVaule = areaUtil.area_render(value);
					}else if("region_id".equalsIgnoreCase(fields)){
						transVaule = areaUtil.area_render(value);
					}else if("pay_type".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.pay_type_render(value);
					}else if("is_refund".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.is_refund_render(value);
					}else if("pay_type_p".equalsIgnoreCase(fields)||"pay_type_b".equalsIgnoreCase(fields)) {
						transVaule = xTBMUtil.pay_channel_type_render(value);
				    }else if("pay_status_p".equalsIgnoreCase(fields)||"pay_status_b".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.pay_status_render(value);
					}else if("platform_type".equalsIgnoreCase(fields)){
				    	transVaule = xTBMUtil.platForm_render(value);
					}else if("ack_status".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.ack_status_render(value);
					}else if("task_status".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.task_status_render(value);
					}else if("task_desc".equalsIgnoreCase(fields)){
				    	transVaule = xTBMUtil.chek_bill_renderer(value);
					}else{
						transVaule = value;
					}
					if(lstMergeFields.contains(columnFields[col])){
						if(mapFirst == null){
							cell[col].setCellValue(transVaule);
							mergeRows[col] = 1;
						}else{
							if(mapFirst.get(columnFields[col]).equals(map.get(columnFields[col]))){
								mergeRows[col] ++;
							}else{
								if(mergeRows[col]>1){
							        CellRangeAddress region = new CellRangeAddress(i-mergeRows[col]+1, i, col, col); // 参数都是从O开始   
							        sheet.addMergedRegion(region); 
							        sheet.getRow(i-mergeRows[col]+1).getCell(col).setCellStyle(regionStyle);  
								}
								mergeRows[col] = 1;

								cell[col].setCellValue(transVaule);

							}

						}

					}else{

						cell[col].setCellValue(transVaule);

					}

					

					if( ConvertUtil.chineseLength(transVaule)>columnWidths[col]){

						columnWidths[col] = ConvertUtil.chineseLength(transVaule);

					}

				}

				mapFirst = map;

			}

			

			for(int col=0;col<colsize;col++){

				if(mergeRows[col] !=null && mergeRows[col]>1){

			        CellRangeAddress region = new CellRangeAddress(list.size()-mergeRows[col]+1, list.size(), col, col); // 参数都是从O开始   

			        sheet.addMergedRegion(region); 

			        sheet.getRow(list.size()-mergeRows[col]+1).getCell(col).setCellStyle(regionStyle);  

				}

			}

			

		}

		

		//设置列宽

		for(int col=0;col<colsize;col++){
			if(columnWidths[col]==0){
				sheet.setColumnHidden(col, true);
				continue;
			}
			int width = columnWidths[col]*256+450;
			if(width > 255*256){
				width =  255*256;
			}
			try {
				sheet.setColumnWidth(col, width);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		

 

		//通过Response把数据以Excel格式保存

		HttpServletResponse response = this.getHttpServletResponse();

		response.reset();

		response.setContentType("application/msexcel;charset=UTF-8");

		try {

			response.addHeader("Content-Disposition", "attachment;filename=\""

					+ new String((fileName + ".xls").getBytes("GBK"),

							"ISO8859_1") + "\"");

			OutputStream out = response.getOutputStream();

			workBook.write(out);

			out.flush();

			out.close();

		} catch (Exception e) {

			e.printStackTrace();

		}	

	}


	public static void main(String[] args) {

		try {
			List<Map<String, Object>> nelist =null;
			
			BaseAction ss = new BaseAction();
			
			Map<String, Object> datas = null;//new HashMap<String, Object>();
			datas.put("data", nelist);
			datas.put("totalCount", 4);
			String jsonStr = JSONObject.fromObject(datas).toString();
			System.out.println(jsonStr);
		 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public String encodeString(String str) {
		String newStr="";
		try {
			newStr = new String(str.getBytes("ISO8859-1"),"UTF-8");
			return newStr;
		}catch(Exception e) {
			return newStr;
		}
	}
	
	/**
     * <获取参数map>
     * @return 参数map
     * @throws Exception 
     */
	public Map<String, Object> getParameterMap(HttpServletRequest request){
        Map<String, Object> resultMap = new HashMap<String, Object>();
        Enumeration em = request.getParameterNames();
        while (em.hasMoreElements()) {
           String name = (String) em.nextElement();
           String value = request.getParameter(name);
           if("".equals(value)){//类型有可能是非字符串
        	   value=null;
           }
           resultMap.put(name,value);
        }
        return resultMap;
    }
	
}
