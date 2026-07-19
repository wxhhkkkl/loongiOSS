package com.plat.model.plat;

import java.io.Serializable;

import org.apache.ibatis.type.Alias;

import com.plat.model.ValueObject;

@Alias("PlatDictionary")
public class PlatDictionary extends ValueObject implements Serializable {

    private static final long serialVersionUID = -4437550469763204736L;
	private Integer id;
	private String keyname;
	private String keyvalue;
	private Integer status;
	private Integer parentid;
	private String parentname;
	private String parentvalue;
	private Integer parentstatus;
	private String cacheKeyvalue;		//非数据库字段，仅为清除缓存用

	public Integer getParentid() {
		return parentid;
	}

	public void setParentid(Integer parentid) {
		this.parentid = parentid;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getKeyname() {
		return keyname;
	}

	public void setKeyname(String keyname) {
		this.keyname = keyname;
	}

	public String getKeyvalue() {
		return keyvalue;
	}

	public void setKeyvalue(String keyvalue) {
		this.keyvalue = keyvalue;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getParentname() {
		return parentname;
	}

	public void setParentname(String parentname) {
		this.parentname = parentname;
	}

	public String getParentvalue() {
		return parentvalue;
	}

	public void setParentvalue(String parentvalue) {
		this.parentvalue = parentvalue;
	}

	public Integer getParentstatus() {
		return parentstatus;
	}

	public void setParentstatus(Integer parentstatus) {
		this.parentstatus = parentstatus;
	}

	public String getCacheKeyvalue() {
		return cacheKeyvalue;
	}

	public void setCacheKeyvalue(String cacheKeyvalue) {
		this.cacheKeyvalue = cacheKeyvalue;
	}

}
