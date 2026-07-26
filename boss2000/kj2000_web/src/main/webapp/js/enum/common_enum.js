
var cache_xtbmMap = {};
var cache_device_status_name = "DEVICE_STATUS";
var cache_device_status_map={};
var cache_device_type_name = "DEVICE_TYPE";
var cache_device_type_map={};
var cache_device_type_arr=[];
var cache_device_type_id_name = "DEVICE_TYPE_ID";
var cache_device_type_id_map={};
var cache_device_type_id_arr=[];
var cache_scene1_id_name="SCENE1";
var cache_scene1_id_map={};
var cache_scene2_id_name="SCENE2";
var cache_scene2_id_map={};
var cache_province_map={};
var cache_province_arr=[];
var cache_city_map={};
var cache_city_arr_map={};
var cache_region_map={};
var cache_region_arr_map={};
var cache_scene1_arr=new Array();
var cache_scene2_arr_map={};
var cache_tariff_package_map = {};
var cache_tariff_package_arr=[];
var cache_rent_tariff_package_map = {};
var cache_rent_tariff_package_arr=[];
var device_type_id_arr=[];
var cache_payment_type_name="PAYMENT_TYPE";
var cache_payment_type_map={};
var cache_is_blacklist_name="IS_BLACKLIST";
var cache_is_blacklist_map={};
var cache_is_vip_name="IS_VIP";
var cache_is_vip_map={};
var cache_is_age_name="IS_AGE";
var cache_is_age_map={};
var cache_is_user_dimension_name="IS_USER_DIMENSION";
var cache_is_user_dimension_map={};
var cache_guide_type_name="GUIDE_TYPE";
var cache_guide_type_map={};
var cache_online_status_name="ONLINE_STATUS";
var cache_online_status_map={};
var cache_online_status_arr=[];
var cache_del_flag_name="DEL_FLAG";
var cache_del_flag_map={};
var cache_grant_type_name="GRANT_TYPE";
var cache_grant_type_map={};
var cache_grant_type_arr=[];
var cache_rule_type_name="RULE_TYPE";
var cache_rule_type_map={};
var cache_rule_type_arr=[];
var cache_activity_type_name="ACTIVITY_STATUS";
var cache_activity_type_map={};
var cache_activity_type_arr=[];
var cache_target_rule_type_name="TARGET_RULE_TYPE";
var cache_target_rule_type_map={};
var cache_target_rule_type_arr=[];
var cache_discount_type_name="DISCOUNT_TYPE";
var cache_discount_type_map={};
var cache_discount_type_arr=[];
var cache_target_type_name="TARGET_TYPE";
var cache_target_type_map={};
var cache_target_type_arr=[];
var cache_activity_types_name="ACTIVITY_TYPE";
var cache_activity_types_map={};
var cache_activity_types_arr=[];
var cache_user_status_name="USER_STATUS";
var cache_user_status_map={};
var cache_user_status_arr=[];
var cache_pay_type_name="PAY_TYPE";
var cache_pay_type_map={};
var cache_pay_type_arr=[];
var cache_pay_channel_type_name="PAY_CHANNEL_TYPE";
var cache_pay_channel_type_map={};
var cache_pay_channel_type_arr=[];
var cache_check_status_name="CHECKBILL_STATUS";
var cache_check_status_map={};
var cache_check_status_arr=[];
var company_type_name="COMPANY_TYPE";
var company_type_map={};
var company_type_arr=[];
var rent_status_name="RENT_STATUS";
var rent_status_map={};
var rent_status_arr=[];

var banner_type_name="BANNER_TYPE";
var banner_type_map={};
var banner_type_arr=[];

var report_source_name="REPORT_SOURCE";
var report_source_map={};
var report_source_arr=[];

var report_customer_type_name="REPORT_CUSTOMER_TYPE";
var report_customer_type_map={};
var report_customer_type_arr=[];

var banner_page_name="BANNER_PAGE";
var banner_page_map={};
var banner_page_arr=[];

var handle_mode_name="HANDLE_MODE";
var handle_mode_map={};
var handle_mode_arr=[];

var netype_group_name="NETYPE_GROUP";
var netype_group_map={};
var netype_group_arr=[];

var user_register_ver_name="USER_REGISTER_VER";
var user_register_ver_map={};
var user_register_ver_arr=[];


