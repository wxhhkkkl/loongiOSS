package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IUserFavoriteDao;
@Repository
public class UserFavoriteDaoImpl extends SqlSessionDaoSupport implements IUserFavoriteDao {
 
	@Override
	public Integer findFavoriteBySearchCnt(Map<String, String> map) {
		 
		return this.getSqlSession().selectOne("userfavorite.findFavoriteBySearchCnt", map);
	}

	@Override
	public List<Map<String, Object>> findFavoriteBySearch(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("userfavorite.findFavoriteBySearch", map);
	}

	@Override
	public Integer findCarBySearchCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("userfavorite.findCarBySearchCnt", map);
	}

	@Override
	public List<Map<String, Object>> findCarBySearch(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("userfavorite.findCarBySearch", map);
	}
	
	@Override
	public Integer findNeBySearchCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("userfavorite.findNeBySearchCnt", map);
	}

	@Override
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map) {
		return this.getSqlSession().selectList("userfavorite.findNeBySearch", map);
	}
	
	@Override
	public List<Map<String, Object>> exportExcelFavoriteCar(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("userfavorite.exportExcelFavoriteCar", map);
	}
	
	@Override
	public List<Map<String, Object>> exportExcelFavoriteNe(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("userfavorite.exportExcelFavoriteNe", map);
	}
	

	@Override
	public Map<String,Object> addFavorite(Map<String, String> carmap) {
		 return this.getSqlSession().selectOne("userfavorite.addFavorite", carmap);
	}

	@Override
	public Map<String,Object> updateFavorite(Map<String, String> carmap) {
		 return this.getSqlSession().selectOne("userfavorite.updateFavorite", carmap);
	}

	@Override
	public int deleteFavorite(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("userfavorite.deleteFavorite", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========UserFavoriteDaoImpl deleteFavorite  is exception," + carmap, e);
		}
		return rows;  
	}

	@Override
	public int addCartoFavorite(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("userfavorite.addCartoFavorite", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========UserFavoriteDaoImpl addNestoCar  is exception," + carmap, e);
		}
		return rows;  
	}

	@Override
	public int deleteCarsFromFavorite(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("userfavorite.deleteCarsFromFavorite", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========UserFavoriteDaoImpl deleteNesFromCar  is exception," + carmap, e);
		}
		return rows;  
 
	}


}
