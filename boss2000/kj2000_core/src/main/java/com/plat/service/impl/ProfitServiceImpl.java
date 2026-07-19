package com.plat.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IDeviceDao;
import com.plat.dao.IOrgUserDao;
import com.plat.dao.IProfitDao;
import com.plat.dao.plat.TariffPackageDao;
import com.plat.model.plat.TariffPackage;
import com.plat.service.IProfitService;
import com.plat.util.Common;

@Service
public class ProfitServiceImpl implements IProfitService {
    private Logger logger = Logger.getLogger(ProfitServiceImpl.class);

    @Resource
    IProfitDao profitDaoImpl;
    @Resource
    IDeviceDao deviceDaoImpl;
    @Resource
    IOrgUserDao orgUserDaoImpl;

    @Resource
    TariffPackageDao tariffPackageDao;

    @Override
    public List<Map<String, Object>> findFeeSplitRule(Map<String, String> map) {
        return profitDaoImpl.findFeeSplitRule(map);
    }

    @Override
    public Integer findFeeSplitRuleCnt(Map<String, String> map) {
        return profitDaoImpl.findFeeSplitRuleCnt(map);
    }

    @Override
    public String insertFeeSplitRule(Map<String, String> map) {
        Integer rows = profitDaoImpl.insertFeeSplitRule(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }

    @Override
    public Integer checkRuleUserOrNot(Map<String, String> map) {
        return profitDaoImpl.checkRuleUserOrNot(map);
    }

    @Override
    public String updateFeeSplitRule(Map<String, String> map) {
        Integer rows = profitDaoImpl.updateFeeSplitRule(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }
    
    @Override
    public String updEnableStatus(Map<String, String> map) {
    	Integer rows = profitDaoImpl.updEnableStatus(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
    }
    @Override
    public String updGoodsEnableStatus(Map<String, String> map) {
    	Integer rows = profitDaoImpl.updGoodsEnableStatus(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
    }
    @Override
    public String delRuleById(Map<String, String> map) {
        Integer rows = profitDaoImpl.delRuleById(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }

    @Override
    public String switchStatus(Map<String, String> map) {
        Integer rows = profitDaoImpl.switchStatus(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{

            return Common.FAILURE;
        }
    }

    @Override
    public List<Map<String, Object>> findNeAndRule(Map<String, String> map) {
        return profitDaoImpl.findNeAndRule(map);
    }

    @Override
    public Integer findNeAndRuleCnt(Map<String, String> map) {
        return profitDaoImpl.findNeAndRuleCnt(map);
    }

    @Override
    public List<Map<String, Object>> findRuleByCompany(Map<String, String> map) {
        List<Map<String, Object>> ruleByCompany = profitDaoImpl.findRuleByCompany(map);
        List<Map<String,Object>> returnlist = new ArrayList<Map<String, Object>>();
        for (Map<String,Object> map1:ruleByCompany) {
            Map<String,Object> mapr = new HashMap<>();
            mapr.put("rule_id",map1.get("rule_id"));
            Integer type = (Integer) map1.get("rule_type");
            if(type==1){
                Double value =Double.parseDouble(map1.get("rule_value").toString());
                String rule_detail ="本级分润"+value+"%";
                mapr.put("rule_detail",rule_detail);
                returnlist.add(mapr);
            }else if(type==2){
                Double value = Double.parseDouble(map1.get("rule_value").toString());
                String rule_detail ="本级分润"+value+"元/条";
                mapr.put("rule_detail",rule_detail);
                returnlist.add(mapr);

            }else if(type==3){
                Double value = Double.parseDouble(map1.get("rule_value").toString());
                Double para = Double.parseDouble(map1.get("rule_para1").toString());
                String detail = para+"元以内本级分润"+value+"%,超出"+para+"元部分不参与分润";
                mapr.put("rule_detail",detail);
                returnlist.add(mapr);
            }

        }
        return returnlist;
    }

    @Override
    public Integer delAlterNeRule(Map<String, String> map) {
        return profitDaoImpl.delAlterNeRule(map);
    }

    @Override
    @Transactional
    public String setRuleForNe(Map<String, String> map) {
        String ne_ids = map.get("ne_ids");
        String rule_id = map.get("rule_id");
        String company_id = map.get("company_id");
        String[] split = ne_ids.split(",");
        Map<String, Object> checkresult = checkRuleForNe(split, rule_id);
        String check = checkresult.get("flag").toString();
        if(check.equals("-1")){
            List<String> list = (List<String>)checkresult.get("list");
            String r="";
            for (String ne_id: list) {
                Map<String, Object> neByNeId = deviceDaoImpl.findNeByNeId(ne_id);
                String ne_no = neByNeId.get("ne_no").toString();
                r +=ne_no+",";
            }
            r.substring(0,r.length()-1);

            return "设备"+r+"配置新的分润规则会导致总分润额超出套餐价格，此次操作失败";

        }else if(check.equals("0")){
            String msg = checkresult.get("msg").toString();
            return msg;
        }
        for (String ne_id:split) {
            Map<String,String> delmap = new HashMap<>();
            delmap.put("ne_id",ne_id);
            delmap.put("company_id",company_id);
            profitDaoImpl.delAlterNeRule(delmap);
        }
        int length = split.length;
        int count=0;
        for (String ne_id:split){
            Map<String, Object> ne = deviceDaoImpl.findNeByNeId(ne_id);
            String hierarchy = ne.get("hierarchy").toString();
            map.put("ne_id",ne_id);
            map.put("hierarchy",hierarchy);
            Integer rows = profitDaoImpl.setRuleForNe(map);
            if(rows>0) {
                count++;
            }else{
                logger.info("给设备设置分润规则出错，组织为"+map.get("company_id"));
            }
        }
        if(length==count){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }

    }

    @Override
    public Map<String,Object> checkRuleForNe(String[] ne_ids,String rule_id) {
        int count = 0;
        Map<String,String> rulemap = new HashMap<>();
        Map<String,Object> result=new HashMap<>();
        rulemap.put("rule_id",rule_id);
        Map<String, Object> ruleToSet = profitDaoImpl.findRuleById(rulemap);
        Object rule_type = ruleToSet.get("rule_type");
        int rule_type_to = rule_type!=null?Integer.parseInt(rule_type.toString()):0;
        if(rule_type_to==0){
            logger.error("分润规则设定出错，要设定的规则有异常");
            result.put("flag","0");
            result.put("msg","分润规则设定出错，要设定的规则有异常");
            return result;
        }
        Object rule_value = ruleToSet.get("rule_value");
        double value = (rule_value!=null?Double.parseDouble(rule_value.toString()):0);
        Object rule_para1 = ruleToSet.get("rule_para1");
        double para =rule_para1!=null?Double.parseDouble(rule_para1.toString()):0;
        List<String> ids=new ArrayList<>();
        for (String ne_id:ne_ids) {
            Map<String,String> searhmap=new HashMap<>();
            searhmap.put("ne_id",ne_id);
            List<Map<String, Object>> ruleByNeId = profitDaoImpl.findRuleByNeId(searhmap);
            double price = 0;
            double profitCount=0;
            for (Map<String, Object> map :ruleByNeId){
                double rule_type1 = Double.parseDouble(map.get("rule_type").toString());
                double value1 = Double.parseDouble(map.get("rule_value").toString());
                double para1 = Double.parseDouble(map.get("rule_para1").toString());
                double price1 = Double.parseDouble(map.get("price").toString());
                price = price1;
                if(rule_type1==1){
                    profitCount+=value1*price*0.01;
                }else if(rule_type1==2){
                    profitCount+=value1;
                }else if(rule_type1==3){
                    if(price>para1) {
                        profitCount += para1 * value1 * 0.01;
                    }else{
                        profitCount += price*value1*0.01;
                    }
                }
            }
            if(price==0){
                result.put("flag","1");
                return result;
            }
            double profitCountTo=0;
            if(rule_type_to==1){
                profitCountTo=price*value*0.01;
            }else if(rule_type_to==2){
                profitCountTo=value;
            }else if(rule_type_to==3){
                if(price>para){
                    profitCountTo=para*value*0.01;
                }else{
                    profitCountTo=price*value*0.01;
                }
            }
            if(profitCount+profitCountTo<price){
                count++;
            }else{
                ids.add(ne_id);
            }

        }
        if(count==ne_ids.length){
            result.put("flag","1");
            return result;
        }else{
            result.put("flag","-1");
            result.put("list",ids);
            return result;
        }
    }

    @Override
    public List<Map<String, Object>> findAllCheckData(Map<String, String> map) {
        return profitDaoImpl.findAllCheckData(map);
    }

    @Override
    public List<Map<String, Object>> findFeePayOrder(Map<String, String> map) {
        return profitDaoImpl.findFeePayOrder(map);
    }

    @Override
    public Integer findFeePayOrderCnt(Map<String, String> map) {
        return profitDaoImpl.findFeePayOrderCnt(map);
    }

    @Override
    public List<Map<String, Object>> findFeePayOrderRefund(Map<String, String> map) {
        return profitDaoImpl.findFeePayOrderRefund(map);
    }

    @Override
    public Integer findFeePayOrderRefundCnt(Map<String, String> map) {
        return profitDaoImpl.findFeePayOrderRefundCnt(map);
    }

    @Override
    public Map<String,Object> getSettlementSum(Map<String, String> map) {
    	Map<String, Object> feePayMap = profitDaoImpl.findFeePayOrderSum(map);
    	Double paySum = Double.valueOf(feePayMap.get("pay_sum").toString());//总金额
        Double accountPaySum = Double.valueOf(feePayMap.get("account_pay_sum").toString());//应分润金额
        int pay_count=Integer.valueOf(feePayMap.get("pay_count").toString());
        Map<String, Object> feeRefundPayMap = profitDaoImpl.findFeePayOrderRefundSum(map);//退款的分润金额
        Double refundSum=Double.valueOf(feeRefundPayMap.get("refund_sum").toString());//退款总金额
        Double accountRefundSum = Double.valueOf(feeRefundPayMap.get("account_refund_sum").toString());//退款中的分担金额
        int pay_refund_count=Integer.valueOf(feeRefundPayMap.get("pay_refund_count").toString());
        Map<String,Object> resultMap = new HashMap<>();
        int order = (int) (accountPaySum*1000);
        int refund = (int)(accountRefundSum*1000);
        double sum = order-refund;//实收
        double sumResult = sum/1000;
        resultMap.put("income",accountPaySum);
        resultMap.put("refund",refund);
        resultMap.put("refundSum",refundSum);//退款总金额
        resultMap.put("sum",sumResult);//实收
        resultMap.put("paySum",paySum);//总金额
        resultMap.put("payCount", pay_count);//支付订单数
        resultMap.put("inspectCount", pay_count);//报告数，@TODO
        resultMap.put("payRefundCount", pay_refund_count);//退单数
        return resultMap;
    }

    @Override
    public List<Map<String, Object>> findLastSettleTime(Map<String, String> map) {
        return profitDaoImpl.findLastSettleTime(map);
    }

    @Override
    @Transactional
    public String settlementAccount(Map<String, Object> map) {
        profitDaoImpl.addAccount(map);
        Object account_id_o = map.get("account_id");
        String account_id=null;
        if(account_id_o!=null){
            account_id=account_id_o.toString();
        }else{
            return Common.FAILURE;
        }
        String company_id_o = map.get("company_id_o").toString();
        String hierarchy = map.get("hierarchy").toString();
        String company_id = map.get("company_id").toString();
        String start_date = map.get("start_date").toString();
        String end_date = map.get("end_date").toString();
        Map<String,String> setmap = new HashMap<>();
        setmap.put("hierarchy",hierarchy);
        setmap.put("company_id_o",company_id_o);
        setmap.put("company_id",company_id);
        setmap.put("startDate",start_date);
        setmap.put("endDate",end_date);
        setmap.put("account_id",account_id);
        profitDaoImpl.accountOrder(setmap);
        profitDaoImpl.accountRefund(setmap);
        return  Common.SUCCESS;
    }

    @Override
    public List<Map<String, Object>> findHisAccount(Map<String, String> map) {
        return profitDaoImpl.findHisAccount(map);
    }

    @Override
    public Integer findHisAccountCnt(Map<String, String> map) {
        return profitDaoImpl.findHisAccountCnt(map);
    }

    @Override
    @Transactional
    public String delAccountById(Map<String, String> map) {
        String msg="";
        Map<String, Object> lastAccount = profitDaoImpl.checkLastAccount(map);
        Object account_id_o = lastAccount.get("account_id");
        String account_id=account_id_o!=null?account_id_o.toString():"";
        if(account_id.equals(map.get("account_id"))){
            Integer row = profitDaoImpl.delAccountById(map);
            if(row>0){
                msg=Common.SUCCESS;
            }else{
                msg=Common.FAILURE;
            }
            profitDaoImpl.clearAccountForPayOrder(map);
            profitDaoImpl.clearAccountForRefund(map);
        }else{
            msg="can't delete this";
        }
        return msg;
    }

    @Override
    public Boolean checkActivity(Map<String, String> map) {
        List<Map<String, Object>> ruleByNeId = profitDaoImpl.findRuleByNeId(map);
        int size = ruleByNeId.size();
        if(size==0){
            return false;
        }else{
            double price=0;
            double profitCount=0;
            for (Map<String,Object> eachmap:ruleByNeId) {
               price = Double.parseDouble(eachmap.get("price").toString());
               price= price==0?19.9:price;
                double rule_type1 = Double.parseDouble(eachmap.get("rule_type").toString());
                double value1 = Double.parseDouble(eachmap.get("rule_value").toString());
                double para1 = Double.parseDouble(eachmap.get("rule_para1").toString());
                if(rule_type1==1){
                    profitCount+=value1*price*0.01;
                }else if(rule_type1==2){
                    profitCount+=value1;
                }else if(rule_type1==3){
                    if(price>para1) {
                        profitCount += para1 * value1 * 0.01;
                    }else{
                        profitCount += price*value1*0.01;
                    }
                }
            }
            if(profitCount<price){
                return true;
            }else{
                return false;
            }
        }

    }

    @Override
    public void deleteAllFeeNeByNeId(Map<String, String> map) {
        profitDaoImpl.deleteAllFeeNeByNeId(map);
    }

    @Override
    public void delFeeReverse(Map<String, String> map) {
        Map<String, Object> source_company = orgUserDaoImpl.loadOrginfo(map.get("source_company"));;
        Map<String, Object> target_compnay = orgUserDaoImpl.loadOrginfo(map.get("target_compnay"));
        String hierarchy_source = source_company.get("hierarchy").toString();
        String hierarchy_target = target_compnay.get("hierarchy").toString();
        String[] source = hierarchy_source.split(",");
        String[] target = hierarchy_target.split(",");
        String target_company_id=null;
        for(int i=0;i<source.length;i++){
            if(source[i].equals(target[i])){
                continue;
            }else{
                target_company_id=source[i];
                break;
            }
        }
        Map<String,String> promap = new HashMap<>();
        promap.put("ne_id",map.get("ne_id"));
        promap.put("company_id",target_company_id);
        profitDaoImpl.delFeeReverse(promap);
    }

    @Override
    public Boolean checkNewtariffPackage(Map<String, String> map) {
        List<Map<String, Object>> ruleByNeId = profitDaoImpl.findRuleByNeId(map);
        int size = ruleByNeId.size();
        if(size==0){
            return true;
        }else{
        	double price=0d;
            String tariff_package_id = map.get("tariff_package_id");
            if(StringUtils.isNotBlank(tariff_package_id)){
            	TariffPackage packageInfo = tariffPackageDao.findTariffPackageById(tariff_package_id);
            	price = Double.parseDouble(packageInfo.getPrice());
            }
            double profitCount=0;
            for (Map<String,Object> eachmap:ruleByNeId) {
                double rule_type1 = Double.parseDouble(eachmap.get("rule_type").toString());
                double value1 = Double.parseDouble(eachmap.get("rule_value").toString());
                double para1 = Double.parseDouble(eachmap.get("rule_para1").toString());
                if(rule_type1==1){
                    profitCount+=value1*price*0.01;
                }else if(rule_type1==2){
                    profitCount+=value1;
                }else if(rule_type1==3){
                    if(price>para1) {
                        profitCount += para1 * value1 * 0.01;
                    }else{
                        profitCount += price*value1*0.01;
                    }
                }
            }
            if(profitCount<price){
                return true;
            }else{
                return false;
            }
        }
    }

    @Override
    public List<Map<String, Object>> findNeRuleDetail(Map<String, String> map) {
        return profitDaoImpl.findNeRuleDetail(map);
    }

    @Override
    public Integer findNeRuleDetailCnt(Map<String, String> map) {
        return profitDaoImpl.findNeRuleDetailCnt(map);
    }

	@Override
	public String delBannerById(Map<String, String> map) {
		  Integer rows = profitDaoImpl.delBannerById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}

	@Override
	public String delBannerResById(Map<String, String> map) {
		  Integer rows = profitDaoImpl.delBannerResById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delrBannerResById(Map<String, String> map) {
		  Integer rows = profitDaoImpl.delrBannerResById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delrGoodsResById(Map<String, String> map) {
		  Integer rows = profitDaoImpl.delrGoodsResById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delGoodsById(Map<String, String> map) {
		Integer rows = profitDaoImpl.delGoodsById(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
	}

	@Override
	public String delGoodsResById(Map<String, String> map) {
		Integer rows = profitDaoImpl.delGoodsResById(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
	}

	@Override
	public String findFeePayOrderSum(Map<String, String> searhmap) {
		// TODO Auto-generated method stub
		return profitDaoImpl.findFeePayOrderPriceSum(searhmap);
	}
}
