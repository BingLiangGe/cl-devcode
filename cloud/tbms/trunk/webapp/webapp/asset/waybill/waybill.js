/**
 * Title: wayBill
 * Author: Lance.Lin
 * Date: 2015-01-30
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./waybill-ds'),
		DetailView = require('./waybilldetail'),
        Cache = require("bizcommon").bizcache;//引入缓存包;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	var tenantId = user.tenantId;
	
	var welwaybill =  Utils.request("welwaybill");//欢迎页运单数
	var isWelNotsign = Utils.request("isWelNotSign");//欢迎页待接收
		
	var ENI = require('common').ENI;
	
	// 取得各个数据集
	var dsWayBill = DataSet.dsWayBill,
		dsBranch = DataSet.dsBranch,
		dsSenderBranch = DataSet.dsSenderBranch,
		dsDestination = DataSet.dsDestination,
		dsCustomer = DataSet.dsCustomer,
		dsCriteria  = DataSet.dsCriteria,
		dsExportTemplate = DataSet.dsExportTemplate,
 		dsTemplateName = DataSet.dsTemplateName,
 		dsModelFile = DataSet.dsModelFile,
 		dsFidCheckBox = DataSet.dsFidCheckBox,
 		dsBranch = DataSet.dsBranch;
	
	// 运单信息数据集
	dsWayBill.queryUrl('/cl-restapi/waybill/query.do');
	dsWayBill.recordClass('com.chenlai.cloud.tms.waybill.WayBill');
	
	dsTemplateName.queryUrl('/cl-restapi/export/templatename/byauth/find.do');
	dsFidCheckBox.recordClass('com.chenlai.cloud.paas.export.ExportTemplate');
	dsFidCheckBox.submitUrl('/cl-restapi/export/exportTemplate/add.do');
	
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	var _innerCode = user.innerCode;
	
	//寄件网点数据集
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsSenderBranch.dataList(data);
			//DataSet.dsSenderBranch.fixedFilter('like([innerCode], "' + _innerCode + '%")');
    		//DataSet.dsSenderBranch.filtered(true);
			//查询条件，寄件网点默认是用户所在网点
			DataSet.dsCriteria.setFieldValue('senderBranch', branchCode);
			
			DataSet.dsBranch.dataList(data);//当前位置网点/目的网点数据集
		}
	});
	
	//目的地数据集
	Cache.queryData('pub_destination').done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
		}
	});
	
	//寄件客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
		}
	})

	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('createTime', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('createTime', eta, 1);
	
	// 获取参
	var waybillbocode = Utils.request("waybill");
	var detailbocode = Utils.request("waybillgoods");
	var feebocode = Utils.request("fee");
	var waybillfeebocode = Utils.request("waybillfee");
	
	DataSet.showPage = function(action){
		//获取参数
		var wayBillNo = DataSet.dsWayBill.getFieldValue('wayBillNo');
		var state = DataSet.dsWayBill.getFieldValue('state');
		var senderBranch = DataSet.dsWayBill.getFieldValue('senderBranch');
		// 录单网点
		var createBranch = DataSet.dsWayBill.getFieldValue('createBranch');
		
		// 当前所在位置
		var currentPosition = DataSet.dsWayBill.getFieldValue('branchCode');
//		var auditState = DataSet.dsWayBill.getFieldValue('auditState');
		if(action == 1){
			DetailView.showPage(wayBillNo, action);
		}else{
			checkState(wayBillNo).done(function(){
				// 当前登录人网点
				var currentBranchCode = user.branchCode;
				if(currentPosition == senderBranch || currentPosition == currentBranchCode 
						|| currentBranchCode == createBranch
						|| checkSettlementCenter(senderBranch)) {
					DetailView.showPage(wayBillNo, 2, function(result){
						if(result) {
							dsWayBill.query(dsCriteria.getRecord());
						}
					});
				} else {
					Clui.alert("运单寄件网点与操作网点不一致，不允许修改!");
				}
				
			}).fail(function(msg, type){
				Clui.alert(msg, null, 'warning');
			});
		}
	};
	
	// 提交表单前验证
	function checkState(wayBillNo) {
		return $.Deferred(function(dfd){
			var reqData =  {'tenantId':tenantId, "wayBillNo":wayBillNo};
			Utils.ajax({
				url : "/cl-restapi/waybill/verifystate.do", 
				async : false,
				data: reqData,
				successHandler : function(data) {
					if (data) {//已登记的给出提示
						if(data.isRegister&&!data.isSigned){
							dfd.reject("代收货款已经登记的运单不能修改!");
						}else if(!data.isRegister&&data.isSigned){
							dfd.reject("已经被签收的运单不能修改!");
						}else if(data.isRegister&&data.isSigned){
							dfd.reject("已经被签收且代收货款已登记的运单不能再修改！");
						}
					}
				},
			});
			dfd.resolve();
		})}
	
	// 判断当前登录用户是否是寄件网点的上级财务中心
	function checkSettlementCenter(branchcode) {
		// 当前登录用户是否属于财务中心
		var isSettlementCenter = user.isSettlementCenter;
		if(isSettlementCenter == 0){
			return false;
		}
		
		// 当前网点的内部编码
		var innerCode = user.innerCode;
		
		// 寄件网点或者操作网点的内部编码
		var branchInnerCode = '';
		var arrays = DataSet.dsBranch.dataList();
		for(var index in arrays) {
			if(arrays[index].branchCode == branchcode) {
				branchInnerCode = arrays[index].innerCode;
				break;
			}
		}
		
		// 判断当前登录用户是否是寄件网点的上级财务中心
		if(branchInnerCode.indexOf(innerCode) == 0) {
			return true;
		}
		
		return false;
	}
	
	//欢迎页跳转显示当天录单数
	function getWayBillCount(){
		var _branceCode  = user.branchCode;
		//录单数
		if(welwaybill == 'true'){
			dsCriteria.dataList(null);
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', etd, 0);
			dsCriteria.setFieldValue('createTime', eta, 1);
			dsCriteria.setFieldValue('senderBranch', _branceCode);
			dsWayBill.query(dsCriteria.getRecord()).done(function(data){
				dsCriteria.dataList(null);
				dsCriteria.setFieldValue('createTime', etd, 0);
				dsCriteria.setFieldValue('createTime', eta, 1);
			});
			
		}
		//待签收
		if(isWelNotsign == 'true'){
			dsCriteria.dataList(null);
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setMonth(etm.getMonth()-1);
			
			dsCriteria.setFieldValue('createTime', etm, 0);
			dsCriteria.setFieldValue('createTime', eta, 1);
			dsCriteria.setFieldValue('receiverBranch', _branceCode);
			dsWayBill.query(dsCriteria.getRecord()).done(function(data){
					dsWayBill.fixedFilter('([state]!="' + 50 + '")');		
					dsWayBill.filtered(true);
					dsCriteria.dataList(null);
					dsCriteria.setFieldValue('createTime', etd, 0);
					dsCriteria.setFieldValue('createTime', eta, 1);
			});
			
		}
	}
	getWayBillCount();
	/**
	 * 事件组
	 */
	var events = {
		//运单查询
		queryWayBill : function() {
			if(dsCriteria.getFieldValue('wayBillNo') != null){
				$('body').showLoading();
				dsWayBill.query(dsCriteria.getRecord()).done(function(data) {
					dsWayBill.dataList(data.main);
					$('body').hideLoading();
				}).fail(function(data){
					$('body').hideLoading();
				});
			}else if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					$('body').showLoading();
					var doneEvent = dsWayBill.query(dsCriteria.getRecord());
					if(doneEvent){
						doneEvent.done(function(data){
							$('body').hideLoading();
							dsWayBill.dataList(data.main);
						}).fail(function(data){
							$('body').hideLoading();
						});
					}else{
						$('body').hideLoading();
					}
				}
			}
		},
		
		//运单信息导出
		exports: function(){
			//1. 打开模板选择窗口
			var data = dsWayBill.dataList();
			if(data != null){
				openExportTemplateWin();
			}else{
				Clui.alert("没有需要导出的数据。");
			}
			/*TODO.以下是数据导出逻辑，先不能删除
		    	var fileName = '运单信息.xlsx', data = dsWayBill.exportCsv(true, true);
			 *Utils.exportsGbkCSV(data, fileName);*/
		},
		
		//查询条件清空
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);
			DataSet.dsCriteria.setFieldValue('senderBranch', branchCode);
		},
		//弹出用户命名导出模板的窗口
		saveTemplate : function(){
			templateNamingDialog.show();
		},
		//提交保存导出模板
		saveConfirm : function(){
			//保存导出模板，并且带上用户命名的模板名称参数
			var templateNameId = $('#templateNameId').val();
			var bool = dsTemplateName.findByField('templateName', templateNameId);
			if(bool) {
				Clui.confirm('该模板已存在，确认修改吗？',function(){
					var doneEvent = dsFidCheckBox.submitSelected("/cl-restapi/export/exportTemplate/add.do",null,{'templateName':templateNameId,'boCode': 'wb_waybill'});
					//保存完成后，需要定位到刚才所定义的模板
					if (doneEvent) {   
						doneEvent.done(function(result) {
							if(!result) { 
						        return;
						    }
							templateNamingDialog.close();
							//var params = {"boCode":"wb_waybill"};
							var queryDone = dsTemplateName.query({'boCode':'wb_waybill'});
							if (queryDone) {
								queryDone.done(function(result) {                           
									if (result && result.main) {
										console.log(result);
										console.log('查询成功');
										dsModelFile.setFieldValue('templateName', templateNameId);
									}
								});
							};
						})
					}
				},function(){
					templateNamingDialog.close();
					var queryDone = dsTemplateName.query({'boCode':'wb_waybill'});
					dsFidCheckBox.selectAll(false);
				});
			}else{
				var doneEvent = dsFidCheckBox.submitSelected("/cl-restapi/export/exportTemplate/add.do",null,{'templateName':templateNameId,'boCode': 'wb_waybill'});
				//保存完成后，需要定位到刚才所定义的模板
				if (doneEvent) {   
					doneEvent.done(function(result) {
						if(!result) { 
					        return;
					    }
						templateNamingDialog.close();
						var queryDone = dsTemplateName.query({'boCode':'wb_waybill'});
						if (queryDone) {
							queryDone.done(function(result) {                           
								if (result && result.main) {
									console.log(result);
									console.log('查询成功');
									dsModelFile.setFieldValue('templateName', templateNameId);
								}
							});
						};
					})
				}
			}
			
		},
		//导出数据
		exportWaybill : function(){
			//将waybill数据导出来
			
			var wayBillData = dsWayBill.dataList();
			var colums = dsFidCheckBox.selectedRecords();
			var fldCode, column, displayOrder;
			var fields = new Array();
			for(var j = 0;j<colums.length ; j++){
				fields[j] = colums[j].fieldCode;
			}
			var cloneDsWayBill = dsWayBill.clone("cloneDsWayBill", fields);
			for(var i = 0 ; i < colums.length ; i++) {
				column = colums[i];
				fldCode = column.fieldCode;
				displayOrder = column.tabindex;
				cloneDsWayBill.getField(fldCode).displayOrder(displayOrder);
			}
			
			cloneDsWayBill.dataList(wayBillData);
			var fileName = '运单信息.xlsx' ,data = cloneDsWayBill.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	}

	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryWayBill, actionCode: 'query'},
		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnSaveTemplate', evt:'click', func:events.saveTemplate, actionCode: 'query'},
		{selector: '#btnSaveConfirm', evt:'click', func:events.saveConfirm, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.exportWaybill, actionCode: 'query'}
	];
	BizCommonUtils.createAction('wb_waybill', actions);
	
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '详细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){DataSet.showPage(1);}, 1);
				}
				var update = document.createElement("a");
				update.innerHTML = '修改';
				update.href = 'javascript:void(0);';
				update.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage();}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(update);
			}
		};
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsWayBill",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
    		          { field: "wayBillNo" },{ field: "orderNo" },{ field: "senderBranch" },{ field: "senderCustomer" }, 
    		          { field: "senderTel" },{ field: "createTime" }, { field: "receiverDestination" }, 
    		          { field: "receiverBranch" }, { field: "branchCode" }, { field: "state" }, { field: "receiverCustomer" }, 
    		          { field: "receiver" },{ field: "receiverTel" },{ field: "auditState" },{ field: "totalQuantity"},{ field: "totalFreight" },
    		          { field: "totalInsurance"},{ field: "otherFee" }, { field: "remark" }, { field: "prepaidAmount" },{ field: "prepaidPayMethod" },{ field: "collectAmount" },
    		          { field: "backpaidAmount" },{ field: "totalAmount" },{ field: "transportTypeId" },{ field: "shippingMethodId" },{ field: "pickupMethodId" },
    		          { field: "goodsPayment" },{ field: "pickupUserId" },{ field: "releaseCondition" },{ field: "backBillNo" },{ field: "backBillRemark" },
    		          { field: "paymentState"}]
    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "createTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('createTime',0).getTime();
        	   eta = dsCriteria.getFieldValue('createTime',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('下单时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
    
    //适应全屏
	Utils.autoPageSize(170);
    
	window.setTimeout(function(){
		// 展示jslet控件效果
		jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});

	}, 50);
	
	
	dsCriteria.focusEditControl('wayBillNo');
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	//================================================导出模板业务逻辑Start
	//创建导出模板控制窗口
	var dialogExportTemplate = Clui.createDialog({
		title: '导出模板',
		contentId: 'exportTemplateWindow',
		width: 450,
        height: 330,
        buttons:[]
	});
	
	//点击导出，弹出导出模板控制窗口
	function openExportTemplateWin(){
		dialogExportTemplate.show();
		dsTemplateName.query({'boCode':'wb_waybill'}).done(function(result){
			
			console.log(result);
		})
	};
	
	//保存导出模板时，输入模板名称的dialog
	var templateNamingDialog = Clui.createDialog({
		title : '模板名称',
		contentId : 'templateNamingWindow',
		width : 350,
		height : 150,
		buttons:[]
	});
	
	//选择导出模板名称，显示勾选该模板具有哪些字段的js业务逻辑
	dsModelFile.onFieldChange(function(fieldName,fieldValue){
		dsFidCheckBox.selectAll(false);
		if(dsTemplateName.find('[templateName] == "'+fieldValue+'"')) {
			var fldCodes = dsTemplateName.getFieldValue('fieldCodes');
			var arrFields = fldCodes.split(',');
			$.each(arrFields,function(key, value){
				if(dsFidCheckBox.findByField('fieldCode', value)){
					dsFidCheckBox.select(true);
				}
			})
		}
	});
	//================================================导出模板业务逻辑end
});
