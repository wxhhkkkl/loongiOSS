package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.plat.dao.IUserFavoriteDao;
import com.plat.service.IUserFavoriteService;
import com.plat.util.Common;

@Service
public class UserFavoriteServiceImpl implements IUserFavoriteService{

	private Logger logger = LoggerFactory.getLogger(UserFavoriteServiceImpl.class);
	
	@Resource
	private IUserFavoriteDao userfavoritedao;
	 
	@Override
	public Integer findFavoriteBySearchCnt(Map<String, String> map) {
		return userfavoritedao.findFavoriteBySearchCnt(map);
	}

	
	@Override
	public List<Map<String, Object>> findFavoriteBySearch(Map<String, String> map) {
		return userfavoritedao.findNeBySearch(map);
	}

	@Override
	public Integer findCarBySearchCnt(Map<String, String> map) {
		return userfavoritedao.findFavoriteBySearchCnt(map);
	}

	@Override
	public List<Map<String, Object>> findCarBySearch(Map<String, String> map) {
		 
		return userfavoritedao.findFavoriteBySearch(map);
	}

	@Override
	public Integer findNeBySearchCnt(Map<String, String> map) {
		return userfavoritedao.findCarBySearchCnt(map);
	}

	@Override
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map) {
		 
		return userfavoritedao.findCarBySearch(map);
	}
	
	
	@Override
	public List<Map<String, Object>> exportExcelFavoriteCar( Map<String, String> map) {
		return userfavoritedao.exportExcelFavoriteCar(map);
	}
	
	@Override
	public List<Map<String, Object>> exportExcelFavoriteNe( Map<String, String> map) {
		return userfavoritedao.exportExcelFavoriteNe(map);
	}
	

	
	@Override
	public Map<String, String> addFavorite(Map<String, String> carmap) {
		//carmap.put("errorcode ", "0");
	    userfavoritedao.addFavorite(carmap);
	    
	    return carmap;
	}

	@Override
	public Map<String, String> updateFavorite(Map<String, String> carmap) {
		//carmap.put("errorcode ", "0");
		userfavoritedao.updateFavorite(carmap);
		
		return carmap;
	}

	@Override
	public String deleteFavorite(Map<String, String> carmap) {
		int rows =  userfavoritedao.deleteFavorite(carmap);

		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public String addCartoFavorite(Map<String, String> carmap) {
		int rows = userfavoritedao.addCartoFavorite(carmap);
		 
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public String deleteCarsFromFavorite(Map<String, String> carmap) {
		int rows = userfavoritedao.deleteCarsFromFavorite(carmap);
 
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

}
