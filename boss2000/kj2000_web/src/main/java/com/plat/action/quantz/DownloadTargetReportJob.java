package com.plat.action.quantz;

import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import com.plat.service.IDdsScopeService;
import com.plat.util.ConvertUtil;
import com.plat.util.DateUtil;
import com.plat.util.FileUtil;
import com.plat.util.export.ExcelUtil;


public class DownloadTargetReportJob {

    Logger logger = Logger.getLogger(DownloadTargetReportJob.class);
	@Resource
	private ExcelUtil excelUtil;
	@Resource
	private IDdsScopeService ddsScopeService; 

	private static String excelDestPath = "/data/apache-tomcat-7.0.88/temp/Target_Excel";

	
	static {
		String osname = System.getProperty("os.name").toLowerCase();
		boolean isWindows = osname.contains("windows");
		if (isWindows) {// windows
			excelDestPath = "F:\\Target_Excel";
		}
	}
	
	
	public void downloadTargetReport1() {
		String time = DateUtil.getYestodayTimeString();
		logger.info("*****下载指标报表任务开始*****");
		try {
			File file = new File("E:\\养生方案导入模板.xlsx");
			if(file==null || !file.exists()){
				logger.error("文件不存在");
				return;
			}
			//上传文件
			String filePath = FileUtil.saveFile(file);
			logger.info("filePath="+filePath);
		} catch (Exception e) {
			logger.error(e);
		}
		
		logger.info("****下载指标报表任务结束*****");
	}
	
	
	public void downloadTargetReport() {
		String time = DateUtil.getYestodayTimeString();
		logger.info("*****下载指标报表任务开始*****");
		Map<String,String> configMap = new HashMap<String,String>();
		//最近一天内，状态为1的
		configMap.put("startDate", time);
		configMap.put("process_status", "1");
		List<Map<String,Object>> taskMaps = ddsScopeService.getTargetReportTaskConfig(configMap);
		if(taskMaps!=null && taskMaps.size()>0){
			for(Map<String,Object> task:taskMaps){
				String query_json = task.get("query_json").toString();
				String target_report_task_config_id = task.get("target_report_task_config_id").toString();
				Map<String,String> queryParam = (Map<String, String>) ConvertUtil.jsonstr2map(query_json);
				try {
					File file = dealTargetReportTask(queryParam);
					if(file==null || !file.exists()){
						logger.error("文件不存在");
						continue;
					}
					//上传文件
					String filePath = FileUtil.saveFile(file);
					//保存文件路径
					updateTargetReportTaskConfig(configMap,target_report_task_config_id, filePath);
				} catch (Exception e) {
					logger.error(e);
				}
			}
		}
		
		logger.info("****下载指标报表任务结束*****");
	}



	private void updateTargetReportTaskConfig(Map<String, String> configMap,
			String target_report_task_config_id, String filePath) {
		configMap.put("file_path", filePath);
		configMap.put("process_status", "10");
		configMap.put("process_desc", "已生成");
		configMap.put("target_report_task_config_id", target_report_task_config_id);
		configMap.put("update_date", DateUtil.getCurrentTime());
		ddsScopeService.updateTargetReportTaskConfig(configMap);
	}
    


