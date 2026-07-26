package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IPayOrderDao;
import com.plat.dao.plat.IOrderAbnormalDao;
import com.plat.model.OrderAbnormalRule.AbstractOrderAbnormalRule;
import com.plat.model.OrderAbnormalRule.OrderAbnormalRuleFactory;
import com.plat.service.plat.IOrderAbnormalRuleService;
import com.plat.service.plat.IOrderAbnormalService;
import com.plat.util.Common;
import com.plat.util.DateUtil;

@Service
public class OrderAbnormalServiceImpl implements IOrderAbnormalService {

    Logger logger = Logger.getLogger(OrderAbnormalServiceImpl.class);

    @Autowired
    private IOrderAbnormalRuleService orderAbnormalRuleServiceimpl;

    private static List<String> ruleApater=new ArrayList<>();

    protected static Map<String,Map<String,String>> orderAbnormalRuleMap =new HashMap<>();

    @Autowired
    private OrderAbnormalRuleFactory orderAbnormalRuleFactory;
    @Autowired
    private IOrderAbnormalDao orderAbnormalDao;
    @Autowired
    private IPayOrderDao payOrderDao;

    @Override
    public boolean checkPayOrderAbnormal(Map<String, Object> orderMap) {
        if(ruleApater==null||ruleApater.size()==0){
            init();
        }

        boolean f=false;
        for(String ruleId:ruleApater){
            f=false;
            AbstractOrderAbnormalRule orderRule = orderAbnormalRuleFactory.getOrderRule(ruleId);
            orderRule.execute(orderMap);
            Object check_rule_id = orderMap.get("check_rule_id");
            if(check_rule_id!=null){
                AbnormalOrderDeal(orderMap);
                break;
            }else{
                f=true;
            }
        }
        if(f){
            clearAbnormal(orderMap);
        }
        return f;
    }

    @Override
    public List<Map<String, Object>> getPayOrder(Map<String, String> searchMap) {
        return payOrderDao.findAllPayOrderToCheck(searchMap);
    }

    @Override
    @Transactional
    public boolean dealOrderAbnormal(Map<String, String> dealMap) {
        String check_pay_order_id = dealMap.get("check_pay_order_id");
        Map<String,String> searchmap = new HashMap<>();
        searchmap.put("check_pay_order_id",check_pay_order_id);
        List<Map<String, Object>> orderAbnormalList = orderAbnormalDao.getOrderAbnormal(searchmap);
        if(orderAbnormalList.size()>0){
            Map<String, Object> orderAbnormal = orderAbnormalList.get(0);
            Map<String,String> addHisAbnormal = new HashMap<>();
            Set<Map.Entry<String, Object>> entries = orderAbnormal.entrySet();
            for (Map.Entry<String,Object> entry:entries) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if(key.equals("pay_time")){
                    String value_s = value!=null?value.toString().substring(0,19):"";
                    addHisAbnormal.put(key,value_s);
                }else{
                    String value_s = value!=null?value.toString():"";
                    addHisAbnormal.put(key,value_s);
                }

            }
            addHisAbnormal.put("ack_status","1");
            addHisAbnormal.put("ack_remark",dealMap.get("ack_remark"));
            addHisAbnormal.put("ack_user_id",dealMap.get("ack_user_id"));
            addHisAbnormal.put("create_time", DateUtil.getCurrentTime());
            try{
                Integer rows = orderAbnormalDao.addHistOrderAbnormal(addHisAbnormal);
                if(rows>0){
                    Integer integer = orderAbnormalDao.delOrderAbnormal(searchmap);
                    if(integer>0){
                        return true;
                    }
                }
            }catch(Exception e){
                logger.error(e);
            }

        }

