package com.plat.action.plat;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.plat.CommonService;

/**
 * 组织统计信息action
 */
@Controller
@Scope("prototype")
public class CommonAction extends BaseAction {

	@Resource
	private CommonService commonService;

	Logger log = Logger.getLogger(getClass());

	private Map<String, String> map = new HashMap<String, String>();

	public void checkCodeRepeat() {
		Integer count = commonService.findRowCountByParam(map);
		if (count > 0) {
			returnFailur("该code已经使用！");
		} else {
			returnSuccess("该code可用！");
		}
	}

	public Map<String, String> getMap() {
		return map;
	}

	public void setMap(Map<String, String> map) {
		this.map = map;
	}

}
