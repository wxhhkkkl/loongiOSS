package com.plat.util.export;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.apache.commons.collections.map.ListOrderedMap;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;

import com.alibaba.druid.util.StringUtils;
import com.plat.util.DateUtil;
import com.plat.util.NumberValidationUtils;

/**
 * 生成导出Excel文件对象
 */

public class ExcelWriterUtil {
	
	
	// 设置cell编码解决中文高位字节截断
	private static short XLS_ENCODING = HSSFCell.ENCODING_UTF_16;

	// 定制浮点数格式
	private static String NUMBER_FORMAT = "#,##0.00";

	// 定制日期格式
	private static String DATE_FORMAT = "m/d/yy"; // "m/d/yy h:mm"

	private OutputStream out = null;

	private HSSFWorkbook workbook = null;

	protected HSSFSheet sheet = null;

	private HSSFRow row = null;

	public ExcelWriterUtil() {
	}

	/**
	 * 初始化Excel
	 * 
	 */
	public ExcelWriterUtil(OutputStream out) {
		this.out = out;
		this.workbook = new HSSFWorkbook();
		this.sheet = workbook.createSheet();
	}
	
	public ExcelWriterUtil(OutputStream out,HSSFWorkbook workbook,HSSFSheet sheet) {
		this.out = out;
		this.workbook = workbook;
		this.sheet = sheet;
	}

	/**
	 * 导出Excel文件
	 * 
	 * @throws IOException
	 */
	public void export() throws FileNotFoundException, IOException {
		try {
			workbook.write(out);
			out.flush();
			out.close();
		} catch (FileNotFoundException e) {
			throw new IOException(" 生成导出Excel文件出错! ", e);
		} catch (IOException e) {
			throw new IOException(" 写入Excel文件出错! ", e);
		}

	}

	/**
	 * 增加一行
	 * 
	 * @param index
	 *            行号
	 */
	public void createRow(int index) {
		this.row = this.sheet.createRow(index);
	}

	/**
	 * 获取单元格的值
	 * 
	 * @param index
	 *            列号
	 */
	public String getCell(int index) {
		HSSFCell cell = this.row.getCell((short) index);
		String strExcelCell = "";
		if (cell != null) { // add this condition
			// judge
			switch (cell.getCellType()) {
			case HSSFCell.CELL_TYPE_FORMULA:
				strExcelCell = "FORMULA ";
				break;
			case HSSFCell.CELL_TYPE_NUMERIC: {
				strExcelCell = String.valueOf(cell.getNumericCellValue());
			}
				break;
			case HSSFCell.CELL_TYPE_STRING:
				strExcelCell = cell.getStringCellValue();
				break;
			case HSSFCell.CELL_TYPE_BLANK:
				strExcelCell = "";
				break;
			default:
				strExcelCell = "";
				break;
			}
		}
		return strExcelCell;
	}

	/**
	 * 设置单元格
	 * 
	 * @param index
	 *            列号
	 * @param value
	 *            单元格填充值
	 */
	public void setCell(int index, int value) {
		HSSFCell cell = this.row.createCell((short) index);
		cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
		cell.setCellValue(value);
	}

