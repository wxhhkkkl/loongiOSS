package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface IPayChannelService {
    List<Map<String,Object>> getAllPayChannels();
    List<Map<String,Object>> getDevicePayChannel();
    List<Map<String,Object>> findAllSaasInfo();
}
