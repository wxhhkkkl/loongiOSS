package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.plat.dao.INeDefaultConfigDao;
import com.plat.service.INeDefaultConfigService;

@Service
public class NeDefaultConfigServiceImpl implements INeDefaultConfigService {
	private Logger logger = Logger.getLogger(NeDefaultConfigServiceImpl.class);
	@Resource
	private INeDefaultConfigDao neDefaultConfig;
	@Override
	public List<Map<String, Object>> getNeDefaultConfig(Map<String,String> map) {
		return neDefaultConfig.getNeDefaultConfig(map);
	}
}