	/**
	 * 设置单元格
	 * 
	 * @param index
	 *            列号
	 * @param value
	 *            单元格填充值
	 */
	public void setCell(int index, double value) {
		HSSFCell cell = this.row.createCell((short) index);
		
		HSSFCellStyle cellStyle = workbook.createCellStyle(); // 建立新的cell样式
		HSSFDataFormat format = workbook.createDataFormat();
		cellStyle.setDataFormat(format.getFormat(NUMBER_FORMAT)); // 设置cell样式为定制的浮点数格式
		cell.setCellStyle(cellStyle); // 设置该cell浮点数的显示格式
		cell.setCellValue(value);
		
	}
	
	
	public void setCell(int index,HSSFWorkbook work, String value) {
		
		HSSFCell cell = this.row.createCell(index);
		sheet.setColumnWidth(index, 20 * 256);  //设置列宽，20个字符宽
		if(value !=null && Pattern.matches("^\\d{4}(\\-|\\//|\\.)\\d{1,2}\\1\\d{1,2}$",value)){
			HSSFCellStyle cellstyle = work.createCellStyle();
			cellstyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			cell.setCellStyle(cellstyle);
			cell.setCellValue(value);
		}else if(StringUtils.isEmpty(value)){
			value="0";
			cell.setCellValue(value);
		}else if(value.contains("area")){
			HSSFCellStyle cellstyle = work.createCellStyle();
			String province=value.substring(0, value.length()-4);
			cell.setCellValue(province);
			cellstyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			cell.setCellStyle(cellstyle);
		}else if(NumberValidationUtils.isWholeNumber(value)||NumberValidationUtils.isDecimal(value)){
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(value));
		}else if(value.contains("%")){
			double num = Double.valueOf(value.substring(0, value.length()-1));
			cell.setCellValue(num/100);
			HSSFCellStyle cellstyle = work.createCellStyle();
			cellstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00%"));
			cell.setCellStyle(cellstyle);
		}else{
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(value);
		}
		
	}

	
	public void setCommonCell(int index,HSSFWorkbook work, String value,int width) {
		
		HSSFCell cell = this.row.createCell(index);
		sheet.setColumnWidth(index, width * 256);  //设置列宽，20个字符宽
		
		if(StringUtils.isEmpty(value)){
			value="0";
		}
		if(value !=null && (value.indexOf("this is ad")!=-1)){
			HSSFCellStyle cellstyle = work.createCellStyle();
			cellstyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			String valueTemp = value.substring(0, value.length()-10);
			cell.setCellStyle(cellstyle);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(valueTemp);
		}else if(Pattern.matches("^\\d{4}(\\-|\\//|\\.)\\d{1,2}\\1\\d{1,2}$",value)){
			HSSFCellStyle cellstyle = work.createCellStyle();
			cellstyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			cell.setCellStyle(cellstyle);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(value);
		}else if(NumberValidationUtils.isWholeNumber(value)||NumberValidationUtils.isDecimal(value)){
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(value));
		}else if(value.indexOf("%")!=-1){
			double num = Double.valueOf(value.substring(0, value.length()-1));
			HSSFCellStyle cellStyle = work.createCellStyle();
			cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00%"));
			cell.setCellStyle(cellStyle);
			cell.setCellValue(num/100);
			//cell.setCellValue(value);
		}else{
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(value);
		}
		
	}

	/**
	 * 设置单元格
	 * 
	 * @param index
	 *            列号
	 * @param value
	 *            单元格填充值
	 */
	public void setCell(int index, String value) {
		HSSFCell cell = this.row.createCell(index);
		if(StringUtils.isEmpty(value)){
			value="0";
		}
		if(NumberValidationUtils.isWholeNumber(value)||NumberValidationUtils.isDecimal(value)){
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(value));
		}else{
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(value);
		}
	
	}
	
	

	/**
	 * 设置单元格
	 * 
	 * @param index
	 *            列号
	 * @param value
	 *            单元格填充值
	 */
	public void setCell(int index, String value, HSSFCellStyle style) {
		HSSFCell cell = this.row.createCell((short) index);
		
		if(NumberValidationUtils.isWholeNumber(value)||NumberValidationUtils.isDecimal(value)){
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(value));
			cell.setCellStyle(style);
		}else{
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			// cell.setEncoding(XLS_ENCODING);
			cell.setCellValue(value);
			cell.setCellStyle(style);
		}
		
	}
	
	/**
	 * 设置单元格
	 * 
	 * @param index
	 *            列号
	 * @param value
	 *            单元格填充值
	 */
	public void setCell(int index, String value, HSSFCellStyle style,String beanAttr) {
		HSSFCell cell = this.row.createCell((short) index);
		
		if(NumberValidationUtils.isWholeNumber(value)||NumberValidationUtils.isDecimal(value)){
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(value));
			cell.setCellStyle(style);
		}else{
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			// cell.setEncoding(XLS_ENCODING);
			cell.setCellValue(value);
			cell.setCellStyle(style);
		}
		
	}

	/**
	 * 设置单元格
	 * 
	 * @param index
	 *            列号
	 * @param value
	 *            单元格填充值
	 */
	public void setCell(int index, Calendar value) {
		HSSFCell cell = this.row.createCell((short) index);
		// cell.setEncoding(XLS_ENCODING);
		cell.setCellValue(value.getTime());
		HSSFCellStyle cellStyle = workbook.createCellStyle(); // 建立新的cell样式
		cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat(DATE_FORMAT)); // 设置cell样式为定制的日期格式
		cell.setCellStyle(cellStyle); // 设置该cell日期的显示格式
	}

	public void setOut(OutputStream out) {
		this.out = out;
	}

	public HSSFWorkbook getWorkbook() {
		return workbook;
	}
	
	
	
	public void createTouchTitle(int number,HSSFWorkbook workbook,HSSFSheet sheet) {
		
		HSSFCellStyle cellStyle = cellStyle(workbook);
		
		// 设置列头
		HSSFRow row = sheet.createRow(10);

		HSSFCell cell0 = row.createCell(3);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("触达(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10 , 3,number+2));
		

		HSSFCell cell1 = row.createCell(number+3);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达 (%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, number+3,number*2+2));
	}

	public void createSumTitle(int number, HSSFWorkbook workbook,HSSFSheet sheet) {

		HSSFCellStyle cellStyle = cellStyle(workbook);

		// 设置列头
		HSSFRow row = sheet.createRow(10);

		HSSFCell cell0 = row.createCell(6);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("触达(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 6, number + 5));

		HSSFCell cell1 = row.createCell(number + 6);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达(%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, number + 6,number * 2 + 5));
	}

	public void createPlaySumTitle(int number, HSSFWorkbook workbook,HSSFSheet sheet) {

		HSSFCellStyle cellStyle = cellStyle(workbook);

		// 设置列头
		HSSFRow row = sheet.createRow(10);

		HSSFCell cell0 = row.createCell(5);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("触达(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 5, number + 4));

		HSSFCell cell1 = row.createCell(number + 5);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达(%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, number + 5,number * 2 + 4));
	}
	

	public void createTitle(int number,HSSFWorkbook workbook,HSSFSheet sheet) {
		
		HSSFCellStyle cellStyle = cellStyle(workbook);
		
		// 设置列头
		HSSFRow row = sheet.createRow(10);

		HSSFCell cell0 = row.createCell(3);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("曝光"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10 ,3,number+2));
		

		HSSFCell cell1 = row.createCell(number+3);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达 1+(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, number+3,number*2+2));
		
		HSSFCell cell2 = row.createCell(2*number+3);
		cell2.setCellStyle(cellStyle);
		cell2.setCellValue(new HSSFRichTextString("触达 1+(%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 2*number+3,number*3+2));
		
		HSSFCell cell3 = row.createCell(3*number+3);
		cell3.setCellStyle(cellStyle);
		cell3.setCellValue(new HSSFRichTextString("频次"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 3*number+3,number*4+2));
	}
	
	public void createChannelTitle(int number,HSSFWorkbook workbook,HSSFSheet sheet) {
		
		HSSFCellStyle cellStyle = cellStyle(workbook);
		// 设置列头
		HSSFRow row = sheet.createRow(10);
		HSSFCell cell0 = row.createCell(3);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("曝光"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10 ,3,number+2));
		

		HSSFCell cell1 = row.createCell(number+3);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达 1+(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, number+3,number*2+2));
		
		HSSFCell cell2 = row.createCell(2*number+3);
		cell2.setCellStyle(cellStyle);
		cell2.setCellValue(new HSSFRichTextString("触达 1+(%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 2*number+3,number*3+2));
		
		HSSFCell cell3 = row.createCell(3*number+3);
		cell3.setCellStyle(cellStyle);
		cell3.setCellValue(new HSSFRichTextString("频次"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 3*number+3,number*4+2));
	}
	
	public void createDayTitle(int number,HSSFWorkbook workbook,HSSFSheet sheet) {
		
		HSSFCellStyle cellStyle = cellStyle(workbook);
		// 设置列头
		HSSFRow row = sheet.createRow(10);
		HSSFCell cell0 = row.createCell(2);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("曝光"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10 ,2,number+1));
		

		HSSFCell cell1 = row.createCell(number+2);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达 1+(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, number+2,number*2+1));
		
		HSSFCell cell2 = row.createCell(2*number+2);
		cell2.setCellStyle(cellStyle);
		cell2.setCellValue(new HSSFRichTextString("触达 1+(%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 2*number+2,number*3+1));
		
		HSSFCell cell3 = row.createCell(3*number+2);
		cell3.setCellStyle(cellStyle);
		cell3.setCellValue(new HSSFRichTextString("频次"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, 3*number+2,number*4+1));
	}

	
	public void createCommonTitle(int number,int touchN,HSSFWorkbook workbook,HSSFSheet sheet,String flag) {
		
		HSSFCellStyle cellStyle = cellStyle(workbook);
		// 设置列头
		HSSFRow row = sheet.createRow(10);
		HSSFCell cell0 = row.createCell(3);
		cell0.setCellStyle(cellStyle);
		cell0.setCellValue(new HSSFRichTextString("曝光"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10 ,3,number+2));
		

		HSSFCell cell1 = row.createCell(number+3);
		cell1.setCellStyle(cellStyle);
		cell1.setCellValue(new HSSFRichTextString("触达 1+(000)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10, (number+2)+1,(number+2)+1+number*touchN-1));
		
		HSSFCell cell2 = row.createCell((number+2)+1+number*touchN);
		cell2.setCellStyle(cellStyle);
		cell2.setCellValue(new HSSFRichTextString("触达 1+(%)"));
		sheet.addMergedRegion(new CellRangeAddress(10, 10,(number+2)+1+number*touchN,(number+2)+1+number*touchN+number*touchN-1));
		if("channel".equals(flag) || "day".equals(flag)){
			HSSFCell cell3 = row.createCell((number+2)+1+number*touchN+number*touchN);
			cell3.setCellStyle(cellStyle);
			cell3.setCellValue(new HSSFRichTextString("频次"));
			sheet.addMergedRegion(new CellRangeAddress(10, 10, (number+2)+1+number*touchN+number*touchN,(number+2)+1+number*touchN+number*touchN+number-1));
		}
		
		
	}

	private HSSFCellStyle cellStyle(HSSFWorkbook workbook) {
		// 创建单元格样式
		HSSFCellStyle cellStyle = workbook.createCellStyle();
		// 指定单元格居中对齐
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		// 指定单元格垂直居中对齐
		cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		// 指定当单元格内容显示不下时自动换行
		cellStyle.setWrapText(true);

		// 设置单元格字体
		HSSFFont font = workbook.createFont();
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontName("宋体");
		font.setFontHeight((short) 200);
		cellStyle.setFont(font);
		return cellStyle;
	}

	public void createSimple(Map<String, String> params,HSSFWorkbook workbook, HSSFSheet sheet) {
		
		// 设置列头
		List<String> list=new ArrayList<String>();
		list.add("已选日期");
		list.add("已选时段");
		list.add("已选媒体");
		list.add("已选企业主");
		list.add("已选广告版本");
		if("task".equals(params.get("flag"))|| "img".equals(params.get("mark")) || "playtask".equals(params.get("flag"))){
			list.add(params.get("startdateStr")+" - "+params.get("enddateStr"));
			
		}else{
			list.add(params.get("Startdate")+"-01"+" - "+
				DateUtil.format(DateUtil.getLastDayOfMonth(params.get("Enddate").toString()), "yyyy-MM-dd"));
		}
		list.add(params.get("Starttime")+" - "+params.get("Endtime"));
		list.add("优朋OTV");
		if(params.get("adverno")!=""){
			list.add(params.get("adverno"));
		}else{
			list.add("全部");
		}
		if(params.get("amid")!=""){
			list.add(params.get("amid"));
		}else{
			list.add("全部");
		}
		sheet.setColumnWidth(1, 20 * 256);  //设置列宽，20个字符宽
		
		for (int i = 3; i <= 7; i++) {
			HSSFRow row = sheet.createRow(i);
			for (int j = 1; j <= 1; j++) {
				this.setCell(j,row, list.get(i-3));
				this.setCell(j+1,row,list.get(i+2));
			}
		}
	}
	
	public void createTouchSimple(Map<String, String> params,HSSFWorkbook workbook, HSSFSheet sheet) {
		
		// 设置列头
		List<String> list=new ArrayList<String>();
		list.add("已选日期");
		list.add("已选媒体");
		list.add("已选企业主");
		list.add("已选广告版本");
		if("task".equals(params.get("flag"))|| "img".equals(params.get("mark"))){
			list.add(params.get("startdateStr")+" - "+params.get("enddateStr"));
			
		}else{
			list.add(params.get("Startdate")+"-01"+" - "+
					DateUtil.format(DateUtil.getLastDayOfMonth(params.get("Enddate").toString()), "yyyy-MM-dd"));
		}
		
		list.add("优朋OTV");
		if(params.get("adverno")!=""){
			list.add(params.get("adverno"));
		}else{
			list.add("全部");
		}
		if(params.get("amid")!=""){
			list.add(params.get("amid"));
		}else{
			list.add("全部");
		}
		sheet.setColumnWidth(1, 20 * 256);  //设置列宽，20个字符宽
		sheet.setColumnWidth(2, 20 * 256);  //设置列宽，20个字符宽
		for (int i = 2; i <=5; i++) {
			HSSFRow row = sheet.createRow(i);
			for (int j = 1; j <= 1; j++) {
				this.setCell(j,row, list.get(i-2));
				this.setCell(j+1,row,list.get(i+2));
			}
		}
	}
	


   public void createSumSimple(Map<String, String> params,HSSFWorkbook workbook, HSSFSheet sheet) {
		
		// 设置列头
		List<String> list=new ArrayList<String>();
		list.add("已选日期");
		list.add("已选媒体");
		list.add("已选企业主");
		list.add("已选广告版本");
		if("task".equals(params.get("flag")) || "playtask".equals(params.get("flag")) || "img".equals(params.get("mark"))){
			list.add(params.get("startdateStr")+" - "+params.get("enddateStr"));
			
		}else{
			list.add(params.get("Startdate")+"-01"+" - "+
					DateUtil.format(DateUtil.getLastDayOfMonth(params.get("Enddate").toString()), "yyyy-MM-dd"));
		}
		list.add("优朋OTV");
		if(params.get("adverno")!=""){
			list.add(params.get("adverno"));
		}else{
			list.add("全部");
		}
		if(params.get("amid")!=""){
			list.add(params.get("amid"));
		}else{
			list.add("全部");
		}
		
		
		sheet.setColumnWidth(1, 20 * 256);  //设置列宽，20个字符宽
		sheet.setColumnWidth(2, 20 * 256);  //设置列宽，20个字符宽
		sheet.setColumnWidth(3, 20 * 256);  //设置列宽，20个字符宽
		for (int i = 2; i <=5; i++) {
			HSSFRow row = sheet.createRow(i);
			for (int j = 1; j <= 1; j++) {
				this.setCell(j,row, list.get(i-2));
				this.setCell(j+1,row,list.get(i+2));
			}
		}
	}
   
   public void createSumAreaSimple(Map<String, String> params,
			HSSFWorkbook workbook2, HSSFSheet sheet2) {
	// 设置列头
			List<String> list=new ArrayList<String>();
			list.add("已选日期");
			list.add("已选媒体");
			list.add("已选企业主");
			list.add("已选广告版本");
			list.add("已选省份");
			if("task".equals(params.get("flag")) || "playtask".equals(params.get("flag")) || "img".equals(params.get("mark"))){
				list.add(params.get("startdateStr")+" - "+params.get("enddateStr"));
				
			}else{
				list.add(params.get("Startdate")+" - "+
						DateUtil.format(DateUtil.getLastDayOfMonth(params.get("Enddate").toString()), "yyyy-MM-dd"));
			}
			list.add("优朋OTV");
			if(params.get("adverno")!=""){
				list.add(params.get("adverno"));
			}else{
				list.add("全部");
			}
			if(params.get("amid")!=""){
				list.add(params.get("amid"));
			}else{
				list.add("全部");
			}
			if(params.get("provinceid")!="" && params.get("provinceid").split(";").length<39){
				list.add(params.get("provinceid"));
			}else{
				list.add("全部");
			}
			
			
			sheet.setColumnWidth(1, 20 * 256);  //设置列宽，20个字符宽
			sheet.setColumnWidth(2, 20 * 256);  //设置列宽，20个字符宽
			sheet.setColumnWidth(3, 20 * 256);  //设置列宽，20个字符宽
			for (int i = 2; i <=6; i++) {
				HSSFRow row = sheet.createRow(i);
				for (int j = 1; j <= 1; j++) {
					this.setCell(j,row, list.get(i-2));
					this.setCell(j+1,row,list.get(i+3));
				}
			}
		
	}
	
public void createChannelSimple(Map<String, String> params,HSSFWorkbook workbook, HSSFSheet sheet,int flag) {

		
		// 设置列头
		List<String> list=new ArrayList<String>();
		
		ListOrderedMap header = new ListOrderedMap();
		if("task".equals(params.get("flag")) || "img".equals(params.get("mark"))){
			header.put("已选日期", params.get("startdateStr")+" - "+params.get("enddateStr"));
			
		}else{
			header.put("已选日期", params.get("startdate")+" - "+params.get("enddate"));
		}
		
		header.put("已选媒体", "优朋OTV");
		//header.put("已选目标观众", params.get("touch"));
		header.put("已选企业主", params.get("adverno"));
		header.put("已选广告版本",params.get("amid"));
		if(flag==1){
			header.put("已选广告频道", params.get("channelid"));
			sheet.setColumnWidth(1, 20 * 256);  //设置列宽，20个字符宽
			sheet.setColumnWidth(2, 20 * 256);  //设置列宽，20个字符宽
		}else if(flag==2){
			header.put("已选省份", params.get("provinceid"));
			sheet.setColumnWidth(1, 20 * 256);  //设置列宽，20个字符宽
			sheet.setColumnWidth(2, 20 * 256);  //设置列宽，20个字符宽
		}
		int i = 3;
		Iterator keys = header.keySet().iterator();
		while(keys.hasNext()){
			Object key = keys.next();
			Object value = header.get(key);
			HSSFRow row = sheet.createRow(i);
			this.setCell(1,row, key.toString());
			this.setCell(2,row, value.toString());
			i++;
		}


	}

	public void setCell(int index,HSSFRow row ,String value) {
	HSSFCell cell = row.createCell(index);
	cell.setCellType(HSSFCell.CELL_TYPE_STRING);
	// cell.setEncoding(XLS_ENCODING);
	cell.setCellValue(value);
}

	

}
