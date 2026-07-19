package com.plat.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import net.sf.json.JSONArray;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IDeviceDao;
import com.plat.dao.IOrgUserDao;
import com.plat.dao.plat.PlatOrgDao;
import com.plat.dao.plat.PlatRoleUserDao;
import com.plat.dao.plat.PlatUserResourceDao;
import com.plat.model.plat.PlatOrg;
import com.plat.model.plat.PlatRoleUser;
import com.plat.service.IOrgUserService;
import com.plat.util.Common;
import com.plat.util.DateUtil;

/**
 * 企业树
 * @author Administrator
 *
 */
@Service
public class OrgUserServiceImpl implements IOrgUserService {

	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private IDeviceDao deviceDao;
	@Resource
	private PlatOrgDao platorgDao;
	@Resource
	private PlatUserResourceDao platUserResourceDao;
	@Resource
	private PlatRoleUserDao platRoleUserDao;
	
	private Logger logger = LoggerFactory.getLogger(OrgUserServiceImpl.class);
	
	@Override
	public List<Map<String, String>>   loadOrgDeviceStatus(Map<String,String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = null;
		String p_companyId = map.get("p_companyId");
		if(StringUtils.isNotBlank(p_companyId)&& "root".equals(p_companyId)){ //加载用户的子节点
			orglist = orgmgrDao.loadOrgTreeRoot(map);
		}else{//加载用户的当前公司节点
			orglist = orgmgrDao.loadOrgTreeByPid(p_companyId);
		}
		if(orglist != null && orglist.size() > 0){
			Map<String, String> retMap = null;
			for (Map<String, Object> orgmap : orglist) {
				retMap = new HashMap<String, String>();
				retMap.put("id",  orgmap.get("company_id")  + "");
				retMap.put("text",  orgmap.get("company_name") +"[" + orgmap.get("ne_online_count") + "]" );
				Object cntobj = orgmap.get("cnt");
				if(cntobj != null && Integer.valueOf(cntobj.toString()) <1){
					retMap.put("leaf","true" );
				}
				treelist.add(retMap);
			}
		}
		return treelist;
	}
	@Override
	public List<Map<String, String>>   searchOrgTreeCnt(Map<String, String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = orgmgrDao.findOrgByHierarchy(map.get("hierarchy"));
		if(orglist != null && orglist.size() > 0){
			Map<String, String> c_map = new HashMap<String, String>();
			for (Map<String, Object> orgmap : orglist) {
				c_map.put(orgmap.get("company_id")+"",  orgmap.get("company_name") +"[" + orgmap.get("ne_online_count") + "]" );
			}
			List<Map<String, Object>> s_orglist = orgmgrDao.searchOrgTreeCnt(map);
			for (Map<String, Object> orgmap : s_orglist) {
				Object hierarchyobj = orgmap.get("hierarchy");
				if(hierarchyobj != null && StringUtils.isNotBlank(hierarchyobj.toString())){//
					String[] h_arr = hierarchyobj.toString().split(",");
					int count = h_arr.length;
					Map<String, String> treemap = null;
					for(int j = count; j>0; j--){
						treemap = new HashMap<String, String>(); 
						String orgid = h_arr[j-1];
						if(StringUtils.isNotBlank(orgid) && c_map.get(orgid) != null){
							treemap.put("id", orgid);
							treemap.put("text", c_map.get(orgid));
							if(treelist.size() > 0){
								treemap.put("children", JSONArray.fromObject(treelist).toString());
								treelist.remove(0);
							}else{
								treemap.put("children","[]");
							}
							treelist.add(0,treemap);
						}
					}
				}
				break;
			}
		}
		orgmgrDao.searchOrgTreeCnt(map);
		return treelist;
	}
	@Override
	public List<Map<String, Object>>   loadOrgHierarchyCmpId(String u_company_id) {
		return orgmgrDao.loadOrgHierarchyCmpId(u_company_id);
	}
	@Override
	public List<Map<String, String>>   searchOrgDeviceStatus(String searchValue, String userId) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		 List<Map<String, Object>> rootnodelist =  orgmgrDao.loadOrgTreeRootByUserId(userId); //查询根节点
		 List<Map<String, Object>> orglist = null;
		 if(rootnodelist != null && rootnodelist.size() > 0){
			 Object companyIdObj = rootnodelist.get(0).get("company_id");
			 Map<String, String> map = new HashMap<String, String>();
			 map.put("company_name", searchValue);
			 map.put("hierarchy", companyIdObj+"");
			 Map<String, Object> hc_map = orgmgrDao.searchHierarchy(map);
			 if(hc_map != null){
				 Object hierarchyobj = hc_map.get("hierarchy");
				 String hierarchy = hierarchyobj!= null ? hierarchyobj.toString() : "";
				 String[] companyId_Arr = hierarchy.substring(1).split(",");
				 List<String> c_list = new ArrayList<String>();
				 for (String compayid : companyId_Arr) {
					 if(Integer.valueOf(compayid) >= Integer.valueOf(compayid.toString())){
						 	c_list.add(compayid);
					 }
				}
				 orglist = orgmgrDao.searchOrgDeviceStatus(c_list);
			 }
		 }
		if(orglist != null && orglist.size() > 0){
			Map<String, String> map = null;
			for (Map<String, Object> orgmap : orglist) {
				map = new HashMap<String, String>();
				map.put("id",  orgmap.get("company_id")  + "");
				map.put("text",  orgmap.get("company_name") +"[在线" + orgmap.get("ne_online_count") + "]" );
				Object cntobj = orgmap.get("cnt");
				if(cntobj != null && Integer.valueOf(cntobj.toString()) <1){
					map.put("leaf","true" );
				}
				treelist.add(map);
			}
		}
		return treelist;
	}
	
	@Override
	public List<Map<String, String>> loadOrgTreeRoot(Map<String, String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = orgmgrDao.loadOrgTreeRoot(map);
		if(orglist != null && orglist.size() > 0){
			Map<String, String> retmap = null;
			for (Map<String, Object> orgmap : orglist) {
				retmap = new HashMap<String, String>();
				retmap.put("id",  orgmap.get("company_id")  + "");
				retmap.put("text",  orgmap.get("company_name")+"");
				Object cntobj = orgmap.get("cnt");
				if(cntobj != null && Integer.valueOf(cntobj.toString()) <1){
					retmap.put("leaf","true" );
				}
				treelist.add(retmap);
			}
		}
		return treelist;
	}
	@Override
	public List<Map<String, String>> loadOrgTree(String companyId) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = orgmgrDao.loadOrgTreeByPid(StringUtils.isNotBlank(companyId) ? companyId : "-1");
		if(orglist != null && orglist.size() > 0){
			Map<String, String> map = null;
			for (Map<String, Object> orgmap : orglist) {
				map = new HashMap<String, String>();
				map.put("id",  orgmap.get("company_id")  + "");
				map.put("text",  orgmap.get("company_name")+"");
				Object cntobj = orgmap.get("cnt");
				if(cntobj != null && Integer.valueOf(cntobj.toString()) <1){
					map.put("leaf","true" );
				}
				treelist.add(map);
			}
		}
		return treelist;
	}
	/**
	 * 新方法，全加载 组织树，
	 * @author NIUZHEN
	 */
	@Override
	public List<Map<String, Object>> loadOrgTree(Map<String, String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		//这里放的是所有组织及其下一集的节点
		List<Map<String, Object>> c_map = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> s_orglist = new ArrayList<Map<String, Object>>();
		try {
			s_orglist = orgmgrDao.loadOrgTree(map.get("hierarchy"));
		} catch (Exception e) {
			logger.error("",e);
		}
//		return buildTree(s_orglist);
		
		int size = s_orglist.size();
		
		List<String> rootList = new ArrayList<String>();
		for (int i=0;i<size;i++) {
			
			Map<String, Object> orgmap=s_orglist.get(i);
			String id = orgmap.get("company_id")+"";
			if(i==0){
				rootList.add(id);
			}
			String pid = orgmap.get("p_company_id")+"";
			int cnt = Integer.valueOf( orgmap.get("cnt")+"");
			//父节点
//			Map<String, Object> porgmap = (Map<String, Object>)c_map.get(pid);
//			if(porgmap==null || porgmap.size()==0){//找不到父节点
//			}
			
//			Object sunObj = porgmap.get("children");
//			if(sunObj==null){
//				sunObj = new HashSet<String>();
//				porgmap.put("children", sunObj);
//			}
			//父节点下的集合
//			Set<String> sunSet = (Set<String>)sunObj;
//			sunSet .add(id);//将该节点放入子节点集合
			Map<String, Object> node = new HashMap<String, Object>();
			node.put("id", id);
			node.put("text", orgmap.get("company_name")+"");
			node.put("parent", pid);
			//判断节点是否是叶子
			if(cnt==0){//此节点是叶子节点
				node.put("leaf", "true");
			}
			c_map.add(node);
		}
		List<Map<String, Object>> treeList = buildTree(c_map);
		return treeList;
		
//		//从根开始遍历
//		for(String rootId:rootList){
//			Map<String, Object> root = (Map<String, Object>)c_map.get(rootId);//根
//			//子节点
//			Object obj = root.get("leaf");
//			
//			
//		}
//		for (Map<String, Object> orgmap : s_orglist) {
//			Object hierarchyobj = orgmap.get("hierarchy");
//			if(hierarchyobj != null && StringUtils.isNotBlank(hierarchyobj.toString())){//
//				String[] h_arr = hierarchyobj.toString().split(",");
//				int count = h_arr.length;
//				Map<String, String> treemap = null;
//				for(int j = count; j>0; j--){
//					treemap = new HashMap<String, String>(); 
//					String orgid = h_arr[j-1];
//					if(StringUtils.isNotBlank(orgid) && c_map.get(orgid) != null){
//						treemap.put("id", orgid);
//						treemap.put("text", c_map.get(orgid));
//						if(treelist.size() > 0){
//							treemap.put("children", JSONArray.fromObject(treelist).toString());
//							treelist.remove(0);
//						}else{
//							treemap.put("children","[]");
//						}
//						treelist.add(0,treemap);
//					}
//				}
//			}
//		}
//		return treelist;
	}
	
	private Map getNode(Map orgmap,List childNodes){
		Map<String, Object> node = new HashMap<String, Object>();
		node.put("id", orgmap.get("company_id")+"");
		node.put("text", orgmap.get("company_name")+"");
//		node.put("hidden",true);
//		node.put("parent", orgmap.get("p_company_id")+"");
		//判断节点是否是叶子
		if(childNodes==null || childNodes.size()==0){//此节点是叶子节点
			node.put("leaf", "true");
		}else{
			node.put("children", childNodes);// JSONArray.fromObject(childNodes).toString()
		}
		return node;
	}
	
	private Map getEbNode(Map orgmap,List childNodes,Map<String,Boolean> ph){
		Map<String, Object> node = new HashMap<String, Object>();
		String id =  orgmap.get("company_id")+"";
		if(id.length()<3){
			logger.info("根");
		}
		node.put("id",id);
		node.put("text", orgmap.get("company_name")+"");
		String one_p_company_id=orgmap.get("p_company_id").toString();
		boolean nodeHidden = false;
		if(orgmap.get("is_customer_statis")!=null
				&& "1".equals(orgmap.get("is_customer_statis")+"")
				&& orgmap.get("is_auto_create_cc")!=null
				&& "1".equals(orgmap.get("is_auto_create_cc")+"")){
			nodeHidden = false;
			ph.put(one_p_company_id, false);//给父节点设置非隐藏
		}else{
			if(ph.get(id)!=null){//子节点给此节点设置的隐藏属性
				if(!ph.get(id)){//子节点给此节点设置的非隐藏
					nodeHidden = false;
				}else{
					nodeHidden = true;
				}
			}else{
				nodeHidden = true;
			}
			
			if(ph.get(one_p_company_id)==null){//父节点设置了不隐藏属性
				ph.put(one_p_company_id,nodeHidden);
			}else{
				 if(ph.get(one_p_company_id)){
					 ph.put(one_p_company_id,nodeHidden);
				 }
			}
		}
		
//		node.put("hidden",true);
//		node.put("parent", orgmap.get("p_company_id")+"");
		//判断节点是否是叶子
		if(childNodes==null || childNodes.size()==0){//此节点是叶子节点
			node.put("leaf", "true");
		}else{
			node.put("children", childNodes);// JSONArray.fromObject(childNodes).toString()
		}
//		node.put("hidden",nodeHidden);
		if(!nodeHidden){
			return node;
		}
		
		return null;
	}
	
	
	/**
	 * 加载企业大脑组织
	 * @author NIUZHEN
	 */
	@Override
	public List<Map<String, String>> loadEbOrgTree(Map<String, String> map) {
		long startT = new Date().getTime();
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> s_orglist = new ArrayList<Map<String, Object>>();
		try {
			s_orglist = orgmgrDao.loadEbOrgTree(map.get("hierarchy"));
		} catch (Exception e) {
			logger.error("",e);
		}
		long endT = new Date().getTime();
		logger.info("查询左侧企业大脑树数据耗时"+(endT-startT));
		int size = s_orglist.size();
		if(size>0){
			String company_name = map.get("company_name");
			boolean search = StringUtils.isNotBlank(company_name);
			//缓存 父级-节点关系
			Map<String,List> relationMap = new HashMap<String,List>();
			Map<String,Boolean> parentHidden = new HashMap<String,Boolean>();
			//找到根
			Map<String, Object> rootMap = s_orglist.get(size-1);
			String h_length = rootMap.get("h_length").toString();
			//最后一级叶子
			for(int a=0;a<size;a++){
				Map<String, Object> oneMap=s_orglist.get(a);
				String one_p_company_id=oneMap.get("p_company_id").toString();
				String one_h_length= oneMap.get("h_length").toString();
				String one_company_id=oneMap.get("company_id").toString();
				String one_company_name = oneMap.get("company_name").toString();
				Object one_company_code=oneMap.get("company_code");
				List childNodes = relationMap.get(one_company_id);
				if(search){
					if(childNodes==null || childNodes.size()==0){//没有子节点
						if(one_company_code==null || (one_company_code.toString()).indexOf(company_name)<0){
							continue;
						}
					}
					
				}
				
				Map node = getEbNode(oneMap,childNodes,parentHidden);
				if(node==null){
					continue;
				}
				List levelNodeList = relationMap.get(one_p_company_id);
				if(levelNodeList==null){
					levelNodeList = new ArrayList();
				}
				levelNodeList.add(node);
				relationMap.put(one_p_company_id, levelNodeList);
				if(one_h_length.equals(h_length)){//根
					treelist.add(node);
				}
			}
		}
		 endT = new Date().getTime();
		logger.info("拼装左侧企业大脑树耗时"+(endT-startT));
		return treelist;
	}
	
	
	
	/**
	 * 新方法，全加载 组织树，
	 * @author NIUZHEN
	 */
	@Override
	public List<Map<String, String>> loadAllOrgTree(Map<String, String> map) {
		long startT = new Date().getTime();
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> s_orglist = new ArrayList<Map<String, Object>>();
		try {
			s_orglist = orgmgrDao.loadOrgTree(map.get("hierarchy"));
		} catch (Exception e) {
			logger.error("",e);
		}
		long endT = new Date().getTime();
		logger.info("查询左侧树数据耗时"+(endT-startT));
		int size = s_orglist.size();
		if(size>0){
			String company_name = map.get("company_name");
			boolean search = StringUtils.isNotBlank(company_name);
			//缓存 父级-节点关系
			List nodeList = new ArrayList();
			Map<String,List> relationMap = new HashMap<String,List>();
			//找到根
			Map<String, Object> rootMap = s_orglist.get(size-1);
			String h_length = rootMap.get("h_length").toString();
			//最后一级叶子
			for(int a=0;a<size;a++){
				Map<String, Object> oneMap=s_orglist.get(a);
				String one_p_company_id=oneMap.get("p_company_id").toString();
				String one_h_length= oneMap.get("h_length").toString();
				String one_company_id=oneMap.get("company_id").toString();
				String one_company_name = oneMap.get("company_name").toString();
				Object one_company_code=oneMap.get("company_code");
				List childNodes = relationMap.get(one_company_id);
				if(search){
					if(childNodes==null || childNodes.size()==0){//没有子节点
						if(one_company_code==null || (one_company_code.toString()).indexOf(company_name)<0){
							continue;
						}
					}
					
				}
				List levelNodeList = relationMap.get(one_p_company_id);
				if(levelNodeList==null){
					levelNodeList = new ArrayList();
				}
				Map node = getNode(oneMap,childNodes);
				levelNodeList.add(node);
				relationMap.put(one_p_company_id, levelNodeList);
				if(one_h_length.equals(h_length)){//根
					treelist.add(node);
				}
			}
		}
		 endT = new Date().getTime();
		logger.info("拼装左侧树耗时"+(endT-startT));
		return treelist;
	}
    /**
     * 构建树形结构
     * @return
     */
    public List<Map<String, Object>> buildTree(List<Map<String, Object>> map) {
        List<Map<String, Object>> treeNodes = new ArrayList<Map<String, Object>>();
        List<Map<String, Object>> rootNodes = getRootNodes(map);
        for (Map<String, Object> rootNode : rootNodes) {
            buildChildNodes(rootNode,map);
            treeNodes.add(rootNode);
        }
        return treeNodes;
    }

    /**
     * 递归子节点
     * @param node
     */
    public void buildChildNodes(Map<String, Object> node,List<Map<String, Object>> map) {
        List<Map<String, Object>> children = getChildNodes(node,map);
        if (!children.isEmpty()) {
            for(Map<String, Object> child : children) {
                buildChildNodes(child,map);
            }
            node.put("children", children);
        }
    }

    /**
     * 获取父节点下所有的子节点
     * @param pnode
     * @return
     */
    public List<Map<String, Object>> getChildNodes(Map<String, Object> pnode,List<Map<String, Object>> map) {//传入父节点对象，如果为该父节点的子节点，则放入子节点集合中
        List<Map<String, Object>> childNodes = new ArrayList<Map<String, Object>>();
        String isLeaf = String.valueOf(pnode.get("leaf"));
        if(StringUtils.isNotBlank(isLeaf) && Boolean.valueOf(isLeaf)){
        	 return childNodes;
        }
        for (Map<String, Object> n : map){//从map中筛选所以为pnode的子节点
        	String pid = n.get("parent")+"";
            if (pid.equals(pnode.get("id"))) {
                childNodes.add(n);
            }
        }
        return childNodes;
    }

    /**
     * 判断是否为根节点
     * @param node
     * @return
     */
