package com.plat.common.interceptor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.plat.util.Tools;

public class IPFilter implements Filter {

	/**
	 * 默认限制时间（单位：s）
	 */
	private static int LIMITED_TIME_SECONDS = 60 * 1000;
	/**
	 * 用户连续访问最高阀值，超过该值则认定为恶意操作的IP，进行限制
	 */
	private static int LIMIT_NUMBER = 30;
	/**
	 * 用户访问最小安全时间，在该时间内如果访问次数大于阀值，则记录为恶意IP，否则视为正常访问
	 */
	private static int MIN_SAFE_TIME = 5;
	private FilterConfig config = null;
	private ServletContext context = null;
    private Map<String, String> params = new HashMap<String, String>();  
	

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		this.config = filterConfig;
		this.context = config.getServletContext();
		/*
        for (Enumeration<String> e = config.getInitParameterNames(); e.hasMoreElements();) {  
             String name = (String) e.nextElement();  
             String value = config.getInitParameter(name);  
             params.put(name, value);  
        }  
		*/
		
		LIMITED_TIME_SECONDS = Integer.parseInt(config.getInitParameter("LIMITED_TIME_SECONDS")) * 1000;
		LIMIT_NUMBER = Integer.parseInt(config.getInitParameter("LIMIT_NUMBER"));
		MIN_SAFE_TIME = Integer.parseInt(config.getInitParameter("MIN_SAFE_TIME")) * 1000;
	}

	/**
	 * @Description 核心处理代码
	 * @param servletRequest
	 * @param servletResponse
	 * @param chain
	 * @throws IOException
	 * @throws ServletException
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;
		int isJspRequest = 0;

		String url = request.getServletPath();
//		System.out.println(url);
		url = url.substring(url.lastIndexOf("/") + 1, url.length());
		
		if(url.endsWith(".jsp") && !"index.jsp".equals(url)){
			isJspRequest = 1;
		}
		
		/*
		         当前url：http://localhost:8080/CarsiLogCenter_new/idpstat.jsp?action=idp.sptopn
			 
			request.getRequestURL() http://localhost:8080/CarsiLogCenter_new/idpstat.jsp
			request.getRequestURI() /CarsiLogCenter_new/idpstat.jsp
			request.getContextPath()/CarsiLogCenter_new
			request.getServletPath() /idpstat.jsp
			 
			request.getQueryString()action=idp.sptopn
        */
		
		if(isJspRequest == 1){
			// 获取限制IP存储器：存储被限制的IP信息
			Map<String, Long> limitedIpMap = (Map<String, Long>) context.getAttribute("limitedIpMap");
 
			// 获取用户IP
			String ip = Tools.getIpAddress(request);
			// 判断是否是被限制的IP，如果是则跳到异常页面
			if (Tools.isVisitLimited(limitedIpMap, ip)) {
				long limitedTime = limitedIpMap.get(ip) - System.currentTimeMillis();
				request.setAttribute("remainingTime", ((limitedTime / 1000) + (limitedTime % 1000 > 0 ? 1 : 0)));
				request.getRequestDispatcher("/error/overLimitIP").forward(request, response);
				return;
			}
			// 获取IP存储器
			Map<String, Long[]> ipMap = (Map<String, Long[]>) context.getAttribute("ipMap");
	
			// 判断存储器中是否存在当前IP，如果没有则为初次访问，初始化该ip
			// 如果存在当前ip，则验证当前ip的访问次数
			// 如果大于限制阀值，判断达到阀值的时间，如果不大于[用户访问最小安全时间]则视为恶意访问，跳转到异常页面
			long visitCount = 1;
			if (ipMap.containsKey(ip)) {
				Long[] ipInfo = ipMap.get(ip);
				visitCount = ipInfo[0] + 1;
			}
			
			System.out.println(ip+":当前第[" + (visitCount) + "]次访问");
			if(!Tools.addVisitCount(ipMap, limitedIpMap, ip, LIMIT_NUMBER, MIN_SAFE_TIME, LIMITED_TIME_SECONDS)){
				request.setAttribute("remainingTime", LIMITED_TIME_SECONDS);
				request.getRequestDispatcher("/error/overLimitIP").forward(request, response);
				return;
			}
			
			context.setAttribute("ipMap", ipMap);
		}
		
		chain.doFilter(request, response);
	}

	@Override
	public void destroy() {
		config = null;
		context = null;
	}


}
