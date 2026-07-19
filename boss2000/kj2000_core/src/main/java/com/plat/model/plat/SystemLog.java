package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.plat.model.ValueObject;

/**
 * 系统日志
 */
@Alias(value="SystemLog")
public class SystemLog extends ValueObject implements java.io.Serializable{
	private Date stamp;
	private Date starttime;
	private Date endtime;
	private Integer seqno;
	private String action;
	private String actionname;
	private String method;
	private String params;
	private String result;
	private String operator;
	private Integer timelength;
	private String exception;
	private Integer isexception;

	public Date getStarttime() {
		return starttime;
	}

	public void setStarttime(Date starttime) {
		this.starttime = starttime;
	}

	public Date getEndtime() {
		return endtime;
	}

	public void setEndtime(Date endtime) {
		this.endtime = endtime;
	}

	public Date getStamp() {
		return stamp;
	}

	public void setStamp(Date stamp) {
		this.stamp = stamp;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public Integer getSeqno() {
		return seqno;
	}

	public void setSeqno(Integer seqno) {
		this.seqno = seqno;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getActionname() {
		return actionname;
	}

	public void setActionname(String actionname) {
		this.actionname = actionname;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getParams() {
		return params;
	}

	public void setParams(String params) {
		this.params = params;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public Integer getTimelength() {
		return timelength;
	}

	public void setTimelength(Integer timelength) {
		this.timelength = timelength;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}

	public Integer getIsexception() {
		return isexception;
	}

	public void setIsexception(Integer isexception) {
		this.isexception = isexception;
	}

}
