package com.plat.dao.plat;

import java.util.List;

import com.plat.model.plat.PlatOrg;

public interface PlatOrgDao {
	
	public List<PlatOrg> findAll();
	
	public PlatOrg getPlatOrgById(PlatOrg po);
	
	public List<PlatOrg> getPlatOrgChildrenByPid(PlatOrg po,int[] row);
	
	public List<PlatOrg> getAllChildrenById(PlatOrg po ,int [] row);
	
	public Integer findTotalCount(PlatOrg platOrg);
	
	public List<PlatOrg> getPlatOrgByTreeId(PlatOrg po , int[]row);
	
	public List<PlatOrg> queryAllPlatOrg(PlatOrg po);
	
	public int updatePlatOrg(PlatOrg po);

	public int addPlatOrg(PlatOrg platOrg);
	
	public int deletePlatOrg(PlatOrg platOrg);

	public int addNewPlatOrg(PlatOrg platOrg);

}
