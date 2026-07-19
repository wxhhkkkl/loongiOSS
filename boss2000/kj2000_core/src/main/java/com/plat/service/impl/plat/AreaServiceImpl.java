package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.IAreaDao;
import com.plat.model.plat.PlatArea;
import com.plat.service.plat.AreaService;
import com.plat.util.Common;

/**
 * 区域树
 * @author nz
 *
 */
@Service
public class AreaServiceImpl implements AreaService {
	private Logger logger = LoggerFactory.getLogger(AreaServiceImpl.class);
	@Resource
	private IAreaDao areaDao;
	/**
	 * 加载根节点，必定不是叶子结点
	 */
//	@Override
	public List<Map<String, String>> loadAreaTreeRoot_one(String u_company_id) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = null;
		orglist = areaDao.loadAreaTreeRoot(u_company_id);
		if(orglist != null && orglist.size() > 0){
			Map<String, String> map = null;
			for (Map<String, Object> orgmap : orglist) {
				map = new HashMap<String, String>();
				map.put("id",  orgmap.get("provId")  + "");
				map.put("text",  orgmap.get("provName")+"");
//				map.put("leaf","false" );
				treelist.add(map);
			}
		}
		return treelist;
	}
	
	/**
	 * 全加载
	 */
	@Override
	public List<Map<String, Object>> loadAreaTreeRoot(String u_company_id) {
		List<Map<String, Object>> treelist = new ArrayList<Map<String, Object>>();
		Map<String, String> proMap = new HashMap<String,String>();
		Map<String, Map<String, String>> cityOfProMap = new HashMap<String, Map<String, String>>();
		Map<String, Map<String, String>> regOfCityMap = new HashMap<String, Map<String, String>>();
		List<Map<String, Object>> areaslist = areaDao.loadAreaTree(StringUtils.isNotBlank(u_company_id) ? u_company_id : "-1");
		if(areaslist != null && areaslist.size() > 0){
			analyisArea(proMap, cityOfProMap, regOfCityMap, areaslist);
			
			for (String provId : proMap.keySet()) {
				//省名称
				String provName = proMap.get(provId);
				Map<String, Object> map1 = new HashMap<String, Object>();
				map1.put("id",  provId);
				map1.put("text", provName);
//				map1.put("leaf","false" );
				//市
				Map<String, String> cityMap = cityOfProMap.get(provId);
				List<Map<String, Object>> treelist2 = new ArrayList<Map<String, Object>>();
				//区县
				for(String cityId:cityMap.keySet()){
					String cityName = cityMap.get(cityId);
					Map<String, Object> map2 = new HashMap<String, Object>();
					map2.put("id",  cityId);
					map2.put("text", cityName);
					map2.put("pid",provId);
//					map2.put("leaf","false" );
					//区县
					Map<String, String> regMap = regOfCityMap.get(cityId);
					if(regMap==null|| regMap.size()==0){
						map2.put("children","[]");
					}else{
						List<Map<String, Object>> treelist3 = new ArrayList<Map<String, Object>>();
						for(String regId:regMap.keySet()){
							Map<String, Object> map3 = new HashMap<String, Object>();
							String regName = regMap.get(regId);
							map3.put("id",  regId);
							map3.put("text", regName);
							map3.put("pid",cityId);
							map3.put("leaf","true" );
							treelist3.add(map3);
						}
//						map2.put("children", JSONArray.fromObject(treelist3).toString());
						map2.put("children",treelist3);
					}
					treelist2.add(map2);
				}
				map1.put("children",treelist2);
//				map1.put("children", JSONArray.fromObject(treelist2).toString());
				treelist.add(map1);
			}
		}
		return treelist;
	}
	/**
	 * 全加载,携带check状态
	 */
	@Override
	public List<Map<String, Object>> loadAreasTreeWithCheck(String u_company_id,String company_id) {
		List<Map<String, Object>> treelist = new ArrayList<Map<String, Object>>();
		//用户具有的权限
		Map<String, String> u_proMap = new HashMap<String,String>();
		Map<String, Map<String, String>> u_cityOfProMap = new HashMap<String, Map<String, String>>();
		Map<String, Map<String, String>> u_regOfCityMap = new HashMap<String, Map<String, String>>();
		List<Map<String, Object>> u_areaslist = areaDao.loadAreaTree(u_company_id);
		//用户具有的权限
		Map<String, String> areaMap = new HashMap<String,String>();
		
		List<PlatArea> areasList = areaDao.findCompanyArea(company_id);
		if(u_areaslist != null && u_areaslist.size() > 0){
			analyisArea(u_proMap, u_cityOfProMap, u_regOfCityMap, u_areaslist);
			analyisArea2(areaMap,areasList);
			//先判断有几个省
			for (String provId : u_proMap.keySet()) {
				//省名称
				String provName = u_proMap.get(provId);
				Map<String, Object> map1 = new HashMap<String, Object>();
				map1.put("id",  provId);
				map1.put("text", provName);
				boolean isProCheck = false;
				if(areaMap.containsKey(provId)){
					isProCheck = true;
				}else{
					isProCheck = false;
				}
				map1.put("checked", isProCheck);
				boolean isCityCheck = false;
				//市
				Map<String, String> u_cityMap = u_cityOfProMap.get(provId);
				List<Map<String, Object>> treelist2 = new ArrayList<Map<String, Object>>();
				//区县
				for(String cityId:u_cityMap.keySet()){
					String cityName = u_cityMap.get(cityId);
					if(areaMap.containsKey(cityId)){
						isCityCheck = true;
					}else{
						isCityCheck = false;
					}
					Map<String, Object> map2 = new HashMap<String, Object>();
					map2.put("id",  cityId);
					map2.put("text", cityName);
					map2.put("checked", isCityCheck);
					//区县
					Map<String, String> u_regMap = u_regOfCityMap.get(cityId);
					boolean isRegCheck = false;
					if(u_regMap==null|| u_regMap.size()==0){//不太可能出现这种情况
						map2.put("children","[]");
					}else{
						List<Map<String, Object>> treelist3 = new ArrayList<Map<String, Object>>();
						for(String regId:u_regMap.keySet()){
							if(areaMap.containsKey(regId)){
								isRegCheck = true;
							}else{
								isRegCheck = false;
							}
							Map<String, Object> map3 = new HashMap<String, Object>();
							String regName = u_regMap.get(regId);
							map3.put("id",  regId);
							map3.put("text", regName);
							map3.put("leaf","true" );
							map3.put("checked", isRegCheck);
							treelist3.add(map3);
						}
						map2.put("children", treelist3);
					}
					treelist2.add(map2);
				}
				map1.put("children",treelist2);
				treelist.add(map1);
			}
		}
		return treelist;
	}
	/**
	 * 全加载,携带check状态
	 */
	@Override
	public List<Map<String, Object>> loadAreasTreeWithoutRegionWithCheck(String u_company_id,String company_id) {
		List<Map<String, Object>> treelist = new ArrayList<Map<String, Object>>();
		//用户具有的权限
		Map<String, String> u_proMap = new HashMap<String,String>();
		Map<String, Map<String, String>> u_cityOfProMap = new HashMap<String, Map<String, String>>();
		List<Map<String, Object>> u_areaslist = areaDao.loadAreaTreeWithoutRegion(u_company_id);
		//用户具有的权限
		Map<String, String> areaMap = new HashMap<String,String>();
		
		List<PlatArea> areasList = areaDao.findCompanyArea(company_id);
		if(u_areaslist != null && u_areaslist.size() > 0){
			analyisArea(u_proMap, u_cityOfProMap, null, u_areaslist);
			analyisArea2(areaMap,areasList);
			//先判断有几个省
			for (String provId : u_proMap.keySet()) {
				//省名称
				String provName = u_proMap.get(provId);
				Map<String, Object> map1 = new HashMap<String, Object>();
				map1.put("id",  provId);
				map1.put("text", provName);
				boolean isProCheck = false;
				if(areaMap.containsKey(provId)){
					isProCheck = true;
				}else{
					isProCheck = false;
				}
				map1.put("checked", isProCheck);
				boolean isCityCheck = false;
				//市
				Map<String, String> u_cityMap = u_cityOfProMap.get(provId);
				List<Map<String, Object>> treelist2 = new ArrayList<Map<String, Object>>();
				//区县
				for(String cityId:u_cityMap.keySet()){
					String cityName = u_cityMap.get(cityId);
					if(areaMap.containsKey(cityId)){
						isCityCheck = true;
					}else{
						isCityCheck = false;
					}
					Map<String, Object> map2 = new HashMap<String, Object>();
					map2.put("id",  cityId);
					map2.put("text", cityName);
					map2.put("checked", isCityCheck);
					map2.put("leaf","true" );
					treelist2.add(map2);
				}
				map1.put("children", treelist2);
				treelist.add(map1);
			}
		}
		return treelist;
	}

	private void analyisArea2(Map<String, String> areaMap,
			List<PlatArea> areasList) {
		if(areasList==null || areasList.size()==0){
			return;
		}
		for(PlatArea pa:areasList){
			areaMap.put(pa.getArea_id(), pa.getArea_name());
		}
	}

	private void analyisArea(Map<String, String> proMap,
			Map<String, Map<String, String>> cityOfProMap,
			Map<String, Map<String, String>> regOfCityMap,
			List<Map<String, Object>> areaslist) {
		for (Map<String, Object> areaMap : areaslist) {
			//省名称
			String provId = (String)areaMap.get("provId");
			String provName = (String)areaMap.get("provName");
			proMap.put(provId, provName);
			//市名称
			Map<String, String> cityMap = cityOfProMap.get(provId);
			if(cityMap==null){
				cityMap = new HashMap<String, String>();
				cityOfProMap.put(provId, cityMap);
			}
			String cityId = (String)areaMap.get("cityId");
			String cityName = (String)areaMap.get("cityName");
			cityMap.put(cityId, cityName);
			//区县名称
			String regId = (String)areaMap.get("regId");
			if(StringUtils.isBlank(regId) || regOfCityMap==null){
				continue;
			}
			String regName = (String)areaMap.get("regName");
			Map<String, String> regMap = regOfCityMap.get(cityId);
			if(regMap==null){
				regMap = new HashMap<String, String>();
				regOfCityMap.put(cityId, regMap);
			}
			regMap.put(regId, regName);
		}
	}
	

	@Override
	@Cacheable(value = "platArea")
	public List<PlatArea> findAllAreas() {
		List<PlatArea> areaslist = areaDao.findAllAreas();
		return areaslist;
	}
	@Override
	@Cacheable(value = "platArea", key = "#area_id")
	public PlatArea findAreaById(String area_id){
		PlatArea area = areaDao.findAreaById(area_id);
		return area;
	}

	@Override
	public String updateCompanyArea(List<Map<String, String>> companyAreaList,String company_id) {
		int row = areaDao.delCompanyArea(company_id);
		if(companyAreaList.size()>0){
			row = areaDao.insertBatchCompanyArea(companyAreaList);
		}
		return row>0?Common.SUCCESS:Common.FAILURE;
	}

}
