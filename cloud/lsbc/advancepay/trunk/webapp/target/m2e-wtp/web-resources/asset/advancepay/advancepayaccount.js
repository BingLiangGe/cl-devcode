define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require("clui"),
		DataSet = require("./advancepayaccount-ds");
	
	var Utils = require("common").utils;
	var menuId = Utils.request('menuId');
	
	var Cache = require("bizcommon").bizcache;
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var user = Utils.getUser();
	  
	var branchCode = user.branchCode,
		innerCode = user.innerCode,
		settlementCenter = user.settlementCenter;
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	var actionBocode = "";
	if(accountTypeDefaultValue == 0){
		actionBocode = "ap_js_advanceaccount_add";
	}else if(accountTypeDefaultValue == 1){
		actionBocode = "ap_advanceaccount_add";
	}
	
	
	//获取数据集
	var dsMainList = DataSet.dsMainList,
		  dsAddList = DataSet.dsAddList,
		  dsCriteria = DataSet.dsCriteria,
		  branchDsNoDisabled = DataSet.branchDsNoDisabled,
		  operatorbranchDs = DataSet.operatorbranchDs;
	var accountTypeDs = DataSet.accountType;
	var singleTypeBranchList = [];
	// 定义
	var submitUrl = "/cl-restapi/advanceaccount/add.do",
		  updateUrl = "/cl-restapi/advanceaccount/update.do";
	dsAddList.submitUrl(submitUrl);
	dsMainList.submitUrl(updateUrl);
	dsMainList.queryUrl('/cl-restapi/advanceaccount/query.do');
	
	var isSettlementCenter = user.isSettlementCenter;
	//非中心收款人不可新增
	if(isSettlementCenter == 0){
		dsCriteria.readOnly(true);
		$("#btnAdd").attr('disabled',true);
		$("#btnSearch").attr('disabled',true);
		$("#btnCancle").attr('disabled',true);
	}
	
	//初始化
	function initialize() {
		// 这是字段多选
		var fldObj = dsAddList.getField('branchCode');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		Cache.queryData("pub_branch").done(function(data){
       		if(data){
       			//添加网点
       			branchDsNoDisabled.dataList(data);
       			branchDsNoDisabled.fixedFilter('like([innerCode], "' + innerCode + '%") || [isSettlementCenter]==1');
       			branchDsNoDisabled.filtered(true);
       			query();
           	}
       	});
		
	}
	initialize();
	initBranch();
	
	// 1. 查询结果列表
	var singleTypeBranchList=[];
	
	
	// 加载开通预付款网点数据
	function initBranch(){
		var reqData =  {'accountType':accountTypeDefaultValue};
		Utils.ajax({
			url : "/cl-restapi/advanceaccount/getadvanceaccountbranch.do",
			async : false,
			data: reqData,
			successHandler : function(result) {
				if (result && result.main) {
					var data =  result.main;
					operatorbranchDs.dataList(data);
				}
			},
		});
	}
	
	var _mainSetNUll = true;//第一次加载不展示列表数据
	//刷新查询
	function query() {
		if (dsCriteria.confirm()) {
			dsCriteria.setFieldValue("accountType",accountTypeDefaultValue);
			var doneEvent = dsMainList.query(dsCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
					var oldSerData = branchDsNoDisabled.dataList();
					
					var newAddData=new Array();//添加账号的网点
					var countAdd = 0;
					var flag = false;
					singleTypeBranchList =[];
					//下拉只能有已添加的网点
					for(var j = 0;j<oldSerData.length;j++){
						
						//排除本网点
						if(oldSerData[j].branchCode == branchCode){
							continue;
						}
						
						for(var i =0;i<result.main.length;i++){
							if(oldSerData[j].branchCode == result.main[i].branchCode){
								flag = true;
							}
						}
						if(!flag){
							newAddData[countAdd] = oldSerData[j];
							countAdd ++;
						} 
						flag = false;
					}
					branchDsNoDisabled.dataList(newAddData);//添加下拉网点
					branchDsNoDisabled.filtered(true);
					//界面操作列设置
					dynamicState();
					console.log('查询成功');
					if(_mainSetNUll == true){
						dsMainList.dataList(null);
						_mainSetNUll = false;
					}
					}
				})
			} 
		  }
		};
		//动态设置停用启用
		function dynamicState(){
			var temp = null;
			$('tr.pro-shut,tr.pro-unstart,tr.pro-closesys,tr.pro-alert').each(function(i){
				temp = $(this).find('div.jl-tbl-cell-div.jslet4-8').html();
				if(temp =='停用'){
					$(this).find('a#dystate').html("启用");
				}else if(temp =='启用'){
					$(this).find('a#dystate').html("停用");
				}
			});
		}
		
	/**
	 * 事件组
	 */
	
	function checkAccountExist(branchCode,accountType){
		var exist = false;
		dsMainList.iterate(function(){
			if(this.getFieldValue('branchCode')==branchCode && this.getFieldValue('accountType') == accountType){
				exist = true;
			}
		});
		return exist;
	}
	
	var events = {
			saveData:function(){
				dsAddList.setFieldValue('center',branchCode);//中心网点为本网点
				 var _branchCode = dsAddList.dataList()[0].branchCode
				 var _alertBalance = dsAddList.dataList()[0].alertBalance;
				 var _closeSysAmount = dsAddList.dataList()[0].closeSysAmount;
				 var _accountType = dsAddList.dataList()[0].accountType;
				 
				if(typeof(_branchCode) == "undefined" || _branchCode =='' ){
					Clui.alert("网点名称不能为空",null,'warning');
					return;
				}
				if(_alertBalance !=0 && !_alertBalance ){
					Clui.alert("警戒金额不能为空",null,'warning');
					return;
				}
				if(_closeSysAmount !=0 && !_closeSysAmount){
					Clui.alert("关闭系统金额不能为空",null,'warning');
					return;
				}
				if(!_accountType){
					dsAddList.setFieldValue('accountType',accountTypeDefaultValue);
					_accountType = accountTypeDefaultValue;
				}
				
				if(checkAccountExist(_branchCode,_accountType)){
					Clui.alert('账号重复，请重新输入');
					return ;
				}
				
				var doneEvent = dsAddList.submit();
				if(doneEvent){
					doneEvent.done(function(result) {
						if (result.extraInfo.saveOk==true) {
							Clui.alert(result.extraInfo.sendInfo);
							initialize();
							advanceAccountAddDialogs.close();
							query();
						}else{
							Clui.alert(result.extraInfo.sendInfo,null,'warning');
						}
					});
				}
			},
			updateData:function(){
				var doneEvent = dsMainList.submit();
				if(doneEvent){
					doneEvent.done(function(result) {
						if(!result){
							return;
						}
						if (result.extraInfo.saveOk==true) {
							Clui.alert(result.extraInfo.sendInfo);
							initialize();
							advanceAccountUpdateDialogs.close();
							query(); 
						}else{
							Clui.alert(result.extraInfo.sendInfo,null,'warning');
						}
					});
				}
			},
			saveCancelData:function(){
				advanceAccountAddDialogs.close();
			},
			searchData:function(){
						$('#advancepayaccount').showLoading();
						dsCriteria.setFieldValue("accountType",accountTypeDefaultValue);
						var doneEvent = dsMainList.query(dsCriteria.getRecord());
						if(doneEvent){
							doneEvent.done(function(data){
								$('#advancepayaccount').hideLoading();
								dsMainList.dataList(data.main);
								dynamicState(); 
								}).fail(function(data){
								$('#advancepayaccount').hideLoading();
							});
						}
			},
			addData:function(){
				window.setTimeout(function(){DataSet.showPage(1);}, 1);
			},
			cleanData:function(){
				dsCriteria.dataList(null);
			},
			updateCancelData:function(){
				advanceAccountUpdateDialogs.close();
			}
	}
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.searchData, actionCode: 'save'},
	            	{selector: '#btnCancle', evt:'click', func:events.cleanData, actionCode: 'save'},
	            	{selector: '#btnAdd', evt:'click', func:events.addData, actionCode: 'save'},
	            	{selector: '#btnSave', evt:'click', func:events.saveData, actionCode: 'save'},
	            	{selector: '#btnSaveCancel', evt:'click', func:events.saveCancelData, actionCode: 'save'},
	            	{selector: '#btnUpdate', evt:'click', func:events.updateData, actionCode: 'save'},
	            	{selector: '#btnUpdateCancel', evt:'click', func:events.updateCancelData, actionCode: 'save'}
	            ];
	
	BizCommonUtils.createAction(actionBocode, actions);
	
	
	//动态弹窗
	DataSet.showPage = function(action,delet){
		 //获取操作网点
		if(action == 1){
			dsAddList.dataList(null);
			dsAddList.setFieldValue('startTime',new Date());
			advanceAccountAddDialogs.show();
		}else if(action == 2){
			advanceAccountUpdateDialogs.show();
		}else if(action == 3){
			var accountState = dsMainList.getFieldValue('accountState');
			var showState= '启用';
			if(accountState == 0){
				accountState = "1";
				showState = '停用';
			}else{
				accountState = "0";
				showState = '启用';
			}
			Clui.confirm('您确认停用吗?',function(){
				var center = dsMainList.getFieldValue('center');
				var accountId = dsMainList.getFieldValue('accountId');
				var branchCode = dsMainList.getFieldValue('branchCode'); 
				var reqData =  {'center':center,'accountId':accountId,'branchCode':branchCode,'accountState':accountState,'accountType':accountTypeDefaultValue};
				Utils.ajax({
					url : "/cl-restapi/advanceaccount/shutAccountState.do", 
					async : false,
					data: reqData,
					successHandler : function(data) { 
						if (data) {
							if(data.result == 'success'){
							Clui.alert('保存成功！');
							delet.innerHTML = showState;
							dsCriteria.setFieldValue("accountType",accountTypeDefaultValue);
							dsMainList.query(dsCriteria.getRecord());
							}
						}else{
							console.log("保存失败！");
						} 
					},
				});
			});
		}
	};
	
	//新增弹出窗口
	var advanceAccountAddDialogs = Clui.createDialog({
		title : '账户新增',
		contentId : 'advanceAccountAdd',
		width: 380,
        height: 280,
        buttons:[]
	});
	//修改弹出窗口
	var advanceAccountUpdateDialogs = Clui.createDialog({
		title : '账户修改',
		contentId : 'advanceAccountUpdate',
		width: 380,
        height: 330,
        buttons:[]
	});
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){DataSet.showPage(2);}, 1);
				}
				var delet = document.createElement("a");
				delet.innerHTML = '停用';
				delet.href = 'javascript:void(0);';
				delet.id = 'dystate';
				delet.onclick=function(){
					window.setTimeout(function(){
	            		DataSet.showPage(3,delet);}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(delet);
			}
		};
	
	 //根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var state = dataset.getFieldValue('accountState'),
			_currentBalance = dataset.getFieldValue('currentBalance'),
			_closeSysAmount = dataset.getFieldValue('closeSysAmount'),
			_alertBalance = dataset.getFieldValue('alertBalance');
		var jqTr = $(otr);
		 if(state == 0){
				jqTr.addClass("pro-shut");
				jqTr.removeClass("pro-unstart");
				jqTr.removeClass("pro-closesys");
				jqTr.removeClass("pro-alert");
			}else if(_currentBalance < _closeSysAmount){
				jqTr.addClass("pro-closesys");
				jqTr.removeClass("pro-shut");
				jqTr.removeClass("pro-unstart");
				jqTr.removeClass("pro-alert");
			}else if(_currentBalance < _alertBalance){
				jqTr.addClass("pro-alert");
				jqTr.removeClass("pro-shut");
				jqTr.removeClass("pro-unstart");
				jqTr.removeClass("pro-closesys");
			}else if(state == 1 ){
				jqTr.addClass("pro-unstart");
				jqTr.removeClass("pro-shut");
				jqTr.removeClass("pro-closesys");
				jqTr.removeClass("pro-alert");
		}
    }
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsMainList",onFillRow: doDisposeState,onlySpecifiedCol: true, rowHeight:28,
    		columns: [
    		          { field: "accountId" },{ field: "center" },{ field: "branchCode" },
    		          { field: "currentBalance" },  
    		          { field: "alertBalance" },{ field: "closeSysAmount" }, { field: "startTime" }, 
    		          { field: "accountState" }, { field: "remark" },
    		          {cellRender: commandCellRender,width:80,label:'操作'}
    		]
    };
    
 
    
    // 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	Utils.autoPageSize(140);
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone(menuId));
	
	
});