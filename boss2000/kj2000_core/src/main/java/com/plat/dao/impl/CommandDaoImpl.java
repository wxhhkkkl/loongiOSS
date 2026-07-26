package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.ICommandDao;
import com.plat.model.plat.CommandModel;

/**
 * @author Administrator
 *
 */
@Repository
public class CommandDaoImpl  extends SqlSessionDaoSupport implements ICommandDao {

	@Override
	public Integer findCommandHisCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("command.findCommandHisCnt", map);
	}
	@Override
	public List<Map<String, Object>> findCommandHis(Map<String, String> map) {
		return this.getSqlSession().selectList("command.findCommandHis", map);
	}

	@Override
	public List<Map<String, Object>> findCarInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("command.findCarInfo", map);
	}
	@Override
	public Integer findCarStrackCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("command.findCarStrackCnt", map);
	}
	@Override
	public List<Map<String, Object>> findCarStrack(Map<String, String> map) {
		return this.getSqlSession().selectList("command.findCarStrack", map);
	}
	@Override
	public Integer findCarYXStrackCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("command.findCarYXStrackCnt", map);
	}
	@Override
	public List<Map<String, Object>> findCarYXStrack(Map<String, String> map) {
		return this.getSqlSession().selectList("command.findCarYXStrack", map);
	}
	
	
	@Override
	public int updateCommand(CommandModel cmd) {
		int updateRows = 0;
		try {
			SqlSession session = this.getSqlSession();
			updateRows =session .update("command.updateCommand", cmd);
		} catch (Exception e) {
			logger.error(" CommandDaoImpl  updateCommand is exception," + cmd, e);
		}
		return updateRows;
	}
	@Override
	public int updateBatchCommand(CommandModel cmd) {
		int updateRows = 0;
		try {
			SqlSession session = this.getSqlSession();
			updateRows =session .update("command.updateBatchCommand", cmd);
		} catch (Exception e) {
			logger.error(" CommandDaoImpl  updateBatchCommand is exception," + cmd, e);
		}
		return updateRows;
	}

	@Override
	public  Integer searchCmdHisCnt(Map<String, String> cmd) {
		return this.getSqlSession().selectOne("command.searchCmdHisCnt", cmd);
	}
	@Override
	public List<Map<String, Object>> searchCmdHis(Map<String, String> cmd) {
		return this.getSqlSession().selectList("command.searchCmdHis", cmd);
	}

	@Override
	public int delCommand(List<CommandModel> list) {
		return this.getSqlSession().delete("command.delCommand", list);
	}

	@Override
	public int insertCommand(List<CommandModel> list) {
		int rows = 0;
		try {
			rows = this.getSqlSession().insert("command.insertCommand", list);	
		} catch (Exception e) {
			logger.error("CommandDaoImpl  insertCommand is exception,", e);
		}
		return rows;
	}
	@Override
	public Integer findInspectReportCnt(Map<String, String> cmd) {
		return this.getSqlSession().selectOne("command.findInspectReportCnt", cmd);
	}
	@Override
	public List<Map<String, Object>> findInspectReport(Map<String, String> cmd) {
		return this.getSqlSession().selectList("command.findInspectReport", cmd);
	}
	@Override
	public List<Map<String, Object>> findInspectReportForApi(Map<String, String> cmd) {
		return this.getSqlSession().selectList("command.findInspectReportForApi", cmd);
	}
	@Override
	public Integer findInspectReportForApiCnt(Map<String, String> cmd) {
		return this.getSqlSession().selectOne("command.findInspectReportForApiCnt", cmd);
	}
	@Override
	public List<Map<String, Object>> findCustomerManagement(Map<String, String> cmdmap) {
		return this.getSqlSession().selectList("command.findCustomerManagement", cmdmap);
	}
	@Override
	public Integer findCustomerManagementCnt(Map<String, String> cmdmap) {
		return this.getSqlSession().selectOne("command.findCustomerManagementCnt", cmdmap);
	}
	
	@Override
	public List<Map<String, Object>> findSpecificReport(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("command.findSpecificReport", map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("command.findSalesmanRelation", map);
	}
	@Override
	public Integer findSpecificReportCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("command.findSpecificReportCnt", map);
	}
	@Override
	public int addSpecificCus(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("command.addSpecificCus", map);
	}
	@Override
	public int updSpecificCus(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().update("command.updSpecificCus", map);
	}
	@Override
	public Map<String, Object> findHierarchyByCid(String company_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("command.findHierarchyByCid", company_id);
	}
	@Override
	public Integer findAddSpecificCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("command.findAddSpecificCnt", map);
	}
	@Override
	public Integer findSalesmanRelationCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("command.findSalesmanRelationCnt", map);
	}
	@Override
	public List<Map<String, Object>> findRentSalesmanHis(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("command.findRentSalesmanHis", map);
	}
	@Override
	public Integer findRentSalesmanHisCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("command.findRentSalesmanHisCnt", map);
	}

}
