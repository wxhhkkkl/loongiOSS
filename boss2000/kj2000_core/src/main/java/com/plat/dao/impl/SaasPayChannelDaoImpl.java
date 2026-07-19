package com.plat.dao.impl;

import com.plat.dao.ISaasPayChannelDao;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Map;

@Repository
public class SaasPayChannelDaoImpl extends SqlSessionDaoSupport implements ISaasPayChannelDao {

    private Logger logger = LoggerFactory.getLogger(SaasPayChannelDaoImpl.class);
    @Override
    public int addSaasPayChannel(Map<String, Object> saasPayChannelmap) {
        int rows = 0;
        try {
            rows = this.getSqlSession().insert("saasPayChannel.addSaasPayChannel", saasPayChannelmap);
        } catch (Exception e) {
            rows = 0;
            logger.error("===========SaasPayChannelDaoImpl addSaasPayChannel  is exception," + saasPayChannelmap, e);
        }
        return rows;
    }

    @Override
    public int deleteSaasPayChannelById(Map<String, Object> saasPayChannelmap) {
        int rows = 0;
        try {
            rows = this.getSqlSession().delete("saasPayChannel.deleteSaasPayChannelById", saasPayChannelmap);
        } catch (Exception e) {
            rows = 0;
            logger.error("===========SaasPayChannelDaoImpl deleteSaasPayChannelById  is exception," + saasPayChannelmap, e);
        }
        return rows;
    }

    @Override
    public int updSaasPayChannel(Map<String, Object> saasPayChannelmap) {
        int rows = 0;
        try {
            rows = this.getSqlSession().update("saasPayChannel.updSaasPayChannel", saasPayChannelmap);
        } catch (Exception e) {
            rows = 0;
            logger.error("===========SaasPayChannelDaoImpl updSaasPayChannel  is exception," + saasPayChannelmap, e);
        }
        return rows;
    }

    @Override
    public int loadSaasPayChannelInfoCnt(Map<String, String> map) {

        return this.getSqlSession().selectOne("saasPayChannel.loadSaasPayChannelInfoCnt", map);
    }

    @Override
    public List<Map<String, Object>> loadSaasPayChannelInfo(Map<String, String> map) {
        return this.getSqlSession().selectList("saasPayChannel.loadSaasPayChannelInfo", map);
    }

    @Override
    public List<Map<String, Object>> findSaasPayChannelExits(Map<String, Object> map) {
        return this.getSqlSession().selectList("saasPayChannel.isExitsChannel",map);
    }
}
