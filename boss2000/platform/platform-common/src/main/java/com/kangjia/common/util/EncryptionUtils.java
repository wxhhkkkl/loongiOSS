package com.kangjia.common.util;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EncryptionUtils {
	
	private static final Logger logger = LoggerFactory.getLogger(EncryptionUtils.class);

	/** 安全密钥 */
    private static String keyData = "kj@kangjia";
 
    /**
	 * 获取sign 校验签名,签名规则是所有参数按照ksort升序排列末尾apikey参数，生成的md5值，例如md5("_dataid=WeixinAuth
	 * &_param={"url":"http://xxx.xxx"}&_source=weixin&_timestamp=1489480050&appkey=xxxxxxx")
	 * 
	 */
	/**
	 * @Description: 促销工具加密
	 * @author ZKW
	 * @date 2017年12月25日 下午2:37:08
	 * @version 1.0
	 * @param params
	 * @return
	*/
	public static String promotionEncryption(Map<String, Object> params){
		
		logger.info("促销工具加密--传入参数 params={" + params + "}");
		
		params = sortMapByKey(params);
		StringBuffer sbr = new StringBuffer();

		for (Entry<String, Object> entry : params.entrySet()) {
			sbr.append(entry.getValue()).append("&");
		}
		String s = sbr.append(keyData).toString();
		logger.info("促销工具加密--得到参数 sign={" + s + "}");
		return MD5Util.encode(s);
//		return Md5.encrypt(s);
	}




	/**
	 * 使用 Map按key进行排序
	 * 
	 * @param map
	 * @return
	 */
	protected static Map<String, Object> sortMapByKey(Map<String, Object> map) {
		Map<String, Object> sortMap = new TreeMap<String, Object>(new Comparator<String>() {
			public int compare(String str1, String str2) {
				return str1.compareTo(str2);
			}
		});
		sortMap.putAll(map);
		return sortMap;
	}
	
	public static void main(String[] args) {
		Map<String, Object> map = new HashMap<String, Object>();
		long dateTemp = System.currentTimeMillis();//当前时间戳
		map.put("userId", 3820464);
		map.put("timeStamp", "1543291035192");
		map.put("userName", "15612009707");//手机号
//		map.put("robot","KJ103IS00000111");
		String sign = promotionEncryption(map);
		map.put("sign", sign);//密钥
		System.out.println(map);
	}
}
