package com.kangjia.modules.service.finance.account.neCard.service;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccount;

/**
 * @Description: 4G卡结算
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
public interface INeCardAccountService extends IService<NeCardAccount> {

	List<Map<String, Object>> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

	boolean ackNeCardAccount(NeCardAccount nca);

	List<NeCardAccount> wait2AccountList(Integer accountPeriod);

	void checkAndRemoveCurrentDateAck(int period, String accountDate);

}
