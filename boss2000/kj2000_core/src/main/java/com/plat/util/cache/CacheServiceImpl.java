package com.plat.util.cache;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.cache.ehcache.EhCacheCacheManager;
import org.springframework.stereotype.Service;

import net.sf.ehcache.Cache;
import net.sf.ehcache.CacheManager;
import net.sf.ehcache.Element;

@Service
public class CacheServiceImpl implements ICacheService {
	@Resource
	private EhCacheCacheManager cacheManager;

	protected CacheManager getCacheManager() throws Exception {
		return cacheManager.getCacheManager();
	}

	protected Cache getCache(String cacheName) throws Exception {
		CacheManager c = this.getCacheManager();
		if (c != null) {
			return c.getCache(cacheName);
		}
		return null;
	}

	public void put(String cacheName, String key, Object obj) throws Exception {
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			Element element = new Element(key, obj);
			cache.put(element);
		}
	}

	public Object get(String cacheName, String key) throws Exception {
		Object obj = null;
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			Element element = cache.get(key);
			if (element != null)
				obj = element.getObjectValue();
		}
		return obj;
	}

	public Boolean remove(String cacheName, String key) throws Exception {
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			return cache.remove(key);
		}
		return false;
	}

	public void removeAll(String cacheName) throws Exception {
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			cache.removeAll();
		}
	}

	public Integer getSize(String cacheName) throws Exception {
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			return cache.getKeysWithExpiryCheck().size();
		}
		return 0;
	}

	public Long getMemoryStoreSize(String cacheName, String key) throws Exception {
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			return cache.getMemoryStoreSize();
		}
		return 0L;
	}

	public String[] getCacheNames() throws Exception {
		CacheManager c = this.getCacheManager();
		if (c != null) {
			return this.getCacheManager().getCacheNames();
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public List<Object> getKeys(String cacheName) throws Exception {
		List<Object> list = null;
		Cache cache = this.getCache(cacheName);
		if (null != cache) {
			list = cache.getKeys();
		}
		return list;
	}

	//传入CacheName,和一个key的list集合和key的前缀，批量清除
	@Override
	public Boolean removeKeys(String cacheName, List<String> keyvalues,String keyPrelude) throws Exception {
		for(String key:keyvalues){ 											//改装成缓存中的key
			String deKey = keyPrelude+key;
			this.remove(cacheName, deKey);
		}
		return false;
	}
}
