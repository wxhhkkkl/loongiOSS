package com.plat.util.export;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * 默认导出Excel文件对象
 */
public class DefaultExcelWriterUtil<T> extends ExcelWriterUtil {
	// 标题与bean属性名对应关系
	private LinkedHashMap<String, String> titleBeanAttrMap;
	// 数据集合
	private List<T> listData;
	// 标题样式
	private HSSFCellStyle titleStyle;
	// 每一列样式key为T的属性名value为样式
	private Map<String, HSSFCellStyle> columnStyle;
	// 导出行号(默认顶行)
	private int rowNum = 0;
	// 导出列号(默认最左侧)
	private int columnNum = 0;
	
	private int commonWidth = 20;
	private int channelWidth = 15;
	

	public DefaultExcelWriterUtil(OutputStream out) {
		super(out);
		titleStyle = getHeadStyle();
	}
	

	public DefaultExcelWriterUtil(OutputStream out, HSSFWorkbook workbook,
			HSSFSheet sheet) {
		super(out,workbook,sheet);
		titleStyle = getStyle();
	}


	private HSSFCellStyle getHeadStyle() {
		HSSFCellStyle headerStyle = this.getWorkbook().createCellStyle();
		headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		headerStyle.setFillBackgroundColor(HSSFColor.BLUE_GREY.index);
		HSSFFont bold = this.getWorkbook().createFont();
		bold.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		bold.setColor(HSSFColor.WHITE.index);
		headerStyle.setFont(bold);

		return headerStyle;
	}
	
	private HSSFCellStyle getStyle() {
		// 创建单元格样式
		HSSFCellStyle cellStyle = this.getWorkbook().createCellStyle();

		// 指定单元格居中对齐
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		// 指定单元格垂直居中对齐
		cellStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

		// 指定当单元格内容显示不下时自动换行
		cellStyle.setWrapText(true);

		// 设置单元格字体
		HSSFFont font = this.getWorkbook().createFont();
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontName("宋体");
		font.setFontHeight((short) 200);
		cellStyle.setFont(font);
		return cellStyle;
	}

	/**
	 * 导出数据
	 */
	public void exportData() throws Exception {
		if (titleBeanAttrMap == null || titleBeanAttrMap.isEmpty()) {
			throw new Exception("导出数据标题为空");
		}
		if (listData == null || listData.isEmpty()) {
			throw new Exception("导出数据为空");
		}
		// 生成标题
		this.createRow(rowNum++);
		int titleColumnNum = columnNum;
		for (String title : titleBeanAttrMap.keySet()) {
			this.setCell(titleColumnNum++, title, titleStyle);
		}
		// 生成数据
		for (T data : listData) {
			this.createRow(rowNum++);// 新增行
			if (data != null) {
				int dataColumnNum = columnNum;
				for (Iterator<String> iterator = titleBeanAttrMap.values().iterator(); iterator
						.hasNext();) {
					String beanAttr = iterator.next();
					if (columnStyle != null && columnStyle.get(beanAttr) != null) {
						this.setCell(dataColumnNum++, BeanUtils.getProperty(data, beanAttr),
								columnStyle.get(beanAttr));
					} else {
						this.setCell(dataColumnNum++, BeanUtils.getProperty(data, beanAttr));
					}
				}
			}
		}
		// 导出
		this.export();
	}
	
	public void exportPeriodData(HSSFWorkbook workbook) throws Exception {
		if (titleBeanAttrMap == null || titleBeanAttrMap.isEmpty()) {
			throw new Exception("导出数据标题为空");
		}
		if (listData == null || listData.isEmpty()) {
			throw new Exception("导出数据为空");
		}
		// 生成标题
		int row=11;
		int column=1;
		this.createRow(row++);
		int titleColumnNum = column;
		for (String title : titleBeanAttrMap.keySet()) {
			this.setCell(titleColumnNum++, title, titleStyle);
		}
		// 生成数据
		for (T data : listData) {
			this.createRow(row++);// 新增行
			if (data != null) {
				int dataColumnNum = column;
				for (Iterator<String> iterator = titleBeanAttrMap.values().iterator(); iterator
						.hasNext();) {
					String beanAttr = iterator.next();
					if (columnStyle != null && columnStyle.get(beanAttr) != null) {
						this.setCell(dataColumnNum++, BeanUtils.getProperty(data, beanAttr),
									columnStyle.get(beanAttr));
					} else {
						this.setCell(dataColumnNum++,workbook, BeanUtils.getProperty(data, beanAttr));
						
					}
				}
				
				
				
			}
		}
		// 导出
		this.export();
	}

	
	/**
	 * 导出数据(通用版)
	 */
	