function init_package_data(){
	Ext.Ajax.request({
		async: false,
        url : webPath + 'mgr/tariffPackage_findTariffPackages.action',
        success : function(response, options) {
            var responseArray = Ext.util.JSON.decode(response.responseText);
            var jsondata = responseArray.data;
            var length = jsondata.length;
            cache_tariff_package_arr[0]=['','请选择'];
            cache_rent_tariff_package_arr[0]=['','请选择'];
            var a=0;
            var b=0;
            for(var i=0;i<length;i++){
            	var tariffPackage = jsondata[i];
            	var type = tariffPackage.tariff_package_type;
            	if(type && type==2){//租赁
            		cache_rent_tariff_package_map[tariffPackage.tariff_package_id]=tariffPackage.name;
                	cache_rent_tariff_package_arr[a+1]=[tariffPackage.tariff_package_id,tariffPackage.name];
                	a++;
            	}else{
            		cache_tariff_package_map[tariffPackage.tariff_package_id]=tariffPackage.name;
                	cache_tariff_package_arr[b+1]=[tariffPackage.tariff_package_id,tariffPackage.name];
                	b++;
            	}
            
            }
        }
	});
};


function init_package_map(map){
	if(isEmptyObject(map)){
		init_package_data();
	}
}

function getPackageRender(key,map){
	
	if (isBlank(key)) {
		return '--';
	} else{
		init_package_map(map);
		var value = map[key];
		return value;
	}
};


function getRenderWithColumnName(value,column_name,map){
	
	if (isBlank(value)) {
		return '--';
	} else{
		var name = column_name+"-"+value;
		init_xtbm_map(map);
		var value = map[name];
		return value;
	}
};

function init_enum_cache(){
	init_xtbm_data();
	init_areas_data();
	init_package_data();
};

