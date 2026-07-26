package com.plat.action.plat;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.common.listener.LoginSessionListener;
import com.plat.model.plat.PlatUser;
import com.plat.service.IOrgUserService;
import com.plat.service.plat.ILoginRecordService;
import com.plat.service.plat.PlatResourceService;
import com.plat.service.plat.PlatUserService;
@Controller
@Scope("prototype")
public class LoginAction extends BaseAction implements ModelDriven<PlatUser> {
	Logger log = Logger.getLogger(getClass());
	@Resource
	private PlatUserService platUserService;
	@Resource
	private PlatResourceService platResourceService;
	@Resource
	private ILoginRecordService loginRecordService;
	@Resource
	private IOrgUserService orgUserService;
	private PlatUser user;

	String captcha;

	public void setCaptcha(String captcha) {
		this.captcha = captcha;
	}

	@Override
	public PlatUser getModel() {
		if (user == null) {
			user = new PlatUser();
		}
		return user;
	}



	public void login1() {
		HttpServletRequest request = this.getHttpServletRequest();
		String  username = request.getParameter("username");
		String  password = request.getParameter("password");
		String  captcha = request.getParameter("captcha");
		String rand = (String) this.getSession().get("rand");
		if (!rand.equals(captcha)) {
			returnFailur("验证码错误或验证码过期！");
			return;
		}
		PlatUser user1 = new PlatUser();
		user1.setUsername(username);
		user1.setPassword(password);
		PlatUser platUser = platUserService.findByUserName(user1);
		if (null != platUser) {
			if (platUser.getStatus() != null &&  platUser.getStatus()!= 1) {
				returnFailur("该登录帐号已锁定，如有疑问请联系管理员！");
				return;
			}
			this.getSession().put("username", platUser.getUsername());
			this.getSession().put("realname", platUser.getRealName());
			this.getSession().put("userId", platUser.getUserId());
			this.getSession().put("u_companyId", platUser.getOrgId());
			this.getSession().put("orgName", platUser.getOrgName());
			this.getSession().put("hierarchy", platUser.getHierarchy());
			this.getSession().put("mgrCompanyIds", platUser.getMgrCompanyIds());
			this.getSession().put("userType", platUser.getType());
			this.getSession().put("linkId", platUser.getLinkedId());
			this.getSession().put("topMenu", platResourceService.findTopResource(platUser));
			Map<String, Object> c_map = platResourceService.findCompany(platUser.getOrgId()+"");
			//String  hierarchy = c_map != null &&  c_map.get("hierarchy") != null?  c_map.get("hierarchy").toString(): "-1";
			//this.getSession().put("hierarchy", hierarchy);
			Map<String, String> recordmap = loginRecordService.LoginRecord(platUser.getUserId()+"");
			this.getSession().put("hislogintime", recordmap.get("createtime"));
			this.getSession().put("logincnt", recordmap.get("logincnt"));
			this.getSession().put("is_manage_area", platUser.getIs_manage_area());
			this.returnSuccess("登录成功！");
		} else {
			returnFailur("登录失败,用户名或密码错误！");
		}

	}
	
	public void login() {
		HttpServletRequest request = this.getHttpServletRequest();
		PrintWriter out = null;
		try {
			 out = this.getHttpServletResponse().getWriter();
		} catch (IOException e1) {
			log.error(e1);
		}
		String  username = request.getParameter("username");
		String  password = request.getParameter("password");
		String  captcha = request.getParameter("captcha");
		String rand = (String) this.getSession().get("rand");
		if (!rand.equals(captcha)) {
			out.write("{'status': -2 , 'msg' : '验证码错误或验证码过期！'}");
			return;
		}
		
		
		PlatUser user1 = new PlatUser();
		user1.setUsername(username);
		user1.setPassword(password);
		PlatUser platUser=null;
		try {
			platUser = platUserService.findByUserName(user1);
		} catch (Exception e) {
			log.error(e);
		}
		if (null != platUser) {
			if (platUser.getStatus() != null &&  platUser.getStatus()!= 1) {
				out.write("{'status': -1 , 'msg' : '登录失败,用户已禁用！'}");
				return;
			}
			this.getSession().put("X-Access-Token", "aaaaaaaaaaaaaaaaaaaaa");
			this.getSession().put("username", platUser.getUsername());
			this.getSession().put("realname", platUser.getRealName());
			this.getSession().put("userId", platUser.getUserId());
			Long orgId = platUser.getOrgId();
			
			this.getSession().put("u_companyId",orgId );
			this.getSession().put("orgName", platUser.getOrgName());
			this.getSession().put("hierarchy", platUser.getHierarchy());
			this.getSession().put("mgrCompanyIds", platUser.getMgrCompanyIds());
			this.getSession().put("userType", platUser.getType());
//			this.getSession().put("linkId", platUser.getLinkedId());
			boolean isKJUser = orgId<10;
			this.getSession().put("isKJUser", isKJUser);
			this.getSession().put("topMenu", platResourceService.findTopResource(platUser));
//			Map<String, Object> c_map = platResourceService.findCompany(platUser.getOrgId()+"");
			//String  hierarchy = c_map != null &&  c_map.get("hierarchy") != null?  c_map.get("hierarchy").toString(): "-1";
			//this.getSession().put("hierarchy", hierarchy);
			LoginSessionListener lsl = new LoginSessionListener(platUser.getUserId(),loginRecordService);
			request.getSession().setAttribute("loginSessionListener", lsl);
			Map<String, String> recordmap = lsl.getRecordmap();
			if(recordmap==null){
				out.write("{'status': -1 , 'msg' : '登录失败,用户名或密码错误！'}");
			}
//			Map<String, String> recordmap = loginRecordService.LoginRecord(platUser.getUserId()+"");
			this.getSession().put("hislogintime", recordmap.get("createtime"));
			this.getSession().put("logincnt", recordmap.get("logincnt"));
			this.getSession().put("is_manage_area", platUser.getIs_manage_area());
			Map<String,Object> userMap = orgUserService.loadUserInfo(platUser.getUserId().toString());
			if(userMap==null){
				out.write("{'status': -1 , 'msg' : '此账号没有权限,请联系康加管理员！'}");
				return;
			}
			this.getSession().put("roleCode", userMap.get("roleCode"));
			out.write("{'status': 0 , 'msg' : '登录成功！'}");
		} else {
			out.write("{'status': -1 , 'msg' : '登录失败,用户名或密码错误！'}");
		}

	}
	
	/**
	 *所有记录 
	 */
	public void findAllReacord(){
			List<Map<String, Object>> recordlist = loginRecordService.findAllReacord(this.getSession().get("userId")+"");
			this.returnJsonDataNoCount(recordlist);
	}

}
