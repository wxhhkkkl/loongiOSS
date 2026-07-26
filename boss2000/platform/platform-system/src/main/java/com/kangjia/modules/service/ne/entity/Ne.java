package com.kangjia.modules.service.ne.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 设备
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Data
@TableName("ne")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne对象", description="设备")
public class Ne {
    
	/**设备ID*/
	@Excel(name = "设备ID", width = 15)
    @ApiModelProperty(value = "设备ID")
	@TableId
	private java.lang.Integer neId;
	/**所属代理商*/
	@Excel(name = "所属代理商", width = 15)
    @ApiModelProperty(value = "所属代理商")
	private java.lang.Integer companyId;
	/**设备SN*/
	@Excel(name = "设备SN", width = 15)
    @ApiModelProperty(value = "设备SN")
	private java.lang.String neNo;
	/**carNumber*/
	@Excel(name = "carNumber", width = 15)
    @ApiModelProperty(value = "carNumber")
	private java.lang.String carNumber;
	/**2G卡号*/
	@Excel(name = "2G卡号", width = 15)
    @ApiModelProperty(value = "2G卡号")
	private java.lang.String neSimcardNo;
	/**4G-IMEI*/
	@Excel(name = "4G-IMEI", width = 15)
    @ApiModelProperty(value = "4G-IMEI")
	private java.lang.String neImei;
	/**4g运营商*/
	@Excel(name = "4g运营商", width = 15)
    @ApiModelProperty(value = "4g运营商")
	private java.lang.String neLteIsp;
	/**4g模块供应商*/
	@Excel(name = "4g模块供应商", width = 15)
    @ApiModelProperty(value = "4g模块供应商")
	private java.lang.String neLteSupplier;
	/**neModelId*/
	@Excel(name = "neModelId", width = 15)
    @ApiModelProperty(value = "neModelId")
	private java.lang.Integer neModelId;
	/**maxLocatCount*/
	@Excel(name = "maxLocatCount", width = 15)
    @ApiModelProperty(value = "maxLocatCount")
	private java.lang.Integer maxLocatCount;
	/**alarmTime*/
	@Excel(name = "alarmTime", width = 15)
    @ApiModelProperty(value = "alarmTime")
	private java.lang.String alarmTime;
	/**ackStatus*/
	@Excel(name = "ackStatus", width = 15)
    @ApiModelProperty(value = "ackStatus")
	private java.lang.Integer ackStatus;
	/**ackUser*/
	@Excel(name = "ackUser", width = 15)
    @ApiModelProperty(value = "ackUser")
	private java.lang.String ackUser;
	/**ackTime*/
	@Excel(name = "ackTime", width = 15)
    @ApiModelProperty(value = "ackTime")
	private java.lang.String ackTime;
	/**ackRemark*/
	@Excel(name = "ackRemark", width = 15)
    @ApiModelProperty(value = "ackRemark")
	private java.lang.String ackRemark;
	/**isUsed*/
	@Excel(name = "isUsed", width = 15)
    @ApiModelProperty(value = "isUsed")
	private java.lang.Integer isUsed;
	/**protocolType*/
	@Excel(name = "protocolType", width = 15)
    @ApiModelProperty(value = "protocolType")
	private java.lang.Integer protocolType;
	/**isVisible*/
	@Excel(name = "isVisible", width = 15)
    @ApiModelProperty(value = "isVisible")
	private java.lang.Integer isVisible;
	/**报告延迟多少秒推送*/
	@Excel(name = "报告延迟多少秒推送", width = 15)
    @ApiModelProperty(value = "报告延迟多少秒推送")
	private java.lang.Integer reportDelaysecond;
	/**onlineTime*/
	@Excel(name = "onlineTime", width = 15)
    @ApiModelProperty(value = "onlineTime")
	private java.lang.String onlineTime;
	/**在线状态 0离线1在线*/
	@Excel(name = "在线状态 0离线1在线", width = 15)
    @ApiModelProperty(value = "在线状态 0离线1在线")
	private java.lang.Integer onlineStatus;
	/**离线时间*/
	@Excel(name = "离线时间", width = 15)
    @ApiModelProperty(value = "离线时间")
	private java.lang.String offlineTime;
	/**设备激活时间*/
	@Excel(name = "设备激活时间", width = 15)
    @ApiModelProperty(value = "设备激活时间")
	private java.lang.String activeTime;
	/**lastServiceTime*/
	@Excel(name = "lastServiceTime", width = 15)
    @ApiModelProperty(value = "lastServiceTime")
	private java.lang.String lastServiceTime;
	/**设备权限*/
	@Excel(name = "设备权限", width = 15)
    @ApiModelProperty(value = "设备权限")
	private java.lang.String hierarchy;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
	private java.lang.String remark;
	/**replyNumber*/
	@Excel(name = "replyNumber", width = 15)
    @ApiModelProperty(value = "replyNumber")
	private java.lang.Integer replyNumber;
	/**replyTime*/
	@Excel(name = "replyTime", width = 15)
    @ApiModelProperty(value = "replyTime")
	private java.lang.String replyTime;
	/**dealTime*/
	@Excel(name = "dealTime", width = 15)
    @ApiModelProperty(value = "dealTime")
	private java.lang.String dealTime;
	/**deviceLocateTime*/
	@Excel(name = "deviceLocateTime", width = 15)
    @ApiModelProperty(value = "deviceLocateTime")
	private java.lang.String deviceLocateTime;
	/**设备状态0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货*/
	@Excel(name = "设备状态0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货", width = 15)
    @ApiModelProperty(value = "设备状态0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货")
	private java.lang.Integer deviceStatus;
	/**moveStatus*/
	@Excel(name = "moveStatus", width = 15)
    @ApiModelProperty(value = "moveStatus")
	private java.lang.Integer moveStatus;
	/**deviceBatterypower*/
	@Excel(name = "deviceBatterypower", width = 15)
    @ApiModelProperty(value = "deviceBatterypower")
	private java.math.BigDecimal deviceBatterypower;
	/**stopTime*/
	@Excel(name = "stopTime", width = 15)
    @ApiModelProperty(value = "stopTime")
	private java.lang.Integer stopTime;
	/**moveTime*/
	@Excel(name = "moveTime", width = 15)
    @ApiModelProperty(value = "moveTime")
	private java.lang.Integer moveTime;
	/**totalMoveTime*/
	@Excel(name = "totalMoveTime", width = 15)
    @ApiModelProperty(value = "totalMoveTime")
	private java.lang.Integer totalMoveTime;
	/**deviceMode*/
	@Excel(name = "deviceMode", width = 15)
    @ApiModelProperty(value = "deviceMode")
	private java.lang.Integer deviceMode;
	/**deviceIntervalTime*/
	@Excel(name = "deviceIntervalTime", width = 15)
    @ApiModelProperty(value = "deviceIntervalTime")
	private java.lang.Integer deviceIntervalTime;
	/**deviceTraceInterval*/
	@Excel(name = "deviceTraceInterval", width = 15)
    @ApiModelProperty(value = "deviceTraceInterval")
	private java.lang.Integer deviceTraceInterval;
	/**高德地图id*/
	@Excel(name = "高德地图id", width = 15)
    @ApiModelProperty(value = "高德地图id")
	private java.lang.Integer gdcloudId;
	/**deviceImei*/
	@Excel(name = "deviceImei", width = 15)
    @ApiModelProperty(value = "deviceImei")
	private java.lang.String deviceImei;
	/**deviceImsi*/
	@Excel(name = "deviceImsi", width = 15)
    @ApiModelProperty(value = "deviceImsi")
	private java.lang.String deviceImsi;
	/**4G卡号*/
	@Excel(name = "4G卡号", width = 15)
    @ApiModelProperty(value = "4G卡号")
	private java.lang.String deviceIccid;
	/**系统版本，Bootloader*/
	@Excel(name = "系统版本，Bootloader", width = 15)
    @ApiModelProperty(value = "系统版本，Bootloader")
	private java.lang.String systemVer;
	/**软件版本，机器人版本*/
	@Excel(name = "软件版本，机器人版本", width = 15)
    @ApiModelProperty(value = "软件版本，机器人版本")
	private java.lang.String softwareVer;
	/**硬件版本，主板*/
	@Excel(name = "硬件版本，主板", width = 15)
    @ApiModelProperty(value = "硬件版本，主板")
	private java.lang.String hardwareVer;
	/**固件版本，测量球*/
	@Excel(name = "固件版本，测量球", width = 15)
    @ApiModelProperty(value = "固件版本，测量球")
	private java.lang.String firmwareVer;
	/**res 版本号*/
	@Excel(name = "res 版本号", width = 15)
    @ApiModelProperty(value = "res 版本号")
	private java.lang.String resourceVer;
	/**长链接版本*/
	@Excel(name = "长链接版本", width = 15)
    @ApiModelProperty(value = "长链接版本")
	private java.lang.String keepaliveVer;
	/**内存信息*/
	@Excel(name = "内存信息", width = 15)
    @ApiModelProperty(value = "内存信息")
	private java.lang.String memoryInfo;
	/**locateWay*/
	@Excel(name = "locateWay", width = 15)
    @ApiModelProperty(value = "locateWay")
	private java.lang.Integer locateWay;
	/**地理位置*/
	@Excel(name = "地理位置", width = 15)
    @ApiModelProperty(value = "地理位置")
	private java.lang.String geographicalAddress;
	/**纬度*/
	@Excel(name = "纬度", width = 15)
    @ApiModelProperty(value = "纬度")
	private java.math.BigDecimal gpsLat;
	/**经度*/
	@Excel(name = "经度", width = 15)
    @ApiModelProperty(value = "经度")
	private java.math.BigDecimal gpsLon;
	/**gpsLat2*/
	@Excel(name = "gpsLat2", width = 15)
    @ApiModelProperty(value = "gpsLat2")
	private java.math.BigDecimal gpsLat2;
	/**gpsLon2*/
	@Excel(name = "gpsLon2", width = 15)
    @ApiModelProperty(value = "gpsLon2")
	private java.math.BigDecimal gpsLon2;
	/**创建人真实姓名*/
	@Excel(name = "创建人真实姓名", width = 15)
    @ApiModelProperty(value = "创建人真实姓名")
	private java.lang.String createUser;
	/**创建时间-已废弃*/
	@Excel(name = "创建时间-已废弃", width = 15)
    @ApiModelProperty(value = "创建时间-已废弃")
	private java.lang.String createTime;
	/**mountTime*/
	@Excel(name = "mountTime", width = 15)
    @ApiModelProperty(value = "mountTime")
	private java.lang.String mountTime;
	/**mountUser*/
	@Excel(name = "mountUser", width = 15)
    @ApiModelProperty(value = "mountUser")
	private java.lang.String mountUser;
	/**mountAddress*/
	@Excel(name = "mountAddress", width = 15)
    @ApiModelProperty(value = "mountAddress")
	private java.lang.String mountAddress;
	/**mountLocation*/
	@Excel(name = "mountLocation", width = 15)
    @ApiModelProperty(value = "mountLocation")
	private java.lang.String mountLocation;
	/**原kj1000设备id*/
	@Excel(name = "原kj1000设备id", width = 15)
    @ApiModelProperty(value = "原kj1000设备id")
	private java.lang.Integer carId;
	/**设备别名*/
	@Excel(name = "设备别名", width = 15)
    @ApiModelProperty(value = "设备别名")
	private java.lang.String deviceName;
	/**国家id,默认1*/
	@Excel(name = "国家id,默认1", width = 15)
    @ApiModelProperty(value = "国家id,默认1")
	private java.lang.String countryId;
	/**省ID*/
	@Excel(name = "省ID", width = 15)
    @ApiModelProperty(value = "省ID")
	private java.lang.String provinceId;
	/**市ID*/
	@Excel(name = "市ID", width = 15)
    @ApiModelProperty(value = "市ID")
	private java.lang.String cityId;
	/**地区ID*/
	@Excel(name = "地区ID", width = 15)
    @ApiModelProperty(value = "地区ID")
	private java.lang.String regionId;
	/**大场景*/
	@Excel(name = "大场景", width = 15)
    @ApiModelProperty(value = "大场景")
	private java.lang.Integer scene1Id;
	/**小场景*/
	@Excel(name = "小场景", width = 15)
    @ApiModelProperty(value = "小场景")
	private java.lang.Integer scene2Id;
	/**设备对应的类型*/
	@Excel(name = "设备对应的类型", width = 15)
    @ApiModelProperty(value = "设备对应的类型")
	private java.lang.Integer deviceTypeId;
	/**套餐ID*/
	@Excel(name = "套餐ID", width = 15)
    @ApiModelProperty(value = "套餐ID")
	private java.lang.Integer tariffPackageId;
	/**1 大机器 2 桌面机*/
	@Excel(name = "1 大机器 2 桌面机", width = 15)
    @ApiModelProperty(value = "1 大机器 2 桌面机")
	private java.lang.Integer deviceType;
	/**设备型号*/
	@Excel(name = "设备型号", width = 15)
    @ApiModelProperty(value = "设备型号")
	private java.lang.String kjDeviceType;
	/**机器设备对应的mac地址*/
	@Excel(name = "机器设备对应的mac地址", width = 15)
    @ApiModelProperty(value = "机器设备对应的mac地址")
	private java.lang.String macAddress;
	/**设备所在地详细地址*/
	@Excel(name = "设备所在地详细地址", width = 15)
    @ApiModelProperty(value = "设备所在地详细地址")
	private java.lang.String address;
	/**管理人*/
	@Excel(name = "管理人", width = 15)
    @ApiModelProperty(value = "管理人")
	private java.lang.String manager;
	/**管理人手机号*/
	@Excel(name = "管理人手机号", width = 15)
    @ApiModelProperty(value = "管理人手机号")
	private java.lang.String managerPhone;
	/**终端负责人*/
	@Excel(name = "终端负责人", width = 15)
    @ApiModelProperty(value = "终端负责人")
	private java.lang.String terminalManager;
	/**终端负责人联系电话*/
	@Excel(name = "终端负责人联系电话", width = 15)
    @ApiModelProperty(value = "终端负责人联系电话")
	private java.lang.String tManagerPhone;
	/**运营负责人*/
	@Excel(name = "运营负责人", width = 15)
    @ApiModelProperty(value = "运营负责人")
	private java.lang.String operationManager;
	/**运营负责人联系电话*/
	@Excel(name = "运营负责人联系电话", width = 15)
    @ApiModelProperty(value = "运营负责人联系电话")
	private java.lang.String oManagerPhone;
	/**场景照片地址1*/
	@Excel(name = "场景照片地址1", width = 15)
    @ApiModelProperty(value = "场景照片地址1")
	private java.lang.String sceneMainImgUrl;
	/**场景照片地址2*/
	@Excel(name = "场景照片地址2", width = 15)
    @ApiModelProperty(value = "场景照片地址2")
	private java.lang.String sceneFrontImgUrl;
	/**场景照片地址3*/
	@Excel(name = "场景照片地址3", width = 15)
    @ApiModelProperty(value = "场景照片地址3")
	private java.lang.String sceneSideImgUrl;
	/**是否黑名单(1 白名单 2 黑名单）*/
	@Excel(name = "是否黑名单(1 白名单 2 黑名单）", width = 15)
    @ApiModelProperty(value = "是否黑名单(1 白名单 2 黑名单）")
	private java.lang.Integer isBlacklist;
	/**是否VIP 1 是 2 否*/
	@Excel(name = "是否VIP 1 是 2 否", width = 15)
    @ApiModelProperty(value = "是否VIP 1 是 2 否")
	private java.lang.Integer isVip;
	/**是否计算年龄 1 是 2 否*/
	@Excel(name = "是否计算年龄 1 是 2 否", width = 15)
    @ApiModelProperty(value = "是否计算年龄 1 是 2 否")
	private java.lang.Integer isAge;
	/**是否计算用户维度*/
	@Excel(name = "是否计算用户维度", width = 15)
    @ApiModelProperty(value = "是否计算用户维度")
	private java.lang.Integer isUserDimension;
	/**运营模式 1：支付运营；2:服务运营*/
	@Excel(name = "运营模式 1：支付运营；2:服务运营", width = 15)
    @ApiModelProperty(value = "运营模式 1：支付运营；2:服务运营")
	private java.lang.Integer operateMode;
	/**设备报告类型 1 正常版 2 简版*/
	@Excel(name = "设备报告类型 1 正常版 2 简版", width = 15)
    @ApiModelProperty(value = "设备报告类型 1 正常版 2 简版")
	private java.lang.Integer deviceReport;
	/**503检测操作模式：默认0，其他1,2,3,4,5几种操作模式*/
	@Excel(name = "503检测操作模式：默认0，其他1,2,3,4,5几种操作模式", width = 15)
    @ApiModelProperty(value = "503检测操作模式：默认0，其他1,2,3,4,5几种操作模式")
	private java.lang.Integer handleMode;
	/**guideType*/
	@Excel(name = "guideType", width = 15)
    @ApiModelProperty(value = "guideType")
	private java.lang.Integer guideType;
	/**支付页面类型1 无报告信息版 2 有报告信息版*/
	@Excel(name = "支付页面类型1 无报告信息版 2 有报告信息版", width = 15)
    @ApiModelProperty(value = "支付页面类型1 无报告信息版 2 有报告信息版")
	private java.lang.Integer paymentType;
	/**是否删除(1: 未删除  -1： 已删除)*/
	@Excel(name = "是否删除(1: 未删除  -1： 已删除)", width = 15)
    @ApiModelProperty(value = "是否删除(1: 未删除  -1： 已删除)")
	private java.lang.Integer delFlag;
	/**第一次支付时间*/
	@Excel(name = "第一次支付时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "第一次支付时间")
	private java.util.Date firstPayTime;
	/**月总成本*/
	@Excel(name = "月总成本", width = 15)
    @ApiModelProperty(value = "月总成本")
	private java.math.BigDecimal monthTotalCost;
	/**当天检测数*/
	@Excel(name = "当天检测数", width = 15)
    @ApiModelProperty(value = "当天检测数")
	private java.lang.Integer todayInspectCount;
	/**当天支付数*/
	@Excel(name = "当天支付数", width = 15)
    @ApiModelProperty(value = "当天支付数")
	private java.lang.Integer todayPayCount;
	/**当天支付金额*/
	@Excel(name = "当天支付金额", width = 15)
    @ApiModelProperty(value = "当天支付金额")
	private java.math.BigDecimal todayPaySum;
	/**总报告数*/
	@Excel(name = "总报告数", width = 15)
    @ApiModelProperty(value = "总报告数")
	private java.lang.Integer totalInspectCount;
	/**总支付数*/
	@Excel(name = "总支付数", width = 15)
    @ApiModelProperty(value = "总支付数")
	private java.lang.Integer totalPayCount;
	/**总支付金额*/
	@Excel(name = "总支付金额", width = 15)
    @ApiModelProperty(value = "总支付金额")
	private java.math.BigDecimal totalPaySum;
	/**归属代理商id*/
	@Excel(name = "归属代理商id", width = 15)
    @ApiModelProperty(value = "归属代理商id")
	private java.lang.Integer belongCompanyId;
	/**归属层级*/
	@Excel(name = "归属层级", width = 15)
    @ApiModelProperty(value = "归属层级")
	private java.lang.String belongHierarchy;
	/**租赁状态 0：非租赁  1：待租赁 2：已租赁*/
	@Excel(name = "租赁状态 0：非租赁  1：待租赁 2：已租赁", width = 15)
    @ApiModelProperty(value = "租赁状态 0：非租赁  1：待租赁 2：已租赁")
	private java.lang.Integer rentStatus;
	/**设备租赁开始时间*/
	@Excel(name = "设备租赁开始时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "设备租赁开始时间")
	private java.util.Date rentStartDate;
	/**设备有效期*/
	@Excel(name = "设备有效期", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "设备有效期")
	private java.util.Date expiryDate;
	/**充值检测次数*/
	@Excel(name = "充值检测次数", width = 15)
    @ApiModelProperty(value = "充值检测次数")
	private java.lang.Integer rechargeInsepectCount;
	/**次数套餐的已检测次数*/
	@Excel(name = "次数套餐的已检测次数", width = 15)
    @ApiModelProperty(value = "次数套餐的已检测次数")
	private java.lang.Integer inspectedCount;
	/**是否推送报告 1:推送 0:不推送*/
	@Excel(name = "是否推送报告 1:推送 0:不推送", width = 15)
    @ApiModelProperty(value = "是否推送报告 1:推送 0:不推送")
	private java.lang.Integer sendReportType;
	/**移动端是否可查看  1:可查看 0:不可查看*/
	@Excel(name = "移动端是否可查看  1:可查看 0:不可查看", width = 15)
    @ApiModelProperty(value = "移动端是否可查看  1:可查看 0:不可查看")
	private java.lang.Integer isReportVisible;
	/**创建用户ID*/
	@Excel(name = "创建用户ID", width = 15)
    @ApiModelProperty(value = "创建用户ID")
	private java.lang.Integer createBy;
	/**创建时间*/
	@Excel(name = "创建时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
	private java.util.Date createDate;
	/**更新用户ID*/
	@Excel(name = "更新用户ID", width = 15)
    @ApiModelProperty(value = "更新用户ID")
	private java.lang.Integer updateBy;
	/**更新时间*/
	@Excel(name = "更新时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "更新时间")
	private java.util.Date updateDate;
	/**定时开机时间*/
	@Excel(name = "定时开机时间", width = 15)
    @ApiModelProperty(value = "定时开机时间")
	private java.lang.String onTime;
	/**定时关机时间*/
	@Excel(name = "定时关机时间", width = 15)
    @ApiModelProperty(value = "定时关机时间")
	private java.lang.String offTime;
	/**猎豹组id*/
	@Excel(name = "猎豹组id", width = 15)
    @ApiModelProperty(value = "猎豹组id")
	private java.lang.String lbGroupId;
	/**报告来源 1：康加微信+康加健康app  2：康浩云app 3：康加云app 4：心理 5：金管家app */
	@Excel(name = "报告来源 1：康加微信+康加健康app  2：康浩云app 3：康加云app 4：心理 5：金管家app ", width = 15)
    @ApiModelProperty(value = "报告来源 1：康加微信+康加健康app  2：康浩云app 3：康加云app 4：心理 5：金管家app ")
	private java.lang.Integer reportSource;
	/** 是否开启人脸检测 1:true  0:false*/
	@Excel(name = " 是否开启人脸检测 1:true  0:false", width = 15)
    @ApiModelProperty(value = " 是否开启人脸检测 1:true  0:false")
	private java.lang.Integer isfaceCheck;
	/**每天每人允许检测次数，0不限制*/
	@Excel(name = "每天每人允许检测次数，0不限制", width = 15)
    @ApiModelProperty(value = "每天每人允许检测次数，0不限制")
	private java.lang.Integer dailyEachCheckCount;
	/**用户注册版本 1：保险无身份证 2：保险有身份证*/
	@Excel(name = "用户注册版本 1：保险无身份证 2：保险有身份证", width = 15)
    @ApiModelProperty(value = "用户注册版本 1：保险无身份证 2：保险有身份证")
	private java.lang.Integer userRegisterVer;
	
	@TableField(exist=false)
	private String companyName;
}
