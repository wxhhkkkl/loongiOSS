package com.plat.service.impl.plat;

import com.plat.dao.IPayOrderDao;
import com.plat.service.plat.IPayChannelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PayChannelServiceImpl implements IPayChannelService {

    @Autowired
    IPayOrderDao payOrderDao;

    @Override
    public List<Map<String, Object>> getAllPayChannels() {
        return payOrderDao.findAllPayChennel();
    }

    @Override
    public List<Map<String, Object>> getDevicePayChannel() {
        return payOrderDao.findDevicePayChannel();
    }

    @Override
    public List<Map<String, Object>> findAllSaasInfo() {
        return payOrderDao.findAllSaasInfo();
    }
}
