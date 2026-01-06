define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require("common").utils;
	var DataSet = require("./stocklistdetail-ds");
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	//获取数据集
	var dsOrderConfirmDetail = DataSet.dsOrderConfirmDetail;
	
    var events = {
		   stockInOrderDetailExport:function(e){
			Clui.show("导出明细数据!!!!")
			var rows = dsOrderConfirmDetail.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '入库单明细.csv', data = dsOrderConfirmDetail.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
	   }
	};
	// 点击事件
	var eventMap = {
		'#btnExport click' : events.stockInOrderDetailExport,
	};
	
	Utils.fireEvent(eventMap);
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	Utils.autoPageSize(); 
	
});