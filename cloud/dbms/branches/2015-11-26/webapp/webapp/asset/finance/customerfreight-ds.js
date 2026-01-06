/**
 * Title: presort-ds  
 * Author: arvin.yagn
 * Date: 2015-08-13
 * 预分拣管理功能   页面数据模型
 * */
define(function(require,exports,module){

	var DataSet = {};
	  	
	//预分拣数据集
	fldCfg = [
	      {name: 'orderNos', type : 'S', length : 10000, label : '订单编号', editControl : 'DBTextArea', visible: true },
	      {name: 'senderCustomerId', type: 'N' , length : 1000,  label : '客户名称', displayWidth: 15, visible: true ,lookupSource: "customerDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	      {name: 'state',  type: 'S', length: 30, label: '订单状态',nullText:'全部', displayWidth: 10, visible: true , editControl : 'DBSelect', lookup: {dataset:"stateDs"}},
	      {name: 'settlementState',  type: 'N', length: 30, label: '结算状态',nullText:'全部',defaultValue: 0 , displayWidth: 10, visible: true , editControl : 'DBSelect', lookup: {dataset:"settlementStateDS"}},
	      {name: 'dispatchBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 15, visible: true , lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	      {name: 'timeType', type: 'N',label:'时间类型', length: 10,displayWidth: 10, visible: false , required:true,value:1},
	      {name: 'queryTimes', type: 'D',label:"订单日期",displayFormat:'yyyy-MM-dd hh:mm:ss',length: 19, displayWidth: 12 ,readOnly: false, required: true, valueStyle: 1}
	];
	DataSet.orderCriteria = jslet.data.createDataset('orderCriteria',fldCfg);
	
	
	// 序号  订单编号  客户名称  目的地  派件网点  订单状态  结算状态  运费  其它费用 收件人  收件地址  重量  件数  运输类型  下单时间  签收时间  签收人  结算人  结算日期
	//预分拣数据明细
	var detalfldCfg = [
		{ name:'orderNo', type:'S', label:'订单编号', displayWidth:10,readOnly:true},
		{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10,visible: false,readOnly:true},
		{ name:'senderBranch', type:'S', label:'送件网点', displayWidth:10,visible: false,readOnly:false},
		{ name:'totalWeight', type:'N', label:'重量', displayWidth:10,visible: false},
		{ name:'transportTypeId', type:'N', label:'运输类型', displayWidth:10,visible: false},
		{ name:'backBillNo', type:'S', label:'回单号', displayWidth:10,visible: false},
		{ name:'goodsTypeid', type:'N', label:'货物类型', displayWidth:10,visible: false},
		{ name:'senderCustomerId', type:'N', label:'客户名称', displayWidth:10,lookupSource: "customerDs",readOnly:true},
		{ name:'receiverDestination', type:'S', label:'目的地', displayWidth:10,readOnly:false, lookup: {dataset:"destinationDs",returnFieldMap:{ dispatchBranch : 'branchCode'}},editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
		{ name:'dispatchBranch', type:'S', label:'派件网点', displayWidth:10,readOnly:true,lookupSource: "branchDs"},
		{ name:'state', type:'N', label:'订单状态', displayWidth:10,lookupSource: "stateViewDs",readOnly:true},
		{ name:'settlementState', type:'N', label:'结算状态', displayWidth:10, lookup: {dataset:"settlementStateDS"},readOnly:true},
		{ name:'totalFreight', type:'N', label:'运费', displayWidth:10,readOnly:false, required: false,length:12,scale:2,displayFormat:'####.##' },
		{ name:'result', type:'S', label:'计算运费结果', displayWidth:10,readOnly:true,scale:2,displayFormat:'####.##'},
		{ name:'otherFee', type:'N', label:'其它费用', displayWidth:10,readOnly:true,length:12,scale:2,displayFormat:'####.##', alignment:"center",urlExpr: '"javascript:showOtherFeeDetail()"', urlTarget:'clk'},
		{ name:'receiverCustomer', type:'S', label:'收件人', displayWidth:10,readOnly:true},
		{ name:'receiverProvince', type:'S', label:'收件省份', displayWidth:10,readOnly:true,lookupSource: "provinceDs"},
		{ name:'receiverCity', type:'S', label:'收件人城市', displayWidth:10,readOnly:true,lookupSource: "cityDs"},
		{ name:'receiverDistrict', type:'S', label:'收件人区县', displayWidth:10,readOnly:true,lookupSource: "districtDs"},
		{ name:'receiverStreet', type:'S', label:'收件人街道', displayWidth:10,readOnly:true},
		{ name:'receiverAddress', type:'S', label:'收件人地址', displayWidth:10,readOnly:true},
		{ name:'totalWeight', type:'N', label:'重量', displayWidth:10,readOnly:true},
		{ name:'totalQuantity', type:'N', label:'件数', displayWidth:10,readOnly:true},
		{ name:'transportTypeId', type:'N', label:'运输类型', displayWidth:10,readOnly:true,lookupSource:"transportTypeDs"},
		{ name:'createTime', type:'S', label:'下单时间', displayWidth:12,readOnly:true},
		{ name:'signer', type:'S', label:'签收人', displayWidth:10,readOnly:true},
		{ name:'signTime', type:'S', label:'签收时间', displayWidth:12,readOnly:true},
		{ name:'settlementOperator', type:'N', label:'结算人', displayWidth:10,readOnly:true,lookupSource:"userDs"},
		{ name:'settlementTime', type:'S', label:'结算时间', displayWidth:12,readOnly:true}
	];
	DataSet.orderDetail = jslet.data.createDataset('orderDetail',detalfldCfg);
	
	
	// 替换网点编辑字段
	var editFldCfg =[
	             	{ name:'receiverDestination', type:'S', label:'目的地', displayWidth:10,readOnly:false, lookup: {dataset:"destinationDs",returnFieldMap:{ dispatchBranch : 'branchCode'}},editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
	        		{ name:'dispatchBranch', type:'S', label:'派件网点', displayWidth:10}
	                 ]; 
	DataSet.sortEditDs = jslet.data.createDataset('sortEditDs',editFldCfg);
	DataSet.sortEditDs.getField("receiverDestination").readOnly(false);
	
	//预分拣数据数量状态
	var numFldCfg = [
	      {name: 'totalFreight',  type: 'N', length: 30, label: '运费: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel',length:12, scale:2,displayFormat:'####.##'},
	      {name: 'otherFee', type: 'N', length: 60, label: '其它费用: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel',length:12, scale:2,displayFormat:'####.##'}
	];
	DataSet.sortNumDs = jslet.data.createDataset('sortNumDs',numFldCfg);
	var numData = [
	      {totalFreight: 0, otherFee: 0}
	];
	DataSet.sortNumDs.dataList(numData);
	
	
	
	//其他费用
	var feeTldCfg = [
	      {name: 'feeId',  type: 'N', length: 30, label: '运费名称', displayWidth: 10, visible: true,lookupSource:"feeDs"},
	      {name: 'amount', type: 'N', length: 60, label: '金额 ', displayWidth: 12, visible: true , aggraded: true,length:12,scale:2,displayFormat:'####.##'}
	];
	DataSet.otherFeeDs = jslet.data.createDataset('otherFeeDs',feeTldCfg);
	DataSet.otherFeeDs.recordClass('com.chenlai.cloud.dms.order.entity.Order');
	DataSet.otherFeeDs.queryUrl('/cl-restapi/orderfee/orderfeedetail.do');
	
	
	// 网点搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'branchCode';
        }  else{
        	return 'branchName';
        }
	}
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'customerCode';
        }  else{
        	return 'customerName';
        }
	}
	
	// 目的地搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'destinationCode';
        }  else{
        	return 'destinationName';
        }
	}
	
	module.exports = DataSet;
});