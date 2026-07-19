package com.kangjia.modules.service.suggest.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.kangjia.common.api.vo.Result;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.service.INeService;
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;
import com.kangjia.modules.service.suggest.service.ITsIndexTypeSaasService;
import com.kangjia.modules.service.suggest.util.InitRedisSuggestUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: saas化指标建议适用范围
 * @Author: jeecg-boot
 * @Date: 2021-04-07
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "saas指标建议文件上传")
@RestController
@RequestMapping("/suggest/upload")
public class SuggestUploadController {

	@Autowired
	private ITsIndexTypeSaasService tsIndexTypeSaasService;
	@Autowired
	private INeService neService;
	@Autowired
	private ICompanyService companyService;
	@Autowired
	private InitRedisSuggestUtil initRedisSuggestUtil;
	
	@ApiOperation(value = "上传指标建议信息", notes = "上传文件")
	@PostMapping(value = "/importSuggestInfo", consumes = "multipart/*", headers = "content-type=multipart/form-data")
	public Result<Object> importNeActiveInfo(@ApiParam(name = "import_file", value = "上传文件", required = true) MultipartFile multipartFile,
			@RequestParam(name = "resId", required = true) Integer resId,
			@RequestParam(name = "resType", required = false) Integer resType,
			@RequestParam(name = "templateDescribe", required = false) String templateDescribe,
			@RequestParam(name = "createBy", required = false) Integer createBy,
			@RequestParam(name = "resName", required = false) String resName,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		if (multipartFile == null) {
			MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
			Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
			multipartFile = fileMap.get("import_file");
		}

		log.info("导入建议指标开始");
		if (multipartFile == null || multipartFile.isEmpty()) {
			return Result.error("上传文件不可为空");
		}
		List<TsIndexResSaas> tidrsList = new ArrayList<TsIndexResSaas>();
		if(resType!=null && resType==2) {
			if(StringUtils.isBlank(resName)) {
				return Result.error("设备配置源不可为空");
			}
			String[] snArr = oConvertUtils.replaceSpecialStr(resName).trim().replace("。",",").replace("，",",").split(",");
			for(int i=0;i<snArr.length;i++) {
				Ne ne = neService.getNeBySn(snArr[i]);
				if(ne==null) {
					return Result.error("配置源："+snArr[i]+"，不正确");
				}
				TsIndexResSaas ts = new TsIndexResSaas(null,resType,ne.getNeId(),ne.getHierarchy(),1,createBy,new Date(),null,templateDescribe);
				tidrsList.add(ts);
			}
			
		}else {
			Company company = companyService.getById(resId);
			TsIndexResSaas ts = new TsIndexResSaas(null,resType,resId,company.getHierarchy(),1,createBy,new Date(),null,templateDescribe);
			tidrsList.add(ts);
		}
		if(tidrsList.size()==0){
			return Result.error("配置源不可为空");
		}
		Result<Object> result= null;
		try {
			result = tsIndexTypeSaasService.suggestUpload(multipartFile.getInputStream(),tidrsList);
			if(result.isSuccess()) {
				initRedisSuggestUtil.sendPostAsync();//初始化 redis缓存
			}
		} catch (Exception e) {
			log.error("导入建议指标失败",e);
			return Result.error("导入建议指标失败："+e.getMessage());
		} finally {
			try {
				multipartFile.getInputStream().close();
			} catch (Exception e) {
				log.error("导入建议指标时关闭流异常", e);
			}
		}
		return result;
	}

}
