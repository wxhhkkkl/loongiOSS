package com.plat.action.plat;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatOrg;
import com.plat.model.plat.PlatUser;
import com.plat.service.plat.PlatOrgService;
import com.plat.service.plat.PlatUserService;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatOrgAction extends BaseAction implements ModelDriven<PlatOrg> {

	Logger log = Logger.getLogger(getClass());
	@Resource
	private PlatOrgService platOrgService;
	@Resource
	private PlatUserService platUserService;

	private List<TreeNode> orgTree;

	private PlatOrg platOrg;
	

	@Override
	public PlatOrg getModel() {
		if (platOrg == null) {
			platOrg = new PlatOrg();
		}
		return platOrg;
	}


	public PlatOrg getPlatOrg() {
		return platOrg;
	}

	public void setPlatOrg(PlatOrg platOrg) {
		this.platOrg = platOrg;
	}


	public void getPlatOrgTree() {
		List<PlatOrg> orgs = platOrgService.findAll();
		orgTree = platOrgService.getPlatOrgTree(orgs, 0);
		this.returnObjectToJSONArray(orgTree);

	}

	public void getAll() {
		int counts = this.platOrgService.findTotalCount(platOrg);
		List<PlatOrg> pds = this.platOrgService.findAll();
		super.returnJsonData(pds, counts);
	}

	public void getPlatOrgByTreeId() {
		List<PlatOrg> orgs = new ArrayList<PlatOrg>();
//		int[] row = { this.getStart(), this.getLimit() };
		platOrg = platOrgService.getPlatOrgById(platOrg);
		List<PlatOrg> pds = platOrgService.getPlatOrgByTreeId(platOrg, null , orgs);
		super.returnJsonData(pds, pds.size());
	}

	public void queryAll() {
		List<PlatOrg> orgs = new ArrayList<PlatOrg>();
		List<PlatOrg> pds = platOrgService.getPlatOrgByTreeId(platOrg, getRowArr() , orgs);
		super.returnJsonData(pds, pds.size());
	}
    
	@Log(described="更新组织信息")
	public void updatePlatOrg() {
		try {
			int affected = this.platOrgService.updatePlatOrg(platOrg);
			if (affected == 1) {
				super.returnSuccess("更新成功！");
			}	
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("更新失败异常！");
		}
	}
    
	@Log(described="新增组织信息")
	public void addPlatOrg() {
		try {
			platOrg.setCreator((String) this.getSession().get("username"));
			int affected = this.platOrgService.addPlatOrg(platOrg);
			if (affected == 1) {
				super.returnSuccess("添加成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("添加失败异常！");
		}
	}
    
	@Log(described="删除组织信息")
	public void delPlatOrg() {
		PlatUser platUser = new PlatUser();
		platUser.setOrgId(platOrg.getOrgId());
		List<PlatUser> platUsers = platUserService.findPlatUsers(platUser, null);
		if (platUsers != null && platUsers.size() > 0) {
			super.returnFailur("该机构下已有用户使用,不能删除");
		} else {
			int affected = this.platOrgService.deletePlatOrg(platOrg);
			if (affected == 1) {
				super.returnSuccess("删除成功！");
			} else if(affected == -1){
				super.returnFailur("该组织下面有子节点不能删除！");
			} else{
				super.returnFailur("删除失败！");
			}
		}
	}
	

}
