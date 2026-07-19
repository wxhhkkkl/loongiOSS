package com.plat.common;


public enum CODE {
	_200("200","请求成功"),
	_300("300","请求失败"),
	_500("500","未知异常"),
	_40001("40001","缺少必要参数"),
	_40002("40002","参数非法"),
	;

	private String code;
	private String msg;
	
	private CODE(String code,String msg) {
		this.code=code;
		this.msg=msg;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
}
