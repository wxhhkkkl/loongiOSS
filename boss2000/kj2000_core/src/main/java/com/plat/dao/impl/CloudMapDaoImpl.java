package com.plat.dao.impl;

import com.plat.dao.ICloudMapDao;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class CloudMapDaoImpl extends SqlSessionDaoSupport implements ICloudMapDao {

    @Override
    public Map<String, Object> findGDTableId(Map<String,String> map) {
        return this.getSqlSession().selectOne("cloudmap.findTableId",map);
    }

    @Override
    public List<Map<String, Object>> findNeDataToUpdate(Map<String, String> map) {
        return this.getSqlSession().selectList("cloudmap.findNeDataToUpdate",map);
    }

    @Override
    public List<Map<String, Object>> findNeDataToUpload() {
        return this.getSqlSession().selectList("cloudmap.findNeDataToUpload");
    }

    @Override
    public Integer updateNeCloudId(Map<String, String> map) {
        return this.getSqlSession().update("cloudmap.updateNeCloudId",map);
    }

    @Override
    public List<Map<String, Object>> findNetoDeleteInCloud() {
        return this.getSqlSession().selectList("cloudmap.findNetoDeleteInCloud");
    }

    @Override
    public Integer clearGdCloudIdByNeId(Map<String, String> map) {
        return this.getSqlSession().delete("cloudmap.clearGdCloudIdByNeId",map);
    }
}
