package com.plat.service.impl.plat;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.PlatNeModelDao;
import com.plat.model.plat.PlatNeModel;
import com.plat.service.plat.PlatNeModelService;

@Service
public class PlatNeModelServiceImpl implements PlatNeModelService {
	@Resource
	private PlatNeModelDao platNeModelDao;
	
 
	@Override
	@Cacheable(value = "platXTBM", key = "'ne_model-'+#neModelId")
	public PlatNeModel find(String neModelId) {
		return platNeModelDao.findById(neModelId);
	}
	
	@Override
	@Cacheable(value = "platXTBM", key = "'ne_model-'+#platNeModel.neModelId")
	public PlatNeModel find(PlatNeModel platNeModel) {
		return platNeModelDao.findById(platNeModel);
	}

	@Override
	@Cacheable(value = "platXTBM", key = "'ne_model-'+#platXTBM.neModelId")
	public List<PlatNeModel> findPlatNeModel(PlatNeModel platNeModel) {
		return (List<PlatNeModel>) platNeModelDao.find(platNeModel);
	}

 
	@Override
	@CacheEvict(value="platXTBM",allEntries=true)// 清空 缓存  
	public void reload() {  
	     //reloadAll();
	}
}
