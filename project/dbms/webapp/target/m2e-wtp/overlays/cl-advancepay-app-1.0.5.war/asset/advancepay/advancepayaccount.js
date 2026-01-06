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
	
	var advancepayTypeNum = 1;//货款预付款
	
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
		dsCriteria.setFieldValue("advancepayType",advancepayTypeNum);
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
//	             {branchcode: '0755',zhtype:0},
//	             {branchcode: '0755',zhtype:1},
//				 {branchcode: '075502',zhtype:1}
	
	// 2. 对于某一个网点，如075503，如果不存在于查询结果列表，就一定出现在新增下拉框中，且对应类型两种。
	//	      对于某一个网点， 如0755 存在于列表，则此网点存在于查询下拉框。然后先记下这网点，如0755和其类型0，后面若再出现相同网点，如0755，则此网点下两种类型都已出现，这个网点就不出现于新增下拉框。
	//    对于某一个网点，如075502存在于列表，则此网点存在于查询下拉框，然后记下此网点先075502和其类型1，若直到查询结果列表循环完未再出现相同网点，则出现于新增下拉框，但类型只有另一种0。
	
	
	// 加载开通预付款网点数据
	function initBranch(){
		var reqData =  {'advancepayType':1};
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
			var doneEvent = dsMainList.query(dsCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
					var oldSerData = operatorbranchDs.dataList();
					var newSerData=new Array();
					var newAddData=new Array();//添加账号的网点
					var count = 0;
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
								newSerData[count] = oldSerData[j];
								count++;
								
								//如果同一个网点在结果列表中出现两次，不用加入下拉框
								var tempBranchCode = oldSerData[j].branchCode;
								var n = 0;
								for(var k =0; k<result.main.length; k++){
									if(tempBranchCode == result.main[k].branchCode){
										n++;
									}
								}
								if(n == 2){
									flag = true;
								}else{
									//记下还有一个类型可选的网点，记下其网点和已选类型，用于下次过滤
									var object = {};
									object.branchCode = tempBranchCode;
									object.accountType = result.main[i].accountType;
									singleTypeBranchList.push(object);
									flag = false; 
								}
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
				temp = $(this).find('div.jl-tbl-cell-div.jslet4-7').html();
				if(temp =='停用'){
					$(this).find('a#dystate').html("启用");
				}else if(temp =='启用'){
					$(this).find('a#dystate').html("停用");
				}
			});
		}
		
		//在字段改变事件里，根据所选网点编码，查其对应的账户类型，将其置为不可选。
//		dsAddList.onFieldChange(function(fieldName, fieldValue) {
//			if(fieldName == 'branchCode'){
//				singleTypeBranchList.forEach(function(item){
//				    if(fieldValue == item.branchCode){
//			    		accountTypeDs.fixedFilter('[code]!="' + item.accountType + '"');
//			    		accountTypeDs.filtered(true);
//				    	jslet('#accountTypeDiv').renderAll();//刷新表格 
//				    }
//				})
//			}
//		});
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
				 var accountType = dsAddList.dataList()[0].accountType;
				 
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
				var _advancepayType = dsAddList.dataList()[0].advancepayType;
				if(_advancepayType != advancepayTypeNum){
					dsAddList.setFieldValue('advancepayType',advancepayTypeNum);
				}
				
				if(checkAccountExist(_branchCode,accountType)){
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
						dsCriteria.setFieldValue("advancepayType",advancepayTypeNum);
						dsMainList.query(dsCriteria.getRecord()).done(function(data){
							$('#advancepayaccount').hideLoading();
							dsMainList.dataList(data.main);
							dynamicState();
							}).fail(function(data){
							$('#advancepayaccount').hideLoading();
						});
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
	
	BizCommonUtils.createAction('ap_advanceaccount_add', actions);
	
	
	//动态弹窗
	DataSet.showPage = function(action,delet){
		 //获取操作网点
		if(action == 1){
			dsAddList.dataList(null);
			dsAddList.setFieldValue('startTime',new Date());
			advanceAccountAddDialogs.show();
		}else if(action == 2){
			//先去除不可修改限制
			dsMainList.getField("accountType").readOnly(false);
			//如果该网点存于singleTypeBranchList，即该网点下暂只有一种账户类型，则该网点的账户类型可修改
			var branchCode = dsMainList.getFieldValue('branchCode');
			var changeFlag = false;
			singleTypeBranchList.forEach(function(item){
			    if(branchCode == item.branchCode){
			    	changeFlag = true;
			    }
			});
			if(!changeFlag){
				dsMainList.getField("accountType").readOnly(true);
			}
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
				var advancepayType = dsMainList.setFieldValue('advancepayType',advancepayTypeNum);
				var reqData =  {'center':center,'accountId':accountId,'branchCode':branchCode,'accountState':accountState,'advancepayType':advancepayType};
				Utils.ajax({
					url : "/cl-restapi/advanceaccount/shutAccountState.do",
					async : false,
					data: reqData,
					successHandler : function(data) {
						if (data) {
							if(data.result == 'success'){
							Clui.alert('保存成功！');
							delet.innerHTML = showState;
							dsCriteria.setFieldValue("advancepayType",advancepayTypeNum);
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
    		          { field: "accountName" },{ field: "accountType" },{ field: "currentBalance" }, 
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