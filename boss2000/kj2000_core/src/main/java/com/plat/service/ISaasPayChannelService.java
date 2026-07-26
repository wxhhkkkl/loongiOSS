package com.plat.service;

import java.util.List;
import java.util.Map;

public interface ISaasPayChannelService {

    public int findSaasPayChannelCnt(Map<String, String> map);

    public List<Map<String, Object>> findSaasPayChannelBySearch(Map<String, String> map);

    public String addSaasPayChannel(Map<String,Object> map);

    public String updateSaasPayChannel(Map<String,Object> map);

    public String deletePayChannelById(Map<String, Object> map);

    public List<Map<String, Object>> findSaasPayChannelExists(Map<String, Object> map);
}
