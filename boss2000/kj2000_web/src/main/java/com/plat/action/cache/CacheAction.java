package com.plat.action.cache;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.plat.model.cache.Cache;
import com.plat.util.cache.ICacheService;

@Controller
@Scope("prototype")
public class CacheAction extends ActionSupport implements ModelDriven<Object>{

	
	@Resource
	private ICacheService cacheService;
	private Cache cache;
	private String cacheName;
	private String key;
	private List<Cache> caches;
	private List keys;
	
	@Override
	public Object getModel() {
		if(cache == null){
			Cache cache = new Cache();
		}
		return cache;
	}
	
	//得到所有cache 信息
	public String getListCache() throws Exception{
		caches = getCache();
		return "SUCCESS";
	}
	
	//删除指定cacheName的缓存
	public String delCacheByCacheName() throws Exception{
		cacheService.removeAll(cacheName);
		return "del";
	}
	
	//删除指定cacheName和key的缓存信息
	public String delCacheByCacheNameAndKey() throws Exception{
		cacheService.remove(cacheName,key);
		return "del";
		}
	
	//绑定cache信息
	public List<Cache> getCache() throws Exception{
		
		List<Cache> caches = new ArrayList<Cache>();
		String[] c = cacheService.getCacheNames();
		for(int i=0;i<c.length;i++){
			Cache cache = new Cache();
			cache.setCacheName(c[i]);
			cache.setSize(cacheService.getSize(c[i]));
			caches.add(cache);
		}
		return caches;
	}
	
	//得到所有key值
	public String getAllKeys() throws Exception{
		keys = cacheService.getKeys(cacheName);
		HttpServletRequest request = ServletActionContext.getRequest();
		HttpSession session = request.getSession();
		session.setAttribute("cacheName", cacheName);
		return "keys";
	}
	
	
	public List<Cache> getCaches() {
		return caches;
	}

	public void setCaches(List<Cache> caches) {
		this.caches = caches;
	}
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getCacheName() {
		return cacheName;
	}

	public void setCacheName(String cacheName) {
		this.cacheName = cacheName;
	}
	public List getKeys() {
		return keys;
	}

	public void setKeys(List keys) {
		this.keys = keys;
	}
}
