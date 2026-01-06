/**
 * Title: 费用报价试算
 * Author: wolf.lang
 * Date: 2015-04-03
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		DataSet = require("./trycalculation-ds");
	
	// 获取数据集
	var dsCalculationCriteria;
	
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
		
		dsCalculationCriteria = DataSet.dsCalculationCriteria;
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
		
		if(window.parent && window.parent.getCurrentQuotePrice) {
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
	
	
	/**
	 * 事件组
	 */
	var events = {
		cancel : function(){
			dsCalculationCriteria.cancel();
		},
		calc : function(){
			dsCalculationCriteria.query(dsCalculationCriteria.getRecord()).done(function(data){
				var formulas = data.extraInfo.formulas;
				//定义一个公式的数组 
				var formulaArr = new Array();
				for(var i=0;i<formulas.length;i++){
					var formula = formulas[i];
					//判断计费类型
					var calFeeMode = dsCalculationCriteria.getFieldValue("calFeeMode");
					var paramNum="";
					if(calFeeMode == '1'){
						paramNum = dsCalculationCriteria.getFieldValue('weight');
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
						Clui.alert(msg);
						return ;
					}
					
					if(filterFormula(formula.paraRange,paramNum)){
						formulaArr.push(formula.calFormula);
					}	
				}
				//等到公式后，进行处理，当且仅当只有一个公式的时候才进行计算
				if(formulaArr.length == 0){
					Clui.alert("没有对应的试算公式，请修改试算条件！");
				}else if (formulaArr.length > 1){
					Clui.alert("存在多个试算公式，请修改试算条件！");
				}else if(formulaArr.length == 1){
					var calFormula = formulaArr[0];
					calFormula = calFormula.toUpperCase();	//全部转换为大写
					
					if(calFormula.indexOf("W") != -1){	//存在重量，则重量的计算值必须有值
						var weight = dsCalculationCriteria.getFieldValue("weight");
						if(!weight){	//没有重量值，弹出提示，无法计算
							Clui.alert("计算公式为 ："+calFormula+" 请输入重量参数");
							return;
						}
						calFormula = calFormula.replace(new RegExp('W','ig'),weight);	//全文替换公式中的W
					}
					
					if(calFormula.indexOf("V") != -1){	//存在体积，则体积的计算值必须有值
						var volume = dsCalculationCriteria.getFieldValue("volume");
						if(!volume){	//没有体积值，弹出提示，无法计算
							Clui.alert("计算公式为 ："+calFormula+" 请输入体积参数");
							return;
						}
						calFormula = calFormula.replace(new RegExp('V','ig'),volume);	//全文替换公式中的V
					}
					
					if(calFormula.indexOf("C") != -1){	//存在件数，则件数的计算值必须有值
						var counts = dsCalculationCriteria.getFieldValue("counts");
						if(!counts){	//没有件数值，弹出提示，无法计算
							Clui.alert("计算公式为 ："+calFormula+" 请输入件数参数");
							return;
						}
						calFormula = calFormula.replace(new RegExp('C','ig'),counts);	//全文替换公式中的C
					}
					$("#calcResult").val(eval(calFormula));	//将计算结果添加到input框
				}
			});
		}
	};
	
	var filterFormula = function(paramRange,paramStr){
		
		paramRange = paramRange.replace(new RegExp("&lt;","ig"),"<");	//将转义字符替换
		
		var index=new Array();	//记录 <或<= 出现的下标，用于对paramRange的切分。根据约定，数组中应该有两个元素。

		for(var i=0;i<paramRange.length;i++){//遍历参数范围的字符串
			var opt = paramRange.charAt(i);
			if(opt == "<"){
				if(paramRange.charAt(i+1) == "="){//判断是单独的<号还是<=号
					i++;		
				}
				index.push(i);	//将下标记录到数组中
			}
		}
		//获得左右边界截取位子的下标
		var leftIndex = index[0];
		var rightIndex = index[1];
		
		var leftBorder = paramRange.substring(0,leftIndex);	//截取得到左右边界的值
		var rightBorder = paramRange.substring(rightIndex+1);

		var paramNum = parseFloat(paramStr);	//将字符串转换为float 再进行比较。如果直接比较会有问题。
		var leftBorderNum = parseFloat(leftBorder);
		var rightBorderNum = parseFloat(rightBorder);
		
		if(paramRange.charAt(leftIndex) == "="){	//说明是<= 否则为<
			if(leftBorderNum > paramNum){
				return false;
			}
		}else{
			if(leftBorderNum >= paramNum){
				return false;
			}
		}
		if(paramRange.charAt(rightIndex) == "="){	//说明是<= 否则为<
			if(paramNum > rightBorderNum){
				return false;
			}
		}else{
			if(paramNum >= rightBorderNum){
				return false;
			}
		}
		return true;
	}
	
	var eventMap = {
		"#btnCancel click" : events.cancel,
		"#btnCalc click" : events.calc
	};
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	
	
	// 展示jslet控件效果
	jslet.ui.install(null,top.globalModule.pageDone);
	
});