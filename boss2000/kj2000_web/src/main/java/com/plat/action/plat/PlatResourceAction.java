package com.plat.action.plat;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.plat.PlatResource;
import com.plat.service.plat.PlatResourceService;
import com.plat.util.TreeUtil;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatResourceAction extends BaseAction implements ModelDriven<PlatResource> {
	@Resource
	private PlatResourceService platResourceService;

	Logger log = Logger.getLogger(getClass());

	private PlatResource platResource;
	
	private List<PlatResource> topMenu;
	

	public List<PlatResource> getTopMenu() {
		return topMenu;
	}

	public void setTopMenu(List<PlatResource> topMenu) {
		this.topMenu = topMenu;
	}

	@Override
	public PlatResource getModel() {
		if (platResource == null) {
			platResource = new PlatResource();
		}
		return platResource;
	}
	
	//获取用户菜单列表
	public void queryResourceTree() {

		List<PlatResource> prs = platResourceService.findPlatResourceNopage(platResource);
        String jsonTree = TreeUtil.getMenuTree(prs);
        super.returnDirect(jsonTree);
	
	}
	
	/**
	 * 返回完整的json形式的菜单树
	 
    public void queryMenuTree() {
        
		List<PlatResource> prs = platResourceService.findPlatResourceNopage(platResource);
        String jsonTree = .getMenuJs(prs,getBasePath());
        super.returnDirect(jsonTree);
	
	}
	*/
    
    public void queryMenuTree() {
        String userId = this.getHttpServletRequest().getParameter("userId");
        List<PlatResource> prs = null;
        if("admin".equals(getSession().get("username").toString())) {
        	prs = platResourceService.findPlatResourceNopage(platResource);
        }else {
            prs = platResourceService.findLeftNavResource(Long.parseLong(userId));
        }
        
        String jsonTree="";
		try {
			jsonTree = TreeUtil.getMenuJs(prs,getBasePath());
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
		}
        super.returnDirect(jsonTree);
	
	}
	
	
	/**
	 * 查询所有叶子节点的菜单
	 */
	public void queryLeafResource() {

		List<PlatResource> prs =  this.platResourceService.findLeafResourceNoPage();
		super.returnJsonDataNoCount(prs);

	}
	
	/**
	 * 得到所有的菜单数据用于下拉框树形结构展示
	 */
	public void queryMenuResource4Select() {

		List<PlatResource> prs = this.platResourceService.findPlatResourceNopage(platResource);
		List<Object> data = TreeUtil.getMenuTree4Select(prs, 0);
		super.returnObjectToJSONArray(data);

	}
	
//	/**
//	 * 获取一级菜单，供主页面使用
//	 */
//	public void queryTopResource() {
//		String userId = this.getHttpServletRequest().getParameter("userId");
//		this.setTopMenu(platResourceService.findTopResource(Long.parseLong(userId)));
//	
//	}
    
	@Log(described="新增系统菜单")
	public void addPlatResource() {
		try {
			String data = this.getHttpServletRequest().getParameter("data");
			platResource = TreeUtil.menuJsonToBean(data);
			platResource.setCreator((String) this.getSession().get("username"));
			int affected = this.platResourceService.savePlatResource(platResource);
			if (affected == 1) {
				super.returnSuccess("添加成功！");
			} 	
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("添加失败异常！");
		}
	}
	
	/**
	 * 根据传的参数不同有两种更新方式
     * 如果传的是data，则说明传的是一条json串
     * 如果没传data，则处理编辑菜单详情请求
	 */
	@Log(described="更新系统菜单")
    public void updatePlatResource() {
		try {
			String data = this.getHttpServletRequest().getParameter("data");
	    	String id = this.getHttpServletRequest().getParameter("id");   //菜单id
	    	if(data != null && data != "") {
			   platResource = TreeUtil.menuJsonToBean(data);
	    	}else{
	    		platResource.setResourceId(Integer.parseInt(id));
	    	}
			int affected = this.platResourceService.updatePlatResource(platResource);
			if (affected == 1) {
				super.returnSuccess("更新成功！");
			}	
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("更新失败异常！");
		}
	}
    /**
     * 根据传的参数不同有两种删除方式
     * 如果传的是data，则说明传的是一条json串，需要进行取出id再删除
     * 如果传的是ids，表示传的是要删除的id串
     */
	@Log(described="删除系统菜单")
	public void deletePlatResource() {

		String ids = this.getHttpServletRequest().getParameter("delIds");
		String data = this.getHttpServletRequest().getParameter("data");
		if(data != "" && data != null) {
			platResource = TreeUtil.menuJsonToBean(data);
			ids = platResource.getResourceId()+"";
		}
		int affected = this.platResourceService.deletePlatResourceByIds(ids);
		returnSuccess("已成功删除" + affected + "条数据！");

	}


	
	/**
	 * 查询系统资源
	 */
	public void findResourceSys(){
		HttpServletRequest req = this.getHttpServletRequest();
		HttpServletResponse res = this.getHttpServletResponse();
		Object userIdobj = this.getSession().get("userId");
		if(userIdobj != null){
			HashMap<String, String>  map = new HashMap<String, String>();
			String resourceId = req.getParameter("resourceid");
			map.put("userId", userIdobj.toString());
			map.put("resourceId", resourceId);
			String resourceUrl = req.getParameter("resourceUrl");
			map.put("resourceUrl", resourceUrl);
			String resourceName = req.getParameter("resourceName");
			map.put("resourceName", resourceName);
			String resourcePUrl = req.getParameter("resourcePUrl");
			map.put("resourcePUrl", resourcePUrl);
			String resourcePId = req.getParameter("resourcePId");
			map.put("resourcePId", resourcePId);
			List<Map<String, Object>> reslist = this.platResourceService.findResourceSys(map);
			this.returnJsonDataNoCount(reslist);
		}else{
			String url = req.getRequestURI();
			String path = req.getContextPath();
			String basePath = req.getScheme()+"://"+req.getServerName()+":"+req.getServerPort()+path+"/";
			try {
				res.getWriter().write("<script type='text/javascript'>window.parent.location='"+basePath+"index.jsp'</script>");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
