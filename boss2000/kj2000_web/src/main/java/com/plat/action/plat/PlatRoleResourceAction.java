package com.plat.action.plat;

import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatResource;
import com.plat.service.plat.PlatResourceService;
import com.plat.service.plat.PlatRoleResourceService;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatRoleResourceAction extends BaseAction {
	
	private List<TreeNode> resourceTree ;
	@Resource
	private PlatRoleResourceService platRoleResourceService ;
	@Resource
	private PlatResourceService platResourceService ;
	

	Logger log = Logger.getLogger(getClass());
	
	private String roleId ;
	
	public String getRoleId() {
		return roleId;
	}

	public void setRoleId(String roleId) {
		this.roleId = roleId;
	}


	public void queryResourceTree(){
		List<PlatResource> platResources = platResourceService.findPlatResource();
		resourceTree = platRoleResourceService.getPlatResourceTree(platResources, 0 , roleId);
		this.returnObjectToJSONArray(resourceTree);
	}
	
	@Log(described="角色授权菜单权限")
	public void addRoleResource(){
		try {
			String resourceIds = this.getHttpServletRequest().getParameter("resourceIds");
			platRoleResourceService.addRoleResource(roleId,resourceIds);
			this.returnSuccess("权限更新成功");
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			this.returnFailur("授权失败异常！");
		}
		
	}
	

}
