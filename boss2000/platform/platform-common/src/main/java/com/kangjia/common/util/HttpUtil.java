package com.kangjia.common.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HttpUtil {
	/**
     * 判断字符串是否为URL
     * @param urls 用户头像key
     * @return true:是URL、false:不是URL
     */
    public static boolean isHttpUrl(String urls) {
        boolean isurl = false;
        String regex = "(http|https):\\/\\/([\\w.]+\\/?)\\S*";//设置正则表达式

        Pattern pat = Pattern.compile(regex,Pattern.CASE_INSENSITIVE);//比对
        Matcher mat = pat.matcher(urls.trim());
        isurl = mat.matches();//判断是否匹配
        return isurl;
    }
    
    public static void main(String[] args) {
    	System.out.println(isHttpUrl("http://qpkj-ysc.jiankangzhan.com"));
    }
}
