package com.plat.model.plat;

import java.util.List;

import org.apache.ibatis.type.Alias;

@Alias("CommandModel")
public class CommandModel implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	public String ne_id;
	public String batch_ne_id;
	public String worktype;
	public Integer modetime_mode;
	public Integer modetime_agps;
	public String timing_timing;
	public Integer modetime_work_time;
	public Integer modetime_interval_time;
	public Integer gpstime;
	public String serveradd_domain;
	public Integer serveradd_port;

	public String agps_user;
	public Integer agps_port;
	public String agps_domain;
	public String agps_password;

	public Integer sms_switch;
	public Integer sms_interval;
	public Integer device_status;
	public Integer debug_work_hours;
	public Integer debug_clock;
	public Integer debug_light;
	public Integer debug_wake;
	public Integer debug_reset;
	public Integer debug_wdt;
	public Integer debug_power;
	public Integer debug_res;
	public Integer debug_external;

	public Integer work_interval;
	public Integer sleep_interval;
	public Integer trace_interval;
	public String relay_ctls_ctrl;
	public String relay_ctls;
	public Integer nearBtsCount;
	public Integer WIFICount;
	public Integer WIFINameLength;
	public Integer FTPFileID = 0;
	public Integer downloadType = 0;

	public List<String> ne_id_list;
	public String create_user;
	public String create_time;

	public String getCreate_user() {
		return create_user;
	}

	public void setCreate_user(String create_user) {
		this.create_user = create_user;
	}

	public String getCreate_time() {
		return create_time;
	}

	public void setCreate_time(String create_time) {
		this.create_time = create_time;
	}

	public String getNe_id() {
		return ne_id;
	}

	public void setNe_id(String ne_id) {
		this.ne_id = ne_id;
	}

	public String getWorktype() {
		return worktype;
	}

	public void setWorktype(String worktype) {
		this.worktype = worktype;
	}

	public Integer getModetime_mode() {
		return modetime_mode;
	}

	public void setModetime_mode(Integer modetime_mode) {
		this.modetime_mode = modetime_mode;
	}

	public Integer getModetime_agps() {
		return modetime_agps;
	}

	public void setModetime_agps(Integer modetime_agps) {
		this.modetime_agps = modetime_agps;
	}

	public String getTiming_timing() {
		return timing_timing;
	}

	public void setTiming_timing(String timing_timing) {
		this.timing_timing = timing_timing;
	}

	public Integer getModetime_work_time() {
		return modetime_work_time;
	}

	public void setModetime_work_time(Integer modetime_work_time) {
		this.modetime_work_time = modetime_work_time;
	}

	public Integer getModetime_interval_time() {
		return modetime_interval_time;
	}

	public void setModetime_interval_time(Integer modetime_interval_time) {
		this.modetime_interval_time = modetime_interval_time;
	}

	public Integer getGpstime() {
		return gpstime;
	}

	public void setGpstime(Integer gpstime) {
		this.gpstime = gpstime;
	}

	public String getServeradd_domain() {
		return serveradd_domain;
	}

	public void setServeradd_domain(String serveradd_domain) {
		this.serveradd_domain = serveradd_domain;
	}

	public Integer getServeradd_port() {
		return serveradd_port;
	}

	public void setServeradd_port(Integer serveradd_port) {
		this.serveradd_port = serveradd_port;
	}

	public String getAgps_user() {
		return agps_user;
	}

	public void setAgps_user(String agps_user) {
		this.agps_user = agps_user;
	}

	public Integer getAgps_port() {
		return agps_port;
	}

	public void setAgps_port(Integer agps_port) {
		this.agps_port = agps_port;
	}

	public String getAgps_domain() {
		return agps_domain;
	}

	public void setAgps_domain(String agps_domain) {
		this.agps_domain = agps_domain;
	}

	public String getAgps_password() {
		return agps_password;
	}

	public void setAgps_password(String agps_password) {
		this.agps_password = agps_password;
	}

	public Integer getTrace_interval() {
		return trace_interval;
	}

	public void setTrace_interval(Integer trace_interval) {
		this.trace_interval = trace_interval;
	}

	public Integer getSms_switch() {
		return sms_switch;
	}

	public void setSms_switch(Integer sms_switch) {
		this.sms_switch = sms_switch;
	}

	public Integer getSms_interval() {
		return sms_interval;
	}

	public void setSms_interval(Integer sms_interval) {
		this.sms_interval = sms_interval;
	}

	public Integer getDebug_work_hours() {
		return debug_work_hours;
	}

	public void setDebug_work_hours(Integer debug_work_hours) {
		this.debug_work_hours = debug_work_hours;
	}

	public Integer getDebug_clock() {
		return debug_clock;
	}

	public void setDebug_clock(Integer debug_clock) {
		this.debug_clock = debug_clock;
	}

	public Integer getDebug_light() {
		return debug_light;
	}

	public void setDebug_light(Integer debug_light) {
		this.debug_light = debug_light;
	}

	public Integer getDebug_wake() {
		return debug_wake;
	}

	public void setDebug_wake(Integer debug_wake) {
		this.debug_wake = debug_wake;
	}

	public Integer getDebug_reset() {
		return debug_reset;
	}

	public void setDebug_reset(Integer debug_reset) {
		this.debug_reset = debug_reset;
	}

	public Integer getDebug_wdt() {
		return debug_wdt;
	}

	public void setDebug_wdt(Integer debug_wdt) {
		this.debug_wdt = debug_wdt;
	}

	public Integer getDebug_power() {
		return debug_power;
	}

	public void setDebug_power(Integer debug_power) {
		this.debug_power = debug_power;
	}

	public Integer getDebug_res() {
		return debug_res;
	}

	public void setDebug_res(Integer debug_res) {
		this.debug_res = debug_res;
	}

	public Integer getDebug_external() {
		return debug_external;
	}

	public void setDebug_external(Integer debug_external) {
		this.debug_external = debug_external;
	}

	public Integer getWork_interval() {
		return work_interval;
	}

	public void setWork_interval(Integer work_interval) {
		this.work_interval = work_interval;
	}

	public Integer getSleep_interval() {
		return sleep_interval;
	}

	public void setSleep_interval(Integer sleep_interval) {
		this.sleep_interval = sleep_interval;
	}

	public String getRelay_ctls_ctrl() {
		return relay_ctls_ctrl;
	}

	public void setRelay_ctls_ctrl(String relay_ctls_ctrl) {
		this.relay_ctls_ctrl = relay_ctls_ctrl;
	}

	public String getRelay_ctls() {
		return relay_ctls;
	}

	public void setRelay_ctls(String relay_ctls) {
		this.relay_ctls = relay_ctls;
	}

	public Integer getNearBtsCount() {
		return nearBtsCount;
	}

	public void setNearBtsCount(Integer nearBtsCount) {
		this.nearBtsCount = nearBtsCount;
	}

	public Integer getWIFICount() {
		return WIFICount;
	}

	public void setWIFICount(Integer wIFICount) {
		WIFICount = wIFICount;
	}

	public Integer getWIFINameLength() {
		return WIFINameLength;
	}

	public void setWIFINameLength(Integer wIFINameLength) {
		WIFINameLength = wIFINameLength;
	}

	public Integer getFTPFileID() {
		return FTPFileID;
	}

	public void setFTPFileID(Integer fTPFileID) {
		FTPFileID = fTPFileID;
	}

	public Integer getDownloadType() {
		return downloadType;
	}

	public void setDownloadType(Integer downloadType) {
		this.downloadType = downloadType;
	}

	public String getBatch_ne_id() {
		return batch_ne_id;
	}

	public void setBatch_ne_id(String batch_ne_id) {
		this.batch_ne_id = batch_ne_id;
	}

	public List<String> getNe_id_list() {
		return ne_id_list;
	}

	public void setNe_id_list(List<String> ne_id_list) {
		this.ne_id_list = ne_id_list;
	}

	public Integer getDevice_status() {
		return device_status;
	}

	public void setDevice_status(Integer device_status) {
		this.device_status = device_status;
	}

}
