package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.ICarDao;
@Repository
public class CarDaoImpl extends SqlSessionDaoSupport implements ICarDao {

	@Override
	public int dismount(String ne_id) {
		return this.getSqlSession().delete("car.dismount", ne_id);
	}

	@Override
	public int updateDeviceStatus(String ne_id) {
		return this.getSqlSession().update("car.updateDeviceStatus", ne_id);
	}

	@Override
	public Integer findCarCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("car.findCarCnt", map);
	}

	@Override
	public List<Map<String, Object>> findCar(Map<String, String> map) {
		
		return this.getSqlSession().selectList("car.findCar", map);
	}

	@Override
	public Integer findCarBySearchCnt(Map<String, String> map) {
		 
		return this.getSqlSession().selectOne("car.findCarBySearchCnt", map);
	}

	@Override
	public List<Map<String, Object>> findCarBySearch(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("car.findCarBySearch", map);
	}

	@Override
	public Integer findNeBySearchCnt(Map<String, String> map) {
		 
		return this.getSqlSession().selectOne("car.findNeBySearchCnt", map);
	}

	@Override
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("car.findNeBySearch", map);
	}
	
	
	@Override
	public List<Map<String, Object>> exportExcelCar(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("car.exportExcelCar", map);
	}
	
	@Override
	public List<Map<String, Object>> exportExcelNe(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("car.exportExcelNe", map);
	}
	
	
	@Override
	public List<Map<String, Object>> findNeCmdBySearch(Map<String, String> map) {
		 
		return this.getSqlSession().selectList("car.findNeCmdBySearch", map);
	}
	
	@Override
	public Map<String,Object> addCar(Map<String, String> carmap) {
		 return this.getSqlSession().selectOne("car.addCar", carmap);
		 /*
		 Map<String,Object> map;
		 try {
			 map = this.getSqlSession().selectOne("car.addCar", carmap);
		} catch (Exception e) {
			logger.error("===========CarDaoImpl addCar  is exception," + carmap, e);
		}
		return map;*/
	}

	@Override
	public Map<String,Object> updateCar(Map<String, String> carmap) {
		 return this.getSqlSession().selectOne("car.updateCar", carmap);
		 /*
		 Map<String,Object> map;
		 try {
			 map = this.getSqlSession().selectOne("car.updateCar", carmap);
		} catch (Exception e) {
			logger.error("===========CarDaoImpl updateCar  is exception," + carmap, e);
		}
		return map; */
	}

	@Override
	public int deleteCar(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("car.deleteCar", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========CarDaoImpl deleteCar  is exception," + carmap, e);
		}
		return rows;  
	}

	@Override
	public int addNestoCar(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("car.addNestoCar", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========CarDaoImpl addNestoCar  is exception," + carmap, e);
		}
		return rows;  
	}

	@Override
	public int deleteNesFromCar(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("car.deleteNesFromCar", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========CarDaoImpl deleteNesFromCar  is exception," + carmap, e);
		}
		return rows;  
 
	}

}
