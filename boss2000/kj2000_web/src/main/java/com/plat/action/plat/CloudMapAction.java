package com.plat.action.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.annotation.Resource;

import net.sf.json.JSONObject;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.service.ICloudMapService;
import com.plat.util.HttpSendUtil;
@Controller
@Scope(value = "prototype")
public class CloudMapAction {

	Logger logger = Logger.getLogger(CloudMapAction.class);
    @Resource
    private ICloudMapService cloudMapServiceimpl;

    private static String tableId="";
    private static String gkey="";
  
    private void init(){
    	if(StringUtils.isBlank(tableId)){
    		tableId = getTableId();
        	gkey = getGkey();
    	}
    	
    }
    public String getTableId(){
        Map<String,String> map = new HashMap<>();
        map.put("property_key","GD_map_tableid");
        if(tableId!=null&&tableId!=""){
            return tableId;
        }else{
            Map<String, Object> tablemap = cloudMapServiceimpl.findPropertyValue(map);
            tableId = (String)tablemap.get("property_value");
            return tableId;
        }

    }
    public String getGkey(){
        Map<String,String> map = new HashMap<>();
        map.put("property_key","GD_map_key");
        if(gkey!=null&&gkey!=""){
            return gkey;
        }else{
            Map<String, Object> tablemap = cloudMapServiceimpl.findPropertyValue(map);
            gkey = (String)tablemap.get("property_value");
            return gkey;
        }
    }
    static ExecutorService service = Executors.newSingleThreadExecutor(); //单一线程
    /**
	 * 异步执行http的POST请求
	 * @param url
	 * @param pararms
	 * @return
	 */
	public void updateCloudMapData( final Map<String, String> pararms) {
		
//		logger.info("云图线程开启");
//		Runnable run = new Runnable() {
//            @Override
//            public void run() {
//            	updateSyncCloudMapData(pararms);
//            }
//        };
//        service.execute(run);
//        logger.info("云图线程结束");
    }


