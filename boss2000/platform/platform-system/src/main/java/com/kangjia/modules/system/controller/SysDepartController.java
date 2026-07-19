package com.kangjia.modules.system.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.shiro.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.constant.CacheConstant;
import com.kangjia.common.constant.CommonConstant;
import com.kangjia.common.system.util.JwtUtil;
import com.kangjia.common.system.vo.LoginUser;
import com.kangjia.common.util.HttpUtil;
import com.kangjia.modules.system.entity.SysDepart;
import com.kangjia.modules.system.model.DepartIdModel;
import com.kangjia.modules.system.model.SysDepartTreeModel;
import com.kangjia.modules.system.service.ISysDepartService;

import io.micrometer.core.instrument.util.StringUtils;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

/**
 * <p>
 * 部门表 前端控制器
 * <p>
 * 
 * @Author: Steve @Since： 2019-01-22
 */
@RestController
@RequestMapping("/sys/sysDepart")
@Slf4j
public class SysDepartController {

	@Autowired
	private ISysDepartService sysDepartService;

	/**
	 * 查询数据 查出所有部门,并以树结构数据格式响应给前端
	 * 
	 * @return
	 */
	@ApiOperation("机构树查询")
	@RequestMapping(value = "/queryTreeList", method = RequestMethod.GET)
	public Result<List<SysDepartTreeModel>> queryTreeList() {
		Result<List<SysDepartTreeModel>> result = new Result<>();
		try {
			// 从内存中读取
//			List<SysDepartTreeModel> list =FindsDepartsChildrenUtil.getSysDepartTreeList();
//			if (CollectionUtils.isEmpty(list)) {
//				list = sysDepartService.queryTreeList();
//			}
			LoginUser sysUser = (LoginUser)SecurityUtils.getSubject().getPrincipal();
			List<SysDepartTreeModel> list = sysDepartService.queryTreeList(sysUser.getHierarchy());
			result.setResult(list);
			result.setSuccess(true);
		} catch (Exception e) {
			log.error(e.getMessage(),e);
		}
		return result;
	}

	/**
	 * 添加新数据 添加用户新建的部门对象数据,并保存到数据库
	 * 
	 * @param sysDepart
	 * @return
	 */
	@ApiOperation("机构添加")
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	@CacheEvict(value= {CacheConstant.DEPART_INFO_CACHE,CacheConstant.DEPART_IDMODEL_CACHE}, allEntries=true)
	public Result<Object> add(@RequestBody SysDepart sysDepart, HttpServletRequest request) {
		Result<Object> result = new Result<Object>();
		String username = JwtUtil.getUserNameByToken(request);
		try {
			if(sysDepart==null) {
				return result.error500("参数不能为空！");
			}
			sysDepart.setCreateBy(username);
			if (sysDepart.getParentId() == null) {
				return result.error500("请选择上级机构！");
			}
			return sysDepartService.saveDepartData(sysDepart);
			//清除部门树内存
//			 FindsDepartsChildrenUtil.clearSysDepartTreeList();
//			 FindsDepartsChildrenUtil.clearDepartIdModel();
		} catch (Exception e) {
			log.error(e.getMessage(),e);
			result.error500("操作失败");
		}
		return result;
	}

	/**
	 * 编辑数据 编辑部门的部分数据,并保存到数据库
	 * 
	 * @param sysDepart
	 * @return
	 */
	@ApiOperation("机构修改")
	@RequestMapping(value = "/edit", method = RequestMethod.PUT)
	@CacheEvict(value= {CacheConstant.DEPART_INFO_CACHE,CacheConstant.DEPART_IDMODEL_CACHE}, allEntries=true)
	public Result<SysDepart> edit(@RequestBody SysDepart sysDepart, HttpServletRequest request) {
		String username = JwtUtil.getUserNameByToken(request);
		sysDepart.setUpdateBy(username);
		Result<SysDepart> result = new Result<SysDepart>();
		SysDepart sysDepartEntity = sysDepartService.getById(sysDepart.getId());
		if (sysDepartEntity == null) {
			result.error500("未找到该机构");
		} else {
			boolean ok = sysDepartService.updateDepartDataById(sysDepart, username);
			// TODO 返回false说明什么？
			if (ok) {
				//清除部门树内存
				//FindsDepartsChildrenUtil.clearSysDepartTreeList();
				//FindsDepartsChildrenUtil.clearDepartIdModel();
				result.success("修改成功!");
			}
		}
		return result;
	}
	
