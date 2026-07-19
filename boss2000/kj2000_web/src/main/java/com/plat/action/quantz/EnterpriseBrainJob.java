package com.plat.action.quantz;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.plat.model.plat.EnterpriseBrainRequest;
import com.plat.service.IEnterpriseBrainService;
import com.plat.service.IOrgUserService;
import com.plat.util.DataUtil;
import com.plat.util.DateUtil;


public class EnterpriseBrainJob {

    Logger logger = Logger.getLogger(EnterpriseBrainJob.class);
    @Autowired
    private IOrgUserService orgUserService;
    @Autowired
    private IEnterpriseBrainService enterpriseBrainService;
	
	public void insertEnterpriseBrainConfig() {
		logger.info("*****生成企业大脑配置开始*****");
		//查询所有开启的机构
		Map<String,String> searchMap = new HashMap<String,String>();
		searchMap.put("is_customer_statis", "1");
		searchMap.put("is_auto_create_cc", "1");
		List<Map<String,Object>> companyList = orgUserService.findCompanyInfo(searchMap);
		
		if(companyList==null || companyList.size()==0){
			logger.info("****生成企业大脑配置结束,0*****");
			return;
		}
		int size = companyList.size();
		logger.info("****开启企业大脑的企业size="+size+"*****");
		//这个月初
		String startTime = DateUtil.getCurrentMonth();
		//这个年度初
		String yearStartTime = DateUtil.getCurrentYear();
		List<EnterpriseBrainRequest> ebList = new ArrayList<EnterpriseBrainRequest>();
		
		//按机构查询数据配置
		for(Map<String,Object> map : companyList){
			dealEb(startTime,startTime, ebList, map,2);
			dealEb(DateUtil.getCurrentQuarterStartMonth(),DateUtil.getCurrentQuarterEndMonth(), ebList, map,3);
			dealEb(yearStartTime+"-01",yearStartTime+"-12", ebList, map,4);
		}
		int flag = ebList.size();
		logger.info("****预计"+flag+"条*****");
		if(ebList.size()>0){
			flag = enterpriseBrainService.insertEnterpriseBrainRequest(ebList);
		}
		logger.info("****生成企业大脑配置,"+flag+"条，结束*****");
	}




	private void dealEb(String startTime,String endTime, List<EnterpriseBrainRequest> ebList,
			Map<String, Object> map,int granularityScope) {
		String company_id = map.get("company_id").toString();
		Map<String,String> map1 = new HashMap<String,String>();
		map1.put("company_id", company_id);
		map1.put("start_time", startTime);
		map1.put("granularity_scope", granularityScope+"");
		EnterpriseBrainRequest ebInDb = enterpriseBrainService.getEbByParam(map1);
		if(ebInDb==null){
			String search_key = DataUtil.getRandomChar();
			EnterpriseBrainRequest eb = new EnterpriseBrainRequest(granularityScope,company_id,map.get("hierarchy").toString(),
					map.get("hierarchy").toString(),startTime,endTime,null,"1",null,new Date(),search_key);
			ebList.add(eb);
		}
	}
}
