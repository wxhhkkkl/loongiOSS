package com.plat.controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.sf.json.JSONObject;

import org.apache.commons.lang.StringUtils;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicHeader;
import org.apache.http.protocol.HTTP;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.util.sys.SysProperty;

@Controller
@Scope(value = "prototype")
public class DeviceControlUtils {
	
	private Logger logger = Logger.getLogger(DeviceControlUtils.class);
	@Autowired
	private SysProperty sysProperty;

	/**
	 * @Description: 获取设备控制Token
	 * @author ZKW
	 * @date 2018年4月10日 下午12:19:55
	 * @version 1.0
	 * @param agentId
	 * @param agentKey
	 * @param version
	 * @param reqUrl
	 * @return
	 */
	public String getDeviceToken() {
		
		String deviceControlToken = "1";//token已去掉，传入固定值
		
		if (StringUtils.isBlank(deviceControlToken)) {
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("agentId", sysProperty.getDeviceControlApiId());
			params.put("agentKey", sysProperty.getDeviceControlApiKey());
			params.put("timestamp", System.currentTimeMillis()+"");
			params.put("version", sysProperty.getDeviceControlApiVersion());
			String url = sysProperty.getDeviceControlApiIp() + "/api/v2/creatToken";
			
			String result = sendPostCard(url, params);
			
			JSONObject json = JSONObject.fromObject(result);

			logger.info("获取康加技术平台deviceControlToken返回：" + json);
//			if (("0").equals(json.get("code").toString())) {
//				//创建成功 获取token 存入redis
//				deviceControlToken = json.get("token").toString();
//				deviceControlUtils.redisCache.setString(Constants.DEVICE_CONTROL_TOKEN, deviceControlToken, 3600);
//			}
		}
		return deviceControlToken;
	}
	
	// ping设备
	public Map pingNe(String sn,String reqTime) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("instructions", "A1001");
		params.put("reqTime", reqTime);
		params.put("robot_sn", sn);
		params.put("transactionId", getRandom16());
		String url = sysProperty.getDeviceControlApiIp() + sysProperty.getDeviceControlApiPath()+"?token="+getDeviceToken();
		
		String result = sendPostCard(url, params);
		logger.info("发送康加技术平台设备ping命令：" + result);
		Map json = JSONObject.fromObject(result);
		return json;
	}
	
	// 设备重启
	public boolean restart(String sn) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("instructions", "A007");
		params.put("reqTime", System.currentTimeMillis()+"");
		params.put("robot_sn", sn);
		params.put("transactionId", getRandom16());
		String url = sysProperty.getDeviceControlApiIp() + sysProperty.getDeviceControlApiPath()+"?token="+getDeviceToken();
		
		String result = sendPostCard(url, params);
		
		JSONObject json = JSONObject.fromObject(result);
		
		logger.info("获取康加技术平台设备重启返回：" + json);
		
		if (("0").equals(json.get("code").toString())) {
			return true;
		}
		
		return false;
	}
	
	// 设备日志
		public boolean neLog(String sn) {
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("instructions", "A005");
			params.put("reqTime", System.currentTimeMillis()+"");
			params.put("robot_sn", sn);
			params.put("transactionId", getRandom16());
			String url = sysProperty.getDeviceControlApiIp() + sysProperty.getDeviceControlApiPath()+"?token="+getDeviceToken();
			
			String result = sendPostCard(url, params);
			
			JSONObject json = JSONObject.fromObject(result);
			
			logger.info("获取康加技术平台设备日志返回：" + json);
			
			if (("0").equals(json.get("code").toString())) {
				return true;
			}
			
			return false;
		}
	
	
	// 设备开关机
	public boolean onOrOff(String sn, String on, String off) {
		
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		params.put("instructions", "off"+off+"-on"+on);
		params.put("reqTime", System.currentTimeMillis()+"");
		params.put("robot_sn", sn);
		params.put("transactionId", getRandom16());
		String url = sysProperty.getDeviceControlApiIp() + sysProperty.getDeviceControlApiPath()+"?token="+getDeviceToken();
		
		String result = sendPostCard(url, params);
		
		JSONObject json = JSONObject.fromObject(result);
		logger.info("获取康加技术平台设备重启返回：" + json);
		
		if (("0").equals(json.get("code").toString())) {
			return true;
		}
		
		return false;
	}
	
	public String getRandom16() {
		int machineId = 1;//最大支持1-9个集群机器部署
        int hashCodeV = UUID.randomUUID().toString().hashCode();
        if(hashCodeV < 0) {//有可能是负数
            hashCodeV = - hashCodeV;
        }
        // 0 代表前面补充0     
        // 4 代表长度为4     
        // d 代表参数为正数型
        return machineId + String.format("%015d", hashCodeV);
	}
	
	public String sendPostCard(String url, Map<String, Object> params) {
		
		JSONObject reqJson = JSONObject.fromObject(params);
		 logger.info("openApi发送param="+reqJson.toString());
        HttpClient client = new DefaultHttpClient();
        HttpPost post = new HttpPost(url);
        post.setHeader("Content-Type", "application/json");
        String result = "";
        try {
            StringEntity s = new StringEntity(reqJson.toString(), "utf-8");
            s.setContentEncoding(new BasicHeader(HTTP.CONTENT_TYPE,
                    "application/json"));
           
            post.setEntity(s);
            // 发送请求
            HttpResponse httpResponse = client.execute(post);

            // 获取响应输入流
            InputStream inStream = httpResponse.getEntity().getContent();
            BufferedReader reader = new BufferedReader(new InputStreamReader(
                    inStream, "utf-8"));
            StringBuilder strber = new StringBuilder();
            String line = null;
            while ((line = reader.readLine()) != null)
                strber.append(line + "\n");
            inStream.close();
            result = strber.toString();
            if (httpResponse.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
           	 logger.info("请求服务器成功，做相应处理");
            } else {
           	 logger.info("请求服务端失败");
            }
        } catch (Exception e) {
        	result = "请求异常";
           logger.error(e);
        }
        logger.info("返回结果："+result);

        return result;
    }
	//设备配置信息查询
	
	public String getNeUploadConfigInfo(Map<String, Object> params){
		String retMap = "";
		try {
			String url = sysProperty.getDeviceControlApiIp() +sysProperty.getValue( sysProperty.neUploadConfigInfo);
			String resp = sendPostCard(url, params);
			logger.info("获取康加技术平台设备配置版本信息返回：" + resp);
			return resp;
			//JSONObject json = JSONObject.fromObject(resp);
//			if (!("false").equals(json.get("success").toString()) && json.get("data")!=null && StringUtils.isNotBlank(json.get("data").toString())) {
//				retMap = (Map) json.get("data");
//			}
		} catch (Exception e) {
			logger.error(e);
		}
		return retMap;
	}
	
	
	
	// 设备支付通道切换
	public boolean statSync(String company_id, String company_name, String sn) {
		try {
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("agentId", company_id);
			params.put("agentName", company_name);
			params.put("reqTime", System.currentTimeMillis() + "");
			params.put("robotSn", sn);
			params.put("status", 1);
			params.put("transactionId", getRandom16());
			String url = sysProperty.getDeviceControlApiIp() + sysProperty.getDeviceControlApiDeviceSynchroPath();
			String result = sendPostCard(url, params);
			JSONObject json = JSONObject.fromObject(result);
			logger.info("获取康加技术平台设备同步返回：" + json);
			if (("0").equals(json.get("code").toString())) {
				return true;
			}
			return false;
		} catch (Exception e) {
			logger.error(e);
		}
		return true;
	}
	
}
