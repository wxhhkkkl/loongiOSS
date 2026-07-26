package com.kangjia.modules.service.suggest.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.suggest.entity.TsIndexTypeSaas;
import org.springframework.stereotype.Component;

/**
 * @Description: saas化指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Component
public interface TsIndexTypeSaasMapper extends BaseMapper<TsIndexTypeSaas> {

    TsIndexTypeSaas queryByIndexCode(String indexCode);
}
