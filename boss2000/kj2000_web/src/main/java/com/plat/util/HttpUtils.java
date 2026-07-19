/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:HttpUtils.java 
 * 包名:com.plat.util 
 * 创建日期:2018年12月3日下午3:00:37 
 * Copyright (c) 2018, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.util;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

import javax.net.ssl.SSLContext;

import org.apache.commons.lang.StringUtils;
import org.apache.http.Consts;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLContexts;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;

import com.alibaba.fastjson.JSONObject;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：HttpUtils    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2018年12月3日 下午3:00:37           
 * @version </pre>    
 */
@SuppressWarnings("deprecation")
public class HttpUtils {
	private static Logger logger = Logger.getLogger(HttpUtils.class);

	/**
     * 请求类型： GET
     */
    public final static String GET = "GET";

	public final static String POST = "POST";
	/**
     * 模拟Http Get请求
     * @param urlStr
     *             请求路径
     * @param paramMap
     *             请求参数
     * @return
     * @throws Exception
     */
    public static String get(String urlStr) throws Exception{
        HttpURLConnection conn = null;
        try{
            //创建URL对象
            URL url = new URL(urlStr);
            //获取URL连接
            conn = (HttpURLConnection) url.openConnection();
            //设置通用的请求属性
            setHttpUrlConnection(conn, GET);
            //建立实际的连接
            conn.connect();
            //获取响应的内容
            return readResponseContent(conn.getInputStream());
        }finally{
            if(null!=conn) conn.disconnect();
        }
    }
    
    /**
     * 设置Http连接属性 
     * @param conn
     *             http连接
     * @return
     * @throws ProtocolException 
     * @throws Exception 
     */
    private static void setHttpUrlConnection(HttpURLConnection conn, String requestMethod) throws ProtocolException{
        conn.setRequestMethod(requestMethod);
        conn.setRequestProperty("accept", "*/*");
        conn.setRequestProperty("Accept-Language", "zh-CN");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (compatible; MSIE 9.0; Windows NT 6.1; WOW64; Trident/5.0)");
        conn.setRequestProperty("Proxy-Connection", "Keep-Alive");
        if(null!=requestMethod && POST.equals(requestMethod)){
            conn.setDoOutput(true);
            conn.setDoInput(true);
        }
    }
    
    /**
     * 读取响应字节流并将之转为字符串
     * @param in
     *         要读取的字节流
     * @return
     * @throws IOException
     */
    private static String readResponseContent(InputStream in) throws IOException{
        Reader reader = null;
        StringBuilder content = new StringBuilder();
        try{
            reader = new InputStreamReader(in, "UTF-8");
            char[] buffer = new char[1024];
            int head = 0;
            while( (head=reader.read(buffer))>0 ){
                content.append(new String(buffer, 0, head));
            }
    		return content.toString();
        }finally{
            if(null!=in) in.close();
            if(null!=reader) reader.close();
        }
    }
	/**
	 * @Description: http get请求共用方法
	 * @param @param reqUrl
	 * @param @param params
	 * @param @return
	 * @param @throws Exception
	 * @author apple
	 * @date 2016年3月10日 下午3:57:39
	 */
	@SuppressWarnings("resource")
	public static String sendGet(String reqUrl, Map<String, String> params,Map<String, String> headers)
			throws Exception {
		InputStream inputStream = null;
		HttpGet request = new HttpGet();
		try {
			String url = buildUrl(reqUrl, params);
			HttpClient client = new DefaultHttpClient();
			//logger.info("========================="+url);
			for (Map.Entry<String, String> e : headers.entrySet()) {
		        	request.addHeader(e.getKey(), e.getValue());
		    }
			request.setURI(new URI(url));
			HttpResponse response = client.execute(request);
			inputStream = response.getEntity().getContent();
			String result = getJsonStringFromGZIP(inputStream);
			return result;
		} finally {
			if (inputStream != null) {
				inputStream.close();
			}
			request.releaseConnection();
		}

	}

