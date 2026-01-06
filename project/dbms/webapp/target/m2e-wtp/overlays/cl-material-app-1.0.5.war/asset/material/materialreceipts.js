/*
 * Date 2015-8-6
 * Author: abin.ge
 * Title: 入库查询 
 */
define(function(require,exports,module){
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Cache = require('bizcommon').bizcache,
		Clui = require('clui'),
		tabFldCfg=[],
		data=[],
		Utils = require('common').utils,
		DataSet = require('./materialreceipts-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var ENI = require('common').ENI;
	
	var menuId = Utils.request('menuId');
	
    //入库查询,查询条件数据集
	var dsmaterialReceiptsCriteria = DataSet.dsmaterialReceiptsCriteria;
	//入库查询,表格数据集
	var dsMaterialReceipts = DataSet.dsMaterialReceipts;
	//记录修改前的数量
	var oldQuantity = 0;
    //设置查询条件时间格式
	dsmaterialReceiptsCriteria.getField('operateTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var userCode = user.userCode,
		tenantId = user.tenantId,
		branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	    //当前操作的网点
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.branchDs.dataList(data);
				//查询条件，寄件网点默认是用户所在网点
			}
		});
		//当前位置网点/
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.branchDs.dataList(data);
			}
		});
	//物料库存查询
	dsMaterialReceipts.recordClass('com.chenlai.cloud.tms.material.CustomerMaterialReceipts');
	dsMaterialReceipts.queryUrl('/cl-restapi/materialreceipts/find.do');
	
	//设置默认时间为当天00：00:00；
	var datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	var dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	//将默认时间绑定到field上
	dsmaterialReceiptsCriteria.setFieldValue('operateTime', datestart, 0);
	dsmaterialReceiptsCriteria.setFieldValue('operateTime',dateend, 1);
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){
						DataSet.showPage(1);
					}, 1);
				}
				var update = document.createElement("a");
				
				update.innerHTML = '删除';
				update.href = 'javascript:void(0);';
				update.onclick=function(){
	            	window.setTimeout(
	            			function(){DataSet.showPage(2);}, 1);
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
	
	   //入库修改弹出窗口
		var materialReceiptsUpdateDialogs = Clui.createDialog({
			title : '入库修改',
			contentId : 'materialReceiptsUpdate',
			width: "95%",
	        height: 320,
	        buttons:[]
		});
	
		 //入库修改弹出框
		DataSet.showPage = function(action){
			 //获取入库网点
			 var branchCode = dsMaterialReceipts.getFieldValue("branchCode");
			 //获取操作网点
			 var operateBranch = dsMaterialReceipts.getFieldValue("operateBranch");
			 if(action == 1 && branchCode == operateBranch ){
				 oldQuantity = dsMaterialReceipts.getFieldValue("quantity");
				 materialReceiptsUpdateDialogs.show();
			  }else if(action == 2 && branchCode == operateBranch ){
				 var receiptsNo = dsMaterialReceipts.getFieldValue("receiptsNo");
				  
				 Clui.confirm("您确认要删除编号："+receiptsNo +" 这条入库记录吗?",function(){
					 dsMaterialReceipts.recordClass('com.chenlai.cloud.tms.material.CustomerMaterialReceipts');
					 dsMaterialReceipts.submitUrl("/cl-restapi/materialreceipts/delete.do");
					 dsMaterialReceipts.deleteRecord();
					 var doneEvent = dsMaterialReceipts.submit();
					 if(doneEvent){
						 doneEvent.done(function(){
							 Clui.show("编号:"+receiptsNo+" 入库记录删除成功！","success");
						 });
						 doneEvent.fail(function(){
							 events.btnSearch();
						 });
					 }
				 });
			  }
		};
	// 计算实际数量和应收款
	dsMaterialReceipts.onFieldChange(function(fieldName, fieldValue) {
		if (fieldName == 'startNo' && fieldValue != null) {
			var startChar = fieldValue.match(/^\D+/);	//形如 W110，这里获得 W
			var startNo = fieldValue.match(/\d+$/);	//这里获得 110
			var curQuantity = dsMaterialReceipts.getFieldValue('quantity');
			if(startNo && curQuantity){
				var endNo = parseInt(startNo) + parseInt(curQuantity) - 1;
				dsMaterialReceipts.setFieldValue('endNo', startChar+endNo);
			}else{
				dsMaterialReceipts.setFieldValue('endNo', "");
			}			
		}
	});	
	
	//校验起始单号是否小于等于终止单号
	function validateNo(){
		var startNo = dsMaterialReceipts.getFieldValue("startNo");
		if(!startNo){
			return true;
		}else{
			startNo = startNo.toString().match(/\d+$/);
			if(startNo){
				startNo = parseInt(startNo);
			}
		}

		var endNo = dsMaterialReceipts.getFieldValue("endNo");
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
	
     //入库查询结果数据集
	 materialReceiptsTableCfg = { 
			type:'DBTable',
			dataset:'dsMaterialReceipts',
			onlySpecifiedCol: true ,
			hasSelectCol:false,
			fixedCols:0,  
			hasSeqCol:true,
		       columns: [
		                  {cellRender:  
		                  commandCellRender, width:80, label:'操作'},
		                  { field: "receiptsNo" },
		                  { field: "receiptDate" },
		                  { field: "supplier" },
		                  { field: "materialId" },
		                  { field: "packQuantity" },
		                  { field: "quantity" },
		                  { field: "startNo" },
		                  { field: "endNo" },
		                  { field: "needPay" },
		                  { field: "payState" },
		                  { field: "remark" },
		                  { field: "operator" },
		                  { field: "operateBranch" },
		                  { field: "operateTime" }
		                  ]
	     };
     //事件组
     var events = {
		 //查询
		 btnSearch:function(e){
			var receiptsNo = dsmaterialReceiptsCriteria.getFieldValue('receiptsNo');
			if(receiptsNo){
				dsMaterialReceipts.query({receiptsNo: receiptsNo}).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件','warning');
					}else{
						dsMaterialReceipts.dataList(result.main);
					}
				});
			}else if(dsmaterialReceiptsCriteria.confirm()) {
				var timeStart = dsmaterialReceiptsCriteria.getFieldValue('operateTime',0).getTime();
				var timeEnd = dsmaterialReceiptsCriteria.getFieldValue('operateTime',1).getTime();
				if((timeEnd - timeStart)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsMaterialReceipts.query(dsmaterialReceiptsCriteria.getRecord()).done(function(result){
						if(result.main.length==0){	//说明没有查询到数据，给出提示信息
							Clui.show('无查询记录，请重新输入查询条件','warning');
						}else{
							dsMaterialReceipts.dataList(result.main);
						}
					});
				}
			}else {
				var timeStart = dsmaterialReceiptsCriteria.getFieldValue('operateTime',0).getTime();
				var timeEnd = dsmaterialReceiptsCriteria.getFieldValue('operateTime',1).getTime();
				if(timeEnd < timeStart){
					Clui.show('查询的开始时间不能大于结束时间');
					return false;
				}
			}
		 },
		 //取消
		 btnCancle:function(e){
			  dsmaterialReceiptsCriteria.dataList(null);
			  
			  //设置当前默认网点
			  DataSet.dsmaterialReceiptsCriteria.setFieldValue('operateBranch', branchCode);
				//设置默认时间为当天00：00:00；
				var etd = new Date();
				etd.setHours(0);
				etd.setMinutes(0);
				etd.setSeconds(0);
				dsmaterialReceiptsCriteria.setFieldValue('operateTime', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				dsmaterialReceiptsCriteria.setFieldValue('operateTime', eta, 1);
				
		 },
		 //入库查询数据集导出
		 btnExport:function(e){
			 var fileName = '入库列表.xlsx', data = dsMaterialReceipts.exportCsv(true, true);
			 ENI.exports(data, fileName);
		 },
		 
		  //保存
		 btnUpdateSave:function(e){
			 if(!validateNo()){
				Clui.alert("起始单号不能大于终止单号！",null,"warning");
				return;
			 }
			 
			 //保存
			 var packQuantity = dsMaterialReceipts.getFieldValue("packQuantity");
			 var needPay  = dsMaterialReceipts.getFieldValue("needPay");
			 if(packQuantity < 0 ){
				 Clui.alert("包装数量不能小于0",null,"warning");
					return ;
			 }
			 if(needPay < 0 ){
			    Clui.alert("应付款不能小于0",null,"warning");
			    return ;
			 }
			 dsMaterialReceipts.recordClass('com.chenlai.cloud.tms.material.CustomerMaterialReceipts');
			 dsMaterialReceipts.submitUrl('/cl-restapi/materialreceipts/update.do');
			 var doneEvent = dsMaterialReceipts.submit({"oldQuantity" : oldQuantity});
			 if(doneEvent){
				 doneEvent.done(function(result){
					 	if(!result){
					 		return;
					 	}
						var reinfo = result.extraInfo.sendInfo.split("_");
						if (result.extraInfo.saveOk==true) {
							Clui.alert(reinfo[1]);
						}else{
							if(reinfo[0]=="repeat"){
								Clui.alert(reinfo[1], null, 'warning');
								if(reinfo[2]){
									dsMaterialReceipts.setFieldValue('startNo',reinfo[2]);
								}
							}else{
								Clui.alert(reinfo[1], null, 'warning');
							}
						}
						
				 });
				 doneEvent.fail(function(){
					 events.btnUpdateCancel();
					 events.btnSearch();
				 });
			 }
		 },
		 
		 //取消保存
		 btnUpdateCancel:function(e){
			 materialReceiptsUpdateDialogs.close();
		 }
     };
 	//点击事件
 	var actions = [
   		{selector: '#btnSearch', evt:'click', func:events.btnSearch, actionCode: 'query'},
   		{selector: '#btnCancle', evt:'click', func:events.btnCancle, actionCode: 'query'},
   		{selector: '#btnExport', evt:'click', func:events.btnExport, actionCode: 'query'},
    	{selector: '#btnUpdateSave', evt:'click', func:events.btnUpdateSave, actionCode: 'edit'},
        {selector: '#btnUpdateCancel', evt:'click', func:events.btnUpdateCancel, actionCode: 'edit'},
   	];
 	BizCommonUtils.createAction("materialreceipts_query",actions);
 	
	Utils.autoPageSize(100); 
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
