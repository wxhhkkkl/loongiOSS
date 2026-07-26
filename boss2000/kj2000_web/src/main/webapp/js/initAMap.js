var map, ruler1;
function initAMap() {
	map = new AMap.Map("mapDiv", {
		resizeEnable : true,
		zoom : 10
	});
	map.plugin(["AMap.MapType"], function() {
		var type = new AMap.MapType({
			defaultType : 0
		});
		map.addControl(type);
	});
	map.plugin(["AMap.ToolBar", "AMap.OverView", "AMap.Scale"], function() {
		tool = new AMap.ToolBar({
			direction : true,
			ruler : true,
			autoPosition : false
		});
		map.addControl(tool);
		view = new AMap.OverView();
		map.addControl(view);
		scale = new AMap.Scale();
		map.addControl(scale);
	});
	
	map.plugin(["AMap.RangingTool"], function() {
		ruler1 = new AMap.RangingTool(map);
		AMap.event.addListener(ruler1, "end", function(e) {
			ruler1.turnOff();
		});
		var sMarker = {
			icon : new AMap.Icon({
				size : new AMap.Size(28, 37),
				image : "http://webapi.amap.com/images/custom_a_j.png",
				imageOffset : new AMap.Pixel(0, 0)
			})
		};
		var eMarker = {
			icon : new AMap.Icon({
				size : new AMap.Size(28, 37),
				image : "http://webapi.amap.com/images/custom_a_j.png",
				imageOffset : new AMap.Pixel(-28, 0)
			}),
			offset : new AMap.Pixel(-16, -35)
		};
		var lOptions = {
			strokeStyle : "solid",
			strokeColor : "#FF33FF",
			strokeOpacity : 1,
			strokeWeight : 2
		};
		var rulerOptions = {
			startMarkerOptions : sMarker,
			endMarkerOptions : eMarker,
			lineOptions : lOptions
		};
	});
	var contextMenu = new AMap.ContextMenu();
	contextMenu.addItem("显示全部", function() {
		map.setFitView();
	}, 0);
	contextMenu.addItem("放大一级", function() {
		map.zoomIn();
	}, 1);
	contextMenu.addItem("缩小一级", function() {
		map.zoomOut();
	}, 2);
	contextMenu.addItem("缩放至全国", function(e) {
		map.setZoomAndCenter(4, new AMap.LngLat(108.946609, 34.262324));
	}, 3);

	contextMenu.addItem("添加标记", function(e) {
		var marker = new AMap.Marker({
			map : map,
			position : contextMenuPositon,
			icon : "http://webapi.amap.com/images/marker_sprite.png",
			offset : {
				x : -8,
				y : -34
			}
		});
	}, 4);

	AMap.event.addListener(map, 'rightclick', function(e) {
		contextMenu.open(map, e.lnglat);
		contextMenuPositon = e.lnglat;
		map.setDefaultCursor("url('" + webPath + "/img/closedhand.cur'),pointer");
	});

	AMap.event.addListener(map, 'dblclick', function(e) {
		map.setDefaultCursor("url('" + webPath + "/img/closedhand.cur'),pointer");
	});
	//为地图注册click事件获取鼠标点击出的经纬度坐标
	AMap.event.addListener(map,'click', function (e) {
		$("#txtCoordinate").val(e.lnglat.getLng() + ',' + e.lnglat.getLat());
    });
};
