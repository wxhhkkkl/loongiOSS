package com.plat.model.OrderAbnormalRule;

import java.util.Map;

import com.plat.service.impl.plat.OrderAbnormalRuleServiceImpl;
import com.plat.service.impl.plat.PayChannelServiceImpl;
import com.plat.service.plat.IOrderAbnormalRuleService;
import com.plat.service.plat.IPayChannelService;
import com.plat.util.AppContextAware;

public class PriceAbnormalRule extends AbstractOrderAbnormalRule {

    private IOrderAbnormalRuleService orderAbnormalRuleService;
    private IPayChannelService payChannelService;
    public PriceAbnormalRule() {
        init();
    }
    protected  IOrderAbnormalRuleService getOrderAbnormalRuleService(){
        return AppContextAware.getBean(OrderAbnormalRuleServiceImpl.class);
    }
    protected IPayChannelService getPayChannelService(){
        return AppContextAware.getBean(PayChannelServiceImpl.class);
    }
    @Override
    public void execute(Map<String, Object> map) {
        String pay_type = map.get("pay_type").toString();
        Object pay_price_o = map.get("pay_price").toString();
        Map<String, String> rulemap=null;
        if(pay_price_o!=null){
            double pay_price =Double.parseDouble(pay_price_o.toString());
            if(pay_price!=0){
                if("2".equals(pay_type)){
                    rulemap = orderAbnormalRuleMap.get("104");
                }else if("3".equals(pay_type)){
                    rulemap = orderAbnormalRuleMap.get("101");
                }else if("4".equals(pay_type)){
                    rulemap = orderAbnormalRuleMap.get("103");
                }else if("6".equals(pay_type)){
                    rulemap = orderAbnormalRuleMap.get("102");
                }
            }
        }else{
            if("2".equals(pay_type)){
                rulemap = orderAbnormalRuleMap.get("104");
            }else if("3".equals(pay_type)){
                rulemap = orderAbnormalRuleMap.get("101");
            }else if("4".equals(pay_type)){
                rulemap = orderAbnormalRuleMap.get("103");
            }else if("6".equals(pay_type)){
                rulemap = orderAbnormalRuleMap.get("102");
            }
        }

        if(rulemap!=null){
            map.put("check_rule_id",rulemap.get("check_rule_id"));
            map.put("check_rule_name",rulemap.get("check_rule_name"));
            map.put("check_rule_msg",rulemap.get("check_rule_msg"));
        }
    }
}
