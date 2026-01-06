define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	var Clui = require('clui');
	var BizCache = require("common").bizcache;//引入缓存包;
	var Cache = require("common").bizcache;//引入缓存包;
	// 定义数据集对象
	var DataSet = {};

	
	// 订单状态数据集
	//#订单状态:1:下单、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消  
	DataSet.dsState = jslet.data.createEnumDataset('state','1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消 ');
	
	//客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(
			function(data){
				if(data){
		    		DataSet.dsCustomer.dataList(data);
		    	}
			});
	
	//派件网点下拉框
	var dispatchBranchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	                        { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
			          	   ];
	DataSet.dsDispatchBranch = jslet.data.createDataset('dsDispatchBranch',dispatchBranchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(
			function(data){
				if(data){		
		    		DataSet.dsDispatchBranch.dataList(data);     		
		  			DataSet.dsDispatchBranch.fixedFilter('like([branchCode], "' + sessionStorage.branchCode + '%")');
					DataSet.dsDispatchBranch.filtered(true);
		    	}
			});
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.pub_user.dataList(data);
		    	}
			});
							
	//目的地
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(
			function(data){
				if(data){
		    		DataSet.dsDestination.dataList(data);
		    	}
			});
	
	//省
	var provinceFldCfg =[   { name: 'provinceId', type: 'N', length: 30, displayWidth:10, visible:false},
	                        { name: 'provinceCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'provinceName', type: 'S', length: 30, displayWidth:10}];                       	                 
	DataSet.dsProvince = jslet.data.createDataset('dsProvince', provinceFldCfg, {keyField: 'provinceCode', codeField: 'provinceName', nameField: 'provinceName', autoRefreshHostDataset:true});
	Cache.queryData("pub_province").done(
			function(data){
				if(data){
		    		DataSet.dsProvince.dataList(data);
		    	}
			});
	//城市
	var cityFldCfg =[       
	                        { name: 'cityId', type: 'N', length: 30, displayWidth:10, visible:false},
	                        { name: 'cityCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'cityName', type: 'S', length: 30, displayWidth:10}];                       	                 
	DataSet.dsCity = jslet.data.createDataset('dsCity', cityFldCfg, {keyField: 'cityId', codeField: 'cityCode', nameField: 'cityName', autoRefreshHostDataset:true});
	Cache.queryData("pub_city").done(
			function(data){
				if(data){
		    		DataSet.dsCity.dataList(data);
		    	}
			});
		
	//区
	var districtFldCfg =[       
			                 { name: 'districtId', type: 'N', length: 30, displayWidth:10, visible:false},
			                 { name: 'districtCode', type: 'S', length: 30, displayWidth:10, visible:false},
			                 { name: 'districtName', type: 'S', length: 30, displayWidth:10}];                       	                 
	DataSet.dsDistrict = jslet.data.createDataset('dsDistrict', districtFldCfg, {keyField: 'districtId', codeField: 'districtCode', nameField: 'districtName', autoRefreshHostDataset:true});
	Cache.queryData("pub_district").done(
			function(data){
				if(data){
				    DataSet.dsDistrict.dataList(data);
				  }
			});	
	
	//运输类型
	var transporttypeFldCfg =[       
			                 { name: 'transportTypeId', type: 'N', length: 30, displayWidth:10, visible:false},
			                 { name: 'transportTypeCode', type: 'S', length: 30, displayWidth:10, visible:false},
			                 { name: 'transportTypeName', type: 'S', length: 30, displayWidth:10}];                       	                 
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transporttypeFldCfg, {keyField: 'transportTypeId', codeField: 'transportTypeCode', nameField: 'transportTypeName', autoRefreshHostDataset:true});
	Cache.queryData("pub_transporttype").done(
			function(data){
				if(data){
				    DataSet.dsTransportType.dataList(data);
				  }
			});	
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderNo', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},	   	
	   	{ name: 'senderCustomerId', type: 'N', length: 50, lookupSource: "dsCustomer", editControl: "DBSelect",label: '客户名称', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"senderCustomer":"customerName"}}},
		{ name: 'senderCustomer', type: 'S', length: 50,label: '客户名称', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "senderCustomerId","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'dispatchBranch', type: 'S', length: 50, lookupSource: "dsDispatchBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '派件网点', displayWidth: 10},
	   	{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"state"}, nullText:'全部',displayWidth: 6},	   	
		{ name: 'receiverCustomer', type: 'S', length: 50,label: '收件人', displayWidth: 12},	   		   	
		{ name: 'paymentGoods', type: 'S', label: '代收货款',length : 50, displayWidth: 10, readOnly:false, valueStyle:1},
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true} 
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
			
	//定义列的表头属性
    var orderFldCfg = [	   	
	   	{ name: 'orderNo', type: 'S', length: 500, label: '订单号', displayWidth: 12,readOnly:true},
	   	{ name: 'senderCustomerId', type: 'N', length: 50, lookup: {dataset:"dsCustomer"},label: '客户名称', displayWidth: 15,readOnly:true},	   		   	
	   	{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10 ,readOnly:true},
		{ name: 'senderAddress', type: 'S', length: 50, label: '寄件人详细地址', displayWidth: 12,readOnly:true},
		{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 6,readOnly:true},
		{ name: 'dispatchBranch', type: 'S', length: 50, lookupSource: "dsDispatchBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '派件网点', displayWidth: 10,readOnly:true},
		{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"state"}, nullText:'全部',displayWidth: 6,readOnly:true},
		{ name: 'receiverCustomerId', type: 'N', length: 50, lookupSource: "dsCustomer",label: '收件人', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverCustomer":"customerName"}},readOnly:true},
		{ name: 'receiverProvince', type: 'S', length: 50, label: '收件人省份', displayWidth: 6,readOnly:true},
		{ name: 'receiverCity', type: 'S', length: 50, label: '收件人城市', displayWidth: 6,readOnly:true},
		{ name: 'receiverDistrict', type: 'S', length: 50, label: '收集人区县', displayWidth: 6,readOnly:true},		
		{ name: 'receiverStreet', type: 'S', length: 50, label: '收件人街道', displayWidth: 6,readOnly:true},
		{ name: 'receiverAddress', type: 'S', length: 50, label: '收件人详细地址', displayWidth: 6,readOnly:true},		
		{ name: 'totalFreight', type: 'N', length: 4,label: '运费', displayWidth: 6, scale:2,readOnly:true},
		{ name: 'paymentGoods', type: 'N', length: 4,label: '代收货款', displayWidth: 6, scale:2,readOnly:true},
		{ name: 'otherFee', type: 'N', length: 4,label: '其他费用', displayWidth: 6, scale:2,readOnly:true},
		{ name: 'transportTypeId', type: 'N', length: 10, label: '运输类型', lookup: {dataset:"dsTransportType"}, displayWidth: 6,readOnly:true},		
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12,readOnly:true},
	   	{ name: 'comments', type: 'S', length: 200, label: '运单备注', displayWidth: 12,readOnly:true},
	   
	]; 
  
	DataSet.dsOrder = jslet.data.createDataset('dsOrder',orderFldCfg, {autoRefreshHostDataset : false});
	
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
				
				
	            var deleteBtn = document.createElement("a");
	            deleteBtn.innerHTML = '取消';
	            deleteBtn.href = 'javascript:void(0);';
	            deleteBtn.onclick=function(){
	            	window.setTimeout(function(){
//	            		var waybillNo = DataSet.dsTable.getFieldValue("waybillNo");
//	            		var collectId = DataSet.dsTable.getFieldValue("collectId");
//	            		
//	            		DataSet.dsTableCopy.queryUrl('/cl-restapi/collectionfee/findcount.do');
//	            		DataSet.dsTableCopy.query({'waybillNo':waybillNo}).done(function(data){
//	            			var count = DataSet.dsTableCopy.getFieldValue("num");	                        			
//	            		});
	            	}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(update);
	            oDiv.appendChild(deleteBtn);
			}
	};
	// 带有特殊列表格，如编辑图标等
    orderTblCfg = { type: "DBTable", dataset: "dsOrder",onlySpecifiedCol: true,readOnly:false, rowHeight:28,
	            columns: [
	                  {cellRender: commandCellRender,width:100,label:'操作'}, 
	                  { field: "orderNo" },{ field: "senderCustomerId" }, { field: "senderTel" }, { field: "senderAddress" }, { field: "receiverDestination" },
	                  { field: "dispatchBranch" }, { field: "state" }, { field: "receiverCustomerId" }, { field: "receiverProvince" },
	                  { field: "receiverCity" }, { field: "receiverDistrict" }, { field: "receiverStreet" },{ field: "receiverAddress" }, 
	                  { field: "totalFreight" }, { field: "paymentGoods" }, { field: "otherFee" },{ field: "transportTypeId" }, 
	                  { field: "createTime" }, { field: "comments" }
	           ]
	    };    
	

	//===================================================导出模板  start
	//获取表格的列名称，为导出模板准备显示可供导出的字段
