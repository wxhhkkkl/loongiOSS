package com.plat.action.quantz;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;

import com.plat.action.plat.CloudMapAction;
import com.plat.util.sys.SysProperty;

public class CloudMapWorkJob {

    Logger logger = Logger.getLogger(CloudMapWorkJob.class);


    @Resource
    private CloudMapAction cloudMapAction;

    private String tableId="";
    private String gkey="";

    private String getLimitDate(){
        Date now = new Date();
        long time = now.getTime();
        Long searchDate = time-1000*60*60*24;
        DateFormat format= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String limitTime = format.format(new Date(searchDate));
        return limitTime;
    }
    public void cloudMapJob(){
        try{
            logger.info("云图清理开始");
            cloudMapAction.clearCloudMapData();
            logger.info("云图清理结束");
        }catch(Exception e){
            logger.error(e);
        }

        try{
            logger.info("云图数据更新开始");
            Map<String,String> searchMap = new HashMap<>();
            String limitDate = getLimitDate();
            if(!SysProperty.getInstance().getGdSwtich().equals("true")){
                searchMap.put("time",limitDate);
            }
            cloudMapAction.updateSyncCloudMapData(searchMap);
            logger.info("云图数据更新结束");
        }catch(Exception e){
            logger.error(e);
        }
        logger.info("-------------------------------");
        try{
            logger.info("云图数据上传开始");
            cloudMapAction.uploadCloudMapData();
            logger.info("云图数据上传结束");
        }catch (Exception e){
            logger.error(e);
        }

    }


  




}
