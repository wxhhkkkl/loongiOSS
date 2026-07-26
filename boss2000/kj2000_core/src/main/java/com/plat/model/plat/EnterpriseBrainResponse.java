package com.plat.model.plat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
public class EnterpriseBrainResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 7143433065402197432L;
	private Integer tableId;
	private String tableName;
	private List data=new ArrayList();

	
	public EnterpriseBrainResponse() {
		super();
	}
	public EnterpriseBrainResponse(Integer tableId, String tableName) {
		super();
		this.tableId = tableId;
		this.tableName = tableName;
	}
	public Integer getTableId() {
		return tableId;
	}
	public void setTableId(Integer tableId) {
		this.tableId = tableId;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public List getData() {
		if(data==null){
			data=new ArrayList();
		}
		return data;
	}
	public void setData(List data) {
		this.data = data;
	}
	public void putData(Object obj){
		this.data.add(obj);
	}
}
