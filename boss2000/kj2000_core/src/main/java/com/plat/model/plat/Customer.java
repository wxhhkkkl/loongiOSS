package com.plat.model.plat;

import java.io.Serializable;
import java.util.Date;

public class Customer implements Serializable {

	private Integer	userId;		 /* 用户ID */ 
	private String	userName;		 /* 用户名 */ 
	private String	mobile;		 /* 用户手机号 */ 
	private String	nickName;		 /* 用户昵称 */ 
	private String	email;		 /* 用户邮箱 */ 
	private String	password;		 /* 用户密码 */ 
	private Integer	age;		 /* 用户年龄 */ 
	private String	openId;		 /* 微信的openID */ 
	private String	unionId;		 /* 微信的unionID */ 
	private Integer	sex;		 /* 用户性别(0： 未知，1： 男， 2：女  ) */ 
	private Integer	status;		 /* 用户状态（0新注册；1已激活；2封杀） */ 
	private Date	createDate;		
	private Date	lastLoginDate;		
	private String	city;		 /* 城市 */ 
	private String	country;		 /* 国家 */ 
	private String	province;		 /* 省份 */ 
	private String	headimgurl;		 /* 用户头像 */ 
	private Integer	isNew;		 /* 是否新用户 1 是  2 否 */ 
	private String	couponStatus;		 /* 优惠券使用状态1：未领取 2： 已领取  3 ： 已使用 */ 
	private Integer	height;		 /* 身高 */ 
	private Double	weight;		 /* 体重 */ 
	private Date	birthday;		 /* 生日 */ 
	private String	token;		 /* 登录token */ 
	private String	clientType;		 /* 用户来源(wx : 微信  ios : 苹果  android ： 安卓) */ 
	private String	macAddress;		 /* mac地址 */ 
	private Integer	userType;		 /* 用户类型（1.普通用户  2.供应商） */ 
	private String	companyName;		 /* 公司名称 */ 

	// Constructor
	public Customer() {
	}
	
	/**
	 * full Constructor
	 */
	public Customer(Integer userId, String userName, String mobile, String nickName, String email, String password, Integer age, String openId, String unionId, Integer sex, Integer status, Date createDate, Date lastLoginDate, String city, String country, String province, String headimgurl, Integer isNew, String couponStatus, Integer height, Double weight, Date birthday, String token, String clientType, String macAddress, Integer userType, String companyName) {
		this.userId = userId;
		this.userName = userName;
		this.mobile = mobile;
		this.nickName = nickName;
		this.email = email;
		this.password = password;
		this.age = age;
		this.openId = openId;
		this.unionId = unionId;
		this.sex = sex;
		this.status = status;
		this.createDate = createDate;
		this.lastLoginDate = lastLoginDate;
		this.city = city;
		this.country = country;
		this.province = province;
		this.headimgurl = headimgurl;
		this.isNew = isNew;
		this.couponStatus = couponStatus;
		this.height = height;
		this.weight = weight;
		this.birthday = birthday;
		this.token = token;
		this.clientType = clientType;
		this.macAddress = macAddress;
		this.userType = userType;
		this.companyName = companyName;
	}

	// getter && setter
	// 在setter方法最后加上"return this;"并把返回参数改为UserInfo可以实现连缀设置属性
	
	public Integer getUserId() {
		return userId;
	}

	public Customer setUserId(Integer userId) {
		this.userId = userId;
		return this;
	}
	
	
	public String getUserName() {
		return userName;
	}

	public Customer setUserName(String userName) {
		this.userName = userName;
		return this;
	}
	
	
	public String getMobile() {
		return mobile;
	}

	public Customer setMobile(String mobile) {
		this.mobile = mobile;
		return this;
	}
	
	
	public String getNickName() {
		return nickName;
	}

	public Customer setNickName(String nickName) {
		this.nickName = nickName;
		return this;
	}
	
	
	public String getEmail() {
		return email;
	}

	public Customer setEmail(String email) {
		this.email = email;
		return this;
	}
	
	
	public String getPassword() {
		return password;
	}

	public Customer setPassword(String password) {
		this.password = password;
		return this;
	}
	
	
	public Integer getAge() {
		return age;
	}

