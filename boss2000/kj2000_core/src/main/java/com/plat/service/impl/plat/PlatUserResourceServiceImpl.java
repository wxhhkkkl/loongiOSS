package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.PlatUserResourceDao;
import com.plat.model.plat.PlatUserResource;
import com.plat.service.plat.PlatUserResourceService;
import com.plat.util.Common;
@Service
public class PlatUserResourceServiceImpl implements PlatUserResourceService {
	
	@Resource
	private PlatUserResourceDao platUserResourceDao;

	@Override
	public List<PlatUserResource> findResourceByUserId(String user_id) {
		return platUserResourceDao.findResourceByUserId(user_id);
	}

	@Override
	public String saveUserResource(Map<String, String> usermap) {
		int rows =0;
		String userId = usermap.get("userid");
		String functionIds = usermap.get("functionIds");
		String creator = usermap.get("creator");
		//先删了所有关系再说
		delUserResourceByUserId(userId);
		if (StringUtils.isNotBlank(functionIds)) {
			String[] strings = functionIds.split(",");
			List<PlatUserResource> platlist = new ArrayList<PlatUserResource>();
			for(int i=0;i<strings.length;i++){
				String id = strings[i];
				if(StringUtils.isBlank(id)){
					continue;
				}
				PlatUserResource pur = new PlatUserResource();
				pur.setResourceId(id);
				pur.setUserId(userId);
				pur.setCreatTime(new Date());
				pur.setCreator(creator);
				platlist.add(pur);
				
			}
			rows = platUserResourceDao.addUserResourcesBatch(platlist);
		}else{
			return Common.SUCCESS;
		}
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String delUserResourceByUserId(String userId){
		int rows = platUserResourceDao.delUserResourceByUserId(userId);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String delUserResourceByResourceId(String resourceId){
		int rows = platUserResourceDao.delUserResourceByResourceId(resourceId);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public void delSalesmanCustomerByUserId(String user_id) {
		 platUserResourceDao.delSalesmanCustomerByUserId(user_id);
	}
}