//    public boolean rootNode(Map<String, Object> node,List<Map<String, Object>> map) {
//        boolean isRootNode = true;
//        for (Map<String, Object> n : map){//从nodes中筛选所以父节点
//            if (node.getSj_cybh().equals(n.getCybh())) {//判断传入的node对象中，他的上级成员编号还有没有node中的成员编号与之对应，如果没有，则为根节点
//                isRootNode= false;
//                break;
//            }
//        }
//        return isRootNode;
//    }

    /**
     * 获取集合中所有的根节点
     * @return
     */
    public List<Map<String, Object>> getRootNodes(List<Map<String, Object>> map) {
        List<Map<String, Object>> rootNodes = new ArrayList<Map<String, Object>>();
        for (Map<String, Object> n : map){
            String pid = n.get("parent")+"";
            if("-1".equals(pid)){
            	rootNodes.add(n);
            	//break;
            }
        }
        return rootNodes;
    }
	
	
	@Override
	public List<Map<String, String>> searchCompayTree(Map<String, String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = orgmgrDao.searchCompayTree(map);
		Map<String,String> cmpmap = new HashMap<String, String>();
		/*List<Set<Object>>  list = new ArrayList<Set<Object>>();*/
		if(orglist != null && orglist.size() > 0){
			for (Map<String, Object> orgmap : orglist) {
				cmpmap.put(orgmap.get("company_id")+"", orgmap.get("company_name") + ""); //保存公司key-vaue(id:name)
			}
			for (Map<String, Object> orgmap : orglist) {
				//cmpmap.put(orgmap.get("company_id")+"", orgmap.get("company_name") + ""); //保存公司key-vaue(id:name)
				Object hierarchyobj = orgmap.get("hierarchy");
				if(hierarchyobj != null && StringUtils.isNotBlank(hierarchyobj.toString())){//
					String[] h_arr = hierarchyobj.toString().split(",");
					int count = h_arr.length;
/*					Set<Object> set = null;
					for (int i=0;i<count;i++) {
						if(list.size() > i){
							 set = list.get(i);
						}else{
							set = new HashSet<Object>();
						} 
						set.add(h_arr[i]);
						list.add(set); 
					}*/
					Map<String, String> treemap = null;
					for(int j = count; j>0; j--){
						treemap = new HashMap<String, String>(); 
						String orgid = h_arr[j-1];
						if(StringUtils.isNotBlank(orgid) && cmpmap.get(orgid) != null){
							treemap.put("id", orgid);
							treemap.put("text", cmpmap.get(orgid));
							treemap.put("checked", "false");
							if(treelist.size() > 0){
								treemap.put("children", JSONArray.fromObject(treelist).toString());
								treelist.remove(0);
							}else{
								treemap.put("children","[]");
							}
							treelist.add(0,treemap);
						}
					}
				}
				break;
			}
		}
/*		for(int i = 0; i<list.size(); i++){
			Set<Object> set = list.get(i);
		}*/
		
		return treelist;
	}

	@Override
	public List<Map<String, String>> findOrgorCarById(String companyId) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = orgmgrDao.loadOrgTreeByPid(StringUtils.isNotBlank(companyId) ? companyId : "-1");//加载子组织
		if(orglist != null && orglist.size() > 0){
			Map<String, String> map = null;
			for (Map<String, Object> orgmap : orglist) {
				map = new HashMap<String, String>();
				Object idobj = orgmap.get("company_id");
				int id = idobj != null ? Integer.valueOf(idobj.toString()) : '0';
				map.put("id", id  + "");
				map.put("text",  orgmap.get("company_name") + "");
				//map.put("leaf", id > 3 ? "true" : "false" );
				treelist.add(map);
			}
		}else{
			List<Map<String, Object>> carlist = deviceDao.findCarByCompanyId(companyId);//加载设备
			if(carlist != null && carlist.size() > 0){
				Map<String, String> map = null;
				for (Map<String, Object> carmap : carlist) {
					map = new HashMap<String, String>();
					map.put("id", carmap.get("car_number")  + "");
					map.put("text",  carmap.get("car_number") + "");
					map.put("leaf",  "true" );
					treelist.add(map);
				}
			}
		}
		return treelist;
	}
	@Override
	public List<Map<String, String>> loadOrgAndNeTree(String companyId) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = orgmgrDao.loadOrgTreeByPid(StringUtils.isNotBlank(companyId) ? companyId : "-1"); //加载子公司
		if(orglist != null && orglist.size() > 0){
			Map<String, String> map = null;
			for (Map<String, Object> orgmap : orglist) {
				map = new HashMap<String, String>();
				Object idobj = orgmap.get("company_id");
				int id = idobj != null ? Integer.valueOf(idobj.toString()) : '0';
				map.put("id", id  + "");
				map.put("text",  orgmap.get("company_name") + "");
				//map.put("leaf", id > 3 ? "true" : "false" );
				treelist.add(map);
			}
		}else{
			List<Map<String, Object>> carlist = deviceDao.findCarByCompanyId(companyId); //加载设备
			if(carlist != null && carlist.size() > 0){
				Map<String, String> map = null;
				for (Map<String, Object> carmap : carlist) {
					map = new HashMap<String, String>();
					map.put("id", carmap.get("ne_id")  + "");
					map.put("text",  carmap.get("ne_no") + "");
					map.put("leaf",  "true" );
					treelist.add(map);
				}
			}
		}
		return treelist;
	}

	@Override
	public Integer findUserByOrgidCnt(Map<String, String> map) {
		return orgmgrDao.findUserByOrgidCnt(map);
	}
	@Override
	public List<Map<String, Object>> findUserByOrgid(Map<String, String> map) {
		return orgmgrDao.findUserByOrgid(map);
	}
	@Override
	public Integer searchUserCnt(Map<String, String> umap) {
		return orgmgrDao.searchUserCnt(umap);
	}
	@Override
	public List<Map<String, Object>> searchUser(Map<String, String> umap) {
		return orgmgrDao.searchUser(umap);
	}

	@Override
	public boolean isExistUsername(String username) {
		boolean flag = true;
		int rows = orgmgrDao.isExistUsername(username);
		if(rows> 0 ){
			flag = false;
		}
		return flag;
	}
	@Override
	public String addUserInfo(Map<String, String> usermap) {
		String msg = Common.FAILURE;
		usermap.put("userid", "");
		int rows = orgmgrDao.addUserInfo(usermap);
		if(rows> 0 ){
			Map<String, String> map = new HashMap<String, String>();
			map.put("userid",  usermap.get("userid"));
			map.put("roleid", usermap.get("roleid"));
			int role_row = orgmgrDao.addUserRole(map);
			if(role_row > 0){
				msg =  Common.SUCCESS ;
			}
		}
		return msg;
	}

	@Override
	@Transactional
	public String updateUserInfo(Map<String, String> usermap) {
		int rows = 0;
		if(StringUtils.isNotBlank(usermap.get("roleId"))){
			Map<String, String> map = new HashMap<String, String>();
			map.put("userid",  usermap.get("userid"));
			map.put("roleid", usermap.get("roleId"));
			Map<String, Object> platRoleUser = orgmgrDao.findPlatROleUserByUID(usermap.get("userid"));
			String oldRoleId = platRoleUser.get("roleId").toString();
			String oper_desc = "roleId"+oldRoleId+"-->"+usermap.get("userid");
			usermap.put("OPER_DESC", oper_desc);
			rows = orgmgrDao.updateUserRoleByUserId(map);
			if(rows>0) {
				usermap.put("IS_SUCCESS", "1");
			}else {
				usermap.put("IS_SUCCESS", "2");
			}
			usermap.put("FUN_ID","0403");
			usermap.put("FUN_NAME", "角色修改");
			usermap.put("OPER_TIME", DateUtil.getCurrentTime());
			insertOperLog(usermap);
		}else{
			rows=1;
		}
		if(rows> 0 ){
			try {
				orgmgrDao.updateUserInfo(usermap);
			} catch (Exception e) {
				logger.error(e.getMessage());
				rows=0;
			}
		}
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;

	}
	

	@Override
	public Integer findOrgByPidCnt(Map<String, String> map) {
		return orgmgrDao.findOrgByPidCnt(map);
	}
	@Override
	public List<Map<String, Object>> findOrgByPid(Map<String, String> map) {
		return orgmgrDao.findOrgByPid(map);
	}
	@Override
	public Integer searchOrgInfoCnt(Map<String, String> orgmap) {
		return orgmgrDao.searchOrgInfoCnt(orgmap);
	}
	@Override
	public List<Map<String, Object>> searchOrgInfo(Map<String, String> orgmap) {
		return orgmgrDao.searchOrgInfo(orgmap);
	}

	@Override
	public String addOrgInfo(Map<String, String> orgmap) {
		//获取自增ID
		String nextid = "";
		HashMap<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		orgmgrDao.callprcGetSequence(nextmap);
		orgmap.put("company_id", nextmap.get("nextid"));
		int rowcpy = orgmgrDao.addOrgInfo(orgmap);
		
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String addCompanyInfo(Map<String, String> orgmap) {
		String nextid = "";
		HashMap<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		orgmgrDao.callprcGetSequence(nextmap);
		orgmap.put("company_id", nextmap.get("nextid"));
		orgmap.put("company_seachcode",nextmap.get("nextid") );
		int rowcpy = orgmgrDao.addCompanyInfo(orgmap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String updateOrgInfo(Map<String, String> orgmap) {
		int rows = orgmgrDao.updateOrgInfo(orgmap);
		PlatOrg org = new PlatOrg();
		org.setOrgId(Long.valueOf(orgmap.get("company_id")));
		org.setOrgName(orgmap.get("company_name"));
		org.setOrgAddr(orgmap.get("company_address"));
		org.setOrgAddr(orgmap.get("is_manage_area"));
		platorgDao.updatePlatOrg(org);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	/**
	 * 删除组织
	 * @author NIUZHEN
	 */
	@Override
	public String delCompanyById(Map<String,String> map){
		String msg = Common.FAILURE;
		//1是否存在下属组织  2是否有设备终端
		int subcnt = orgmgrDao.isExistSubCompanyByPid(map.get("company_id")); //子公司数量
		if(subcnt >0){
			return "该组织下存在子组织，不能删除！";
		}
		
		int necnt = orgmgrDao.countNes(map);//设备数量
		if(necnt >0){
			return "该组织下有终端设备，不能删除！";
		}
		Map<String,String> belongMap =new HashMap<String,String>();
		belongMap.put("belong_hierarchy", map.get("company_id"));
		necnt = orgmgrDao.countNes(belongMap);//设备数量
		if(necnt >0){
			return "该组织下有租赁设备，不能删除！";
		}
		int delRows = orgmgrDao.delCompanyById(map);
		if(delRows > 0){
			PlatOrg org = new PlatOrg();
			org.setOrgId(Long.valueOf(map.get("company_id")));
			platorgDao.deletePlatOrg(org);
			msg = Common.SUCCESS;
		}
		
		return msg;
	}

	@Override
	public  Map<String, Object> loadOrginfo (String company_id) {
		return orgmgrDao.loadOrginfo(company_id);
	}
	
	@Override
	@Transactional
	public String delUserByUId(Map<String,String> map){
		String msg = Common.FAILURE;
		String user_id = map.get("user_id");
		int delUserResource = orgmgrDao.delUserResourceByUId(user_id);
		
		PlatRoleUser pru = new PlatRoleUser();
		pru.setUserId(Long.valueOf(user_id));
		List<PlatRoleUser> list = platRoleUserDao.findRoleUser(pru);
		
		List<String> strlist = new ArrayList<String>();
		
		if (list.size()>0) {
			for(int i=0;i<list.size();i++){
				strlist.add(String.valueOf(list.get(i).getRoleUserId()));
				if(list.get(i).getRoleId()==31) {
					Integer userId =Integer.parseInt(String.valueOf(list.get(i).getUserId())); 
					deviceDao.delRelationNeAndUserByUserId(userId);
				}
			}
		}
		Map<String, Object> user = orgmgrDao.findUserByUID(user_id);
		platRoleUserDao.delRoleUser(strlist);
		map.put("RES_ID", user_id);
		map.put("RES_NAME", (String) user.get("username"));
		map.put("FUN_ID","0402");
		map.put("FUN_NAME", "删除");
		map.put("OPER_TIME", DateUtil.getCurrentTime());
		int delRows = orgmgrDao.delUserByUId(user_id);
		if(delRows > 0){
			map.put("IS_SUCCESS", "1");
			try {
				orgmgrDao.delRoleUserByUserId(user_id);
				msg = Common.SUCCESS;
			}catch(Exception e) {
				e.printStackTrace();
			}
		}else {
			map.put("IS_SUCCESS", "2");
		}
		insertOperLog(map);
		return msg;
	}
	/* (non-Javadoc)
	 * @see com.plat.service.IOrgUserService#findRoleInfo()
	 */
	@Override
	public List<Map<String, Object>> findRoleInfo(String user_id) {
		return orgmgrDao.findRoleInfo(user_id);
	}
	/* (non-Javadoc)
	 * @see com.plat.service.IOrgUserService#findRoleInfo()
	 */
	@Override
	public Map<String, Object> loadUserInfo(String userId) {
		Map<String, Object> usermap = orgmgrDao.loadUserInfo(userId);
		return usermap;
	}
	@Override
	public String loadHeadImg(String serverName) {
		return orgmgrDao.loadHeadImg(serverName);
	}
	@Override
	public List<Map<String, Object>> findAllUserByOrgid(Map<String, String> map) {
		return orgmgrDao.findAllUserByOrgid(map);
	}
	@Override
	public Map<String, Object> findCompanyInfo(String userId) {
		return orgmgrDao.findCompanyInfo(userId);
	}
	@Override
	public Map<String, Object> findUserInfoById(String userId) {
		return orgmgrDao.findUserInfoById(userId);
	}
	
	@Override
	public List<Map<String, String>> loadRuleOrgTree(Map<String, String> map) {
		String companyId=map.get("company_id");
		String companyName = map.get("company_name");
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		companyId= StringUtils.isNotBlank(companyId) ? companyId : "-1";
		Map<String,String> searchmap = new HashMap<String,String>();
		Integer id = Integer.valueOf(companyId);
		Integer flag=null;
		if(id<10) {
			flag = 1; 
		}else {
			flag=0;
		}
		searchmap.put("companyId", companyId);
		searchmap.put("flag", flag+"");
		List<Map<String, Object>> orglist = orgmgrDao.loadRuleOrgTree(searchmap);
		if(orglist != null && orglist.size() > 0){
			Map<String, String> retmap = null;
			for (Map<String, Object> orgmap : orglist) {
				String text = orgmap.get("company_name")+"";
				String code = orgmap.get("company_code")+"";
				if(StringUtils.isNotBlank(companyName)){
					if(StringUtils.isNotBlank(code)){
						if(code.indexOf(companyName)<0){
							continue;
						}
					}else{
						continue;
					}
				}
				retmap = new HashMap<String, String>();
				retmap.put("id",  orgmap.get("company_id")  + "");
				retmap.put("text", text);
				retmap.put("leaf","true" );
				treelist.add(retmap);
			}
		}
		return treelist;
	}
	@Override
	public List<Map<String, Object>> findUsersByOrg(Map<String, String> map) {
		List<Map<String,Object>> list = orgmgrDao.findUsersByOrg(map);
		
		return list;
	}
	@Override
	public Integer findUsersByOrgCnt(Map<String, String> map) {
		return orgmgrDao.findUsersByOrgCnt(map);
	}

	private void insertOperLog(Map<String,String> map) {
		map.put("RES_TYPE_NAME", "plat_user");
		try {
			orgmgrDao.insertUserOperLog(map);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public Map<String, Object> findUserByUID(String userId) {
		return orgmgrDao.findUserByUID(userId);
	}
	@Override
	public Map<String, Object> findUserRole(String user_id) {
		return orgmgrDao.findUserRole(user_id);
	}
	@Override
	public int seachCodeInfoCnt(String p_company_id) {
		// TODO Auto-generated method stub
		return orgmgrDao.seachCodeInfoCnt(p_company_id);
	}
	@Override
	public Map<String, Object> findSeachCodeByPid(String p_company_id) {
		// TODO Auto-generated method stub
		return orgmgrDao.findSeachCodeByPid(p_company_id);
	}
	@Override
	public Map<String, Object> finddefaultCompany(String companyId) {
		// TODO Auto-generated method stub
		 return orgmgrDao.finddefaultCompany(companyId);
	}
	@Override
	public String findUserOrg(String userId) {
		// TODO Auto-generated method stub
		return orgmgrDao.findUserOrg(userId);
	}
	@Override
	public List<Map<String, Object>> findRoleInfoOrg(String userId) {
		// TODO Auto-generated method stub
		return orgmgrDao.findRoleInfoOrg(userId);
	}
	@Override
	public Map<String, Object> findRoleById(String roleId) {
		// TODO Auto-generated method stub
		return orgmgrDao.findRoleById(roleId);
	}
	@Override
	public List<String> findAllCompanyNo() {
		return orgmgrDao.findAllCompanyNo();
	}
	@Override
	public int searchSaaSByIdCnt(Map<String, String> map) {
		return orgmgrDao.searchSaaSByIdCnt(map);
	}
	@Override
	public List<Map<String, Object>> searchSaaSByIdInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return orgmgrDao.searchSaaSByIdInfo(map);
	}
	@Override
	public List<Map<String, Object>> loadSaasInfo(Map<String, String> map) {
		return orgmgrDao.loadSaasInfo(map);
	}
	@Override
	public Map<String, Object> findSeachTenantByPid(String p_company_id) {
		// TODO Auto-generated method stub
		return orgmgrDao.findSeachTenantByPid(p_company_id);
	}
	@Override
	public String addSaasTenant(Map<String, Object> orgmap) {
		int rowcpy = orgmgrDao.addSaasTenant(orgmap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String deleteSaaSById(Map<String, Object> map) {
		int rowcpy = orgmgrDao.deleteSaaSById(map);
		orgmgrDao.delSaasVerifyFile(map);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String updSaasTenant(Map<String, Object> usermap) {
		int rowcpy = orgmgrDao.updSaasTenant(usermap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String updSaasTenantCompanyId(Map<String, Object> usermap) {
		int rowcpy = orgmgrDao.updSaasTenantCompanyId(usermap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	
	@Override
	public String selectSaasIdByCompanyId(String p_company_id) {
		String saasId = orgmgrDao.selectSaasIdByCompanyId(p_company_id);
		return saasId;
	}
	@Override
	public String addSaasVerifyFile(Map<String, Object> orgmap) {
		int rowcpy = orgmgrDao.addSaasVerifyFile(orgmap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public String updSaasVerifyFile(Map<String, Object> usermap) {
		int rowcpy = orgmgrDao.updSaasVerifyFile(usermap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public int selectSaasFileBySaasId(String saas_id) {
		// TODO Auto-generated method stub
		return orgmgrDao.selectSaasFileBySaasId(saas_id);
	}
	@Override
	public String delSaasVerifyFile(Map<String, Object> usermap) {
		int rowcpy = orgmgrDao.delSaasVerifyFile(usermap);
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	@Override
	public List<Map<String, Object>> selectOrgis(Map<String, String> map) {
		return orgmgrDao.selectOrgis(map);
	}
	@Override
	public List<Map<String, Object>> findCompanyByCode(Map<String, String> map) {
		return orgmgrDao.findCompanyByCode(map);
	}
	@Override
	public List<Map<String, Object>> getCustomers(Map<String, String> cmap) {
		return orgmgrDao.getCustomers(cmap);
	}
	@Override
	public List<Map<String, Object>>  findCompanyInfo(Map<String, String> map) {
		return orgmgrDao.findCompanyInfo(map);
		
	}
	@Override
	public List<Map<String, Object>>  findCompanyByName(Map<String, String> map) {
		return orgmgrDao.findCompanyByName(map);
		
	}
	@Override
	public Map<String, Object> findSeachTenantById(String saasId) {
		return orgmgrDao.findSeachTenantById(saasId);
	}
	@Override
	public Map<String, Object> findCompanyCode(String company_id){
		Map<String,Object> company = orgmgrDao.findUserplatId(company_id);
		return company;
		
	}
}
