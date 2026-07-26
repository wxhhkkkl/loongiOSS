package com.plat.model.OrderAbnormalRule;

import java.util.Map;

import com.plat.service.impl.plat.OrderAbnormalRuleServiceImpl;
import com.plat.service.impl.plat.PayChannelServiceImpl;
import com.plat.service.plat.IOrderAbnormalRuleService;
import com.plat.service.plat.IPayChannelService;
import com.plat.util.AppContextAware;


public class HierarchyAbnormalRule extends AbstractOrderAbnormalRule {


    private IOrderAbnormalRuleService orderAbnormalRuleService;
    private IPayChannelService payChannelService;

    public HierarchyAbnormalRule() {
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
        Object hierarchy_o = map.get("hierarchy");
        Map<String,String> rulemap=null;
        if(hierarchy_o!=null){
            String hierarchy = hierarchy_o.toString();
            if(hierarchy.length()>2) {
                String[] split = hierarchy.substring(1, hierarchy.length() - 1).split(",");
                String device_id = map.get("device_id").toString();
                if (device_id == null || device_id == "" || !device_id.equals(split[split.length - 1])) {
                    rulemap = orderAbnormalRuleMap.get("202");
                } else {
                    String company_id = map.get("dept_id").toString();
                    if (company_id == null || company_id == "" || !company_id.equals(split[split.length - 2])) {
                        rulemap = orderAbnormalRuleMap.get("203");
                    } else {
                        if (hierarchy.startsWith(",0,3,")) {
                            rulemap = orderAbnormalRuleMap.get("204");
                        }
                    }
                }
            }else{
                rulemap=orderAbnormalRuleMap.get("201");
            }
        }else{
            rulemap=orderAbnormalRuleMap.get("201");
        }
        if(rulemap!=null){
            map.put("check_rule_id",rulemap.get("check_rule_id"));
            map.put("check_rule_name",rulemap.get("check_rule_name"));
            map.put("check_rule_msg",rulemap.get("check_rule_msg"));
        }
    }
}
