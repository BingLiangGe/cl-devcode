/**
 * Title: presort-ds  
 * Author: arvin.yagn
 * Date: 2015-08-13
 * 预分拣管理功能   页面数据模型
 * */
define(function(require,exports,module){
	
	var $ = require("$");
	
	
	var DataSet = {};
	
	//预分拣数据集
	var fldCfg = [
	      {name: 'orderNos', type : 'S', length : 10000, label : '订单编号', editControl : 'DBTextArea', visible: true },
	      {name: 'senderCustomerId', type: 'N' , length : 1000,  label : '客户名称', displayWidth: 15, visible: true ,lookupSource: "customerDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	      {name: 'sortingBranch', type: 'S', length: 30, label: '分拣网点', displayWidth: 15, visible: true , lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	      {name: 'state',  type: 'S', length: 30, label: '订单状态',nullText:'全部', displayWidth: 10, visible: true , editControl : 'DBSelect', lookup: {dataset:"stateDs"},defaultValue:"01"},
	      {name: 'province', type: 'S', length: 60, label: '省份', displayWidth: 10, visible: true , editControl : 'DBSelect', lookup: {dataset:"provinceDs"} },
	      {name: 'city', type: 'S', length: 60, label: '城市', displayWidth: 10, visible: true , editControl : 'DBSelect', lookup: {dataset:"cityDs"}},
	      {name: 'district', type: 'S', length: 60, label: '区县', displayWidth: 10, editControl : 'DBSelect', lookup: {dataset:"districtDs"} },
	      {name: 'timeType', type: 'N',label:'时间类型', length: 10,displayWidth: 10, visible: true , required:true, editControl : 'DBSelect', lookup: {dataset:"timeTypeDs"}},
	      {name: 'queryTimes', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss',length: 19, displayWidth: 12 ,readOnly: false, required: true, valueStyle: 1},
	];
	DataSet.preSortCriteria = jslet.data.createDataset('preSortCriteria',fldCfg);
	
	
	
	//订单编号 	客户名称  分拣网点  目的地  派件网点  订单状态  收件人  收件人省份  收件人城市  
	//收件人区县  收件人街道  收件人详细地址  寄件人  寄件人电话  寄件人详细地址  运费 代收货款 其他费用 运输类型 下单时间 分拣时间 备注
	//预分拣数据明细
	var detalfldCfg = [
		{ name:'orderNo', type:'S', label:'订单编号', displayWidth:10,readOnly:true, aggraded: true},
		{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10,visible: false,readOnly:true},
		{ name:'senderCustomerId', type:'N', label:'客户名称', displayWidth:10,lookupSource: "customerDs",readOnly:true},
		{ name:'sortingBranch', type:'S', label:'分拣网点', displayWidth:10,lookupSource: "branchDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
		{ name:'sortStatus', type:'S', label:'分拣状态', displayWidth:10,lookupSource: "sortStateDs",readOnly:true},
		{ name:'receiverDestination', type:'S', label:'目的地', displayWidth:10,readOnly:true,lookupSource: "destinationDs"},
		{ name:'dispatchBranch', type:'S', label:'派件网点', displayWidth:10,readOnly:true,lookupSource: "branchDs"},
		{ name:'state', type:'N', label:'订单状态', displayWidth:10,lookupSource: "stateViewDs",readOnly:true},
		{ name:'receiverProvince', type:'S', label:'收件省份', displayWidth:10,readOnly:true,lookupSource: "provinceDs"},
		{ name:'receiverCity', type:'S', label:'收件人城市', displayWidth:10,readOnly:true,lookupSource: "cityDs"},
		{ name:'receiverDistrict', type:'S', label:'收件人区县', displayWidth:10,readOnly:true,lookupSource: "districtDs"},
		{ name:'receiverStreet', type:'S', label:'收件人街道', displayWidth:10,readOnly:true},
		{ name:'receiverAddress', type:'S', label:'收件人详细地址', displayWidth:10,readOnly:true},
		{ name:'senderCustomer', type:'S', label:'寄件人', displayWidth:10,readOnly:true},
		{ name:'senderTel', type:'S', label:'寄件人电话 ', displayWidth:10,readOnly:true},
		{ name:'senderAddress', type:'S', label:'寄件人详细地址', displayWidth:10,readOnly:true},
		{ name:'totalFreight', type:'N', label:'运费', displayWidth:10,readOnly:true, aggraded: true,scale:2,displayFormat:'####.##'},
		{ name:'paymentGoods', type:'N', label:'代收货款', displayWidth:10,readOnly:true, aggraded: true,scale:2,displayFormat:'####.##'},
		{ name:'otherFee', type:'N', label:'其他费用', displayWidth:10,readOnly:true, alignment:"center",urlExpr: '"javascript:showOtherFeeDetail()"', urlTarget:'clk', aggraded: true,scale:2,displayFormat:'####.##'},
		{ name:'transportTypeId', type:'N', label:'运输类型', displayWidth:10,readOnly:true,lookupSource:"transportTypeDs"},
		{ name:'createTime', type:'S', label:'下单时间', displayWidth:12,readOnly:true},
		{ name:'sortedTime', type:'S', label:'分拣时间', displayWidth:12,readOnly:true},
		{ name:'comments', type:'S', label:'备注', displayWidth:10,readOnly:true},
		{ name:'sortType', type:'N', label:'分拣类型', displayWidth:10,visible: false,readOnly:true},
		{ name:'sortOperator', type:'N', label:'分拣操作人', displayWidth:10,visible: false,readOnly:true}
	];
	DataSet.preSortDetail = jslet.data.createDataset('preSortDetail',detalfldCfg);
	
	
	
	
	preSortTblCfg = {type:'DBTable',dataset:'preSortDetail',hasSelectCol:true,readOnly:false, hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: true, 
	        columns: [{ field: "orderNo"}, { field: "tenantId"},
	                  { field: "senderCustomerId"}, { field: "sortingBranch"},{ field: "sortStatus"},
	                  { field: "receiverDestination"},{ field: "dispatchBranch"},
	                  { field: "state"},{ field: "receiverProvince"},{ field: "receiverCity"},
	                  { field: "receiverDistrict"},{ field: "receiverStreet"},{ field: "receiverAddress"},
	                  { field: "senderCustomer"},{ field: "senderTel"},{ field: "senderAddress"},
	                  { field: "totalFreight"},{ field: "paymentGoods"},{ field: "otherFee"},{ field: "transportTypeId"},
	                  { field: "createTime"},{ field: "sortedTime"},{ field: "comments"},{ field: "sortType"},
	                  { field: "sortOperator"}
	                 ]
	    };
	
	//预分拣数据数量状态
	var numFldCfg = [
	      {name: 'countNum', type : 'N', length : 10000, label : '总票数: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel'},
	      {name: 'unsortNum', type: 'N' , length : 1000,  label : '待分拣数: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel'},
	      {name: 'faildNum', type: 'N', length: 30, label: '分拣失败数: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel'},
	      {name: 'successNum',  type: 'N', length: 30, label: '已分拣数: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel'},
	      {name: 'manualNum', type: 'N', length: 60, label: '手工分拣数: ', displayWidth: 8, visible: true ,editControl:'DBDataLabel'}
	];
	
	
	DataSet.sortNumDs = jslet.data.createDataset('sortNumDs',numFldCfg);
	var numData = [
	      {countNum: 0, unsortNum: 0 , successNum: 0 , faildNum:0 , manualNum: 0 }
	];
	DataSet.sortNumDs.dataList(numData);
	
	//  替换网点 
	DataSet.replaceDs = DataSet.preSortDetail.clone('replaceDs',['sortingBranch']);
	
	
	//其他费用
	var feeTldCfg = [
	      {name: 'feeId',  type: 'N', length: 30, label: '运费名称', displayWidth: 10, visible: true,lookupSource:"feeDs"},
	      {name: 'amount', type: 'N', length: 60, label: '金额 ', displayWidth: 12, visible: true , aggraded: true,length:12, scale:2,scale:2,displayFormat:'####.##'}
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

	module.exports = DataSet;
});