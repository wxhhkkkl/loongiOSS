package com.plat.service.impl.plat;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.PlatXTBMDao;
import com.plat.model.plat.PlatXTBM;
import com.plat.service.plat.PlatXTBMService;

@Service
public class PlatXTBMServiceImpl implements PlatXTBMService {
	@Resource
	private PlatXTBMDao platXTBMDao;
	
	@Override
	@Cacheable(value = "platXTBM", key = "'XTBMGC-'+#platXTBM.groupId")
	public Integer findTotalCount(PlatXTBM platXTBM) {
		return  platXTBMDao.findTotalCount(platXTBM);
	}

	@Override
	@Cacheable(value = "platXTBM", key = "#xtbmId")
	public PlatXTBM find(String xtbmId) {
		return platXTBMDao.findById(xtbmId);
	}
	
	@Override
	@Cacheable(value = "platXTBM", key = "#platXTBM.xtbmId")
	public PlatXTBM find(PlatXTBM platXTBM) {
		return platXTBMDao.findById(platXTBM);
	}

	@Override
	@Cacheable(value = "platXTBM", key = "'XTBMG-'+#platXTBM.groupId")
	public List<PlatXTBM> findPlatXTBM(PlatXTBM platXTBM) {
		return (List<PlatXTBM>) platXTBMDao.find(platXTBM);
	}
	@Override
	@Cacheable(value = "platXTBM", key = "'XTBMG-'+#platXTBM.pid+'-'+#platXTBM.groupId")
	public List<PlatXTBM> findByPid(PlatXTBM platXTBM) {
		return (List<PlatXTBM>) platXTBMDao.find(platXTBM);
	}

	@Override
	@CacheEvict(value="platXTBM",allEntries=true)
	public int insert(PlatXTBM platXTBM) throws Exception {
		return platXTBMDao.save(platXTBM);
	}

	@Override
	@CacheEvict(value="platXTBM",key="#platXTBM.getXtbmId()")
	public int update(PlatXTBM platXTBM) throws Exception {
		return platXTBMDao.update(platXTBM);
	}

	@Override
	@CacheEvict(value="platXTBM",allEntries=true)
	public int delete(String delIds) throws Exception {
		String[] ids = delIds.split(",");
		List<String> listId = Arrays.asList(ids);
		return platXTBMDao.deleteByIds(listId);
	}

	@Override
	@CacheEvict(value="platXTBM",allEntries=true)// 清空 缓存  
	public void reload() {  
	     //reloadAll();
	}
	
	
	
	//以下
	@Override
	public List<Map<String, Object>> getBigScene() {
		return this.platXTBMDao.getBigScene();
	}
	@Override
	public Integer getMaxIdByGroupId(String group_id) {
		return this.platXTBMDao.getMaxIdByGroupId(group_id);
	}
	//字典
	//字典列表
	@Override
	@CacheEvict(value="platXTBM",allEntries=true)
//	@Cacheable(value="platXTBM")
	public List<Map<String, Object>> getDicList(PlatXTBM platXTBM) {
		return this.platXTBMDao.getDicList(platXTBM);
	}
	@Override
	public Integer getTotalCount(PlatXTBM platXTBM) {
		return this.platXTBMDao.getTotalCount(platXTBM);
	}
	
	//场景
	//场景列表
	@Override
//	@Cacheable(value = "platXTBM", key = "'XTBMG-'+#platXTBM.groupId")
	@CacheEvict(value="platXTBM",allEntries=true)
	public List<Map<String, String>> getSceneList(PlatXTBM platXTBM) {
		return this.platXTBMDao.getSceneList(platXTBM);
	}
	@Override
	public Integer getSceneTotalCount(PlatXTBM platXTBM) {
		return this.platXTBMDao.getSceneTotalCount(platXTBM);
	}
	@Override
	@Cacheable(value = "platXTBM", key = "#xtbmId")
	public List<PlatXTBM> findByPid(String xtbmId) {
		return platXTBMDao.findByPid(xtbmId);
	}

	@Override
	public List<String> getNeScene1List() {
		return platXTBMDao.getNeScene1List();
	}

	@Override
	public List<String> getNeScene2List() {
		return platXTBMDao.getNeScene2List();
	}

	@Override
	@CacheEvict(value="platXTBM",allEntries=true)
	public void delSon(String id) {
		platXTBMDao.delSon(id);
	}

	@Override
	@CacheEvict(value="platXTBM",key="#platXTBM.getXtbmId()")
	public int upDic(PlatXTBM platXTBM) throws Exception {
		return platXTBMDao.upDic(platXTBM);
	}
}