	 /**
     *   通过id删除
    * @param id
    * @return
    */
	@ApiOperation("机构删除")
    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
	@CacheEvict(value= {CacheConstant.DEPART_INFO_CACHE,CacheConstant.DEPART_IDMODEL_CACHE}, allEntries=true)
   public Result<Object> delete(@RequestParam(name="id",required=true) Integer id, HttpServletRequest request) {

       Result<Object> result = new Result<Object>();
       SysDepart sysDepart = sysDepartService.getById(id);
       if(sysDepart==null) {
           result.error500("未找到对应机构");
       }else {
    	   String username = JwtUtil.getUserNameByToken(request);
    	   sysDepart.setUpdateBy(username);
    	   sysDepart.setUpdateTime(new Date());
    	   result = sysDepartService.delete(sysDepart);
       }
       return result;
   }

	/**
	 * 批量删除 根据前端请求的多个ID,对数据库执行删除相关部门数据的操作
	 * 
	 * @param ids
	 * @return
	 */
//	@RequestMapping(value = "/deleteBatch", method = RequestMethod.DELETE)
//	@CacheEvict(value= {CacheConstant.DEPART_INFO_CACHE,CacheConstant.DEPART_IDMODEL_CACHE}, allEntries=true)
//	public Result<SysDepart> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
//
//		Result<SysDepart> result = new Result<SysDepart>();
//		if (ids == null || "".equals(ids.trim())) {
//			result.error500("参数不识别！");
//		} else {
//			this.sysDepartService.deleteBatchWithChildren(Arrays.asList(ids.split(",")));
//			result.success("删除成功!");
//		}
//		return result;
//	}

	/**
	 * 查询数据 添加或编辑页面对该方法发起请求,以树结构形式加载所有部门的名称,方便用户的操作
	 * 
	 * @return
	 */
	@RequestMapping(value = "/queryIdTree", method = RequestMethod.GET)
	public Result<List<DepartIdModel>> queryIdTree() {
//		Result<List<DepartIdModel>> result = new Result<List<DepartIdModel>>();
//		List<DepartIdModel> idList;
//		try {
//			idList = FindsDepartsChildrenUtil.wrapDepartIdModel();
//			if (idList != null && idList.size() > 0) {
//				result.setResult(idList);
//				result.setSuccess(true);
//			} else {
//				sysDepartService.queryTreeList();
//				idList = FindsDepartsChildrenUtil.wrapDepartIdModel();
//				result.setResult(idList);
//				result.setSuccess(true);
//			}
//			return result;
//		} catch (Exception e) {
//			log.error(e.getMessage(),e);
//			result.setSuccess(false);
//			return result;
//		}
		Result<List<DepartIdModel>> result = new Result<>();
		try {
			LoginUser sysUser = (LoginUser)SecurityUtils.getSubject().getPrincipal();
			List<DepartIdModel> list = sysDepartService.queryDepartIdTreeList(sysUser.getHierarchy());
			result.setResult(list);
			result.setSuccess(true);
		} catch (Exception e) {
			log.error(e.getMessage(),e);
		}
		return result;
	}
	 
