package com.plat.model.plat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BannerPage implements Serializable{
	
	private static final long serialVersionUID = 7705239676911915196L;
	private Integer pageId;
	private String pageName;
	private List<BannerPageRow> rowList = new ArrayList<BannerPageRow>();
	
	
	public Integer getPageId() {
		return pageId;
	}


	public void setPageId(Integer pageId) {
		this.pageId = pageId;
	}


	public String getPageName() {
		return pageName;
	}


	public void setPageName(String pageName) {
		this.pageName = pageName;
	}


	public List<BannerPageRow> getRowList() {
		return rowList;
	}


	public void setRowList(List<BannerPageRow> rowList) {
		this.rowList = rowList;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	public BannerPage(){
		
	}


	public BannerPage(Integer pageId, String pageName) {
		super();
		this.pageId = pageId;
		this.pageName = pageName;
	}

	
	
}
