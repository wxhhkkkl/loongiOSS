package com.kangjia.common.util;


import com.kangjia.common.util.EncryptionUtils;
import com.kangjia.common.util.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import net.sf.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @author zjw
 * @date 2019/2/27
 */
@Slf4j
@Component
public class NewSMSUtils {
	
    @Value("${api.sms.ip}")
    private String smsIp;
    
    
    /**
     * 发送短信
     * @Author cwh
     * @Description
     * @Date 10:33 2019/2/27
     * @Param [mobile, captchaCode, dxIp]
     * @return java.lang.String
     **/
    public boolean sendCode(String mobile, String captchaCode){
    	String retString = sendCode(mobile, captchaCode, "kjcd", null);
        JSONObject response = JSONObject.fromObject(retString);
        if(response!=null && response.getBoolean("success")) {
        	return true;
        }
        return false;
    }

    /**
     * 发送短信
     * @Author cwh
     * @Description
     * @Date 10:33 2019/2/27
     * @Param [mobile, captchaCode, dxIp]
     * @return java.lang.String
     **/
    public String sendCode(String mobile, String captchaCode, String source,String terminalType){
        Map<String, Object> params = new HashMap<>();
        params.put("mobile", mobile);
        params.put("templateParam", captchaCode);
        params.put("smsType", 1);
        params.put("timeStamp", System.currentTimeMillis()+"");
        //加密获取秘钥
        String sign = EncryptionUtils.promotionEncryption(params);
        params.put("sign", sign);
        params.put("source", source);
        params.put("terminalType", terminalType);
        JSONObject reqJson = JSONObject.fromObject(params);
        String reqUrl = smsIp + "/IFI/SMS/SMS_04";
        log.info(mobile+"发送短信请求url："+reqUrl+",参数:"+params);
        String result = HttpUtils.sendPostCard(reqUrl, reqJson);
        log.info(mobile+"调用发送短信接口返回结果" + result + ",验证码:" + captchaCode);
        return result;
    }

    public static void main(String[] args) {
      /* String result = sendCode("17710511190", "60120-WxTokenJob", "http://47.95.41.135:9666", "wx", "kj");
       System.out.println(result);*/
    }
}
