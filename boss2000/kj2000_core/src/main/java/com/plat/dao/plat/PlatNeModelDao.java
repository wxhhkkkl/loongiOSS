package com.plat.dao.plat;

import java.util.List;

import com.plat.model.plat.PlatNeModel;
 
public interface PlatNeModelDao {
	
	 PlatNeModel findById(String neModelId);
	 PlatNeModel findById(PlatNeModel platNeModel);

	 List<PlatNeModel> find(PlatNeModel platNeModel);
}
