package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatRoleFunctionDao;
import com.plat.dao.plat.PlatRoleResourceDao;
import com.plat.model.plat.PlatRoleFunction;
import com.plat.model.plat.PlatRoleResource;
import com.plat.service.plat.PlatRoleFunctionService;
@Service
//@Transactional
public class PlatRoleFunctionServiceImpl implements PlatRoleFunctionService {
	@Resource
	private PlatRoleFunctionDao platRoleFunctionDao ;
	@Resource
	private PlatRoleResourceDao platRoleResourceDao ;


	@Override
	@Transactional
	public int addResourceFunction(Map<String,String> params) throws Exception {
		PlatRoleResource p = new PlatRoleResource();
		p.setRoleId(Long.parseLong(params.get("roleId")));
		p.setResourceId(Long.parseLong(params.get("resourceId")));
		List<PlatRoleResource> platRoleResources = this.platRoleResourceDao.findRoleResource(p);
		if(null==platRoleResources||platRoleResources.size()==0){
			return -1;
		}
		//先将该角色已有的菜单功能按钮解除
		int c = this.platRoleFunctionDao.releaseResourceFunction(params);
		String roleId = params.get("roleId").toString();
		String functionIds = params.get("functionIds").toString();
		List<PlatRoleFunction> list = new ArrayList<PlatRoleFunction>();
		if(functionIds !=null && !"".equals(functionIds)){
			String [] ids = functionIds.split(",");
			for(int i = 0 ; i < ids.length ; i++){
				PlatRoleFunction prf = new PlatRoleFunction();
				prf.setRoleId(Long.parseLong(roleId));
		     	prf.setFunctionId(Long.parseLong(ids[i]));
				list.add(prf);
			}
			Map<String, List<PlatRoleFunction>> map = new HashMap<String, List<PlatRoleFunction>>();
			map.put("resourceFunctionMap", list);
			return platRoleFunctionDao.addResourceFunction(map);
		}
		return c;
	}
    
	/**
     * 根据用户Id和菜单编号查询所对应的功能按钮权限
     * @param HashMap<String, Object> params
     * @return List<HashMap<String, Object>>
     * @author juqifei 2013-03-20 11:58:16
     * 
     */
	
	@Override
	public List<Map<String, Object>> findResourceFunctionPermission(Map<String, String> params) {
		List<Map<String, Object>> retDatas = new ArrayList<Map<String, Object>>();
		if ("admin".equals(params.get("username"))) {
			List<Map<String, Object>> datas = this.platRoleFunctionDao.findUserFunction(params);
			for(Map<String, Object> m : datas) {
				HashMap<String, Object> hm = new HashMap<String, Object>(3);
				hm.put("funcode", m.get("functionCode"));
				hm.put("funname", m.get("functionName"));
				hm.put("status", false);
				retDatas.add(hm);
			}
			
		}else{
			List<Map<String, Object>> datas = this.platRoleFunctionDao.findUserFunctionPermission(params);
			List<Map<String, Object>> roleIds = this.platRoleFunctionDao.findUserRole(params);//查询该用户哪种属于角色
			for(Map<String, Object> m : datas) {
				HashMap<String, Object> hm = new HashMap<String, Object>(3);
				for (Map<String, Object> rid : roleIds) {
					if(m.containsKey("roleId")){
						if (m.get("roleId").equals(rid.get("roleId"))) {
							hm.put("funcode", m.get("functionCode"));
							hm.put("funname", m.get("functionName"));
							if (null != m.get("roleId")&& rid.get("roleId").equals(m.get("roleId"))) {
								hm.put("status", false);// 表示启用按钮
							}
						}
					}
				}
				retDatas.add(hm);
			}
		}
		return retDatas;
	}
	
  }
