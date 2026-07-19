package com.plat.action.plat;

import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;


import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.plat.PlatUser;
import com.plat.service.plat.PlatUserService;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatUserAction extends BaseAction implements ModelDriven<PlatUser>  {

	@Resource
	private PlatUserService platUserService;

	Logger log = Logger.getLogger(getClass());

	private PlatUser platUser;
	
	@Override
	public PlatUser getModel() {
		if(platUser == null) {
			platUser = new PlatUser();
		}
		return platUser;
	}
	

	public void queryPlatUser() {
        
		int counts = this.platUserService.findTotalCount(platUser);
		List<PlatUser>  pus = this.platUserService.findPlatUsers(platUser,getRowArr());
		super.returnJsonData(pus, counts);

	}
    
	@Log(described="新增系统用户信息")
	public void addPlatUser() {
		try {
			//获取当前登录用户作为创建者
			String creator = (String) this.getSession().get("username");
			platUser.setCreator(creator);
			int affected = this.platUserService.savePlatUser(platUser);
			if (affected == 1) {
				super.returnSuccess("添加成功！");
			}
			
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("添加失败异常！");	
		}
	}
    
	@Log(described="删除系统用户信息")
	public void deletePlatUser() {

		String delIds = this.getHttpServletRequest().getParameter("delIds");
		int affected = this.platUserService.deletePlatUserByIds(delIds);
		returnSuccess("已成功删除" + affected + "条数据！");

	}
	
	@Log(described="更新系统用户信息")
	public void updatePlatUser() {
		try {
			int affected = this.platUserService.updatePlatUser(platUser);
			if (affected == 1) {
				super.returnSuccess("更新成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("更新失败异常！");
		}
	}
	
	@Log(described="修改系统用户密码")
	public void modPassword() {
		try {
			String userName = (String) this.getSession().get("username");
			String oldpw = this.getHttpServletRequest().getParameter("oldpasswd");
			String newpw = this.getHttpServletRequest().getParameter("newpasswd");
			int affected = this.platUserService.updatePassword(userName, oldpw, newpw);
			if(affected == 1) {
				returnSuccess("密码修改成功！");
			}else {
				returnFailur("修改失败，请确认您的旧密码！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			returnFailur("修改失败异常！");
		}
	}
	
	public void checkUsername() {
		
		PlatUser pu = this.platUserService.findByUserName(platUser);
		if(pu == null) {
			returnSuccess("恭喜您，该用户名可用！");
		}else {
			returnFailur("抱歉，该用户名已经存在，换个试试吧！");
		}
	}


}