	/**
	 * @Description: http post请求共用方法
	 * @param @param reqUrl
	 * @param @param params
	 * @param @return
	 * @param @throws Exception
	 * @author apple
	 * @date 2016年3月10日 下午3:57:53
	 */
	@SuppressWarnings("resource")
	public static String sendPost(String reqUrl, Map<String, Object> params)
			throws Exception {
		try {
			Set<String> set = params.keySet();
			List<NameValuePair> pairs = null;
				if (params != null && !params.isEmpty()) {
		            pairs = new ArrayList<NameValuePair>(params.size());
		            for (String key : params.keySet()) {
		                pairs.add(new BasicNameValuePair(key, params.get(key).toString()));
	        }
	        }
			if (pairs != null && pairs.size() > 0) {
				try {
					HttpClient client = new DefaultHttpClient();
					HttpPost request = new HttpPost(reqUrl);

					request.setHeader("Content-type", "application/x-www-form-urlencoded;charset=utf-8");
					request.setEntity(new UrlEncodedFormEntity(pairs, HTTP.UTF_8));

					HttpResponse response = client.execute(request);

					InputStream inputStream = response.getEntity().getContent();
					try {
						String result = getJsonStringFromGZIP(inputStream);

						return result;
					} finally {
						inputStream.close();
					}
				} catch (Exception ex) {
					ex.printStackTrace();
					throw new Exception("网络连接失败,请连接网络后再试");
				}
			} else {
				throw new Exception("参数不全，请稍后重试");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			throw new Exception("发送未知异常");
		}
	}

	/**
	 * @Description: http post请求json数据
	 * @param @param urls
	 * @param @param params
	 * @param @return
	 * @param @throws ClientProtocolException
	 * @param @throws IOException
	 * @author apple
	 * @date 2016年3月10日 下午3:58:15
	 */
	public static String sendPostBuffer(String urls, String params)
			throws ClientProtocolException, IOException {
		HttpPost request = new HttpPost(urls);

		StringEntity se = new StringEntity(params, HTTP.UTF_8);
		request.setEntity(se);
		// 发送请求
		@SuppressWarnings("resource")
		HttpResponse httpResponse = new DefaultHttpClient().execute(request);
		// 得到应答的字符串，这也是一个 JSON 格式保存的数据
		String retSrc = EntityUtils.toString(httpResponse.getEntity());
		request.releaseConnection();
		return retSrc;

	}
	
	
	public static String sendPostJson(String urls, String jsonParams)
			throws ClientProtocolException, IOException {
		  
        HttpClient client = new DefaultHttpClient();
        HttpPost post = new HttpPost(urls);
        
        post.setHeader("Content-Type", "application/json");
        String result = "";
        
        try {
            StringEntity s = new StringEntity(jsonParams, "utf-8");
            s.setContentEncoding(new BasicHeader(HTTP.CONTENT_TYPE, "application/json"));
            post.setEntity(s);

            // 发送请求
            HttpResponse httpResponse = client.execute(post);

            // 获取响应输入流
            InputStream inStream = httpResponse.getEntity().getContent();
            BufferedReader reader = new BufferedReader(new InputStreamReader(
                    inStream, "utf-8"));
            StringBuilder strber = new StringBuilder();
            String line = null;
            
            while ((line = reader.readLine()) != null){
            	strber.append(line + "\n");
            }
            
            inStream.close();

            if (httpResponse.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
            	result = strber.toString();
            } else {
            	logger.error("请求服务端失败");
            }

        } catch (Exception e) {
        	logger.error("请求异常:"+e.getMessage());
        }
        
        return result;
	}

	/**
	 * @Description: http请求发送xml内容
	 * @param @param urlStr
	 * @param @param xmlInfo
	 * @param @return
	 * @author dapengniao
	 * @date 2016年3月10日 下午3:58:32
	 */
	public static String sendXmlPost(String urlStr, String xmlInfo) {
		// xmlInfo xml具体字符串
		
	    logger.info("\n请求参数:\n"+xmlInfo);
		try {
			URL url = new URL(urlStr);
			URLConnection con = url.openConnection();
			con.setDoOutput(true);
			con.setRequestProperty("Pragma:", "no-cache");
			con.setRequestProperty("Cache-Control", "no-cache");
			con.setRequestProperty("Content-Type", "text/xml");
			OutputStreamWriter out = new OutputStreamWriter(
					con.getOutputStream());
			out.write(new String(xmlInfo.getBytes("utf-8")));
			out.flush();
			out.close();
			BufferedReader br = new BufferedReader(new InputStreamReader(
					con.getInputStream()));
			String lines = "";
			for (String line = br.readLine(); line != null; line = br
					.readLine()) {
				lines = lines + line;
			}
			logger.info("\n请求结果:\n"+lines);
			return lines; // 返回请求结果
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return "fail";
	}


	private static String getJsonStringFromGZIP(InputStream is) {
		String jsonString = null;
		try {
			BufferedInputStream bis = new BufferedInputStream(is);
			bis.mark(2);
			// 取前两个字节
			byte[] header = new byte[2];
			int result = bis.read(header);
			// reset输入流到开始位置
			bis.reset();
			// 判断是否是GZIP格式
			int headerData = getShort(header);
			// Gzip 流 的前两个字节是 0x1f8b
			if (result != -1 && headerData == 0x1f8b) {
				// LogUtil.i("HttpTask", " use GZIPInputStream  ");
				is = new GZIPInputStream(bis);
			} else {
				// LogUtil.d("HttpTask", " not use GZIPInputStream");
				is = bis;
			}
			InputStreamReader reader = new InputStreamReader(is, "utf-8");
			char[] data = new char[100];
			int readSize;
			StringBuffer sb = new StringBuffer();
			while ((readSize = reader.read(data)) > 0) {
				sb.append(data, 0, readSize);
			}
			jsonString = sb.toString();
			bis.close();
			reader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return jsonString;
	}

	private static int getShort(byte[] data) {
		return (data[0] << 8) | data[1] & 0xFF;
	}

	/**
	 * 构建get方式的url
	 * 
	 * @param reqUrl
	 *            基础的url地址
	 * @param params
	 *            查询参数
	 * @return 构建好的url
	 */
	public static String buildUrl(String reqUrl, Map<String, String> params) throws UnsupportedEncodingException{
		StringBuilder sbUrl = new StringBuilder();
    	sbUrl.append(reqUrl);
    	if (null != params) {
    		StringBuilder sbQuery = new StringBuilder();
        	for (Map.Entry<String, String> query : params.entrySet()) {
        		if (0 < sbQuery.length()) {
        			sbQuery.append("&");
        		}
        		if (StringUtils.isBlank(query.getKey()) && !StringUtils.isBlank(query.getValue())) {
        			sbQuery.append(query.getValue());
                }
        		if (!StringUtils.isBlank(query.getKey())) {
        			sbQuery.append(query.getKey());
        			if (!StringUtils.isBlank(query.getValue())) {
        				sbQuery.append("=");
        				sbQuery.append(URLEncoder.encode(query.getValue(), "utf-8"));
        			}        			
                }
        	}
        	if (0 < sbQuery.length()) {
        		sbUrl.append("?").append(sbQuery);
        	}
    	}
    	
    	return sbUrl.toString();
	}
	
	// 获取get请求口令支付接口JSON结果统一方法
	public static JSONObject getJsonResult(String url, JSONObject jsonObject){
		try {
			// 组装URL请求
			url += "?params="+jsonObject.toJSONString();
			logger.info("访问url="+url);
			// 请求查询批次号接口获取结果
			String result = HttpUtils.get(url);
			logger.info("访问url结果="+result);
			// 将结果解析成JSON对象
			JSONObject resultObject = JSONObject.parseObject(result);
			// 返回JSON结果
			return resultObject;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	// 获取post请求口令支付接口JSON结果统一方法
	public static JSONObject postJsonResult(String url, Map<String, Object> params){
		try {
			// json参数
			String jsonParams = JSONObject.toJSONString(params);
			logger.info("访问url="+url+",json参数="+jsonParams);
			// 请求查询批次号接口获取结果
			String result = HttpUtils.sendPostJson(url, jsonParams);
			logger.info("访问url结果="+result);
			// 将结果解析成JSON对象
			JSONObject resultObject = JSONObject.parseObject(result);
			// 返回JSON结果
			return resultObject;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	 /**
	    * 需要加密执行的
	    * @param url
	    * @param xmlInfo
	    * @return
	    * @throws Exception 
	    */
	   public static String postHttplientNeedSSL(String url,
	                                             String xmlInfo,
	                                             String cretPath,
	                                             String mrchId)
	         throws Exception{
	      //选择初始化密钥文件格式
	      KeyStore keyStore = KeyStore.getInstance("PKCS12");
	      //得到密钥文件流
	      FileInputStream instream = new FileInputStream(new File(cretPath));
	      try{
	         //用商户的ID 来解读文件
	         keyStore.load(instream, mrchId.toCharArray());
	      }finally{
	         instream.close();
	      }
	      //用商户的ID 来加载
	      SSLContext sslcontext = SSLContexts.custom().loadKeyMaterial(keyStore, mrchId.toCharArray()).build();
	      // Allow TLSv1 protocol only
	      SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(sslcontext, new String[] { "TLSv1" }, null, SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
	      //用最新的httpclient 加载密钥
	      CloseableHttpClient httpclient = HttpClients.custom().setSSLSocketFactory(sslsf).build();
	      StringBuffer ret = new StringBuffer();
	      try{
	         HttpPost httpPost = new HttpPost(url);
	         httpPost.setEntity(new StringEntity(xmlInfo));
	         CloseableHttpResponse response = httpclient.execute(httpPost);
	         try{
	            HttpEntity entity = response.getEntity();
	            if(entity != null){
	               BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(entity.getContent()));
	               String text;
	               while((text = bufferedReader.readLine()) != null){
	                  ret.append(text);
	               }
	            }
	            EntityUtils.consume(entity);
	         }finally{
	            response.close();
	         }
	      }finally{
	         httpclient.close();
	      }
	      return ret.toString();
	   }

	/**
	 * 模拟表单提交post文件上传
	 * 
	 * @param url
	 * @param file
	 * @return
	 */
	public static JSONObject httpClientUploadFile(String url, File file,Map<String,String> paramMap) {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		JSONObject resultObject = null;
		if(paramMap!=null){
			try {
				url = buildUrl(url, paramMap);
			} catch (UnsupportedEncodingException e) {
				logger.error(e);
			}
		}
		String result = "";
		// 每个post参数之间的分隔。随意设定，只要不会和其他的字符串重复即可。
		String boundary = "--------------4585696313564689";
		try {
			// 文件名
			String fileName = file.getName();
			HttpPost httpPost = new HttpPost(url);
			// 设置请求头
			httpPost.setHeader("Content-Type", "multipart/form-data; boundary="+ boundary);

			// HttpEntity builder
			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			// 字符编码
			builder.setCharset(Charset.forName("UTF-8"));
			// 模拟浏览器
			builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
			// boundary
			builder.setBoundary(boundary);
			// multipart/form-data
			builder.addPart("multipartFile", new FileBody(file));
			// binary
			// builder.addBinaryBody("name=\"multipartFile\"; filename=\"test.docx\"",
			// new FileInputStream(file), ContentType.MULTIPART_FORM_DATA,
			// fileName);// 文件流
			// 其他参数
			builder.addTextBody("filename", fileName,
					ContentType.create("text/plain", Consts.UTF_8));
			// HttpEntity
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			// 执行提交
			HttpResponse response = httpClient.execute(httpPost);
			// 响应
			HttpEntity responseEntity = response.getEntity();
			if (responseEntity != null) {
				// 将响应内容转换为字符串
				result = EntityUtils.toString(responseEntity,
						Charset.forName("UTF-8"));
			}
			logger.info("http文件上传返回：" + result);
			resultObject = JSONObject.parseObject(result);
			return resultObject;
		} catch (Exception e) {
			logger.error("http文件上传失败：", e);
		} finally {
			try {
				httpClient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return resultObject;
	}
}
