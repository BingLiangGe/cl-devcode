/**
 * Title: forecastarrival
 * Author: wolf.lang
 * Date: 2015-03-10
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		Filesystem = require('common').filesystem,
		moment = require('moment'),
		DataSet = require("./forecastarrival-ds");
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsTable = DataSet.dsTable,
		dsDialog = DataSet.dsDialog,
		dsCriteria = DataSet.dsCriteria;
	
	//设置默认的查询时间
	startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");
	endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
	
	//将默认时间绑定到field上
	dsCriteria.setFieldValue('etd', new Date(startTime), 0);
	dsCriteria.setFieldValue('etd',new Date(endTime), 1);
	
	// 初始化控件
	dsTable.dataList(null);
	dsTable.queryUrl('/cl-restapi/forecastarrival/query.do');
	
	dsDialog.queryUrl('/cl-restapi/forecastarrival/querydetail.do');
	//新建一个弹出框
	var dialog = Clui.createDialog({
		title: '货物明细',
		contentId: 'dialogInfo',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	//弹出框绑定事件
	DataSet.showEditDialog=function(){
		var stowageNo = dsTable.getFieldValue('stowageNo');
		dsDialog.query({'stowageNo':stowageNo}).done(function(){
			dialog.show();			
		});
	};
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			if(dsCriteria.confirm()){
				dsTable.query(dsCriteria.getRecord()).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
				});
			}
		},
		
		criteriaCancel : function() {
			// 清空查询条件
			dsCriteria.dataList(null);
			
			dsCriteria.insertRecord();
			//设置默认的查询时间
			startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");
			endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
			
			//将默认时间绑定到field上
			dsCriteria.setFieldValue('etd', new Date(startTime), 0);
			dsCriteria.setFieldValue('etd',new Date(endTime), 1);
		},
		
		//导出到达预报信息
		dsTableExports: function(e){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '到达预报信息.csv', data = dsTable.exportCsv(true, true);
		    	console.log(data);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
		},
		
		//导出运单货物信息
		dsDialogExports: function(e){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '运单货物信息.csv', data = dsDialog.exportCsv(true, true);
		    	console.log(data);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
		}
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, 		actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, 	actionCode: 'query'},
		{selector: '#btnExports',evt:'click', func:events.dsTableExports, 	actionCode: 'query'},
		{selector: '#btnWayBillGoodsExports', evt:'click', func:events.dsDialogExports, actionCode: 'query'},
	];
	
	Utils.createAction('st_prevehiclearrival', actions);
	        	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 展示jslet控件效果
	Utils.autoPageSize();
	jslet.ui.install(null,parent.globalModule.pageDone);
});