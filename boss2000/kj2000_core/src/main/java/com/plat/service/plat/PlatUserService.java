package com.plat.service.plat;

import java.util.List;

import com.plat.model.plat.PlatUser;



/**
 * @author juqifei
 *
 */
public interface PlatUserService {
   
    Integer findTotalCount (PlatUser pu);
	List<PlatUser> findPlatUsers(PlatUser pu, int[] row);
	PlatUser  findByUserName(PlatUser pu);
	int savePlatUser(PlatUser pu) throws Exception;
	int updatePlatUser(PlatUser pu) throws Exception;
	int deletePlatUserByIds(String ids);
	int updatePassword(String userName,String oldpw,String newpw) throws Exception;
	public PlatUser findPlatUserById(String userid);
	PlatUser findByUserName(String username);

}
