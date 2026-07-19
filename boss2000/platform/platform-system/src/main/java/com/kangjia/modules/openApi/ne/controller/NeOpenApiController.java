package com.kangjia.modules.openApi.ne.controller;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kangjia.common.api.vo.Result;
import com.kangjia.common.util.DateUtils;
import com.kangjia.modules.openApi.ne.entry.NeInfo;
import com.kangjia.modules.service.ne.entity.Ne;
import com.kangjia.modules.service.ne.service.INeService;
import com.kangjia.modules.service.neReportver.entity.NeReportver;
import com.kangjia.modules.service.neReportver.service.INeReportverService;
import com.kangjia.modules.service.tariffPackageInfo.entity.TariffPackageInfo;
import com.kangjia.modules.service.tariffPackageInfo.service.ITariffPackageInfoService;
import com.kangjia.modules.service.xtbm.entity.Xtbm;
import com.kangjia.modules.service.xtbm.service.IXtbmService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 设备
 * @Author: nz
 * @Date: 2021-07-08
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "ERP设备分销记录单")
@RestController
@RequestMapping("/openApi/ne/")
public class NeOpenApiController {
	@Autowired
	private IXtbmService xtbmService;
	@Autowired
	private INeService neService;
	@Autowired
	private INeReportverService neReportverService;
	@Autowired
	private ITariffPackageInfoService tariffPackageInfoService;

	@ApiOperation(value = "设备信息查询", notes = "设备信息查询")
	@GetMapping(value = "/getNeInfo")
	public Result<NeInfo> getNeInfo(@RequestParam(name = "snNum", required = true) String snNum) {
		Result<NeInfo> result = new Result<NeInfo>();
		Ne ne = neService.queryNeInfoBySn(snNum);
		if (ne == null) {
			return result.error500("未找到设备信息");
		}
		NeInfo nd = new NeInfo(ne.getNeNo());
		BeanUtils.copyProperties(ne, nd);
		nd.setHandleModeName(getEnumName("HANDLE_MODE", ne.getHandleMode()));//业务模式
		nd.setDeviceTypeIdName(getEnumName("DEVICE_TYPE_ID", ne.getDeviceTypeId()));//运营版本1非运营；2运营 private
		nd.setDeviceStatusName(getEnumName("DEVICE_STATUS", ne.getDeviceStatus()));//设备状态0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货 private
		nd.setPaymentTypeName(getEnumName("PAYMENT_TYPE", ne.getPaymentType()));
		nd.setUserRegisterVerName(getEnumName("USER_REGISTER_VER", ne.getUserRegisterVer()));//用户注册版本 private String
		nd.setOnlineStatusName(getEnumName("ONLINE_STATUS", ne.getOnlineStatus()));
		nd.setDeviceReportName(getDeviceReportName(ne.getDeviceReport()));//报告版本 private String paymentTypeName;//支付页面类型
		dealTariff(nd);// 套餐
		dealRentDate(nd);// 有效期
		result.setResult(nd);
		result.success("查询成功");
		return result;
	}

	private String getEnumName(String groupId, Integer id) {
		if (id == null) {
			return null;
		}
		Xtbm xtbm = xtbmService.queryByGroupId(groupId, id);
		if (xtbm == null) {
			return null;
		}
		return xtbm.getName();
	}

	private String getDeviceReportName(Integer deviceReport) {
		NeReportver neReportver = neReportverService.getById(deviceReport);
		if (neReportver == null) {
			return null;
		}
		return neReportver.getReportName();

	}

	private void dealTariff(NeInfo nd) {
		TariffPackageInfo ti = tariffPackageInfoService.getById(nd.getTariffPackageId());
		if (ti == null) {
			return;
		}
		nd.setTariffPackageIdName(ti.getName());
		if (ti.getTariffPackageType() == 2) {
			Integer total = nd.getRechargeInsepectCount();
			Integer useCount = nd.getInspectedCount();
			if (total != null) {
				if (useCount == null) {
					useCount = 0;
				}
				int unUsedCount = total - useCount;
				if (unUsedCount < 0) {
					unUsedCount = 0;
				}
				nd.setValidityInspectedCount(unUsedCount);
			}
		}

	}

	private void dealRentDate(NeInfo nd) {
		StringBuffer sb = new StringBuffer("");
		String startDate = DateUtils.date2Str(nd.getRentStartDate());
		String endDate = DateUtils.date2Str(nd.getExpiryDate());
		if (startDate != null && endDate != null) {
			sb.append(startDate);
			sb.append("-");
			sb.append(endDate);
		} else if (startDate != null) {
			sb.append(startDate);
			sb.append("起");
		} else if (endDate != null) {
			sb.append("至");
			sb.append(endDate);
		}
		String rentDate = sb.toString();
		if (StringUtils.isNotBlank(rentDate)) {
			nd.setValidityPeriod(rentDate);
		}
	}

}
