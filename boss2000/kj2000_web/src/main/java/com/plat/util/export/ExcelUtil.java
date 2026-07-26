package com.plat.util.export;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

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
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.util.AreaUtil;
import com.plat.util.ConvertUtil;
import com.plat.util.TariffPackageUtil;
import com.plat.util.XTBMUtil;

import java.util.Arrays;

@Controller
@Scope(value="prototype")
public class ExcelUtil {

	@Resource
	private XTBMUtil xTBMUtil;
	@Resource
	private TariffPackageUtil tariffPackageUtil;
	@Resource
	private AreaUtil areaUtil;
	
	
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
	public HSSFWorkbook exportExcel(List<Map<String, Object>> list,
			String[] columnNames,String[] columnFields,String[] mergeFields,String[] hiddenFields,
			Integer colSplit,Integer rowSplit,String sheetName,String headerName){
		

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
				    value = ConvertUtil.conertTOstring(map.get(fields));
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
					}else if("rent_status".equalsIgnoreCase(fields)){
						transVaule = xTBMUtil.rent_status_render(value);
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
			sheet.setColumnWidth(col, columnWidths[col]*256+450);
			if(columnWidths[col]==0){
				sheet.setColumnHidden(col, true);
			}
		}
		return workBook;
 
	}
}