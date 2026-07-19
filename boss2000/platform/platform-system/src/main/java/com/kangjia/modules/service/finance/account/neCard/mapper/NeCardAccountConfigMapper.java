package com.kangjia.modules.service.finance.account.neCard.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountConfig;

/**
 * @Description: 4G卡结算配置
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface NeCardAccountConfigMapper extends BaseMapper<NeCardAccountConfig> {

	public List<Map<String, Object>> queryPageList(Map<String,Object>map);

	public int queryPageListCount(Map<String, Object> map);
}
