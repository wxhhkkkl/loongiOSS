package com.plat.common.listener;

import javax.servlet.ServletContextEvent;

import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

public class DictionaryCacheListener implements javax.servlet.ServletContextListener {

		@Override
		public void contextDestroyed(ServletContextEvent arg0) {
			// TODO Auto-generated method stub
			
		}

		
		@Override
		public void contextInitialized(ServletContextEvent arg0) {
	         System.out.println("++++++++++++++++++　　数据字典已缓存　　+++++++++++++++++++++");
	         WebApplicationContext webApplicationContext = WebApplicationContextUtils.getWebApplicationContext(arg0.getServletContext());
	        
	         //DictionaryService dc = (DictionaryService) webApplicationContext.getBean("dictionaryService");
	         //dc.getCacheDic();   // 调用数据字典Manager的一个方法来缓存
		}
	 
}


