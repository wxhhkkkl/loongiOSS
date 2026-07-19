package com.kangjia.modules.test;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kangjia.common.util.RedisUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
@Api(tags="测试")
@RestController
@RequestMapping("/test")
public class WxTest {
	@Autowired
    private RedisUtil redisUtil;
	
	public static String ACCUSS_TOKEN_KEY = "access_token";
	/**
     * 请求类型： GET
     */
    public final static String GET = "GET";

	public final static String POST = "POST";
	 /**
     * 设置Http连接属性 
     * @param conn
     *             http连接
     * @return
     * @throws ProtocolException 
     * @throws Exception 
     */
    private  void setHttpUrlConnection(HttpURLConnection conn, String requestMethod) throws Exception{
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
    private  String readResponseContent(InputStream in) throws IOException{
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
    
	public String get(String urlStr){  
		HttpURLConnection conn = null;
		try {
			// 创建URL对象
			URL url = new URL(urlStr);
			// 获取URL连接
			conn = (HttpURLConnection) url.openConnection();
			// 设置通用的请求属性
			setHttpUrlConnection(conn, GET);
			// 建立实际的连接
			conn.connect();
			// 获取响应的内容
			return readResponseContent(conn.getInputStream());
		}catch (Exception e){
			e.printStackTrace();
		}
		finally {
			if (null != conn)
				conn.disconnect();
		}
		return "";
	}

	public String getAccessTokenByAgentId(String agentId) {
		return (String) redisUtil.select(getWxConfigKey(ACCUSS_TOKEN_KEY + agentId));
	}

	public  String getWxConfigKey(String key) {
		return "wx:config:" + key;
	}
	  
	@ApiOperation(value="模板查询", notes="模板查询")
	@GetMapping(value = "/getWxModel")
	public void getWxModel() {
		String ACCESS_TOKEN = getAccessTokenByAgentId("216549");
		ACCESS_TOKEN = "28_wPgowcUIO1FlXdRwfPBKmXqYKax5MroTfJNT3esHjN-7T-HRIpMA0HyC-_LTbF6WO5i3Av6K6HMLRtS08hCBxqaCjVrFbwVcGuQ3Kzp2kZKkYvL3vjFneNEo4JHModp28G2qBatXlGIVSDZKTGLeADANAF";
		String url = "https://api.weixin.qq.com/cgi-bin/template/get_all_private_template?access_token="+ACCESS_TOKEN;
		String response = get(url);
		
		System.out.println(response);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
