package com.plat.action.plat;

import com.plat.action.BaseAction;
import com.plat.service.IOrgUserService;
import com.plat.service.ISaasPayChannelService;
import com.plat.util.Common;
import com.plat.util.DateUtil;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@Scope(value ="prototype" )
public class SaasPayChannelAction extends BaseAction {

    private Logger logger = Logger.getLogger(SaasPayChannelAction.class);

    @Resource
    private ISaasPayChannelService saasPayChannelService;

    /**
     * 支付通道信息
     */
    public void findSaasPayChannelInfo(){
        HttpServletRequest request=this.getHttpServletRequest();
        String nextPageType = request.getParameter("nextPageType");
        String start = request.getParameter("start");
        String limit = request.getParameter("limit");
        String saasId = request.getParameter("saasId");

        List<Map<String, Object>> saasPayChannellist = new ArrayList<Map<String, Object>>();
        int cnt = 0;

        Map<String,String> map = new HashMap<String, String>();
        map.put("saas_id", saasId);
        map.put("start", start);
        map.put("limit", limit);
        cnt = saasPayChannelService.findSaasPayChannelCnt(map);
        saasPayChannellist = saasPayChannelService.findSaasPayChannelBySearch(map);
        this.returnJsonData(saasPayChannellist,cnt);
    }

    public void addSaasPayChannelInfo(){
        HttpServletRequest request=this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String userId = session.getAttribute("userId").toString();
        String saasId=request.getParameter("saas_id");
        int wxAppType= Integer.valueOf(request.getParameter("wx_app_type")).intValue();
        int payChannelType=Integer.valueOf(request.getParameter("pay_channel_type")).intValue();
        String payChannelName=request.getParameter("pay_channel_name");
        String payChannelAliasname=request.getParameter("pay_channel_aliasname");
        String paySecret=request.getParameter("pay_secret");
        String payAccount=request.getParameter("pay_account");
        String payTenantNo=request.getParameter("pay_tenant_no");
        String accessToken=request.getParameter("access_token");
        String currentTime=DateUtil.getCurrentTime();
        String tokenUpdateTime=currentTime;
        String hostUrl=request.getParameter("host_url");
        int enableStatus=Integer.valueOf(request.getParameter("enable_status")).intValue();
        int terminalType=Integer.valueOf(request.getParameter("terminal_type")).intValue();
        int isGloabal=Integer.valueOf(request.getParameter("is_gloabal")).intValue();
        String remark=request.getParameter("remark");
        int createBy=Integer.valueOf(userId).intValue();
        String createDate=currentTime;
        String noticeUrl=request.getParameter("notice_url");
        String returnUrl=request.getParameter("return_url");

        //判断是否已经配置此支付通道

        Map<String,String> searchMap=new HashMap<>();
        searchMap.put("saas_id",saasId);
        searchMap.put("pay_channel_type",String.valueOf(payChannelType));
        searchMap.put("start","0");
        searchMap.put("limit","200");
        List<Map<String, Object>> searcExistsList=saasPayChannelService.findSaasPayChannelBySearch(searchMap);
        if(searcExistsList!=null && searcExistsList.size()>0){
            String msgs = String.format("该组织已配置%s支付通道",payChannelName);
            this.returnFailur(msgs);
            return;
        }
        Map<String,Object> map=new HashMap<String,Object>();
        map.put("saas_id",saasId);
        map.put("wx_app_type",wxAppType);
        map.put("pay_channel_type",payChannelType);
        map.put("pay_channel_name",payChannelName);
        map.put("pay_channel_aliasname",payChannelAliasname);
        map.put("pay_secret",paySecret);
        map.put("pay_account",payAccount);
        map.put("pay_tenant_no",payTenantNo);
        map.put("access_token",accessToken);
        map.put("token_update_time",tokenUpdateTime);
        map.put("host_url",hostUrl);
        map.put("enable_status",enableStatus);
        map.put("terminal_type",terminalType);
        map.put("is_gloabal",isGloabal);
        map.put("remark",remark);
        map.put("create_by",createBy);
        map.put("create_date",createDate);
        map.put("notice_url",noticeUrl);
        map.put("return_url",returnUrl);

        //插入数据库
        String msg =saasPayChannelService.addSaasPayChannel(map);
        if(Common.SUCCESS.equals(msg)){
            this.returnSuccess(msg);
        }else{
            this.returnFailur(msg);
        }

    }

