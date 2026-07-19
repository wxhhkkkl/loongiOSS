package com.kangjia.common.util;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.aliyun.oss.OSSClient;
import com.aliyun.oss.model.ListObjectsRequest;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectResult;

import lombok.extern.slf4j.Slf4j;

/**
 * @Author cwh
 * @Date 2018/12/18 10:46.
 */
@Slf4j
@Component
public class FileUtil {
    private OSSClient client=null;
    @Value("${jiankangzhan.oss.endpoint}")
    private String endpoint;
    @Value("${jiankangzhan.oss.accessKeyId}")
    private String accessKeyId;
    @Value("${jiankangzhan.oss.accessKeySecret}")
    private String accessKeySecret;
    @Value("${jiankangzhan.oss.bucket}")
    private String BUCKET;
    @Value("${jiankangzhan.oss.imagedomain}")
    private String imagedomain;
    
    public interface Module{
        /**
         * 商品封面
         */
        String COURSE="course";
        /**
         * 轮播图
         */
        String CyclLEPIC="cycllepic";
        /**
         * 新闻公告
         */
        String NEWS="news";
        /**
         * 头像
         */
        String HEADPIC="headpic";
        /**
         * 公司相关
         */
        String COMPANY="company";
        /**
         * 临时文件
         */
        String TEMP="temp";
        /**
         * 商品资料
         */
        String COURSEFILE="coursefile";
        /**
         * 编辑器
         */
        String EDITOR="editor";
        /**
         * 老师
         */
        String TEACHER="teacher";

    }
    private void init(){
        try{
            client=new OSSClient(endpoint,accessKeyId, accessKeySecret);
        }catch(Exception e){
            log.error("OSS-client初始化失败，原因："+e);
        }
    }

    /**
     *
     * @param mFile 原始文件路径
     * @param module 模块,必须是Module里的值，如果不是则会存到temp中
     * @param company  公司id，如果是公用的，可以为空
     * @return
     * @throws
     */
    public String upload(MultipartFile mFile, String module, String company) throws Exception{
    	String returnPath="";
        // 初始化OSSClient
        init();
        String fileName=mFile.getOriginalFilename();//generateFileName(mFile.getOriginalFilename());
        String path=getPath(module,company,fileName);
        // 构造ListObjectsRequest请求
        ListObjectsRequest listObjectsRequest = new ListObjectsRequest(BUCKET);
        // "/" 为文件夹的分隔符
        listObjectsRequest.setDelimiter("/");
        String[] folders=path.split("/");
        // 获取指定文件的输入流
        InputStream content = mFile.getInputStream();
        // 创建上传Object的Metadata
        ObjectMetadata meta = new ObjectMetadata();
        if(isImage(fileName)){
            meta.setContentType("image/jpeg");
        }
        // 必须设置ContentLength
        meta.setContentLength(mFile.getSize());
        // 上传Object.
        PutObjectResult result = client.putObject(BUCKET, path, content, meta);
        if(result!=null) {
        	log.info("上传OSS文件："+result.getETag());
        }
        returnPath = path;
//        if(isImage(mFile.getOriginalFilename())){
//        	returnPath = getImageURL(mFile.getOriginalFilename());
//        }else{
//        returnPath = path;
//        }
        if(StringUtils.isNotBlank(returnPath)) {
        	returnPath=imagedomain +"/"+ returnPath;
        }
        return returnPath;
   }


    public String generateFileName(String path){
        String suffix = "";
        String name = "";
        if(path.lastIndexOf(".")!=-1){
            suffix=path.substring(path.lastIndexOf("."));
        }
        return UUID.randomUUID().toString() + suffix;
    }

    /**
     * 获取文件夹
     * @param company
     * @return
     */
    private String getPath(String module,String company,String fileName){
        String folder="kangjia";
        if(StringUtils.isNotBlank(module)){
            if(Module.COMPANY.equals(module)
                    || Module.COURSE.equals(module)
                    || Module.CyclLEPIC.equals(module)
                    || Module.EDITOR.equals(module)
                    || Module.HEADPIC.equals(module)
                    || Module.NEWS.equals(module)
                    || Module.TEMP.equals(module)
                    || Module.COURSEFILE.equals(module)
                    || Module.TEACHER.equals(module)
                    ){
                folder=module;
            }
        }
        SimpleDateFormat sdf=new SimpleDateFormat("yyyyMMdd");
        String date=sdf.format(new Date());
        if(StringUtils.isNotBlank(company)){
            folder+="/"+company+"/"+date+"/";
        }else{
            folder+="/public/"+date+"/";
        }
        folder+=fileName;
        return folder;
    }

    /**
     * 判断是否为图像
     * @param name
     * @return
     */
    private Boolean isImage(String name){
        String[] type={"jpg","png","bmp","gif","jpeg"};
        String suffixName=name.substring(name.lastIndexOf(".")+1).toLowerCase();
        boolean isImage=false;
        for(int i=0;i<type.length;i++){
            if(suffixName.equals(type[i])){
                isImage=true;
            }
        }
        return isImage;
    }

    public String getImageURL(String fileName){
        String path=fileName+"@1wh.jpg";
        return path;
    }
}
