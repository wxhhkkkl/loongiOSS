package com.plat.model.plat;

import java.io.Serializable;

public class BannerPageCell extends Banner implements Serializable, Cloneable {
	
	private static final long serialVersionUID = 7705239676911915196L;
	private Integer banner_index;
	private String table_id;
	private Integer banner_page;
	

	public Integer getBanner_index() {
		return banner_index;
	}


	public void setBanner_index(Integer banner_index) {
		this.banner_index = banner_index;
	}




	public String getTable_id() {
		return table_id;
	}


	public void setTable_id(String table_id) {
		this.table_id = table_id;
	}


	public Integer getBanner_page() {
		return banner_page;
	}


	public void setBanner_page(Integer banner_page) {
		this.banner_page = banner_page;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	public BannerPageCell(){
		
	}
	@Override  
    public BannerPageCell clone() {  
		BannerPageCell bpc = null;  
        try{  
            bpc = (BannerPageCell)super.clone();  
        }catch(CloneNotSupportedException e) {  
            e.printStackTrace();  
        }  
        return bpc;  
    } 
	
	public void cloneBanner(Banner b){
		this.setBanner_id(b.getBanner_id());
		this.setBanner_name(b.getBanner_name());
		this.setBanner_type(b.getBanner_type());
		this.setEnable_status(b.getEnable_status());
		this.setBanner_img(b.getBanner_img());
		this.setBanner_url(b.getBanner_url());
		this.setCreate_time(b.getCreate_time());
		this.setBanner_detail(b.getBanner_detail());
		this.setCreate_user(b.getCreate_user());
		this.setRemark(b.getRemark());
		this.setBanner_company_id(b.getBanner_company_id());
		this.setCompany_id(b.getCompany_id());
		this.setCompany_name(b.getCompany_name());
		this.setBanner_hierarchy(b.getBanner_hierarchy());
		this.setRealName(b.getRealName());
		this.setUsername(b.getUsername());
		this.setHierarchy(b.getHierarchy());
		this.setStart_date(b.getStart_date());
		this.setEnd_date(b.getEnd_date());
		
	}
	
}
