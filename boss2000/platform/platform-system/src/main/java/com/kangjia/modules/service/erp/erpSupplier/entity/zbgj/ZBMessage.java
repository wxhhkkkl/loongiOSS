package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBMessage {
	private String	title	;//消息的标题
	private String	text	;//消息的正文
	private String	url  	;//显示该消息后，系统应跳转的网址，二次开发无用。
	private Integer	wait	;//该消息在前端的呈现时长，单位为秒。
	private String	target	;//消息如果包含链接，链接的跳转方式，二次开发无用。
	private String	uitype	;//消息的UI类型，二次开发无用。
	private String	data	;//消息的附加数据，扩展用。
}
