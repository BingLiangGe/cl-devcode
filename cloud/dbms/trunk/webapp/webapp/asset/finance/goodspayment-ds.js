/**
 * Title: goodspayment-ds  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算功能   页面数据模型
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		$ = require("$");
	var DataSet = {};
	
	
	//查询条件
	var criteriaFldCfg = [
		{name: 'orderNos', type : 'S', length : 10000, label : '订单编号', editControl : 'DBTextArea'},
		{name: 'senderCustomerId', type: 'N' , length : 1000,  label : '客户名称', displayWidth: 15 ,lookupSource: "customerDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{name: 'receiverDestination', type:'S', label:'目的地', displayWidth:10,readOnly:false,lookupSource: "destinationDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
		{name: 'dispatchBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 15, lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
		{name: 'state',  type: 'S', length: 30, label: '订单状态' ,nullText:'全部' , displayWidth: 10 , editControl : 'DBSelect', lookup: {dataset:"stateDs"}},
		{name: 'signState',  type: 'N', length: 30, label: '签收状态' ,nullText:'全部', displayWidth: 10 , editControl : 'DBSelect', lookup: {dataset:"signStateDs"}},
		{name: 'collectState',  type: 'N', length: 30, label: '货款状态' ,nullText:'全部', displayWidth: 10, editControl : 'DBSelect', lookup: {dataset:"collectStateDs"}},
		{name: 'paymentGoods',  type: 'N', length: 9, label: '代收货款', displayWidth: 10,scale:2,valueStyle:1},
		{name: 'timeType', type: 'N',label:'时间类型', length: 10,displayWidth: 10, visible: false , required:true,value:1},
		{name: 'queryTimes', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle:1},
		{name: 'collectQuery', type: 'N', label: '是否货款查询',visible: false,defaultValue:1}
  	];
	DataSet.dsQueryCriteria = jslet.data.createDataset('dsQueryCriteria',criteriaFldCfg);
	
	
	
	// 订单编号  客户名称  代收货款  货款币别  货款支付方式  甲方货款状态  货款状态  目的地  派件网点  订单状态  收件人  收件地址  重量（kg）  件数  运输类型  下单时间  签收时间  签收人  结算人
	var dsFldCfg = [
	    { name:'cancelPayment', type:'N', label:'取消货款', displayWidth:10,readOnly:true},
		{ name:'orderNo', type:'S', label:'订单编号', displayWidth:10,readOnly:true,aggraded:true},
		{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10,visible: false},
		{ name:'senderCustomerId', type:'N', label:'客户名称', displayWidth:10,lookupSource: "customerDs",readOnly:true},
		{ name:'paymentGoods', type:'N', label:'代收货款', displayWidth:10,readOnly:false,required:true,scale:2, length:16, aggraded: true},
		{ name:'oldPaymentGoods', type:'N', label:'原货款(隐藏字段，用来判断修改了货款)',visible: false},
		{ name:'paymentCurrencyId', type:'N', label:'货款币别', displayWidth:10,readOnly:false, editControl : 'DBSelect',lookupSource: "currencyDs", required:true},
		{ name:'payMethod', type:'N', label:'货款支付方式', displayWidth:10,readOnly:false , editControl : 'DBSelect',lookupSource: "payMethodDs", required:true},
		{ name:'paymentGoodsState', type:'N', label:'甲方货款状态', displayWidth:10,lookupSource: "paymentGoodsStateDs",readOnly:true},
		{ name:'collectState', type:'N', label:'货款状态', displayWidth:10,lookupSource: "collectStateDs",readOnly:true},
		{ name:'receiverDestination', type:'S', label:'目的地', displayWidth:10,readOnly:true,lookupSource: "destinationDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
		{ name:'dispatchBranch', type:'S', label:'派件网点编号', displayWidth:10,lookupSource: "branchDs",readOnly:true},
		{ name:'state', type:'N', label:'订单状态', displayWidth:10,lookupSource: "stateViewDs",readOnly:true},
		{ name:'receiverCustomer', type:'S', label:'收件人', displayWidth:10,readOnly:true},
		{ name:'receiverProvince', type:'S', label:'收件省份', displayWidth:10,readOnly:true,lookupSource: "provinceDs"},
		{ name:'receiverCity', type:'S', label:'收件人城市', displayWidth:10,readOnly:true,lookupSource: "cityDs"},
		{ name:'receiverDistrict', type:'S', label:'收件人区县', displayWidth:10,readOnly:true,lookupSource: "districtDs"},
		{ name:'receiverStreet', type:'S', label:'收件人街道', displayWidth:10,readOnly:true},
		{ name:'receiverAddress', type:'S', label:'收件地址', displayWidth:10,readOnly:true},
		{ name:'totalWeight', type:'N', label:'重量', displayWidth:10,readOnly:true,scale:2,aggraded:true},
		{ name:'totalQuantity', type:'N', label:'件数', displayWidth:10,readOnly:true,aggraded:true},
		{ name:'transportTypeId', type:'N', label:'运输类型', displayWidth:10,readOnly:true,lookupSource:"transportTypeDs"},
		{ name:'createTime', type:'S', label:'下单时间', displayWidth:12,readOnly:true},
		{ name:'signer', type:'S', label:'签收人', displayWidth:10,readOnly:true},
		{ name:'signTime', type:'S', label:'签收时间', displayWidth:12,readOnly:true},
		{ name:'paymentGoodsOperator', type:'N', label:'结算人', displayWidth:10,readOnly:true,lookupSource:"userDs"},
		{ name:'paymentGoodsTime', type:'S', label:'结算时间', displayWidth:12,readOnly:true}
	];
	DataSet.dsGoodsPayment = jslet.data.createDataset('dsGoodsPayment',dsFldCfg);
	
	
	//取消货款操作列
	var cancelCellRender = {
        createCell: function (otd, colCfg) {
        	var $div = $("<div/>") ,$span = $("<span class='cancelSpan' />");
        	$div.css("text-align","center").append($span);
        	$span.addClass("tbl-cell-event").css("cursor","pointer").text("取消货款").attr("title","点击取消货款.");
        	$span.on("click",function(){
    			setTimeout(function(){
    				var cancelPayment = DataSet.dsGoodsPayment.getFieldValue("cancelPayment");
        			if(cancelPayment){
        				DataSet.dsGoodsPayment.setFieldValue("cancelPayment",0);
            		}else{
            			DataSet.dsGoodsPayment.setFieldValue("cancelPayment",1);
            		}
    			},100);
    		});
        	$(otd).append($div);
        },
        refreshCell: function (otd, colCfg) {
        	var collectState = this.dataset().getFieldValue("collectState");
        	var cancelPayment = DataSet.dsGoodsPayment.getFieldValue("cancelPayment");
        	var $otd= $(otd), $cancel = $otd.find(".cancelSpan");
        	if(collectState){
        		$cancel.hide();
        	}else{
        		if(cancelPayment){
        			$cancel.text("已取消").attr("title","点击取消货款.");
        		} else{
        			$cancel.text("取消货款").attr("title","点击可以撤销.");
        		}
        		$cancel.show();
        	}
        }
	};
	goodsPaymentTblCfg = {type:'DBTable',dataset:'dsGoodsPayment',hasSelectCol:true,readOnly:false, hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: true,
            columns: [{ field: "cancelPayment",cellRender: cancelCellRender},{ field: "orderNo"}, { field: "tenantId"},
                      { field: "senderCustomerId"}, { field: "paymentGoods"},{ field: "oldPaymentGoods"},
                      { field: "paymentCurrencyId"},{ field: "payMethod"},{ field: "paymentGoodsState"},
                      { field: "collectState"},{ field: "receiverDestination"},{ field: "state"},
                      { field: "receiverCustomer"},{ field: "receiverProvince"},{ field: "receiverCity"},
                      { field: "receiverDistrict"},{ field: "receiverStreet"},{ field: "receiverAddress"},{ field: "totalWeight"},
                      { field: "totalQuantity"},{ field: "transportTypeId"},{ field: "createTime"},
                      { field: "signer"},{ field: "signTime"},{ field: "paymentGoodsOperator"},{ field: "paymentGoodsTime"}
                     ]
    };
	
	
	module.exports = DataSet;
});