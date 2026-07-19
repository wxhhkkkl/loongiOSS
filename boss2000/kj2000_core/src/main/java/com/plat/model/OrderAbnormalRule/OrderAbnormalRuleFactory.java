package com.plat.model.OrderAbnormalRule;

import org.springframework.stereotype.Component;

@Component
public class OrderAbnormalRuleFactory {


    public  AbstractOrderAbnormalRule getOrderRule(String ruleId){
        AbstractOrderAbnormalRule ab = null;
        switch (ruleId){
            case "priceAbnormal":
                ab=new PriceAbnormalRule();
                break;
            case "hierarchyAbnormal":
                ab = new HierarchyAbnormalRule();
                break;
            case "channelAbnormal":
                ab= new ChannelAbnormalRule();
                break;
            case "payAbnormal":
                ab= new PayAbnormalRule();
                break;
            default:
                return null;
        }
        return ab;
    }
}
