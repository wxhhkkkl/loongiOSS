package com.plat.model.plat;

import java.io.Serializable;

import org.apache.ibatis.type.Alias;

import com.plat.model.ValueObject;

@Alias("TariffPackage")
public class TariffPackage  extends ValueObject implements Serializable {

	private static final long serialVersionUID = -4437550422363204736L;
	
	private String tariff_package_id;
	private String name;
	
	private String device_type_id;
	
	private String price;
	
	private String original_price;
	
	private String description;
	
	private String create_time;
	
	private Integer tariff_package_type;
	
	private String ntariff_package_id;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTariff_package_id() {
		return tariff_package_id;
	}
	public void setTariff_package_id(String tariff_package_id) {
		this.tariff_package_id = tariff_package_id;
	}
	public String getDevice_type_id() {
		return device_type_id;
	}
	public void setDevice_type_id(String device_type_id) {
		this.device_type_id = device_type_id;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getOriginal_price() {
		return original_price;
	}
	public void setOriginal_price(String original_price) {
		this.original_price = original_price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCreate_time() {
		return create_time;
	}
	public void setCreate_time(String create_time) {
		this.create_time = create_time;
	}
	public Integer getTariff_package_type() {
		return tariff_package_type;
	}
	public void setTariff_package_type(Integer tariff_package_type) {
		this.tariff_package_type = tariff_package_type;
	}
	public String getNtariff_package_id() {
		return ntariff_package_id;
	}
	public void setNtariff_package_id(String ntariff_package_id) {
		this.ntariff_package_id = ntariff_package_id;
	}
	
}