	private File dealTargetReportTask(Map<String, String> map)
			throws Exception {
		List<Map<String,Object>> ddsList = null;
		String table_type = map.get("table_type");
		String[] name = null;
		String[] field = null;
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		String sheetName = "列表";
		String headerName = "";
		if("1".equals(table_type)){
			ddsList = ddsScopeService.getDdsScope(map);
			name = new String[]{"中度异常指标名","检测异常数","总检测数","占比(%)"};
			field =new String[]{"another_name","e_count","t_count","percent"};	
			headerName = "异常指标占比";
		}else if("2".equals(table_type)){
			if("1".equals(map.get("granularity_scope"))){
				ddsList = ddsScopeService.getDdsScopeDayTrend(map);
				headerName = "异常指标趋势-日";
			}else{
				ddsList = ddsScopeService.getDdsScopeMonthTrend(map);
				headerName = "异常指标趋势-月";
			}
			name = new String[]{"中度异常指标名","日期","检测异常数","总检测数","占比(%)"};
			field =new String[]{"another_name","inspect_day","e_count","t_count","percent"};	
		}else if("3".equals(table_type)){
			
			ddsList = ddsScopeService.getDdsScope(map);
			map.put("gender", "0");
			map.put("limit", "");
			List<Map<String,Object>> w_ddsList = ddsScopeService.getDdsScope(map);
			Map<String,Map<String,Object>> w_ddsMap = changeList2Map(w_ddsList);
			map.put("gender", "1");
			List<Map<String,Object>> m_ddsList = ddsScopeService.getDdsScope(map);
			Map<String,Map<String,Object>> m_ddsMap = changeList2Map(m_ddsList);
			for(int i=0;i<ddsList.size();i++){
				Map<String,Object> targetMap = ddsList.get(i);
				String target_id = targetMap.get("target_id").toString();
				getGenderDdsScore(w_ddsMap, targetMap, target_id, "w_");
				getGenderDdsScore(m_ddsMap, targetMap, target_id, "m_");
			}
			headerName = "异常指标性别差异";
			name = new String[]{"中度异常指标名","男性检测异常数","男性总检测数","男性异常占比(%)","女性检测异常数","女性总检测数","女性异常占比(%)","总检测异常数","总检测数","总异常占比(%)"};
			field =new String[]{"another_name","m_e_count","m_t_count","m_percent","w_e_count","w_t_count","w_percent","e_count","t_count","percent"};	
		}else if("4".equals(table_type)){
			ddsList = ddsScopeService.getBasicDdsScore(map);
			name = new String[]{"中度异常指标名","设备归属","设备SN","日期","性别","异常检测数","总检测数"};
			field =new String[]{"another_name","company_name","sn_num","inspect_day","sex","e_count","t_count"};	
			headerName = "指标基础数据";
		}
		HSSFWorkbook workBook = excelUtil.exportExcel(ddsList, name, field, mergeFields, hiddenFields, 3, 1, sheetName, headerName);
		String path =excelDestPath+File.separator+DateUtil.getCurrentDate()+File.separator;
		File dirPath = new File(path);
		if(!dirPath.exists()){
			dirPath.mkdir();
		}
		String fileName = headerName+"_"+DateUtil.getCurrentTimeWithMS()+".xls";
		logger.info("path="+path+fileName);
		File file = new File(path+fileName);
		FileOutputStream out = new FileOutputStream(file);//要输出的文件名字
		workBook.write(out);//写出文件
		out.flush();
		out.close();
		workBook.close();
		return file;
	}
    


	private void getGenderDdsScore(Map<String, Map<String, Object>> w_ddsMap,
			Map<String, Object> targetMap, String target_id, String flag) {
		Map<String,Object> w_map = w_ddsMap.get(target_id);
		getTargetDdsScore(targetMap, flag, w_map, "e_count","0");
		getTargetDdsScore(targetMap, flag, w_map, "t_count","0");
		getTargetDdsScore(targetMap, flag, w_map, "percent","0.000");
	}


	private void getTargetDdsScore(Map<String, Object> targetMap, String flag,
			Map<String, Object> w_map, String id,String defaultValue) {
		String value =defaultValue;
		if(w_map!=null){
			value = w_map.get(id).toString();
		}
		targetMap.put(flag+id, value);
	}
	
	
	
	
	private Map<String,Map<String,Object>> changeList2Map(List<Map<String,Object>> list){
		Map<String,Map<String,Object>> rmap = new HashMap<String,Map<String,Object>>();
		for(Map<String,Object> map:list){
			String targetId = map.get("target_id").toString();
			rmap.put(targetId, map);
		}
		return rmap;
	}
}
