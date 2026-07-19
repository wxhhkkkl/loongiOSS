package com.kangjia.modules.system.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 登录表单
 *
 * @Author scott
 * @since  2019-01-18
 */
@ApiModel(value="手机号获取验证码", description="手机号获取验证码")
@Data
public class SmsModel {
	@ApiModelProperty(value = "手机号")
    private String mobile;
	@ApiModelProperty(value = "验证模式")
    private String smsmode;
}