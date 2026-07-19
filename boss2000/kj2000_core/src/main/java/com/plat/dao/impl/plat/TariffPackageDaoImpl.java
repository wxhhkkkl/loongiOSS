package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.TariffPackageDao;
import com.plat.model.plat.TariffPackage;

@Repository
public class TariffPackageDaoImpl extends SqlSessionDaoSupport implements TariffPackageDao {

	private Logger logger = LoggerFactory.getLogger(TariffPackageDaoImpl.class);
	

	@Override
	public List<TariffPackage> findTariffPackages(TariffPackage tariffPackage) {
		return this.getSqlSession().selectList("tariffPackage.findTariffPackages",tariffPackage);
	}


	@Override
	public TariffPackage findTariffPackageById(String tariff_package_id) {
		return getSqlSession().selectOne("tariffPackage.findTariffPackageById",tariff_package_id);
	}

	@Override
	public int updateNeTariffPackageInfo(Map<String, String> nemap) {
		
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("tariffPackage.updateNeTariffPackageInfo", nemap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl updateNeTariffPackageInfo  is exception," + nemap, e);
		}
		return rows;
	}


	@Override
	public List<Map<String, Object>> findNeTariffPackageInfo(Map<String, String> nemap) {
		return getSqlSession().selectList("tariffPackage.findNeTariffPackageInfo",nemap);
	}


	@Override
	public int addNeTariffPackageInfo(Map<String, String> nemap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("tariffPackage.addNeTariffPackageInfo", nemap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl addNeInfo  is exception," + nemap, e);
		}
		return rows;
	}


	@Override
	public int delete(Map<String, String> map) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("tariffPackage.deletepackage", map);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl deletepackage  is exception," + map, e);
		}
		return rows;
	}



	@Override
	public List<Map<String, Object>> findPackagesList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("tariffPackage.findPackagesList",map);
	}


	@Override
	public int addPackages(Map<String, String> carmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("tariffPackage.addNeTariffPackages", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl addPackages  is exception," + carmap, e);
		}
		return rows;
	}


	@Override
	public int updatePackages(Map<String, String> carmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().update("tariffPackage.updatePackages", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl updatePackages  is exception," + carmap, e);
		}
		return rows;
	}


	@Override
	public Integer nePackageUseList(Map<String, String> carmap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("tariffPackage.nePackageUseList", carmap);
	}


	@Override
	public int deletePackages(Map<String, String> carmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("tariffPackage.deletePackages", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl updatePackages  is exception," + carmap, e);
		}
		return rows;
	}


	@Override
	public int adddtcenterPackages(Map<String, String> carmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("tariffPackage.adddtcenterPackages", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl addPackages  is exception," + carmap, e);
		}
		return rows;
	}


	@Override
	public int updatedtcenterPackages(Map<String, String> carmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().update("tariffPackage.updatedtcenterPackages", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl updatePackages  is exception," + carmap, e);
		}
		return rows;
	}


	@Override
	public int deletedtcenterPackages(Map<String, String> carmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("tariffPackage.deletedtcenterPackages", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========TariffPackageDaoImpl updatePackages  is exception," + carmap, e);
		}
		return rows;
	}


	
}