	public Customer setAge(Integer age) {
		this.age = age;
		return this;
	}
	
	
	public String getOpenId() {
		return openId;
	}

	public Customer setOpenId(String openId) {
		this.openId = openId;
		return this;
	}
	
	
	public String getUnionId() {
		return unionId;
	}

	public Customer setUnionId(String unionId) {
		this.unionId = unionId;
		return this;
	}
	
	
	public Integer getSex() {
		return sex;
	}

	public Customer setSex(Integer sex) {
		this.sex = sex;
		return this;
	}
	
	
	public Integer getStatus() {
		return status;
	}

	public Customer setStatus(Integer status) {
		this.status = status;
		return this;
	}
	
	//@JsonSerialize(using = ShortDateSerializer.class)
	public Date getCreateDate() {
		return createDate;
	}

	public Customer setCreateDate(Date createDate) {
		this.createDate = createDate;
		return this;
	}
	
	//@JsonSerialize(using = ShortDateSerializer.class)
	public Date getLastLoginDate() {
		return lastLoginDate;
	}

	public Customer setLastLoginDate(Date lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
		return this;
	}
	
	
	public String getCity() {
		return city;
	}

	public Customer setCity(String city) {
		this.city = city;
		return this;
	}
	
	
	public String getCountry() {
		return country;
	}

	public Customer setCountry(String country) {
		this.country = country;
		return this;
	}
	
	
	public String getProvince() {
		return province;
	}

	public Customer setProvince(String province) {
		this.province = province;
		return this;
	}
	
	
	public String getHeadimgurl() {
		return headimgurl;
	}

	public Customer setHeadimgurl(String headimgurl) {
		this.headimgurl = headimgurl;
		return this;
	}
	
	
	public Integer getIsNew() {
		return isNew;
	}

	public Customer setIsNew(Integer isNew) {
		this.isNew = isNew;
		return this;
	}
	
	
	public String getCouponStatus() {
		return couponStatus;
	}

	public Customer setCouponStatus(String couponStatus) {
		this.couponStatus = couponStatus;
		return this;
	}
	
	
	public Integer getHeight() {
		return height;
	}

	public Customer setHeight(Integer height) {
		this.height = height;
		return this;
	}
	
	
	public Double getWeight() {
		return weight;
	}

	public Customer setWeight(Double weight) {
		this.weight = weight;
		return this;
	}
	
	//@JsonSerialize(using = ShortDateSerializer.class)
	public Date getBirthday() {
		return birthday;
	}

	public Customer setBirthday(Date birthday) {
		this.birthday = birthday;
		return this;
	}
	
	
	public String getToken() {
		return token;
	}

	public Customer setToken(String token) {
		this.token = token;
		return this;
	}
	
	
	public String getClientType() {
		return clientType;
	}

	public Customer setClientType(String clientType) {
		this.clientType = clientType;
		return this;
	}
	
	
	public String getMacAddress() {
		return macAddress;
	}

	public Customer setMacAddress(String macAddress) {
		this.macAddress = macAddress;
		return this;
	}
	
	
	public Integer getUserType() {
		return userType;
	}

	public Customer setUserType(Integer userType) {
		this.userType = userType;
		return this;
	}
	
	
	public String getCompanyName() {
		return companyName;
	}

	public Customer setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	
	@Override
	public String toString() {
		return "UserInfo [" + "userId=" + userId + ", userName=" + userName + ", mobile=" + mobile + ", nickName=" + nickName + ", email=" + email + ", password=" + password + ", age=" + age + ", openId=" + openId + ", unionId=" + unionId + ", sex=" + sex + ", status=" + status + ", createDate=" + createDate + ", lastLoginDate=" + lastLoginDate + ", city=" + city + ", country=" + country + ", province=" + province + ", headimgurl=" + headimgurl + ", isNew=" + isNew + ", couponStatus=" + couponStatus + ", height=" + height + ", weight=" + weight + ", birthday=" + birthday + ", token=" + token + ", clientType=" + clientType + ", macAddress=" + macAddress + ", userType=" + userType + ", companyName=" + companyName +  "]";
	}
	
}
