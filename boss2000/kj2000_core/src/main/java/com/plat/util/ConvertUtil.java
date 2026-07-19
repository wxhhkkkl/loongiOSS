package com.plat.util;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alibaba.fastjson.JSONObject;
import com.plat.model.plat.EnterpriseBrainRequest;

public class ConvertUtil {

	/**
	 * 把String转Map
	 * @param mapString
	 * @return
	 */
	private static final String SEP1 = ";";  
    private static final String SEP2 = ":";  
    private static final String SEP3 = ",";  
	
    
    public static String transListToString(List<String> list){
    	if(list == null || list.size() ==0){
            return null;
        }
        
        boolean isFirst = true;
        StringBuffer result = new StringBuffer();
        for (String s : list) {
            if(isFirst){
                isFirst = false;
            }else {
                result.append(SEP3);
            }
            result.append(s);
        }
        
        return result.toString();
    }
    
    
	public static Map transStringToMap(String mapString){ 
		
		  final String SEP1 = ";";
		  Map<String,Object> map = new HashMap<String,Object>();  
		  if(StringUtils.isNotEmpty(mapString)){
			  String [] mapStrings = mapString.split(SEP1);
			  List<String> mapStringList = Arrays.asList(mapStrings);
			  for(String str:mapStringList){
				  String []strs = str.split(SEP2);
				  List<String> strList = Arrays.asList(strs);
				  map.put(strList.get(0), strList.get(1));
			  }
		  }
		
		  return map;
		}  
	
	/**
	 * String 转 List，逗号分隔
	 * @param str
	 * @return
	 */
	public static List<String> convertStringToList(String str){
		List<String> strList = null;
		if(StringUtils.isNotEmpty(str)){
			String []strs = null;
			if(StringUtils.isNotEmpty(str)){
				strs = str.split(SEP3);
				strList = Arrays.asList(strs);
			}
		}
		return strList;
	}
	
	/**
	 * List循环放入map
	 * @param <T>
	 * @param args
	 */
	public static <T> Map<T,Object> ListToMap(List<T> lists,List<T> lists1){
		Map<T,Object> map = new HashMap<T,Object>();
		for(int i=0;i<lists.size();i++){
			map.put(lists.get(i), lists1.get(i));
	    }
		return map;
	}
	
	/**
	 * String去除最后某个字符工具类
	 */
	
	public static String fixString(String str){
		
		if(null!=str && str.length()>0){
			str = str.substring(0,str.length()-1);
		}else{
			str="";
		}
		return str;
	}
	
	/**
	 * 删除指定str
	 * @param str
	 * @param str1
	 * @return
	 */
	public static String delExistStr(String str,String str1){
		int length = str1.length();
		int str1Pos = str.indexOf(str1);
		if(StringUtils.isNotEmpty(str) && StringUtils.isNotEmpty(str1)){
			if(str1Pos!=-1){
				String a = str.substring(0,str1Pos);
				String b = str.substring(str1Pos+length,str.length());
				str = a+b;
			}
		}
		return str;
	}
	
	/**
	 * 验证String 非空
	 * @param <T>
	 * @param args
	 */
	
	public static <T> boolean isNotNullEmpty(T str){
		if(null!=str && StringUtils.isNotEmpty(str.toString())){
			return true;
		}
		return false;
	}
	
	
	/**
	 * bean 转 map
	 * @param obj
	 * @return
	 */
	public static Map<String, Object> transBean2Map(Object obj) {  
        if(obj == null){  
            return null;  
        }          
        Map<String, Object> map = new HashMap<String, Object>();  
        try {  
            BeanInfo beanInfo = Introspector.getBeanInfo(obj.getClass());  
            PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();  
            for (PropertyDescriptor property : propertyDescriptors) {  
                String key = property.getName();  
  
                // 过滤class属性  
                if (!key.equals("class")) {  
                    // 得到property对应的getter方法  
                    Method getter = property.getReadMethod();  
                    Object value = getter.invoke(obj);  
  
                    map.put(key, value);  
                }  
            }  
        } catch (Exception e) {  
            System.out.println("transBean2Map Error " + e);  
        }  
        return map;  
	}
	
	
	
	public static String conertTOstring(Object o){
		return o != null ? o.toString() : "";
	}
	
	
	public static int chineseLength(String value) {
		int valueLength = 0;
		String chinese = "[\u0391-\uFFE5]";
		/* 获取字段值的长度，如果含中文字符，则每个中文字符长度为2，否则为1 */ 
		for (int i = 0; i < value.length(); i++) {
			/* 获取一个字符 */ 
			String temp = value.substring(i, i + 1);
			/* 判断是否为中文字符 */ 
			if (temp.matches(chinese)) {
				/* 中文字符长度为2 */ 
				valueLength += 2;
			} else {
				/* 其他字符长度为1 */ 
				valueLength += 1;
			}
		}
		return valueLength;
	}
	
	//一、map转为json字符串
	public static String map2jsonstr(Map<String,?> map){
        return JSONObject.toJSONString(map);
    }
	//二、json字符串转Map对象
	public static Map<String,?> jsonstr2map(String jsonstr){
        return JSONObject.parseObject(jsonstr);
    }
	
	public static String zeroize(int num,int length){
		return String.format("%0"+length+"d", num);
	}

	public static void main(String[] args) {
//		System.out.println(zeroize(0,2));
		Map map = transBean2Map(new EnterpriseBrainRequest());
		System.out.println(map);
		
	}
	
}
