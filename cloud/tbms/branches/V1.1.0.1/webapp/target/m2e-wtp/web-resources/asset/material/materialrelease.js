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
	// 定义
	var submitUrl = "/cl-restapi/materialrelease/savematerialrelease.do",
		  getUrl ='/cl-restapi/materialrelease/getReleaseNo.do';
	dsMaterialRelease.submitUrl('/cl-restapi/materialrelease/savematerialrelease.do');
	
	//生成编号
	getReleaseNo();
	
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
					perpack = dsMaterial.dataList()[key].perPack;
					price = dsMaterial.dataList()[key].price;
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
	
	/**
	 * 事件组
	 */
	
	var events = {
			saveData:function(){
				if(!validateNo()){
					Clui.alert("起始单号不能大于终止单号！",null,"warning");
					return;
				}
				
				var doneEvent = dsMaterialRelease.submit();
				if(doneEvent){
					doneEvent.done(function(result) {
						if(!result){
							return;
						}
						var reInfo = result.extraInfo.sendInfo.split("_");
						if (result.extraInfo.saveOk==true) {
							Clui.alert(reInfo[1]);
							dsMaterialRelease.dataList(null);
							getReleaseNo();
							defaultTime();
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
			cleanData:function(){
				dsMaterialRelease.dataList(null);
				getReleaseNo();
				defaultTime();
			}
	}
	var actions =  [
	            	{selector: '#btnSave', evt:'click', func:events.saveData, actionCode: 'save'},
	            	{selector: '#btnCancel', evt:'click', func:events.cleanData, actionCode: 'save'}	            	            	
	            ];
	
	BizCommonUtils.createAction('ma_materialrelease', actions);
	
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
	function validateNo(){
		var startNo = dsMaterialRelease.getFieldValue("startNo");
		if(!startNo){
			return true;
		}else{
			startNo = startNo.toString().match(/\d+$/);
			if(startNo){
				startNo = parseInt(startNo);
			}
		}

		var endNo = dsMaterialRelease.getFieldValue("endNo");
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
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	
});