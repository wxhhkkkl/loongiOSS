package com.kj;  //引用包

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONObject;

import org.apache.commons.lang.StringUtils;

import com.plat.util.DateUtil;

public class MainActivity{  //程序入口函数
   
	public static void main(String[] args){
		String session="45b7bba131bf44960049cb659a6348e54c3f0d24c445ab46582d6067164617367b17525b1232d2fc524206f6d0d746c6d6f999438b27cf7f";
//		GetEnum();
//		salesReturnDeliverService(session);
//		salesReturnDeliverInfoService(session);
		sendDetail(session);
	}
	
	 public static void sendDetail(String sessionCode) {
	        String json = "{session:\""+sessionCode+"\", datas:[";
	        json += " {id:\"ord\", val:\"2273\"},";		//数据唯一标识
	        json += " {id:\"_insert_rowindex\", val:\"\"},";		//
	        json += " {id:\"debug\", val:\"\"}";		//
	        json += "]}";
	        try{
	            URL url = new URL("http://39.105.193.238:81/SYSA/mobilephone/storemanage/sent/detail.asp");
	            HttpURLConnection cn = (HttpURLConnection) url.openConnection();  
	            cn.setDoOutput(true);  
	            cn.setDoInput(true);  
	            cn.setUseCaches(false);  
	            cn.setInstanceFollowRedirects(true);  
	            cn.setRequestMethod("POST");
	            //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
	            cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
	            cn.connect(); 
	            OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
	            out.append(json);  
	            out.flush();  
	            out.close();
	            int length = (int) cn.getContentLength();
	            InputStream is = cn.getInputStream();  
	            if (length != -1) {  
	                byte[] data = new byte[length];  
	                byte[] temp = new byte[512];  
	                int readLen = 0;  
	                int destPos = 0;  
	                while ((readLen = is.read(temp)) > 0) {  
	                    System.arraycopy(temp, 0, data, destPos, readLen);  
	                    destPos += readLen;  
	                }  
	                String result = new String(data, "UTF-8");
	                System.out.println(result);  //输出接口返回结果
	            }
	        } catch(Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	
	
	private static void salesReturnDeliverInfoService(String sessionCode){
		 String json = "{session:\""+sessionCode+"\", datas:[";
	        json += " {id:\"ord\", val:\"545\"},";		//数据唯一标识
	        json += " {id:\"_insert_rowindex\", val:\"\"},";		//
	        json += " {id:\"debug\", val:\"\"}";		//
	        json += "]}";
	        try{
	            URL url = new URL("http://39.105.193.238:81/SYSA/mobilephone/storemanage/kuin/detail.asp");
	            HttpURLConnection cn = (HttpURLConnection) url.openConnection();  
	            cn.setDoOutput(true);  
	            cn.setDoInput(true);  
	            cn.setUseCaches(false);  
	            cn.setInstanceFollowRedirects(true);  
	            cn.setRequestMethod("POST");
	            //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
	            cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
	            cn.connect(); 
	            OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
	            out.append(json);  
	            out.flush();  
	            out.close();
	            int length = (int) cn.getContentLength();
	            InputStream is = cn.getInputStream();  
	            if (length != -1) {  
	                byte[] data = new byte[length];  
	                byte[] temp = new byte[512];  
	                int readLen = 0;  
	                int destPos = 0;  
	                while ((readLen = is.read(temp)) > 0) {  
	                    System.arraycopy(temp, 0, data, destPos, readLen);  
	                    destPos += readLen;  
	                }  
	                String result = new String(data, "UTF-8");
	                System.out.println(result);  //输出接口返回结果
	            }
	        } catch(Exception e) {
	            System.out.println(e.getMessage());
	        }
	}
	
	
	private static void salesReturnDeliverService(String sessionCode)  {
		Map<String,String> erpMap = new HashMap<>();
		String json = "{session:\""+sessionCode+"\",cmdkey:\"refresh\", datas:[";
        json += " {id:\"stype\", val:\"0\"},";		//列表模式
        json += " {id:\"datatype\", val:\"\"},";		//列表模式
        json += " {id:\"ord\", val:\"\"},";		//列表数据检索条件
        json += " {id:\"remind\", val:\"0\"},";		//提醒类型
        json += " {id:\"rkbh\", val:\"\"},";		//入库编号
        json += " {id:\"title\", val:\"\"},";		//入库主题
        json += " {id:\"rkzt\", val:\"3\"},";		//入库状态  待审批=1;未通过=2;已入库=3
        json += " {id:\"rklb\", val:\"2\"},";		//入库类别  2:退货入库
        json += " {id:\"glgys\", val:\"\"},";		//关联供应商
        json += " {id:\"glcg\", val:\"\"},";		//关联采购
        json += " {id:\"searchKey\", val:\"\"},";		//快速检索条件
        json += " {id:\"pagesize\", val:\"999\"},";		//每页记录数
        json += " {id:\"pageindex\", val:\"1\"},";		//数据页标
        json += " {id:\"_rpt_sort\", val:\"\"}";		//排序字段
        json += "]}";
        String urls = "http://39.105.193.238:81/SYSA/mobilephone/storemanage/kuin/list.asp";
        String dataNew=DateUtil.getSpecifiedDayString(-1,DateUtil.DATE_FORMAT_1);
//        Date dt = new Date();
//        dataNew="2019-11-26";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        dataNew=sdf.format(dt);
		try {
			List<List> reList = commandErp(json,urls);
			if(reList==null){
				System.out.println(dataNew+",未查询到退货单");
				return;
			}
			System.out.println("查询到退货单"+reList.size()+"条");
//			List<String> stringList = new ArrayList<>();//
	        for (List value : reList) {
	            if (value.get(0)==null || StringUtils.isBlank(value.get(0).toString()) || value.get(2)==null || StringUtils.isBlank(value.get(2).toString())){
	            	System.out.println("退单号没有ID");
	            	continue;
	            }
	            String orderNum = (String) value.get(2);
				String ord = (String) value.get(0);//退单ID
            
				String returnJson = "{session:\""+sessionCode+"\",cmdkey:\"refresh\", datas:[";
            	returnJson += " {id:\"ord\", val:\""+ord+"\"},";		//
            	returnJson += " {id:\"pagesize\", val:\"200\"},";		//每页记录数
            	returnJson += " {id:\"pageindex\", val:\"1\"},";		//数据页标
            	returnJson += " {id:\"_rpt_sort\", val:\"\"}";		//排序字段
            	returnJson += "]}";
                String returnUrls = "http://39.105.193.238:81/SYSA/mobilephone/storemanage/kuin/MoreKuinList.asp";
                erpMap.put("erp_time", (String)value.get(8));
                erpMap.put("order_num", (String)value.get(2));
                erpMap.put("order_id", (String)value.get(0));
                URL afterUrl = new URL(returnUrls);
                HttpURLConnection cn = (HttpURLConnection) afterUrl.openConnection();
                cn.setDoOutput(true);
                cn.setDoInput(true);
                cn.setUseCaches(false);
                cn.setInstanceFollowRedirects(true);
                cn.setRequestMethod("POST");
                //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
                cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
                cn.connect();
                OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
                out.append(returnJson);
                out.flush();
                out.close();
                int length = (int) cn.getContentLength();
                InputStream is = cn.getInputStream();
                if (length != -1) {
                    byte[] data = new byte[length];
                    byte[] temp = new byte[512];
                    int readLen = 0;
                    int destPos = 0;
                    while ((readLen = is.read(temp)) > 0) {
                        System.arraycopy(temp, 0, data, destPos, readLen);
                        destPos += readLen;
                    }
                    String result = new String(data, "UTF-8");
                    System.out.println("ord="+ord+"result="+result);
                    JSONObject json_test = JSONObject.fromObject(result);
                    JSONObject jsonw = JSONObject.fromObject(json_test.get("body"));
                    JSONObject jsone = (JSONObject) jsonw.get("source");
                    JSONObject jsonr = (JSONObject) jsone.get("table");
                    List<List> list = (List<List>) jsonr.get("rows");
                    if(list==null || list.size()==0){
                    	 System.out.println("退单号=" + orderNum+",不包含设备，不需同步");
    					continue;
                    }
                    System.out.println("退单号=" + orderNum+",包含"+list.size()+"条明细");
                }
	        }
		} catch (Exception e) {
		}
	}
	
	private static List<List> commandErp(String json, String urls) throws IOException {
		 System.out.println("请求报文："+json);
		Map<Object, List> map = new HashMap<>();
			URL url = new URL(urls);
	        HttpURLConnection cn = (HttpURLConnection) url.openConnection();
	        cn.setDoOutput(true);
	        cn.setDoInput(true);
	        cn.setUseCaches(false);
	        cn.setInstanceFollowRedirects(true);
	        cn.setRequestMethod("POST");
	        //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
	        cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
	        cn.connect();
	        OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
	        out.append(json);
	        out.flush();
	        out.close();
	        int length = (int) cn.getContentLength();
	        InputStream is = cn.getInputStream();
	        List<List> list=new ArrayList<List>();
	        if (length != -1) {
	            byte[] data = new byte[length];
	            byte[] temp = new byte[512];
	            int readLen = 0;
	            int destPos = 0;
	            while ((readLen = is.read(temp)) > 0) {
	                System.arraycopy(temp, 0, data, destPos, readLen);
	                destPos += readLen;
	            }
	            String result = new String(data, "UTF-8");
	            System.out.println("接收报文："+result);
	            JSONObject json_test = JSONObject.fromObject(result);
	            JSONObject jsonw = JSONObject.fromObject(json_test.get("body"));
	            JSONObject jsone = (JSONObject) jsonw.get("source");
	            JSONObject jsonr = (JSONObject) jsone.get("table");
	            list = (List<List>) jsonr.get("rows");
	        }
	        return list;
	
	}
	
	
	/**
	 * 获取入库状态枚举
	 */
	private static void GetEnum(){
		 String json = "{session:\"45b7bba131bf44960049cb659a6348e54c3f0d24c445ab46582d6067164617367b17525b1232d2fc524206f6d0d746c6d6f999438b27cf7f\", datas:[";
	        json += " {id:\"cls\", val:\"table\"},";		//数据源类型
	        json += " {id:\"enumsrc\", val:\"bf5597!wM9I*vrjc0SvjM90fuoBMtOvTM9ofxznc_0qzcu9W1023b..90373ec28d9\"}";		//数据源标识数据
	        json += "]}";
	        try{
	            URL url = new URL("http://39.105.193.238:81/SYSA/mobilephone/source.asp?cls=table");
	            HttpURLConnection cn = (HttpURLConnection) url.openConnection();  
	            cn.setDoOutput(true);  
	            cn.setDoInput(true);  
	            cn.setUseCaches(false);  
	            cn.setInstanceFollowRedirects(true);  
	            cn.setRequestMethod("POST");
	            //接口规定content-type值必须为application/zsml，本案例采用utf-8编码，该编码为默认编码方式，也可不写。
	            cn.setRequestProperty("Content-Type", "application/zsml; charset=utf-8");
	            cn.connect(); 
	            OutputStreamWriter out = new OutputStreamWriter(cn.getOutputStream(), "UTF-8");
	            out.append(json);  
	            out.flush();  
	            out.close();
	            int length = (int) cn.getContentLength();
	            InputStream is = cn.getInputStream();  
	            if (length != -1) {  
	                byte[] data = new byte[length];  
	                byte[] temp = new byte[512];  
	                int readLen = 0;  
	                int destPos = 0;  
	                while ((readLen = is.read(temp)) > 0) {  
	                    System.arraycopy(temp, 0, data, destPos, readLen);  
	                    destPos += readLen;  
	                }  
	                String result = new String(data, "UTF-8");
	                System.out.println(result);  //输出接口返回结果
	            }
	        } catch(Exception e) {
	            System.out.println(e.getMessage());
	        }
	}
}

