package com.plat.action.api;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.plat.ReportAction;
import com.plat.common.CODE;
import com.plat.model.plat.EnterpriseBrainRequest;
import com.plat.model.plat.EnterpriseBrainResponse;
import com.plat.service.ICommandService;
import com.plat.service.IDeviceService;
import com.plat.service.IEnterpriseBrainService;
import com.plat.service.IOrgUserService;
import com.plat.service.impl.CommandServiceImpl;
import com.plat.service.impl.OrgUserServiceImpl;
import com.plat.service.impl.plat.InspectDdsScoreServiceImpl;
import com.plat.service.impl.plat.PlatUserServiceImpl;
import com.plat.service.plat.InspectDdsScoreService;
import com.plat.service.plat.PlatUserService;
import com.plat.util.AppContextAware;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;
import com.plat.util.DataUtil;
import com.plat.util.DateUtil;
import com.plat.util.JsonDateValueProcessor;
import com.plat.util.redis.RedisUtil;

@Controller
@Scope(value = "prototype")
public class EnterpriseBrainApi extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private Logger logger = Logger.getLogger(EnterpriseBrainApi.class);
	
	private static int flag = 0;
	
	public EnterpriseBrainApi() {
		super();
	}

	// 以下
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		flag++;
		logger.info("flag="+flag);
		response.setHeader("Access-Control-Allow-Origin", "*"); 
		String search_key = request.getParameter("search_key");
		long start = new Date().getTime();
		logger.info("企业大脑查询：search_key="+search_key);
		Map<String,String> paramMap = new HashMap<String,String>();
		paramMap.put("search_key", search_key);
		EnterpriseBrainRequest eb = getEnterpriseBrainService().getEbByParam(paramMap);
		if(eb==null){
			logger.error("企业大脑查询：search_key="+search_key+"，未找到实体");
			return;
		}
		
		List<EnterpriseBrainResponse> responseList = new ArrayList<EnterpriseBrainResponse>();
		
		Map<String, Object> datas = new HashMap<String, Object>();
		Map<String, Object> company = getOrgUserServiceImpl().loadOrginfo(eb.getCompany_id());
		if(company==null){
			logger.error("企业大脑查询：search_key="+search_key+"，组织不存在");
			datas.put("code", CODE._500.getCode());
			datas.put("msg", "组织不存在");
			returnJsonDataNoCount(response, datas);
			return;
		}
		try {
			logger.error("企业大脑查询：search_key="+search_key+"，机构："+company.get("company_name"));
			Map<Object, Object> obj = getRedisUtil().hmget(Common.REDIS_EB_KEY_NAME+search_key+"_"+eb.getEbq_id());
			logger.info("time="+(new Date().getTime()-start)+",obj="+obj);
			boolean isRedisExist = (obj==null|| obj.isEmpty());
			logger.error("企业大脑查询：search_key="+search_key+"，机构："+company.get("company_name")+",redis "+!isRedisExist);
			if(isRedisExist){
				logger.info("100：复检情况分布");//100：检测数-人群分布情况
				EnterpriseBrainResponse ebr1 = getInspectCntWithPopulationDate(eb);
				responseList.add(ebr1);
				logger.info("200：健康风险三级分布");
				EnterpriseBrainResponse ebr2 = getScoreWithPopulationDate(eb);
				responseList.add(ebr2);
				logger.info("210：男性健康风险三级分布");
				EnterpriseBrainResponse ebr3 = getScoreWithManDate(eb);
				responseList.add(ebr3);
				logger.info("220：女性健康风险三级分布");
				EnterpriseBrainResponse ebr4 = getScoreWithWomanDate(eb);
				responseList.add(ebr4);
				logger.info("300：各年龄段分数分布情况");
				EnterpriseBrainResponse ebr5 = getScoreWithAgeDate(eb);
				responseList.add(ebr5);
				logger.info("310：男性各年龄段分数分布情况");
				EnterpriseBrainResponse ebr6 = getScoreWithManAgeDate(eb);
				responseList.add(ebr6);
				logger.info("320：女性各年龄段分数分布情况");
				EnterpriseBrainResponse ebr7 = getScoreWithWomanAgeDate(eb);
				responseList.add(ebr7);
				logger.info("400:各大系统亚健康分布");
				EnterpriseBrainResponse ebr8 = getInspectCntWithMetricDate(eb);
				responseList.add(ebr8);
				logger.info("510:男性得分最差的5项指标");
				EnterpriseBrainResponse ebr9 = getTargetWithManDate(eb);
				responseList.add(ebr9);
				logger.info("520:女性得分最差的5项指标");
				EnterpriseBrainResponse ebr10 = getTargetWithWomanDate(eb);
				responseList.add(ebr10);
				logger.info("600:重点关注人群数量");
				EnterpriseBrainResponse ebr11 = getPopulationWithAgeDate(eb);
				responseList.add(ebr11);
				Map<String,Object> data = new HashMap<String,Object>();
				data.put("companyName", company.get("company_name"));
				data.put("granularityScope",eb.getGranularity_scope());
				data.put("startTime",eb.getStart_time() );
				data.put("endTime",eb.getEnd_time() );
				data.put("list", responseList);
				datas.put("data", data);
				getRedisUtil().hmset(Common.REDIS_EB_KEY_NAME+search_key+"_"+eb.getEbq_id(), data, 7*24*60*60);
			}else{
				datas.put("data", obj);
			}
			datas.put("code", CODE._200.getCode());
			datas.put("msg", CODE._200.getMsg());
			returnJsonDataNoCount(response, datas);
		} catch (Exception e) {
			logger.error(e);
			datas.put("code", CODE._500.getCode());
			datas.put("msg", CODE._500.getMsg());
			returnJsonDataNoCount(response, datas);
		}
		logger.error("企业大脑查询：search_key="+search_key+"，机构："+company.get("company_name")+",耗时："+(new Date().getTime()-start));
		return;
	}
	/**
	 * 检测数-人群分布情况
	 * @param searchMap
	 * @param fSearchMap
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getInspectCntWithPopulationDate(EnterpriseBrainRequest eb) {
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(100,"复检情况分布");
		try {
			//处理数据
			Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
			//前一个周期
			Map<String, Object> fSearchMap = getPreviousPeriodMap(eb, searchMap);
			
			//处理数据 6次以上
			Map<String,Object> sixResult = getInspectCntResult(searchMap, 1);
			//前一个周期
			Map<String,Object> fSixResult = initInspectCntResult(fSearchMap, 1);
			//处理数据 3-5次
			Map<String,Object> threeResult = getInspectCntResult(searchMap, 2);
			Map<String,Object> fThreeResult = initInspectCntResult(fSearchMap, 2);
			//处理数据 2次及以下
			Map<String,Object> oneResult = getInspectCntResult(searchMap,3);
			Map<String,Object> fOneResult = initInspectCntResult(fSearchMap, 3);
			
			int sixTotalCnt = Integer.valueOf(sixResult.get("totalCnt").toString());
			int threeTotalCnt = Integer.valueOf(threeResult.get("totalCnt").toString());
			int oneTotalCnt = Integer.valueOf(oneResult.get("totalCnt").toString());
			int totalCnt = sixTotalCnt+threeTotalCnt+oneTotalCnt;
			//处理占比
			dealLinkRatio(sixResult, sixTotalCnt, totalCnt);
			dealLinkRatio(threeResult, threeTotalCnt, totalCnt);
			dealLinkRatio(oneResult, oneTotalCnt, totalCnt);
			//处理环比
			int fSixTotalCnt = Integer.valueOf(fSixResult.get("totalCnt").toString());
			int fThreeTotalCnt =Integer.valueOf(fThreeResult.get("totalCnt").toString());
			int fOneTotalCnt = Integer.valueOf(fOneResult.get("totalCnt").toString());
			dealChainRatio(sixResult, sixTotalCnt, fSixTotalCnt);
			dealChainRatio(threeResult, threeTotalCnt, fThreeTotalCnt);
			dealChainRatio(oneResult, oneTotalCnt, fOneTotalCnt);
			
			ebr.putData(sixResult);
			ebr.putData(threeResult);
			ebr.putData(oneResult);
		} catch (Exception e) {
			logger.info(e);
		}
		return ebr;
	}
	
	
	
	private Map<String,Object> getInspectCntResult(Map<String,Object> searchMap,int columnType){
		Map<String, Object> result = initInspectCntResult(searchMap,columnType);
		String inspectCntName = getInspectCntName(columnType);
		putOne(result,"inspectCntName",inspectCntName);
		return result;
	}

	private Map<String, Object> initInspectCntResult(
			Map<String, Object> searchMap, int columnType) {
		dealColumnType(searchMap, columnType);
		Map<String,Object> result = getEnterpriseBrainService().getInspectCntWithPopulationDate(searchMap);
		if(result!=null && result.size()>0){
			return result;
		}
		if(result==null){
			result=new HashMap<String,Object>();
		}
		putOne(result,"totalCnt",0);
		putOne(result,"manCnt",0);
		putOne(result,"womanCnt",0);
		return result;
	}
	private void dealColumnType(Map<String, Object> searchMap, int columnType){
		searchMap.put("columnType", columnType);
		if(columnType==1){//>6
			searchMap.put("inspectCntMin", 6);
		}else if(columnType==2){
			searchMap.put("inspectCntMin", 3);
			searchMap.put("inspectCntMax", 5);
		}else{
			searchMap.put("inspectCntMax", 2);
		}
	}

	private String getInspectCntName(Integer columnType) {
		String inspectCntName = "";
		if(columnType==2){
			inspectCntName ="3到5次";
		}else if(columnType==1){
			inspectCntName = "6次及以上";
		}else{
			inspectCntName = "2次及以下";
		}
		return inspectCntName;
	}
	
	private Map<String, Object> initScoreResultMap(Map<String, Object> map,String scoreName,String healthStatus) {
		if(map==null || map.size()==0){
			map=new HashMap<String,Object>();
			putOne(map,"totalCnt",0);
		}
		putOne(map,"scoreName",scoreName);
		putOne(map,"healthStatus",healthStatus);
		return map;
	}


	
	private void putOne(Map<String, Object> result, String key,Object value) {
		result.put(key, value);
	}

	private void dealLinkRatio(Map<String, Object> result, int cnt, int totalCnt) {
		String percent = DataUtil.getPercent(cnt, totalCnt, 0);
		putOne(result,"linkRatio", percent+"%");
	}
	private void dealChainRatio(Map<String, Object> result, int cnt, int fCnt) {
		String percent = DataUtil.getPercent(cnt-fCnt, fCnt, 0);
		putOne(result,"chainRatio", percent+"%");
	}
	/**
	 * 分数-人群分布情况
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getScoreWithPopulationDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		//前一个周期
		Map<String, Object> fSearchMap = getPreviousPeriodMap(eb, searchMap);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(200,"健康风险三级分布");
		getScoreDate(ebr, searchMap,fSearchMap);
		return ebr;
	}
	private EnterpriseBrainResponse getScoreWithManDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		//前一个周期
		Map<String, Object> fSearchMap = getPreviousPeriodMap(eb, searchMap);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(210,"男性健康风险三级分布");
		searchMap.put("sex", 1);
		fSearchMap.put("sex", 1);
		getScoreDate(ebr, searchMap,fSearchMap);
		return ebr;
	}
	
	private EnterpriseBrainResponse getScoreWithWomanDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		//前一个周期
		Map<String, Object> fSearchMap = getPreviousPeriodMap(eb, searchMap);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(220,"女性健康风险三级分布");
		searchMap.put("sex", 0);
		fSearchMap.put("sex", 0);
		getScoreDate(ebr, searchMap,fSearchMap);
		return ebr;
	}
	

	private void getScoreDate(EnterpriseBrainResponse ebr, Map<String, Object> searchMap,Map<String, Object> fSearchMap) {
		List<Map<String,Object>> result = getEnterpriseBrainService().getScoreWithPopulationDate(searchMap);		
		//分数段 1:>=90  2: 85~90 3:<85
		Map<String,Object> map1=initScoreResultMap(null, "90分以上","良好");
		Map<String,Object> map2=initScoreResultMap(null, "85到89分","轻度亚健康");
		Map<String,Object> map3=initScoreResultMap(null, "85分以下","明显亚健康");
		
		if(result!=null && result.size()>0){
			for(Map<String,Object> map :result){
				int score_type = Integer.valueOf( map.get("score_type").toString());
				switch(score_type){
					case 1:
						map1.putAll(map);
						break;
					case 2:
						map2.putAll(map);
						break;
					default:
						map3.putAll(map);
				}
			}
		}
		int totalCnt1 = Integer.valueOf( map1.get("totalCnt").toString());
		int totalCnt2 = Integer.valueOf( map2.get("totalCnt").toString());
		int totalCnt3 = Integer.valueOf( map3.get("totalCnt").toString());
		int totalCnt = totalCnt1+totalCnt2+totalCnt3;
		//处理占比
		dealLinkRatio(map1, totalCnt1, totalCnt);
		dealLinkRatio(map2, totalCnt2, totalCnt);
		dealLinkRatio(map3, totalCnt3, totalCnt);
		List<Map<String,Object>> fresult = getEnterpriseBrainService().getScoreWithPopulationDate(fSearchMap);
		Map<String,Object> fmap1=initScoreResultMap(null, "90分以上","良好");
		Map<String,Object> fmap2=initScoreResultMap(null, "85到89分","轻度亚健康");
		Map<String,Object> fmap3=initScoreResultMap(null, "85分以下","明显亚健康");
		if(fresult!=null && fresult.size()>0){
			for(Map<String,Object> map :fresult){
				int score_type = Integer.valueOf( map.get("score_type").toString());
				switch(score_type){
					case 1:
						fmap1.putAll(map);
						break;
					case 2:
						fmap2.putAll(map);
						break;
					default:
						fmap3.putAll(map);
				}
			}
		}
		int ftotalCnt1 = Integer.valueOf( fmap1.get("totalCnt").toString());
		int ftotalCnt2 =Integer.valueOf( fmap2.get("totalCnt").toString());
		int ftotalCnt3 = Integer.valueOf( fmap3.get("totalCnt").toString());
		//处理环比
		dealChainRatio(map1, totalCnt1, ftotalCnt1);
		dealChainRatio(map2, totalCnt2, ftotalCnt2);
		dealChainRatio(map3, totalCnt3, ftotalCnt3);
		ebr.putData(map1);
		ebr.putData(map2);
		ebr.putData(map3);
	}
	

	/**
	 * 600:重点关注人群数量
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getPopulationWithAgeDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(600,"各年龄段亚健康人群数量");
		getFocusPopulationDate(ebr, searchMap);
		return ebr;
	}
	private void getFocusPopulationDate(EnterpriseBrainResponse ebr, Map<String, Object> searchMap) {
		List<Map<String,Object>> result = getEnterpriseBrainService().getFocusPopulationDate(searchMap);	
		if(result==null || result.size()==0){
			return;
		}
		//年龄段 2:<29  3:30~39 4:40<49 5:50~59 6:>60
		
		Map<String,Object> map2=initFocusPopulationResultMap(2,"29及以下");
		Map<String,Object> map3=initFocusPopulationResultMap(3,"30~39");
		Map<String,Object> map4=initFocusPopulationResultMap(4,"40~49");
		Map<String,Object> map5=initFocusPopulationResultMap(5,"50~59");
		Map<String,Object> map6=initFocusPopulationResultMap(6,"60及以上");
		
		
		for(Map<String,Object> map :result){
			int age_type = Integer.valueOf(map.get("age_type").toString());//年龄段 2:<29  3:30~39 4:40<49 5:50~59 6:>60
			switch(age_type){
				case 2:
					map2.putAll(map);
					break;
				case 3:
					map3.putAll(map);
					break;
				case 4:
					map4.putAll(map);
					break;
				case 5:
					map5.putAll(map);
					break;
				default:
					map6.putAll(map);
			}
		}
		ebr.putData(map2);
		ebr.putData(map3);
		ebr.putData(map4);
		ebr.putData(map5);
		ebr.putData(map6);
	}
	
	private Map<String, Object> initFocusPopulationResultMap(Integer age_type,String age_name) {
		Map<String, Object> map=new HashMap<String,Object>();
		putOne(map,"totalCnt",0);
		putOne(map,"manCnt",0);
		putOne(map,"womanCnt",0);
		putOne(map,"manLinkRatio",0);
		putOne(map,"womanLinkRatio",0);
		putOne(map,"age_type",age_type);
		putOne(map,"age_name",age_name);
		return map;
	}

	/**
	 * 年龄-分数分布情况
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getScoreWithAgeDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(300,"年龄段分数分布情况");
		getAgeDate(ebr, searchMap);
		return ebr;
	}
	
	/**
	 * 年龄-男性分数分布情况
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getScoreWithManAgeDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(310,"男性各年龄段分数分布情况");
		searchMap.put("sex", 1);
		getAgeDate(ebr, searchMap);
		return ebr;
	}
	/**
	 * 年龄-女性分数分布情况
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getScoreWithWomanAgeDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(320,"女性各年龄段分数分布情况");
		searchMap.put("sex", 0);
		getAgeDate(ebr, searchMap);
		return ebr;
	}
	private void getAgeDate(EnterpriseBrainResponse ebr, Map<String, Object> searchMap) {
		List<Map<String,Object>> result = getEnterpriseBrainService().getScoreWithAgeDate(searchMap);	
		if(result==null || result.size()==0){
			return;
		}
		
		//年龄段 2:<29  3:30~39 4:40<49 5:50~59 6:>60
		
		Map<String, Object> map2 = initAgeResultMap(ebr,2, "29及以下");
		Map<String, Object> map3 = initAgeResultMap(ebr,3, "30~39");
		Map<String, Object> map4 = initAgeResultMap(ebr,4, "40~49");
		Map<String, Object> map5 = initAgeResultMap(ebr,5, "50~59");
		Map<String, Object> map6 = initAgeResultMap(ebr,6, "60及以上");

		for (Map<String, Object> map : result) {
			int age_type = Integer.valueOf(map.get("age_type").toString());
			switch (age_type) {
			case 2:
				map2.putAll(map);
				break;
			case 3:
				map3.putAll(map);
				break;
			case 4:
				map4.putAll(map);
				break;
			case 5:
				map5.putAll(map);
				break;
			default:
				map6.putAll(map);
			}
		}
	}
	
	/**
	 * 最差5项指标
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getTargetWithManDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		searchMap.put("sex", 1);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(510,"男性得分最差5项指标");
		getTargetDate(ebr, searchMap);
		return ebr;
	}
	/**
	 * 最差5项指标
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getTargetWithWomanDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		searchMap.put("sex", 0);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(520,"女性得分最差5项指标");
		getTargetDate(ebr, searchMap);
		return ebr;
	}
	
	private void getTargetDate(EnterpriseBrainResponse ebr, Map<String, Object> searchMap) {
		List<Map<String,Object>> result = getEnterpriseBrainService().getTargetDate(searchMap);
		if(result!=null && result.size()>0){
			for(Map<String,Object> map:result){
				String metric_id =  map.get("metric_id").toString();
				//获取指标信息
				Map<String,Object> targetGuide = getEnterpriseBrainService().getInspectGuide(map);
				if(targetGuide==null){
					continue;
				}
				map.put("content", targetGuide.get("guide_content"));
				map.put("improvement", targetGuide.get("improvement_program"));
			}
		}
		ebr.getData().addAll(result);
	}
	
	
	
	
	/**
	 * 各大系统亚健康分布
	 * @param EnterpriseBrainRequest eb
	 * @return EnterpriseBrainResponse
	 */
	private EnterpriseBrainResponse getInspectCntWithMetricDate(EnterpriseBrainRequest eb) {
		//处理数据
		Map<String,Object> searchMap = ConvertUtil.transBean2Map(eb);
		EnterpriseBrainResponse ebr = new EnterpriseBrainResponse(400,"各大系统亚健康分布");
		getMetricDate(ebr, searchMap);
		return ebr;
	}
	private void getMetricDate(EnterpriseBrainResponse ebr, Map<String, Object> searchMap) {
		List<Map<String,Object>> result = getEnterpriseBrainService().getInspectCntWithMetricDate(searchMap);	
		if(result==null || result.size()==0){
			return;
		}
		ebr.getData().addAll(result);
	}
	
	
	
	
	private Map<String, Object>  initAgeResultMap(EnterpriseBrainResponse ebr,int age_type,String age_name) {
		Map<String, Object> map = new HashMap<String,Object>();
		putOne(map,"totalCnt",0);
		putOne(map,"goodCnt",0);
		putOne(map,"mildCnt",0);
		putOne(map,"moderateCnt",0);
		putOne(map,"age_type",age_type);
		putOne(map,"age_name",age_name);
		ebr.putData(map);
		return map;
	}
	
	
	
	private Map<String, Object> getPreviousPeriodMap(EnterpriseBrainRequest eb,
			Map<String, Object> searchMap) {
		Map<String,Object> fSearchMap = new HashMap<String,Object>();
		int differValue = getDifferValue(eb);
		String fStartTime = DateUtil.dateDiff(eb.getStart_time(), Calendar.MONTH,differValue, DateUtil.DATE_FORMAT_2);
		String fEndTime = DateUtil.dateDiff(eb.getEnd_time(), Calendar.MONTH,differValue, DateUtil.DATE_FORMAT_2);
		fSearchMap.putAll(searchMap);
		fSearchMap.put("start_time", fStartTime);
		fSearchMap.put("end_time", fEndTime);
		return fSearchMap;
	}

	private int getDifferValue(EnterpriseBrainRequest eb) {
		Integer gs = eb.getGranularity_scope();
		int differValue = -1;
		if(gs==3){//季度
			differValue = -3;
		}else if(gs==4){//年度
			differValue = -12;
		}
		return differValue;
	}
	
	

	/**
	 * 返回值方法
	 * @param response
	 * @param datas
	 */
	public void returnJsonDataNoCount(HttpServletResponse response, Map<String, Object> datas) {
		try {
			JsonConfig jsonConfig = new JsonConfig();
			jsonConfig.registerJsonValueProcessor(Timestamp.class, new JsonDateValueProcessor());
			String jsonStr = JSONObject.fromObject(datas, jsonConfig).toString();
			response.setContentType("application/json;charset=utf-8");
			response.setHeader("Access-Control-Allow-Origin", "*");
			response.getWriter().write(jsonStr);
		} catch (Exception e) {
			logger.error("返回值方法出错！");
		}
	}

	/**
	 * 判断string组成是否为数字
	 * 
	 * @param str
	 * @return
	 */
	private boolean isNumber(String str) {
		try {
			Integer.parseInt(str);
			return true;
		} catch (NumberFormatException e) {
			logger.error("异常：\"" + str + "\"不是数字/整数...");
			return false;
		}
	}
	
	private RedisUtil getRedisUtil() {
		RedisUtil ps = (RedisUtil) AppContextAware.getBean("redisUtil");
		return ps;
	}
	
	private IEnterpriseBrainService getEnterpriseBrainService() {
		IEnterpriseBrainService ps = (IEnterpriseBrainService) AppContextAware.getBean("enterpriseBrainServiceImpl");
		return ps;
	}
	
	private IDeviceService getDeviceService() {
		IDeviceService ps = (IDeviceService) AppContextAware.getBean("deviceServiceImpl");
		return ps;
	}
	
	private IOrgUserService getOrgUserServiceImpl() {
		IOrgUserService ps = (OrgUserServiceImpl) AppContextAware.getBean("orgUserServiceImpl");
		return ps;
	}
	
	private PlatUserService getPlatUserServiceImpl() {
		PlatUserService ps = (PlatUserServiceImpl) AppContextAware.getBean("platUserServiceImpl");
		return ps;
	}
	private ICommandService getCommandServiceImpl() {
		ICommandService ps = (CommandServiceImpl) AppContextAware.getBean("commandServiceImpl");
		return ps;
	}
	
	private ReportAction getReportAction() {
		ReportAction ps = (ReportAction) AppContextAware.getBean("reportAction");
		return ps;
	}
	private InspectDdsScoreService getInspectDdsScoreService() {
		InspectDdsScoreService ps = (InspectDdsScoreServiceImpl) AppContextAware.getBean("inspectDdsScoreServiceImpl");
		return ps;
	}
}
