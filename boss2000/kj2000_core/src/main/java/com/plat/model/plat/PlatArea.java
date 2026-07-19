package com.plat.model.plat;

import java.io.Serializable;

import org.apache.ibatis.type.Alias;

import com.plat.model.ValueObject;

@Alias("PlatArea")
public class PlatArea  extends ValueObject implements Serializable {

	private static final long serialVersionUID = -4437550432363104735L;
	private String area_id;
	private String area_name;
	private String pid;
	private int area_type;
	public String getArea_id() {
		return area_id;
	}
	public void setArea_id(String area_id) {
		this.area_id = area_id;
	}
	public String getArea_name() {
		return area_name;
	}
	public void setArea_name(String area_name) {
		this.area_name = area_name;
	}
	public String getPid() {
		return pid;
	}
	public void setPid(String pid) {
		this.pid = pid;
	}
	public int getArea_type() {
		return area_type;
	}
	public void setArea_type(int area_type) {
		this.area_type = area_type;
	}
	
	
	
}
