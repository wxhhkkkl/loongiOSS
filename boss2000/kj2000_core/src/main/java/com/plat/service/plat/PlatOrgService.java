package com.plat.service.plat;

import java.util.List;


import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatOrg;

public interface PlatOrgService {
   
    public List<PlatOrg> findAll();
    
    public List<TreeNode> getPlatOrgTree(List<PlatOrg> orgs , long orgPid);
    
    public Integer findTotalCount(PlatOrg platOrg);
    
    public List<PlatOrg> queryAllPlatOrg(PlatOrg po);
    
    public List<PlatOrg> getPlatOrgByTreeId(PlatOrg po , int[]row , List<PlatOrg> orgs );
    
    public PlatOrg getPlatOrgById(PlatOrg po);
    
    public int updatePlatOrg(PlatOrg po) throws Exception;

	public int addPlatOrg(PlatOrg platOrg) throws Exception;

	public int deletePlatOrg(PlatOrg platOrg);
    
}
