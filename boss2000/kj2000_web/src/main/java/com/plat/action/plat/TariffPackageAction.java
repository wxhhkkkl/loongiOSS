package com.plat.action.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.model.plat.TariffPackage;
//import com.plat.model.plat.Area;
import com.plat.service.plat.TariffPackageService;
import com.plat.util.DateUtil;

/**
 * 枚举action
 */
@Controller
@Scope("prototype")
public class TariffPackageAction extends BaseAction {
	private Logger logger = Logger.getLogger(TariffPackageAction.class);
	@Resource
	private TariffPackageService packageService;

	/**
	 * 查询全部套餐信息
	 */
	public void findTariffPackages() {
		try {
			List<TariffPackage> packagelist =  new ArrayList<TariffPackage>();
			TariffPackage tp = new TariffPackage();
//			tp.setTariff_package_id("0");
			packagelist = packageService.findTariffPackages(tp);
			this.returnJsonDataNoCount(packagelist);
		} catch (Exception e) {
			logger.info(e);
		}
	}
	
	/**
	 * 套餐管理查询套餐信息
	 */
	public void findPackages() {
		try {
			HttpServletRequest request = this.getHttpServletRequest();
			String pname = request.getParameter("name");
			String price = request.getParameter("price");
			Map<String, String> map = new HashMap<String, String>();
			map.put("pname", pname);
			map.put("price", price);
			List<Map<String, Object>> carlist = packageService.findPackagesList(map);
			this.returnJsonDataNoCount(carlist);
		} catch (Exception e) {
			logger.info(e);
		}
	}
	public void addPackages() {
		HttpServletRequest request = this.getHttpServletRequest();
		String name = request.getParameter("name");
		String price = request.getParameter("price");
		String description = request.getParameter("description");
		String original_price = request.getParameter("original_price");
		Map<String, String> carmap = new HashMap<String, String>();
		carmap.put("name", name);
		carmap.put("device_type_id", "2");
		carmap.put("price", price);
		carmap.put("original_price", original_price);
		carmap.put("description", description);
		carmap.put("create_time", DateUtil.getCurrentTime());
		String msg = packageService.addPackages(carmap);
//		String msg1 = packageService.adddtcenterPackages(carmap);//已放弃回灌1000
		this.returnSuccess(msg);
	}
	public void updatePackages() {
		HttpServletRequest request = this.getHttpServletRequest();
		String name = request.getParameter("name");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String price = request.getParameter("price");
		String description = request.getParameter("description");
		String original_price = request.getParameter("original_price");
		Map<String, String> carmap = new HashMap<String, String>();
		carmap.put("name", name);
		carmap.put("price", price);
		carmap.put("original_price", original_price);
		carmap.put("description", description);
		carmap.put("tariff_package_id", tariff_package_id);
		String msg = packageService.updatePackages(carmap);
//		String msg1 = packageService.updatedtcenterPackages(carmap);//已放弃回灌1000
		this.returnSuccess(msg);
	}
	public void deletePackages() {
		HttpServletRequest request = this.getHttpServletRequest();
		String tariff_package_id = request.getParameter("tariff_package_id");
		Map<String, String> carmap = new HashMap<String, String>();
		carmap.put("tariff_package_id", tariff_package_id);
		Integer cnt =	packageService.nePackageUseList(carmap);
		if(cnt!=0){
			
			String msg = "该套餐正在被使用,删除失败";
			this.returnFailur(msg);
		}else {
			String msg = packageService.deletePackages(carmap);
//			String msg1 = packageService.deletedtcenterPackages(carmap);//已放弃回灌1000
			this.returnSuccess(msg);
		}
		
	}
}
