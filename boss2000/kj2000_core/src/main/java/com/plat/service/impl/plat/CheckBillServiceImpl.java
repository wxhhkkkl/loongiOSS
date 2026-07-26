package com.plat.service.impl.plat;

import com.plat.dao.plat.ICheckBillDao;
import com.plat.service.plat.ICheckBillService;
import com.plat.util.Common;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class CheckBillServiceImpl implements ICheckBillService {

    @Resource
    private ICheckBillDao checkBillDaoImpl;

    @Override
    public List<Map<String, Object>> getCheckBillErr(Map<String, String> map) {
        return checkBillDaoImpl.getCheckBillErr(map);
    }

    @Override
    public Integer getCheckBillErrCnt(Map<String, String> map) {
        return checkBillDaoImpl.getChckBillErrCnt(map);
    }

    @Override
    public String dealCheckBillErr(Map<String, String> map) {
        Integer rows = checkBillDaoImpl.dealCheckBillErr(map);
        if(rows>0){
           return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }

    @Override
    public List<Map<String, Object>> getCheckBatch(Map<String, String> map) {
        return checkBillDaoImpl.getCheckBatch(map);
    }

    @Override
    public Integer getCheckBatchCnt(Map<String, String> map) {
        return checkBillDaoImpl.getCheclBatchCnt(map);
    }

    @Override
    public String judgeReCheck(Map<String, String> map) {
        Integer result = checkBillDaoImpl.judgeReCheck(map);
        if(result==0){
            return "true";
        }else if(result<0){
            return "时间段内没有对账记录，无需重新对账";
        }else{
            return "时间段内对账未完全执行结束，无法重新对账";
        }

    }

    @Override
    public List<Map<String, Object>> findAllTenant() {
        return checkBillDaoImpl.findAllTenant();
    }

	@Override
	public List<Map<String, Object>> findCheckDetail(Map<String, String> map) {
		// TODO Auto-generated method stub
		return checkBillDaoImpl.findCheckDetail(map);
	}

	@Override
	public Integer findCheckDetailCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return checkBillDaoImpl.findCheckDetailCount(map);
	}

	@Override
	public List<Map<String, Object>> findCheckDetailPriceSum(Map<String, String> map) {
		return checkBillDaoImpl.findCheckDetailPriceSum(map);
	}
}
