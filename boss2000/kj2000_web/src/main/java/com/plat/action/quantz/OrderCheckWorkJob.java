package com.plat.action.quantz;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;

import com.plat.service.plat.IOrderAbnormalService;
import com.plat.util.DateUtil;
import com.plat.util.sys.SysProperty;


public class OrderCheckWorkJob {

    Logger logger = Logger.getLogger(OrderCheckWorkJob.class);

    @Resource
    private IOrderAbnormalService orderAbnormalService;

    public void CheckOrderJob(){
        logger.info("*****内部对账定时任务开始*****");
        String orderCheckPeriod = SysProperty.getInstance().getOrderCheckPeriod();
        long period = Long.parseLong(orderCheckPeriod);
        String starttime="";
        String endtime="";
        Map<String, Object> lastSuccussCheck = orderAbnormalService.findLastSuccussCheck();
        if(lastSuccussCheck!=null){
            Object end_time = lastSuccussCheck.get("end_time");
            String end = end_time.toString();
            logger.info(end);
            Date date = DateUtil.parseDateYmH(end);
            long start = date.getTime()+1000;
            Date startDate = new Date(start);
            starttime=DateUtil.format(startDate);

            endtime=DateUtil.format(startDate,"yyyy-MM-dd 23:59:59");
        }else{
            logger.info("error");
            String yestoday=DateUtil.getYestodayString();
            starttime = yestoday+" 00:00:00";
//            starttime = DateUtil.format(now,"yyyy-MM-dd 00:00:00");
//            endtime=  DateUtil.format(now,"yyyy-MM-dd 23:59:59");
            endtime= yestoday+" 23:59:59";
        }

        Map<String,String> resultmap =new HashMap<>();

//        starttime="2018-12-21 00:00:00";
//        endtime="2019-01-11 00:00:00";
        resultmap.put("start_time",starttime);
        resultmap.put("end_time",endtime);
        Map<String,String> searchmap =new HashMap<>();
        searchmap.put("starttime",starttime);
        searchmap.put("endtime",endtime);
        Date date1=new Date();
        List<Map<String, Object>> payOrder = orderAbnormalService.getPayOrder(searchmap);

        Date date2=new Date();
        Long time1= date2.getTime()-date1.getTime();
        BigDecimal bigtime1 = new BigDecimal(time1);
        resultmap.put("query_time",bigtime1.toPlainString());
        try{
            for (Map<String,Object> order:payOrder) {
                orderAbnormalService.checkPayOrderAbnormal(order);
            }
            Date date3=new Date();
            Long time2=date3.getTime()-date2.getTime();
            BigDecimal bigtime2 = new BigDecimal(time2);
            resultmap.put("check_time",bigtime2.toPlainString());
            resultmap.put("exec_status","1");
        }catch (Exception e){

            logger.error(e);
            resultmap.put("exec_status","0");
        }finally {
            resultmap.put("query_cnt",Integer.toString(payOrder.size()));
            orderAbnormalService.addCheckConfig(resultmap);
        }
        logger.info("*****内部对账定时任务结束*****");
    }
}
