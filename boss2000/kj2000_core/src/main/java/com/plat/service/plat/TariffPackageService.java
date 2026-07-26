package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.TariffPackage;

public interface TariffPackageService {

	public List<TariffPackage> findTariffPackages(TariffPackage tariffPackage);

	public TariffPackage findTariffPackageById(String tariff_package_id);

	public List<Map<String, Object>> findPackagesList(Map<String, String> map);

	public String addPackages(Map<String, String> carmap);

	public String updatePackages(Map<String, String> carmap);

	public Integer nePackageUseList(Map<String, String> carmap);

	public String deletePackages(Map<String, String> carmap);

	public String adddtcenterPackages(Map<String, String> carmap);

	public String updatedtcenterPackages(Map<String, String> carmap);

	public String deletedtcenterPackages(Map<String, String> carmap);

}
