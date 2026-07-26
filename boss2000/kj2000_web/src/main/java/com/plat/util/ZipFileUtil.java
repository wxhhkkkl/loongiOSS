package com.plat.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

/**
 * ZIP 压缩工具包
 * 
 * @author nz
 */
@Controller
@Scope(value = "prototype")
public class ZipFileUtil {
	private  Logger logger = Logger.getLogger(ZipFileUtil.class);
	/**
	 *功能:压缩多个文件成一个zip文件    
	 * @param srcfile：源文件列表    
	 * * @param zipfile：压缩后的文件   
	 */
	public void zipFiles(List<File> srcfile , String zipPath) {
		byte[] buf = new byte[1024];
		try {
			// ZipOutputStream类：完成文件或文件夹的压缩
			ZipOutputStream out = new ZipOutputStream(new FileOutputStream(
					new File(zipPath)));
			for (int i = 0; i < srcfile.size(); i++) {
				FileInputStream in = new FileInputStream(srcfile.get(i));
				out.putNextEntry(new ZipEntry(srcfile.get(i).getName()));
				int len;
				while ((len = in.read(buf)) > 0) {
					out.write(buf, 0, len);
				}
				out.closeEntry();
				in.close();
			}
			out.close();
			logger.info("压缩完成.");
		} catch (Exception e) {

		}
	}
	/**
	 *功能:压缩多个文件成一个文件输出流 
	 * @param srcfile：源文件列表    
	 * @param out：压缩文件输出到流
	 */
	public void zipFiles(List<File> srcfile ,OutputStream out) {
		byte[] buf = new byte[1024];
		try {
			// ZipOutputStream类：完成文件或文件夹的压缩
			ZipOutputStream zipOut = new ZipOutputStream(out);
			for (int i = 0; i < srcfile.size(); i++) {
				FileInputStream in = new FileInputStream(srcfile.get(i));
				zipOut.putNextEntry(new ZipEntry(srcfile.get(i).getName()));
				int len;
				while ((len = in.read(buf)) > 0) {
					zipOut.write(buf, 0, len);
				}
				zipOut.closeEntry();
				in.close();
			}
			zipOut.close();
			logger.info("压缩完成.");
		} catch (Exception e) {

		}
	}
	/**	 
	 *  把文件集合打成压缩包并输出到客户端浏览器中	 
	 *  @param request
	 *  @param response
	 *  @param srcFiles
	 *  @param downloadZipFileName
	 **/	
	public void ZipFiles(HttpServletRequest request, HttpServletResponse response, List<File> srcFiles, String downloadZipFileName) {	
		byte[] buf = new byte[4096];
		try {
			// Create the ZIP file	     
			// ZipOutputStream out = new ZipOutputStream(new FileOutputStream(zipPath));	     
			ZipOutputStream out = new ZipOutputStream(response.getOutputStream());//--设置成这样可以不用保存在本地，再输出， 通过response流输出,直接输出到客户端浏览器中。	      
			// Compress the files	     
			if (request.getHeader("User-Agent").toLowerCase().indexOf("firefox") > 0) {
				downloadZipFileName = new String(downloadZipFileName.getBytes("GB2312"),"ISO-8859-1");
			} else {// 对文件名进行编码处理中文问题	        	
				downloadZipFileName = java.net.URLEncoder.encode(downloadZipFileName, "UTF-8");// 处理中文文件名的问题	        	
				downloadZipFileName = new String(downloadZipFileName.getBytes("UTF-8"), "GBK");// 处理中文文件名的问题	        
			}	 
			response.reset(); // 重点突出	        
			response.setCharacterEncoding("UTF-8"); // 重点突出	        
			response.setContentType("application/x-msdownload");// 不同类型的文件对应不同的MIME类型 // 重点突出	        
			// inline在浏览器中直接显示，不提示用户下载	        
			// attachment弹出对话框，提示用户进行下载保存本地	        
			// 默认为inline方式	        
			response.setHeader("Content-Disposition", "attachment;filename="+downloadZipFileName);
			for (int i = 0; i < srcFiles.size(); i++) {
				File file = srcFiles.get(i);	
				FileInputStream in = new FileInputStream(file);
				// Add ZIP entry to output stream.	        
				String fileName = file.getName();
				out.putNextEntry(new ZipEntry(fileName));
				// Transfer bytes from the file to the ZIP file	        
				int len;
				while ( (len = in.read(buf)) > 0) {
					out.write(buf, 0, len);
				}
				// Complete the entry	        
				out.closeEntry();
				in.close();
			}
			// Complete the ZIP file	      
			out.close();
			logger.info("压缩完成.");
		}catch (Exception e) {
			logger.error(e);
		}
	}
	
	/**	 
	 *  把文件打成压缩包并输出到客户端浏览器中	 
	 *  @param request
	 *  @param response
	 *  @param srcFiles
	 *  @param downloadZipFileName
	 **/	
	public void ZipFile(HttpServletRequest request, HttpServletResponse response, File file) {	
		try {
			response.reset();
			String downloadZipFileName = file.getName();
			response.setContentType("application/msexcel;charset=UTF-8");
			if (request.getHeader("User-Agent").toLowerCase().indexOf("firefox") > 0) {
				downloadZipFileName = new String(downloadZipFileName.getBytes("GB2312"),"ISO-8859-1");
			} else {// 对文件名进行编码处理中文问题	        	
				downloadZipFileName = java.net.URLEncoder.encode(downloadZipFileName, "UTF-8");// 处理中文文件名的问题	        	
				downloadZipFileName = new String(downloadZipFileName.getBytes("UTF-8"), "GBK");// 处理中文文件名的问题	        
			}	 
			response.addHeader("Content-Disposition", "attachment;filename="+ downloadZipFileName);
			InputStream in = new FileInputStream(file.getPath());
			int len = 0;
			 //5.创建数据缓冲区
			byte[] buffer = new byte[1024];
			//6.通过response对象获取OutputStream流
			OutputStream out = response.getOutputStream();
			 //7.将FileInputStream流写入到buffer缓冲区
			while ((len = in.read(buffer)) > 0) {
				//8.使用OutputStream将缓冲区的数据输出到客户端浏览器
				out.write(buffer,0,len);
			}
			in.close();
			
		} catch (Exception e) {

			e.printStackTrace();

		}	

	}
	
}
