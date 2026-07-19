package kj2000_web;

import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Reader;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//import org.jsoup.Jsoup;


import com.plat.util.DateUtil;

public class test {

	public static void main(String[] args) {
		//convertHtmlToPdf("http://kj101.jiankangzhan.com/print/print130_kh1.html?reportId=KH503KS0000606U190722101641943&viewType=2","F:\\PDF\\aaa.pdf");
	
//		System.out.println(",0,1,11111".substring(0, 5));
//		System.out.println("KJ104IS00013643".substring(0,5));
		
//		
//		String timestamp=String.valueOf(new Date().getTime()).substring(0,10);
//		String key ="hm2yja74";
//		String secret= "eqy9u130sapzx47d";
//		String device_id = "f7aed911b5e7f4d1";
//		String next = "/kangjia/zhen/old/diag/";
//		String next2 = "/kangjia/zhen/old/diag/";
//		String next3 = "/kangjia/zhen/old/diag/";
//		String next4 = "/kangjia/zhen/old/diag/";
//		
//		String value  ="device_id="+device_id+"&key="+key+"&next="+next+"&timestamp="+timestamp;
//		String b_sign =value+secret;
//		try {
//			String sign ="https://www.zk120.com/openapi/device/login?device_id="+device_id+"&key="+key+"&next="+next+"&timestamp="+timestamp+"&sign="+ CipherUtil.md5(value);
//			System.out.println(sign);
//		} catch (NoSuchAlgorithmException e) {
//			e.printStackTrace();
//		}
		
//		
//		System.out.println(System.currentTimeMillis());
//		
//		System.out.println(DateUtil.getCurrentTime());
//		System.out.println(new Date().getTime());
//		String a = "122-3456789";
//		String str = "122-3456789";
//		str = str.trim();
//		String str2 = "";
//		if (str != null && !"".equals(str)) {
//			for (int i = 0; i < str.length(); i++) {
//				if (str.charAt(i) >= 48 && str.charAt(i) <= 57) {
//					str2 += str.charAt(i);
//				}else{
//					break;
//				}
//			}
//		}
//		System.out.println(str2);
//		testTime();
//		testMatch();
//		System.out.println(Double.valueOf("111.0").intValue());
		transListToShow();
	
	}
	
	public static void transListToShow(){

        DecimalFormat df=new DecimalFormat("0.00");
        df.setRoundingMode(RoundingMode.DOWN);
        double value = Double.valueOf("1.00");
        double price=9.9;
        
       System.out.println(df.format(price*value*0.01)); 
    }
	
	
	
	
	
	private static void testTime(){
		String dataNew="";
		int beforeDay = -1;
		if("2020-06-04".equals(DateUtil.getCurrentDate())){
			beforeDay=-4;
		}
        Date dt = DateUtil.dateDiff(new Date(), Calendar.DATE,beforeDay);;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        dataNew=sdf.format(dt);
        System.out.println(dataNew);
	}
	
	public static void testMatch(){
		String resName = "MK701IS00000002";
		String resName1 = "KJ7022019102100";
		String resName2 = "012345678901234";
		String resName3 = "康加科技";
		boolean isCompany =  resName3.matches("^[\\u4e00-\\u9fa5]+$");
		boolean isNe = resName3.matches("^[A-Z]{1,2}[A-Z0-9]+$");
		System.out.println(isCompany+","+isNe);
	}

	
	private void testPost() {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("username", "1111");
		param.put("password", "1111");
		param.put("company_id", "208644");
		param.put("isQueryChildren", "1");
		param.put("starttime", "2019-06-20");
		param.put("endtime", "2019-06-20");
		param.put("mobile", "");
		param.put("device_name", "");
		param.put("start", 0);
		param.put("limit", 100);
		String reports = post("http://dm.jiankangzhan.com/findInspectReport",
				param);
		System.out.println(reports);
	}
	

	public static String post(String urlStr, Map<String, Object> paramMap) {
		HttpURLConnection conn = null;
		PrintWriter writer = null;
		try {
			// 创建URL对象
			URL url = new URL(urlStr);
			// 获取请求参数
			StringBuilder builder = new StringBuilder();
			for (String key : paramMap.keySet()) {
				builder.append("&").append(key).append("=").append(paramMap.get(key));
			}
			String param = builder.toString();
			// 获取URL连接
			conn = (HttpURLConnection) url.openConnection();
			// 设置通用请求属性
			conn.setRequestMethod("POST");
			conn.setRequestProperty("accept", "*/*");
			conn.setRequestProperty("Accept-Language", "zh-CN");
			conn.setRequestProperty("User-Agent",
					"Mozilla/5.0 (compatible; MSIE 9.0; Windows NT 6.1; WOW64; Trident/5.0)");
			conn.setRequestProperty("Proxy-Connection", "Keep-Alive");
			conn.setDoOutput(true);
			conn.setDoInput(true);
			// 建立实际的连接
			conn.connect();
			// 将请求参数写入请求字符流中
			writer = new PrintWriter(conn.getOutputStream());
			writer.print(param);
			writer.flush();
			// 读取响应的内容
			Reader reader = null;
			StringBuilder content = new StringBuilder();
			reader = new InputStreamReader(conn.getInputStream(), "UTF-8");
			char[] buffer = new char[1024];
			int head = 0;
			while ((head = reader.read(buffer)) > 0) {
				content.append(new String(buffer, 0, head));
			}
			return content.toString();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (null != conn)
				conn.disconnect();
			if (null != writer)
				writer.close();
		}
		return "";
	}
}
