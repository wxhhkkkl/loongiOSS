package com.plat.action.plat;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
@Controller
@Scope(value="prototype")
public class ManagerAction  extends BaseAction {

	
	public void loaddata(){
		String data = this.getHttpServletRequest().getParameter("data");
		List<Map<String, String>> datalist = new ArrayList<Map<String, String>>();
		for(int i=1; i< 4; i++){
			Map<String, String> map = new HashMap<String, String>();
			map.put("id2", i+ "");
			map.put("carcode2","京A88888" + i);
			map.put("carname2","张三" + i);
			map.put("deviceid2","1000" + i);
			map.put("carstatus2",i%2 + "");
			datalist.add(map);
		}
		this.returnJsonDataNoCount(datalist);
	}
	
	public void choiceloaddata(){
		String rowIndex = this.getHttpServletRequest().getParameter("rowIndex");
		String questionnaireid = this.getHttpServletRequest().getParameter("questionnaireid");
		String questionid = this.getHttpServletRequest().getParameter("questionid");
		String condition1 = this.getHttpServletRequest().getParameter("condition1");
		String condition2 = this.getHttpServletRequest().getParameter("condition2");
		String condition3 = this.getHttpServletRequest().getParameter("condition3");
		List<Map<String, String>> datalist = new ArrayList<Map<String, String>>();
		int row = StringUtils.isNotBlank(rowIndex) ? Integer.parseInt(rowIndex) : 5;
		int row2 = StringUtils.isNotBlank(condition1) ? Integer.parseInt(condition1) : 1;
		
		for(int i=1; i< row + row2; i++){
			Map<String, String> map = new HashMap<String, String>();
			map.put("choiceid", i+ "");
			map.put("questionid", i*5 + "");
			map.put("questionnaireid", i * 10 + "");
			map.put("value","1000" + i);
			datalist.add(map);
		}
		this.returnJsonDataNoCount(datalist);
	}
	
	
	public void loadTreeData(){
		  HttpServletRequest request = this.getHttpServletRequest();
		  HttpServletResponse reponse = this.getHttpServletResponse();
		  String node_id = request.getParameter("id");
		  StringBuilder sb = new StringBuilder();  
		    String nodeId = request.getParameter("nodeId");  
		    if (nodeId != null) {  
		        if (nodeId.equals("root")) {  
		            sb.append("[{");  
		            sb.append("  id: 1,");  
		            sb.append("  text: '子节点1',");  
		            sb.append("  leaf: true");  
		            sb.append("},{");  
		            sb.append("  id: 2,");  
		            sb.append("  text: '儿子节点2',");  
		            sb.append("  leaf: false");  
		            sb.append("}]");  
		        } else if (nodeId.equals("2")) {  
		            sb.append("[{");  
		            sb.append("  id: 3,");  
		            sb.append("  text: '孙子节点',");  
		            sb.append("  leaf: true");  
		            sb.append("}]");  
		        }  
		    }  
		  try {
			PrintWriter out = reponse.getWriter();
			out.write(sb.toString());
			out.flush();
			out.close();
		} catch (IOException e) {
		}
	}
}
