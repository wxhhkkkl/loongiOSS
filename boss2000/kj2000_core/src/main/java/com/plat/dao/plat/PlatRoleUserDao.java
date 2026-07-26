package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatRoleUser;

public interface PlatRoleUserDao {

	public List<PlatRoleUser> findRoleUser(PlatRoleUser pru) ;

	public int addRoleUser(Map<String, List<PlatRoleUser>> map);

	public void delRoleUser(List<String> ids);

}
