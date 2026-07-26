/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:ImportExcel.java 
 * 包名:com.plat.util 
 * 创建日期:2018年12月6日上午4:38:06 
 * Copyright (c) 2018, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.util;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：ImportExcel    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2018年12月6日 上午4:38:06           
 * @version </pre>    
 */
public class ImportExcel {
	
//	public List<ScoreInfo> loadScoreInfo(String xlsPath) throws IOException, BiffException{
//		 
//		//导入已存在的Excel文件，获得只读的工作薄对象
//		        FileInputStream fis=new FileInputStream(xlsPath);
//		        Workbook wk=Workbook.getWorkbook(fis);
//		        //获取第一张Sheet表 
//		        Sheet sheet=wk.getSheet(0);
//		        //获取总行数
//		int rowNum=sheet.getRows();
//		//从数据行开始迭代每一行
//		        for(int i=2;i<rowNum;i++){
//		ScoreInfo info=new ScoreInfo();        
//		//getCell(column,row)，表示取得指定列指定行的单元格（Cell）
//		//getContents()获取单元格的内容，返回字符串数据。适用于字符型数据的单元格
//		//使用实体类封装单元格数据
//		info.setStuName(sheet.getCell(0, i).getContents());
//		            info.setClassName(sheet.getCell(1, i).getContents());
//		            //判断单元格的类型，单元格主要类型LABEL、NUMBER、DATE                    if(sheet.getCell(2,i).getType==CellType.NUMBER){
//		 
//		//转化为数值型单元格
//		NumberCell numCell=(NumberCell)sheet.getCell(2,i);
//		//NumberCell的getValue()方法取得单元格的数值型数据
//		info.setRscore(numCell.getValue());
//		 
//		}
//		if(sheet.getCell(3,i).getType==CellType.NUMBER){
//		NumberCell numCell=(NumberCell)sheet.getCell(3,i);
//		info.setRscore(numCell.getValue);
//		}
//		 
//		if(sheet.getCell(4,i).getType==CellType.DATE){
//		DateCell dateCell=(DateCell)sheet.getCell(4,i);
//		//DateCell的getDate()方法取得单元格的日期型数据
//		info.setDate(dateCell.getDate());
//		}
//		        }
//		        fis.close();
//		        wk.close();
//		}

}