    public void updateSaasPayChannelInfo(){
        HttpServletRequest request=this.getHttpServletRequest();
        HttpSession session = request.getSession();
        String userId = session.getAttribute("userId").toString();
        String saasId=request.getParameter("saas_id");
        String sPayChannelType=request.getParameter("s_pay_channel_type");//原来的支付方式

        String payChannelId=request.getParameter("pay_channel_id");
        int wxAppType= Integer.valueOf(request.getParameter("wx_app_type")).intValue();
        int payChannelType=Integer.valueOf(request.getParameter("pay_channel_type")).intValue();
        String payChannelName=request.getParameter("pay_channel_name");
        String payChannelAliasname=request.getParameter("pay_channel_aliasname");
        String paySecret=request.getParameter("pay_secret");
        String payAccount=request.getParameter("pay_account");
        String payTenantNo=request.getParameter("pay_tenant_no");
        String accessToken=request.getParameter("access_token");
        String currentTime=DateUtil.getCurrentTime();
        String tokenUpdateTime=currentTime;
        String hostUrl=request.getParameter("host_url");
        int enableStatus=Integer.valueOf(request.getParameter("enable_status")).intValue();
        int terminalType=Integer.valueOf(request.getParameter("terminal_type")).intValue();
        int isGloabal=Integer.valueOf(request.getParameter("is_gloabal")).intValue();
        String remark=request.getParameter("remark");
        int updateBy=Integer.valueOf(userId).intValue();
        String updateDate=currentTime;
        String noticeUrl=request.getParameter("notice_url");
        String returnUrl=request.getParameter("return_url");

        //判断是否已经配置此支付通道
        Map<String,Object> searchMap=new HashMap<>();
        searchMap.put("saas_id",saasId);
        searchMap.put("dPayChannelType",String.valueOf(payChannelType));
        searchMap.put("sPayChannnelType",String.valueOf(sPayChannelType));

        List<Map<String, Object>> searcExistsList=saasPayChannelService.findSaasPayChannelExists(searchMap);
        if(searcExistsList!=null && searcExistsList.size()>0){
            String msgs = String.format("该组织已配置%s支付通道!",payChannelName);
            this.returnFailur(msgs);
            return;
        }
        Map<String,Object> map=new HashMap<String,Object>();
        map.put("pay_channel_id",payChannelId);
        map.put("wx_app_type",wxAppType);
        map.put("pay_channel_type",payChannelType);
        map.put("pay_channel_name",payChannelName);
        map.put("pay_channel_aliasname",payChannelAliasname);
        map.put("pay_secret",paySecret);
        map.put("pay_account",payAccount);
        map.put("pay_tenant_no",payTenantNo);
        map.put("access_token",accessToken);
        map.put("token_update_time",tokenUpdateTime);
        map.put("host_url",hostUrl);
        map.put("enable_status",enableStatus);
        map.put("terminal_type",terminalType);
        map.put("is_gloabal",isGloabal);
        map.put("remark",remark);
        map.put("update_by",updateBy);
        map.put("update_date",updateDate);
        map.put("notice_url",noticeUrl);
        map.put("return_url",returnUrl);

        //更新数据库
        String msg =saasPayChannelService.updateSaasPayChannel(map);
        if(Common.SUCCESS.equals(msg)){
            this.returnSuccess(msg);
        }else{
            this.returnFailur(msg);
        }

    }
    //删除支付通道
    public void delSaasPayChannel(){

        HttpServletRequest request=this.getHttpServletRequest();
        String payChannelId=request.getParameter("pay_channel_id");
        Map<String,Object> map=new HashMap<>();
        map.put("pay_channel_id",payChannelId);
        //更新数据库
        String msg =saasPayChannelService.deletePayChannelById(map);
        if(Common.SUCCESS.equals(msg)){
            this.returnSuccess(msg);
        }else{
            this.returnFailur(msg);
        }

    }


}
