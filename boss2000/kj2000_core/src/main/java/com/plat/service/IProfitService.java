package com.plat.service;

import java.util.List;
import java.util.Map;

public interface IProfitService {

    public List<Map<String,Object>> findFeeSplitRule(Map<String,String> map);

    public Integer findFeeSplitRuleCnt(Map<String,String> map);

    public String insertFeeSplitRule(Map<String,String> map);

    public Integer checkRuleUserOrNot(Map<String,String> map);
    public String updateFeeSplitRule(Map<String,String> map);
    public String delRuleById(Map<String,String> map);
    public String switchStatus(Map<String,String> map);
    public List<Map<String,Object>> findNeAndRule(Map<String,String> map);
    public Integer findNeAndRuleCnt(Map<String,String> map);
    public List<Map<String,Object>> findRuleByCompany(Map<String,String> map);
    public Integer delAlterNeRule(Map<String,String> map);
    public String setRuleForNe(Map<String,String> map);
    public Map<String,Object> checkRuleForNe(String[] ne_ids,String rule_id);
    public List<Map<String,Object>> findAllCheckData(Map<String,String> map);
    public List<Map<String,Object>> findFeePayOrder(Map<String,String> map);
    public Integer findFeePayOrderCnt(Map<String,String> map);
    public List<Map<String,Object>> findFeePayOrderRefund(Map<String,String> map);
    public Integer findFeePayOrderRefundCnt(Map<String,String> map);
    public Map<String,Object> getSettlementSum(Map<String,String> map);
    public List<Map<String,Object>> findLastSettleTime(Map<String,String> map);
    public String settlementAccount(Map<String,Object> map);
    public List<Map<String,Object>> findHisAccount(Map<String,String> map);
    public Integer findHisAccountCnt(Map<String,String> map);
    public String delAccountById(Map<String,String> map);
    public Boolean checkActivity(Map<String,String> map);
    public void deleteAllFeeNeByNeId(Map<String,String> map);
    public void delFeeReverse(Map<String,String> map);
    public Boolean checkNewtariffPackage(Map<String,String> map);
    public List<Map<String,Object>> findNeRuleDetail(Map<String,String> map);
    public Integer findNeRuleDetailCnt(Map<String,String> map);

	public String updEnableStatus(Map<String, String> map);

	public String delBannerById(Map<String, String> map);

	public String delBannerResById(Map<String, String> map);

	public String delrBannerResById(Map<String, String> map);

	public String updGoodsEnableStatus(Map<String, String> map);

	public String delGoodsById(Map<String, String> map);

	public String delGoodsResById(Map<String, String> map);

	public String delrGoodsResById(Map<String, String> map);

	public String findFeePayOrderSum(Map<String, String> searhmap);
}