function init_xtbm_data(){
	
	Ext.Ajax.request({
		async: false,
        url : webPath + 'mgr/platXTBM_findPlatXTBM.action',
        success : function(response, options) {
            var responseArray = Ext.util.JSON.decode(response.responseText);
            var jsondata = responseArray.data;
            var length = jsondata.length;
            var scene1_index = 1;
            var device_type_index = 0;
            var device_type_id_index=0;
            var grant_type_id_index=0;
            var rule_type_id_index=0;
            var activity_rule_id_index=0;
            var target_rule_type_id_index=0;
            var discount_type_id_index=0;
            var target_type_id_index=0;
            var activity_types_id_index=0;
            var user_status_id_index=0;
            var pay_type_id_index=0;
            var pay_channel_type_id_index=0;
            var check_bill_status_id_index=0;
            var company_type_index=0;
            var rent_status_index=0;
            var banner_type_index=0;
            var report_source_index=0;
            var report_customer_type_index=0;
            var banner_page_index=0;
            var handle_mode_index=0;
            var netype_group_index=0;
            var user_register_ver_index=0;
            cache_scene1_arr[0]=['0','请选择'];
            for(var i=0;i<length;i++){
            	var xtbm = jsondata[i];
            	var groupId = xtbm.groupId;
            	if(groupId==cache_device_status_name){
            		cache_device_status_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_device_type_name){
            		cache_device_type_map[xtbm.id]=xtbm.name;
            		cache_device_type_arr[device_type_index]=[xtbm.id,xtbm.name];//有默认值
            		device_type_index++;
            	}else if(groupId==cache_device_type_id_name){
            		cache_device_type_id_map[xtbm.id]=xtbm.name;
            		cache_device_type_id_arr[device_type_id_index]=[xtbm.id,xtbm.name];//有默认值
            		device_type_id_index++;
            	}else if(groupId==cache_scene1_id_name){
            		cache_scene1_id_map[xtbm.id]=xtbm.name;
            		cache_scene1_arr[scene1_index]=[xtbm.id,xtbm.name];//有默认值
            		scene1_index++;
            		cache_scene2_arr_map[xtbm.id]=new Array(['0','请选择']);//有默认值
            	}else if(groupId==cache_scene2_id_name){
            		cache_scene2_id_map[xtbm.id]=xtbm.name;
            		var pid = xtbm.pid;
            		var scene2_arr = cache_scene2_arr_map[pid];
            		if(scene2_arr){
            			scene2_arr.push([xtbm.id,xtbm.name]);
                		cache_scene2_arr_map[pid]=scene2_arr;
            		}
            	}else if(groupId==cache_payment_type_name){
            		cache_payment_type_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_is_blacklist_name){
            		cache_is_blacklist_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_is_vip_name){
            		cache_is_vip_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_is_age_name){
            		cache_is_age_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_is_user_dimension_name){
            		cache_is_user_dimension_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_guide_type_name){
            		cache_guide_type_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_online_status_name){
            		cache_online_status_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_del_flag_name){
            		cache_del_flag_map[xtbm.id]=xtbm.name;
            	}else if(groupId==cache_grant_type_name){
            		cache_grant_type_map[xtbm.id]=xtbm.name;
            		cache_grant_type_arr[grant_type_id_index]=[xtbm.id,xtbm.name];//有默认值
            		grant_type_id_index++;
            	}else if(groupId==cache_rule_type_name){
            		cache_rule_type_map[xtbm.id]=xtbm.name;
            		cache_rule_type_arr[rule_type_id_index]=[xtbm.id,xtbm.name];//有默认值
            		rule_type_id_index++;
            	}else if(groupId==cache_activity_type_name){
            		cache_activity_type_map[xtbm.id]=xtbm.name;
            		cache_activity_type_arr[activity_rule_id_index]=[xtbm.id,xtbm.name];
            		activity_rule_id_index++;
            	}else if(groupId==cache_target_rule_type_name){
            		cache_target_rule_type_map[xtbm.id]=xtbm.name;
            		cache_target_rule_type_arr[target_rule_type_id_index]=[xtbm.id,xtbm.name];
            		target_rule_type_id_index++;
            	}else if(groupId==cache_discount_type_name){
            		cache_discount_type_map[xtbm.id]=xtbm.name;
            		cache_discount_type_arr[discount_type_id_index]=[xtbm.id,xtbm.name];
            		discount_type_id_index++;
            	}else if(groupId==cache_target_type_name){
            		cache_target_type_map[xtbm.id]=xtbm.name;
            		cache_target_type_arr[target_type_id_index]=[xtbm.id,xtbm.name];
            		target_type_id_index++;
            	}else if(groupId==cache_activity_types_name){
            		cache_activity_types_map[xtbm.id]=xtbm.name;
            		cache_activity_types_arr[activity_types_id_index]=[xtbm.id,xtbm.name];
            		activity_types_id_index++;
            	}else if(groupId==cache_user_status_name){
                    cache_user_status_map[xtbm.id]=xtbm.name;
                    cache_user_status_arr[user_status_id_index]=[xtbm.id,xtbm.name];
                    user_status_id_index++;
				}else if(groupId==cache_pay_type_name){
                    cache_pay_type_map[xtbm.id]=xtbm.name;
                    cache_pay_type_arr[pay_type_id_index]=[xtbm.id,xtbm.name];
                    pay_type_id_index++;
				}else if(groupId==cache_pay_channel_type_name){
            		cache_pay_channel_type_map[xtbm.id]=xtbm.name;
            		cache_pay_channel_type_arr[pay_channel_type_id_index]=[xtbm.id,xtbm.name];
                    pay_channel_type_id_index++;
				}else if(groupId==cache_check_status_name){
            		cache_check_status_map[xtbm.id]=xtbm.name;
            		cache_check_status_arr[check_bill_status_id_index]=[xtbm.id,xtbm.name];
                    check_bill_status_id_index++;
				}else if(groupId==company_type_name){
					company_type_map[xtbm.id]=xtbm.name;
            		company_type_arr[company_type_index]=[xtbm.id,xtbm.name];
            		company_type_index++;
				}else if(groupId==rent_status_name){
					rent_status_map[xtbm.id]=xtbm.name;
					rent_status_arr[rent_status_index]=[xtbm.id,xtbm.name];
					rent_status_index++;
				}else if(groupId==banner_type_name){
					banner_type_map[xtbm.id]=xtbm.name;
					banner_type_arr[banner_type_index]=[xtbm.id,xtbm.name];
					banner_type_index++;
				}else if(groupId==report_source_name){
					report_source_map[xtbm.id]=xtbm.name;
					report_source_arr[report_source_index]=[xtbm.id,xtbm.name];
					report_source_index++;
				}else if(groupId==report_customer_type_name){
					report_customer_type_map[xtbm.id]=xtbm.name;
					report_customer_type_arr[report_customer_type_index]=[xtbm.id,xtbm.name];
					report_customer_type_index++;
				}else if(groupId==banner_page_name){
					banner_page_map[xtbm.id]=xtbm.name;
					banner_page_arr[banner_page_index]=[xtbm.id,xtbm.name];
					banner_page_index++;
				}else if(groupId==handle_mode_name){
					handle_mode_map[xtbm.id]=xtbm.name;
					handle_mode_arr[handle_mode_index]=[xtbm.id,xtbm.name];
					handle_mode_index++;
				}else if(groupId==netype_group_name){
					netype_group_map[xtbm.id]=xtbm.name;
					netype_group_arr[netype_group_index]=[xtbm.id,xtbm.name];
					netype_group_index++;
				}else if(groupId==user_register_ver_name){
					user_register_ver_map[xtbm.id]=xtbm.name;
					user_register_ver_arr[user_register_ver_index]=[xtbm.id,xtbm.name];
					user_register_ver_index++;
				}else{
            		cache_xtbmMap[xtbm.xtbmId] = xtbm.name;
            	}
            };
        }
	});
};

