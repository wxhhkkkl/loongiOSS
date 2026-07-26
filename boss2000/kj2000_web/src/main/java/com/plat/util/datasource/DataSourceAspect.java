package com.plat.util.datasource;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Service;

import com.plat.util.annotation.DataSourceType;

@Aspect
@Service
public class DataSourceAspect {
    
	@Before("execution (public * com.plat.dao..*.*(..)) && @annotation(type)")
	public void setDataSource(DataSourceType type) throws Throwable{
		DataSourceTypeHolder.setCustomerType(type.type());
	}
	
	
	@After("execution (public * com.plat.dao..*.*(..)) && @annotation(type)")
	public void resetDataSource(DataSourceType type) throws Throwable{
		DataSourceTypeHolder.clearCustomerType();
	}
	
	
}
