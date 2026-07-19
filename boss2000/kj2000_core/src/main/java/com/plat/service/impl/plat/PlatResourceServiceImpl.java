package com.plat.service.impl.plat;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatResourceDao;
import com.plat.model.plat.PlatResource;
import com.plat.model.plat.PlatUser;
import com.plat.service.plat.PlatResourceService;
@Service
public class PlatResourceServiceImpl implements PlatResourceService {
	@Resource
	private PlatResourceDao platResourceDao;


	@Override
	@Transactional
	public int deletePlatResourceByIds(String id) {

		String[] ids = id.split(",");
		List<String> delIds = Arrays.asList(ids);
		int affected = this.platResourceDao.deletePlatResourceByIds(delIds);
		if(affected != 0) {
			this.updateResourceLeaf(0);
		}
        return affected;
	}

	@Override
	public List<PlatResource> findPlatResource() {
		return platResourceDao.findPlatResource();
	}
	
	
	@Override
	public List<PlatResource> findPlatResourceNopage(PlatResource pr) {
	
		 return this.platResourceDao.findPlatResourceNoPage(pr);
	
	}


	@Override
	public Integer findTotalCount(PlatResource pr) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	@Transactional
	public int savePlatResource(PlatResource pr) throws Exception {
		
        pr.setCreateTime(new Date());
        pr.setIsLeaf(1);    //新增加的菜单都为叶子节点
		int affected =  this.platResourceDao.savePlatResource(pr);
		if(affected == 1) {
			this.updateResourceLeaf(pr.getResourcePid());
		}
		return affected;
	  
	}

	@Override
	@Transactional
	public int updatePlatResource(PlatResource pr) throws Exception{
		
		int affected =  this.platResourceDao.updatePlatResource(pr);
		//更新菜单不需要维护叶子节点状态
		return affected;
		
	}

	
	@Override
	public List<PlatResource> findLeafResourceNoPage() {
	
		return this.platResourceDao.findLeafResourceNoPage();
	
	}

	
	@Override
	public List<PlatResource> findTopResource(PlatUser pu) {
		
		if("admin".equals(pu.getUsername())) {
		    return  this.platResourceDao.findTopResource(null);
		} else{
			return  this.platResourceDao.findTopResource(pu.getUserId());
		}
	}
	
	
	public List<PlatResource> findLeftNavResource(Long userId){
		return  this.platResourceDao.findLeftNavResource(userId);
	}
    
	/**
     * 维护菜单资源表是否是叶子节点菜单状态
     * @param pid非0，只维护父节点那条记录叶子节点状态
     *        pid为0，维护所有的叶子节点状态
     */
	@Override
	@Transactional
	public void updateResourceLeaf(long pid) {
	
		Map<String,Object> map = new HashMap<String,Object> ();
		if(pid != 0) {
			 map.put("isLeaf", 0);     //0表示非叶子节点
			 map.put("resourceId", pid);   //菜单id
			 this.platResourceDao.updateResourceLeaf(map);
		}else {
			List<PlatResource> prs = this.platResourceDao
					.findPlatResourceNoPage(new PlatResource());
			for (PlatResource pr : prs) {
				long resoureId = pr.getResourceId();
				map.put("resourceId", resoureId);
				map.put("isLeaf", 1);
				this.platResourceDao.updateResourceLeaf(map);
				for (PlatResource platRes : prs) {
					if (platRes.getResourcePid() == resoureId) { // 非叶子节点
						map.put("isLeaf", 0);
						this.platResourceDao.updateResourceLeaf(map);
						break;
					}

				}
			}
		}
	}


	@Override
	public List<PlatResource> findPlatResource(PlatResource pr, int[] row) {
		return null;
	}

	@Override
	public List<Map<String, Object>> findResourceSys(Map<String,String>map) {
	
		return 	this.platResourceDao.findResourceSys(map);
	}
	@Override
	public Map<String, Object> findCompany(String company_id){
		return 	this.platResourceDao.findCompany(company_id);
	}

}
