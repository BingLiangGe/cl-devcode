/**
 * Title: tms业务使用到的公共方法
 * Author: honger.zheng
 * Date: 2015-01-16
 */
define(function(require,exports,module){
	var $ = require('$'),
	Utils = require("common").utils,
	bizCache = require("bizcommon").bizcache,
	Clui = require("clui");
	
	var user = Utils.getUser();
	
	//存放所有的网点信息，用于后面查询中心网点
	var branchList;
	bizCache.queryData("pub_branch").done(function(data){
		branchList = data;
	});
	module.exports = {
/* 
   	  计算费用的方法，使用范围：1-客户运费报价；2-中转费用报价；3-派件费用报价
   	  传入参数(字符串、数字都可以) params 例如： 
   	  var params = {
   	  		"branchCode" : "",	//网点编号
   	   		"calFeeMode" : "",		//计费方式(必填，否则无法计算)
   	   		"goodsTypeId" : "",		//货物类型
   	   		"isPaymentCollect" : "",	//是否到付	1:是 0：不是 
   	   		"isBackBill" : "",		//是否回单	1:是 0：不是
   	   		"pickupMethodId" : "",	//收货方式
   	   		"quoteType" : "",	//报价类型 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价 (必填)
   	   		"shippingMethodId" : "",	//送货方式
   	   		"transportTypeId" : "",	//运输方式
   	   		"weight" : "",	//重量(当选择对应的计费方式的时候，对应的计算值不能为空)
   	   		"volume" : "",	//体积
   	   		"counts" : "",	//件数
   	   		"customer" : "",	//运单中寄件客户的id
   	   		"destination" : "", //目的地 code
   	   		"senderBranch" : "", //寄件网点 code (必填)
   	   		"showAlert" : boolean,	//是否需要弹框提示，如果不传参数，则默认为true
   	   		"showLog" : boolean, //是否需要打印过滤公式的日志，如果不传参数，则默认为false
   	  },
   	  callBack 回调函数，
   	  recno 在循环中记录下标，避免异步引起的结果顺序混乱
   	调用实例：
  		页面引入	
  		bizUtils = require("bizutils");
		调用demo
		bizUtils.calFee(params,function(result){
			//result 为计算的结果（保留两位小数），如果计算有误，返回0。
		});
*/
		calFee : function(params,callBack,recno){
			var self = this;
    		var result;
    		//是否需要弹框提示
    		var showAlert = true;
    		//默认为是
    		if(params != undefined && params != null) {
	    		showAlert = params.showAlert;
	    		if(showAlert == undefined || showAlert == null) {
	    			showAlert = true;
	    		}
			}
    		//是否需要打印过滤公式的日志(默认为是)
    		params.showLog = true;
//    		var showLog = params.showLog;
//    		if(showLog == undefined || showLog == null || showLog == "") {
//    			params.showLog = true;
//			}
    		
	   		var queryParams = params;
	   		self.queryFormula(params,function(data){
	   			if(data.length == 0){
	   				return callBack(0,"没有对应的计算公式，请修改计算条件！",recno);
	   			}
	   			var formulaArr = new Array();
   				var weight = queryParams.weight;
   				var volume = queryParams.volume;
   				var counts = queryParams.counts;
   				for(var i=0;i<data.length;i++){
   					var formula = data[i];
   					//判断计费类型
   					var calFeeMode = queryParams["calFeeMode"];
   					if(!calFeeMode){
   						if(showAlert) {
   							Clui.alert("必须有计费类型",null,"warning");
   						}
   						return callBack(0,"必须有计费类型",recno);
   					}
   					var paramNum="";
   					if(calFeeMode == '1'){
   						paramNum = weight;
   					}else if(calFeeMode == '2'){
   						paramNum = volume;
   					}else if(calFeeMode == '3'){
   						paramNum = counts;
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
   						if(showAlert) {
   							Clui.alert(msg,null,"warning");
   						}
   						return callBack(0,msg,recno);
   					}
   					
   					if(self.filterFormula(formula.paraRange,paramNum)){
   						formulaArr.push(formula);
   					}	
   				}
   				//得到公式后，进行处理，当且仅当只有一个公式的时候才进行计算
   				if(formulaArr.length == 0){
   					if(showAlert) {
   						Clui.alert("没有对应的计算公式符合参数范围，请修改计算条件！",null,"warning");
   					}
   					return callBack(0,"没有对应的计算公式符合参数范围，请修改计算条件！",recno);
   				}else if(formulaArr.length == 1){
   					var resultObj = self.optFormula(formulaArr, params.isBackBill, params.isPaymentCollect);
						result = self.calcResult(resultObj.calFormula,resultObj.minimumCharge,resultObj.getValueMode,weight,volume,counts,showAlert);
   				}else if(formulaArr.length > 1){
   					if(showAlert) {
   						Clui.alert("存在多条计算公式，请修改计算条件！",null,"warning");
   					}
   					return callBack(0,"存在多条计算公式，请修改计算条件！", recno);
   				}
   				if(typeof callBack == "function"){
   					if(result) {
   						callBack(Number(result.toFixed(2)),"",recno);
   					}else{
   						callBack(0,"计算失败，请联系管理员",recno);
   					}
   				}
	   		});
	   	},
	   	
	   	calcResult : function(calFormula,minimumCharge,getValueMode,weight,volume,counts,showAlert){
			calFormula = calFormula.toLowerCase();	//全部转换为小写
			
			if(calFormula.indexOf("w") != -1){	//存在重量，则重量的计算值必须有值
				if(!weight){	//没有重量值，弹出提示，无法计算
					if(showAlert){
						Clui.alert("计算公式为 ："+calFormula+" 请输入重量参数",null,"warning");
					}
					return;
				}
				weight = this.changeGetValueMode(getValueMode,weight);	//按取重方式重算重量
				calFormula = calFormula.replace(new RegExp('w','ig'),weight);	//全文替换公式中的W
			}
			
			if(calFormula.indexOf("v") != -1){	//存在体积，则体积的计算值必须有值
				if(!volume){	//没有体积值，弹出提示，无法计算
					if(showAlert){
						Clui.alert("计算公式为 ："+calFormula+" 请输入体积参数",null,"warning");
					}
					return;
				}
				calFormula = calFormula.replace(new RegExp('v','ig'),volume);	//全文替换公式中的V
			}
			
			if(calFormula.indexOf("c") != -1 && calFormula.charAt(calFormula.indexOf("c")+1) != "e" && calFormula.charAt(calFormula.indexOf("c")-1) != "n"){	//存在件数，则件数的计算值必须有值
				if(!counts){	//没有件数值，弹出提示，无法计算
					if(showAlert){
						Clui.alert("计算公式为 ："+calFormula+" 请输入件数参数",null,"warning");
					}
					return;
				}
				calFormula = calFormula.replace(new RegExp('c','ig'),counts);	//全文替换公式中的C
			}

			if(calFormula.indexOf("ceil") != -1){
				calFormula = calFormula.replace(new RegExp('ceil','ig'),"Math.ceil");
			}
			
			if(calFormula.indexOf("trunc") != -1){
				calFormula = calFormula.replace(new RegExp('trunc','ig'),"Math.trunc");
			}
			
			if(calFormula.indexOf("round") != -1){
				calFormula = calFormula.replace(new RegExp('round','ig'),"Math.round");
			}
			
			if(calFormula.indexOf("mod") != -1){
				calFormula = calFormula.replace(new RegExp('mod','ig'),"Utils.mod");
			}
			
			var minNum = minimumCharge;
			if(minNum){
				minNum = parseFloat(minNum.toFixed(2));
			}
			var result = eval(calFormula);
			if(result){
				result = parseFloat(result.toFixed(2));
			}
			if((minNum || minNum==0) && (result || result==0) && result < minNum){
				result = minNum;
			}
			return result;
		},
	   	//按照参数范围过滤不符合的公式
	   	filterFormula : function(paramRange,paramStr){
			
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
		},
		
		//按照优先级选择对应的公式
		optFormula : function(formulaArr,isBackBill,isPaymentCollect){
			var calFormula = formulaArr[0].calFormula;	//默认为第一个公式，因为公式在后台已经按照时间倒序排列了
			var minimumCharge = formulaArr[0].minimumCharge;
			var getValueMode = formulaArr[0].getValueMode;
			var quoteName = formulaArr[0].quoteName;
			
			var customerInFormulaArr = [];	//过滤出有客户组的公式
			var customerNotInFormulaArr = [];	//过滤出有没有客户组的公式
			for(var i=0,len=formulaArr.length; i<len; i++){
				if(formulaArr[i].customerGroup){	//如果有客户组，就优先选择客户组的公式
					customerInFormulaArr.push(formulaArr[i]);
				}else{
					customerNotInFormulaArr.push(formulaArr[i]);
				}
			}
			
			if(customerInFormulaArr.length>0){	//存在客户组，就在这里面找
				calFormula = customerInFormulaArr[0].calFormula;
				minimumCharge = customerInFormulaArr[0].minimumCharge;
				getValueMode = customerInFormulaArr[0].getValueMode;
				quoteName = customerInFormulaArr[0].quoteName;
				if(!isBackBill && !isPaymentCollect){	//代收货款 回单都没有勾选，直接按照客户组进行公式选择
					if(customerInFormulaArr.length>0){
						calFormula = customerInFormulaArr[0].calFormula;
						minimumCharge = customerInFormulaArr[0].minimumCharge;
						getValueMode = customerInFormulaArr[0].getValueMode;
						quoteName = customerInFormulaArr[0].quoteName;
					}
				}else if(isBackBill && isPaymentCollect){	//代收货款 回单都勾选，优先选择这两个值为1的公式
					if(customerInFormulaArr.length>0){	//说明有客户组的公式，优先在这里面选择
						var flag = 1;
						for(var i=0,len=customerInFormulaArr.length; i<len; i++){
							if(customerInFormulaArr[i].isBackBill && customerInFormulaArr[i].isPaymentCollect){	//选择两个都勾选的数据
								calFormula = customerInFormulaArr[i].calFormula;
								minimumCharge = customerInFormulaArr[i].minimumCharge;
								getValueMode = customerInFormulaArr[i].getValueMode;
								quoteName = customerInFormulaArr[i].quoteName;
								flag = 0;
								break;
							}
						}
						if(flag == 1){	//没找到勾选两个的数据
							for(var i=0,len=customerInFormulaArr.length; i<len; i++){
								if(customerInFormulaArr[i].isBackBill || customerInFormulaArr[i].isPaymentCollect){	//选择勾选一个的数据
									calFormula = customerInFormulaArr[i].calFormula;
									minimumCharge = customerInFormulaArr[i].minimumCharge;
									getValueMode = customerInFormulaArr[i].getValueMode;
									quoteName = customerInFormulaArr[i].quoteName;
									break;
								}
							}
						}
					}
				}else{	//有一个值勾选了
					if(customerInFormulaArr.length>0){	//说明有客户组的公式，优先在这里面选择
						if(isBackBill == "1"){
							for(var i=0,len=customerInFormulaArr.length; i<len; i++){
								if(customerInFormulaArr[i].isBackBill == isBackBill){
									calFormula = customerInFormulaArr[i].calFormula;
									minimumCharge = customerInFormulaArr[i].minimumCharge;
									getValueMode = customerInFormulaArr[i].getValueMode;
									quoteName = customerInFormulaArr[i].quoteName;
									break;
								}
							}
						}
						if(isPaymentCollect == "1"){
							for(var i=0,len=customerInFormulaArr.length; i<len; i++){
								if(customerInFormulaArr[i].isPaymentCollect == isPaymentCollect){
									calFormula = customerInFormulaArr[i].calFormula;
									minimumCharge = customerInFormulaArr[i].minimumCharge;
									getValueMode = customerInFormulaArr[i].getValueMode;
									quoteName = customerInFormulaArr[i].quoteName;
									break;
								}
							}
						}
					}
				}
			}else if(customerNotInFormulaArr.length>0){
				calFormula = customerNotInFormulaArr[0].calFormula;
				minimumCharge = customerNotInFormulaArr[0].minimumCharge;
				getValueMode = customerNotInFormulaArr[0].getValueMode;
				quoteName = customerNotInFormulaArr[0].quoteName;
				if(!isBackBill && !isPaymentCollect){	//代收货款 回单都没有勾选，直接按照客户组进行公式选择
					if(customerInFormulaArr.length>0){
						calFormula = customerNotInFormulaArr[0].calFormula;
						minimumCharge = customerNotInFormulaArr[0].minimumCharge;
						getValueMode = customerNotInFormulaArr[0].getValueMode;
						quoteName = customerNotInFormulaArr[0].quoteName;
					}
				}else if(isBackBill && isPaymentCollect){	//代收货款 回单都勾选，优先选择这两个值为1的公式
					if(customerNotInFormulaArr.length>0){	//说明有客户组的公式，优先在这里面选择
						var flag = 1;
						for(var i=0,len=customerNotInFormulaArr.length; i<len; i++){
							if(customerNotInFormulaArr[i].isBackBill && customerNotInFormulaArr[i].isPaymentCollect){//选择两个都勾选的数据
								calFormula = customerNotInFormulaArr[i].calFormula;
								minimumCharge = customerNotInFormulaArr[i].minimumCharge;
								getValueMode = customerNotInFormulaArr[i].getValueMode;
								quoteName = customerNotInFormulaArr[i].quoteName;
								flag = 0;
								break;
							}
						}
						if(flag == 1){	//没找到勾选两个的数据
							for(var i=0,len=customerNotInFormulaArr.length; i<len; i++){
								if(customerNotInFormulaArr[i].isBackBill || customerNotInFormulaArr[i].isPaymentCollect){//选择勾选一个的数据
									calFormula = customerNotInFormulaArr[i].calFormula;
									minimumCharge = customerNotInFormulaArr[i].minimumCharge;
									getValueMode = customerNotInFormulaArr[i].getValueMode;
									quoteName = customerNotInFormulaArr[i].quoteName;
									break;
								}
							}
						}
					}
				}else{	//有一个值勾选了
					if(customerNotInFormulaArr.length>0){	//说明有客户组的公式，优先在这里面选择
						if(isBackBill == "1"){
							for(var i=0,len=customerNotInFormulaArr.length; i<len; i++){
								if(customerNotInFormulaArr[i].isBackBill == isBackBill){
									calFormula = customerNotInFormulaArr[i].calFormula;
									minimumCharge = customerNotInFormulaArr[i].minimumCharge;
									getValueMode = customerNotInFormulaArr[i].getValueMode;
									quoteName = customerNotInFormulaArr[i].quoteName;
									break;
								}
							}
						}
						if(isPaymentCollect == "1"){
							for(var i=0,len=customerNotInFormulaArr.length; i<len; i++){
								if(customerNotInFormulaArr[i].isPaymentCollect == isPaymentCollect){
									calFormula = customerNotInFormulaArr[i].calFormula;
									minimumCharge = customerNotInFormulaArr[i].minimumCharge;
									getValueMode = customerNotInFormulaArr[i].getValueMode;
									quoteName = customerNotInFormulaArr[i].quoteName;
									break;
								}
							}
						}
					}
				}
			}
			var resultObj = {};
			resultObj.calFormula = calFormula;
			resultObj.minimumCharge = minimumCharge;
			resultObj.getValueMode = getValueMode;
			resultObj.quoteName = quoteName;
			return resultObj;
 		},
		//'1':'实重','2':'进位','3':'取整','4':'四舍五入','5':'0.5进位'
		changeGetValueMode : function (getValueMode,weight){
			if(!getValueMode || !weight){
				return "";
			}
			if(getValueMode == "1"){
				return weight;
			}else if(getValueMode == "2"){
				return Math.ceil(weight);
			}else if(getValueMode == "3"){
				return Math.floor(weight);
			}else if(getValueMode == "4"){
				return Math.round(weight);
			}else if(getValueMode == "5"){
				var temp =Math.round(weight);
				return temp >= weight ? temp : temp+0.5;
			}
		},
		/*
		  	计算手续费
		  	参数说明：
		  		value : 如果是保费就是货物价值的值(必填)
		  		type : ('CL4':'保费','CL5':'到付手续费','CL6':'货款手续费')取CODE
		  		senderBranchCode : 寄件网点CODE
		  		callBack : 回调函数
		  	调用实例：
		  		页面引入业务utils包	bizutils = require("bizutils")
				调用参数传递参数	bizutils.calServiceFee("111","CL4",'0755',function(result){  doSomething..... });
		 */
		calServiceFee : function(value,type,senderBranchCode,callBack){
			if(!value){
				Clui.show("请输入需要计算的原始数值");
				return ;
			}
			if(!type){
				Clui.show("请输入费用类型(货款 或者 保费)");
				return;
			}
    		var result = "";
    		var rate = "";
    		var _this = this;
    		var _senderBranchCenter;
    		bizCache.queryData("pub_servicefee").done(function(data){
    			if(data){
    				bizCache.queryData("pub_branch").done(function(branchData){
    			    	if(branchData){
    			    		var currentBranch;
    			    		$.each(branchData, function(key, value){
    			    			if(value.branchCode == senderBranchCode){
    			    				currentBranch = value;
    			    			}
    			    		})
    			    		//获取用户所在中心网点
    			    		_senderBranchCenter = _this.recursionQueryCenterBranch(branchData, currentBranch);
    			    	}
    			    	if(_senderBranchCenter){
    			    		for(var i=0,len=data.length; i<len; i++){
            					if(_senderBranchCenter.branchCode == data[i].branchCode && user.tenantId == data[i].tenantId && type == data[i].feeCode){
            						rate = data[i].rate;
            						break;
            					}
            				}
    			    	}
        				if(!rate){
        					Clui.alert("当前网点所在的财务中心无费率记录，请联系财务中心维护费率信息！",null,"warning");
    	   					return;
        				}else{
        					rate = parseFloat(rate);
        	   				var num = parseFloat(value);
        	   				if(rate && num){
        	   					result = rate * num;
        	   				}
        	   				if(result != "") {
        	   				  if(typeof callBack == "function"){
        	   					callBack(Number(result.toFixed(2)));
        	   				  } 
        	   		   		}else{
        	   		   			return "";
        	   		   		}
        				}
    				});
    			}else{
    				Clui.alert("缓存加载数据失败，请联系管理员！",null,"warning");
   					return;
    			}
    		});
		},
		
		// 递归查找用户所在网点的中心网点
		recursionQueryCenterBranch : function (data, currentBranch){
			//1. 如果当前网点为空就跳出递归，返回空
			if(!currentBranch){
				return null;
			}
			//2. 如果当前网点就是中心，就返回本身
			if(currentBranch.branchType == 2
			   || currentBranch.branchType == 1){
				return currentBranch;
			}else{
			//2. 当前网点不是中心就递归查询父级网点，直到父级网点是中心网点，就返回
				var parentBranch;
				$.each(data, function(key, value){
					if(value.branchCode == currentBranch.parentBranch){
						parentBranch = value;
					}
				})
				return this.recursionQueryCenterBranch(data, parentBranch)
			}
		},
		
		//在缓存中查询公式
		queryFormula : function(params,callBack){
			var showLog = params.showLog;
			var tenantId = user.tenantId;
			var branchCode = user.branchCode;
			if(params.senderBranch){	//寄件网点不为空，就取寄件网点。（因为可能存在上级网点带路的情况，所以要加此判断）
	   			branchCode = params.senderBranch;
	   		}
			var _this = this;
			
			if(params.quoteType == 2 || params.quoteType ==3){	//中转费和派件费要根据寄件网点所在的中心网点过滤公式
				var branch;
				//找到当前网点的对象
				for(var i=0,len=branchList.length; i<len; i++){
					branch = branchList[i];
					if(branchCode == branch.branchCode){
						break;
					}
				}
				if(branch.isSettlementCenter == 0){
					branchCode = branch.settlementCenter;
				}
			}
			
			bizCache.queryData("fin_quoteprice").done(function(quoteprice){
	   			if(quoteprice){
	   				bizCache.queryData("fin_quotepricedetail").done(function(quotepricedetail){
	   					if(quotepricedetail){
	   						var allFormula = [];
	   						var resultFormula = [];
	   						//先做left join操作
	   						var nowTime = new Date();
	   						for(var i=0,len=quoteprice.length; i<len; i++){
	   							var startTime = quoteprice[i].startTime;
	   							var endTime = quoteprice[i].endTime;
	   							var startDate = new Date(startTime.toString().replace(/-/g,"/"));
	   							var endDate = new Date(endTime.toString().replace(/-/g,"/"));
	   							
	   							if(startDate > nowTime || endDate < nowTime){	//验证有效时间
	   								continue;
	   							}
   								if(quoteprice[i].tenantId == tenantId && quoteprice[i].branchCode == branchCode){	//过滤出当前租户和寄件网点的数据
		   							for(var j=0,len1=quotepricedetail.length; j<len1; j++){
		   								if(quoteprice[i].quoteId == quotepricedetail[j].quoteId && quoteprice[i].tenantId == quotepricedetail[j].tenantId){
		   									//主表信息给一个临时对象
		   									var tempObj = $.extend({}, quoteprice[i]); 
		   									//将子表信息加入到临时对象
		   									tempObj.calFormula = quotepricedetail[j].calFormula;
		   									tempObj.paraRange = quotepricedetail[j].paraRange;
		   									
		   									//将连接好的数据加入到所有公式的数组中去
		   									allFormula.push(tempObj);
		   								}
		   							}
	   							}
	   						}
	   						if(showLog){
	   							console.log("试算调试start------------------------------------------------------------------------");
	   							console.log("从缓存中取出的所有公式");
	   							console.log(allFormula);
	   						}
	   						for(var i=0,len=allFormula.length; i<len; i++){	//遍历所有的公式，按照params参数进行筛选
	   							var formula = allFormula[i];
	   							if(!formula.paraRange || !formula.calFormula){	//公式和参数范围不能为空
	   								if(showLog){
		   								console.log(formula);
		   								console.log("因为或参数范围为空而被过滤");
	   								}
	   								continue;
	   							}
	   							var now = new Date();
	   							if(formula.startTime > now || now > formula.endTime){	//验证公式的有效时间
	   								if(showLog){
		   								console.log(formula);
		   								console.log("因为有效时间被过滤");
	   								}
	   								continue;
	   							}
	   							if(params.calFeeMode){	//如果计费方式不为空,只能选择 传入的计费方式的值和计费方式为空的值
	   								if(formula.calFeeMode && formula.calFeeMode != params.calFeeMode){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为计费方式（calFeeMode）被过滤，传入值为: " + params.calFeeMode);
		   								}
	   									continue;
	   								}
	   							}
	   							if(params.goodsTypeId){
	   								if(formula.goodsTypeId && formula.goodsTypeId != params.goodsTypeId){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为货物类型（goodsTypeId）被过滤，传入值为: "+params.goodsTypeId);
		   								}
	   									continue;
	   								}
	   							}
	   						    if(params.pickupMethodId){
	   								if(formula.pickupMethodId && formula.pickupMethodId != params.pickupMethodId){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为收货方式（pickupMethodId）被过滤，传入值为: "+params.pickupMethodId);
		   								}
	   									continue;
	   								}
	   							}
	   						    if(params.quoteType){
	   								if(formula.quoteType && formula.quoteType != params.quoteType){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为报价类型（quoteType）被过滤，传入值为: "+params.quoteType);
		   								}
	   									continue;
	   								}
	   							}
	   						 	if(params.shippingMethodId){
	   								if(formula.shippingMethodId && formula.shippingMethodId != params.shippingMethodId){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为送货方式（shippingMethodId）被过滤，传入值为: "+params.shippingMethodId);
		   								}
	   									continue;
	   								}
   								}
	   							if(params.transportTypeId){
	   								if(formula.transportTypeId && formula.transportTypeId != params.transportTypeId){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为运输方式（transportTypeId）被过滤，传入值为: "+params.transportTypeId);
		   								}
	   									continue;
	   								}
	   							}
	   							
	   							if(params.isPaymentCollect != '1'){
	   								if(formula.isPaymentCollect && formula.isPaymentCollect == '1'){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为是否到付（isPaymentCollect）被过滤，传入值为: "+params.isPaymentCollect);
		   								}
	   									continue;
	   								}
	   							}
	   							if(params.isBackBill != '1'){
	   								if(formula.isBackBill && formula.isBackBill == '1'){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为是否回单（isBackBill）被过滤，传入值为: "+params.isBackBill);
		   								}
	   									continue;
	   								}
	   							}
	   							
	   							var customerGroup = [];
	   							if(formula.customerGroup){
	   								customerGroup = formula.customerGroup.split(",");
	   							}
	   							if(params.customer){
	   								var flag = 0;
	   								for(var j=0,len1=customerGroup.length; j<len1; j++){
	   									if(customerGroup[j] == params.customer){	//说明该客户组包含这个客户
	   										flag = 1;
	   									}
	   								}
	   								if(flag == 0 && customerGroup.length > 0){	//如果客户组有数据，但是又没匹配到就过滤掉这条数据
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为存在包含传入客户的公式，但是这条公式不包含传入的客户所以过滤这条公式，传入值为: "+params.customer);
		   								}
	   									continue;
	   								}
	   							}else{	//客户为空，就只能找 客户组为空的公式
	   								if(customerGroup.length > 0){	//没有客户，就不考虑有客户组的公式
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为客户为空，就只能找 客户组为空的公式，所以过滤这条公式，传入值为: "+params.customer);
		   								}
	   									continue;
	   								}
	   							}
	   							
	   							var destinationRegion = [];
	   							if(formula.destinationRegion){
	   								destinationRegion = formula.destinationRegion.split(",");
	   							}
	   							if(params.destination){
	   								var flag = 0;
	   								for(var j=0,len1=destinationRegion.length; j<len1; j++){
	   									if(destinationRegion[j] == params.destination){
	   										flag = 1;
	   									}
	   								}
	   								if(flag == 0 && destinationRegion.length > 0){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为存在包含传入目的地的公式，但是这条公式不包含传入的目的地所以过滤这条公式，传入值为: "+params.destination);
		   								}
	   									continue;
	   								}
	   							}else{	//目的地为空，就只能找 目的地为空的公式
	   								if(destinationRegion.length > 0){	//没有目的地，就不考虑有目的地的公式
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为传入的目的地为空，就只能找目的地为空的公式，所以过滤这条公式，传入值为: "+params.destination);
		   								}
	   									continue;
	   								}
	   							}
	   							
	   							var senderRegion = [];
	   							if(formula.senderRegion){
	   								senderRegion = formula.senderRegion.split(",");
	   							}
	   							if(params.senderBranch){
	   								var flag = 0;
	   								for(var j=0,len1=senderRegion.length; j<len1; j++){
	   									if(senderRegion[j] == params.senderBranch){
	   										flag = 1;
	   									}
	   								}
	   								if(flag == 0 && senderRegion.length > 0){
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为存在包含传入寄件地的公式，但是这条公式不包含传入的寄件地所以过滤这条公式，传入值为: "+params.senderBranch);
		   								}
	   									continue;
	   								}
	   							}else{	//客户为空，就只能找 客户组为空的公式
	   								if(senderRegion.length > 0){	//没有客户，就不考虑有客户组的公式
	   									if(showLog){
			   								console.log(formula);
			   								console.log("因为传入的寄件地为空，就只能找寄件地为空的公式，所以过滤这条公式，传入值为: "+params.senderBranch);
		   								}
	   									continue;
	   								}
	   							}
	   							resultFormula.push(formula);
	   						}
	   						if(typeof callBack == "function"){
	   							if(showLog){
	   								console.log("找到的所有公式如下");
		   							console.log(resultFormula);
		   							console.log("试算调试end================================================");
		   						}
	   							callBack(resultFormula);
	   						} 
	   					}
	   				});
	   			}
	   		});
		}
 	};
});