package com.kangjia.modules.service.erp.erpSupplier.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.constant.RedisConstant;
import com.kangjia.common.util.DateUtils;
import com.kangjia.common.util.HttpUtils;
import com.kangjia.common.util.RedisUtil;
import com.kangjia.modules.service.erp.erpSupplier.entity.zbgj.ZBField;
import com.kangjia.modules.service.erp.erpSupplier.entity.zbgj.ZBGroup;
import com.kangjia.modules.service.erp.erpSupplier.entity.zbgj.ZBMessage;
import com.kangjia.modules.service.erp.erpSupplier.entity.zbgj.ZBOption;
import com.kangjia.modules.service.erp.erpSupplier.entity.zbgj.ZBReponse;
import com.kangjia.modules.service.erp.erpSupplier.service.ISupplierService;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;
import com.kangjia.modules.service.market.marketCustomer.service.IMarketCustomerInfoService;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 智邦国际对接
 * @Author: nz
 * @Date:   2021-06-25
 * @Version: V1.0
 */
@Service
@Slf4j
public class ZbgjSupplierServiceImpl  implements ISupplierService {
	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	private IMarketCustomerInfoService marketCustomerInfoService;

	private static final String erpUsername="system";
	private static final String erpPassword="666666";
	private static final String loginUrl="http://39.105.193.238:81/SYSA/mobilephone/login.asp";
	private static final String logOutUrl="http://39.105.193.238:81/SYSA/mobilephone/logout.asp";
	private static final String getCustomerId="http://39.105.193.238:81/SYSA/mobilephone/salesmanage/custom/add.asp?intsort=1";
	private static final String getAreaList = "http://39.105.193.238:81/SYSA/mobilephone/systemmanage/area_list.asp?stype=radio";
	private static final String getEnum="http://39.105.193.238:81/SYSA/mobilephone/source.asp?enumid=11";
	private static final String saveCustomer = "http://39.105.193.238:81/SYSA/mobilephone/salesmanage/custom/add.asp?intsort=1";
	
	
	// 登出
	@Override
	public void logOutUser() {
		log.info("登出ERP系统" + DateUtils.now());
		String sessionCode = login();
		String json = "{session:\"" + sessionCode + "\"}"; // 本接口只需附加上会话凭证即可，没有额外参数。
		try {
			post2Erp(json,logOutUrl,"登出");
			redisUtil.del(RedisConstant.REDIS_ERP_SESSION_KEY_NAME);
		} catch (Exception e) {
			log.error("登出重置session失败", e);
		}
	}
	/**
	 * 登陆 并获取session
	 *优先从redis中获取，其次http请求获取
	 */
	@Override
	public String login() {
		log.info("登录获取session：" + DateUtils.now());
		Object objInRedis = null;
		try {
			objInRedis = redisUtil.get(RedisConstant.REDIS_ERP_SESSION_KEY_NAME);
		} catch (Exception e) {
			log.error("Redis中获取sessionCode失败：",e);
		}
		if(objInRedis==null){
			String sessionCode = getSessionCodeByHttp();
			if(sessionCode!=null) {
				try {
					redisUtil.set(RedisConstant.REDIS_ERP_SESSION_KEY_NAME, sessionCode,24*60*60);
				} catch (Exception e) {
					log.error("Redis中存放sessionCode失败：",e);
				}
			}
			return sessionCode;
		}else{
			return objInRedis.toString();
		}
	}	
	//登陆并解析sessioncode 
	private String getSessionCodeByHttp() {
		String sessionCode = null;
		String params = getLoginRequestParams(erpUsername, erpPassword);
		ZBReponse response = post2Erp( params,loginUrl,"登入");
		sessionCode = response.getHeader().getSession();
		log.info("sessionCode={}",sessionCode);
		return sessionCode;
	}
	/**
	 *       链接ERP系统 ，解析返回值
	 * @param params
	 * @param postUrl
	 * @param interfaceName
	 * @return
	 */
	public ZBReponse post2Erp(String params,String postUrl,String interfaceName) {
		ZBReponse response = null;
		log.info("请求ERP,接口：{}",interfaceName);
		String result = HttpUtils.postWithZSML(params, postUrl);
		log.info("请求ERP,接口：{}，返回值：{}",interfaceName,result);
		if(StringUtils.isNotBlank(result)) {
			try {
				response = JSON.parseObject(result,ZBReponse.class);
				if(response==null || response.getHeader()==null) {
					log.error("解析ERP返回信息格式失败：null");
					return null;
				}
				if(response.getHeader().getStatus()!=0) {
					log.error("链接ERP，HTTP请求失败：status={},message={}",response.getHeader().getStatus(),response.getHeader().getMessage());
					return null;
				}
			} catch (Exception e) {
				log.error("解析登陆信息失败：",e);
			}
		}else {
			log.error("链接ERP失败，无返回值");
		}
		return response;
	}
	/**
	  *      生成登陆请求参数
	 * @param userName
	 * @param password
	 * @return
	 */
	private String getLoginRequestParams(String userName, String password) {
		String json = "{session:\"******\", datas:[";
		json += " {id:\"user\", val:\"txt:" + userName + "\"},"; // 用户名
		json += " {id:\"password\", val:\"txt:" + password + "\"},"; // 密码
		json += " {id:\"serialnum\", val:\"\"},"; //
		json += " {id:\"rndcode\", val:\"\"}"; // 随机验证码
		json += "]}";
		return json;
	}
	/**
	 * 分配新客户ID
	 */
	@Override
	public Map<String,String> getCustomerId() {
		String sessionCode = login();
		String params = "{session:\""+sessionCode+"\", datas:[";
		params += " {id:\"add\", val:\"\"},"; // 修改模式
		params += " {id:\"intsort\", val:\"1\"},"; // 客户类型
		params += " {id:\"datatype\", val:\"\"}"; //
		params += "]}";
		ZBReponse response = post2Erp( params,getCustomerId,"分配新客户ID");
		if(response==null||response.getBody()==null || response.getBody().getBill()==null|| response.getBody().getBill().getGroups()==null|| response.getBody().getBill().getGroups()==null || response.getBody().getBill().getGroups().size()==0 ) {
			return null;
		}
		Map<String,String> returnMap = new HashMap<String,String>();
		String khid=null;
		String ord = response.getBody().getBill().getValue();
		returnMap.put("ord", ord);//数据唯一标识
		
		List<ZBGroup> groups = response.getBody().getBill().getGroups();
		for(ZBGroup group:groups) {
			if("custom_Info".equals(group.getId())) {//基本信息
				List<ZBField> fields = group.getFields();
				if(fields==null || fields.size()==0) {
					continue;
				}
				for(ZBField field:fields) {
					if(field==null) {
						continue;
					}
					if("khid".equals(field.getId())) {
						khid = field.getValue();
						returnMap.put("khid", khid);
						break;
					}
				}
			}
		}
		return returnMap;      
	}
	/**
	 * 获取客户区域集合
	 */
	@Override
	public String getCustomerAreaList() {
		String sessionCode = login();
		String json = "{session:\"" + sessionCode + "\", datas:[";
		json += " {id:\"stype\", val:\"\"}"; //
		json += "]}";
		ZBReponse response = post2Erp(json, getAreaList, "获取客户区域集合");
		return response.toString();    
	}
	/**
	 * 获取客户行业集合
	 */
	@Override
	public Result<Object> getCustomerHyList() {
		Object objInRedis = null;
		List<ZBOption> source = null;
		try {
//			redisUtil.del(RedisConstant.REDIS_ERP_HY_KEY_NAME);
			objInRedis = redisUtil.get(RedisConstant.REDIS_ERP_HY_KEY_NAME);
		} catch (Exception e) {
			log.error("Redis中获取ZBSource失败：",e);
		}
		if(objInRedis==null){
			String sessionCode = login();
			source = getErpEnumList(sessionCode,11);
			if(source!=null) {
				try {
					redisUtil.set(RedisConstant.REDIS_ERP_HY_KEY_NAME, JSON.toJSON(source),24*60*60*7);
				} catch (Exception e) {
					log.error("Redis中存放ZBSource失败：",e);
				}
			}
		}else{
			source = JSONObject.parseArray(objInRedis.toString(),ZBOption.class);
		}
		return Result.ok(source);
		
	}
	//从ERP中获取客户行业信息
	private List<ZBOption> getErpEnumList(String sessionCode,int enumId) {
		String json = "{session:\"" + sessionCode + "\", datas:[";
		json += " {id:\"cls\", val:\"enums\"},"; // 数据源类型
		json += " {id:\"enumid\", val:\""+enumId+"\"}"; // 枚举类型编号
		json += "]}";
		ZBReponse response = post2Erp(json, getEnum, "获取ERP枚举集合");
		if(response==null||response.getBody()==null || response.getBody().getSource()==null) {
			return null;
		}
		List<ZBOption> source = response.getBody().getSource().getOptions();
		return source;
	}
	
