package com.plat.model.plat;

import java.io.Serializable;
import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("Banner")
public class Banner implements Serializable{
	
	private static final long serialVersionUID = 7705239676911915196L;
	private int banner_id;
	private String banner_name;
	private String banner_type;
	private String enable_status;
	private String banner_img;
	private String banner_url;
	private String create_time;
	private String banner_detail;
	private String create_user ;
	private String remark;
	
	private Integer banner_company_id;
	private Integer company_id;
	private String company_name;
	private String banner_hierarchy;
	private String realName;
	private String username;
	private String hierarchy;
	private Date start_date;
	private Date end_date;
	private String title_name;
	private String title_msg;
	private String icon_url;
	private String icon_name;
	
	public Banner(){
		
	}

	public String getIcon_url() {
		return icon_url;
	}

	public void setIcon_url(String icon_url) {
		this.icon_url = icon_url;
	}

	public String getIcon_name() {
		return icon_name;
	}

	public void setIcon_name(String icon_name) {
		this.icon_name = icon_name;
	}

	public String getTitle_name() {
		return title_name;
	}

	public void setTitle_name(String title_name) {
		this.title_name = title_name;
	}

	public String getTitle_msg() {
		return title_msg;
	}

	public void setTitle_msg(String title_msg) {
		this.title_msg = title_msg;
	}

	public String getHierarchy() {
		return hierarchy;
	}

	public void setHierarchy(String hierarchy) {
		this.hierarchy = hierarchy;
	}

	public Date getStart_date() {
		return start_date;
	}

	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}

	public Date getEnd_date() {
		return end_date;
	}

	public void setEnd_date(Date end_date) {
		this.end_date = end_date;
	}

	public String getRealName() {
		return realName;
	}

	public void setRealName(String realName) {
		this.realName = realName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public int getBanner_id() {
		return banner_id;
	}

	public void setBanner_id(int banner_id) {
		this.banner_id = banner_id;
	}

	public String getBanner_name() {
		return banner_name;
	}

	public void setBanner_name(String banner_name) {
		this.banner_name = banner_name;
	}

	public String getBanner_type() {
		return banner_type;
	}

	public void setBanner_type(String banner_type) {
		this.banner_type = banner_type;
	}

	public String getEnable_status() {
		return enable_status;
	}

	public void setEnable_status(String enable_status) {
		this.enable_status = enable_status;
	}

	public String getBanner_img() {
		return banner_img;
	}

	public void setBanner_img(String banner_img) {
		this.banner_img = banner_img;
	}

	public String getBanner_url() {
		return banner_url;
	}

	public void setBanner_url(String banner_url) {
		this.banner_url = banner_url;
	}

	public String getCreate_time() {
		return create_time;
	}

	public void setCreate_time(String create_time) {
		this.create_time = create_time;
	}

	public String getBanner_detail() {
		return banner_detail;
	}

	public void setBanner_detail(String banner_detail) {
		this.banner_detail = banner_detail;
	}

	public String getCreate_user() {
		return create_user;
	}

	public void setCreate_user(String create_user) {
		this.create_user = create_user;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getBanner_company_id() {
		return banner_company_id;
	}

	public void setBanner_company_id(Integer banner_company_id) {
		this.banner_company_id = banner_company_id;
	}

	public Integer getCompany_id() {
		return company_id;
	}

	public void setCompany_id(Integer company_id) {
		this.company_id = company_id;
	}

	public String getCompany_name() {
		return company_name;
	}

	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}

	public String getBanner_hierarchy() {
		return banner_hierarchy;
	}

	public void setBanner_hierarchy(String banner_hierarchy) {
		this.banner_hierarchy = banner_hierarchy;
	}
}
