/** 
 * <pre>项目名称:kj2000_core 
 * 文件名称:PasswdYearcardUtil.java 
 * 包名:com.plat.util 
 * 创建日期:2018年11月19日下午3:31:07 
 * Copyright (c) 2018, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.util;

import java.util.List;
import java.util.Stack;
import java.util.UUID;
import java.util.Vector;

/** 
 * <pre>项目名称：kj2000_core    
 * 类名称：PasswdYearcardUtil    
 * 类描述：生成口令年卡    
 * 创建人：LZB
 * 创建时间：2018年11月19日 下午3:31:07    
 * 修改人：LZB
 * 修改时间：2018年11月19日 下午3:31:07    
 * 修改备注：       
 * @version </pre>    
 */
public class PasswdYearcardUtil {
	/**
	 * <pre>generateShortUuid(创建口令码)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月19日 下午3:32:28    
	 * 修改人：LZB
	 * 修改时间：2018年11月19日 下午3:32:28    
	 * 修改备注： 
	 * @return</pre>
	 */
	public static String generateShortUuid() {
		StringBuffer shortBuffer = new StringBuffer();
		String uuid = UUID.randomUUID().toString().replace("-", "");
		for (int i = 0; i < 8; i++) {
			String str = uuid.substring(i * 4, i * 4 + 4);
			int x = Integer.parseInt(str, 16);
			shortBuffer.append(chars[x % 36]);
		}
		return shortBuffer.toString();
	}
	public static String[] chars = new String[] { "a", "b", "c", "d", "e", "f",
			"g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t",
			"u", "v", "w", "x", "y", "z", "0", "1", "2", "3", "4", "5", "6",
			"7", "8", "9", "A", "B", "C", "D", "E", "F", "G", "H", "J", "K",
			"L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X",
			"Y", "Z" };
	//生成6位的
	public static String generateShortUuid(int num) {
		StringBuffer shortBuffer = new StringBuffer();
		String uuid = UUID.randomUUID().toString().replace("-", "");
		for (int i = 0; i < num; i++) {
			String str = uuid.substring(i * 4, i * 4 + 4);
			int x = Integer.parseInt(str, 16);
			shortBuffer.append(chars[x % 36]);
		}
		return shortBuffer.toString();
	}
	
	/**
	 * <pre>strrev(创建年卡)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 上午10:18:51    
	 * 修改人：LZB
	 * 修改时间：2018年11月20日 上午10:18:51    
	 * 修改备注： 
	 * @param str
	 * @return</pre>
	 */
	static String strrev(String str) {
		if (str == null)
			return "";
		String revstr = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			revstr += str.charAt(i);
		}

		return revstr;
	}

	public static String generateMasterCardNumber(String ccnumber) {
		return credit_card_number(ccnumber, 16, 1)[0];
	}
	
	public static String[] credit_card_number(String ccnumber, int length,
			int howMany) {

		Stack<String> result = new Stack<String>();
		for (int i = 0; i < howMany; i++) {
			result.push(completed_number(ccnumber, length));
		}

		return result.toArray(new String[result.size()]);
	}
	
		static String completed_number(String prefix, int length) {

		String ccnumber = prefix;

		while (ccnumber.length() < (length - 1)) {
			ccnumber += new Double(Math.floor(Math.random() * 10)).intValue();
		}

		String reversedCCnumberString = strrev(ccnumber);

		List<Integer> reversedCCnumberList = new Vector<Integer>();
		for (int i = 0; i < reversedCCnumberString.length(); i++) {
			reversedCCnumberList.add(new Integer(String
					.valueOf(reversedCCnumberString.charAt(i))));
		}

		int sum = 0;
		int pos = 0;

		Integer[] reversedCCnumber = reversedCCnumberList
				.toArray(new Integer[reversedCCnumberList.size()]);
		while (pos < length - 1) {

			int odd = reversedCCnumber[pos] * 2;
			if (odd > 9) {
				odd -= 9;
			}

			sum += odd;

			if (pos != (length - 2)) {
				sum += reversedCCnumber[pos + 1];
			}
			pos += 2;
		}

		int checkdigit = new Double(
				((Math.floor(sum / 10) + 1) * 10 - sum) % 10).intValue();
		ccnumber += checkdigit;

		return ccnumber;

	}

	public static void main(String[] args) {
//		String card = "20";
//		String cardNumber = generateMasterCardNumber(card);
//		System.out.println(cardNumber);

	}
	
}