	/**
	 * <p>
	 * 机构树搜索功能方法,根据机构名称模糊搜索
	 * </p>
	 * 
	 * @param keyWord
	 * @return
	 */
	@ApiOperation("机构名称查询")
	@RequestMapping(value = "/searchBy", method = RequestMethod.GET)
	public Result<List<SysDepartTreeModel>> searchBy(@RequestParam(name = "keyWord", required = true) String keyWord) {
		Result<List<SysDepartTreeModel>> result = new Result<List<SysDepartTreeModel>>();
		try {
			List<SysDepartTreeModel> treeList = this.sysDepartService.searhBy(keyWord);
			if (treeList.size() == 0 || treeList == null) {
				throw new Exception();
			}
			result.setSuccess(true);
			result.setResult(treeList);
			return result;
		} catch (Exception e) {
			e.fillInStackTrace();
			result.setSuccess(false);
			result.setMessage("查询失败或没有您想要的任何数据!");
			return result;
		}
	}
	
	/**
	 * <p>
	 * 机构列表查询
	 * </p>
	 * 
	 * @param sysDepart
	 * @return
	 */
	@ApiOperation("机构查询")
	@RequestMapping(value = "/searchByParam", method = RequestMethod.POST)
	public Result<List<SysDepart>> searchByParam(@RequestBody SysDepart sysDepart, HttpServletRequest request) {
		Result<List<SysDepart>> result = new Result<List<SysDepart>>();
		try {
			
			LoginUser sysUser = (LoginUser)SecurityUtils.getSubject().getPrincipal();
			String hierarchy = sysUser.getHierarchy();
			LambdaQueryWrapper<SysDepart> query = new LambdaQueryWrapper<SysDepart>();
			query.eq(SysDepart::getDelFlag, CommonConstant.DEL_FLAG_0.toString());
			List<SysDepart> paramList = new ArrayList<SysDepart>();
			
			//筛选条件
			if(sysDepart!=null) {
				if(StringUtils.isNotBlank(sysDepart.getDepartName())) {
					query.like( SysDepart::getDepartName, sysDepart.getDepartName());
				}
				if(sysDepart.getOrgType()!=null) {
					query.eq(SysDepart::getOrgType, sysDepart.getOrgType());
				}
				if(StringUtils.isNotBlank(sysDepart.getConnectUser())) {
					query.like( SysDepart::getConnectUser, sysDepart.getConnectUser());
				}
				
				if(sysDepart.getId()!=null) {
					LambdaQueryWrapper<SysDepart> querySd = new LambdaQueryWrapper<SysDepart>();
					querySd.eq(SysDepart::getDelFlag, CommonConstant.DEL_FLAG_0.toString());
					querySd.likeRight(SysDepart::getHierarchy, sysUser.getHierarchy());
					querySd.eq(SysDepart::getId, sysDepart.getId());
					SysDepart sd =sysDepartService.getOne(querySd, false);
					if(sd==null) {
						return result.error500("未找到机构");
					}
					hierarchy = sd.getHierarchy();
				}
			}
			query.likeRight(SysDepart::getHierarchy,hierarchy);
			query.orderByAsc(SysDepart::getHierarchy);
			paramList = sysDepartService.list(query);
			result.setSuccess(true);
			result.setResult(paramList);
			return result;
		} catch (Exception e) {
			e.fillInStackTrace();
			result.setSuccess(false);
			result.setMessage("查询失败或没有您想要的任何数据!");
			return result;
		}
	}

	/**
	 * <p>
	 * 根据域名返回机构信息
	 * </p>
	 * 
	 * @param departUrl
	 * @return
	 */
	@ApiOperation("根据域名返回机构信息")
	@RequestMapping(value = "/searchByDepartUrl", method = RequestMethod.GET)
	public Result<JSONObject> searchByDepartUrl(@RequestParam(name = "platformUrl", required = true) String platformUrl) {
		Result<JSONObject> result = new Result<JSONObject>();
		try {
			if(!HttpUtil.isHttpUrl(platformUrl)) {
				return result.error500("域名输入不正确！");
			}
			LambdaQueryWrapper<SysDepart> query = new LambdaQueryWrapper<SysDepart>();
			query.likeRight(SysDepart::getDepartUrl, platformUrl);
			query.orderByAsc(SysDepart::getId);
			query.last("limit 1");
			List<SysDepart> departList = sysDepartService.list(query);
			if(departList.size() > 0) {
				SysDepart sd = departList.get(0);
				 JSONObject jsonObject = new JSONObject();
		         jsonObject.put("name",sd.getDepartName());
		         jsonObject.put("logo",sd.getDepartLogo());
		         result.setResult(jsonObject);
		         return result;
			}
			return null;
		} catch (Exception e) {
			e.fillInStackTrace();
			result.setSuccess(false);
			result.setMessage("域名不存在!");
			return result;
		}
	}
	


