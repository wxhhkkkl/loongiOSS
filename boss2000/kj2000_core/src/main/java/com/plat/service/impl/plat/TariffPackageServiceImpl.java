package com.plat.service.impl.plat;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.TariffPackageDao;
import com.plat.model.plat.TariffPackage;
import com.plat.service.plat.TariffPackageService;
import com.plat.util.Common;

/**
 * 套餐
 * @author nz
 *
 */
@Service
public class TariffPackageServiceImpl implements TariffPackageService {
	private Logger logger = LoggerFactory.getLogger(TariffPackageServiceImpl.class);
	@Resource
	private TariffPackageDao tariffPackageDao;

	@Override
	@Cacheable(value = "tariffPackage")
	public List<TariffPackage> findTariffPackages(TariffPackage tariffPackage) {
		try {
			return tariffPackageDao.findTariffPackages(tariffPackage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	@Cacheable(value = "tariffPackage", key = "#tariff_package_id")
	public TariffPackage findTariffPackageById(String tariff_package_id) {
		try {
			return tariffPackageDao.findTariffPackageById(tariff_package_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	@CacheEvict(value="tariffPackage",allEntries=true)
	public List<Map<String, Object>> findPackagesList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return tariffPackageDao.findPackagesList(map);
	}
	
	@Override
	@CacheEvict(value="tariffPackage",allEntries=true)
	public String addPackages(Map<String, String> carmap) {
		int rows = tariffPackageDao.addPackages(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}

	@Override
	@CacheEvict(value="tariffPackage",allEntries=true)
	public String updatePackages(Map<String, String> carmap) {
		int rows = tariffPackageDao.updatePackages(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}

	@Override
	public Integer nePackageUseList(Map<String, String> carmap) {
		// TODO Auto-generated method stub
		return tariffPackageDao.nePackageUseList(carmap);
	}

	@Override
	@CacheEvict(value="tariffPackage",allEntries=true)
	public String deletePackages(Map<String, String> carmap) {
		int rows = tariffPackageDao.deletePackages(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}

	@Override
	@Deprecated
	public String adddtcenterPackages(Map<String, String> carmap) {
		int rows = tariffPackageDao.adddtcenterPackages(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}

	@Override
	@Deprecated
	public String updatedtcenterPackages(Map<String, String> carmap) {
		int rows = tariffPackageDao.updatedtcenterPackages(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}

	@Override
	@Deprecated
	public String deletedtcenterPackages(Map<String, String> carmap) {
		int rows = tariffPackageDao.deletedtcenterPackages(carmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE; 
	}

}