function init_areas_data(){
	Ext.Ajax.request({
		async: false,
        url : webPath + 'plat/area_findAreas.action',
        success : function(response, options) {
            var responseArray = Ext.util.JSON.decode(response.responseText);
            var jsondata = responseArray.data;
            var length = jsondata.length;
            for(var i=0;i<length;i++){
            	var area = jsondata[i];
            	var area_type = area.area_type;
            	if(area_type==1){
            		cache_province_map[area.area_id]=area.area_name;
            		cache_city_arr_map[area.area_id]=new Array();//有默认值
            	}else if(area_type==2){
            		cache_city_map[area.area_id]=area.area_name;
            		var city_arr = cache_city_arr_map[area.pid];
            		if(city_arr){
            			city_arr.push([area.area_id,area.area_name]);
                		cache_city_arr_map[area.pid]=city_arr;
            		}
            		cache_region_arr_map[area.area_id]=new Array();//有默认值
            	}else if(area_type==3){
            		cache_region_map[area.area_id]=area.area_name;
            		var region_arr = cache_region_arr_map[area.pid];
            		if(region_arr){
            			region_arr.push([area.area_id,area.area_name]);
                		cache_region_arr_map[area.pid]=region_arr;
            		}
            	}
            };
        }
	});
};
var del_flag_render = function(value){
	return getRender_xtbm(value,cache_del_flag_map);
};
var online_status_render = function(value){
	return getRender_xtbm(value,cache_online_status_map);
};
var getCacheOnlineStatusData = function(){
	if(cache_online_status_arr === undefined||cache_online_status_arr == false){
		var i=0;
		init_xtbm_map(cache_online_status_map);
		cache_online_status_arr[0]=["-1","请选择"];
		for(key in cache_online_status_map){
			cache_online_status_arr[i+1]=[key,cache_online_status_map[key]];
			i++;
		}
	}
	return cache_online_status_arr;
};

var device_status_render = function(value) {
	return getRender_xtbm(value,cache_device_status_map);
};
var cache_device_status_arr=[];
var getDeviceStatusData = function(){
	if(cache_device_status_arr === undefined||cache_device_status_arr == false){
		init_xtbm_map(cache_device_status_map);
		var i=0;
		for(key in cache_device_status_map){
			cache_device_status_arr[i]=[key,cache_device_status_map[key]];
			i++;
		}
	}
	return cache_device_status_arr;
};

var device_type_render = function(value) {
	return getRender_xtbm(value,cache_device_type_map);
};
var device_type_id_render = function(value){
	return getRender_xtbm(value,cache_device_type_id_map);
};
var scene1_id_render = function(value){
	return getRender_xtbm(value,cache_scene1_id_map);
};
var scene2_id_render = function(value){
	return getRender_xtbm(value,cache_scene2_id_map);
};
var is_blacklist_render = function(value){
	return getRender_xtbm(value,cache_is_blacklist_map);
};
var cache_is_blacklist_arr=[];
var getIsBlackListData = function(){
	if(cache_is_blacklist_arr === undefined||cache_is_blacklist_arr == false){
		var i=0;
		init_xtbm_map(cache_is_blacklist_map);
		for(key in cache_is_blacklist_map){
			cache_is_blacklist_arr[i]=[key,cache_is_blacklist_map[key]];
			i++;
		}
	}
	
	return cache_is_blacklist_arr;
};

