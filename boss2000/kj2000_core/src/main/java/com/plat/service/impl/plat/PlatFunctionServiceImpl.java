package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatFunctionDao;
import com.plat.model.helper.TreeCheckNode;
import com.plat.model.plat.PlatFunction;
import com.plat.service.plat.PlatFunctionService;
import com.plat.util.Common;

@Service
//@Transactional
public class PlatFunctionServiceImpl implements PlatFunctionService {
	
	@Resource
	private PlatFunctionDao platFunctionDao;

	
	@Override
	public List<PlatFunction> findPlatFunction(PlatFunction pf, int[] row) {

		return (List<PlatFunction>) platFunctionDao.findPlatFunction(pf, row);

	}


	@Override
	public Integer findTotalCount(PlatFunction pf) {

		return this.platFunctionDao.findTotalCount(pf);
	}

	@Override
	@Transactional
	public int savePlatFunction(PlatFunction pf) throws Exception {

		pf.setCreateTime(new Date());
		return this.platFunctionDao.savePlatFunction(pf);

	}

	@Override
	@Transactional
	public int deletePlatFunctionByIds(String id) throws Exception {

		String[] ids = id.split(",");
		List<String> delIds = Arrays.asList(ids);
		return this.platFunctionDao.deletePlatFunctionByIds(delIds);

	}

	@Override
	@Transactional
	public int updatePlatFunction(PlatFunction pf) throws Exception {

		return this.platFunctionDao.updatePlatFunction(pf);

	}

	@Override
	public List<TreeCheckNode> findPlatFunctionByRoleId(Map<String,String> params) {
		
		List<TreeCheckNode> treeCheckNodes = null ;
		List<Map<String,Object>> platFunctions = platFunctionDao.findPlatFunctionByRoleId(params);
		if(platFunctions!=null&&platFunctions.size()>0){
			treeCheckNodes = new ArrayList<TreeCheckNode>();
			for(Map<String,Object> hm : platFunctions){
				TreeCheckNode tcn = new TreeCheckNode();
				tcn.setId(hm.get("functionId"));
				tcn.setCls(Common.CLSFILE);
				tcn.setLeaf(true);
				tcn.setText(hm.get("functionName").toString());
				// 判断是已被授权
				if (null != hm.get("roleId")) {
					tcn.setChecked(true);
				}else {
					tcn.setChecked(false);
				}
				treeCheckNodes.add(tcn);
			}
		}
		
		return treeCheckNodes;
	}

}
