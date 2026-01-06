define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./materialrelease-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');
	
	//获取数据集
	var dsMaterialRelease = DataSet.dsMaterialRelease,
	dsMaterial = DataSet.dsMaterial;
	
	var dsCriteria  = DataSet.dsCriteria,
	materialApplicationDs = DataSet.materialApplicationDs;
	
	var queryMaterialApplicationUrl = "/cl-restapi/materialrelease/queryMaterialApplication.do";
	materialApplicationDs.queryUrl(queryMaterialApplicationUrl);
	// 定义
	var submitUrl = "/cl-restapi/materialrelease/savematerialrelease.do",
		  getUrl ='/cl-restapi/materialrelease/getReleaseNo.do';
	dsMaterialRelease.submitUrl('/cl-restapi/materialrelease/savematerialrelease.do');
	
	//生成编号
	//getReleaseNo();
	
	var perpack = 0;//每包数量
	var price  = 0;//单价
	var quantity = 0;//实际数量
	
	function defaultTime(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsMaterialRelease.setFieldValue('releaseDate',etd);
		dsCriteria.setFieldValue('applyTime', etd, 0);
		
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('applyTime', eta, 1);
	}
	defaultTime();
	
	var isSettlementCenter = sessionStorage.getItem("isSettlementCenter");
	//非中心收款人不可新增
	if(isSettlementCenter == 0){
		dsMaterialRelease.readOnly(true);
		$("#btnSave").attr('disabled',true);
		$("#btnCancel").attr('disabled',true);
	}
	
	
	//计算实际数量和应收款
	dsMaterialRelease.onFieldChange(function(fieldName, fieldValue){
		if(fieldName=="materialId"  && fieldValue !=null){
			for(var key in dsMaterial.dataList()){
				if(dsMaterial.dataList()[key].materialId == fieldValue){
					perpack = dsMaterial.dataList()[key].perPackNum;
					price = dsMaterial.dataList()[key].sellPrice;
				}
			}
		}
		if(fieldName=="packs"  && fieldValue !=null ){
			var count = parseInt(fieldValue);
			quantity = count*perpack;
			dsMaterialRelease.setFieldValue('quantity',quantity);
			dsMaterialRelease.setFieldValue('needReceive',count*perpack*price);
		}
		if(fieldName == 'startNo' && fieldValue != null){
			var startChar = fieldValue.match(/^\D+/);	//形如 W110，这里获得 W
			var startNo = fieldValue.match(/\d+$/);	//这里获得 110
			var curQuantity = dsMaterialRelease.getFieldValue('quantity');
			if(startNo && curQuantity){
				var endNo = parseInt(startNo) + parseInt(curQuantity) - 1;
				dsMaterialRelease.setFieldValue('endNo', startChar+endNo);
			}else{
				dsMaterialRelease.setFieldValue('endNo', "");
			}
		}
	});
	
	//计算实际数量和应收款
	materialApplicationDs.onFieldChange(function(fieldName, fieldValue){
		if(fieldName == 'startNo' && fieldValue != null){
			var startChar = fieldValue.match(/^\D+/);	//形如 W110，这里获得 W
			var startNo = fieldValue.match(/\d+$/);	//这里获得 110
			var curQuantity = materialApplicationDs.getFieldValue('applyQuantity');
			if(startNo && curQuantity){
				var endNo = parseInt(startNo) + parseInt(curQuantity) - 1;
				materialApplicationDs.setFieldValue('endNo', startChar+endNo);
			}else{
				materialApplicationDs.setFieldValue('endNo', "");
			}
		}
	});
	
	/**
	 * 事件组
	 */
	
	var events = {
			saveData:function(){
				var dsList = materialApplicationDs.selectedRecords();
				if(dsList == null || dsList.length == 0){
					Clui.alert("请勾选要发放的记录！",null,"warning");
					return;
				}
				dsMaterialRelease.dataList(null);
				materialApplicationDs.iterate(function(){
					if(materialApplicationDs.selected() != 1){
						return;
					}
					var startNo = materialApplicationDs.getFieldValue("startNo");
					var endNo  = materialApplicationDs.getFieldValue("endNo");
				if(!validateNo(startNo,endNo)){
					Clui.alert("起始单号不能大于终止单号！",null,"warning");
					return;
				}
				//给发放数据集赋值
				if(dsMaterialRelease.dataList() !=null && dsMaterialRelease.dataList().length>0){
					dsMaterialRelease.appendRecord();
				}
				
				dsMaterialRelease.setFieldValue("releaseDate",new Date());
				dsMaterialRelease.setFieldValue("materialId",materialApplicationDs.getFieldValue("materialId"));
				dsMaterialRelease.setFieldValue("useofBranch",materialApplicationDs.getFieldValue("applyBranch"));
				dsMaterialRelease.setFieldValue("packs",materialApplicationDs.getFieldValue("applyPacks"));
				dsMaterialRelease.setFieldValue("quantity",materialApplicationDs.getFieldValue("applyQuantity"));
				dsMaterialRelease.setFieldValue("checkExisting",materialApplicationDs.getFieldValue("checkExisting"));
				dsMaterialRelease.setFieldValue("applicationNo",materialApplicationDs.getFieldValue("applicationNo"));
				dsMaterialRelease.setFieldValue("remark",materialApplicationDs.getFieldValue("releaseRemark"));
				if(startNo != null && endNo != null){
					dsMaterialRelease.setFieldValue("startNo",String(startNo));
					dsMaterialRelease.setFieldValue("endNo",String(endNo));
				}
				
				
				
			  });
				//提交数据
				var doneEvent =dsMaterialRelease.submit();
				if(doneEvent){
					doneEvent.done(function(result) {
						if(!result){
							return;
						}
						var reInfo = result.extraInfo.sendInfo.split("_");
						if (result.extraInfo.saveOk==true) {
							//Clui.alert(reInfo[1]);
							dsMaterialRelease.dataList(null);
							defaultTime();
							$("font").text(reInfo[1]);
							successDialog.show();
						}else{
							if(reInfo[0]=="repeat"){
								Clui.alert(reInfo[1], null, 'warning');
								if(reInfo[2]){
									dsMaterialRelease.setFieldValue('startNo',reInfo[2]);
								}
							}else{
								Clui.alert(reInfo[1],null,'warning');
							}
							
						}
					});
				}
				
			},
			searchData:function(){
				queryData();
			},
			cleanData:function(){
				dsMaterialRelease.dataList(null);
				defaultTime();
			}
	}
	
	$("#btnSuccessConfirm").click(function(){
		successDialog.close();
		queryData();
	});
	
	//查询方法
	function queryData(){
		dsCriteria.setFieldValue("releaseState",0);
		if(dsCriteria.getFieldValue('applyNo') != null){
			$('body').showLoading();
			materialApplicationDs.query(dsCriteria.getRecord()).done(function(data) {
				materialApplicationDs.dataList(data.main);
				$('body').hideLoading();
			}).fail(function(data){
				$('body').hideLoading();
			});
		}else if(dsCriteria.confirm()) {
			etd = dsCriteria.getFieldValue('applyTime',0).getTime();
			eta = dsCriteria.getFieldValue('applyTime',1).getTime();
			if((eta - etd)/(1000*60*60*24) > 31){
				Clui.show('下单时间查询跨度不能超过一个月！');
				return false;
			}else{
				$('body').showLoading();
				materialApplicationDs.query(dsCriteria.getRecord()).done(function(data){
					$('body').hideLoading();
					materialApplicationDs.dataList(data.main);
					}).fail(function(data){
					$('body').hideLoading();
				});
			}
		}
	}
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.searchData, actionCode: 'save'},
	            	{selector: '#btnCancle', evt:'click', func:events.cleanData, actionCode: 'save'},
	            	{selector: '#btnRelease', evt:'click', func:events.saveData, actionCode: 'save'}
	            ];
	
	BizCommonUtils.createAction('mat_materialrelease', actions);
	
	// 申购成功的弹出框
	var successDialog = Clui.createDialog({
		title : '',
		contentId : 'successDialog',
		width : 350,
		height : 220,
		buttons: []
	});
	
	//获取发放编号
	function getReleaseNo(){
		$.post(getUrl, function(data){
			if(data){
				dsMaterialRelease.setFieldValue('releaseNo',data);
			}else{
				dsMaterialRelease.setFieldValue('releaseNo','未生成');
			}
		});
	}
	
	//校验起始单号是否小于等于终止单号
	function validateNo(startNo,endNo){
		if(!startNo){
			return true;
		}else{
			startNo = startNo.toString().match(/\d+$/);
			if(startNo){
				startNo = parseInt(startNo);
			}
		}

		if(!endNo){
			return true;
		}else{
			endNo = endNo.toString().match(/\d+$/);
			if(endNo){
				endNo = parseInt(endNo);
			}
		}
		
		if(startNo && endNo && startNo>endNo){
			return false;
		}else{
			return true;
		}
	}
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	Utils.autoPageSize(140);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});