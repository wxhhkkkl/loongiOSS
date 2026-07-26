package com.kangjia.common.api.vo;

import java.util.List;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 *   接口返回数据格式
 * @author nz
 * @date  2019年1月19日
 */
@Data
@ApiModel(value="接口返回对象", description="接口返回对象")
public class PageData{
	private List records;
	private int total;
	public PageData() {
		super();
	}
	public PageData(List records, int total) {
		super();
		this.records=records;
		this.total=total;
	}
}