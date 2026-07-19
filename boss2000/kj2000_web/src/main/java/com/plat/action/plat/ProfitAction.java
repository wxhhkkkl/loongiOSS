package com.plat.action.plat;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFHeader;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.struts2.ServletActionContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.IDeviceService;
import com.plat.service.IOrgUserService;
import com.plat.service.IProfitService;
import com.plat.service.IStatMgrService;
import com.plat.util.AreaUtil;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;
import com.plat.util.DateUtil;
import com.plat.util.XTBMUtil;


@Controller
@Scope(value = "prototype")
public class ProfitAction extends BaseAction {
    private Logger logger = Logger.getLogger(ProfitAction.class);
    @Resource
	private IOrgUserService orgUserService;
    @Resource
    IProfitService profitserviceImpl;
    @Resource
    IOrgUserDao orgUserDaoImpl;
    @Resource
    IDeviceService deviceService;
    @Resource
	private IOrgUserService orgUserservice;
    @Resource
	private IStatMgrService statService; 
    @Resource
	private AreaUtil areaUtil;
    @Resource
	private XTBMUtil xTBMUtil;
    public void findFeeSplitRule(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        Map<String,String> searchMap = new HashMap<String,String>();
        searchMap.put("company_id",company_id);
        List<Map<String, Object>> feeSplitRule = profitserviceImpl.findFeeSplitRule(searchMap);
        Integer count = profitserviceImpl.findFeeSplitRuleCnt(searchMap);
        this.returnJsonData(feeSplitRule,count);
    }


    public void addFeeSplitRule(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        Object userId = session.getAttribute("userId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String user_id = userId!=null?userId.toString():"";
        String rule_name = request.getParameter("rule_name");
        String rule_type = request.getParameter("rule_type");
        String rule_value = request.getParameter("rule_value");
        String rule_para = request.getParameter("rule_para");
        String create_date = DateUtil.getCurrentTime();
        Map<String,String> map = new HashMap<>();
        map.put("company_id",company_id);
        map.put("rule_name",rule_name);
        map.put("rule_type",rule_type);
        map.put("rule_value",rule_value);
        if(!rule_para.equals("0")){
            map.put("rule_para1",rule_para);
        }
        map.put("enable_status","1");
        map.put("create_by",user_id);
        map.put("create_date",create_date);
        String msg = profitserviceImpl.insertFeeSplitRule(map);
        this.returnSuccess(msg);

    }

    public void checkRuleUserOrNot(){
        HttpServletRequest request = this.getHttpServletRequest();
        String rule_id = request.getParameter("rule_id");
        Map<String,String> map = new HashMap<>();
        map.put("rule_id",rule_id);
        Integer count = profitserviceImpl.checkRuleUserOrNot(map);
        this.returnSuccess(count.toString());
    }

    public void updateFeeSplitRule(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String rule_id = request.getParameter("rule_id");
        String rule_name = request.getParameter("rule_name");
        String rule_type = request.getParameter("rule_type");
        String rule_value = request.getParameter("rule_value");
        String rule_para = request.getParameter("rule_para");
        Map<String,String> map = new HashMap<>();
        map.put("rule_id",rule_id);
        map.put("rule_name",rule_name);
        map.put("rule_type",rule_type);
        map.put("rule_value",rule_value);
        map.put("update_by",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_date",time);
        if(!rule_para.equals("0")){
            map.put("rule_para1",rule_para);
        }
        String msg = profitserviceImpl.updateFeeSplitRule(map);
        this.returnSuccess(msg);
    }

    
    
    /**
     *   广告 -
     *   状态开关 cl
     */
    public void updGoodsEnableStatus(){
    	HttpServletRequest request = this.getHttpServletRequest();
    	HttpSession session = request.getSession();
    	Object userId = session.getAttribute("userId");
    	String user_id = userId!=null?userId.toString():"";
    	String goods_id = request.getParameter("goods_id");
    	String enable_status = request.getParameter("enable_status");
    	Map<String,String> map = new HashMap<>();
    	map.put("goods_id",goods_id);
    	map.put("enable_status",enable_status);
    	map.put("update_user",user_id);
    	String time = DateUtil.getCurrentTime();
    	map.put("update_time",time);
    	String msg = profitserviceImpl.updGoodsEnableStatus(map);
    	this.returnSuccess(msg);
    }
    
    /**
     *   广告 -
     *   删除广告及策略 cl
     */
    public void delBannerById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String banner_id = request.getParameter("banner_id");
        Map<String,String> map = new HashMap<>();
        map.put("banner_id",banner_id);
        String msg = profitserviceImpl.delBannerById(map);
        String msg2 = profitserviceImpl.delBannerResById(map);
        this.returnSuccess(msg);
    }
    
    /**
     *   广告 -
     *   删除广告及策略 cl
     */
    public void delgoodsById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String goods_id = request.getParameter("goods_id");
        Map<String,String> map = new HashMap<>();
        map.put("goods_id",goods_id);
        String msg = profitserviceImpl.delGoodsById(map);
        String msg2 = profitserviceImpl.delGoodsResById(map);
        this.returnSuccess(msg);
    }
    
