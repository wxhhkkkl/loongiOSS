package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.plat.dao.IResOperateDao;
import com.plat.service.IResOperateService;
import com.plat.util.Common;

@Service
public class ResOperateServiceImpl implements IResOperateService{

	private Logger logger = LoggerFactory.getLogger(ResOperateServiceImpl.class);
	
	@Resource
	private IResOperateDao resOperateDao;
	 

	@Override
	public Integer findResCnt(Map<String, String> map) {
		return resOperateDao.findResCnt(map);
	}

	@Override
	public List<Map<String, Object>> findRes(Map<String, String> map) {
		return resOperateDao.findRes(map);
	}

	@Override
	public Integer findResBySearchCnt(Map<String, String> map) {
		return resOperateDao.findResBySearchCnt(map);
	}

	@Override
	public List<Map<String, Object>> findResBySearch(Map<String, String> map) {
		 
		return resOperateDao.findResBySearch(map);
	}

	
	
	@Override
	public List<Map<String, Object>> exportExcel( Map<String, String> map) {
		return resOperateDao.exportExcel(map);
	}
	
	@Override
	public Map<String, String> addRes(Map<String, String> carmap) {
		//carmap.put("errorcode ", "0");
	    resOperateDao.addRes(carmap);
	    
	    return carmap;
	}

	@Override
	public Map<String, String> updateRes(Map<String, String> carmap) {
		//carmap.put("errorcode ", "0");
		resOperateDao.updateRes(carmap);
		
		return carmap;
	}

	@Override
	public String deleteRes(Map<String, String> carmap) {
		int rows =  resOperateDao.deleteRes(carmap);

		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

 
 
 

 

	
}
