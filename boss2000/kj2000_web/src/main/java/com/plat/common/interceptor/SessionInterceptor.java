package com.plat.common.interceptor;



import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.Action;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.MethodFilterInterceptor;
import com.opensymphony.xwork2.util.TextParseUtil;
import com.plat.util.Tools;

 
public class SessionInterceptor extends MethodFilterInterceptor {
	private static final long serialVersionUID = 1L;

	private static Map<String, Long[]> actionMap = new HashMap<String, Long[]>();  
    private static Map<String, Long> limitedActionMap = new HashMap<String, Long>();  
 
	protected Set<String> limitedActions = Collections.emptySet();

    public void setLimitedActions(String limitedActions)
    {
    	this.limitedActions = TextParseUtil.commaDelimitedStringToSet(limitedActions);
    }
  
	public Set<String> getLimitedActions()
    {
    	return limitedActions;
    }
	
	@Override
	protected String doIntercept(ActionInvocation invocation) throws Exception {
		ActionContext actionContext = invocation.getInvocationContext();
		Map<String, Object> session = actionContext.getSession();
		
		Object userIdobj = session.get("userId");
 
		if(userIdobj!=null){
			
			String user_id = userIdobj.toString();
			String actionName = invocation.getAction().getClass().getName()+"."+ invocation.getProxy().getMethod();
			String userActionName = actionName+"-"+user_id;
			long visitCount = 1;
			if (actionMap.containsKey(userActionName)) {
				Long[] ipInfo = actionMap.get(userActionName);
				visitCount = ipInfo[0] + 1;
			}
			
			//System.out.println("aaaaaaaaaaaaa-----"+  actionName);
			if(this.limitedActions.contains(actionName)){
				if (Tools.isVisitLimited(limitedActionMap,userActionName ) 
						|| !Tools.addVisitCount(actionMap, limitedActionMap, userActionName, 180, 60*1000, 300*1000)) {
					HttpServletRequest request = ServletActionContext.getRequest();
					HttpServletResponse response = ServletActionContext.getResponse();
					System.out.println(userActionName+":当前第[" + (visitCount) + "]次访问");
//					if(null != request.getHeader("X-Requested-With")){  
//					     response.setStatus(401);  
//					 }
					return Action.NONE;
				}
				//System.out.println("bbbbbbbbbbbbb-----"+  actionName);
			}
			
			return invocation.invoke();
		}
		else{
			 HttpServletRequest request = ServletActionContext.getRequest();
			 try {
				StringBuffer url= request.getRequestURL();
				if(url!=null){
					String urlStr = url.toString();
					if(urlStr.indexOf("/desktop/setting/wifi")>-1){
						return invocation.invoke();
					}else if(urlStr.indexOf("desktopSettiong_findDeviceByUser.action")>-1) {
						return invocation.invoke();
					}else if(urlStr.indexOf("/createYearCard")>-1) {
						return invocation.invoke();
					}
				}
				
			} catch (Exception e) {
				System.out.println(e);
			}
			 
			 
			 HttpServletResponse response = ServletActionContext.getResponse();
			 String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+request.getContextPath()+"/";
			 //针对Ajax请求返回状态401
//			 if(null != request.getHeader("X-Requested-With")){  
//			     response.setStatus(401);  
//			 }else{
				 response.sendRedirect(basePath+"index.jsp");
//			 }
			 return Action.NONE;
		}
	}

}
