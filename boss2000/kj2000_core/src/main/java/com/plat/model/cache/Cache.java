package com.plat.model.cache;

import java.util.List;

public class Cache implements java.io.Serializable{

	private String cacheName; 				//缓存名
	private String key;					//删除时所传过来的key值
	private Integer size;					//缓存的大小
	private Long memoryStoreSize;			//缓存的内存大小
	private List keys;						//缓存所存的所有key值、
	public Integer getSize() {
		return size;
	}
	public void setSize(Integer size) {
		this.size = size;
	}
	public Long getMemoryStoreSize() {
		return memoryStoreSize;
	}
	public void setMemoryStoreSize(Long memoryStoreSize) {
		this.memoryStoreSize = memoryStoreSize;
	}
	public List getKeys() {
		return keys;
	}
	public void setKeys(List keys) {
		this.keys = keys;
	}
	public String getCacheName() {
		return cacheName;
	}
	public void setCacheName(String cacheName) {
		this.cacheName = cacheName;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	
}
