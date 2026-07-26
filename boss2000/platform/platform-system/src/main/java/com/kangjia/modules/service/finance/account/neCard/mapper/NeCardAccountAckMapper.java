package com.kangjia.modules.service.finance.account.neCard.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountAck;

/**
 * @Description: 结算单
 * @Author: jeecg-boot
 * @Date:   2021-04-14
 * @Version: V1.0
 */
public interface NeCardAccountAckMapper extends BaseMapper<NeCardAccountAck> {

	List<NeCardAccountAck> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
