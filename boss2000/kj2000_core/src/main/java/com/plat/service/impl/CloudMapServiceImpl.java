package com.plat.service.impl;

import com.plat.dao.ICloudMapDao;
import com.plat.service.ICloudMapService;
import com.plat.util.Common;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class CloudMapServiceImpl implements ICloudMapService {

    @Resource
    private ICloudMapDao cloudMapDaoimpl;

    @Override
    public Map<String, Object> findPropertyValue(Map<String,String> map) {
        return cloudMapDaoimpl.findGDTableId(map);
    }

    @Override
    public List<Map<String, Object>> findNeDataToUpload() {
        return cloudMapDaoimpl.findNeDataToUpload();
    }

    @Override
    public List<Map<String, Object>> findNeDataToUpdate(Map<String, String> map) {
        return cloudMapDaoimpl.findNeDataToUpdate(map);
    }

    @Override
    public List<Map<String, Object>> findNetoDeleteInCloud() {
        return cloudMapDaoimpl.findNetoDeleteInCloud();
    }

    @Override
    public String clearGdCloudIdByNeId(Map<String, String> map) {
        Integer rows = cloudMapDaoimpl.clearGdCloudIdByNeId(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }

    @Override
    public String updateNeCloudId(Map<String, String> map) {
        Integer rows = cloudMapDaoimpl.updateNeCloudId(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }
}
