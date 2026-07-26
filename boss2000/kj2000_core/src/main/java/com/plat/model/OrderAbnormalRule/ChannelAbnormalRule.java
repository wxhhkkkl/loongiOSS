package com.plat.model.OrderAbnormalRule;

import java.util.Map;

import com.plat.service.impl.plat.OrderAbnormalRuleServiceImpl;
import com.plat.service.impl.plat.PayChannelServiceImpl;
import com.plat.service.plat.IOrderAbnormalRuleService;
import com.plat.service.plat.IPayChannelService;
import com.plat.util.AppContextAware;


public class ChannelAbnormalRule extends AbstractOrderAbnormalRule {

    private IPayChannelService payChannelService;
    private IOrderAbnormalRuleService orderAbnormalRuleService;

    public ChannelAbnormalRule(){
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
        Object pay_channel_id_o = map.get("pay_channel_id");
        String pay_channel_id=pay_channel_id_o!=null?pay_channel_id_o.toString():"";
        Map<String,String> rulemap = null;
        if(pay_channel_id!=null&&pay_channel_id!=""){
            Map<String, String> channelMap = channelCacheMap.get(pay_channel_id);
            if(channelMap==null){
             rulemap = orderAbnormalRuleMap.get("302");
            }
        }else{
            rulemap = orderAbnormalRuleMap.get("301");
        }
        if(rulemap!=null){
            map.put("check_rule_id",rulemap.get("check_rule_id"));
            map.put("check_rule_name",rulemap.get("check_rule_name"));
            map.put("check_rule_msg",rulemap.get("check_rule_msg"));
        }

    }
}
