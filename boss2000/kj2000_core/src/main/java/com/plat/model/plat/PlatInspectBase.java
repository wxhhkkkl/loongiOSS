package com.plat.model.plat;

import java.io.Serializable;
import java.util.Date;

public class PlatInspectBase implements Serializable{
	
	public static Integer ISCHARGE_YES = 2;
	public static Integer ISCHARGE_NO = 1;
	
	private Long inspect_base_id;	//报告表id
	private Integer device_id;		//设备id
	private Long customer_id;		//客户表id
	private Long dept_id;			//组织id
	private String report_code;		
	private String hierarchy;		//设备层级
	private Integer is_charge;		//是否收费 1不收费 2收费
	private Double bill_amount;
	private Integer inspect_type;	//检测报告类型 1 实名报告 2昵称报告
	private Date inspect_date;		//扫码创建报告时间
	private Date report_date;		//黑报告生成时间
	private Integer report_type;	//报告类型  1：正常版 2：简版 3: 大机器 4 :桌面机
	private Integer device_type;	//设备类型 1 大机器 2 桌面机
	private String sn_num;			
	private String mac_address;		
	private Integer heart_rate;		//心率
	private Integer status;			//有效状态（0：无效， 1：有效）
	private String name;			//报告人姓名
	private Integer age;			//报告人年龄
	private Integer sex;			//报告人性别	
	private Integer height;			//报告人身高
	private Integer weight;			//报告人体重
	private String ranking;			//总分排名
	private Integer total_score;		//总分
	public Long getInspect_base_id() {
		return inspect_base_id;
	}
	public void setInspect_base_id(Long inspect_base_id) {
		this.inspect_base_id = inspect_base_id;
	}
	public Integer getDevice_id() {
		return device_id;
	}
	public void setDevice_id(Integer device_id) {
		this.device_id = device_id;
	}
	public Long getCustomer_id() {
		return customer_id;
	}
	public void setCustomer_id(Long customer_id) {
		this.customer_id = customer_id;
	}
	public Long getDept_id() {
		return dept_id;
	}
	public void setDept_id(Long dept_id) {
		this.dept_id = dept_id;
	}
	public String getReport_code() {
		return report_code;
	}
	public void setReport_code(String report_code) {
		this.report_code = report_code;
	}
	public String getHierarchy() {
		return hierarchy;
	}
	public void setHierarchy(String hierarchy) {
		this.hierarchy = hierarchy;
	}
	public Integer getIs_charge() {
		return is_charge;
	}
	public void setIs_charge(Integer is_charge) {
		this.is_charge = is_charge;
	}
	public Double getBill_amount() {
		return bill_amount;
	}
	public void setBill_amount(Double bill_amount) {
		this.bill_amount = bill_amount;
	}
	public Integer getInspect_type() {
		return inspect_type;
	}
	public void setInspect_type(Integer inspect_type) {
		this.inspect_type = inspect_type;
	}
	public Date getInspect_date() {
		return inspect_date;
	}
	public void setInspect_date(Date inspect_date) {
		this.inspect_date = inspect_date;
	}
	public Date getReport_date() {
		return report_date;
	}
	public void setReport_date(Date report_date) {
		this.report_date = report_date;
	}
	public Integer getReport_type() {
		return report_type;
	}
	public void setReport_type(Integer report_type) {
		this.report_type = report_type;
	}
	public Integer getDevice_type() {
		return device_type;
	}
	public void setDevice_type(Integer device_type) {
		this.device_type = device_type;
	}
	public String getSn_num() {
		return sn_num;
	}
	public void setSn_num(String sn_num) {
		this.sn_num = sn_num;
	}
	public String getMac_address() {
		return mac_address;
	}
	public void setMac_address(String mac_address) {
		this.mac_address = mac_address;
	}
	public Integer getHeart_rate() {
		return heart_rate;
	}
	public void setHeart_rate(Integer heart_rate) {
		this.heart_rate = heart_rate;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public Integer getSex() {
		return sex;
	}
	public void setSex(Integer sex) {
		this.sex = sex;
	}
	public Integer getHeight() {
		return height;
	}
	public void setHeight(Integer height) {
		this.height = height;
	}
	public Integer getWeight() {
		return weight;
	}
	public void setWeight(Integer weight) {
		this.weight = weight;
	}
	public String getRanking() {
		return ranking;
	}
	public void setRanking(String ranking) {
		this.ranking = ranking;
	}
	public Integer getTotal_score() {
		return total_score;
	}
	public void setTotal_score(Integer totl_score) {
		this.total_score = totl_score;
	}
	public PlatInspectBase(Long inspect_base_id, Integer device_id, Long customer_id, Long dept_id, String report_code,
			String hierarchy, Integer is_charge, Double bill_amount, Integer inspect_type, Date inspect_date,
			Date report_date, Integer report_type, Integer device_type, String sn_num, String mac_address,
			Integer heart_rate, Integer status, String name, Integer age, Integer sex, Integer height, Integer weight,
			String ranking, Integer totl_score) {
		super();
		this.inspect_base_id = inspect_base_id;
		this.device_id = device_id;
		this.customer_id = customer_id;
		this.dept_id = dept_id;
		this.report_code = report_code;
		this.hierarchy = hierarchy;
		this.is_charge = is_charge;
		this.bill_amount = bill_amount;
		this.inspect_type = inspect_type;
		this.inspect_date = inspect_date;
		this.report_date = report_date;
		this.report_type = report_type;
		this.device_type = device_type;
		this.sn_num = sn_num;
		this.mac_address = mac_address;
		this.heart_rate = heart_rate;
		this.status = status;
		this.name = name;
		this.age = age;
		this.sex = sex;
		this.height = height;
		this.weight = weight;
		this.ranking = ranking;
		this.total_score = totl_score;
	}
	public PlatInspectBase() {
		super();
	}
	
	
	
}