//	function getFields(){
//		var fids = DataSet.dsWayBill.getFields();
//		var data_str  = "[ "
//		for(var i = 0;i < fids.length;i++){
//			var bool = fids[i]._visible;
//			if(bool){
//				data_str += " {fieldCode: '"+fids[i]._fieldName+"',tabindex: '"+fids[i]._displayOrder+"' ,displayName: '"+fids[i]._label+"' } ";
//				if(i < fids.length-1) {
//					data_str += ",";
//				}
//			}
//		}
//		data_str += " ] ";
//		var fidData = eval('(' + data_str + ')');
//		return fidData;
//	}
//	var fidData =  getFields();
//	var fldCfgs = [
//	        {name: 'fieldCode',type: 'S',length: 6,label: '英文名称',displayWidth: 10,visible:false},
//	        {name: 'displayName',type: 'S',length: 20,label: '项目名称',displayWidth: 14, readOnly:true},
//	        {name: 'tabindex',type: 'N',length: 15,label: '显示顺序',displayWidth: 5, readOnly:false},
//	        {name: 'templateName',type: 'S',length: 15,label: '模板名称',displayWidth: 5,visible:false}
//	        ]; 
//	DataSet.dsFidCheckBox = jslet.data.createDataset('dsFidCheckBox', fldCfgs, 
//	    		{keyField: 'fieldCode',codeField: 'fieldCode', nameField: 'displayName',  autoRefreshHostDataset: true});
//	DataSet.dsFidCheckBox.dataList(fidData);
	
	
	//导出模板的所需要的字段
	/*var exportBizConfigFidCfg =  [
	                      	   	{ name: 'configId', type: 'N', length: 2000, label: 'ID',visible:false},
	                    	   	{ name: 'tenantId', type: 'N', length: 500, label: '租户ID',visible:false},
	                    	   	{ name: 'businessType', type: 'N', length: 50, label: '业务场景类型', displayWidth: 10,visible:false},
	                    	   	{ name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 12,visible:false},
	                    	   	{ name: 'fieldCode', type: 'S', length: 30, label: '字段编码', displayWidth: 10,visible:false},
	                    	   	{ name: 'displayName', type: 'S', label: '显示名称' ,length : 19, displayWidth: 12, readOnly:false}
	                    	]; 
	DataSet.dsExportBizConfig = jslet.data.createDataset('dsExportBizConfig',exportBizConfigFidCfg, {keyField: 'configId',codeField: 'configId', nameField: 'displayName',  autoRefreshHostDataset: true});
	*/
	//导出模板名称
