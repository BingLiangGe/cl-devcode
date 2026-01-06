/**
 * Title: 运单打印JS 
 * Author: wolf.lang 
 * Date: 2015-01-28
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui");
	var Utils = require("utils");
	var Clui = require("clui");
	var DataSet = require("./waybill-print-ds");
	
	// 取得各个数据集
	var dsWayBillPrint = DataSet.dsWayBillPrint;
	
	// 初始化控件
	dsWayBillPrint.dataList(null);
	
	//点击事件
	var eventMap = {
		"#btnImportFile click":function(){
				Utils.ajax({
					url : '/cl-restapi/waybill-import/waybill-print.do',
					data : {"filePath":'d:\\a.xls'},
					success:function(data){
						// 将查询出来的数据放入数据集中
						dsWayBillPrint.dataList(data.main);
					}
				});
			},
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});