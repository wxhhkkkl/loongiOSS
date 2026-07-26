package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatRoleDao;
import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatRole;
import com.plat.service.plat.PlatRoleService;
import com.plat.util.Common;

@Service
//@Transactional
public class PlatRoleServiceImpl implements PlatRoleService {
	@Resource
	private PlatRoleDao platRoleDao;

	
	@Override
	public List<PlatRole> findPlatRoles(PlatRole pu, int[] row) {

		return (List<PlatRole>) platRoleDao.findPlatRoles(pu, row);

	}

	@Override
	public Integer findTotalCount(PlatRole pu) {

		return this.platRoleDao.findTotalCount(pu);
	}

	@Override
	@Transactional
	public int savePlatRole(PlatRole pu) throws Exception {

		pu.setCreateTime(new Date());
		return this.platRoleDao.savePlatRole(pu);

	}

	@Override
	@Transactional
	public int deletePlatRoleByIds(String id) throws Exception {

		String[] ids = id.split(",");
		List<String> delIds = Arrays.asList(ids);
		return this.platRoleDao.deletePlatRoleByIds(delIds);

	}

	@Override
	@Transactional
	public int updatePlatRole(PlatRole pu) throws Exception {

		return this.platRoleDao.updatePlatRole(pu);

	}

	
	@Override
	public List<TreeNode> findPlatRoles(PlatRole pr) {
		List<TreeNode> treeNotes = new ArrayList<TreeNode>();
		List<PlatRole> platRoles = platRoleDao.findPlatRoles(pr);
		for(PlatRole platRole : platRoles){
			TreeNode tn = new TreeNode();
			tn.setId(platRole.getRoleId());
			tn.setText(platRole.getRoleName());
			tn.setCls(Common.CLSFILE);
			tn.setLeaf(true);
			treeNotes.add(tn);
		}
		return treeNotes ;
	}

}
