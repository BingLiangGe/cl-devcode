define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./materialreleasequery-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	
	var ENI = require('common').ENI;
	
	var menuId = Utils.request('menuId');
	
	//获取数据集
	var dsMaterialRelease = DataSet.dsMaterialRelease,
	dsCriteria = DataSet.dsCriteria,
	dsMaterial = DataSet.dsMaterial;
	var _branchCode = user.branchCode;
	// 定义
	dsMaterialRelease.queryUrl('/cl-restapi/materialreleasequery/query.do');
	//dsMaterialRelease.submitUrl('/cl-restapi/materialrelease/update.do');
	var saveUrl ='/cl-restapi/materialrelease/update.do';
	//dsMaterialRelease.submitSelected('/cl-restapi/materialrelease/update.do');
	var oldQuantity =0;
	//设置默认时间
	function defaultTime(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('releaseDate', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('releaseDate', eta, 1);
	}
	defaultTime();
	dsMaterialRelease.readOnly(true);
	
	var perpack = 0;//每包数量
	var price  = 0;//单价
	var quantity = 0;//实际数量
	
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
	
	//刷新查询
	function query() {
		if (dsCriteria.confirm()) {
			var doneEvent = dsMaterialRelease.query(dsCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
						console.log('查询成功');
					}
				})
			}
		  }
		};
	/**
	 * 事件组
	 */
	var events = {
			dataSearch:function(){
				dsMaterialRelease.readOnly(true);
				if(dsCriteria.getFieldValue('releaseNo') != null){
					$('body').showLoading();
					dsMaterialRelease.query(dsCriteria.getRecord()).done(function(data) {
						dsMaterialRelease.dataList(data.main);
						$('body').hideLoading();
					}).fail(function(data){
						$('body').hideLoading();
					});
				}else if(dsCriteria.confirm()) {
					etd = dsCriteria.getFieldValue('releaseDate',0).getTime();
					eta = dsCriteria.getFieldValue('releaseDate',1).getTime();
					if((eta - etd)/(1000*60*60*24) > 31){
						Clui.show('下单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsMaterialRelease.query(dsCriteria.getRecord()).done(function(data){
							$('body').hideLoading();
							dsMaterialRelease.dataList(data.main);
							}).fail(function(data){
							$('body').hideLoading();
						});
					}
				}
			},
			editData:function(){
				dsMaterialRelease.readOnly(false);
			},
			updateData:function(){
				var dsList = dsMaterialRelease.selectedRecords();
				if(dsList.length == 0){
					Clui.alert("请勾选要修改的记录！",null,"warning");
					return;
				}
//					if(!validateNo()){
//						Clui.alert("起始单号不能大于终止单号！",null,"warning");
//						return;
//					}
					//dsMaterialRelease.setFieldValue("oldQuantity",oldQuantity);
					var doneEvent = dsMaterialRelease.submitSelected(saveUrl);
					if(doneEvent){
						doneEvent.done(function(result) {
							if(!result){
								return;
							}
							var reinfo = result.extraInfo.sendInfo.split("_");
							if (result.extraInfo.saveOk==true) {
								Clui.alert(reinfo[1]);
								//query();
							}else{
								if(reinfo[0]=="repeat"){
									Clui.alert(reinfo[1], null, 'warning');
									if(reinfo[2]){
										dsMaterialRelease.setFieldValue('startNo',reinfo[2]);
									}
								}else{
									Clui.alert(reinfo[1], null, 'warning');
								}
							}
						});
					}
			},
			//入库查询数据集导出
   		 btnExport:function(e){
   			var fileName = '物料发放列表.xlsx', data = dsMaterialRelease.exportCsv(true, true);
   			ENI.exports(data, fileName);
   		 },
			cleanData:function(){
				dsCriteria.dataList(null);
				defaultTime();
			},
			updateCancel:function(){
				 materialReleaseUpdateDialogs.close();
			}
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
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.dataSearch, actionCode: 'query'},
	            	{selector: '#btnCancle', evt:'click', func:events.cleanData, actionCode: 'query'},	   
	            	{selector: '#btnExports', evt:'click', func:events.btnExport, actionCode: 'query'},
	            	{selector: '#btnEdit', evt:'click', func:events.editData, actionCode: 'query'},	   
	            	{selector: '#btnSave', evt:'click', func:events.updateData, actionCode: 'query'}
	            ];
	
	BizCommonUtils.createAction('mat_materialrelease_query', actions);
	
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