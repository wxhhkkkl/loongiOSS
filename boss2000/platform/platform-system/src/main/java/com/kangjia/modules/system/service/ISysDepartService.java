package com.kangjia.modules.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.system.entity.SysDepart;
import com.kangjia.modules.system.model.DepartIdModel;
import com.kangjia.modules.system.model.SysDepartTreeModel;
import java.util.List;

/**
 * <p>
 * 部门表 服务实现类
 * <p>
 * 
 * @Author:Steve
 * @Since：   2019-01-22
 */
public interface ISysDepartService extends IService<SysDepart>{


    /**
     * 查询所有部门信息,并分节点进行显示
     * @param hierarchy 
     * @return
     */
    List<SysDepartTreeModel> queryTreeList(String hierarchy);

    /**
     * 查询所有部门DepartId信息,并分节点进行显示
     * @param hierarchy 
     * @return
     */
    public List<DepartIdModel> queryDepartIdTreeList(String hierarchy);

    /**
     * 保存部门数据
     * @param sysDepart
     * @return 
     */
    Result<Object> saveDepartData(SysDepart sysDepart);

    /**
     * 更新depart数据
     * @param sysDepart
     * @return
     */
    Boolean updateDepartDataById(SysDepart sysDepart,String username);
    
    /**
     * 删除depart数据
     * @param id
     * @return
     */
	/* boolean removeDepartDataById(String id); */
    
    /**
     * 根据关键字搜索相关的部门数据
     * @param keyWord
     * @return
     */
    List<SysDepartTreeModel> searhBy(String keyWord);
    
    /**
     * 根据部门id删除并删除其可能存在的子级部门
     * @param sysDepart
     * @return
     */
    Result<Object> delete(SysDepart sysDepart);
    
    /**
     * 查询SysDepart集合
     * @param userId
     * @return
     */
	public List<SysDepart> queryUserDeparts(String userId);
	/**
	 * 创建唯一ID
	 * @return
	 */
	public Integer createUserDepartId();

	
	 /**
     * 根据部门id批量删除并删除其可能存在的子级部门
     * @param id
     * @return
     */
//	void deleteBatchWithChildren(List<Integer> ids);
    
}
