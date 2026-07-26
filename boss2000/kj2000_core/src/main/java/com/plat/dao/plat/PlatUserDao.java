package com.plat.dao.plat;

import java.util.List;

import com.plat.model.plat.PlatUser;
 

public interface PlatUserDao {
	
	 List<PlatUser> findPlatUsers(PlatUser pu,int[] row);
	 List<PlatUser> findPlatUsers(PlatUser pu);
	 Integer findTotalCount(PlatUser pu);
	 int savePlatUser(PlatUser user);
     int deletePlatUserByIds(List<String> ids);
     int updatePlatUser(PlatUser pu);
     PlatUser findByUserName(String userName);
	PlatUser findPlatUserById(String userid);
	
}
