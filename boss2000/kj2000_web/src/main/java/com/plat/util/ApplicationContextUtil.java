package com.plat.util;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContextAware;


public class ApplicationContextUtil implements ApplicationContextAware {
	private static ApplicationContext applicationContext;

	static {
		if (applicationContext == null)
			applicationContext = rebuildApplicationContext();
	}

	public static ApplicationContext rebuildApplicationContext() {
		return new ClassPathXmlApplicationContext("applicationContext.xml");
	}

	public static ApplicationContext getApplicationContext() {
		return applicationContext;
	}

	public  void setApplicationContext(ApplicationContext applicationContext) {
		ApplicationContextUtil.applicationContext = applicationContext;
	}

	public static Object getBean(String name) {
		return applicationContext.getBean(name);
	}

	public static void main(String[] args) {
		rebuildApplicationContext();
		if (applicationContext == null) {
			System.out.println("ApplicationContext is null");
		} else {
			System.out.println("ApplicationContext is not null!");
		}
	}

}
