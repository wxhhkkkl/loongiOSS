package com.plat.model.plat;

import java.io.Serializable;

import org.apache.ibatis.type.Alias;

import com.plat.model.ValueObject;

@Alias("PlatNeModel")
public class PlatNeModel  extends ValueObject implements Serializable {

	private static final long serialVersionUID = -4437553333763204436L;
	private int neModelId;
	private String neModelName;
	private int commandType;
	private String trackTable;
	private int commandDownload;
	private int serverPort;
	private String commandUrl;
	private String batchCommandUrl;
	
	
	public int getNeModelId() {
		return neModelId;
	}
	public void setNeModelId(int neModelId) {
		this.neModelId = neModelId;
	}
	public String getNeModelName() {
		return neModelName;
	}
	public void setNeModelName(String neModelName) {
		this.neModelName = neModelName;
	}
	public int getCommandType() {
		return commandType;
	}
	public void setCommandType(int commandType) {
		this.commandType = commandType;
	}
	public String getTrackTable() {
		return trackTable;
	}
	public void setTrackTable(String trackTable) {
		this.trackTable = trackTable;
	}
	public int getCommandDownload() {
		return commandDownload;
	}
	public void setCommandDownload(int commandDownload) {
		this.commandDownload = commandDownload;
	}
	public int getServerPort() {
		return serverPort;
	}
	public void setServerPort(int serverPort) {
		this.serverPort = serverPort;
	}
	public String getCommandUrl() {
		return commandUrl;
	}
	public void setCommandUrl(String commandUrl) {
		this.commandUrl = commandUrl;
	}
	public String getBatchCommandUrl() {
		return batchCommandUrl;
	}
	public void setBatchCommandUrl(String batchCommandUrl) {
		this.batchCommandUrl = batchCommandUrl;
	}

 
	
	
}
