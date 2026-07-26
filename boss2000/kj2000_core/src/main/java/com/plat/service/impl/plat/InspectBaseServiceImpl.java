package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.plat.dao.IReportDao;
import com.plat.model.plat.Customer;
import com.plat.model.plat.InspectResultFirstView;
import com.plat.model.plat.PlatInspectBase;
import com.plat.service.plat.InspectBaseService;


@Service
public class InspectBaseServiceImpl implements InspectBaseService {

	@Autowired
	private IReportDao reportDaoImpl;
	
	@Override
	public PlatInspectBase findInspectBaseById(String id) {
		return reportDaoImpl.findInspectBaseById(id);
	}

	@Override
	@Deprecated
	//jsp版本报告打印已经废弃
	public Map<String, Object> findReportByCodeFull(String reportId) {
		List<Map<String, Object>> reportList = reportDaoImpl.findReportByCodeFull(reportId);
		Map<String,Object> resultMap = new HashMap<>();
		if(CollectionUtils.isNotEmpty(reportList)) {
			String userId = MapUtils.getString(reportList.get(0), "userId");
		     Integer sex = MapUtils.getInteger(reportList.get(0), "sex");
			Customer userInfo = reportDaoImpl.findCustomerById(userId);
			userInfo.setSex(sex);
			Map<String,Object> handleMap = handleData(reportList);
			 resultMap.put("handleMap", handleMap);
		      resultMap.put("userInfo", userInfo);
		      resultMap.put("totalScore", MapUtils.getString(reportList.get(0), "totalScore"));
		      resultMap.put("ranking", MapUtils.getString(reportList.get(0), "ranking"));
		      resultMap.put("inspectDate", MapUtils.getString(reportList.get(0), "inspectDate").substring(0, MapUtils.getString(reportList.get(0), "inspectDate").length() - 2));
		      resultMap.put("realTimeStatus", handleMap.get("realTimeStatus"));
		}
		List<InspectResultFirstView> list = reportDaoImpl.findReportInit(reportId);
		resultMap.put("reportList", reportList);
		resultMap.put("list", list);
		return resultMap;
	}
	
	public Map<String, Object> handleData(List<Map<String, Object>> reportList)
	  {
	    Map<String, Object> handleMap = new HashMap();
	    




	    String reportAdvise = "您好！本次对您的健康评估结果显示您的健康状况良好，无明显的指标处于亚健康状态，请您继续保持！";
	    
	    StringBuffer sb = new StringBuffer();
	    
	    StringBuffer fsb = new StringBuffer();
	    
	    StringBuffer tsb = new StringBuffer();
	    
	    List<Map<String, Object>> realTimeStatus = new ArrayList();
	    Set<String> fset = new HashSet<>();
	    boolean flag = false;
	    for (Map<String, Object> map : reportList)
	    {
	      String fName = MapUtils.getString(map, "firstName");
	      
	      String type = MapUtils.getString(map, "type");
	      
	      String tName = MapUtils.getString(map, "targetThirdName");
	      
	      String improvementProgram = MapUtils.getString(map, "improvementProgram");
	      if (StringUtils.isNotBlank(improvementProgram))
	      {
	        flag = true;
	        
	        //fsb.append(fName).append("、");
	        fset.add(fName);
	        
	        tsb.append("其中").append(fName).append("下的").append(tName);
	        if ("3".equals(type)) {
	          tsb.append("偏低");
	        } else if ("2".equals(type)) {
	          tsb.append("偏高");
	        }
	        tsb.append(improvementProgram).append(";");
	      }
	      String resultSecondId = MapUtils.getString(map, "resultSecondId");
	      

	      Map<String, Object> realTimeMap = new HashMap();
	      if ((StringUtils.isBlank(resultSecondId)) && 
	        (StringUtils.isBlank(MapUtils.getString(map, "analysisResults"))))
	      {
	        realTimeMap.put(MapUtils.getString(map, "targetThirdName"), MapUtils.getString(map, "abnormalLevel"));
	      }
	      else if ((StringUtils.isBlank(resultSecondId)) && 
	        (StringUtils.isNotBlank(MapUtils.getString(map, "analysisResults"))))
	      {
	        realTimeMap.put(MapUtils.getString(map, "targetThirdName"), MapUtils.getString(map, "analysisResults"));
	      }
	      if (MapUtils.isNotEmpty(realTimeMap)) {
	        realTimeStatus.add(realTimeMap);
	      }
	      if ("3".equals(type)) {
	        map.put("type", "偏低");
	      } else if ("2".equals(type)) {
	        map.put("type", "偏高");
	      }
	      String status = "";
	      if ("1".equals(MapUtils.getString(map, "abnormalLevel"))) {
	        status = "正常";
	      } else if ("2".equals(MapUtils.getString(map, "abnormalLevel"))) {
	        status = "轻度异常";
	      } else if ("3".equals(MapUtils.getString(map, "abnormalLevel"))) {
	        status = "中度异常";
	      } else if ("4".equals(MapUtils.getString(map, "abnormalLevel"))) {
	        status = "重度异常";
	      } else if ("5".equals(MapUtils.getString(map, "abnormalLevel"))) {
	        status = "重度异常";
	      }
	      map.put("abnormalLevel", status);
	    }
	    if (flag)
	    {
	    	for( Iterator   it = fset.iterator();  it.hasNext(); )
	        {             
	    		fsb.append(it.next().toString()).append("、");
	            //System.out.println("value="+it.next().toString());            
	        } 
	      sb.append("本次对您的评估结果您在").append(fsb.toString().substring(0, fsb.toString().length() - 1)).append("处于亚健康状态，").append(tsb.toString()).append("以下是本次评估处于亚健康状态的详细健康指标内容及健康建议请查阅。");
	      reportAdvise = sb.toString();
	    }
	    handleMap.put("reportAdvise", reportAdvise);
	    handleMap.put("realTimeStatus", realTimeStatus);
	    return handleMap;
	  }

	@Override
	public Integer find_Pay_statusByReport_code(String report_code) {
		return reportDaoImpl.find_Pay_statusByReport_code(report_code);
	}
	  
	
	
}
