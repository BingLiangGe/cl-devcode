/**
 * Title: 货物跟踪查询
 * Author: wolf.lang
 * Author:abing.ge 修改表头属性(追加了序号字段)
 * Date: 2015-03-05
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	
	//查询数据集
	var fldCfg = [
	   { name: 'wayBillNos', type: 'S', length: 300, label: '运单号'}
   	];
	
	DataSet.goodsTrackCriteria = new jslet.data.createDataset('goodsTrackCriteria', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '详情';
			a.href = 'javascript:void(0);';
	        a.onclick=function(){
	        	 window.setTimeout( DataSet.showEditDialog, 1);
	        }
	        oDiv.style.textAlign = "center";
	        $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(a);
	        otd.appendChild(oDiv);
		}
	};
	
  //定义表头属性
	fldCfg = [
	     {name: 'goodstrackingid',  type: 'N', length: 200, label: '序号', displayWidth: 5,required:true , visible:false},     
	     { name: 'waybillno', type: 'S', length: 11, label: '运单编号', displayWidth: 12},     
	     { name : 'currenttime', type: 'D', label: '当前系统时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'currentstate', type: 'S', length: 50, label: '当前状态', displayWidth: 20}
	];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
	
	//定义货物跟踪查询表头属性
	fldCfg = [
	     { name : 'time', type: 'D', label: '系统登记时间',displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
	     { name : 'scannertime', type: 'D', label: '系统扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
	     { name: 'waybillnostate', type: 'S', length: 50, label: '运单状态', displayWidth: 40,readOnly:true}
	];
	// 创建表的数据集
	DataSet.dsDialog = jslet.data.createDataset('dsDialog', fldCfg);
	
	
	
	//显示列表数据集
	tableCfg = { type: "DBTable", dataset: "dsTable", onlySpecifiedCol: true, rowHeight:28,
            columns: [
                      { field:'goodstrackingid'},
                      { field: "waybillno" }, 
                      { field: "currenttime" },
                      {field:"currentstate"}, 
                      {cellRender: commandCellRender,width:40,label:"操作"}]
    };
	module.exports = DataSet;
});