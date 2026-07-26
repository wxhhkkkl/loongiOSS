package com.kangjia.modules.service.ne.service;

import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.importFileHis.entity.ImportFileHis;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.entity.NeImportEntity;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 设备
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface INeService extends IService<Ne> {

	boolean updateNeByMap(Map<String, Object> newNe);


	Result<Object> dealImportNeInfo(List<NeImportEntity> list, ImportFileHis ifh);


	Ne getNeBySn(String neNo);


	List<Ne> getNeByHierarchy(String hierarchy);

	Ne getNeByHierarchyAndNum(String hierarchy,String neNo);

	/**
	 * 查询设备信息 ，查询v_car
	 * @param neNo
	 * @return
	 */
	Ne queryNeInfoBySn(String neNo);


}
