package com.plat.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.apache.commons.lang.StringUtils;


public class DateUtil {
	
	 
	public static final String TIME_FORMAT_1 = "yyyy-MM-dd HH:mm:ss";
	
	public static final String TIME_FORMAT_2 = "yyyyMMddHHmmssSSS";

	public static final String DATE_FORMAT_1 = "yyyy-MM-dd";

	public static final String DATE_FORMAT_2="yyyy-MM";
	
	public static final String DATE_FORMAT_3="yyyy";
	
	public static final String DATE_FORMAT_CH="yyyy年M月d日";

	public static Date date = null;

	public static DateFormat dateFormat = null;

	public static Calendar calendar = null;

	
	public static String getCurrentTime() {
		SimpleDateFormat format = new SimpleDateFormat(TIME_FORMAT_1);
		return format.format(new Date());
	}

	public static String getCurrentDate() {
		SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT_1);
		return format.format(new Date());
	}
	
	public static String getCurrentMonth() {
		SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT_2);
		return format.format(new Date());
	}
	
	public static String getCurrentYear() {
		SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT_3);
		return format.format(new Date());
	}

	/**
     * 当前季度的开始月
     *
     * @return
     */
    public static String getCurrentQuarterStartMonth() {
        String now = getQuarterStartMonth(new Date());
        return now;
    }
    /**
     * 当前季度的结束月
     *
     * @return
     */
    public static String getCurrentQuarterEndMonth() {
        String now = getQuarterEndMonth(new Date());
        return now;
    }
    
    public static String getQuarterStartMonth(Date date) {
    	calendar = Calendar.getInstance();
		calendar.setTime(date);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        String now = null;
        try {
            if (currentMonth >= 1 && currentMonth <= 3)
                calendar.set(Calendar.MONTH, 0);
            else if (currentMonth >= 4 && currentMonth <= 6)
                calendar.set(Calendar.MONTH, 3);
            else if (currentMonth >= 7 && currentMonth <= 9)
                calendar.set(Calendar.MONTH, 4);
            else if (currentMonth >= 10 && currentMonth <= 12)
                calendar.set(Calendar.MONTH, 9);
            calendar.set(Calendar.DATE, 1);
            now = new SimpleDateFormat(DATE_FORMAT_2).format(calendar.getTime());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return now;
    }
    
    public static String getQuarterEndMonth(Date date) {
    	calendar = Calendar.getInstance();
		calendar.setTime(date);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        String now = null;
        try {
        	if (currentMonth >= 1 && currentMonth <= 3) {
                calendar.set(Calendar.MONTH, 2);
                calendar.set(Calendar.DATE, 31);
            } else if (currentMonth >= 4 && currentMonth <= 6) {
                calendar.set(Calendar.MONTH, 5);
                calendar.set(Calendar.DATE, 30);
            } else if (currentMonth >= 7 && currentMonth <= 9) {
                calendar.set(Calendar.MONTH, 8);
                calendar.set(Calendar.DATE, 30);
            } else if (currentMonth >= 10 && currentMonth <= 12) {
                calendar.set(Calendar.MONTH, 11);
                calendar.set(Calendar.DATE, 31);
            }
            now = new SimpleDateFormat(DATE_FORMAT_2).format(calendar.getTime());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return now;
    }
	

	public static String getCurrentString(String format) {
		return getDateString(new Date(), format);
	}

	public static String getDateString(Date date, String format) {
		SimpleDateFormat formater = new SimpleDateFormat(format);
		return formater.format(date);
	}

	public static String getCurrentTimeWithMS() {
		SimpleDateFormat format = new SimpleDateFormat(TIME_FORMAT_2);
		return format.format(new Date());
	}

	public static long getMinuteBetween(Date date1, Date date2) {
		long result = 0L;
		try {
			result = (date2.getTime() - date1.getTime()) / 60000;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	

	public static long getDayBetween(Date date1, Date date2) {
		long result = 0L;
		try {
			result = (date2.getTime() - date1.getTime()) / (24*60*60*1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}


	public static Date parseDate(String dateStr, String format) {
		try {
			dateFormat = new SimpleDateFormat(format);
			// String dt = dateStr.replaceAll("-", "/");
			if ((!dateStr.equals("")) && (dateStr.length() < format.length())) {
				dateStr += format.substring(dateStr.length()).replaceAll("[YyMmDdHhSs]", "0");
			}
			date = (Date) dateFormat.parse(dateStr);
		} catch (Exception e) {
		}
		return date;
	}

	public static Date parseDate(String dateStr) {
		return parseDate(dateStr, DATE_FORMAT_1);
	}
	
	public static Date parseDateYM(String dateStr) {
		return parseDate(dateStr, DATE_FORMAT_1);
	}
	public static Date parseDateYmH(String dateStr) {
		return parseDate(dateStr, TIME_FORMAT_1);
	}
	public static String format(Date date, String format) {
		String result = "";
		try {
			if (date != null) {
				dateFormat = new SimpleDateFormat(format);
				result = dateFormat.format(date);
			}
		} catch (Exception e) {
		}
		return result;
	}

	public static String format(Date date) {
		return format(date, TIME_FORMAT_1);
	}

	public static int getYear(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.YEAR);
	}

	public static int getMonth(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.MONTH) + 1;
	}

	public static int getDay(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.DAY_OF_MONTH);
	}

	public static int getHour(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.HOUR_OF_DAY);
	}

	public static int getMinute(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.MINUTE);
	}

	public static int getSecond(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.SECOND);
	}

	public static long getMillis(Date date) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.getTimeInMillis();
	}

	public static String getDate(Date date) {
		return format(date, "yyyy/MM/dd");
	}

	public static String getTime(Date date) {
		return format(date, "HH:mm:ss");
	}

	public static String getDateTime(Date date) {
		return format(date, "yyyy/MM/dd HH:mm:ss");
	}

	public static Date addDate(Date date, int day) {
		calendar = Calendar.getInstance();
		long millis = getMillis(date) + ((long) day) * 24 * 3600 * 1000;
		calendar.setTimeInMillis(millis);
		return calendar.getTime();
	}
	
	
	public static String addDateFormat(Date date, int day){
		Date da = addDate(date, day);
		return format(da);
	}

	public static int diffDate(Date date, Date date1) {
		return (int) ((getMillis(date) - getMillis(date1)) / (24 * 3600 * 1000));
	}

	public static String getMonthBegin(String strdate) {
		date = parseDate(strdate);
		return format(date, "yyyy-MM") + "-01";
	}

	public static String getMonthEnd(String strdate) {
		date = parseDate(getMonthBegin(strdate));
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.MONTH, 1);
		calendar.add(Calendar.DAY_OF_YEAR, -1);
		return formatDate(calendar.getTime());
	}

	public static String formatDate(Date date) {
		return formatDateByFormat(date, DATE_FORMAT_1);
	}

	public static String formatDateByFormat(Date date, String format) {
		String result = "";
		if (date != null) {
			try {
				SimpleDateFormat sdf = new SimpleDateFormat(format);
				result = sdf.format(date);
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		return result;
	}

	/**
	 * 给定日期获取中文星期
	 * 
	 * @param date
	 * @return
	 */
	public static String getWeekZh(Date date) {
		String[] weekDays = { "星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六" };
		calendar = Calendar.getInstance();
		calendar.setTime(date);

		int week = calendar.get(Calendar.DAY_OF_WEEK) - 1;
		if (week < 0) {
			week = 0;
		}

		return weekDays[week];
	}

	/**
	 * 将HH:mm:ss 格式时间转化为秒数
	 * 
	 * @param time
	 * @return
	 */
	public static Integer timeFormat(String time) {
		if (StringUtils.isBlank(time)) {
			return null;
		}

		String[] strs = time.split(":");
		return Integer.parseInt(strs[0]) * 3600 + Integer.parseInt(strs[1]) * 60
				+ Integer.parseInt(strs[2]);
	}

	/**
	 * 将秒数转化成HH:mm:ss时间格式
	 * 
	 * @param time
	 * @return
	 */
	public static String timeParse(Integer time) {
		int h = time / 3600;
		int m = (time - h * 3600) / 60;
		int s = time % 60;
		return h + ":" + m + ":" + s;
	}

	/**
	 * 日期运算
	 * 
	 * @param date
	 *            按某个日期计算
	 * @param calendarType
	 *            如Calendar.DAY_OF_WEEK等
	 * @param digit
	 *            具体计算数字
	 * @return Date
	 */
	public static Date dateDiff(Date date, int calendarType, int digit) {
		if (date != null) {
			return calendarDiff(date, calendarType, digit).getTime();
		}
		return null;
	}
	

	/**
	 * 日期运算
	 * 
	 * @param date
	 *            按某个日期计算
	 * @param calendarType
	 *            如Calendar.DAY_OF_WEEK等
	 * @param digit
	 *            具体计算数字
	 * @return Calendar
	 */
	public static Calendar calendarDiff(Date date, int calendarType, int digit) {
		calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(calendarType, digit);
		return calendar;
	}
	
	/**
	 * 日期运算
	 * 
	 * @param dateStr
	 *            按某个日期计算
	 * @param calendarType
	 *            如Calendar.DAY_OF_WEEK等
	 * @param digit
	 *            具体计算数字
	 * @param format
	 *            日期格式
	 * @return String
	 */
	public static String dateDiff(String dateStr, int calendarType, int digit,String format) {
		if (StringUtils.isNotBlank(dateStr)) {
			Date date = DateUtil.parseDate(dateStr,format);
			return DateUtil.format(DateUtil.dateDiff(date, calendarType, digit), format);
		}
		return null;
	}
	
	
	
	/**
	 * 计算日期是当月的第几周
	 * @param dateString
	 * @return
	 * @throws ParseException
	 */
	public static int getWeekofMonth(String dateString) throws ParseException{
		
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_1);
		Date date = sdf.parse(dateString);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.setFirstDayOfWeek(Calendar.MONDAY);//设置星期一为一周的第一天。
		int weekOfMonth = calendar.get(Calendar.WEEK_OF_MONTH);
		return weekOfMonth;
	}
	/**
	 * 传入月份的最后一天
	 * @param sDate1
	 * @return
	 */
	public static Date getLastDayOfMonth(String dateStr)   { 
		
		Date  sDate1 = parseDate(dateStr,"yyyy-MM");
        Calendar cDay1 = Calendar.getInstance();  
        cDay1.setTime(sDate1);  
        final int lastDay = cDay1.getActualMaximum(Calendar.DAY_OF_MONTH);  
        Date lastDate = cDay1.getTime();  
        lastDate.setDate(lastDay);  
        return lastDate;  
	}  

	/**
	 * 输入两个日期，返回两个日期之间所有日期（包含输入两个日期）
	 * @param startDay
	 * @param endDay
	 * @return
	 */
	public static List<String> getSpaceDay(Calendar startDay, Calendar endDay) {  
		  // 给出的日期开始日比终了日大则不执行打印  
		  List<String> dateList = new ArrayList<String>();
		  DateFormat FORMATTER = new SimpleDateFormat(DATE_FORMAT_1);
		  if (startDay.compareTo(endDay) == 0) {
			  dateList.add(FORMATTER.format(startDay.getTime()));
			  return dateList;  
		  }else if(startDay.compareTo(endDay) > 0){
			  return dateList;
		  }
		  dateList.add(FORMATTER.format(startDay.getTime()));
		  Calendar currentPrintDay = startDay;  
		  while (true) {  
		     currentPrintDay.add(Calendar.DATE, 1);   // 日期加一  
		     if (currentPrintDay.compareTo(endDay) == 1) {   // 日期加一后判断是否达到终了日，达到则终止打印  
		        break;  
		     }  
		     dateList.add(FORMATTER.format(currentPrintDay.getTime()));  
		  }  
		  return dateList;
		 }  
	

	
	/**
	 * 获取今天是几月（数字：1、2、3...）
	 * @return
	 */
	public static int getDayOfMonth(){
		Calendar calendar = Calendar.getInstance();
		return calendar.get(calendar.DAY_OF_MONTH);
	}
	
	/**
	 * 获取当前日期是某一年中的第几天
	 * @param date
	 * @return
	 */
	public static int getDayOfYear(Date date){
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.DAY_OF_YEAR);
	}

	/**
	 * 获取昨天的字符串日期
	 */
	public static String getYestodayString(){
		Calendar caldendar = Calendar.getInstance();
		caldendar.add(Calendar.DATE,-1);
		Date d = caldendar.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_1);
		return sdf.format(d);
	}
	
	/**
	 * 获取昨天的字符串时间
	 */
	public static String getYestodayTimeString(){
		
		return getSpecifiedDayString(-1,TIME_FORMAT_1);
	}
	
	/**
	 * 获取特定日期
	 * @param interval 负数返回当前日期之前N日，正数返回当前日期之后N日
	 * @param format 时间格式
	 * 
	 */
	public static String getSpecifiedDayString(int interval,String format){
		Calendar caldendar = Calendar.getInstance();
		caldendar.add(Calendar.DATE,interval);
		Date d = caldendar.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(format);
		return sdf.format(d);
	}
	
	/**
	 * 获取当月第一天
	 */
	public static String getFirstMonthDay() {
		Calendar c = Calendar.getInstance();    
	    c.add(Calendar.MONTH, 0);
	    c.set(Calendar.DAY_OF_MONTH,1);//设置为1号,当前日期既为本月第一天 
	    SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_1);
		return sdf.format(c.getTime());
	}
	
	/**
	 * 获取当月最后一天
	 */
	public static String getLastMonthDay() {
		Calendar ca = Calendar.getInstance();    
        ca.set(Calendar.DAY_OF_MONTH, ca.getActualMaximum(Calendar.DAY_OF_MONTH));  
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_1);
		return sdf.format(ca.getTime());
	}
	
	/**  
     * 计算两个日期之间相差的天数  
     * @param smdate 较小的时间
     * @param bdate  较大的时间
     * @return 相差天数  
     */
	public static int daysBetween(String smdate, String bdate)throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_1);
		Calendar cal = Calendar.getInstance();
		cal.setTime(sdf.parse(smdate));
		long time1 = cal.getTimeInMillis();
		cal.setTime(sdf.parse(bdate));
		long time2 = cal.getTimeInMillis();
		long between_days = (time2 - time1) / (1000 * 3600 * 24);

		return Integer.parseInt(String.valueOf(between_days));
	}
	
	public static String getCurrentWeekMonday(){
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_1,Locale.CHINA);
		Calendar cal = Calendar.getInstance(Locale.CHINA);
		cal.setFirstDayOfWeek(Calendar.MONDAY);//设置一周的第一天为周一
		cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
		return sdf.format(cal.getTime());
	}
	
	public static String getCurrentMonthFirstDay(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM",Locale.CHINA);
		Calendar cal = Calendar.getInstance(Locale.CHINA);
		return sdf.format(cal.getTime()) + "-01";
	}
	
	public static Date GetNextiDate(Date date, int i) {
		long ni = date.getTime()-(i * 1000 * 60 * 60 * 24);
		System.out.println(ni);
		Date ndate = new Date(ni);
		return ndate;
	}
	
	/**
     * 获取两个日期相差的月数
     */
	public static int getMonthDiff(Date d1, Date d2) {
		Calendar c1 = Calendar.getInstance();
		Calendar c2 = Calendar.getInstance();
		c1.setTime(d1);
		c2.setTime(d2);
		int year1 = c1.get(Calendar.YEAR);
		int year2 = c2.get(Calendar.YEAR);
		int month1 = c1.get(Calendar.MONTH);
		int month2 = c2.get(Calendar.MONTH);
		int day1 = c1.get(Calendar.DAY_OF_MONTH);
		int day2 = c2.get(Calendar.DAY_OF_MONTH);
		int yearInterval = year1 - year2;
		if (month1 < month2 || month1 == month2 && day1 < day2){
			yearInterval--;
		};
		int monthInterval = (month1 + 12) - month2;
		if (day1 < day2){
			monthInterval--;
		};
		monthInterval %= 12;
		int monthsDiff = Math.abs(yearInterval * 12 + monthInterval);
		return monthsDiff;
	}
	
	public static List<String> getMonthBetween(String minDate, String maxDate,String dateFormat) throws Exception {
	    ArrayList<String> result = new ArrayList<String>();
	    SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);//格式化为年月

	    Calendar min = Calendar.getInstance();
	    Calendar max = Calendar.getInstance();

	    min.setTime(sdf.parse(minDate));
	    min.set(min.get(Calendar.YEAR), min.get(Calendar.MONTH), 1);

	    max.setTime(sdf.parse(maxDate));
	    max.set(max.get(Calendar.YEAR), max.get(Calendar.MONTH), 2);

	    Calendar curr = min;
	    while (curr.before(max)) {
	     result.add(sdf.format(curr.getTime()));
	     curr.add(Calendar.MONTH, 1);
	    }

	    return result;
	  }
	
	
	public static void main(String[] args){
//		System.out.println(DateUtil.getSpecifiedDayString(0,DateUtil.TIME_FORMAT_1));
		try {
//			List<String> moList = getMonthBetween("2020-04", "2020-04",DateUtil.DATE_FORMAT_2);
//			Date fDate = dateDiff(new Date(), Calendar.DATE, -1);
//			String d = format(fDate);
			String now = getQuarterEndMonth(new SimpleDateFormat(DATE_FORMAT_1).parse("2020-10-29"));
			System.out.println(now);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
