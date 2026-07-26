package com.plat.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import com.plat.dao.ICommandDao;
import com.plat.model.plat.CommandModel;
import com.plat.service.ICommandService;
import com.plat.util.Common;

/**
 * 
 * @author Administrator
 *
 */
@Service
public class CommandServiceImpl implements ICommandService {

	@Resource
	private ICommandDao cmdDao;
	
	@Override
	public Integer findCommandHisCnt(Map<String, String> paramap) {
		return cmdDao.findCommandHisCnt(paramap);
	}
	@Override
	public List<Map<String, Object>> findCommandHis(Map<String, String> paramap) {
		return cmdDao.findCommandHis(paramap);
	}

	@Override
	public List<Map<String, Object>> findCarInfo(Map<String, String> map) {
		return cmdDao.findCarInfo(map);
	}
	@Override
	public  Integer findCarStrackCnt(Map<String, String> map) {
		return cmdDao.findCarStrackCnt(map);
	}
	@Override
	public List<Map<String, Object>> findCarStrack(Map<String, String> map) {
		return cmdDao.findCarStrack(map);
	}
	@Override
	public Integer findCarYXStrackCnt(Map<String, String> map) {
		return cmdDao.findCarYXStrackCnt(map);
	}
	@Override
	public List<Map<String, Object>> findCarYXStrack(Map<String, String> map) {
		return cmdDao.findCarYXStrack(map);
	}

	
	
	@Override
	public String updateCommand(CommandModel cmd) {
		String rtn = Common.FAILURE;
		int rows = cmdDao.updateCommand(cmd);
		if(rows > 0){
			rtn = Common.SUCCESS;
		}
		return rtn;
	}
	
	@Override
	public String insertCommand(CommandModel cmd) {
		String rtn = Common.FAILURE;
		List<CommandModel> cmdlist = new ArrayList<CommandModel>();
		if(cmd != null){
			Integer interval_time = cmd.getModetime_interval_time();
			cmd.setModetime_interval_time(interval_time!= null && interval_time>0 ? (24*60/interval_time) : null);
			String batch_ne_id = cmd.getNe_id();
			if(StringUtils.isNotBlank(batch_ne_id) && batch_ne_id.indexOf("$") > 0){
				String[] ne_id_arr = batch_ne_id.split("\\$");
				CommandModel cmd_t = null;
				for (String ne_id : ne_id_arr) {
					cmd_t = new CommandModel();
					cmd_t.setNe_id(ne_id);
					cmd_t.setDebug_clock(cmd.getDebug_clock());
					cmd_t.setDebug_external(cmd.getDebug_external());
					cmd_t.setDebug_light(cmd.getDebug_light());
					cmd_t.setDebug_power(cmd.getDebug_power());
					cmd_t.setDebug_res(cmd.getDebug_res());
					cmd_t.setDebug_reset(cmd.getDebug_reset());
					cmd_t.setDebug_wake(cmd.getDebug_wake());
					cmd_t.setDebug_wdt(cmd.getDebug_wdt());
					cmd_t.setDebug_work_hours(cmd.getDebug_work_hours());
					cmd_t.setGpstime(cmd.getGpstime());
					cmd_t.setModetime_agps(cmd.getModetime_agps());
					cmd_t.setModetime_interval_time(cmd.getModetime_interval_time());
					cmd_t.setModetime_mode(cmd.getModetime_mode());
					cmd_t.setModetime_work_time(cmd.getModetime_work_time());
					cmd_t.setServeradd_domain(cmd.getServeradd_domain());
					cmd_t.setServeradd_port(cmd.getServeradd_port());
					cmd_t.setSms_interval(cmd.getSms_interval());
					cmd_t.setSms_switch(cmd.getSms_switch());
					cmd_t.setDevice_status(cmd.getDevice_status());
					cmd_t.setTiming_timing((StringUtils.isBlank(cmd.getTiming_timing())? null : cmd.getTiming_timing()));
					cmd_t.setWorktype(cmd.getWorktype());
					
					cmd_t.setWork_interval(cmd.getWork_interval());
					cmd_t.setSleep_interval(cmd.getSleep_interval());
					cmd_t.setRelay_ctls(cmd.getRelay_ctls());
					cmd_t.setRelay_ctls_ctrl(cmd.getRelay_ctls_ctrl());
					cmd_t.setNearBtsCount(cmd.getNearBtsCount());
					cmd_t.setWIFICount(cmd.getWIFICount());
					cmd_t.setWIFINameLength(cmd.getWIFINameLength());
  
					// ##{cmd.downloadType}
					
					cmd_t.setFTPFileID(cmd.getFTPFileID());
					cmd_t.setDownloadType(cmd.getDownloadType());

					cmd_t.setCreate_user(cmd.getCreate_user());
					cmd_t.setCreate_time(cmd.getCreate_time());
					cmdlist.add(cmd_t);
				}
			}else{
				if(StringUtils.isBlank(cmd.getTiming_timing())){
					cmd.setTiming_timing(null);
				}
				cmdlist.add(cmd);
			}
			cmdDao.delCommand(cmdlist);
			int rows = cmdDao.insertCommand(cmdlist);   
			if(rows > 0){
				rtn = Common.SUCCESS;
			}
		}
		return rtn;
	}


