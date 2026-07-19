package com.kangjia.modules.service.ne.mapper;

import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.ne.entity.Ne;

/**
 * @Description: 设备
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface NeMapper extends BaseMapper<Ne> {

	int updateNeByMap(Map<String, Object> newNe);

	Map<String, Object> getImportNeInfoById(Integer neId);

	Ne queryNeInfoBySn(String neNo);

}
