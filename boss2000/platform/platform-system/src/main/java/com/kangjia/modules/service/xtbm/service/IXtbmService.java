package com.kangjia.modules.service.xtbm.service;

import com.kangjia.modules.service.xtbm.entity.Xtbm;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 字典
 * @Author: jeecg-boot
 * @Date:   2020-12-09
 * @Version: V1.0
 */
public interface IXtbmService extends IService<Xtbm> {

	Xtbm getByName(String name, String groupId);

	Xtbm queryByGroupId(String groupId, Integer id);

}
