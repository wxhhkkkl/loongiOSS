package com.plat.service;

import java.util.List;
import java.util.Map;

public interface ICloudMapService {

    public Map<String,Object> findPropertyValue(Map<String,String> map);
    public List<Map<String,Object>> findNeDataToUpload();
    public List<Map<String,Object>> findNeDataToUpdate(Map<String,String> map);
    public String updateNeCloudId(Map<String,String> map);
    public List<Map<String,Object>> findNetoDeleteInCloud();
    public String clearGdCloudIdByNeId(Map<String,String> map);
}
