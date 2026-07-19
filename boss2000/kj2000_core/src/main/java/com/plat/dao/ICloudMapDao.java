package com.plat.dao;

import java.util.List;
import java.util.Map;

public interface ICloudMapDao {

    public Map<String,Object> findGDTableId(Map<String,String> map);
    public List<Map<String,Object>> findNeDataToUpdate(Map<String,String> map);
    public List<Map<String,Object>> findNeDataToUpload();
    public Integer updateNeCloudId(Map<String,String> map);
    public List<Map<String,Object>> findNetoDeleteInCloud();
    public Integer clearGdCloudIdByNeId(Map<String,String> map);
}


