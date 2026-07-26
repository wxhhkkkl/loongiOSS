package com.plat.action.plat;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.struts2.ServletActionContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.IDeviceService;
   
@Controller
@Scope(value="prototype")   
public class FileUploadAction extends BaseAction { 
   
    private static final long serialVersionUID = 5156288255337069381L; 
   
    @Resource
    private IDeviceService deviceService;
    
    private  String msg; 
    private String contentType; 
    private File docmentFile; 
    private String fileName; 
   
   
    public String upload() throws Exception { 
    	String company_id = this.getHttpServletRequest().getParameter("company_id");
    	List<Map<String, String>> nelist = new ArrayList<Map<String, String>>();
    	msg = "上传失败!";
        if (docmentFile.isFile()) { 
            BufferedInputStream bis = new BufferedInputStream(new FileInputStream(docmentFile));
            HSSFWorkbook workbook = null;
    		try {
    			//处理excel 2007 使用XSSFWorkbook类 XSSFCell
    			workbook = new HSSFWorkbook(bis);
    		} catch (IOException e) {
    			e.printStackTrace();
    		}finally{
    			if(bis != null){
    				bis.close();
    			}
    		}				
    		HSSFSheet sheet = workbook.getSheetAt(0);
    		// 获取到Excel文件中的所有行数
    		int rows = sheet.getPhysicalNumberOfRows();
    		for (int i = 1; i < rows; i++) {
    			// 读取左上端单元格
    			HSSFRow row = sheet.getRow(i);
    			// 行不为空
    			if (row != null) {
    				// 获取到Excel文件中的所有的列
    				int cells = row.getPhysicalNumberOfCells();
    				Map<String, String> map = new HashMap<String, String>();
    				if(cells>=8 ){
    					//company_name  ne_no   ne_simcard_no  ne_imei  ne_model  service_time  online_time  create_user  company_id
    					HSSFCell cell0 = row.getCell(0);
    					HSSFCell cell1 = row.getCell(1);
    					HSSFCell cell2 = row.getCell(2);
    					HSSFCell cell3 = row.getCell(3);
    					HSSFCell cell4 = row.getCell(4);
    					HSSFCell cell5 = row.getCell(5);
    					HSSFCell cell6 = row.getCell(6);
    					HSSFCell cell7 = row.getCell(7);
    					map.put("company_name", this.getValue(cell0));
    					map.put("ne_no", this.getValue(cell1));
    					map.put("ne_simcard_no", this.getValue(cell2));
    					map.put("ne_imei", this.getValue(cell3));
    					map.put("ne_model", this.getValue(cell4));
    					map.put("service_time", this.getValue(cell5));
    					map.put("online_time", this.getValue(cell6));
    					map.put("create_user", this.getValue(cell7));
    					map.put("company_id", company_id);
    					nelist.add(map);
    				}
    			}
    		}
    		int count = nelist.size();
    		if(count > 0){
    			msg = deviceService.importNeBatch(nelist);
    		}
        } 
        HttpServletResponse response = ServletActionContext.getResponse(); 
        response.setContentType("text/html;charset=UTF-8"); 
        return "none"; 
    } 
   
    public String getFileName() { 
        return fileName; 
    } 
   
    public void setFileName(String fileName) { 
        this.fileName = fileName; 
    } 
   
    // since we are using <s:file name="upload" .../> the file name will be 
    // obtained through getter/setter of <file-tag-name>FileName 
    public String getUploadFileName() { 
        return fileName; 
    } 
   
    public void setUploadFileName(String fileName) { 
        this.fileName = fileName; 
    } 
   
    // since we are using <s:file name="upload" ... /> the content type will be 
    // obtained through getter/setter of <file-tag-name>ContentType 
    public String getUploadContentType() { 
        return contentType; 
    } 
   
    public void setUploadContentType(String contentType) { 
        this.contentType = contentType; 
    } 
   
    // since we are using <s:file name="upload" ... /> the File itself will be 
    // obtained through getter/setter of <file-tag-name> 
    public File getUpload() { 
        return docmentFile; 
    } 
   
    public void setUpload(File docmentFile) { 
        this.docmentFile = docmentFile; 
    } 
   
    public String getMsg() { 
        return msg; 
    } 
   
    public void setMsg(String msg) { 
        this.msg = msg; 
    } 
   
    public String getContentType() { 
        return contentType; 
    } 
   
    public void setContentType(String contentType) { 
        this.contentType = contentType; 
    } 
   
    public File getDocmentFile() { 
        return docmentFile; 
    } 
   
    public void setDocmentFile(File docmentFile) { 
        this.docmentFile = docmentFile; 
    } 
    
  //解决excel类型问题，获得数值
  	public  String getValue(Cell cell) {
	  		String value = "";
	  		if(null==cell){
	  			return value;
	  		}
	  		switch (cell.getCellType()) {
	  	 	//数值型
	    		case Cell.CELL_TYPE_NUMERIC:
	    			if (HSSFDateUtil.isCellDateFormatted(cell)) {
	  			    //如果是date类型则 ，获取该cell的date值
	    				Date date = HSSFDateUtil.getJavaDate(cell.getNumericCellValue());
	    				SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	  			    value = format.format(date);;
	    			}else {// 纯数字
	    				BigDecimal big=new BigDecimal(cell.getNumericCellValue());
	    				value = big.toString();
	    				//解决1234.0  去掉后面的.0
	    				if(null!=value&&!"".equals(value.trim())){
	    				     String[] item = value.split("[.]");
	    				     if(1<item.length&&"0".equals(item[1])){
	    				    	 value=item[0];
	    				     }
	    				}
	    			}
	    			break;
	    			//字符串类型 
	    		case Cell.CELL_TYPE_STRING:
	    			value = cell.getStringCellValue().toString();
	    			break;
	    		// 公式类型
	    		case Cell.CELL_TYPE_FORMULA:
	    			//读公式计算值
	    			value = String.valueOf(cell.getNumericCellValue());
	    			if (value.equals("NaN")) {// 如果获取的数据值为非法值,则转换为获取字符串
	    				value = cell.getStringCellValue().toString();
	    			}
	    			break;
	    		// 布尔类型
	    		case Cell.CELL_TYPE_BOOLEAN:
	    			value = " "+ cell.getBooleanCellValue();
	    			break;
	    		// 空值
	    		case Cell.CELL_TYPE_BLANK: 
	    			value = "";
	    			break;
	    		// 故障
	    		case Cell.CELL_TYPE_ERROR: 
	    			value = "";
	    			break;
	    		default:
	    			value = cell.getStringCellValue().toString();
	  	}
	  	if("null".endsWith(value.trim())){
	  		value="";
	  	}
	    return value;
  	}
       
}