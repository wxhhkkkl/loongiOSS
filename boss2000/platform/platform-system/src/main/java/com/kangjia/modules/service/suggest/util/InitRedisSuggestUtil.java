package com.kangjia.modules.service.suggest.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.kangjia.common.util.HttpUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 指标建议Redis初始化
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Component
@Slf4j
public class InitRedisSuggestUtil{
    @Value("${api.initSaasNewPropose}")
    private String initSaasNewPropose;

    
    static ExecutorService service = Executors.newSingleThreadExecutor(); //单一线程
    /**
	 * 异步执行http的POST请求
	 * @param url
	 * @param pararms
	 * @return
	 */
	public void sendPostAsync() {
		log.info("调用初始化指标建议redis数据接口开始");
		Runnable run = new Runnable() {
            @Override
            public void run() {
            	sendPost();
            }
        };
        service.execute(run);
        log.info("调用初始化指标建议redis数据接口结束");
    }
    
    public boolean sendPost() {
		log.info("调用初始化指标建议redis数据接口:" + initSaasNewPropose);
		String result="";
		try {
			result = HttpUtils.sendPostNotParam(initSaasNewPropose);
		} catch (Exception e) {
			log.info("调用初始化指标建议redis数据接口失败：" + result);
		}
		log.info("调用初始化指标建议redis数据接口result"+result); 
		return true;
	}

}
