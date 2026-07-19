package com.kangjia.modules.openApi.ne.entry;

import com.kangjia.modules.service.ne.entity.Ne;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class NeInfo extends Ne{
	
	private String snNum;
	private String deviceStatusName;//设备状态0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货
	private String deviceReportName;//报告版本
	private String paymentTypeName;//支付页面类型
	private String userRegisterVerName;//用户注册版本
	private String handleModeName;//业务模式
	private String deviceTypeIdName;//运营版本1非运营；2运营
	private String tariffPackageIdName;//套餐
	private String validityPeriod;//设备有效期
	private Integer validityInspectedCount;//套餐剩余次数
	private String onlineStatusName;//在线状态
	
	public NeInfo() {
		 
	}
	public NeInfo(String neNo) {
		 this.snNum=neNo;
	}
	
}
