package com.plat.model.plat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BannerPageRow implements Serializable{
	
	private static final long serialVersionUID = 7705239676911915196L;
	private String id;
	private String name;
	private List<BannerPageCell> cellList = new ArrayList<BannerPageCell>();
	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}




	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public List<BannerPageCell> getCellList() {
		return cellList;
	}



	public void setCellList(List<BannerPageCell> cellList) {
		this.cellList = cellList;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public BannerPageRow(){
		
	}



	public BannerPageRow(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
