/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:SMSUtil.java 
 * 包名:com.plat.util 
 * 创建日期:2018年12月3日下午12:00:42 
 * Copyright (c) 2018, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.util;

import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.util.sys.SysProperty;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：SMSUtil    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2018年12月3日 下午12:00:42           
 * @version </pre>    
 */
@Controller
@Scope(value = "prototype")
public class SMSUtil {
	private Logger logger = Logger.getLogger(SMSUtil.class);
	
//	@Autowired
//	PropertiesUtil propertiesUtil;
	
	/**
	 * @Description: 发送短信方法(蝶信通)
	 * @author ck
	 * @date 2017年4月11日 上午11:40:20
	 * @version 1.0
	 * @param phoneNum
	 * @param msgContent
	 * @return
	 * @throws Exception
	 */
	public String sendDXTSMS(String phoneNum, String msgContent) throws Exception{
		logger.info("sendDXTSMS[ phoneNum:"+phoneNum+" msgContent:"+msgContent);
		String result = null;
		String shortCode = "8888"; // 扩展码
		String username =  SysProperty.getInstance().getDxUserId(); // 用户名
		String password =  SysProperty.getInstance().getDxPassword(); // 密码
		String urlStr=  SysProperty.getInstance().getDxBaseUrl(); // url
		String externalId = "0x123456789L"; // 自定义消息编码，可以忽略
		String dataCoding = "8"; // UNICODE 编码
		String transferEncoding = "3"; // URLEncode+UTF8
		String responseFormat = "2"; // 返回格式为 Json 格式


		// 计算密码摘要
		String timestamp = DateUtil.getCurrentTimeWithMS();
		MessageDigest md5;
		try {
			md5 = MessageDigest.getInstance("MD5");
			md5.update( username.getBytes("utf8") );
			md5.update( password.getBytes("utf8") );
			md5.update( timestamp.getBytes("utf8") );
			md5.update( msgContent.getBytes("utf8") );
			password = Base64.encodeBase64String(md5.digest());
			password=password.replaceAll("[\\n\\r]*",""); 
		} catch (NoSuchAlgorithmException e) {
			
			e.printStackTrace();
		}

		StringBuilder sb = new StringBuilder(); 
		sb.append(urlStr.trim()).append("?")
		.append("un=").append(URLEncoder.encode(username, "utf8"))
		.append("&pw=").append(URLEncoder.encode(password, "utf8"))
		.append("&ts=").append(URLEncoder.encode(timestamp, "utf8"))
		.append("&da=").append(URLEncoder.encode( phoneNum, "utf8"))
		.append("&sa=").append(URLEncoder.encode(shortCode, "utf8"))
		.append("&ex=").append(URLEncoder.encode(externalId, "utf8"))
		.append("&dc=").append(URLEncoder.encode(dataCoding, "utf8"))
		.append("&tf=").append(URLEncoder.encode(transferEncoding, "utf8")) 
		.append("&rf=").append(URLEncoder.encode(responseFormat,"utf8"))
		.append("&sm=").append(URLEncoder.encode(msgContent, "utf8"));

		result=HttpUtils.get(sb.toString());
		return result;
	}
	
	public static final String SMS_MD5_KEY="kangjia_jkz";
	
	public String sendWXSMS(String phoneNum, String msgContent) throws Exception{
		
		logger.info("sendWXSMS[ phoneNum:"+phoneNum+" msgContent:"+msgContent);
		
		String result = null;
		
		String url = SysProperty.getInstance().getWxDxBaseUrl();
		
		String timeStamp = DateUtil.getCurrentTimeWithMS();
		
		String token = Hex.encodeHexString(SMSUtil.encrypt(phoneNum + timeStamp +SMS_MD5_KEY));
		
		Map<String, Object> paramMap = new HashMap<String, Object>();
		
		paramMap.put("mobile", phoneNum);
		paramMap.put("content", msgContent);
		paramMap.put("token", token);
		paramMap.put("timeStamp", timeStamp);
		
		result = HttpPostRequest.post(url, paramMap);
		
		logger.info("sendWXSMS[ phoneNum:"+phoneNum+" msgContent:"+msgContent+"result:"+result);
		
		return result;
	}
	
	public static byte[] encrypt( String key ) {
        try {
            MessageDigest alg = MessageDigest.getInstance( "MD5" );
            alg.reset( );
            alg.update( key.getBytes( ) );
            byte[] hash = alg.digest( ); // 得到摘要
            return hash;
        } catch( Exception ex ) {
            ex.printStackTrace( );
            return null;
        }
    }
}