    public void updateSyncCloudMapData(Map<String,String> searchMap){
    	logger.info("开始更新云图");
    	init();
        String param = "key="+gkey+"&tableid="+tableId+"&data=";
        List<Map<String, Object>> neDataToUpdate = cloudMapServiceimpl.findNeDataToUpdate(searchMap);
        for (Map<String,Object> map:neDataToUpdate) {
            String ne_no = map.get("ne_no").toString();
            Object deviceName = map.get("device_name");
            String device_name=deviceName!=null?(String)deviceName:ne_no;
            Object managerPhone= map.get("manager_phone");
            String manager_phone=managerPhone!=null?managerPhone.toString():"";
            Object gpsLat = map.get("gps_lat");
            Object gps_lon = map.get("gps_lon");
            String lat = gpsLat!=null?gpsLat.toString():"";
            String lon = gps_lon!=null? gps_lon.toString():"";
            String _location=lon+","+lat;
            Object gdcloudId = map.get("gdcloud_id");
            String gdcloud_id= gdcloudId!=null?gdcloudId.toString():"";
            Object address_obj = map.get("address");
            String address = address_obj!=null?address_obj.toString():"";
            Object city_name_o = map.get("city_name");
            String city_name=city_name_o!=null?city_name_o.toString():"";
            Object city_id = map.get("city_id");
            Object province_id_o = map.get("province_id");
            String province_id = province_id_o!=null?province_id_o.toString():"0";
            Object province_name_o = map.get("province_name");
            String province_name  = province_name_o!=null?province_name_o.toString():"";
            int i =Integer.parseInt(province_id);

            Object scene_main_img_url_o = map.get("scene_main_img_url");
            String scene_main_img_url=scene_main_img_url_o!=null?scene_main_img_url_o.toString():"";
            Map<String,String> jsonmap = new HashMap<>();
            jsonmap.put("_id",gdcloud_id);
            jsonmap.put("_name",device_name);
            jsonmap.put("_location",_location);
            jsonmap.put("telephone",manager_phone);
            jsonmap.put("_address",address);
            jsonmap.put("ne_no",ne_no);
            if(i==11||i==12||i==31||i==50){
                jsonmap.put("city_name",province_name);
            }else{
                jsonmap.put("city_name",city_name);
            }

            jsonmap.put("type","智能筛查机器人");
//            jsonmap.put("scene_main_img_url",scene_main_img_url);
            JSONObject obj = JSONObject.fromObject(jsonmap);
            String thisParam = param;
            thisParam=thisParam+obj;
            logger.info(thisParam);
            JSONObject jsonObject = HttpSendUtil.sendPostUrl("https://yuntuapi.amap.com/datamanage/data/update", thisParam);
            String status = jsonObject.get("status").toString();
            if("1".equals(status)){
                logger.info("设备"+ne_no+"云图更新成功");
            }else{
                logger.info("设备"+ne_no+"云图更新失败");
                String info = jsonObject.getString("info");
                logger.info(info);
                if(info.equals("_id不存在")){
                    Map<String,String> clearmap = new HashMap<>();
                    clearmap.put("ne_id",map.get("ne_id").toString());
                    String s = cloudMapServiceimpl.clearGdCloudIdByNeId(clearmap);
                    if(s.equals("success")){
                        logger.info("清除ne表中多处的云图id");
                    }
                }
            }
            

        }
        logger.info("更新云图结束");
    }
    public void uploadCloudMapData(){
    	init();
        List<Map<String, Object>> neDataToUpload = cloudMapServiceimpl.findNeDataToUpload();

        String param = "key="+gkey+"&tableid="+tableId+"&data=";

        for (Map<String,Object> map:neDataToUpload) {
            String ne_no = (String) map.get("ne_no");
            Object deviceName = map.get("device_name");
            String device_name= deviceName!=null?(String)deviceName:ne_no;
            Object telePhone = map.get("manager_phone");
            String telephone = telePhone!=null?telePhone.toString():"";
            Object gps_lat = map.get("gps_lat");
            String lat=gps_lat!=null?gps_lat.toString():"";
            Object gps_lon = map.get("gps_lon");
            String lon = gps_lon!=null?gps_lon.toString():"";
            String loaction = lon+","+lat;
            Object neId = map.get("ne_id");
            String ne_id = neId!=null?neId.toString():"";
            Object address_obj = map.get("address");
            Object city_name_o = map.get("city_name");
            String city_name=city_name_o!=null?city_name_o.toString():"";
            String address= address_obj!=null?address_obj.toString():"";
            Object city_id = map.get("city_id");
            Object province_id_o = map.get("province_id");
            String province_id = province_id_o!=null?province_id_o.toString():"";
            Object province_name_o = map.get("province_name");
            String province_name  = province_name_o!=null?province_name_o.toString():"";
            int i =Integer.parseInt(province_id);
            Object scene_main_img_url_o = map.get("scene_main_img_url");
            String scene_main_img_url=scene_main_img_url_o!=null?scene_main_img_url_o.toString():"111";
            Map<String,String> jsonmap = new HashMap<>();
            jsonmap.put("_name",device_name);
            jsonmap.put("_location",loaction);
            jsonmap.put("telephone",telephone);
            jsonmap.put("_address",address);
            jsonmap.put("ne_no",ne_no);
            if(i==11||i==12||i==31||i==50){
                jsonmap.put("city_name",province_name);
            }else{
                jsonmap.put("city_name",city_name);
            }
            jsonmap.put("type","智能筛查机器人");
//            jsonmap.put("scene_main_img_url",scene_main_img_url);
            JSONObject obj = JSONObject.fromObject(jsonmap);
            String thisParam = param;
            thisParam = thisParam+obj;
            logger.info(thisParam);
            JSONObject jsonObject = HttpSendUtil.sendPostUrl("https://yuntuapi.amap.com/datamanage/data/create", thisParam);
            String status = jsonObject.get("status").toString();
            if(status.equals("1")){
                String id = jsonObject.get("_id").toString();
                Map<String,String> upmap = new HashMap<>();
                upmap.put("cloudId",id);
                upmap.put("ne_id",ne_id);
                String msg = cloudMapServiceimpl.updateNeCloudId(upmap);
                logger.info(ne_id+"上传云图成功，添加设备SN="+ne_no+","+msg);

            }else{
                logger.info(ne_no+"上传云图失败");
                logger.info(jsonObject.get("info"));
            }

        }
    }

    public void clearCloudMapData(){
    	init();
        List<Map<String, Object>> netoDeleteInCloud = cloudMapServiceimpl.findNetoDeleteInCloud();
        String ids="";
        String ne_ids="";
        logger.info(netoDeleteInCloud);
        for (Map<String,Object> map:netoDeleteInCloud) {
            String hierarchy = map.get("hierarchy").toString();
            if(!hierarchy.startsWith(",0,1,")&&!hierarchy.startsWith(",0,6,")){
                String gdcloud_id = map.get("gdcloud_id").toString();
                String ne_id = map.get("ne_id").toString();
                ids+=gdcloud_id+",";
                ne_ids+=ne_id+",";
            }
        }
        if(StringUtils.isBlank(ids)){
        	logger.info("待清理云图数据为0条");
        	return;
        }
        
        String param = "key="+gkey+"&tableid="+tableId+"&ids=";
        Map<String,String> jsonmap = new HashMap<>();
        logger.info(ne_ids);
//        jsonmap.put("ids",ids.substring(0,ids.length()-1));
//        JSONObject obj = JSONObject.fromObject(jsonmap);
        String thisParam = param;
        thisParam = thisParam+ids.substring(0,ids.length()-1);
        logger.info(thisParam);
        JSONObject jsonObject = HttpSendUtil.sendPostUrl("https://yuntuapi.amap.com/datamanage/data/delete",thisParam);
        String status = jsonObject.get("status").toString();
        if(status.equals("1")){

            Map<String,String> upmap = new HashMap<>();
            upmap.put("ne_id",ne_ids.substring(0,ne_ids.length()-1));
            String msg = cloudMapServiceimpl.clearGdCloudIdByNeId(upmap);
            logger.info("清除云图上多余数据结束");

        }else{
            logger.info("清除云图上多余数据出错");
            logger.info(jsonObject.get("info"));
        }
    }
	
}
