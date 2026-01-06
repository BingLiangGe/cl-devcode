define(function(require){
	
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require("clui"),
		DataSet = require("./accountfeetype-ds"),
		Utils = require("common").utils,
		Cache = require("bizcommon").bizcache,
		BizCommonUtils = require("bizcommon").bizutils,
		user = Utils.getUser();
	
	
	var menuId = Utils.request('menuId');
	var queryCriteria = DataSet.queryCriteria;
	var accountDs = DataSet.accountDs;
	var feeTypeDs = DataSet.feeTypeDs;
	var feeDs = DataSet.feeDs;
	var branchDs = DataSet.branchDs;
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	var actionBocode = "";
	if(accountTypeDefaultValue = 0){
		actionBocode = "ap_js_advancefeetype";
	}else if(accountTypeDefaultValue = 1){
		actionBocode = "ap_fin_advancefeetype";
	}
	
	
	accountDs.queryUrl('/cl-restapi/advanceaccount/queryfeetypeaccount.do');
	accountDs.recordClass('com.chenlai.cloud.advancepay.AdvanceAccount');
	
	feeTypeDs.submitUrl('/cl-restapi/advanceaccount/saveaccountfeetype.do');
	feeTypeDs.recordClass('com.chenlai.cloud.advancepay.AdvanceAccountFeeType');
	
	var feeTypeQueryDs = feeTypeDs.clone();
	feeTypeQueryDs.queryUrl('/cl-restapi/advanceaccount/findaccountfeetype.do');
	feeTypeQueryDs.recordClass('com.chenlai.cloud.advancepay.AdvanceAccountFeeType');
	
	initBranch();
	
	var rule = {condition: '1',
		rules:[
			{field: 'feeCode', meta: {disabled: true}}
		]
	};
	feeTypeDs.contextRules([rule]);
	feeTypeDs.enableContextRule();
	
	$('#btnSave').attr('disabled',true);
	
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
		var data = feeDs.dataList();
		for(var i=0;i<data.length;i++){
			var obj = data[i];
			if(obj.feeCode == 'CL8' || obj.isEnabled == 0){
				continue;
			}
			feeTypeDs.appendRecord();
			feeTypeDs.setFieldValue('feeCode',obj.feeCode);
			feeTypeDs.setFieldValue('isAdvance',false);
		}
	});
	
	
	// 加载开通预付款网点数据
	function initBranch(){
		var reqData =  {'accountType':0};
		Utils.ajax({
			url : "/cl-restapi/advanceaccount/getadvanceaccountbranch.do",
			async : false,
			data: reqData,
			successHandler : function(result) {
				if (result && result.main) {
					var data =  result.main;
					branchDs.dataList(data);
				}
			},
		});
	}
	
	// 表格行选中事件
	var funcAfterRowSelect = jslet.debounce(doRowAfterSelect, 500);
	accountDs.datasetListener(function(eventType, dataset) {
		if (eventType == jslet.data.DatasetEvent.AFTERSCROLL) {
			funcAfterRowSelect.call();
		}
	});
	
	function doRowAfterSelect() {
		var accountId = accountDs.getFieldValue('accountId');
		if (accountId != null && accountId != 0 && accountId != undefined) {
			
			$('#btnSave').attr('disabled',true);
			DataSet.accountDs.readOnly(true);
			
			feeTypeQueryDs.query({accountId:accountId}).done(function(data){
				if(!data) {return;}
				
				var result = feeTypeQueryDs.dataList();
				
				feeTypeDs.iterate(function(){
					var feeCode = this.getFieldValue('feeCode');
					var exist = false;
					for(var i=0;i<result.length;i++){
						var obj = result[i];
						if(feeCode == obj.feeCode){
							exist = true;
							this.setFieldValue('isAdvance',true);
						}
					}
					if(!exist){
						this.setFieldValue('isAdvance',false);
					}
				});
			})
			.fail(function(data){
				if(!data) {return;}
			});
		}
	}
	
	var events = {
			
		query : function() {
			$('#btnSave').attr('disabled',true);
			accountDs.query(queryCriteria.getRecord());
		},
		
		add : function() {
			accountDs.appendRecord();
			DataSet.accountDs.readOnly(false);
			$('#btnSave').removeAttr('disabled');
			
			feeTypeDs.iterate(function(){
				this.setFieldValue('isAdvance',false);
			});
		},
		
		edit : function() {
			DataSet.accountDs.readOnly(false);
			$('#btnSave').removeAttr('disabled');	
		},
				
		cancel : function() {
			queryCriteria.cancel();
			queryCriteria.insertRecord();
		},
				
		save : function() {
			
			var branchCode = accountDs.getFieldValue('branchCode');
			
			$('body').showLoading();
			feeTypeDs.submit(accountDs.getRecord()).done(function(data){
				$('body').hideLoading();
				if(!data) { return; }
				accountDs.query(queryCriteria.getRecord()).done(function(){
					accountDs.find('[branchCode] == "'+ branchCode +'" ');
					Clui.show(data.extraInfo.success);
				});
			})
			.fail(function(data){
				$('body').hideLoading();
				if(!data) {return;}
			});
		},
	}
	
	var actions =  [
    	{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'query'},
    	{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
    	
    	{selector: '#btnAdd', evt:'click', func:events.add, actionCode: 'edit'},
    	{selector: '#btnEdit', evt:'click', func:events.edit, actionCode: 'edit'},
    	{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'edit'},
    ];
	
	BizCommonUtils.createAction(actionBocode, actions);
	
	
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	Utils.autoPageSize(140);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone(menuId));
});