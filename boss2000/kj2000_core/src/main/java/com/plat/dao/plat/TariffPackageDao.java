package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.TariffPackage;

public interface TariffPackageDao {

	public List<TariffPackage> findTariffPackages(TariffPackage tariffPackage);

	public TariffPackage findTariffPackageById(String tariff_package_id);

	int updateNeTariffPackageInfo(Map<String, String> nemap);
	/**
	 * 查询的是dtcenter库里的数据
	 * @param nemap
	 * @return
	 */
	public List<Map<String, Object>> findNeTariffPackageInfo(Map<String, String> nemap);

	public int addNeTariffPackageInfo(Map<String, String> nemap);
	
	public int delete(Map<String,String> map);

	public List<Map<String, Object>> findPackagesList(Map<String, String> map);

	public int addPackages(Map<String, String> carmap);

	public int updatePackages(Map<String, String> carmap);

	public Integer nePackageUseList(Map<String, String> carmap);

	public int deletePackages(Map<String, String> carmap);

	public int adddtcenterPackages(Map<String, String> carmap);

	public int updatedtcenterPackages(Map<String, String> carmap);

	public int deletedtcenterPackages(Map<String, String> carmap);


}