	public void exportCommonData(HSSFWorkbook workbook,int flag) throws Exception {
		if (titleBeanAttrMap == null || titleBeanAttrMap.isEmpty()) {
			throw new Exception("导出数据标题为空");
		}
		if (listData == null || listData.isEmpty()) {
			throw new Exception("导出数据为空");
		}
		// 生成标题
		int row=11;
		int column=1;
		this.createRow(row++);
		int titleColumnNum = column;
		for (String title : titleBeanAttrMap.keySet()) {
			this.setCell(titleColumnNum++, title, titleStyle);
		}
		int sheetWidth = 0;
		switch(flag){
			case 1:sheetWidth = channelWidth;break;
			case 2:sheetWidth = commonWidth;break;
			case 3:sheetWidth = commonWidth;break;
		}
		
		// 生成数据
		for (T data : listData) {
			this.createRow(row++);// 新增行
			if (data != null) {
				int dataColumnNum = column;
				for (Iterator<String> iterator = titleBeanAttrMap.values().iterator(); iterator
						.hasNext();) {
					String beanAttr = iterator.next();
					if (columnStyle != null && columnStyle.get(beanAttr) != null) {
							this.setCommonCell(dataColumnNum++,workbook,BeanUtils.getProperty(data, beanAttr),
									sheetWidth);
					} else {
						this.setCommonCell(dataColumnNum++,workbook, BeanUtils.getProperty(data, beanAttr),sheetWidth);
						
					}
				}
			}
		}
		// 导出
		this.export();
	}
	
	
	/**
	 * 添加图片
	 * 
	 * @param bytes
	 */
	public void drawPicture(byte[] bytes) {
		int pictureIdx = this.getWorkbook().addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
		Drawing drawing = sheet.createDrawingPatriarch();
		CreationHelper helper = this.getWorkbook().getCreationHelper();
		ClientAnchor anchor = helper.createClientAnchor();
		anchor.setCol1(titleBeanAttrMap.size() + columnNum + 1);
		anchor.setRow1(1);
		Picture pict = drawing.createPicture(anchor, pictureIdx);
		pict.resize(1);
	}

	/**
	 * 添加图片
	 * 
	 * @param bytes
	 */
	public void drawPicture(byte[] bytes, int rowNum, int columnNum) {
		int pictureIdx = this.getWorkbook().addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
		Drawing drawing = sheet.createDrawingPatriarch();
		CreationHelper helper = this.getWorkbook().getCreationHelper();
		ClientAnchor anchor = helper.createClientAnchor();
		anchor.setCol1(rowNum);
		anchor.setRow1(columnNum);
		Picture pict = drawing.createPicture(anchor, pictureIdx);
		pict.resize(1);
	}

	public LinkedHashMap<String, String> getTitleBeanAttrMap() {
		return titleBeanAttrMap;
	}

	public void setTitleBeanAttrMap(LinkedHashMap<String, String> titleBeanAttrMap) {
		this.titleBeanAttrMap = titleBeanAttrMap;
	}

	public List<T> getListData() {
		return listData;
	}

	public void setListData(List<T> listData) {
		this.listData = listData;
	}

	public HSSFCellStyle getTitleStyle() {
		return titleStyle;
	}

	public void setTitleStyle(HSSFCellStyle titleStyle) {
		this.titleStyle = titleStyle;
	}

	public Map<String, HSSFCellStyle> getColumnStyle() {
		return columnStyle;
	}

	public void setColumnStyle(Map<String, HSSFCellStyle> columnStyle) {
		this.columnStyle = columnStyle;
	}

	public int getRowNum() {
		return rowNum;
	}

	public void setRowNum(int rowNum) {
		this.rowNum = rowNum;
	}

	public int getColumnNum() {
		return columnNum;
	}

	public void setColumnNum(int columnNum) {
		this.columnNum = columnNum;
	}


	
}
