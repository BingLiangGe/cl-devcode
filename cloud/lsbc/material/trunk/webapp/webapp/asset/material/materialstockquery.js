/**
 * Title: 库存查询
 * Author: hardy.cui
 * Date: 2015-11-17
 */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./materialstockquery-ds"),
		BizCommonUtils = require('bizcommon').bizutils,
		ENI = require('common').ENI,
		materialStockDs = DataSet.materialStockDs,
		criteriaDs = DataSet.criteriaDs,
		materialDs = DataSet.materialDs;
	
	// 用户信息
	var user = Utils.getUser();
	// 菜单ID
	var menuId = Utils.request('menuId');
	
	// 库存查询URL 
	materialStockDs.queryUrl("/cl-restapi/dynamicentity/query.do");
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			var branchCode = criteriaDs.getFieldValue("branchCode");
			var materialId = criteriaDs.getFieldValue("materialId");
			var params;
			if(branchCode == null){
				if(materialId == null){
					params = {"bocode":"mat_materialstock"};
				}else{
					params = {"bocode":"mat_materialstock","materialId": materialId};
				}
			}else{
				params = {"bocode":"mat_materialstock","branchCode": branchCode, "materialId": materialId};
			}
			
			$('body').showLoading();
			materialStockDs.query(params).done(function(result){
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件','warning');
				}
				materialStockDs.fixedFilter('[quantity] != "'+ 0 +'"');
				materialStockDs.filtered(true);
				$('body').hideLoading();
			}).fail(function(){
				$('body').hideLoading();
			});
		},
	    
		//物料库存信息导出
		exports: function(){
			var fileName = '物料库存信息.xlsx', data = materialStockDs.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		
		//清空
		criteriaCancel : function() {
			criteriaDs.cancel();
		}		
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'query'}
	];
	BizCommonUtils.createAction('mat_materialstock', actions);
	
	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var quantity = dataset.getFieldValue('quantity');
		var materialId = dataset.getFieldValue('materialId');
		var safetyStock = -1;	//默认没有安全库存，而且库存不可能为负数，所以设定没设置安全库存的时候安全库存为-1
        if(DataSet.materialDs.findByField('materialId', materialId)){
        	safetyStock = DataSet.materialDs.getRecord().safetyStock;
        }
		var jqTr = $(otr);
		if(quantity < safetyStock){
			jqTr.addClass("pro-red");
		}else{
			jqTr.removeClass("pro-red");
		}
  	}
  	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds,inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 物料按编码及名称搜索
	window.doGetMaterialFilterField = function(lkds,inputValue){
		var c = inputValue.substring(0,1);
		if(c >= '0' && c <= '9')
			return 'materialCode';
		else return 'materialName';
	}
	// 物料种类按编码及名称搜索
	window.doGetMaterialTypeFilterField = function(lkds,inputValue){
		var c = inputValue.substring(0,1);
		if(c >= '0' && c <= '9')
			return 'materialTypeCode';
		else return 'materialTypeName';
	}
	 //适应全屏
	Utils.autoPageSize(60);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});