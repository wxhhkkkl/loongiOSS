package com.plat.dao;

import java.util.List;
import java.util.Map;

public interface ISaasPayChannelDao {

    public int addSaasPayChannel(Map<String, Object> map);
    public int deleteSaasPayChannelById(Map<String, Object> map);
    public int updSaasPayChannel(Map<String, Object> map);

    public int loadSaasPayChannelInfoCnt(Map<String, String> map);
    public List<Map<String, Object>> loadSaasPayChannelInfo(Map<String, String> map);

    public List<Map<String, Object>> findSaasPayChannelExits(Map<String, Object> map);
}
