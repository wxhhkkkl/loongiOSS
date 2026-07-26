package com.plat.dao.impl.plat;
import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.ISalePayOrderDao;

/**
 * @author Administrator
 *
 */
@Repository
public class SalePayOrderDaoImpl extends SqlSessionDaoSupport implements ISalePayOrderDao {
	private Logger logger = LoggerFactory.getLogger(SalePayOrderDaoImpl.class);

	@Override
	public List<Map<String, Object>> findSalePayOrderList(Map<String, String> map) {
		return this.getSqlSession().selectList("salePayOrder.findSalePayOrderList", map);
	}
	@Override
	public Integer findSalePayOrderListCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("salePayOrder.findSalePayOrderListCnt", map);
	}
	@Override
	public int saveSalePayOrder(Map<String, Object> spo) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("salePayOrder.saveSalePayOrder", spo);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========SalePayOrderDaoImpl saveSalePayOrder  is exception," + spo, e);
		}
		return rows;
	}
}
