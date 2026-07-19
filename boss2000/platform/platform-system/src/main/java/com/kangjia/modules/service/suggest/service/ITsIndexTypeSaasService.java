package com.kangjia.modules.service.suggest.service;

import java.io.InputStream;
import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;
import com.kangjia.modules.service.suggest.entity.TsIndexTypeSaas;

/**
 * @Description: saas化指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface ITsIndexTypeSaasService extends IService<TsIndexTypeSaas> {

    TsIndexTypeSaas queryByIndexCode(String indexCode);
	Result<Object> suggestUpload(InputStream inputStream, List<TsIndexResSaas> tidrsList) throws Exception;
	TsIndexTypeSaas getOne(TsIndexTypeSaas tits);
}
