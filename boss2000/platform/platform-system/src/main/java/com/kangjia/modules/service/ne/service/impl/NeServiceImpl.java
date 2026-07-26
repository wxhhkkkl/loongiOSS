package com.kangjia.modules.service.ne.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.util.DateUtils;
import com.kangjia.modules.service.areas.entity.Areas;
import com.kangjia.modules.service.areas.service.IAreasService;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.importFileDetail.entity.ImportFileDetail;
import com.kangjia.modules.service.importFileDetail.service.IImportFileDetailService;
import com.kangjia.modules.service.importFileHis.entity.ImportFileHis;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.entity.NeImportEntity;
import com.kangjia.modules.service.ne.mapper.NeMapper;
import com.kangjia.modules.service.ne.service.INeService;
import com.kangjia.modules.service.neReportver.entity.NeReportver;
import com.kangjia.modules.service.neReportver.service.INeReportverService;
import com.kangjia.modules.service.salePayOrder.entity.SalePayOrder;
import com.kangjia.modules.service.salePayOrder.service.ISalePayOrderService;
import com.kangjia.modules.service.tariffPackageInfo.entity.TariffPackageInfo;
import com.kangjia.modules.service.tariffPackageInfo.service.ITariffPackageInfoService;
import com.kangjia.modules.service.userOperateLog.entity.UserOperateLog;
import com.kangjia.modules.service.userOperateLog.service.IUserOperateLogService;
import com.kangjia.modules.service.xtbm.entity.Xtbm;
import com.kangjia.modules.service.xtbm.service.IXtbmService;

import lombok.extern.slf4j.Slf4j;
import net.sf.json.JSONObject;

