package com.plat.service.plat;

import java.util.List;

import com.plat.model.plat.PlatNeModel;
 
public interface PlatNeModelService {
 
	public PlatNeModel find(String neModelId);
	public PlatNeModel find(PlatNeModel platNeModel);
	public List<PlatNeModel> findPlatNeModel(PlatNeModel platNeModel);
 
	public void reload();
}
