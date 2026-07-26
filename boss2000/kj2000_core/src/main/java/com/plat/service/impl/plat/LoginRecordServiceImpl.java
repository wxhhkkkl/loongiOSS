package com.plat.service.impl.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.ILoginRecordDao;
import com.plat.service.plat.ILoginRecordService;
import com.plat.util.DateUtil;

@Service
public class LoginRecordServiceImpl implements ILoginRecordService {
	private Logger logger = LoggerFactory.getLogger(LoginRecordServiceImpl.class);
	
	@Resource
	private ILoginRecordDao recordDao;
	
	@Override
	public Map<String, String> LoginRecord(String userid) {
		Map<String, Object> recordmap = recordDao.findLoginRecord(userid);
		Map<String,String> map = new HashMap<String, String>();
		map.put("userid", userid);
		if(recordmap != null && recordmap.size() > 0){
			map.put("createtime", recordmap.get("createtime") + "");
			Object logincntobj = recordmap.get("logincnt");
			int cnt = logincntobj != null ? (Integer.valueOf(logincntobj.toString()) + 1 ) : 1;
			map.put("logincnt", cnt+"");
		}else{
			map.put("createtime",  DateUtil.getCurrentTime());
			map.put("logincnt", "1");
		}
		recordDao.insertLoginRecord(map);
		return map;
	}
	
	@Override
	public void LoginOutRecord(Map<String,String> map) {
		Map<String, Object> recordmap = recordDao.findLoginRecordByUserIdAndCnt(map);
		if(recordmap != null && recordmap.size() > 0){
			map.put("loginouttime", DateUtil.getCurrentTime());
			recordmap.put("loginouttime", map.get("loginouttime"));
			recordDao.updateLoginRecord(map);
		}
	}

	@Override
	public List<Map<String, Object>> findAllReacord(String userid) {
		return recordDao.findAllReacord(userid);
	}

}