var is_vip_render = function(value){
	return getRender_xtbm(value,cache_is_vip_map);
};
var cache_is_vip_arr=[];
var getIsVipData = function(){
	if(cache_is_vip_arr === undefined||cache_is_vip_arr == false){
		var i=0;
		init_xtbm_map(cache_is_vip_map);
		for(key in cache_is_vip_map){
			cache_is_vip_arr[i]=[key,cache_is_vip_map[key]];
			i++;
		}
	}
	return cache_is_vip_arr;
};

var payment_type_render = function(value){
	return getRender_xtbm(value,cache_payment_type_map);
};
var cache_payment_type_arr=[];
var getPaymentTypeData = function(value){
	if(cache_payment_type_arr === undefined||cache_payment_type_arr == false){
		var i=0;
		init_xtbm_map(cache_payment_type_map);
		for(key in cache_payment_type_map){
			cache_payment_type_arr[i]=[key,cache_payment_type_map[key]];
			i++;
		}
	}
	return cache_payment_type_arr;
};
var province_render = function(value){
	return getRender_area(value,cache_province_map);
};

function init_xtbm_map(map){
	if(isEmptyObject(map)){
		init_xtbm_data();
	}
}


function isEmptyObject(map) {
	for (key in map){
		return false;
	}
	return true;
};
var getProvinceData = function(){
	if(cache_province_arr === undefined||cache_province_arr == false){
		var i=0;
		init_area_map(cache_province_map);
		for(key in cache_province_map){
			cache_province_arr[i]=[key,cache_province_map[key]];
			i++;
		}
	}
	return cache_province_arr;
};
var city_render = function(value){
	return getRender_area(value,cache_city_map);
};
var getCityData = function(province_id){
	init_area_map(cache_city_arr_map);
	var city_arr_ret = cache_city_arr_map[province_id];
	if(city_arr_ret === undefined||city_arr_ret == false){
		city_arr_ret=[];
	}
	return city_arr_ret;
};
var region_render = function(value){
	return getRender_area(value,cache_region_map);
};
var getRegionData = function(city_id){
	init_area_map(cache_region_arr_map);
	var region_arr_ret = cache_region_arr_map[city_id];
	if(region_arr_ret === undefined||region_arr_ret == false){
		region_arr_ret=[];
	}
	return region_arr_ret;
};
var tariff_package_render = function(value){
	return getPackageRender(value,cache_tariff_package_map);
};

var guide_type_render = function(value){
	return getRender_xtbm(value,cache_guide_type_map);
};
var cache_guide_type_arr=[];
var getGuideTypeData = function(){
	if(cache_guide_type_arr === undefined||cache_guide_type_arr == false){
		var i=0;
		init_xtbm_map(cache_guide_type_map);
		for(key in cache_guide_type_map){
			cache_guide_type_arr[i]=[key,cache_guide_type_map[key]];
			i++;
		}
	}
	return cache_guide_type_arr;
};
var is_age_render = function(value){
	return getRender_xtbm(value,cache_is_age_map);
};
var cache_is_age_arr=[];
var getIsAgeData = function(){
	if(cache_is_age_arr === undefined||cache_is_age_arr == false){
		var i=0;
		init_xtbm_map(cache_is_age_map);
		for(key in cache_is_age_map){
			cache_is_age_arr[i]=[key,cache_is_age_map[key]];
			i++;
		}
	}
	return cache_is_age_arr;
};
var is_user_dimension_render = function(value){
	return getRender_xtbm(value,cache_is_user_dimension_map);
};
var cache_is_user_dimension_arr=[];
var getIsUserDimensionData = function(){
	if(cache_is_user_dimension_arr === undefined||cache_is_user_dimension_arr == false){
		var i=0;
		init_xtbm_map(cache_is_user_dimension_map);
		for(key in cache_is_user_dimension_map){
			cache_is_user_dimension_arr[i]=[key,cache_is_user_dimension_map[key]];
			i++;
		}
	}
	return cache_is_user_dimension_arr;
};
//用于区域查询
function getRender_area(key,map){
	
	if (isBlank(key)) {
		return '--';
	}
	init_area_map(map);
	var value = map[key];
	return value;
};
function init_area_map(map){
	if(isEmptyObject(map)){
		init_areas_data();
	}
}

