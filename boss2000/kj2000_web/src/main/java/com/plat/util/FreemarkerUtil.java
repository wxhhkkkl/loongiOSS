package com.plat.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;


import freemarker.template.Configuration;
import freemarker.template.DefaultObjectWrapper;
import freemarker.template.Template;

public class FreemarkerUtil {
	
	private static Configuration cfg = new Configuration();
	
	static{
		cfg.setObjectWrapper(new DefaultObjectWrapper());
		cfg.setNumberFormat("0.######");
		cfg.setEncoding(Locale.CHINA, "UTF-8");
		try {
			cfg.setDirectoryForTemplateLoading(new File(FreemarkerUtil.class.getResource("/").getPath() +"../../"+"templates/"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
      
	
	public static String freeMarkerToString(String templateName, Map<String, Object> data) throws Exception {
			Template temp = cfg.getTemplate(templateName);
			temp.setEncoding("UTF-8");
			StringWriter sw = new StringWriter();
			BufferedWriter writer = new BufferedWriter(sw);
			temp.process(data, writer);
			return sw.getBuffer().toString();
	}
	
	public static void  freeMarkerToHtml(HttpServletResponse response, String templateName, Map<String, Object> data) throws Exception {
		Template temp = cfg.getTemplate(templateName);
		temp.setEncoding("UTF-8");
		StringWriter sw = new StringWriter();
		BufferedWriter writer = new BufferedWriter(sw);
		temp.process(data, writer);
		String xml = sw.getBuffer().toString();
		response.setContentType("text/html;charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();
		out.write(xml);
		writer.close();
		out.flush();
		out.close();
}
	
}
