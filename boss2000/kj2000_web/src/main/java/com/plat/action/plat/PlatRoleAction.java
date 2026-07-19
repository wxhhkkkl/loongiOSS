package com.plat.action.plat;

import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatRole;
import com.plat.service.plat.PlatRoleService;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatRoleAction extends BaseAction implements ModelDriven<PlatRole> {
	@Resource
	private PlatRoleService platRoleService;

	Logger log = Logger.getLogger(getClass());

	private PlatRole platRole;
	
	private List<TreeNode> roleTree;

	@Override
	public PlatRole getModel() {
		if (platRole == null) {
			platRole = new PlatRole();
		}
		return platRole;
	}


	public void queryPlatRole() {
		
		int counts = this.platRoleService.findTotalCount(platRole);
		List<PlatRole> pus = this.platRoleService.findPlatRoles(platRole, getRowArr());
		super.returnJsonData(pus, counts);

	}
	
	
	//根据组织ID查询组织下的角色列表
	public void queryPlatRoleByOrgId(){
		roleTree = this.platRoleService.findPlatRoles(platRole);
        this.returnObjectToJSONArray(roleTree);
	}
    
	@Log(described="新增角色信息")
	public void addPlatRole() {
		try {
			String creator = (String) this.getSession().get("username");
			platRole.setCreator(creator);
			int affected = this.platRoleService.savePlatRole(platRole);
			if (affected == 1) {
				super.returnSuccess("添加成功！");
			}
			
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("添加失败异常！");
		}
	}
    
	@Log(described="删除角色信息")
	public void deletePlatRole() {
		try {
			String ids = this.getHttpServletRequest().getParameter("delIds");
			int affected = this.platRoleService.deletePlatRoleByIds(ids);
			returnSuccess("已成功删除" + affected + "条数据！");	
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			returnFailur("删除失败异常！");
		}
	}
    
	@Log(described="更新角色信息")
	public void updatePlatRole() {
		try {
			int affected = this.platRoleService.updatePlatRole(platRole);
			if (affected == 1) {
				super.returnSuccess("更新成功！");
			} 
			
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("更新失败异常！");
		}
	}

}