function getRender_xtbm(key,map){
	
	if (isBlank(key)) {
		return '--';
	}
	init_xtbm_map(map);
	var value = map[key];
	return value;
};
function getCacheScene1Data(){
	if(cache_scene1_arr === undefined||cache_scene1_arr == false){
		init_xtbm_data();
	}
	return cache_scene1_arr;
}
function getCacheScene2Data(scene1_id){
	init_xtbm_map(cache_scene2_arr_map);
	var scene2_arr_ret = cache_scene2_arr_map[scene1_id];
	if(scene2_arr_ret === undefined||scene2_arr_ret == false){
		scene2_arr_ret=[];
	}
	return scene2_arr_ret;
}
function getCacheTariffPackageData(){//套餐列表
	if(cache_tariff_package_arr === undefined||cache_tariff_package_arr == false){
		init_package_data();
	}
	return cache_tariff_package_arr;
}
function getCacheRentTariffPackageData(){//套餐列表
	if(cache_rent_tariff_package_arr === undefined||cache_rent_tariff_package_arr == false){
		init_package_data();
	}
	return cache_rent_tariff_package_arr;
}

function getCacheDeviceTypeData(){//大机器\大桌面。。。
	if(cache_device_type_arr === undefined||cache_device_type_arr == false){
		init_xtbm_data();
	}
	return cache_device_type_arr;
}
function getCacheDeviceTypeIdData(){//运营/非运营
	if(cache_device_type_id_arr === undefined||cache_device_type_id_arr == false){
		init_xtbm_data();
	}
	return cache_device_type_id_arr;
};

function getCacheGrantTypeData(){//被动发放\主动发放
	if(cache_grant_type_arr ===undefined||cache_grant_type_arr==false){
		init_xtbm_data();
	}
	return cache_grant_type_arr;
};
var grant_type_renderer = function(value){//被动发放\主动发放
	return getRender_xtbm(value,cache_grant_type_map);
};

function getCacheRuleTypeData(){//1新用户关注发放2新用户支付发放3...
	if(cache_rule_type_arr===undefined||cache_rule_type_arr==false){
		init_xtbm_data();
	}
	return cache_rule_type_arr;
};
var rule_type_renderer = function(value){//1新用户关注发放2新用户支付发放3...
	return getRender_xtbm(value,cache_rule_type_map);
};

function getCacheActivityTypeData(){//禁用、使能
	if(cache_activity_type_arr===undefined||cache_activity_type_arr==false){
		init_xtbm_data();
	}
	return cache_activity_type_arr;
};
var activity_type_renderer = function(value){//禁用、使能
	return getRender_xtbm(value,cache_activity_type_map);
};

function getCacheTargetRuleTypeData(){//黑名单、白名单
	if(cache_target_rule_type_arr===undefined||cache_target_rule_type_arr==false){
		init_xtbm_data();
	}
	return cache_target_rule_type_arr;
};
var target_rule_type_renderer = function(value){//黑名单、白名单
	return getRender_xtbm(value,cache_target_rule_type_map);
};

function getCacheDiscountTypeData(){//折扣类型
	if(cache_discount_type_arr===undefined||cache_discount_type_arr==false){
		init_xtbm_data();
	}
	return cache_discount_type_arr;
}
var discount_type_renderer = function(value){//折扣类型
	return getRender_xtbm(value,cache_discount_type_map);
};

function getCacheTargetTypeData(){//组织、设备
	if(cache_target_type_arr===undefined||cache_target_type_arr==false){
		init_xtbm_data();
	}
	return cache_target_type_arr;
};
var target_type_renderer = function(value){//组织、设备
	return getRender_xtbm(value,cache_target_type_map);
};

