package com.plat.util.sys;

import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanInitializationException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.config.PropertyPlaceholderConfigurer;
import org.springframework.stereotype.Component;


/**
 * 配置文件
 * @author NIUZHEN
 *
 */
@Component

public class SysProperty extends PropertyPlaceholderConfigurer {
	private Logger logger = Logger.getLogger(SysProperty.class);

	private static SysProperty instance ;

	private Properties prop;
	
	/*==================== 短信相关配置 ====================*/

	private  static final String dxBaseUrl="dx.baseUrl";
	
	private  static final String dxUserId="dx.userId";
	
	private static final String dxPassword="dx.password";
	
	private static final String wxDxBaseUrl="wx.dx.baseUrl";
	
	/*==================== 图片相关配置 ====================*/
	private static final String  projectImageEdnpoint="jiankangzhan.oss.endpoint";
	public String getProjectImageEdnpoint() {
		return getValue(projectImageEdnpoint);
	}
	private static final String projectImageAccessKeyId = "jiankangzhan.oss.accessKeyId";
	public String getProjectImageAccessKeyId() {
		return getValue(projectImageAccessKeyId);
	}
	private static final String projectImageAccessKeySecret = "jiankangzhan.oss.accessKeySecret";
	public String getProjectImageAccessKeySecret() {
		return getValue(projectImageAccessKeySecret);
	}
	private static final String projectImageBucket = "jiankangzhan.oss.bucket";
	public String getProjectImageBucket() {
		return getValue(projectImageBucket);
	}
	private static final String  projectImageUrl="jiankangzhan.oss.imagedomain";
	private static final String imageMaxSize="imageMaxSize";
	public String getProjectImageUrl() {
		return getValue(projectImageUrl);
	}
	public int getImageMaxSize() {
		return getValue(imageMaxSize)==null?0:Integer.valueOf(getValue(imageMaxSize));
	}
	/*==================== 设备控制相关配置 ====================*/
	private static final String deviceControlApiIp="device.control.api.ip";
	
	private static final String deviceControlApiPath="device.control.api.path";
	
	
	
	private static final String deviceControlApiId="device.control.api.id";
	
	private static final String deviceControlApiKey= "device.control.api.key";
	
	private static final String deviceControlApiVersion="device.control.api.version";
	
	/*==================== 设备分销调用切换支付通道 ====================*/
	private static final String deviceControlApiDeviceSynchroPath = "device.control.api.deviceSynchro.path";
	/*==================== 设备配置版本查询====================*/
	public static final String neUploadConfigInfo = "device.control.api.neUploadConfigInfo.path";
	
	
	private static final String mapKey="gaode.mapKey";
	
	private static final String mapApi="gaode.locationApi";
	
	private static final String wxAppId="appId";
	
	private static final String wxMchId="mchId";
	
	private static final String wxMchKey="mchKey";
	
	private static final String spreadUrl="voucherspreadurl";

	private static final String profitSwitch="profit.switch";

	private static final String orderCheck="order.check.period";

	private static final String statSync="device.control.statSync";

	private static final String gdSwtich="gaode.updateSwitch";

	public static SysProperty getInstance() {
		if(instance==null){
			instance = new SysProperty();
		}
		return instance;
	}

	public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
		try {
			prop = mergeProperties();
			convertProperties(prop);
			processProperties(beanFactory, prop);

		} catch (IOException ex) {
			logger.error(ex);
			throw new BeanInitializationException("Could not load properties",ex);
		}
	}

	public void setValue(String key, String value) {
		instance.prop.put(key, value);
	}

	public String getValue(String key) {
		return instance.prop.getProperty(key);
	}
	
	public String getValue(String key, String defaultValue) {
		return instance.prop.getProperty(key, defaultValue);
	}

	public Properties getProperties() {
		return prop;
	}

	public String getDxBaseUrl() {
		return getValue(dxBaseUrl);
	}

	public String getDxUserId() {
		return getValue(dxUserId);
	}

	public String getDxPassword() {
		return getValue(dxPassword);
	}

	public String getWxDxBaseUrl() {
		return getValue(wxDxBaseUrl);
	}

	public String getDeviceControlApiIp() {
		return getValue(deviceControlApiIp);
	}


	public String getDeviceControlApiPath() {
		return getValue(deviceControlApiPath);
	}

	public String getDeviceControlApiId() {
		return getValue(deviceControlApiId);
	}

	public String getDeviceControlApiKey() {
		return getValue(deviceControlApiKey);
	}

	public String getDeviceControlApiVersion() {
		return getValue(deviceControlApiVersion);
	}
	
	public String getDeviceControlApiDeviceSynchroPath() {
		return getValue(deviceControlApiDeviceSynchroPath);
	}
	
	public  String getWxappid() {
		return getValue(wxAppId);
	}
	public String getWxmchid() {
		return getValue(wxMchId);
	}
	public String getWxmchkey() {
		return getValue(wxMchKey);
	}
	public String getMapkey() {
		return mapKey;
	}
	public String getMapapi() {
		return mapApi;
	}
	public String getSpreadRul() {
		return getValue(spreadUrl);
	}
	public String getProfitSwitch(){
		return getValue(profitSwitch);
	}
	public String getOrderCheckPeriod(){
		return getValue(orderCheck);
	}
	public String getStatSyncFlag(){
		return getValue(statSync);
	}
	public String getGdSwtich(){
		return getValue(gdSwtich);
	}
}
