package com.plat.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

public class Tools {

	
	public static JSONObject httpRequest(String requestUrl, String requestMethod, String outputStr) {
		BufferedReader reader = null;
		HttpURLConnection conn = null;
		JSONObject jsonObject = null;
		try {
 
			URL url = new URL(requestUrl);
		    conn = (HttpURLConnection) url.openConnection();
		    conn.setConnectTimeout(5000);
		    conn.setReadTimeout(5000);

			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setUseCaches(false);

			conn.setRequestProperty("Content-Type","application/x-www-form-urlencoded;charset=UTF-8");
			
			conn.setRequestMethod(requestMethod);
		

			if (outputStr != null) {
				OutputStream outputStream = conn.getOutputStream();

				outputStream.write(outputStr.getBytes("UTF-8"));
				outputStream.close();
			}

		    reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
			String str = null;
			StringBuffer buffer = new StringBuffer();
			while ((str = reader.readLine()) != null) {
				buffer.append(str);
			}
			
			jsonObject = JSONObject.fromObject(buffer.toString());
			
		} catch (ConnectException ce) {
			ce.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				reader.close();
				// 断开连接
				conn.disconnect();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		return jsonObject;
	}

	
	public static String getCurrentRunningServerComputerName () {  
	      // Windows  
	      String computerName = System.getenv().get("COMPUTERNAME");  
	        
	      if (computerName == null) {  
	        // Linux  
	        String tempHostName = System.getenv().get("HOSTNAME");  
	        if (tempHostName != null && tempHostName.split("\\.").length > 0) {  
	          computerName = tempHostName.split("\\.")[0];  
	        } else {  
	          computerName = tempHostName;  
	        }  
	      }  
	        
	      return computerName;  
	} 
	
	public static String getIpAddress(HttpServletRequest request) {
		String ip = request.getHeader("x-forwarded-for");
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("WL-Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_CLIENT_IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_X_FORWARDED_FOR");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}
	
	
	/**
	 * @Description 是否是被限制
	 * @author h
	 * @date 2016年8月8日 下午5:39:17
	 * @param limitedMap
	 * @param key
	 * @return true : 被限制 | false : 正常
	 */
	public static boolean isVisitLimited(Map<String, Long> limitedMap, String key) {
		if (limitedMap == null || key == null) {
			return false;
		}
		if(limitedMap.containsKey(key)){
			long expireTimeMillis = limitedMap.get(key);
			if (expireTimeMillis <= System.currentTimeMillis()) {
				limitedMap.remove(key);
			}else{
				return true;
			}
		}
		return false;
	}

	public static boolean addVisitCount(Map<String, Long[]> visitMap,Map<String, Long> limitedMap,
			 String key,int maxVisitCount,int minCheckPeriod,int limitedTime) {
		if (key == null) {
			return true;
		}
		
		if (visitMap.containsKey(key)) {
			Long[] visitInfo = visitMap.get(key);
			visitInfo[0] = visitInfo[0] + 1;
 
			if (visitInfo[0] > maxVisitCount) {
				Long currentTimeMillis = System.currentTimeMillis();
				if (currentTimeMillis - visitInfo[1] < minCheckPeriod) {
					limitedMap.put(key, currentTimeMillis + limitedTime);
					return false;
				} else {
					Tools.initVisitNumber(visitMap, key);
				}
			}
		}else{
			Tools.initVisitNumber(visitMap, key);
		}
		
		return true;
	}
	
	/**
	 * 初始化用户访问次数和访问时间
	 * 
	 * @author h
	 * @date 2016年7月29日 上午10:01:39
	 * @param ipMap
	 * @param ip
	 */
	public static void initVisitNumber(Map<String, Long[]> ipMap, String key) {
		Long[] visitInfo = new Long[2];
		visitInfo[0] = 0L;// 访问次数
		visitInfo[1] = System.currentTimeMillis();// 初次访问时间
		ipMap.put(key, visitInfo);
	}
	
}
