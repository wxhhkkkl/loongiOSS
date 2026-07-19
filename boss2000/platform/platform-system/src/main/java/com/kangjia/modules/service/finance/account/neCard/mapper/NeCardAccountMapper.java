package com.kangjia.modules.service.finance.account.neCard.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccount;

/**
 * @Description: 4G卡结算
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface NeCardAccountMapper extends BaseMapper<NeCardAccount> {

	List<Map<String, Object>> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

	List<NeCardAccount> wait2AccountList(Integer accountPeriod);

}
