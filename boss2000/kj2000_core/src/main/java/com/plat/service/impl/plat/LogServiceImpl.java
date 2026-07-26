package com.plat.service.impl.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.LogDao;
import com.plat.model.plat.SystemLog;
import com.plat.service.plat.LogService;

@Service
//@Transactional
public class LogServiceImpl implements LogService {

	@Resource
	private LogDao logDao;

	@Override
	@Transactional
	public Integer saveInterfaceLog(Map<String, Object> log) {

		Map<String, Object> data = (Map<String, Object>) log.get("data");
		log.remove("data");
		Long primaryKey = this.logDao.saveInterfaceLog(log);
		// 增加接口日志关联数据
		Integer count = 0;
		Map<String, Object> logLink = new HashMap<String, Object>();
		List<Map<String, Object>> adInfos = ((null != data.get("adinfos")) && ((List<Map<String, Object>>) data.get("adinfos")).size() != 0) ? (List<Map<String, Object>>) data.get("adinfos") : null;

		if (null != adInfos)
			for (Map<String, Object> adInfo : adInfos) {
				List<Map<String, Object>> mediaInfos = (List<Map<String, Object>>) adInfo.get("mediainfos");
				for (Map<String, Object> mediaInfo : mediaInfos) {
					logLink.clear();
					logLink.put("pos", ("".equals(mediaInfo.get("pos"))) ? null : Integer.valueOf(adInfo.get("pos").toString()));
					logLink.put("logid", primaryKey);
					logLink.put("serialNo", mediaInfo.get("serialNo"));
					logLink.put("amid", Integer.valueOf(mediaInfo.get("amid").toString()));
					logLink.put("content", mediaInfo.get("content"));
					logLink.put("buttoncode", mediaInfo.get("buttoncode"));
					logLink.put("name", mediaInfo.get("name"));
					logLink.put("type", Short.valueOf(mediaInfo.get("type").toString()));
					logLink.put("format", mediaInfo.get("format"));
					logLink.put("length", ("".equals(mediaInfo.get("length"))) ? null : Integer.valueOf(mediaInfo.get("length").toString()));
					logLink.put("ordernum", ("".equals(mediaInfo.get("ordernum"))) ? null : Short.valueOf(mediaInfo.get("ordernum").toString()));
					logLink.put("size", ("".equals(mediaInfo.get("size"))) ? null : Integer.valueOf(mediaInfo.get("size").toString()));
					logLink.put("coderate", ("".equals(mediaInfo.get("coderate"))) ? null : Integer.valueOf(mediaInfo.get("coderate").toString()));
					logLink.put("storetype", ("".equals(mediaInfo.get("storetype"))) ? null : Short.valueOf(mediaInfo.get("storetype").toString()));
					logLink.put("width", ("".equals(mediaInfo.get("width"))) ? null : Integer.valueOf(mediaInfo.get("width").toString()));
					logLink.put("height", ("".equals(mediaInfo.get("height"))) ? null : Integer.valueOf(mediaInfo.get("height").toString()));
					logLink.put("herflink", mediaInfo.get("herflink"));
					logLink.put("url", mediaInfo.get("url"));
					count += this.logDao.saveInterfaceLogLink(logLink);
				}
			}
		return count;
	}

	@Override
	@Transactional
	public Integer saveSystemLog(Map<String, Object> log) {
		return this.logDao.saveSystemLog(log);
	}

	/**
	 * 查询所有系统日志总数
	 * 
	 * @param systemLog
	 * @return
	 */
	@Override
	public Integer findPageSystemLogCount(SystemLog systemLog) {
		return this.logDao.findPageSystemLogCount(systemLog);
	}

	/**
	 * 查询所有系统日志
	 * 
	 * @param systemLog
	 * @param row
	 * @return
	 */

	@Override
	public List<SystemLog> findPageSystemLog(SystemLog systemLog, int[] row) {
		return this.logDao.findPageSystemLog(systemLog, row);
	}
	
}
