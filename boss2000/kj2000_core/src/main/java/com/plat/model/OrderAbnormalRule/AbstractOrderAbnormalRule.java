package com.plat.model.OrderAbnormalRule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.plat.service.plat.IOrderAbnormalRuleService;
import com.plat.service.plat.IPayChannelService;


public abstract class AbstractOrderAbnormalRule {


    protected static Map<String,Map<String,String>> orderAbnormalRuleMap =new HashMap<>();

    protected static Map<String,Map<String,String>> channelCacheMap = new HashMap<>();

    protected static List<Map<String,Object>> channelCacheList = new ArrayList<>();

    protected static List<Map<String,Object>> deviceChannelCacheList = new ArrayList<>();

    protected static List<Map<String,Object>> saasCacheList = new ArrayList<>();

    protected abstract  IPayChannelService getPayChannelService();
    protected  abstract  IOrderAbnormalRuleService getOrderAbnormalRuleService();

    public abstract void execute(Map<String,Object> map);


    protected  void init(){

        if(channelCacheList.size()<1) {

            List<Map<String, Object>> allOrderAbnormalRules = getOrderAbnormalRuleService().getAllOrderAbnormalRules();
            for (Map<String, Object> map : allOrderAbnormalRules) {
                Map<String, String> addmap = new HashMap<>();
                Set<Map.Entry<String, Object>> entries = map.entrySet();
                String outkey = "";
                for (Map.Entry<String, Object> entry : entries) {
                    String key = entry.getKey();
                    String value = entry.getValue().toString();
                    if (key.equals("check_rule_id")) {
                        outkey = value;
                    }
                    addmap.put(key, value);
                }
                orderAbnormalRuleMap.put(outkey, addmap);
            }
            List<Map<String, Object>> devicePayChannel = getPayChannelService().getDevicePayChannel();
            deviceChannelCacheList=devicePayChannel;

            saasCacheList=getPayChannelService().findAllSaasInfo();


            List<Map<String, Object>> allPayChennel = getPayChannelService().getAllPayChannels();
            channelCacheList = allPayChennel;
            for (Map<String, Object> map : allPayChennel) {
                String outkey = "";
                Map<String, String> addmap = new HashMap<>();
                Set<Map.Entry<String, Object>> entries = map.entrySet();
                for (Map.Entry<String, Object> entry : entries) {
                    String key = entry.getKey();
                    String value = entry.getValue().toString();
                    if (key.equals("pay_channel_id")) {
                        outkey = value;
                    }
                    addmap.put(key, value);
                }
                channelCacheMap.put(outkey, addmap);
            }
        }


    }
}
