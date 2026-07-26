package com.plat.util;



import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

/**
 *html转pdf
 * @author  nz 
 */
@Controller
@Scope(value="prototype")
public class HtmlToPdfUtil {
    //wkhtmltopdf在系统中的路径
    private static  String toPdfTool = "D:/wkhtmltopdf/bin/wkhtmltopdf.exe";
    private static String pdfDestPath = "/data/apache-tomcat-7.0.88/temp/PDF/";
    private static Logger logger = Logger.getLogger(HtmlToPdfUtil.class);
    static{
    	findExecutable();
    }
    public static void findExecutable()
    {
      try
      {
        String osname = System.getProperty("os.name").toLowerCase();
        boolean isWindows = osname.contains("windows");
        if(isWindows){//windows
        	pdfDestPath="F:\\PDF/";
        }
        
        File file = new File(pdfDestPath);
        if(!file .exists()) {
        	file.mkdirs();
        }
        if(!file .exists()) {
        	file=new File(System.getProperty("user.dir"));
        }
        if(!file.isDirectory()) {
        	logger.error("PDF生成路径错误");
        }
        String cmd = isWindows ? "where.exe wkhtmltopdf" : "which wkhtmltopdf";

        Process p = Runtime.getRuntime().exec(cmd);
        p.waitFor();
        InputStream in=p.getInputStream();

        BufferedReader br=new BufferedReader(new InputStreamReader(in,"utf-8"));
        logger.info("sssssssss");
        StringBuffer buffer = new StringBuffer();
        String line = " ";
        while ((line = br.readLine()) != null){
             buffer.append(line);
        }
        logger.info(buffer);
       
//        String text = IOUtils.toString(p.getInputStream(), Charset.defaultCharset().toString()).trim();
//        logger.info("Wkhtmltopdf command found in classpath:"+ text);
        if(StringUtils.isNotBlank(buffer.toString())){
        	toPdfTool = buffer.toString();
        }
        
      } catch (Exception e) {
        logger.error("Fatal:", e);
      }

    }
    
    /**
     * 同步html转pdf
     * @param srcPath html路径，可以是硬盘上的路径，也可以是网络路径
     * @param pdfFileName pdf保存文件名称,需带后缀.pdf
     * @return 转换成功返回 文件路径
     */
    public String convert(String reportType,String srcPath, String pdfFileName){
    	logger.info("开始生成打印文件");
    	String result = (pdfDestPath+pdfFileName);
    	logger.info(result);
        File file = new File(result);
        File parent = file.getParentFile();
        //如果pdf保存路径不存在，则创建路径
        if(!parent.exists()){
            parent.mkdirs();
        }
        String cmd = getCmdContext(reportType,srcPath, result);
        try{
            Process proc = Runtime.getRuntime().exec(cmd);
            HtmlToPdfInterceptor error = new HtmlToPdfInterceptor(proc.getErrorStream());
            InputStreamReader isr = new InputStreamReader(proc.getInputStream(), "utf-8");
            BufferedReader br = new BufferedReader(isr);
            String line = null;
            while ((line = br.readLine()) != null) {
                logger.info(line.toString()); //输出内容
            }
            error.start();
            proc.waitFor();
        }catch(Exception e){
            result = "";
            logger.error(e);
        }
        logger.info("打印文件生成结束");
        return result;
    }

	private String getCmdContext(String reportType,String srcPath, String result) {
		StringBuilder cmd = new StringBuilder();
        cmd.append(toPdfTool);
//        cmd.append(" ");
       // cmd.append("  --header-line");//页眉下面的线
     //   cmd.append("  --header-center  ");//页眉中间内容
        //cmd.append("  --margin-top 30mm ");//设置页面上边距 (default 10mm) 
        //cmd.append(" --header-spacing 10 ");//    (设置页眉和内容的距离,默认0)
        cmd.append(" --encoding UTF-8");
        cmd.append(" --load-error-handling ignore");//指定当页面加载失败后的动作，可以指定为：abort(中止)、 ignore(忽略)、skip(跳过)；(默认值是：abort)
        cmd.append(" --javascript-delay 1000");//延迟一定的毫秒等待javascript 执行完成(默认值是200)
        //cmd.append(" --debug-javascript"); //显示javascript调试输出的信息(默认不显示)
        //保险报告124 首页标题文字显示不全的问题，但是打开会导致心功仪会导致页面显示不全
        //if(!reportType.startsWith("71")){//心功仪报告
        	//cmd.append(" --disable-smart-shrinking");//不使用智能收缩策略（默认使用收缩策略）
        //}
        //710报告加入了ready 
        //cmd.append(" --window-status ready");//Wait until window.status is equal to this string before rendering page  页面在加载完成后开始执行。页面需要设置window.status="ready"
        cmd.append(" \"");
        cmd.append(srcPath);
        cmd.append("&language=zh\"");
        cmd.append(" ");
        cmd.append(result);
        String cmdStr = cmd.toString();
        logger.info("cmd="+cmdStr);
        
		return cmdStr;
	}
    
    /**
     * 异步html转pdf
     * @param srcPath html路径，可以是硬盘上的路径，也可以是网络路径
     * @param pdfFileName pdf保存文件名称,需带后缀.pdf
     * @return 转换成功返回 文件路径
     */
    public  String SyncConvert(String reportType,String srcPath, String pdfFileName){
    	String result = pdfDestPath+DateUtil.getCurrentDate()+File.separator+pdfFileName;
    	logger.info("temp file path:"+result);
        File file = new File(result);
        File parent = file.getParentFile();
        //如果pdf保存路径不存在，则创建路径
        if(!parent.exists()){
            parent.mkdirs();
        }
        String cmd = getCmdContext(reportType,srcPath, result);
        try{
            Process proc = Runtime.getRuntime().exec(cmd);
            HtmlToPdfInterceptor error = new HtmlToPdfInterceptor(proc.getErrorStream());
            HtmlToPdfInterceptor output = new HtmlToPdfInterceptor(proc.getInputStream());
            error.start();
            output.start();
            proc.waitFor();
        }catch(Exception e){
            result = "";
            logger.error(e);
        }
        return result;
    }
    public static void main(String[] args) {
    	//HtmlToPdfUtil ht = new HtmlToPdfUtil();
        //String path = ht.convert("http://kj101.jiankangzhan.com/print/print130_kh3.html?reportId=KH503KS0001546U190722162105852&viewType=2", "aaa123456.pdf");
        //System.out.println(path);
    	File file = new File("F:\\PDF/2019-07-25/aaa123456.pdf");
    	System.out.println(file.getAbsolutePath());
    	System.out.println(file.getName());
    	System.out.println(file.getPath());
    	
    	
    }
}