/**
 * @Description: 设备
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Service
@Slf4j
public class NeServiceImpl extends ServiceImpl<NeMapper, Ne> implements INeService {

	@Autowired
	private NeMapper neMapper;
	
	@Autowired
	private ICompanyService companyService;
	
	@Autowired
	private ITariffPackageInfoService tariffPackageInfoService;
	
	@Autowired
	private INeReportverService neReportverService;
	
	@Autowired
	private IAreasService areasService;
	@Autowired
	private IXtbmService xtbmService;
	
	@Autowired
	private IImportFileDetailService importFileDetailService;
	
	@Autowired
	private IUserOperateLogService userOperateLogService;
	
	@Autowired
	private ISalePayOrderService salePayOrderService;
	
	@Override
	public boolean updateNeByMap(Map<String, Object> newNe) {
		return neMapper.updateNeByMap(newNe)>0;
	}

	/**
	 * 处理导入设备信息数据
	 * @param list
	 * @return
	 */
	@Override
	public Result<Object> dealImportNeInfo(List<NeImportEntity> list,ImportFileHis ifh){
		//明细
		List<ImportFileDetail> ifdList = new ArrayList<ImportFileDetail>();
		//解析设备信息
		for(NeImportEntity neEntity:list){
			Result<Object> result = analysisNe(neEntity);
			ImportFileDetail ifd = createImportFileDetail(ifh, neEntity, result);
			ifdList.add(ifd);
		}
		int size = ifdList.size();
		//循环单个保存设备信息
		for(int i=0;i<size;i++) {
			try {
				ImportFileDetail ifd = ifdList.get(i);
				//如果是成功的记录，保存设备
				if(ifd.getOperateResult()==1) {
					dealSuccessNeInfo(ifd);
				}
				//保存详情记录
				importFileDetailService.save(ifd);
			} catch (Exception e) {
				log.error("保存详情失败",e);
			}
		}
		return Result.ok("");
	}

	public ImportFileDetail createImportFileDetail(ImportFileHis ifh, NeImportEntity neEntity, Result<Object> result) {
		ImportFileDetail ifd = new ImportFileDetail();
		ifd.setCreateBy(ifh.getCreateBy());
		ifd.setCreateDate(ifh.getCreateDate());
		ifd.setImportFileId(ifh.getImportFileId());
		ifd.setSnNum(neEntity.getNeNo());
		ifd.setHierarchy(",0,");
		if(!result.isSuccess()) {
			ifd.setFileInfo(JSONObject.fromObject(neEntity).toString());
			ifd.setOperateResult(0);
			ifd.setOperateDesc(result.getMessage());
			ifd.setEntity(neEntity);
		}else {//解析成功
			Map<String ,Object> ne = (Map<String, Object>) result.getResult();
			if(ne!=null) {
				ifd.setFileInfo(JSONObject.fromObject(ne).toString());
				ifd.setOperateResult(1);
				ifd.setEntity(ne);
				ifd.setCompanyId((Integer) ne.get("companyId"));
				ifd.setSnNum(ne.get("neNo").toString());
				ifd.setHierarchy(ne.get("hierarchy").toString());
				Map<String, Object> neMap = getImportNeInfoById((Integer) ne.get("neId"));
				ifd.setOldInfo(JSONObject.fromObject(neMap).toString());
			}
			
		}
		return ifd;
	}

	public Map<String, Object>  getImportNeInfoById(Integer neId) {
		return neMapper.getImportNeInfoById(neId);
	}
	/**
	 * 处理数据-开事务
	 * @param ifd
	 */
	@Transactional(rollbackFor = Exception.class)
	public boolean dealSuccessNeInfo(ImportFileDetail ifd) {
		Map<String,Object> neMap = (Map<String, Object>) ifd.getEntity();
		Integer neId = (Integer) neMap.get("neId");
		Ne ne = this.getById(neId);
		if(ne==null) {
			ifd.setOperateResult(0);
			ifd.setOperateDesc("设备未找到");
			log.error("设备未找到");
			return false;
		}
		neMap.put("updateDate", ifd.getCreateDate());
		neMap.put("updateBy", ifd.getCreateBy());
		//保存设备信息
		boolean isSave = this.updateNeByMap(neMap);
		if(!isSave) {
			ifd.setOperateResult(0);
			ifd.setOperateDesc("保存设备信息失败");
			log.error("保存设备信息失败");
			return false;
		}
		//保存用户操作记录
		UserOperateLog uol = createUserOperateLog(ifd, neMap, neId, isSave);
		isSave = userOperateLogService.save(uol);
		if(!isSave) {
			log.error("保存用户操作记录失败");
		}
		ifd.setOperLogId(uol.getOperlogId());
		//保存租赁信息变更
		SalePayOrder spo = createSalePayOrder(ifd, neMap, ne);
		if(spo!=null) {
			isSave = salePayOrderService.save(spo);
		}else {
			log.info("无充值延期流水");
		}
		ifd.setSalePayOrderId(spo.getOrderId());
		return true;
	}

	public SalePayOrder createSalePayOrder(ImportFileDetail ifd, Map<String, Object> neMap, Ne ne) {
		SalePayOrder spo = new SalePayOrder();
		spo.setCompanyId((Integer)neMap.get("companyId"));
		spo.setHierarchy(neMap.get("hierarchy").toString());
		spo.setSnNum(neMap.get("neNo").toString());
		if(neMap.get("expiryDate")!=null) {//变更租期
			if(!"null".equals(neMap.get("expiryDate").toString())) {
				spo.setExpiryDate(DateUtils.str2Date(neMap.get("expiryDate").toString(), DateUtils.datetimeFormat));
			}
			spo.setOExpiryDate(ne.getExpiryDate());
			//计算两个租期差
			spo.setRechargeDay((int)DateUtils.getDayBetween( spo.getOExpiryDate()==null?new Date():spo.getOExpiryDate(),spo.getExpiryDate()==null?new Date():spo.getExpiryDate())) ;
			spo.setRemark("延期");
		}
		if(neMap.get("rentStartDate")!=null) {//变更租期
			spo.setORentStartDate(ne.getRentStartDate());
			if(!"null".equals(neMap.get("rentStartDate").toString())) {
				spo.setRentStartDate(DateUtils.str2Date(neMap.get("rentStartDate").toString(), DateUtils.datetimeFormat));
			}
			int rechargeDay = (int)DateUtils.getDayBetween( (spo.getORentStartDate()==null|| spo.getORentStartDate().getTime()<new Date().getTime())?new Date():spo.getRentStartDate(),(spo.getRentStartDate()==null||spo.getRentStartDate().getTime()<new Date().getTime())?new Date():spo.getRentStartDate());
			spo.setRechargeDay(spo.getRechargeDay()-rechargeDay);
			spo.setRemark("延期");
		}
		spo.setORechargeInsepectCount(ne.getRechargeInsepectCount());
		spo.setOInspectedCount(ne.getInspectedCount());
		if(neMap.get("addRentCount")!=null) {//延期
			spo.setRemark(spo.getRemark()+" 充值");
			spo.setRechargeCount(Integer.valueOf(neMap.get("addRentCount").toString()));
			spo.setRechargeInsepectCount(Integer.valueOf(neMap.get("rechargeInsepectCount").toString()));
			spo.setInspectedCount(ne.getInspectedCount());
		}else {
			if(!"null".equals(neMap.get("rechargeInsepectCount"))) {//首次充值
				spo.setRechargeInsepectCount((Integer)neMap.get("rechargeInsepectCount"));
				spo.setInspectedCount(null);
				spo.setRechargeCount((Integer)neMap.get("rechargeInsepectCount"));
				spo.setRemark(spo.getRemark()+" 首次充值");
			}else {//置空
				if(ne.getRechargeInsepectCount()!=null) {//取消租赁次数
					spo.setRechargeInsepectCount(null);
					spo.setRechargeCount(-ne.getRechargeInsepectCount());
					spo.setInspectedCount(null);
					spo.setRemark(spo.getRemark()+" 初始化");
				}
			}
		}
		if((spo.getRechargeDay()==null || spo.getRechargeDay()==0) && (spo.getRechargeCount()==null || spo.getRechargeCount()==0) ) {
			return null;
		}
		spo.setCreateBy(ifd.getCreateBy());
		spo.setCreateDate(ifd.getCreateDate());
		return spo;
	}

	public UserOperateLog createUserOperateLog(ImportFileDetail ifd, Map<String, Object> neMap, Integer neId,
			boolean isSave) {
		UserOperateLog uol = new UserOperateLog();
		uol.setCompanyId((Integer) neMap.get("companyId"));
		uol.setHierarchy((String) neMap.get("hierarchy"));
		uol.setFunId("0311");
		uol.setFunName("导入设备信息");
		uol.setIsSuccess(isSave?1:0);
		uol.setUserName(ifd.getCreateBy().toString());
		uol.setSecUserId(ifd.getCreateBy());
		uol.setOperTime(DateUtils.date2Str(ifd.getCreateDate(), DateUtils.datetimeFormat));
		uol.setResTypeName("ne");
		uol.setResId(neId.toString());
		uol.setResName(neMap.get("neNo").toString());
		uol.setOperDesc(ifd.getFileInfo());
		return uol;
	}

	/**
	 * 解析设备信息
	 * @param neList
	 * @param neEntity
	 */
	private Result<Object> analysisNe( NeImportEntity neEntity) {
		try {
			String neNo = neEntity.getNeNo();
			if(StringUtils.isBlank(neNo)) {
				log.error("设备SN不可为空");
				return Result.error("设备SN不可为空");
			}
			//判断设备是否存在
			Ne ne = getNeBySn(neNo);
			if(ne==null) {
				log.error("SN不存在");
				return Result.error("SN不存在");
			}
			Map<String,Object> newNe = new HashMap<String,Object>();
			newNe.put("neId", ne.getNeId());
			newNe.put("neNo", neNo);
			//解析所属机构
			String companyName = neEntity.getCompanyName();
			String companyCode = neEntity.getCompanyCode();
			if(StringUtils.isNotBlank(companyName) && !"null".equals(companyName)) {
				Result<Object> re = getCompanyId(ne , companyName, companyCode);
				if(re.isSuccess()) {//成功找到
					Company c = (Company) re.getResult();
					newNe.put("companyId", c.getCompanyId());
					newNe.put("hierarchy", c.getHierarchy()+ne.getNeId()+",");
				}else {
					return re;
				}
			}else {
				newNe.put("companyId", ne.getCompanyId());
				newNe.put("hierarchy", ne.getHierarchy());
				log.warn("设备["+neEntity.getNeNo()+"]不变更设备归属");
			}
			//设备别名
			getStringCell(newNe, "deviceName", neEntity.getDeviceName());
			getStringCell(newNe, "manager",neEntity.getManager());
			getStringCell(newNe, "managerPhone",neEntity.getManagerPhone());
			
			//套餐
			String tpName = neEntity.getTariffPackageName();
			Integer tpId = null;
			TariffPackageInfo tpi = null;
			if(StringUtils.isNotBlank(tpName) &&!"null".equals(tpName)) {
				tpi = tariffPackageInfoService.getByName(tpName);
				if(tpi==null) {
					log.error("套餐["+tpName+"]不正确");
					return Result.error("套餐不正确");
				}
				tpId = tpi.getTariffPackageId();
			}
			
			Integer dti = 1;//运营模式
			boolean isChangeDti = false;//运营模式是否变更
			if(neEntity.getDeviceTypeId()!=null) {//为空时忽略，不可输入null置空
				dti = Integer.valueOf(neEntity.getDeviceTypeId());
				if(dti!=ne.getDeviceTypeId()) {
					isChangeDti = true;
				}
				newNe.put("deviceTypeId",dti);
			}else {
				dti = ne.getDeviceTypeId();
			}
			if(dti==1) {//非运营,套餐为空，充值次数为空
				if(isChangeDti) {
					if(ne.getTariffPackageId()!=null) {
						newNe.put("tariffPackageId","");
					}
					if(ne.getRechargeInsepectCount()!=null) {
						newNe.put("rechargeInsepectCount","");
					}
					if(ne.getInspectedCount()!=null) {
						newNe.put("inspectedCount","");
					}
				}
			}else {//运营时，套餐不可为空
				if("null".equals(tpName)) {
					log.error("运营设备套餐不可置空");
					return Result.error("运营设备套餐不可置空");
				}
				if(tpId!=null) {
					if(ne.getTariffPackageId()!=tpId) {//变更套餐
						newNe.put("tariffPackageId",tpId);
					}
				}
				
				String rechargeInsepectCount = neEntity.getRechargeInsepectCount();//总充值
				if(rechargeInsepectCount!=null) {//首次充值
					getStr2IntCell(newNe,"rechargeInsepectCount",rechargeInsepectCount);
					newNe.put("inspectedCount","");//置零
				}else if(neEntity.getAddRentCount()!=null) {//延期
					if(!"null".equals(neEntity.getAddRentCount())) {
						newNe.put("addRentCount", Integer.valueOf(neEntity.getAddRentCount()));
						newNe.put("rechargeInsepectCount",(ne.getRechargeInsepectCount()==null?"":ne.getRechargeInsepectCount())+neEntity.getAddRentCount());
					}
				}
				
			}
			String report = neEntity.getDeviceReport();//为空时忽略，置空请输入null
			if(StringUtils.isNotBlank(report)) {
				if(!"null".equals(report)) {
					NeReportver nr = neReportverService.getByName(report);
					if(nr==null) {
						log.error("报告版本["+report+"]不存在");
						return Result.error("报告版本["+report+"]不存在");
					}
					newNe.put("deviceReport",nr.getReportverId());
				}else {
					newNe.put("deviceReport","");
				}
			}
			getIntegerCell(newNe, "handleMode",neEntity.getHandleMode());
			getIntegerCell(newNe, "reportSource",neEntity.getReportSource());
			
			String rentStartDate = neEntity.getRentStartDate();
			if(StringUtils.isNotBlank(rentStartDate)) {
				if(!"null".equals(rentStartDate)) {
					rentStartDate = DateUtils.date2Str(DateUtils.str2Date(rentStartDate,DateUtils.datetimeFormat), DateUtils.datetimeFormat);
					newNe.put("rentStartDate", rentStartDate);
				}else if(ne.getRentStartDate()!=null) {
					newNe.put("rentStartDate", "");
				}
			}
			String expiryDate = neEntity.getExpiryDate();
			long minuteBet = 0;
			if(StringUtils.isNotBlank(expiryDate)) {
				if(!"null".equals(expiryDate)) {
					Date ed = DateUtils.str2Date(expiryDate,DateUtils.datetimeFormat);
					expiryDate = DateUtils.date2Str(ed, DateUtils.datetimeFormat);
					newNe.put("expiryDate", expiryDate);
					minuteBet = DateUtils.getMinuteBetween(new Date(),ed);
					if(minuteBet>0){//
						if(ne.getRentStatus()!=2) {
							newNe.put("rentStatus", "2");
						}
					}else{
						if(ne.getRentStatus()!=1) {
							newNe.put("rentStatus", "1");
						}
					}
				}else if(ne.getExpiryDate()!=null) {
					newNe.put("expiryDate", "");
					newNe.put("rentStatus", "0");
				}
				
			}
			String province = neEntity.getProvince();
			String provinceId = "1";
			if(StringUtils.isNotBlank(province)) {
				if(!"null".equals(province)) {
					String provinceStr = province.length()>2?province.substring(0, 2):province;
					LambdaQueryWrapper<Areas> queryT = new LambdaQueryWrapper<Areas>();
					queryT.likeRight(Areas::getAreaName,provinceStr);
					queryT.last("limit 1");
					Areas areas = areasService.getOne(queryT);
					if(areas!=null) {
						provinceId = areas.getAreaId();
						newNe.put("provinceId", areas.getAreaId());
					}else {
						log.error("省["+provinceStr+"]不存在");
						return Result.error("省["+provinceStr+"]不存在");
					}
				}else {
					newNe.put("provinceId", "");//无法解析，置空
				}
			}
			String city = neEntity.getCity();
			String cityId = "1";
			if(StringUtils.isNotBlank(city)) {
				if(!"null".equals(city)) {
					LambdaQueryWrapper<Areas> queryT = new LambdaQueryWrapper<Areas>();
					queryT.likeRight(Areas::getAreaName,city);
					queryT.eq(Areas::getPid, provinceId);
					queryT.last("limit 1");
					Areas areas = areasService.getOne(queryT);
					if(areas!=null) {
						cityId = areas.getAreaId();
						newNe.put("cityId", areas.getAreaId());
					}else {
						log.error("市["+city+"]不存在");
						return Result.error("市["+city+"]不存在");
					}
				}else {
					newNe.put("cityId", "");//无法解析，置空
				}
			}
			
			//地址
			getStringCell(newNe,"address", neEntity.getAddress());
			//大场景
			dealXtbmDic(newNe, neEntity.getScene1(),"scene1","scene1Id");
			//小场景
			dealXtbmDic(newNe, neEntity.getScene2(),"scene2","scene2Id");
			
			//支付界面版本
			dealXtbmDic(newNe, neEntity.getPaymentType(),"PAYMENT_TYPE","paymentType");
			//激活状态
			if(neEntity.getDeviceStatus()!=null && neEntity.getDeviceStatus()!=ne.getDeviceStatus()) {
				newNe.put("deviceStatus", neEntity.getDeviceStatus());
			}
			//备注
			getStringCell(newNe,"remark", neEntity.getRemark());
			
			return Result.ok(newNe);
		} catch (Exception e) {
			log.error("解析设备["+neEntity.getNeNo()+"]失败",e);
			return Result.error("解析失败："+e.getMessage());
		}
	}
	
	private void getStringCell(Map<String,Object> map,String key,String value) {
		if(value!=null) {
			map.put(key,value.equals("null")?"":value);
		}
	}
	
	private void getIntegerCell(Map<String,Object> map,String key,Integer value) {
		if(value!=null) {
			map.put(key,value);
		}
	}
	private void getStr2IntCell(Map<String,Object> map,String key,String value) {
		if(value==null) {
			return;
		}
		if("null".equals(value)) {
			map.put(key,"");
		}else {
			int v = Double.valueOf(value).intValue();
			map.put(key,v);
		}
		
	}

	public void dealXtbmDic(Map<String, Object> newNe, String value,String groupId,String key) {
		if(StringUtils.isNotBlank(value)) {
			if(!"null".equals(value)) {
				Xtbm xtbm = xtbmService.getByName(value,groupId);
				if(xtbm!=null) {
					newNe.put(key, xtbm.getId());
				}
			}else {
				newNe.put(key,"");
			}
		}
	}

	public Result<Object> getCompanyId(Ne ne, String companyName, String companyCode) {
		try {
			List<Company> cList = companyService.getCompanyByName(companyName);
			if(cList==null  || cList.size()==0) {
				log.error("所属机构不存在，"+companyName);
				return Result.error("所属机构不存在，"+companyName);
			}
			if( cList.size()==1) {//如果名称唯一,直接定位
				Company company = cList.get(0);
				if(ne.getCompanyId()!=company.getCompanyId()) {//所属机构变更
					return Result.ok(company);
				}
			}
			//如果名称不唯一
			if(StringUtils.isBlank(companyCode)) {
				log.error("所属机构名称不唯一，客户编码不可为空");
				return Result.error("所属机构存在多个时，客户编码不可为空");
			}
			for(Company c :cList) {
				String hierarchy = c.getHierarchy();
				Map<String,Object> codeMap = new HashMap<String,Object>();
				codeMap.put("hierarchy", hierarchy);
				codeMap.put("companyCode", companyCode);
				List<Company> codeC = companyService.getCompanyByCode(codeMap);
				if(codeC==null) {
					continue;
				}
				if(codeC.size()==1) {
					Company company = codeC.get(0);
					if(ne.getCompanyId()!=company.getCompanyId()) {//所属机构变更
						return Result.ok(c);
					}
					break;
				}
				if(codeC.size()>1) {//有多个
					log.warn("客户编码["+companyCode+"]所属机构名称不唯一");
					return Result.error("客户编码["+companyCode+"]所属机构名称不唯一");
				}
			}
			return Result.error("客户编码下所属机构存在多个");
		} catch (Exception e) {
			log.error("解析所属机构失败：",e);
			return Result.error("解析所属机构失败："+e.getMessage());
		}
	}

	@Override
	public Ne getNeBySn(String neNo) {
		LambdaQueryWrapper<Ne> query = new LambdaQueryWrapper<Ne>();
		query.eq(Ne::getNeNo,neNo);
		query.last("limit 1");
		Ne ne = this.getOne(query);
		return ne;
	}
	
	@Override
	public Ne queryNeInfoBySn(String neNo) {
		return baseMapper.queryNeInfoBySn(neNo);
	}
	
	
	@Override
	public List<Ne> getNeByHierarchy(String hierarchy) {
		LambdaQueryWrapper<Ne> query = new LambdaQueryWrapper<Ne>();
		query.likeRight(Ne::getHierarchy,hierarchy);
		List<Ne> neList = this.list(query);
		return neList;
	}

	@Override
	public Ne getNeByHierarchyAndNum(String hierarchy, String neNo) {
		LambdaQueryWrapper<Ne> query = new LambdaQueryWrapper<Ne>();
		query.eq(Ne::getNeNo,neNo);
		query.likeRight(Ne::getHierarchy,hierarchy);
		query.last("limit 1");
		Ne ne = this.getOne(query);
		return ne;
	}

}
