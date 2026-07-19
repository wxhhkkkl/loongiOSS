package com.plat.util;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.model.plat.TariffPackage;
import com.plat.service.plat.TariffPackageService;

@Controller
@Scope(value="prototype")
public class TariffPackageUtil {
	@Resource
	private TariffPackageService tariffPackageService;
	private Logger logger = Logger.getLogger(TariffPackageUtil.class);
	
	public  String tariff_package_render(String value){
		return getTariffPackageName(value,"");
	}
	
	
	
	private String getTariffPackageName(String value, String DefaultValue){
		String name = DefaultValue;
		if(value == null || "".equals(value)) return name;
		TariffPackage tr = getTariffPackageById(value);
		if(tr!=null){
			name = tr.getName();
		}
		return name;
	}



	public TariffPackage getTariffPackageById(String value) {
		TariffPackage tr = null;
		try {
			tr = tariffPackageService.findTariffPackageById(value);
		} catch (Exception e) {
			logger.error(value+"---getTariffPackageName:" + e.toString());
		}
		return tr;
	}
}
