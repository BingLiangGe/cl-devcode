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
		BizCache=require("bizcommon").bizcache,
		dsCriteria = DataSet.dsCriteria;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var ENI = require('common').ENI;
	
	var subBranchCodes = new Array();
	
	BizCache.queryData("pub_branch").done(
	function(data){
		if(data){							
    		DataSet.branchDs.dataList(data);
    		var innerCode = user.innerCode;
    		DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%") && [isSettlementCenter] === 1');
			DataSet.branchDs.filtered(true);	
			
			DataSet.branchLookUpDs.dataList(data);
			
			//找出当前网点下属中心网点的branchCode的集合，后面查询的时候用于过滤查询记录
			var subBranchs = DataSet.branchDs.filteredDataList();
			for(var i=0,len=subBranchs.length; i<len; i++){
				subBranchCodes.push(subBranchs[i].branchCode);
			}
		}
	});
	
	dsMaterialStock.queryUrl("/cl-restapi/dynamicentity/query.do");
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			dsCriteria.setFieldValue("bocode","ma_materialstock");
			dsMaterialStock.query(dsCriteria.getRecord()).done(function(result){
				dsMaterialStock.dataList(null);
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件','warning');
				}else{
					//过滤出当前网点即其下属中心网点的记录
					var data = result.main;
					var newData = new Array();
					for(var i=0,len=data.length; i<len; i++){
						if($.inArray(data[i].branchCode, subBranchCodes) != -1){
							newData.push(data[i]);
						}
					}
					if(newData.length == 0){
						Clui.show('无查询记录，请重新输入查询条件','warning');
					}else{
						dsMaterialStock.dataList(newData);
						
						dsMaterialStock.iterate(function(){
							var materialId = this.getFieldValue('materialId');
							this.setFieldValue("materialName",materialId);
							this.setFieldValue("safetyStock",materialId);
						});
					}
				}
			});
		},
	    
		//物料库存信息导出
		exports: function(){
			var fileName = '物料库存信息.xlsx', data = dsMaterialStock.exportCsv(true, true);
			ENI.exports(data, fileName);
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
	BizCommonUtils.createAction('ma_materialstock', actions);
	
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
		}else{
			jqTr.removeClass("pro-red");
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
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});