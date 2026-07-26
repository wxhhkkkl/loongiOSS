package com.kangjia.modules.service.ne.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecgframework.poi.excel.annotation.ExcelVerify;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class NeImportEntity {

	@Excel(name = "设备SN", width = 15)
	@ExcelVerify(notNull = true)
	private String neNo;
	
	/**deviceName*/
	@Excel(name = "设备别名", width = 15)
	private String deviceName;
	
	@Excel(name = "客户编码", width = 15)
	private String companyCode;
	//(客户下级机构，为空时归属到客户)
	@Excel(name = "归属机构", width = 15)
	private String companyName;
	
	@Excel(name = "管理人", width = 15)
	private String manager;
	@Excel(name = "管理人手机号", width = 15)
	private String managerPhone;
	
	@Excel(name="激活状态",width=15,replace={"待激活_1","激活_2"})
	private Integer deviceStatus;
	
	@Excel(name="运营版本",width=15,replace={"非运营_1","运营_2"})
	private Integer deviceTypeId;
	@Excel(name="套餐",width=15)
	private String tariffPackageName;
	
	@Excel(name="报告版本",width=15)
	private String deviceReport;
	
	@Excel(name="支付界面版本",width=15)
	private String paymentType;
	
	@Excel(name="业务模式",width=15)
	private Integer handleMode;
	
	@Excel(name="报告来源",width=15,replace={"康加微信+康加健康app_1","康浩云app_2","康加云app_3","心理_4","金管家app_5","好车主_6","爱展业APP_8"})
	private Integer reportSource;
	//（将重置为总次数，使用次数归零）
	@Excel(name="总充值次数",width=15)
	private String rechargeInsepectCount;
	
	//（总充值次数有值时，新充值次数失效）
	@Excel(name="新充值次数",width=15)
	private String addRentCount;
	
	@Excel(name="设备有效期开始时间",width=15)
	
	private String rentStartDate;
	@Excel(name="设备有效期结束时间",width=15)
	private String expiryDate;
	@Excel(name="省",width=15)
	private String province;

	@Excel(name="市",width=15)
	private String city;
	
	@Excel(name="区",width=15)
	private String region;
	
	@Excel(name="详细地址",width=15)
	private String address;
	
	@Excel(name = "大场景", width = 15)
	private String scene1;
	@Excel(name = "小场景", width = 15)
	private String scene2;
	
	/**remark*/
	@Excel(name = "备注", width = 15)
	private String remark;
	
	
//	public void convertsetRechargeInsepectCount(String rechargeInsepectCount){
//		Integer c =  oConvertUtils.getInteger(rechargeInsepectCount,-1);
//		if(-1!=c) {
//			this.rechargeInsepectCount=c.toString();
//		}else {//转换失败
//			this.rechargeInsepectCount=rechargeInsepectCount;
//		}
//	}
//	
//	public void convertsetAddRentCount(String addRentCount){
//		Integer c =  oConvertUtils.getInteger(addRentCount,-1);
//		if(-1!=c) {
//			this.addRentCount=c.toString();
//		}else {//转换失败
//			this.addRentCount=addRentCount;
//		}
//	}
}
