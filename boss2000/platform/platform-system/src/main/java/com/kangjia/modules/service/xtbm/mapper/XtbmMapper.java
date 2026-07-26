package com.kangjia.modules.service.xtbm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.xtbm.entity.Xtbm;

/**
 * @Description: 字典
 * @Author: jeecg-boot
 * @Date:   2020-12-09
 * @Version: V1.0
 */
public interface XtbmMapper extends BaseMapper<Xtbm> {

	Xtbm queryByGroupId(String groupId, Integer id);

}
