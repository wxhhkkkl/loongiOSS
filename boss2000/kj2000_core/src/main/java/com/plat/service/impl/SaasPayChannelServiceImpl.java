package com.plat.service.impl;

import com.plat.dao.ISaasPayChannelDao;
import com.plat.service.ISaasPayChannelService;

import java.util.List;
import java.util.Map;

import com.plat.util.Common;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SaasPayChannelServiceImpl implements ISaasPayChannelService {

    private Logger logger= LoggerFactory.getLogger(SaasPayChannelServiceImpl.class);
    @Resource
    private ISaasPayChannelDao saasPayChannelDao;


    @Override
    public int findSaasPayChannelCnt(Map<String, String> map) {
        return saasPayChannelDao.loadSaasPayChannelInfoCnt(map);
    }

    @Override
    public List<Map<String, Object>> findSaasPayChannelBySearch(Map<String, String> map) {

        return saasPayChannelDao.loadSaasPayChannelInfo(map);
    }

    @Override
    public String addSaasPayChannel(Map<String, Object> map) {
        int rowcpy = saasPayChannelDao.addSaasPayChannel(map);
        return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
    }

    @Override
    public String updateSaasPayChannel(Map<String, Object> map) {
        int rowcpy = saasPayChannelDao.updSaasPayChannel(map);
        return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
    }

    @Override
    public String deletePayChannelById(Map<String, Object> map) {
        int rowcpy = saasPayChannelDao.deleteSaasPayChannelById(map);
        return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
    }

    @Override
    public List<Map<String, Object>> findSaasPayChannelExists(Map<String, Object> map) {
        return saasPayChannelDao.findSaasPayChannelExits(map);
    }
}
