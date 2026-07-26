package com.plat.service.impl.plat;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatDictionaryDao;
import com.plat.model.plat.PlatDictionary;
import com.plat.service.plat.PlatDictionaryService;
import com.plat.util.cache.ICacheService;

@Service
//@Transactional
public class PlatDictionaryServiceImpl implements PlatDictionaryService {
	
	@Resource
	private PlatDictionaryDao platDictionaryDao ;

	@Resource
	private ICacheService iCacheService;
	
	
	@Override
	public Integer findTotalCount(PlatDictionary pd) {
		return platDictionaryDao.findTotalCount(pd);
	}

	@Override
	public List<PlatDictionary> findAll(PlatDictionary pd, int[] row) {
		return platDictionaryDao.findAll(pd, row);
	}

	
	@Override
	public List<PlatDictionary> findPlatDicCombo(PlatDictionary pd) {
		
		return platDictionaryDao.findPlatDicCombo(pd);
	
	}

	@Override
	@Transactional
	public int deletePlatDicByIds(String id) throws Exception {
	    
		String[] ids = id.split(",");
		List<String> delIds = Arrays.asList(ids);
		//手动清除被删掉的记录的缓存
		List<String> parentids = this.platDictionaryDao.findParentidById(delIds); 		//得到 父ID
		List<String> keyvalues = this.platDictionaryDao.findKeyValuesById(parentids);	//得到 父ID的 keyvalue
		try {
			iCacheService.removeKeys("interfaceCache", keyvalues,"dic-");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return this.platDictionaryDao.deletePlatDicByIds(delIds);
	}

	@Override
	@Transactional
	public int savePlatDic(PlatDictionary pd) throws Exception {
		  
		if(pd.getParentid() == null) {
			pd.setParentid(0);
		}
		PlatDictionary pd1 = new PlatDictionary();
		pd1 = this.platDictionaryDao.getFlatDicById(pd.getParentid());
		if(pd1 != null){
			pd.setCacheKeyvalue(pd1.getKeyvalue());
		}
		return this.platDictionaryDao.savePlatDic(pd);
		
	}

	@Override
	@Transactional
	public int updatePlatDic(PlatDictionary pd) throws Exception{
		//因为前台提交过了的修改数据是具体的每一个数据字典，但是清除缓存是清除他的父节点的缓存，所有要拿到他的父keyvalue
		PlatDictionary pd1 = new PlatDictionary();
		pd1 = this.platDictionaryDao.getFlatDicById(pd.getId());
		pd.setParentid(pd1.getParentid());
		
		if(pd.getParentid()!=0){
			pd1 = this.platDictionaryDao.getFlatDicById(pd.getParentid());
			pd.setKeyvalue(pd1.getKeyvalue());
		}else{
			pd.setKeyvalue(pd1.getKeyvalue());
		}
		return this.platDictionaryDao.updatePlatDic(pd);
	
	}

	
	
	//以下
	//场景
	@Override
	public List<Map<String, Object>> getSceneList(Map<String, String> map) {
		return this.platDictionaryDao.getSceneList(map);
	}

	@Override
	public Integer getSceneTotalCount(Map<String, String> map) {
		return this.platDictionaryDao.getSceneTotalCount(map);
	}

	@Override
	public Integer saveScene(Map<String, String> map) {
		return this.platDictionaryDao.saveScene(map);
	}

	@Override
	public Integer upPlatDic(Map<String, String> map) {
		return this.platDictionaryDao.upPlatDic(map);
	}

	@Override
	public Integer delPlatDic(Map<String, String> map) {
//		String[] ids = id.split(",");
//		List<String> delIds = Arrays.asList(ids);
		try {
			//删除父
			int father = this.platDictionaryDao.delFather(map);
			if(father <= 0) {
				return 2;
			}
			List<Map<String, Object>> dicList = platDictionaryDao.findByPid(map);//判断是否存在子级
			if(!dicList.isEmpty()) {
				int son = this.platDictionaryDao.delSon(map);//删除子
				if(son <= 0) {
					return 3;
				}
			}
			return 1;
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public Integer getMaxIdByGroupId(String group_id) {
		return this.platDictionaryDao.getMaxIdByGroupId(group_id);
	}
	@Override
	public List<Map<String, Object>> getBigScene() {
		return this.platDictionaryDao.getBigScene();
	}



	//字典
	@Override
	public List<Map<String, Object>> getDicList(Map<String, String> map) {
		return this.platDictionaryDao.getDicList(map);
	}
	@Override
	public Integer getTotalCount(Map<String, String> map) {
		return this.platDictionaryDao.getTotalCount(map);
	}
	@Override
	public Integer addDic(Map<String, String> map) {
		return this.platDictionaryDao.addDic(map);
	}
	
	
}
