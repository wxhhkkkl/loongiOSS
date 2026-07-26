package com.plat.action.plat;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.helper.TreeCheckNode;
import com.plat.model.plat.PlatFunction;
import com.plat.service.plat.PlatFunctionService;
import com.plat.util.BeanMapUtil;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatFunctionAction extends BaseAction implements ModelDriven<Object> {
	@Resource
	private PlatFunctionService platFunctionService;

	Logger log = Logger.getLogger(getClass());
   
	private PlatFunction platFunction;
	
	private List<TreeCheckNode> platFuncTree ; 

	@Override
	public Object getModel() {
		if (platFunction == null) {
			platFunction = new PlatFunction();
		}
		return platFunction;
	}

	
	public void queryPlatFunction() {

		int counts = this.platFunctionService.findTotalCount(platFunction);
		List<PlatFunction> pfs = this.platFunctionService.findPlatFunction(platFunction, getRowArr());
		super.returnJsonData(pfs, counts);

	}
	
	public void queryPlatFunctionByRoleId() {
		Map<String, String> params = BeanMapUtil.paramsAware(getParameters());
		platFuncTree = platFunctionService.findPlatFunctionByRoleId(params);
		super.returnObjectToJSONArray(platFuncTree);
	}
    
	@Log(described="新增菜单功能信息")
	public void addPlatFunction() {
		try {
			String creator = (String) this.getSession().get("username");
			platFunction.setCreator(creator);
			int affected = this.platFunctionService.savePlatFunction(platFunction);
			if (affected == 1) {
				super.returnSuccess("添加成功！");
			}
			
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("添加失败异常！");
		}
	}
    
	@Log(described="删除菜单功能信息")
	public void deletePlatFunction() {
		try {
			String ids = this.getHttpServletRequest().getParameter("delIds");
			int affected = this.platFunctionService.deletePlatFunctionByIds(ids);
			returnSuccess("已成功删除" + affected + "条数据！");		
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			returnFailur("删除失败异常！");
		}
	}
    
	@Log(described="更新菜单功能信息")
	public void updatePlatFunction() {
		try {
			int affected = this.platFunctionService.updatePlatFunction(platFunction);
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
