/**
 * Title: 库存查询
 * Author: wolf.lang
 * Date: 2015-08-06
 */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./materialstockquery-ds"),
		dsMaterialStock = DataSet.dsMaterialStock,
		dsCriteria = DataSet.dsCriteria;
	
	dsMaterialStock.queryUrl("/cl-restapi/dynamicentity/query.do");
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			dsCriteria.setFieldValue("bocode","ma_materialstock");
			dsMaterialStock.query(dsCriteria.getRecord()).done(function(result){
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件','warning');
				}else{
					dsMaterialStock.iterate(function(){
						var materialId = this.getFieldValue('materialId');
						this.setFieldValue("materialName",materialId);
						this.setFieldValue("safetyStock",materialId);
					});
				}
			});
		},
	    
		//回单信息导出
		exports: function(){
			var fileName = '物料库存信息.csv', data = dsMaterialStock.exportCsv(true, true);
			Utils.exportsGbkCSV(data, fileName);
		},
		
		//清空
		criteriaCancel : function() {
			dsCriteria.cancel();
		}		
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'query'}
	];
	Utils.createAction('ma_materialstock', actions);
	
	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var quantity = dataset.getFieldValue('quantity');
		var materialId = dataset.getFieldValue('materialId');
		var safetyStock = -1;	//默认没有安全库存，而且库存不可能为负数，所以设定没设置安全库存的时候安全库存为-1
        if(DataSet.dsSafetyStock.findByField('materialId', materialId)){
        	safetyStock = DataSet.dsSafetyStock.getRecord().safetyStock;
        }
		var jqTr = $(otr);
		if(quantity < safetyStock){
			jqTr.addClass("pro-red");
		}
  	}
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	 //适应全屏
	Utils.autoPageSize(60);
    
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});