package com.plat.action.quantz;


import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;

import com.plat.service.plat.ErpService;
import com.plat.util.DateUtil;

import net.sf.json.JSONObject;



public class ErpWorkJob {
	Logger logger = Logger.getLogger(ErpWorkJob.class);
	@Resource
    private ErpService erpService;
	@Value("${erp.password}")
    private String erpPassword;
	@Value("${erp.userName}")
    private String erpUserName;
	
	public void runErpWorkJob(){
		//登录获取session
		String sessionCode = getSessionCode(erpUserName,erpPassword);
		if (sessionCode==null) {
			logger.info("登录获取session失败,"+DateUtil.getCurrentTime());
		}else{
			salesReturnDeliver(sessionCode);
			payOrderDeliver(sessionCode);
		}
		//登出
	//	logOutUser(sessionCode);
		
    }
	//登出
	private void logOutUser(String sessionCode) {
		String json = "{session:\""+sessionCode+"\"}"; //本接口只需附加上会话凭证即可，没有额外参数。
        try{
            URL url = new URL("http://39.105.193.238:81/SYSA/mobilephone/logout.asp");
            HttpURLConnection cn = (HttpURLConnection) url.openConnection();
            cn.setDoOutput(true);
            cn.setDoInput(true);
            cn.setUseCaches(false);
            cn.setInstanceFollowRedirects(true);
            cn.setRequestMethod("POST");
            //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
            cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
            cn.connect();
            OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
            out.append(json);
            out.flush();
            out.close();
            int length = (int) cn.getContentLength();
            InputStream is = cn.getInputStream();
            if (length != -1) {
                byte[] data = new byte[length];
                byte[] temp = new byte[512];
                int readLen = 0;
                int destPos = 0;
                while ((readLen = is.read(temp)) > 0) {
                    System.arraycopy(temp, 0, data, destPos, readLen);
                    destPos += readLen;
                }
                String result = new String(data, "UTF-8");
            }
        } catch(Exception e) {
        	logger.error("登出重置session失败",e);
        }
    }
		

	//登入
	private String getSessionCode(String userName,String password) {
		return erpService.getSessionCode(userName, password);
	}


	/**
	 * 发货
	 * */
	private void payOrderDeliver(String sessionCode) {
		try {
			logger.info("发货单同步开始："+DateUtil.getCurrentTime());
			erpService.payOrderDeliverService(sessionCode,null);
			logger.info("发货单同步结束："+DateUtil.getCurrentTime());
		} catch (Exception e) {
			logger.error("发货单同步失败",e);
		}
		
	}
	
	/**
	 * 退货
	 * */
	private void salesReturnDeliver(String sessionCode) {
		try {
			logger.info("退货单同步开始："+DateUtil.getCurrentTime());
			erpService.salesReturnDeliverService(sessionCode);
			logger.info("退货单同步结束："+DateUtil.getCurrentTime());
		} catch (Exception e) {
			logger.error("退货单同步失败",e);
		}
	}
}
