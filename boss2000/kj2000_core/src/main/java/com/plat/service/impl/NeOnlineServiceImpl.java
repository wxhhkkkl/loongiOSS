package com.plat.service.impl;

import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.INeOnlineDao;
import com.plat.service.INeOnlineService;

@Service
public class NeOnlineServiceImpl  implements INeOnlineService{
	
	@Resource
	private INeOnlineDao neOnlineDao;

	@Override
	public Map<String, Object> getNeOnLineStatus(Map<String, String> map) {
		return neOnlineDao.getNeOnLineStatus(map);
	}
	
}
