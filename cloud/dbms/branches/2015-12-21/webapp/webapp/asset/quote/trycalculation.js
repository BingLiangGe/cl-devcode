/**
 * Title: 费用报价试算
 * Author: wolf.lang
 * Date: 2015-04-03
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require("clui"),
		bizutils = require("bizutils"),
		DataSet = require("./trycalculation-ds");
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	// 获取数据集
	var dsCalculationCriteria = DataSet.dsCalculationCriteria;;
	
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
		setDefualtValue();
		
		// 绑定查询的url
		dsCalculationCriteria.queryUrl("/cl-restapi/trycalculation/query.do");
		
		//选择计费方式的时候，根据选择的值让对应的输入框获得焦点
		dsCalculationCriteria.onFieldChange(function(fieldName,fieldValue){
			if(fieldName == "calFeeMode"){
				var calFeeMode = dsCalculationCriteria.getFieldValue("calFeeMode");
				if(calFeeMode == '1'){
					dsCalculationCriteria.focusEditControl('weight');
				}else if(calFeeMode == '2'){
					dsCalculationCriteria.focusEditControl('volume');
				}else if(calFeeMode == '3'){
					dsCalculationCriteria.focusEditControl('counts');
				}
			}
		});
		
		if(window.parent && window.parent.getCurrentQuotePrice && window.parent.getCurrentQuotePrice()) {
			var currQuotePrice = window.parent.getCurrentQuotePrice();
			dsCalculationCriteria.setFieldValue('pickupMethodId',currQuotePrice.pickupMethodId);
			dsCalculationCriteria.setFieldValue('goodsTypeId',currQuotePrice.goodsTypeId);
			dsCalculationCriteria.setFieldValue('transportTypeId',currQuotePrice.transportTypeId);
			dsCalculationCriteria.setFieldValue('calFeeMode',currQuotePrice.calFeeMode);
			dsCalculationCriteria.setFieldValue('shippingMethodId',currQuotePrice.shippingMethodId);
			dsCalculationCriteria.setFieldValue('isBackBill',currQuotePrice.isBackBill);
			dsCalculationCriteria.setFieldValue('isPaymentCollect',currQuotePrice.isPaymentCollect);
			dsCalculationCriteria.setFieldValue('quoteType',currQuotePrice.quoteType);
		}
		
	});
	
	function setDefualtValue(){
		DataSet.dsCalculationCriteria.setFieldValue("branchCode",user.branchCode);
		DataSet.dsCalculationCriteria.setFieldValue("calFeeMode",1);
	}
	
	/**
	 * 事件组
	 */
	var events = {
		cancel : function(){
			dsCalculationCriteria.cancel();
			setDefualtValue();
		},
		calc : function(){
			if(dsCalculationCriteria.confirm()){
				$("#calcResult").val("");
					bizutils.queryFormula(dsCalculationCriteria.getRecord(),function(formulas){
						//定义一个公式的数组 
						var formulaArr = new Array();
						//定义取重方式
						var getValueMode="";
						for(var i=0;i<formulas.length;i++){
							var formula = formulas[i];
							//判断计费类型
							var calFeeMode = dsCalculationCriteria.getFieldValue("calFeeMode");
							var paramNum="";
							if(calFeeMode == '1'){
								paramNum = dsCalculationCriteria.getFieldValue('weight');
								getValueMode = formula.getValueMode;//获取公式的取重方式
								paramNum = bizutils.changeGetValueMode(getValueMode,paramNum);	//按取重方式重算重量
							}else if(calFeeMode == '2'){
								paramNum = dsCalculationCriteria.getFieldValue('volume');
							}else if(calFeeMode == '3'){
								paramNum = dsCalculationCriteria.getFieldValue('counts');
							}
							if(!paramNum){	//计算的param不为空，才进行操作
								var msg = "";
								if(calFeeMode == '1'){
									msg = "计费方式为重量时，重量不能为空";
								}else if(calFeeMode == '2'){
									msg = "计费方式为体积时，体积不能为空";
								}else if(calFeeMode == '3'){
									msg = "计费方式为件数时，件数不能为空！";
								}
								Clui.alert(msg,null,"warning");
								return ;
							}
							if(bizutils.filterFormula(formula.paraRange,paramNum)){
								formulaArr.push(formula);
							}	
						}
						//等到公式后，进行处理，当且仅当只有一个公式的时候才进行计算
						var weight = dsCalculationCriteria.getFieldValue('weight');
						var volume = dsCalculationCriteria.getFieldValue('volume');
						var counts = dsCalculationCriteria.getFieldValue('counts');
						if(formulaArr.length == 0){
							Clui.alert("没有对应的试算公式，请修改试算条件！",null,"warning");
						}else if (formulaArr.length > 1){
	//						var isBackBill = dsCalculationCriteria.getFieldValue('isBackBill');
	//						var isPaymentCollect = dsCalculationCriteria.getFieldValue('isPaymentCollect');
	//						var resultObj = bizutils.optFormula(formulaArr,isBackBill,isPaymentCollect);
	//						//将计算结果添加到input框
	//						var result = bizutils.calcResult(resultObj.calFormula,resultObj.minimumCharge,resultObj.getValueMode,weight,volume,counts);
	//						$("#calcResult").val(result + "	【计算采用：" + resultObj.quoteName+ " 报价】");
							Clui.alert("存在多个试算公式，请修改试算条件！",null,"warning");
						}else if(formulaArr.length == 1){
							var calFormula = formulaArr[0].calFormula;
							var result = bizutils.calcResult(calFormula, formulaArr[0].minimumCharge,formulaArr[0].getValueMode,weight,volume,counts);
							$("#calcResult").val(result + "	【计算采用：" + formulaArr[0].quoteName+ " 报价】");	//将计算结果添加到input框
						}
					});
			}
		}
	};
	
	var actions =  [
    	{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'trycalc_edit'},
    	{selector: '#btnCalc', evt:'click', func:events.calc, actionCode: 'trycalc_edit'}
    ];
	BizCommonUtils.createAction('d_trycalculation_menu', actions);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		top.globalModule.pageDone(menuId);
		
		// 自动定位到输入框
		dsCalculationCriteria.focusEditControl('customer');
	});
	//---------------------------------------
});