	/**
	 * 获取客户来源
	 */
	@Override
	public Result<Object> getCustomerLyList() {
		Object objInRedis = null;
		List<ZBOption> source = null;
		try {
//			redisUtil.del(RedisConstant.REDIS_ERP_HY_KEY_NAME);
			objInRedis = redisUtil.get(RedisConstant.REDIS_ERP_LY_KEY_NAME);
		} catch (Exception e) {
			log.error("Redis中获取ZBSource失败：",e);
		}
		if(objInRedis==null){
			String sessionCode = login();
			source = getErpEnumList(sessionCode,13);
			if(source!=null) {
				try {
					redisUtil.set(RedisConstant.REDIS_ERP_LY_KEY_NAME, JSON.toJSON(source),24*60*60*7);
				} catch (Exception e) {
					log.error("Redis中存放ZBSource失败：",e);
				}
			}
		}else{
			source = JSONObject.parseArray(objInRedis.toString(),ZBOption.class);
		}
		return Result.ok(source);
		
	}
	/**
	 * 单位客户添加
	 */
	@Override
	public String saveCustomer(MarketCustomerInfo mci) {
		String text = null;
		try {
			String session = login();
			String params = getSaveCustomerParams(mci, session);
			ZBReponse response = post2Erp(params, saveCustomer, "单位客户添加");
			if(response==null||response.getBody()==null||response.getBody().getMessage()==null) {
				log.error("ERP单位客户添加，失败：返回值格式不正确");
				return null;
			}
			ZBMessage msg = response.getBody().getMessage();
			text = msg.getText().replace("\\n", "");
			log.info("ERP，保存客户信息："+text);
			if(text==null) {
				text = "";
			}
			mci.setOperateResult(text.contains("保存成功")?1:0);
			mci.setOperateDesc(text);
			mci.setUpdateDate(new Date());
			marketCustomerInfoService.updateById(mci);
		} catch (Exception e) {
			log.error("ERP单位客户添加，失败：",e);
		}
		return text;
		
	}
	private String getSaveCustomerParams(MarketCustomerInfo mci, String session) {
		String json = "{session:\""+session+"\",cmdkey:\"__sys_dosave\", datas:[";
        json += " {id:\"ord\", val:\""+mci.getOrd()+"\"},";		//数据唯一标识
        json += " {id:\"name\", val:\""+mci.getName()+"\"},";		//客户名称
        if(mci.getPym()!=null) {
        	 json += " {id:\"pym\", val:\""+mci.getPym()+"\"},";		//拼 音 码  	
        }
       
        json += " {id:\"khid\", val:\""+mci.getKhid()+"\"},";		//客户编号
        json += " {id:\"sort1\", val:\"3,7\"},";		//客户分类  潜在客户
        json += " {id:\"ly\", val:\""+mci.getLy()+"\"},";		//客户来源
        json += " {id:\"jf2\", val:\"0\"},";		//是否积分
        if(mci.getAreaId()!=null) {
        	json += " {id:\"area\", val:\""+mci.getAreaId()+"\"},";		//客户区域
        }
        if(mci.getTradeId()!=null) {
        	json += " {id:\"trade\", val:\""+mci.getTradeId()+"\"},";		//客户行业
        }
       
        //json += " {id:\"jz\", val:\"175\"},";		//价值评估
        json += " {id:\"credit\", val:\"\"},";		//信用等级
        json += " {id:\"hk_xz\", val:\"\"},";		//到款限制
        json += " {id:\"address\", val:\""+mci.getAddress()+"\"},";		//客户地址
        json += " {id:\"lng\", val:\"0\"},";		//
        json += " {id:\"lat\", val:\"0\"},";		//
        json += " {id:\"faren\", val:\"\"},";		//法人代表
        json += " {id:\"date1\", val:\""+DateUtils.date2Str(mci.getCreateDate(), DateUtils.datetimeFormat)+"\"},";		//添加时间
        json += " {id:\"zdy1\", val:\"\"},";		//家人成员
        json += " {id:\"zdy5\", val:\"\"},";		//类型
        json += " {id:\"person_name\", val:\""+mci.getPersonName()+"\"},";		//联系人姓名

        if(mci.getSex()==1) {
        	 json += " {id:\"sex\", val:\"男\"},";		// 性  别 
        }else  if(mci.getSex()==2){
        	 json += " {id:\"sex\", val:\"女\"},";		// 性  别 
        }
        if(mci.getJob()!=null) {
        	json += " {id:\"job\", val:\""+mci.getJob()+"\"},";		// 职  务 
        }
        if(mci.getMobile()!=null) {
        	json += " {id:\"phone\", val:\""+mci.getMobile()+"\"},";		//办公电话
        	json += " {id:\"mobile\", val:\""+mci.getMobile()+"\"},";		// 手  机 
        }
        if(mci.getEmail()!=null) {
        	json += " {id:\"email\", val:\""+mci.getEmail()+"\"},";		//电子邮件
        }
        json += " {id:\"c2\", val:\"\"},";		//合作现状
        if(mci.getIntro()!=null) {
        	json += " {id:\"intro\", val:\""+mci.getIntro()+"\"},";		// 备  注 
        }
        json += " {id:\"bank_1\", val:\"\"}";		//开户银行1

        json += "]}";
        return json;
	}
	
	
	 
	 public static void main(String[] args) {
		 ZbgjSupplierServiceImpl impl = new ZbgjSupplierServiceImpl();
//		 String customerId =  impl.getCustomerId(sessionCode);
//		 String areaList = impl.getCustomerAreaList(sessionCode);
		 impl.getCustomerLyList();
		 
		 
		 
		 
	}
	
	

}
