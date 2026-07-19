package com.kangjia.modules.service.finance.account.neCard.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.util.DateUtils;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccount;
import com.kangjia.modules.service.finance.account.neCard.mapper.NeCardAccountMapper;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountService;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 4G卡结算
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Service
@Slf4j
public class NeCardAccountServiceImpl extends ServiceImpl<NeCardAccountMapper, NeCardAccount> implements INeCardAccountService {
	@Autowired
	private NeCardAccountMapper neCardAccountMapper;

	@Override
	public List<Map<String, Object>> queryPageList(Map<String, Object> map) {
		return neCardAccountMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return neCardAccountMapper.queryPageListCount(map);
	}

	@Override
	public List<NeCardAccount> wait2AccountList(Integer accountPeriod) {
		return neCardAccountMapper.wait2AccountList(accountPeriod);
	}

	@Override
	public boolean ackNeCardAccount(NeCardAccount nca) {
		LambdaUpdateWrapper<NeCardAccount> update = Wrappers.lambdaUpdate();
		update.eq(NeCardAccount::getAccountCompanyId, nca.getAccountCompanyId());
//		update.last("and account_date='"+DateUtils.formatDate(nca.getAccountDate()));
		update.eq(NeCardAccount::getAccountDate, DateUtils.formatDate(nca.getAccountDate()));
		update.eq(NeCardAccount::getAccountPeriod, nca.getAccountPeriod());
		update.set(NeCardAccount::getAckStatus, 2);
		update.set(NeCardAccount::getAckId, nca.getAckId());
		update.set(NeCardAccount::getAckDate, nca.getAckDate());
		update.set(NeCardAccount::getAckBy, nca.getAckBy());
		return this.update(update);
	}
	@Override
	public void checkAndRemoveCurrentDateAck(int period, String accountDate) {
		LambdaQueryWrapper<NeCardAccount> query = Wrappers.lambdaQuery();
		String dateForm = "'%Y-%m'";
		if(period==1) {
			dateForm = "'%Y'";
		}
		query.eq(NeCardAccount::getAccountPeriod, period);
		query.apply("DATE_FORMAT(account_date,'%Y-%m')=DATE_FORMAT('"+accountDate+"',"+dateForm+")");
		int c = this.count(query);
		if(c>0) {//存在当期数据
			log.info("4G卡结算,周期："+period+"；时间："+accountDate+",存在当期数据:"+c+"条");
			boolean isRemove = this.remove(query);
			log.info("4G卡结算,周期："+period+"；时间："+accountDate+",当期数据remove is "+isRemove);
		}
	}


}
