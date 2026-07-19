
package com.plat.util;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
/** 
 * 异步输出
 * @author nz
 *  
 */
@Controller
@Scope(value="prototype")
public class HtmlToPdfInterceptor extends Thread {
    private InputStream is;
    private static Logger logger = Logger.getLogger(HtmlToPdfInterceptor.class);
    public HtmlToPdfInterceptor(InputStream is){
        this.is = is;
    }
    
    public void run(){
        try{
            InputStreamReader isr = new InputStreamReader(is, "utf-8");
            BufferedReader br = new BufferedReader(isr);
            String line = null;
            while ((line = br.readLine()) != null) {
            	logger.info(line.toString()); //输出内容
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
