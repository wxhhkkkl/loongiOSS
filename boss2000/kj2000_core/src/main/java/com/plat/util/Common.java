package com.plat.util;

/**
 * @version 
 */
public class Common {


	public final static String CLSFILE = "file";
	public final static String CLSFOLDER = "folder";
	// 是否为叶子节点 1 -- 是叶子节点 0 ---非叶子节点
	public final static int ISLEAF = 1;
	public final static int ISNOTLEAF = 0;
	
	public final static String STATUS = "status";
	public final static String RESULT_DESC = "resultdesc";

	
	
	/**
	 * 接口返回状态及描述
	 */
	
	public final static String SUCCESS = "success";
	public final static String FAILURE = "failure";
	public final static String SUCCESS_CODE = "0";
	public final static String SUCCESS_MESSAGE = "成功";
	public final static String APPTYPE_NULL_CODE = "-1";
	public final static String APPTYPE_NULL_MESSAGE = "apptype为空";
	public final static String ISPID_NULL_CODE = "-2";
	public final static String ISPID_NULL_MESSAGE = "ispid为空";
	public final static String EPGID_NULL_CODE = "-3";
	public final static String EPGID_NULL_MESSAGE = "epgid为空";
	public final static String ADCLASS_NULL_CODE = "-4";
	public final static String ADCLASS_NULL_MESSAGE = "adclass为空";
	public final static String OEMID_NULL_CODE = "-5";
	public final static String OEMID_NULL_MESSAGE = "oemid为空";
	public final static String HID_NULL_CODE = "-6";
	public final static String HID_NULL_MESSAGE = "hid为空";
	public final static String UID_NULL_CODE = "-7";
	public final static String UID_NULL_MESSAGE = "uid为空";
	public final static String VERSION_NULL_CODE = "-8";
	public final static String VERSION_NULL_MESSAGE = "version为空";
	public final static String NULL_DATA_CODE = "1";
	public final static String NULL_DATA_MESSAGE = "无数据";
	public final static String INVALID_APPTYPE_CODE = "2";
	public final static String INVALID_APPTYPE_MESSAGE = "传入的apptype不正确";
	public final static String INVALID_OEMID_CODE = "3";
	public final static String INVALID_OEMID_MESSAGE = "传入的oemid不正确";
	public final static String INVALID_ADCLASS_CODE = "4";
	public final static String INVALID_ADCLASS_MESSAGE = "传入的adclass不正确";
	public final static String INVALID_ADPOS_CODE = "5";
	public final static String INVALID_ADPOS_MESSAGE = "传入的adpos不正确";
	public final static String NOT_MATCH_ADCLASS_ADPOS_CODE = "6";
	public final static String NOT_MATCH_ADCLASS_ADPOS_MESSAGE = "传入的adclass和adpos不匹配";
	public final static String INVALID_EPGID_CODE = "7";
	public final static String INVALID_EPGID_MESSAGE = "传入的epgid不正确";
	public final static String INVALID_CATE_CODE = "8";
	public final static String INVALID_CATE_MESSAGE = "传入的catcode不正确";
	// public final static String INVALID_AREACODE_CODE = "9";
	// public final static String INVALID_AREACODE_MESSAGE = "传入的areacode不正确";
	public final static String EXTRA_PARAMS_ERROR_CODE = "9";
	public final static String EXTRA_PARAMS_ERROR_MESSAGE = "附加参数不足";
	public final static String EXCEPTION_CODE = "999";
	public final static String EXCEPTION_MESSAGE = "异常错误";
	public final static String EXCEPTION_DATA = "数据异常";
	public final static String NO_DATA_CHANGE="无可修改项";
	public final static String NE_OFFLINE="设备离线";
	/**
	 * 互动接口返回状态及描述
	 */
	public final static String MOBILE_NULL_CODE = "-4";
	public final static String MOBILE_NULL_MESSAGE = "mobile为空";
	public final static String BUTTON_CODE_NULL_CODE = "-8";
	public final static String BUTTON_CODE_NULL_MESSAGE = "buttoncode为空";

	/**
	 * session信息常量
	 */
	public final static String USER_NAME = "username";
	public final static String REAL_NAME = "realname";
	public final static String USER_ID = "userId";
	public final static String ORG_NAME = "orgName";
	public final static String USER_TYPE = "userType";
	public final static String LINK_ID = "linkId";
	public final static String TOP_MENU = "topMenu";

	/**
	 * 用户类型
	 */
	public final static Integer COMMON_USER = 1;
	public final static Integer ADVER_USER = 3;
	public final static Integer AGENT_USER = 2;
	
	/**
	 * applicationConfig.properties信息常量
	 */
	public final static String PROP_IMAGEURL = "imageurl";
	public final static String PROP_QRCODE_ERRORCORRECT = "qrcode.errorcorrect";
	public final static String PROP_QRCODE_SIZE = "qrcode.size";
	/**
	 * redis参数
	 */
	public final static String REDIS_EB_KEY_NAME="EB_SEARCH_KEY_";
	public final static String REDIS_ERP_TH_KEY_NAME="ERP:TH:ORDERKEY";
	public final static String REDIS_ERP_SESSION_KEY_NAME="ERP:SESSIONCODE";
	public final static String REDIS_ERP_FH_KEY_NAME="ERP:FH:SESSIONCODE";
}
