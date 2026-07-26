package com.plat.model.plat;

import java.io.Serializable;

import org.apache.ibatis.type.Alias;

import com.plat.model.ValueObject;

@Alias("PlatXTBM")
public class PlatXTBM  extends ValueObject implements Serializable {

	private static final long serialVersionUID = -4437550433763204736L;
	
	private String xtbmId;
	private int id;
	private String name;
	private int pid;
	private String groupId;
	private int orderNo;
	private int valid=1;
	private String remark;
	public String getXtbmId() {
		return xtbmId;
	}
	public void setXtbmId(String xtbmId) {
		this.xtbmId = xtbmId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
//		setXtbmId(this.groupId+"-"+this.id);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getGroupId() {
		return groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
		//if(this.id!=0){//这里有问题
//			setXtbmId(this.groupId+"-"+this.id);
		//}
	}
	public int getOrderNo() {
		return orderNo;
	}
	public void setOrderNo(int orderNo) {
		this.orderNo = orderNo;
	}
	public boolean isValid() {
		return valid == 1? true:false;
	}
	/*public void setValid(boolean valid) {
		this.valid = valid;
	}*/
	public void setValid(int valid) {
		this.valid = valid;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	
}