        return false;
    }

    private void init(){
        List<Map<String, Object>> ruleAdpterreturn = orderAbnormalRuleServiceimpl.findAdpter();
        for (Map<String,Object> map:ruleAdpterreturn) {
        	Object adpter = map.get("check_adpter");
        	if(adpter!=null){
        		 String value = adpter.toString();
        		 if(StringUtils.isNotBlank(value)){
        			 ruleApater.add(value);
        		 }
        	}
        }
        List<Map<String, Object>> allOrderAbnormalRules = orderAbnormalRuleServiceimpl.getAllOrderAbnormalRules();
        for (Map<String, Object> map:allOrderAbnormalRules){
            Map<String,String> addmap = new HashMap<>();
            Set<Map.Entry<String, Object>> entries = map.entrySet();
            String outkey="";
            for (Map.Entry<String,Object> entry:entries) {
                String key = entry.getKey();
                String value = entry.getValue().toString();
                if(key.equals("check_rule_id")){
                    outkey=value;
                }
                addmap.put(key,value);
            }
            orderAbnormalRuleMap.put(outkey,addmap);
        }
    }

    private void AbnormalOrderDeal(Map<String,Object> order){
        String order_id = order.get("order_id").toString();
        Map<String,String> searchmap=new HashMap<>();
        searchmap.put("order_id",order_id);
        List<Map<String, Object>> orderAbnormal = orderAbnormalDao.getOrderAbnormal(searchmap);
        if(orderAbnormal.size()>0){
            Map<String, Object> checkOrder = orderAbnormal.get(0);
            String check_rule_id = checkOrder.get("check_rule_id").toString();
            String check_rule_id1 = order.get("check_rule_id").toString();
            Map<String,String> updatamap = new HashMap<>();
            if(!check_rule_id.equals(check_rule_id1)){
                Set<Map.Entry<String, Object>> entries = order.entrySet();
                for (Map.Entry<String,Object> entry:entries) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if(key.equals("pay_time")){
                        String value_s = value!=null?value.toString().substring(0,19):"";
                        updatamap.put(key,value_s);
                    }else{
                        String value_s = value!=null?value.toString():"";
                        updatamap.put(key,value_s);
                    }

                }


                updatamap.put("check_pay_order_id",checkOrder.get("check_pay_order_id").toString());
                updatamap.put("check_rule_id",check_rule_id1);
                updatamap.put("check_rule_name",orderAbnormalRuleMap.get(check_rule_id1).get("check_rule_name"));
                updatamap.put("check_rule_msg",orderAbnormalRuleMap.get(check_rule_id1).get("check_rule_msg"));
                orderAbnormalDao.updateOrderAbnormal(updatamap);
            }
        }else{
            List<Map<String, Object>> hisOrderAbnormal = orderAbnormalDao.getHisOrderAbnormal(searchmap);
            if(hisOrderAbnormal.size()>0){
                Map<String, Object> hisOrderMap = hisOrderAbnormal.get(0);
                String check_rule_id = hisOrderMap.get("check_rule_id").toString();
                String check_rule_id1 = order.get("check_rule_id").toString();
                if(!check_rule_id.equals(check_rule_id1)){
                    addNewOrderAbnormal(order);
                }
            }else{
                addNewOrderAbnormal(order);
            }
        }
    }

    private void addNewOrderAbnormal(Map<String,Object> orderMap){
        Map<String,String> addmap = new HashMap<>();
        Object order_id_o = orderMap.get("order_id");
        String order_id=order_id_o!=null? order_id_o.toString():"0";
        Object ne_id_o = orderMap.get("device_id");
        String ne_id = ne_id_o!=null?ne_id_o.toString():"0";
        Object company_id_o = orderMap.get("dept_id");
        String company_id=company_id_o!=null?company_id_o.toString():"0";
        Object pay_channel_id_o = orderMap.get("pay_channel_id");
        String pay_channel_id = pay_channel_id_o!=null?pay_channel_id_o.toString():null;
        Object ne_no_o = orderMap.get("sn_num");
        String ne_no = ne_no_o!=null?ne_no_o.toString():"";
        Object hierarchy_o = orderMap.get("hierarchy");
        String hierarchy="0";
        String company1_id="0";
        if(hierarchy_o!=null){
            hierarchy=hierarchy_o.toString();
            if(hierarchy.length()>2){
                String[] split = hierarchy.substring(1, hierarchy.length() - 1).split(",");
                company1_id=split[2];
            }
        }
        Object order_num_o = orderMap.get("order_num");
        String order_num = order_num_o!=null?order_num_o.toString():"";
        Object pay_num_o = orderMap.get("pay_num");
        String pay_num = pay_num_o!=null?pay_num_o.toString():"";
        Object pay_time_o = orderMap.get("pay_time");
        String pay_time=pay_time_o!=null?pay_time_o.toString().substring(0,19):"";
        Object order_price_o = orderMap.get("order_price");
        String order_price = order_price_o!=null?order_price_o.toString():null;
        Object pay_price_o = orderMap.get("pay_price");
        String pay_price =pay_price_o!=null?pay_price_o.toString():null;
        Object pay_type_o = orderMap.get("pay_type");
        String pay_type=pay_type_o!=null?pay_type_o.toString():null;
        Object pay_status_o = orderMap.get("pay_status");
        String pay_status=pay_status_o!=null?pay_status_o.toString():null;
        Object check_rule_id_o = orderMap.get("check_rule_id");
        String check_rule_id = check_rule_id_o!=null?check_rule_id_o.toString():"";
        Object check_rule_name_o = orderMap.get("check_rule_name");
        String check_rule_name = check_rule_name_o!=null?check_rule_name_o.toString():"";
        Object check_rule_msg_o = orderMap.get("check_rule_msg");
        String check_rule_msg = check_rule_msg_o!=null?check_rule_msg_o.toString():"";
        addmap.put("order_id",order_id);
        addmap.put("ne_id",ne_id);
        addmap.put("company_id",company_id);
        addmap.put("pay_channel_id",pay_channel_id);
        addmap.put("ne_no",ne_no);
        addmap.put("hierarchy",hierarchy);
        addmap.put("company1_id",company1_id);
        addmap.put("order_num",order_num);
        addmap.put("pay_num",pay_num);
        addmap.put("pay_time",pay_time);
        addmap.put("order_price",order_price);
        addmap.put("pay_price",pay_price);
        addmap.put("pay_type",pay_type);
        addmap.put("pay_status",pay_status);
        addmap.put("check_rule_id",check_rule_id);
        addmap.put("check_rule_name",check_rule_name);
        addmap.put("check_rule_msg",check_rule_msg);
        addmap.put("create_time",DateUtil.getCurrentTime());
        orderAbnormalDao.addOrderAbnormal(addmap);
    }

    private void clearAbnormal(Map<String,Object> order){
        Object order_id_o = order.get("order_id");
        String order_id = order_id_o!=null?order_id_o.toString():"";
        Map<String,String> searchmap = new HashMap<>();
        searchmap.put("order_id",order_id);
        List<Map<String, Object>> orderAbnormal = orderAbnormalDao.getOrderAbnormal(searchmap);
        if(orderAbnormal.size()>0){
            Map<String, Object> AbnormalMap = orderAbnormal.get(0);
            String check_pay_order_id = AbnormalMap.get("check_pay_order_id").toString();
            Map<String,String> delmap = new HashMap<>();
            delmap.put("check_pay_order_id",check_pay_order_id);
            orderAbnormalDao.delOrderAbnormal(delmap);
        }
    }

    @Override
    public String addCheckConfig(Map<String, String> map) {
        Integer rows = orderAbnormalDao.addCheckConfig(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }

    @Override
    public boolean doCheckOrderAbnormal(Map<String, String> map) {
        String starttime = map.get("starttime");
        String endtime = map.get("endtime");
        long start = DateUtil.parseDateYmH(starttime).getTime();
        long end = DateUtil.parseDateYmH(endtime).getTime();
        long now = new Date().getTime();
        if(end>start&&start>(now-3600*1000*24*7)){
            try{
                List<Map<String, Object>> payOrder = getPayOrder(map);
                for (Map<String,Object> order:payOrder) {
                    boolean b = checkPayOrderAbnormal(order);
                }
                return true;
            }catch(Exception e){
                e.printStackTrace();
                logger.error(e);
                return false;
            }
        }else{
            return false;
        }
    }

    @Override
    public Map<String, Object> findLastSuccussCheck() {
        Map<String, Object> lastSuccussCheck = orderAbnormalDao.findLastSuccussCheck();
        return lastSuccussCheck;
    }

    @Override
    public List<Map<String, Object>> findOrderAbnormal(Map<String, String> map) {
        return orderAbnormalDao.getOrderAbnormal(map);
    }

    @Override
    public Integer findOrderAbnormalCnt(Map<String, String> map) {
        return orderAbnormalDao.getOrderAbnormalCnt(map);
    }

    @Override
    public List<Map<String, Object>> findHisOrderAbnormal(Map<String, String> map) {
        return orderAbnormalDao.getHisOrderAbnormal(map);
    }

    @Override
    public Integer findHistOrderAbnormalCnt(Map<String, String> map) {
        return orderAbnormalDao.getHisOrderAbnormalCnt(map);
    }
}
