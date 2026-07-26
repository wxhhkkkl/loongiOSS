package com.kangjia.modules.service.finance.account.neCard.service.impl;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.util.DateUtils;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccount;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountAck;
import com.kangjia.modules.service.finance.account.neCard.mapper.NeCardAccountAckMapper;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountAckService;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountService;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 结算单
 * @Date:   2021-04-14
 * @Version: V1.0
 */
@Service
@Slf4j
public class NeCardAccountAckServiceImpl extends ServiceImpl<NeCardAccountAckMapper, NeCardAccountAck> implements INeCardAccountAckService {
	@Autowired
	private NeCardAccountAckMapper neCardAccountAckMapper;
	
	@Autowired
	private INeCardAccountService neCardAccountService;
	@Override
	public List<NeCardAccountAck> queryPageList(Map<String, Object> map) {
		return neCardAccountAckMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return neCardAccountAckMapper.queryPageListCount(map);
	}

	/**
	 * 定时器生成结算单
	 */
	@Override
	public Result<T> addNeCardAccountAck(int period,Date date) {
		Result<T> result =new Result<T>();
		String accountDate = DateUtils.formatDate(date);
		//检查是否存在当期数据
		checkPeriodData(period,accountDate);
		
		//1 查询出来所有要结算的设备名单
		List<NeCardAccount> ncacList = neCardAccountService.wait2AccountList(period);
		if(ncacList==null || ncacList.size()==0) {
			log.info("没有可以执行的设备结算配置,周期："+period+"；时间："+accountDate);
			return result.success("执行成功");
		}
		log.info("设备结算,周期："+period+"；时间："+accountDate+",设备数量："+ncacList.size());
		Map<Integer,NeCardAccountAck> ackMap = new HashMap<Integer,NeCardAccountAck>();
		//2生成设备结算明细
		for(int i=0;i<ncacList.size();i++) {
			NeCardAccount nca = ncacList.get(i);
			nca.setCreateDate(date);
			nca.setAccountDate(date);
			Integer accountCId=nca.getAccountCompanyId();
			NeCardAccountAck ack= ackMap.get(accountCId);
			if(ack==null) {
				ack = new NeCardAccountAck();
				ack.setAccountCompanyId(accountCId);
				ack.setAccountHierarchy(nca.getAccountHierarchy());
				ack.setAccountPeriod(nca.getAccountPeriod());
				ack.setAccountPrice(nca.getAccountPrice());
				ack.setReceiveAmount(nca.getReceiveAmount());
				ack.setAckDate(date);
				ack.setCreateDate(date);
				ackMap.put(accountCId, ack);
			}else {
				ack.setAccountPrice(ack.getAccountPrice()+nca.getAccountPrice());
				ack.setReceiveAmount(ack.getReceiveAmount()+nca.getReceiveAmount());
			}
		}
		neCardAccountService.saveBatch(ncacList);//保存
		ackNeCardAccountByCompany(ackMap,accountDate,period);
		
		return result.success("执行成功");
	}

	private void checkPeriodData(int period,String accountDate) {
		this.checkAndRemoveCurrentDateAck(period, accountDate);
		neCardAccountService.checkAndRemoveCurrentDateAck(period, accountDate);
	}
	
	public void checkAndRemoveCurrentDateAck(int period, String accountDate) {
		LambdaQueryWrapper<NeCardAccountAck> query = Wrappers.lambdaQuery();
		String dateForm = "'%Y-%m'";
		if(period==1) {
			dateForm = "'%Y'";
		}
		query.eq(NeCardAccountAck::getAccountPeriod, period);
		query.apply("DATE_FORMAT(ack_date,'%Y-%m')=DATE_FORMAT('"+accountDate+"',"+dateForm+")");
		int c = this.count(query);
		if(c>0) {//存在当期数据
			log.info("4G卡结算,周期："+period+"；时间："+accountDate+",存在当期数据:"+c+"条");
			boolean isRemove = this.remove(query);
			log.info("4G卡结算,周期："+period+"；时间："+accountDate+",当期数据remove is "+isRemove);
		}
	}

	public void ackNeCardAccountByCompany(Map<Integer, NeCardAccountAck> ackMap,String accountDate,int period) {
		//3按代理商进行结算汇总
		Collection<NeCardAccountAck> ackC = ackMap.values();
		log.info("机构汇总结算,周期："+period+"；时间："+accountDate+",机构数量："+ackC.size());
		this.saveBatch(ackC);
		//反写ackId
		for(NeCardAccountAck ack:ackC) {
			log.info("记录结算标识："+ack.getAccountCompanyId());
			boolean isAck = ackNeCardAccount(ack);
			log.info("记录结算标识："+ack.getAccountCompanyId()+",结果:"+isAck);
		}
	}
	
	
	public boolean ackNeCardAccount(NeCardAccountAck ack) {
		NeCardAccount nca = new NeCardAccount();
		nca.setAckId(ack.getAckId());
		nca.setAckDate(ack.getAckDate());
		nca.setAccountDate(ack.getAckDate());
		nca.setAckBy(ack.getCreateBy());
		nca.setAccountCompanyId(ack.getAccountCompanyId());
		nca.setAccountHierarchy(ack.getAccountHierarchy());
		nca.setAckStatus(2);
		nca.setAccountPeriod(ack.getAccountPeriod());
		return neCardAccountService.ackNeCardAccount(nca);
	}
	

}
