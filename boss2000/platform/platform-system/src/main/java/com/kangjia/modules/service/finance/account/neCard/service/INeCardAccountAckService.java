package com.kangjia.modules.service.finance.account.neCard.service;

import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.finance.account.neCard.entity.NeCardAccountAck;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.formula.functions.T;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 结算单
 * @Author: jeecg-boot
 * @Date:   2021-04-14
 * @Version: V1.0
 */
public interface INeCardAccountAckService extends IService<NeCardAccountAck> {

	List<NeCardAccountAck> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

	Result<T> addNeCardAccountAck(int i, Date date);

}