    /**
     *   商品-
     *   只删除策略 
     */
    public void delgoodsResById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String goods_res_id = request.getParameter("goods_res_id");
        Map<String,String> map = new HashMap<>();
        map.put("goods_res_id",goods_res_id);
        String msg = profitserviceImpl.delrGoodsResById(map);
        this.returnSuccess(msg);
    }
    
    
    /**
     *   广告 -
     *   只删除策略 
     */
    public void delBannerResById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String banner_res_id = request.getParameter("banner_res_id");
        Map<String,String> map = new HashMap<>();
        map.put("banner_res_id",banner_res_id);
        String msg = profitserviceImpl.delrBannerResById(map);
        this.returnSuccess(msg);
    }
    
    public void delRuleById(){
        HttpServletRequest request = this.getHttpServletRequest();
        String rule_id = request.getParameter("rule_id");
        Map<String,String> map = new HashMap<>();
        map.put("rule_id",rule_id);
        String msg = profitserviceImpl.delRuleById(map);
        this.returnSuccess(msg);
    }

    public void switchStatus(){
        HttpServletRequest request = this.getHttpServletRequest();
        String rule_id = request.getParameter("rule_id");
        String enable_status_f = request.getParameter("enable_status");
        String enable_status_l=enable_status_f.equals("0")?"1":"0";
        Map<String,String> map = new HashMap<>();
        map.put("rule_id",rule_id);
        map.put("enable_status",enable_status_l);
        String msg = profitserviceImpl.switchStatus(map);
        this.returnSuccess(msg);

    }
    public void findNeAndRule(){
        Map<String, String> map = getFindRuleAnNeMap();
        List<Map<String, Object>> returnlist = profitserviceImpl.findNeAndRule(map);
        Integer count = profitserviceImpl.findNeAndRuleCnt(map);
        List<Map<String, Object>> listToShow = transListToShow(returnlist);
        this.returnJsonData(listToShow,count);
    }

    public void findRuleByCompany(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        Map<String,String> map = new HashMap<>();
        map.put("company_id",company_id);
        List<Map<String, Object>> returnList = profitserviceImpl.findRuleByCompany(map);
        this.returnJsonDataNoCount(returnList);
    }

    public void findRuleSelectByCompany(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        Map<String,String> map = new HashMap<>();
        map.put("company_id",company_id);
        List<Map<String, Object>> returnList = profitserviceImpl.findRuleByCompany(map);
        Map<String,Object> addmap = new HashMap<>();
        addmap.put("rule_id",0);
        addmap.put("rule_detail","未设置");
        returnList.add(addmap);
        this.returnJsonDataNoCount(returnList);
    }
    public void setRuleForNe(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String create_by = userId!=null?userId.toString():"";
        String create_date = DateUtil.getCurrentTime();
        String ne_ids = request.getParameter("ne_ids");
        String company_id = session.getAttribute("u_companyId").toString();
        String rule_id = request.getParameter("rule_id_s");
//        String[] ne_idss = ne_ids.split(",");
//        Map<String, Object> checkresult = profitserviceImpl.checkRuleForNe(ne_idss, rule_id);
//        String check = checkresult.get("flag").toString();
//        if(check.equals("-1")){
//            List<String> list = (List<String>)checkresult.get("list");
//            String r="";
//            for (String ne_id: list) {
//                Map<String, Object> neByNeId = deviceService.findNeByNeId(ne_id);
//                String ne_no = neByNeId.get("ne_no").toString();
//                r +=ne_no+",";
//            }
//            r.substring(0,r.length()-1);
//
//            this.returnSuccess("设备"+r+"配置新的分润规则会导致总分润额超出套餐价格，此次操作失败");
//            return;
//        }else if(check.equals("0")){
//            String msg = checkresult.get("msg").toString();
//            this.returnSuccess(msg);
//            return;
//        }
//        for (String ne_id:ne_idss) {
//            Map<String,String> delmap = new HashMap<>();
//            delmap.put("ne_id",ne_id);
//            delmap.put("company_id",company_id);
//            profitserviceImpl.delAlterNeRule(delmap);
//        }
        Map<String,String> inmap = new HashMap<>();
        inmap.put("ne_ids",ne_ids);
        inmap.put("company_id",company_id);
        inmap.put("rule_id",rule_id);
        inmap.put("create_by",create_by);
        inmap.put("create_date",create_date);

        String msg = profitserviceImpl.setRuleForNe(inmap);
        this.returnSuccess(msg);
    }

    public List<Map<String,Object>> transListToShow(List<Map<String,Object>> returnlist){

        DecimalFormat df=new DecimalFormat("######.##");
        for (Map<String,Object> cmap:returnlist) {
            Object rule_type = cmap.get("rule_type");
            if(rule_type!=null){
                Integer type = Integer.valueOf(rule_type.toString());
                double value = Double.valueOf(cmap.get("rule_value").toString());
                double price=0;
                if(cmap.get("price")!=null){
                    price = Double.parseDouble(cmap.get("price").toString());
                }
                if(type==1){
                    cmap.put("profit","本级分润"+value+"%");
                    cmap.put("income",df.format(price*value*0.01));
                }else if(type==2){
                    cmap.put("profit","本级分润"+value+"元/条");
                    cmap.put("income",price==0?0:value);
                }else if(type==3){
                    double para = Double.parseDouble(cmap.get("rule_para1").toString());
                    cmap.put("profit",para+"元以内本级分润"+value+"%,超出部分不参与分润");
                    cmap.put("income",df.format(price==0?0:(price>=para?para*value*0.01:price*value*0.01)));
                }
            }else{
                cmap.put("profit","未设置分润规则");
                cmap.put("income","0");
            }

        }
        return returnlist;
    }

    public Map<String,String> getFindRuleAnNeMap(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String companyId = request.getParameter("companyId");
        String company_id_s="";
        if(companyId!=null&&companyId!=""){
            company_id_s=companyId;
        }else{
            company_id_s=company_id;
        }
        Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(company_id_s);
        Object hierarchy = orginfo.get("hierarchy");
        String ne_no = request.getParameter("ne_no");
        String rule_id = request.getParameter("rule_id");
        String start = request.getParameter("start");
        String limit = request.getParameter("limit");
        String company_name = request.getParameter("company_name");
        Map<String,String> map= new HashMap<>();
        map.put("hierarchy",hierarchy.toString());
        map.put("ne_no",ne_no);
        map.put("company_name",company_name);
        map.put("rule_id",rule_id);
        map.put("start",start);
        map.put("limit",limit);
        map.put("company_id",company_id);
        return map;
    }

    public void findNeAndRuleDC(){
        Map<String, String> map = getFindRuleAnNeMap();
        String ne_no = map.get("ne_no");
        map.put("ne_no",encodeString(ne_no));
        map.put("limit","66350");
        List<Map<String, Object>> mapList = profitserviceImpl.findNeAndRule(map);
        List<Map<String, Object>> listToShow = transListToShow(mapList);
        String[] columnNames = {"一级组织","组织","设备SN","别名","分润","单价","应收"};
        String[] columnFields = {"first_company_name","company_name","ne_no","device_name","profit","price","income"};
        String[] mergeFields ={""};
        String[] hiddenFields = {""};
        this.returnExcel(listToShow, columnNames, columnFields,mergeFields, hiddenFields,
                3, 1, "设备分润规则配置详情", "列表", "信息");
    }

    public void findAllCheckData(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String companyId = request.getParameter("company_id");
        String company_id_s="";
        if(companyId!=null&&companyId!=""){
            company_id_s=companyId;
        }else{
            company_id_s=company_id;
        }
        Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(company_id_s);
        Object hierarchy = orginfo.get("hierarchy");
        String ne_no = request.getParameter("ne_no");
        String rule_id = request.getParameter("rule_id");
        String company_name = request.getParameter("company_name");
        Map<String,String> map= new HashMap<>();
        map.put("hierarchy",hierarchy.toString());
        map.put("ne_no",ne_no);
        map.put("rule_id",rule_id);
        map.put("company_name",company_name);
        map.put("company_id",company_id);
        List<Map<String, Object>> allCheckData = profitserviceImpl.findAllCheckData(map);
        this.returnJsonDataNoCount(allCheckData);
    }

    public void findStartTime(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String company_id = request.getParameter("company_id");
        Object u_companyId = session.getAttribute("u_companyId");
        String o_company_id = u_companyId!=null?u_companyId.toString():"";
        Map<String,String> searchmap = new HashMap<>();
        searchmap.put("company_id",company_id);
        searchmap.put("o_company_id",o_company_id);
        Map<String, Object> lastSettleTime =new HashMap<>();
        List<Map<String, Object>> lastSettleTime1 = profitserviceImpl.findLastSettleTime(searchmap);
        if(lastSettleTime1.size()>0){
            if(lastSettleTime1.size()==1){
                Map<String, Object> map = lastSettleTime1.get(0);
                String end_date = map.get("end_date").toString();
                long time = DateUtil.parseDateYmH(end_date).getTime()+1000;
                long time1 = DateUtil.parseDateYmH("2018-10-01 00:00:00").getTime();
                if(time1>=time){
                    time=time1;
                }
                String endtime =DateUtil.format(new Date(time));
                lastSettleTime.put("endtime",endtime);
            }
        }else{
            String endtime = "2018-10-01 00:00:00";
            lastSettleTime.put("endtime",endtime);
        }
        this.returnObjectToJSON(lastSettleTime);
    }

    public List<Map<String,Object>> formatRule(List<Map<String,Object>> returnlist){
        DecimalFormat df=new DecimalFormat("######.##");
        for (Map<String,Object> cmap:returnlist) {
            Object rule_type = cmap.get("rule_type");
            if(rule_type!=null){
                Integer type = Integer.valueOf(rule_type.toString());
                double value = Double.valueOf(cmap.get("rule_value").toString());
                if(type==1){
                    cmap.put("rule","本级分润"+value+"%");
                }else if(type==2){
                    cmap.put("rule","本级分润"+value+"元/条");

                }else if(type==3){
                    double para = Double.parseDouble(cmap.get("rule_para1").toString());
                    cmap.put("rule",para+"元以内本级分润"+value+"%,超出部分不参与分润");
                }
            }else{
                cmap.put("rule","未设置分润规则");
            }

        }
        return returnlist;
    }

    public void findPayOrderList(){
        Map<String,String> searhmap = getOrderPayMap();
        List<Map<String, Object>> feePayOrder=null;
        List<Map<String, Object>> feePayOrder1 = profitserviceImpl.findFeePayOrder(searhmap);
        feePayOrder=formatRule(feePayOrder1);
        Integer count = profitserviceImpl.findFeePayOrderCnt(searhmap);
        this.returnJsonData(feePayOrder,count);
    }
    public Map<String,String> getOrderPayMap(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String companyId = request.getParameter("companyId");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        String start = request.getParameter("start");
        String limit = request.getParameter("limit");
        Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(companyId);
        Object hierarchy_o = orginfo.get("hierarchy");
        String hierarchy = hierarchy_o!=null?hierarchy_o.toString():"";
        Map<String,String> searhmap = new HashMap<>();
        searhmap.put("company_id_o",company_id);
        searhmap.put("startDate",startDate);
        searhmap.put("endDate",endDate);
        searhmap.put("start",start);
        searhmap.put("limit",limit);
        searhmap.put("company_id",companyId);
        return searhmap;
    }

    public void findRefundList(){
        Map<String, String> refundOrder = getRefundOrder();
        List<Map<String, Object>> mapList =null;
        List<Map<String, Object>> feePayOrderRefund = profitserviceImpl.findFeePayOrderRefund(refundOrder);
        mapList =formatRule(feePayOrderRefund);
        Integer count = profitserviceImpl.findFeePayOrderRefundCnt(refundOrder);
        this.returnJsonData(mapList,count);
    }
    public Map<String,String> getRefundOrder(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String companyId = request.getParameter("companyId");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        String start = request.getParameter("start");
        String limit = request.getParameter("limit");
        Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(companyId);
        Object hierarchy_o = orginfo.get("hierarchy");
        String hierarchy = hierarchy_o!=null?hierarchy_o.toString():"";
        Map<String,String> searhmap = new HashMap<>();
        searhmap.put("company_id_o",company_id);
        searhmap.put("startDate",startDate);
        searhmap.put("endDate",endDate);
        searhmap.put("start",start);
        searhmap.put("limit",limit);
        searhmap.put("company_id",companyId);
        return searhmap;
    }
    /**
     * 查询分润金额
     * */
    public void findSettlementSum(){

        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String companyId = request.getParameter("companyId");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
//        String start = request.getParameter("start");
//        String limit = request.getParameter("limit");
        Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(companyId);
        Object hierarchy_o = orginfo.get("hierarchy");
        String hierarchy = hierarchy_o!=null?hierarchy_o.toString():"";
        Map<String,String> searhmap = new HashMap<>();
        searhmap.put("company_id_o",company_id);
        searhmap.put("startDate",startDate);
        searhmap.put("endDate",endDate);
//        searhmap.put("start",start);
//        searhmap.put("limit",limit);
        searhmap.put("company_id",companyId);
        Map<String, Object> settlementSum = profitserviceImpl.getSettlementSum(searhmap);
        this.returnObjectToJSON(settlementSum);
    }

    public void findPayOrderDC(){
        Map<String, String> searhmap = getOrderPayMap();
        searhmap.put("limit","65535");
        List<Map<String, Object>> feePayOrder = profitserviceImpl.findFeePayOrder(searhmap);
        List<Map<String, Object>> mapList = formatRule(feePayOrder);
        String[] columnNames = {"设备SN","支付金额","分润规则","实收","支付流水","支付时间"};

        String[] columnFields = {"ne_no","pay_price","rule","account_price","pay_num","pay_time"};

        String[] mergeFields ={""};

        String[] hiddenFields = {""};

        this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
                3, 1, "收入详情", "列表", "信息");

    }

    public void findPayOrderRefundDC(){
        Map<String, String> searhmap = getRefundOrder();
        searhmap.put("limit","65535");
        List<Map<String, Object>> feePayOrderRefund = profitserviceImpl.findFeePayOrderRefund(searhmap);
        List<Map<String, Object>> mapList = formatRule(feePayOrderRefund);
        String[] columnNames = {"设备SN","支付金额","分润规则","实退","支付流水","支付时间","退单时间"};

        String[] columnFields = {"ne_no","pay_price","rule","account_price","pay_num","pay_time","tradetime"};

        String[] mergeFields ={""};

        String[] hiddenFields = {""};

        this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
                3, 1, "退款详情", "列表", "信息");
    }
    /**
     * 	结算
     * */
    public void settlementOrder(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String company_id = request.getParameter("company_id");
        String inspectCount = request.getParameter("inspectCount");//报告数
        String payCount = request.getParameter("payCount");//支付订单数
        String payRefundCount = request.getParameter("payRefundCount");//退单数
        String totalNum = request.getParameter("totalNum");//总金额
        String income = request.getParameter("income");//实收
        String refund = request.getParameter("refund");//订单退款
        String settlement_num = request.getParameter("settlement_num");//结算金额
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        String account_period = request.getParameter("account_period");
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        Object u_companyId = session.getAttribute("u_companyId");
        String u_company_id = u_companyId!=null?u_companyId.toString():"";
        Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(company_id);
        Object hierarchy_o = orginfo.get("hierarchy");
        String hierarchy = hierarchy_o!=null?hierarchy_o.toString():"";
        Map<String,Object> setmap = new HashMap<>();
        setmap.put("company_id",company_id);
        setmap.put("company_id_o",u_company_id);
        setmap.put("receive_amount",income);//实收
        setmap.put("retreat_amount",refund);//退款
        setmap.put("account_price",settlement_num);//结算金额
        setmap.put("inspect_count",inspectCount);//报告数
        setmap.put("pay_sum",totalNum);//订单总金额
        setmap.put("pay_refund_sum",refund);//订单退款
        setmap.put("pay_count",payCount);
        setmap.put("pay_refund_count",payRefundCount);
        setmap.put("start_date",startDate+" 00:00:00");
        setmap.put("end_date",endDate+" 23:59:59");
        setmap.put("account_period",account_period);
        setmap.put("create_by",user_id);
        setmap.put("create_date",DateUtil.getCurrentTime());
        setmap.put("hierarchy",hierarchy);
        String msg = profitserviceImpl.settlementAccount(setmap);
        this.returnSuccess(msg);

    }
    public void findHisAccount(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String company_id = request.getParameter("company_id");
        Object u_companyId = session.getAttribute("u_companyId");
        String companyId=u_companyId!=null?u_companyId.toString():"";
        String start = request.getParameter("start");
        String limit = request.getParameter("limit");
        Map<String,String> searhmap = new HashMap<>();
        searhmap.put("company_id",company_id);
        searhmap.put("company_id_o",companyId);
        searhmap.put("start",start);
        searhmap.put("limit",limit);
        List<Map<String, Object>> hisAccount = profitserviceImpl.findHisAccount(searhmap);
        List<Map<String, Object>> returnList = changeReturnList(hisAccount);
        Integer count = profitserviceImpl.findHisAccountCnt(searhmap);
        this.returnJsonData(returnList,count);
    }

    public void findHisAccountDC(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String company_id = request.getParameter("company_id");
        Object u_companyId = session.getAttribute("u_companyId");
        String companyId=u_companyId!=null?u_companyId.toString():"";
        String start = request.getParameter("start");
        String limit = request.getParameter("limit");
        Map<String,String> searhmap = new HashMap<>();
        searhmap.put("company_id",company_id);
        searhmap.put("company_id_o",companyId);
        searhmap.put("start",start);
        searhmap.put("limit","63305");
        List<Map<String, Object>> hisAccount = profitserviceImpl.findHisAccount(searhmap);
        List<Map<String, Object>> returnList = changeReturnList(hisAccount);
        String[] columnNames = {"组织","结算周期","结算金额","实收","实退","结算时间","结算人"};

        String[] columnFields = {"company_name","period","account_price","receive_amount","retreat_amount","create_date","realName"};

        String[] mergeFields ={""};

        String[] hiddenFields = {""};

        this.returnExcel(returnList, columnNames, columnFields,mergeFields, hiddenFields,
                3, 1, "结算历史", "列表", "信息");
    }

    public List<Map<String,Object>> changeReturnList(List<Map<String,Object>> maplist){
        for (Map<String,Object> map: maplist){
            Object start_date = map.get("start_date");
            Object end_date = map.get("end_date");
            String start=start_date.toString().substring(0,10);
            String end = end_date.toString().substring(0,10);
            map.put("period",start+"--"+end);
//            map.put("start_date",start_date.toString());
//            map.put("end_date",end_date.toString());
        }
        return maplist;
    }

    public void delAccountById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String companyId = u_companyId!=null?u_companyId.toString():"";
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String account_id = request.getParameter("account_id");
        String create_by = request.getParameter("create_by");
        String company_id = request.getParameter("company_id");
        if(user_id.equals(create_by)){
            Map<String,String> map = new HashMap<>();
            map.put("create_by",create_by);
            map.put("company_id",company_id);
            map.put("account_id",account_id);
            map.put("company_id_o",companyId);
            String msg = profitserviceImpl.delAccountById(map);
            this.returnSuccess(msg);
        }else{
            this.returnSuccess("can't delete Settlement sheet created by others");
        }

    }
    public void findNeRuleDetail(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String ne_id = request.getParameter("ne_id");
        Map<String,String> map = new HashMap<>();
        map.put("company_id",company_id);
        map.put("ne_id",ne_id);
        List<Map<String, Object>> neRuleDetail = profitserviceImpl.findNeRuleDetail(map);
        List<Map<String, Object>> mapList = transListToShow(neRuleDetail);
        Integer cnt = profitserviceImpl.findNeRuleDetailCnt(map);
        this.returnJsonData(mapList,cnt);
    }
    public void findNeRuleDetailDC(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object u_companyId = session.getAttribute("u_companyId");
        String company_id = u_companyId!=null?u_companyId.toString():"";
        String ne_id = request.getParameter("ne_id");
        Map<String,String> map = new HashMap<>();
        map.put("company_id",company_id);
        map.put("ne_id",ne_id);
        List<Map<String, Object>> neRuleDetail = profitserviceImpl.findNeRuleDetail(map);
        List<Map<String, Object>> mapList = transListToShow(neRuleDetail);
        String[] columnNames = {"组织","设备别名","SN","分润","套餐单价","应收"};

        String[] columnFields = {"company_name","device_name","ne_no","profit","price","income"};

        String[] mergeFields ={""};

        String[] hiddenFields = {""};

        this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
                3, 1, "分润规则详情", "列表", "信息");

    }
   
    public void exportAll() {
    	HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
        String account_id = request.getParameter("account_id");
        
        Map<String,String> searhmap = new HashMap<String,String>();
        searhmap.put("account_id", account_id);
		List<Map<String, Object>> feeAccountMap = profitserviceImpl.findHisAccount(searhmap);
		if (feeAccountMap.size() < 1) {
			this.returnSuccess("此对账单不存在");
			return;
		}
				
		Map<String, Object> accountMap = feeAccountMap.get(0);
		String company_name = accountMap.get("company_name").toString();
        String start=accountMap.get("start_date").toString().substring(0,10);
        String end = accountMap.get("end_date").toString().substring(0,10);
		String period = start+"--"+end;
        OutputStream out = null;
        try {
        	Double PaySum = Double.parseDouble(accountMap.get("pay_sum").toString());
        	Double PayRefundSum = Double.parseDouble(accountMap.get("pay_refund_sum").toString());
        	
        	Double accountPrice = Double.parseDouble(accountMap.get("account_price").toString());
        	Double receiveAmount = Double.parseDouble(accountMap.get("receive_amount").toString());
        	int pay_count = Integer.valueOf(accountMap.get("pay_count").toString());
            // 拿到模板文件
            String path = ServletActionContext.getServletContext().getRealPath("/");
            logger.info("path="+path);
            String filePath = path + "WEB-INF"+File.separator+"classes"+File.separator+"Demo.xls";
            logger.info("filePath="+filePath);
            File file = new File(filePath);
            FileInputStream tps = new FileInputStream(file);
            final HSSFWorkbook tpWorkbook = new HSSFWorkbook(tps);
        	HttpServletResponse response = this.getHttpServletResponse();
            out = response.getOutputStream();
            response.reset();
            response.setHeader("content-disposition",
                    "attachment;filename=" + new String(("结算单详情").getBytes("gb2312"), "ISO8859-1") + ".xls");
            response.setContentType("application/msexcel;charset=UTF-8");
            // 新建一个Excel的工作空间
            HSSFWorkbook workbook = new HSSFWorkbook();
            // 把模板复制到新建的Excel
            workbook = tpWorkbook;
            //结算单
            HSSFSheet sheet = workbook.getSheet("结算单");
            HSSFRow row = sheet.getRow(3);        
            row.getCell(0).setCellValue(1);
            row.getCell(1).setCellValue(company_name);
            row.getCell(5).setCellValue("一般纳税人");
            HSSFRow row2 = sheet.getRow(6);    
            row2.getCell(0).setCellValue(period);
            row2.getCell(1).setCellValue("微信报告");
            row2.getCell(2).setCellValue(pay_count);//报告笔数
            row2.getCell(3).setCellValue(PaySum);//报告总金额
            row2.getCell(4).setCellValue(PayRefundSum);//退款金额
            row2.getCell(5).setCellValue(receiveAmount);//扣收费用金额
            row2.getCell(6).setCellValue(accountPrice);//应付金额
            row2.getCell(7).setCellValue("服务费");
            HSSFRow row9 = sheet.getRow(9);
//            HSSFCellStyle cellStyle =workbook.createCellStyle();
//            HSSFCell cell = row9.getCell(0);
//            cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
            //设置背景颜色
//            cellStyle.setFillForegroundColor(HSSFColor.WHITE.index);
            //solid 填充 foreground 前景色
//            cellStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
//            cell.setCellStyle(cellStyle);
//            cell.setCellValue("业务：");
//            HSSFCell cell2 = row9.createCell(1);
//            cell2.setCellStyle(cellStyle);
//            row9.getCell(4).setCellValue("代理商名称：");
            row9.getCell(5).setCellValue(company_name);
            HSSFRow row4 = sheet.getRow(13);
//            HSSFCell cell3 = row4.createCell(0);
//            cell3.setCellStyle(cellStyle);
//            cell3.setCellValue("财务：");
//            HSSFCell cell4 = row4.createCell(1);
//            cell4.setCellStyle(cellStyle);
//            row4.createCell(4).setCellValue("账单日期：");
            row4.getCell(5).setCellValue(DateUtil.format((Date)accountMap.get("create_date"), DateUtil.DATE_FORMAT_CH));
            // 填充报表数据 
            String[] columnNames = {"一级组织","客户编码","组织名称","SN","设备别名","支付流水号","金额",
       					"支付方式","支付通道","支付通道别名","手机号","支付时间","是否退款"};
            String[] columnFields = {"province_company_name","province_company_code","company_name","sn_num","alias","pay_num","pay_price",
            		"pay_type","pay_channel_name","pay_channel_aliasname","mobile","pay_time","is_refund"};
            String[] mergeFields ={""};
    		String[] hiddenFields = {""};
    		Integer colSplit = 3;
    		Integer rowSplit = 1;
    		
    		
    		
    		//String fileName = "支付明细";
    		String sheetName = "列表";
    		String headerName = "信息";
            //创建sheet页
    		HSSFSheet sheet2 = workbook.createSheet();
    		//sheet页名称
    		workbook.setSheetName(1, sheetName);
    		//创建header页
    		HSSFHeader header = sheet2.getHeader();
    		//设置标题居中
    		header.setCenter(headerName);
    		sheet2.createFreezePane(colSplit, rowSplit);
    		//设置第一行为Header
    		int colsize = columnNames.length;
    		HSSFRow payRow = sheet2.createRow(0);
    		HSSFCellStyle style = workbook.createCellStyle();   
    		style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
    		style.setAlignment(XSSFCellStyle.ALIGN_CENTER); 
            Font ztFont = workbook.createFont();                 
            ztFont.setBold(true);
            style.setFont(ztFont);
            style.setFillForegroundColor(HSSFColor.SEA_GREEN.index);  
            style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);  
            HSSFCellStyle regionStyle = workbook.createCellStyle(); 
            regionStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);   
    		Integer[] columnWidths = new Integer[colsize];
    		List<String> lsthiddenFields = new ArrayList<String>();
    		if(hiddenFields != null && hiddenFields.length>0){
    			try{
    				lsthiddenFields = Arrays.asList(hiddenFields);
    			}catch(Exception e){
    				e.printStackTrace();
    			}
    		}
    	    Hashtable<Integer,List<String>> mergeCols = new Hashtable<Integer,List<String>>();
    		List<String> lstMergeFields = new ArrayList<String>();
    		if(mergeFields != null && mergeFields.length>0){
    			try{
    				lstMergeFields = Arrays.asList(mergeFields);
    			}catch(Exception e){
    				e.printStackTrace();
    			}
    		}
    		for(int col=0;col<colsize;col++){
    			HSSFCell[] payCell = new HSSFCell[colsize];
    			payCell[col] = payRow.createCell(col);
    			payCell[col].setCellValue(columnNames[col]);
    			payCell[col].setCellStyle(style);
    			columnWidths[col] = ConvertUtil.chineseLength(columnNames[col]);
    			if(lsthiddenFields.contains(columnFields[col])){
    				sheet2.setColumnHidden(col, true);
    			}
    			if(lstMergeFields.contains(columnFields[col])){
    				mergeCols.put(col, new ArrayList<String>());
    			}
    		}
    		
    		Map<String, String> payMap = new HashMap<String, String>();
    		payMap.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
    		String company_id = accountMap.get("company_id").toString();
    		getSelectHierarchy(company_id, payMap);//add by nz
    		payMap.put("startDate", accountMap.get("start_date").toString());
    		payMap.put("endDate", accountMap.get("end_date").toString());
    		payMap.put("firstIndex", "0");
    		payMap.put("pageSize", "65535");
    		List<Map<String, Object>> list = statService.findOrderPayDetail(payMap);//支付明细
    		
    		if(list != null && !list.isEmpty()) {
    			Map<String, Object> mapFirst = null;
    			Integer[] mergeRows = new Integer[colsize];
    			for(int i = 0; i < list.size(); i++) {
    				Map<String, Object> map = list.get(i);
    				payRow = sheet2.createRow(i + 1);
    				String value = "";
    				String transVaule = "";
    				
    				for(int col=0;col<colsize;col++){
    					HSSFCell[] payCell = new HSSFCell[colsize];
    					payCell[col] = payRow.createCell(col);
    					String fields = columnFields[col];
    				    value = ConvertUtil.conertTOstring(map.get(columnFields[col]));
    				    
    				    if("device_status".equalsIgnoreCase(fields) ){
    						transVaule = xTBMUtil.device_status_renderer(value);
    					}else if("device_type".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.device_type_renderer(value);
    					}else if("device_type_id".equalsIgnoreCase(fields) ){
    						transVaule = xTBMUtil.device_type_id_render(value);
    					}else if("scene1_id".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.scene1_id_render(value);
    					}else if("scene2_id".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.scene2_id_render(value);
    					}else if("tariff_package_id".equalsIgnoreCase(fields)){
    						transVaule = tariffPackageUtil.tariff_package_render(value);
    					}else if("is_blacklist".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.is_blacklist_render(value);
    					}else if("is_vip".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.is_vip_render(value);
    					}else if("payment_type".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.payment_type_render(value);
    					}else if("guide_type".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.guide_type_render(value);
    					}else if("is_age".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.is_age_render(value);
    					}else if("is_user_dimension".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.is_user_dimension_render(value);
    					}else if("province_id".equalsIgnoreCase(fields)){
    						transVaule = areaUtil.area_render(value);
    					}else if("city_id".equalsIgnoreCase(fields)){
    						transVaule = areaUtil.area_render(value);
    					}else if("region_id".equalsIgnoreCase(fields)){
    						transVaule = areaUtil.area_render(value);
    					}else if("pay_type".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.pay_type_render(value);
    					}else if("is_refund".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.is_refund_render(value);
    					}else if("pay_type_p".equalsIgnoreCase(fields)||"pay_type_b".equalsIgnoreCase(fields)) {
    						transVaule = xTBMUtil.pay_channel_type_render(value);
    				    }else if("pay_status_p".equalsIgnoreCase(fields)||"pay_status_b".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.pay_status_render(value);
    					}else if("platform_type".equalsIgnoreCase(fields)){
    				    	transVaule = xTBMUtil.platForm_render(value);
    					}else if("ack_status".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.ack_status_render(value);
    					}else if("task_status".equalsIgnoreCase(fields)){
    						transVaule = xTBMUtil.task_status_render(value);
    					}else if("task_desc".equalsIgnoreCase(fields)){
    				    	transVaule = xTBMUtil.chek_bill_renderer(value);
    					}else{
    						transVaule = value;
    					}
    					
    					
    					if(lstMergeFields.contains(columnFields[col])){
    						if(mapFirst == null){
    							payCell[col].setCellValue(transVaule);
    							mergeRows[col] = 1;
    						}else{
    							if(mapFirst.get(columnFields[col]).equals(map.get(columnFields[col]))){
    								mergeRows[col] ++;
    							}else{
    								if(mergeRows[col]>1){
    							        CellRangeAddress region = new CellRangeAddress(i-mergeRows[col]+1, i, col, col); // 参数都是从O开始   
    							        sheet2.addMergedRegion(region); 
    							        sheet2.getRow(i-mergeRows[col]+1).getCell(col).setCellStyle(regionStyle);  
    								}
    								mergeRows[col] = 1;

    								payCell[col].setCellValue(transVaule);

    							}

    						}

    					}else{

    						payCell[col].setCellValue(transVaule);

    					}

    					

    					if( ConvertUtil.chineseLength(transVaule)>columnWidths[col]){

    						columnWidths[col] = ConvertUtil.chineseLength(transVaule);

    					}

    				}

    				mapFirst = map;

    			}

    			

    			for(int col=0;col<colsize;col++){

    				if(mergeRows[col] !=null && mergeRows[col]>1){

    			        CellRangeAddress region = new CellRangeAddress(list.size()-mergeRows[col]+1, list.size(), col, col); // 参数都是从O开始   

    			        sheet2.addMergedRegion(region); 

    			        sheet2.getRow(list.size()-mergeRows[col]+1).getCell(col).setCellStyle(regionStyle);  

    				}

    			}

    			

    		}
    		//设置列宽
    		for(int col=0;col<colsize;col++){
    			sheet2.setColumnWidth(col, columnWidths[col]*256+450);
    			if(columnWidths[col]==0){
    				sheet2.setColumnHidden(col, true);
    			}
    		}
    		
            // this.excelService.addData(workbook, results);
            // 输出Excel内容，生成Excel文件
            workbook.write(out);
        } catch (Exception e) {
        	logger.error("导出结算单错误",e);
        } finally {
            try {
            	HttpServletResponse response = this.getHttpServletResponse();
                // 最后记得关闭输出流
                response.flushBuffer();
                if (out != null) {
                    out.flush();
                    out.close();
                }
            } catch (Exception e) {
            	logger.error("关闭导出结算单操作错误",e);
            }
        }
    }
    
    
    /**
     * 一键生成所有结算单
     * */
    public void settlementOrderAll(){
    	HttpServletRequest request = this.getHttpServletRequest();
    	HttpSession session = request.getSession();
    	Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object mgrCompanyIdsObj = session.getAttribute("mgrCompanyIds");
		String mgrCompanyIds = mgrCompanyIdsObj==null?"":mgrCompanyIdsObj.toString();
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Object company_name_obj = request.getParameter("company_name");
		List<Map<String, String>> treelist =  new ArrayList<Map<String, String>>();
		Map<String,String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("company_id", u_company_id);
		map.put("mgrCompanyIds", mgrCompanyIds);
		if(company_name_obj!=null){
			map.put("company_name", company_name_obj.toString());
		}
		Object u_companyId = session.getAttribute("u_companyId");
    	String company_id = u_companyId!=null?u_companyId.toString():"";
    	String companyId = request.getParameter("companyId");
    	String startDate = request.getParameter("startDate");
    	String endDate = request.getParameter("endDate");
//        String start = request.getParameter("start");
//        String limit = request.getParameter("limit");
    	Map<String, Object> orginfo = orgUserDaoImpl.loadOrginfo(companyId);
    //	Object hierarchy_o = orginfo.get("hierarchy");
    	Map<String,String> searhmap = new HashMap<>();
    	searhmap.put("company_id_o",company_id);
    	searhmap.put("startDate",startDate);
    	searhmap.put("endDate",endDate);
//        searhmap.put("start",start);
//        searhmap.put("limit",limit);
		//全加载
    	String msg ="";
		treelist = orgUserservice.loadRuleOrgTree(map);
		Map<String, Object> settlementSum = new HashMap<String, Object>();
		for (int i = 0; i < treelist.size(); i++) {
			if (treelist.get(i).get("id") != null) {
				searhmap.put("company_id",treelist.get(i).get("id"));
				 settlementSum = profitserviceImpl.getSettlementSum(searhmap);
				 double sum = (double) settlementSum.get("sum");
				 if (sum>0||sum<0) {
					 	Date now =new Date();
						DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
						String day = format.format(now);
					    Map<String,Object> setmap = new HashMap<>();
				        setmap.put("company_id",treelist.get(i).get("id"));
				        setmap.put("company_id_o",u_company_id);
				        setmap.put("receive_amount",settlementSum.get("income"));
				        setmap.put("retreat_amount",settlementSum.get("refund"));
				        setmap.put("account_price",sum);
				        setmap.put("start_date",startDate+" 00:00:00");
				        setmap.put("end_date",endDate+" 23:59:59");
				        setmap.put("account_period",day);
				        setmap.put("create_by",user_id);
				        setmap.put("create_date",DateUtil.getCurrentTime());
				        setmap.put("hierarchy",hierarchy);
				        msg = profitserviceImpl.settlementAccount(setmap);
				}
				 msg = Common.SUCCESS;
			}
			
		}
    	
		this.returnSuccess(msg);
    }
    
    
    
    /**
	 * 增加 select_hierarchy
	 * @param company_id
	 * @param map
	 */
	private void getSelectHierarchy(String company_id,Map<String, String> map){
		if(StringUtils.isBlank(company_id)){
			return;
		}
		String select_hierarchy="";
		Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
	}
	
	
	
	public String encodeString(String str) {
		String newStr="";
		try {
			newStr = new String(str.getBytes("ISO8859-1"),"UTF-8");
			return newStr;
		}catch(Exception e) {
			return newStr;
		}
	}
}
