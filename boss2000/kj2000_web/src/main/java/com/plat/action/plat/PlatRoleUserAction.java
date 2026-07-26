package com.plat.action.plat;

import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.helper.TreeCheckNode;
import com.plat.model.plat.PlatRoleUser;
import com.plat.service.plat.PlatRoleUserService;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatRoleUserAction extends BaseAction implements ModelDriven<PlatRoleUser> {
	

	Logger log = Logger.getLogger(getClass());
	
	private PlatRoleUser platRoleUser ;
	@Resource
	private PlatRoleUserService platRoleUserService ;
	
    private List<TreeCheckNode> userTree ;
    
	@Override
	public PlatRoleUser getModel() {
		if(platRoleUser==null){
			platRoleUser = new PlatRoleUser();
		}
		return platRoleUser ;
	}

	/**
	 * 通过角色Id查找该角色下的所有用户。
	 */
	public void queryUser(){
		userTree = platRoleUserService.getUserTree(platRoleUser);
		this.returnObjectToJSONArray(userTree);
	}
	
	@Log(described="新增角色授权用户信息")
	public void addRoleUser(){
		try {
			String userIds = this.getHttpServletRequest().getParameter("userIds");
			platRoleUserService.addRoleUser(platRoleUser.getRoleId(),userIds);
			this.returnSuccess("权限更新成功");
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			this.returnFailur("授权失败异常！");
		}
		
	}
}