	/**
     * 导出excel
     *
     * @param request
     * @param response
     */
//    @RequestMapping(value = "/exportXls")
//    public ModelAndView exportXls(SysDepart sysDepart,HttpServletRequest request) {
//        // Step.1 组装查询条件
//        QueryWrapper<SysDepart> queryWrapper = QueryGenerator.initQueryWrapper(sysDepart, request.getParameterMap());
//        //Step.2 AutoPoi 导出Excel
//        ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
//        List<SysDepart> pageList = sysDepartService.list(queryWrapper);
//        //按字典排序
//        Collections.sort(pageList, new Comparator<SysDepart>() {
//            @Override
//			public int compare(SysDepart arg0, SysDepart arg1) {
//            	return arg0.getOrgCode().compareTo(arg1.getOrgCode());
//            }
//        });
//        //导出文件名称
//        mv.addObject(NormalExcelConstants.FILE_NAME, "部门列表");
//        mv.addObject(NormalExcelConstants.CLASS, SysDepart.class);
//        LoginUser user = (LoginUser) SecurityUtils.getSubject().getPrincipal();
//        mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("部门列表数据", "导出人:"+user.getRealname(), "导出信息"));
//        mv.addObject(NormalExcelConstants.DATA_LIST, pageList);
//        return mv;
//    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
//    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
//    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
//        MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
//        Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
//        for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
//            MultipartFile file = entity.getValue();// 获取上传文件对象
//            ImportParams params = new ImportParams();
//            params.setTitleRows(2);
//            params.setHeadRows(1);
//            params.setNeedSave(true);
//            try {
//            	// orgCode编码长度
//            	int codeLength = 3;
//                List<SysDepart> listSysDeparts = ExcelImportUtil.importExcel(file.getInputStream(), SysDepart.class, params);
//                //按长度排序
//                Collections.sort(listSysDeparts, new Comparator<SysDepart>() {
//                    @Override
//					public int compare(SysDepart arg0, SysDepart arg1) {
//                    	return arg0.getOrgCode().length() - arg1.getOrgCode().length();
//                    }
//                });
//                for (SysDepart sysDepart : listSysDeparts) {
//                	String orgCode = sysDepart.getOrgCode();
//                	if(orgCode.length() > codeLength) {
//                		String parentCode = orgCode.substring(0, orgCode.length()-codeLength);
//                		QueryWrapper<SysDepart> queryWrapper = new QueryWrapper<SysDepart>();
//                		queryWrapper.eq("org_code", parentCode);
//                		try {
//                		SysDepart parentDept = sysDepartService.getOne(queryWrapper);
//                		if(!parentDept.equals(null)) {
//							sysDepart.setParentId(parentDept.getId());
//						} else {
//							sysDepart.setParentId(0);
//						}
//                		}catch (Exception e) {
//                			//没有查找到parentDept
//                		}
//                	}else{
//                		sysDepart.setParentId(0);
//					}
//                    sysDepartService.save(sysDepart);
//                }
//                return Result.ok("文件导入成功！数据行数：" + listSysDeparts.size());
//            } catch (Exception e) {
//                log.error(e.getMessage(),e);
//                return Result.error("文件导入失败:"+e.getMessage());
//            } finally {
//                try {
//                    file.getInputStream().close();
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//        return Result.error("文件导入失败！");
//    }
}
