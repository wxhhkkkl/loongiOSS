package com.plat.service.impl.plat;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IOrgUserDao;
import com.plat.dao.plat.PlatOrgDao;
import com.plat.dao.plat.PlatUserDao;
import com.plat.model.plat.PlatOrg;
import com.plat.model.plat.PlatUser;
import com.plat.service.plat.PlatUserService;
import com.plat.util.CipherUtil;
import com.plat.util.CipherUtil.EncryptionException;
@Service
//@Transactional
public class PlatUserServiceImpl implements PlatUserService {
	@Resource
	private PlatUserDao platUserDao;
	@Resource
	private PlatOrgDao platOrgDao;
	@Resource
	private IOrgUserDao orgUserDao;
	private PlatUser platUser;
	private CipherUtil cu;

	
	@Override
	public List<PlatUser> findPlatUsers(PlatUser pu, int[] row) {

		return (List<PlatUser>) platUserDao.findPlatUsers(pu, row);

	}
	@Override
	public PlatUser findByUserName(String username){
		return this.platUserDao.findByUserName(username);
	}
	
	@Override
	public Integer findTotalCount(PlatUser pu) {

		return this.platUserDao.findTotalCount(pu);
	}

	@Override
	@Transactional
	public int savePlatUser(PlatUser pu) throws Exception {
        //将当前系统时间作为创建时间
		pu.setCreateTime(new Date());
		// 密码加密
		if (null != pu.getPassword() && !"".equals(pu.getPassword())) {
			try {
				cu = new CipherUtil();
				String pw = cu.encryptMd5Hash( pu.getPassword(),pu.getUsername());
				PlatOrg po = platOrgDao.getPlatOrgById(new PlatOrg(pu.getOrgId()));
				pu.setOrgName(po.getOrgName());
				pu.setPassword(pw);
			} catch (EncryptionException e) {
				e.printStackTrace();
			}

		}
		return this.platUserDao.savePlatUser(pu);

	}

	@Override
	@Transactional
	public int deletePlatUserByIds(String id) {
        
		String[] ids = id.split(",");
		List<String> delIds = Arrays.asList(ids);
		return this.platUserDao.deletePlatUserByIds(delIds);

	}

	@Override
	@Transactional
	public int updatePlatUser(PlatUser pu) throws Exception {
		
		PlatOrg po = platOrgDao.getPlatOrgById(new PlatOrg(pu.getOrgId()));
		pu.setOrgName(po.getOrgName());
		try {
			//修改时密码加密
			cu = new CipherUtil();
			if(null != pu.getPassword()&&!"".equals(pu.getPassword())) {
				pu.setPassword(cu.encryptMd5Hash( pu.getPassword(),pu.getUsername()));
			}  
		} catch (EncryptionException e) {
			e.printStackTrace();
		}
		return this.platUserDao.updatePlatUser(pu);

	}

	/**
	 * 
	 * @return 如果传过来的参数中没有密码则返回查出来的对象 
	 * <p>如果参数中包含密码则进行密码比较，一致返回查出来的对象，不一致则返回null</p>
	 */
	
	@Override
	public PlatUser findByUserName(PlatUser pu) {

		if (null == pu.getUsername()) {
			return null;
		}
		platUser = this.platUserDao.findByUserName(pu.getUsername());
		if (null != platUser) {
			//查询 用户角色
			Map<String, Object> userInfo = orgUserDao.loadUserInfo(platUser.getUserId().toString());
			if(userInfo==null){
				return null;
			}
			 if(null == pu.getPassword() || "".equals(pu.getPassword())){
				 return null;
			 }
			
			if(userInfo.get("roleCode")!=null && "yewujingli".equals(userInfo.get("roleCode").toString())){//业务经理
				String customer_id = userInfo.get("customer_id")==null?"":userInfo.get("customer_id").toString();
				Map<String, Object> customerInfo = orgUserDao.loadCustomerInfo(customer_id);
				if(customerInfo==null){
					return null;
				}
				Object pas = customerInfo.get("password");
				Object user_name = customerInfo.get("user_name");
				if(null != pas && !"".equals(pas.toString()) && null != user_name && !"".equals(user_name.toString())){
					try {
						cu = new CipherUtil();
						// 对密码进行加密再比较
						String pw = cu.encryptMd5Hash(user_name.toString(),pu.getPassword());//customer 加密使用密码+盐生成
						if (!pas.toString().equals(pw)) {
							return null;
						}
					} catch (EncryptionException e) {
						e.printStackTrace();
					}
				}
			}else{
				try {
					cu = new CipherUtil();
					// 对密码进行加密再比较
					String pw = cu.encryptMd5Hash(pu.getPassword(), pu.getUsername());
					if (!platUser.getPassword().equals(pw)) {
						return null;
					}
				} catch (EncryptionException e) {
					e.printStackTrace();
				}
			}
		}
		return platUser;
	}

	@Override
	@Transactional
	public int updatePassword(String userName, String oldpw, String newpw) throws Exception {

		PlatUser pu = new PlatUser();
		pu.setUsername(userName);
		pu.setPassword(oldpw);
		platUser = this.findByUserName(pu);
		if (null != platUser) {
			try {
				cu = new CipherUtil();
				platUser.setPassword(cu.encryptMd5Hash(newpw, userName));
				return this.platUserDao.updatePlatUser(platUser);
			} catch (EncryptionException e) {
				e.printStackTrace();
			}
		}
		return 0;
	}


	@Override
	public PlatUser findPlatUserById(String userid) {
		return platUserDao.findPlatUserById(userid);
	}

}