	/* (non-Javadoc)
	 * @see com.plat.service.ICommandService#updateBatchCommand(com.plat.model.plat.CommandModel)
	 */
	@Override
	public String updateBatchCommand(CommandModel cmd) {
		String rtn = Common.FAILURE;
		String batch_ne_id = cmd.getBatch_ne_id();
		List<String> idlist = new ArrayList<String>();
		if(StringUtils.isNotBlank(batch_ne_id) && batch_ne_id.indexOf("$") > 0){
			String[] ne_id_arr = batch_ne_id.split("\\$");
			for (String ne_id : ne_id_arr) {
				idlist.add(ne_id); 
				cmd.setNe_id_list(idlist);  
			}
		}else{
			idlist.add(batch_ne_id);
			cmd.setNe_id_list(idlist);
		}
		int urows = cmdDao.updateBatchCommand(cmd);
		if(urows > 0){
			rtn = Common.SUCCESS;
		}
		return rtn;
	}

	@Override
	public  Integer searchCmdHisCnt(Map<String, String> cmdmap) {
		return cmdDao.searchCmdHisCnt(cmdmap);
	}
	@Override
	public List<Map<String, Object>> searchCmdHis(Map<String, String> cmdmap) {
		return cmdDao.searchCmdHis(cmdmap);
	}
	@Override
	public List<Map<String, Object>> findInspectReport(Map<String, String> cmdmap) {
		return cmdDao.findInspectReport(cmdmap);
	}
	@Override
	public Integer findInspectReportCnt(Map<String, String> cmdmap) {
		return cmdDao.findInspectReportCnt(cmdmap);
	}
	@Override
	public List<Map<String, Object>> findInspectReportForApi(Map<String, String> cmdmap) {
		return cmdDao.findInspectReportForApi(cmdmap);
	}
	@Override
	public Integer findInspectReportForApiCnt(Map<String, String> cmdmap) {
		return cmdDao.findInspectReportForApiCnt(cmdmap);
	}
	@Override
	public List<Map<String, Object>> findCustomerManagement(Map<String, String> cmdmap) {
		return cmdDao.findCustomerManagement(cmdmap);
	}
	@Override
	public Integer findCustomerManagementCnt(Map<String, String> cmdmap) {
		return cmdDao.findCustomerManagementCnt(cmdmap);
	}
	@Override
	public List<Map<String, Object>> findSpecificReport(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findSpecificReport(map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findSalesmanRelation(map);
	}
	@Override
	public Integer findSpecificReportCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findSpecificReportCnt(map);
	}
	@Override
	public String addSpecificCus(Map<String, String> map) {
		String msg = Common.FAILURE;
		int rows = cmdDao.addSpecificCus(map);
		if(rows > 0){
			msg = Common.SUCCESS;
		}
		return msg;
	}
	@Override
	public String updSpecificCus(Map<String, String> map) {
		String msg = Common.FAILURE;
		int rows = cmdDao.updSpecificCus(map);
		if(rows > 0){
			msg = Common.SUCCESS;
		}
		return msg;
	}
	@Override
	public Map<String, Object> findHierarchyByCid(String company_id) {
		// TODO Auto-generated method stub
		return cmdDao.findHierarchyByCid(company_id);
	}
	@Override
	public Integer findSalesmanRelationCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findSalesmanRelationCnt(map);
	}
	@Override
	public Integer findAddSpecificCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findAddSpecificCnt(map);
	}

	@Override
	public List<Map<String, Object>> findRentSalesmanHis(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findRentSalesmanHis(map);
	}
	@Override
	public Integer findRentSalesmanHisCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return cmdDao.findRentSalesmanHisCnt(map);
	}


}
