package com.plat.model.OrderAbnormalRule;

import java.util.HashMap;
import java.util.Map;

import com.plat.service.impl.plat.OrderAbnormalRuleServiceImpl;
import com.plat.service.impl.plat.PayChannelServiceImpl;
import com.plat.service.plat.IOrderAbnormalRuleService;
import com.plat.service.plat.IPayChannelService;
import com.plat.util.AppContextAware;


public class PayAbnormalRule extends AbstractOrderAbnormalRule {


    private IOrderAbnormalRuleService orderAbnormalRuleService;
    private IPayChannelService payChannelService;
    public PayAbnormalRule() {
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
        String hierarchy = map.get("hierarchy").toString();
        String pay_type = map.get("pay_type").toString();
        int type=Integer.parseInt(pay_type);
        if(type==2||type==4||type==6){
            return;
        }
        String pay_channel_id = map.get("pay_channel_id").toString();
        Map<String,String> orderChannel =channelCacheMap.get(pay_channel_id);
        String saas_name1 = orderChannel.get("saas_name");
        String saas_id1 = orderChannel.get("saas_id");
        String saasname1="";
        String saasname2="";
        Map<String,String> result = findChannelByhierarchy(hierarchy,saas_id1,pay_channel_id);
        Map<String,String> rulemap=new HashMap<>();
        String result1 = result.get("result");
        if(result1.equals("true")){
            return;
        }else{
            String saas_id2 = result.get("saasId");
            if(!"".equals(saas_id2)){
                saasname2=result.get("saas_name");
                saasname1=saas_name1;
                int saas1=Integer.parseInt(saas_id1);
                int saas2=Integer.parseInt(saas_id2);
                boolean f1 =(saas1==1||saas1==12);
                boolean f2 =(saas2==1||saas2==12);
                if(f1&&f2){
                    rulemap=orderAbnormalRuleMap.get("405");
                }
                if(f1&&!f2){
                    rulemap=orderAbnormalRuleMap.get("402");
                }
                if(!f1&&f2){
                    rulemap=orderAbnormalRuleMap.get("401");
                }
                if(!f1&&!f2){
                    rulemap=orderAbnormalRuleMap.get("403");
                }
            }else{
                rulemap = orderAbnormalRuleMap.get("404");
            }
        }
        if(rulemap!=null){
            map.put("check_rule_id",rulemap.get("check_rule_id"));
            map.put("check_rule_name",rulemap.get("check_rule_name"));
            map.put("check_rule_msg",saasname2+rulemap.get("check_rule_msg")+saasname1);
        }

    }

    private Map<String,String> findChannelByhierarchy(String hierarchy,String saas_id,String channel_id){
        String[] split = hierarchy.substring(1, hierarchy.length() - 1).split(",");
        String saasId="";
        String saas_name="";
        String ab = "false";
        loop:for(int i=1;i<split.length+1;i++){
            int j=split.length-i;
            String cid=split[j];
            if(i==1&&deviceChannelCacheList.size()>0){
                String channel="";
                for (Map<String,Object> map:deviceChannelCacheList) {

                    String ne_id = map.get("ne_id").toString();
                    if(ne_id.equals(cid)){
                        channel+=map.get("pay_channel_id").toString()+",";
                    }
                }
                if(!channel.equals("")){
                    if(channel.contains(channel_id)){
                        ab="true";
                    }else{
                        String[] split1 = channel.substring(0, channel.length() - 1).split(",");
                        Map<String, String> stringStringMap = channelCacheMap.get(split1[0]);
                        saasId = stringStringMap.get("saas_id");
                        saas_name=stringStringMap.get("saas_name");
                    }
                    break loop;
                }
            }else{
                for (Map<String,Object> map:saasCacheList) {
                    String company_id = map.get("company_id").toString();
                    if(cid.equals(company_id)){
                        saasId=map.get("saas_id").toString();
                        if(saas_id.equals(saasId)){
                            ab="true";
                        }else{
                            saas_name=map.get("saas_name").toString();
                        }
                        break loop;
                    }
                }
            }
        }
        Map<String,String> result = new HashMap<>();
        result.put("saasId",saasId);
        result.put("saas_name",saas_name);
        result.put("result",ab);
        return result;
    }
}
