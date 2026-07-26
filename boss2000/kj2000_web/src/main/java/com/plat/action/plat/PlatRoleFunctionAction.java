package com.plat.action.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.plat.PlatRoleFunctionService;
import com.plat.util.BeanMapUtil;
import com.plat.util.annotation.Log;

@Controller
@Scope("prototype")
public class PlatRoleFunctionAction extends BaseAction {
	@Resource
	private PlatRoleFunctionService platRoleFunctionService ;
	
	Logger log = Logger.getLogger(getClass());

    @Log(described="角色授权菜单功能权限")
	public void addResourceFunction() {
    	try {
    		Map<String, String> params = BeanMapUtil.paramsAware(getParameters());
    		int affected = platRoleFunctionService.addResourceFunction(params);
    		if(affected==-1){
    			this.returnFailur("授权失败,菜单未被授权");
    		}else{
    			this.returnSuccess("权限更新成功");
    		}
    		
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			this.returnFailur("授权失败");
		}
		
	}
	
	/**
	 * 根据登录用户及菜单编号查询菜单按钮权限
	 */
	public void findResourceFunctionPermission(){
		
		Long userId = (Long) this.getSession().get("userId");
		String userName = (String) this.getSession().get("username");
		String resourceId = this.getHttpServletRequest().getParameter("resourceId");
		Map<String,String> params = new HashMap<String,String>(3);
		params.put("userId", userId.toString());
		params.put("username", userName);
		params.put("resourceId", resourceId);
		List<Map<String,Object>> retDatas = platRoleFunctionService.findResourceFunctionPermission(params);
		super.returnJsonDataNoCount(retDatas);
	}
	

}
