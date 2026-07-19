package com.plat.service.impl.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.plat.INeReportverDao;
import com.plat.service.plat.INeReportverService;

@Service
public class NeReportverServiceImpl implements INeReportverService {
	@Resource
	private INeReportverDao neReportverDao;
	
	
	@Override
	public List<Map<String, Object>> getNeReportList(Map<String, Object> map) {
		return this.neReportverDao.getNeReportList(map);
	}


	@Override
	public List<Map<String, Object>> getNeReportByReportId(Integer reportId) {
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("reportver_id", reportId);
		return this.getNeReportList(map);
	}
	
}