var getCacheActivityTypesData=function(){//活动类型：1优惠券活动  2其他未定义
	if(cache_activity_types_arr===undefined||cache_activity_types_arr==false){
		init_xtbm_data();
	}
	return cache_activity_types_arr;
};
var activity_types_renderer = function(value){//活动类型：1优惠券活动  2其他未定义
	return getRender_xtbm(value,cache_activity_types_map);
};
var getCacheUserStatusData=function(){
	if(cache_user_status_arr===undefined||cache_user_status_arr==false){
        init_xtbm_data();
	}
	return cache_user_status_arr;
};
var user_status_renderer = function(value){
	return getRender_xtbm(value,cache_user_status_map);
};
var getCachePayTypeData=function(){
	if(cache_pay_type_arr===undefined||cache_pay_type_arr==false){
        init_xtbm_data();
	}
	return cache_pay_type_arr;
};
var pay_type_renderer = function (value) {
	
	return getRender_xtbm(value,cache_pay_type_map);
};

var getCaChePayChannelTypeDate=function () {
	if(cache_pay_channel_type_arr===undefined||cache_pay_channel_type_arr==false){
		init_xtbm_data();
	}
	return cache_pay_channel_type_arr;
};

var pay_channel_type_renderer = function(value){
	return getRender_xtbm(value,cache_pay_channel_type_map);
};

//对账执行状态（数组）：下拉用
var getCheckBillStatusData=function () {
	if(cache_check_status_arr===undefined||cache_check_status_arr==false){
		init_xtbm_data();
	}
	return cache_check_status_arr;
};
//对账执行状态（map）：列表展示用
var check_bill_status_renderer = function (value) {
	return getRender_xtbm(value,cache_check_status_map);
};

var getCompanyTypeData=function () {
	if(company_type_arr===undefined||company_type_arr==false){
		init_xtbm_data();
	}
	return company_type_arr;
};
var company_type_renderer = function (value) {
	var arr1 = getRender_xtbm(value,company_type_map);
	return arr1;
};
var getRentStatusData=function () {
	if(rent_status_arr===undefined||rent_status_arr==false){
		init_xtbm_data();
	}
	return rent_status_arr;
};
var rent_status_renderer = function (value) {
	var arr1 = getRender_xtbm(value,rent_status_map);
	return arr1;
};
var getBannerTypeData=function () {
	if(banner_type_arr===undefined||banner_type_arr==false){
		init_xtbm_data();
	}
	return banner_type_arr;
};
var banner_type_renderer = function (value) {
	var arr1 = getRender_xtbm(value,banner_type_map);
	return arr1;
};

var getReportSourceData=function () {
	if(report_source_arr===undefined||report_source_arr==false){
		init_xtbm_data();
	}
	return report_source_arr;
};
var report_source_renderer = function (value) {
	var arr1 = getRender_xtbm(value,report_source_map);
	return arr1;
};

var getReportCustomerTypeData=function () {
	if(report_customer_type_arr===undefined||report_customer_type_arr==false){
		init_xtbm_data();
	}
	return report_customer_type_arr;
};
var report_customer_type_renderer = function (value) {
	var arr1 = getRender_xtbm(value,report_customer_type_map);
	return arr1;
};


var getBannerPageData=function () {
	if(banner_page_arr===undefined||banner_page_arr==false){
		init_xtbm_data();
	}
	return banner_page_arr;
};
var banner_page_renderer = function (value) {
	var arr1 = getRender_xtbm(value,banner_page_map);
	return arr1;
};

var getHandleModeData=function () {
	if(handle_mode_arr===undefined||handle_mode_arr==false){
		init_xtbm_data();
	}
	return handle_mode_arr;
};
var handle_mode_renderer = function (value) {
	var arr1 = getRender_xtbm(value,handle_mode_map);
	return arr1;
};

var getNetypeGroupData=function () {
	if(netype_group_arr===undefined||netype_group_arr==false){
		init_xtbm_data();
	}
	return netype_group_arr;
};
var netype_group_renderer = function (value) {
	var arr1 = getRender_xtbm(value,netype_group_map);
	return arr1;
};

var getUserRegisterVerData=function () {
	if(user_register_ver_arr===undefined||user_register_ver_arr==false){
		init_xtbm_data();
	}
	console.log(user_register_ver_arr);
	return user_register_ver_arr;
};
var user_register_ver_renderer = function (value) {
	var arr1 = getRender_xtbm(value,user_register_ver_map);
	return arr1;
};
