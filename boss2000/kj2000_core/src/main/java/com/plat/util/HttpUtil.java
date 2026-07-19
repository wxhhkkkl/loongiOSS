package com.plat.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import net.sf.json.JSONObject;

import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicHeader;
import org.apache.http.protocol.HTTP;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
public class HttpUtil {
	private static Logger logger = LoggerFactory.getLogger(HttpUtil.class);
	static ExecutorService service = Executors.newSingleThreadExecutor(); //单一线程
	
	/**
	 * 异步执行http的POST请求
	 * @param url
	 * @param pararms
	 * @return
	 */
	public static void sendAsyncPostCard(final String url, final Map pararms) {
		Runnable run = new Runnable() {
            @Override
            public void run() {
//            	 try {
//					Thread.sleep(10000);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
            	JSONObject reqJson = JSONObject.fromObject(pararms);
                sendSyncPostCard(url, reqJson);
            }
        };
        service.execute(run);
    }
	/**
	 * 异步执行http的POST请求
	 * @param url
	 * @param pararms
	 * @return
	 */
	public void sendAsyncPostCardWithParams(final String url, final Map<String, Object> params) {
		Runnable run = new Runnable() {
            @Override
            public void run() {
//            	 try {
//					Thread.sleep(10000);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
            	JSONObject reqJson = JSONObject.fromObject(params);
                sendSyncPostCard(url, reqJson);
            }
        };
        service.execute(run);
    }
	
	
	public static String sendSyncPostCard(String url, JSONObject reqJson) {
		logger.info("HTTP发送url="+url);
		logger.info("HTTP发送param="+reqJson.toString());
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
           	 logger.info("请求服务器成功");
            } else {
           	 logger.info("请求服务端失败");
            }
        } catch (Exception e) {
        	result = "请求异常";
           logger.error(result,e);
        }
        logger.info("返回结果："+result);

        return result;
    }
	
	

}
