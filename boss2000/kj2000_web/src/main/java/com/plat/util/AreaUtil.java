package com.plat.util;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.service.plat.AreaService;

@Controller
@Scope(value="prototype")
public class AreaUtil {
	@Resource
	private AreaService AreaService;
	private Logger logger = Logger.getLogger(XTBMUtil.class);
	
	public  String area_render(String value){
		return getAreaName(value,"");
	}
	private String getAreaName(String value, String DefaultValue){
		String name = DefaultValue;
		if(value == null || "".equals(value)) return name;
		
		try {
			name = AreaService.findAreaById(value).getArea_name();
		} catch (Exception e) {
			logger.error(value+"---getTariffPackageName:" + e.toString());
		}
		return name;
	}
}
