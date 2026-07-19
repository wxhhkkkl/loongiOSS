package com.plat.util.cache;

import java.util.List;


public interface ICacheService {
	
	public void put(String cacheName, String key, Object obj) throws Exception;

	public Object get(String cacheName, String key) throws Exception;

	public Boolean remove(String cacheName, String key) throws Exception;

	public void removeAll(String cacheName) throws Exception;

	public Integer getSize(String cacheName) throws Exception;

	public Long getMemoryStoreSize(String cacheName, String key) throws Exception;

	public String[] getCacheNames() throws Exception;
	
	public List<Object> getKeys(String cacheName) throws Exception;
	
	public Boolean removeKeys(String cacheName,List<String> keyvalues,String keyPrelude) throws Exception; //删除指定的CacheName中指定多个key的缓存数据

}