//	var templateFldCfg = [
//	                      { name: 'templateName', type: 'S', length: 30, displayWidth:10},
//	                      { name: 'fieldCodes', type: 'S', length: 50, displayWidth:10}
//	                      ];
//	DataSet.dsTemplateName = jslet.data.createDataset('dsTemplateName', templateFldCfg, 
//			{keyField: 'templateName', codeField: 'templateName', nameField: 'templateName', autoRefreshHostDataset:true});
//	
//	//导出模板页面数据整合
//	var templateCfg = [
//	                      { name: 'templateName', label: '模板名称 ：',type: 'S', length: 30, displayWidth:10,lookup: {dataset:'dsTemplateName'}}
//	                 ];
//	DataSet.dsModelFile = jslet.data.createDataset('dsModelFile', templateCfg);
	
	/*var templateCfgs = [
	                      { name: 'templateId', label: '模板编号 ：',type: 'N', length: 30, displayWidth:10},
	                      { name: 'templateName', label: '模板名称',type: 'S', length: 30, displayWidth:10},
	                      { name: 'configIds', label: '字段',type: 'S', length: 30, displayWidth:10,lookup: {dataset:'dsFidCheckBox'}}
	                 ];
	DataSet.dsTemplate = jslet.data.createDataset('dsTemplate', templateCfgs,{keyField: 'templateId',codeField:'templateId', nameField:'templateName'});
	*/
	//===================================================导出模板  end
	
	module.exports = DataSet;
});