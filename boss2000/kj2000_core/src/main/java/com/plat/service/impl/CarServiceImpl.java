package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.plat.dao.ICarDao;
import com.plat.service.ICarService;
import com.plat.util.Common;

@Service
public class CarServiceImpl implements ICarService{

	private Logger logger = LoggerFactory.getLogger(CarServiceImpl.class);
	
	@Resource
	private ICarDao cardao;
	 
	@Override
	public String dismount(String ne_id) {
		String msg = Common.FAILURE;
		try {
				cardao.dismount(ne_id);
				cardao.updateDeviceStatus(ne_id);
			msg = Common.SUCCESS;
		} catch (Exception e) {
			logger.error("CarServiceImpl  dismount", e);
		}
		return msg;
	}

	@Override
	public Integer findCarCnt(Map<String, String> map) {
		return cardao.findCarCnt(map);
	}

	@Override
	public List<Map<String, Object>> findCar(Map<String, String> map) {
		return cardao.findCar(map);
	}

	@Override
	public Integer findCarBySearchCnt(Map<String, String> map) {
		return cardao.findCarBySearchCnt(map);
	}

	@Override
	public List<Map<String, Object>> findCarBySearch(Map<String, String> map) {
		 
		return cardao.findCarBySearch(map);
	}

	@Override
	public Integer findNeBySearchCnt(Map<String, String> map) {
		return cardao.findNeBySearchCnt(map);
	}

	@Override
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map) {
		 
		return cardao.findNeBySearch(map);
	}
	
	
	@Override
	public List<Map<String, Object>> exportExcelCar( Map<String, String> map) {
		return cardao.exportExcelCar(map);
	}
	
	@Override
	public List<Map<String, Object>> exportExcelNe( Map<String, String> map) {
		return cardao.exportExcelNe(map);
	}
	
	@Override
	public List<Map<String, Object>> findNeCmdBySearch(Map<String, String> map) {
		 
		return cardao.findNeCmdBySearch(map);
	}
	
	@Override
	public Map<String, String> addCar(Map<String, String> carmap) {
		//carmap.put("errorcode ", "0");
	    cardao.addCar(carmap);
	    
	    return carmap;
	}

	@Override
	public Map<String, String> updateCar(Map<String, String> carmap) {
		//carmap.put("errorcode ", "0");
		cardao.updateCar(carmap);
		
		return carmap;
	}

	@Override
	public String deleteCar(Map<String, String> carmap) {
		int rows =  cardao.deleteCar(carmap);

		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public String addNestoCar(Map<String, String> carmap) {
		int rows = cardao.addNestoCar(carmap);
		 
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public String deleteNesFromCar(Map<String, String> carmap) {
		int rows = cardao.deleteNesFromCar(carmap);
 
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	
}
