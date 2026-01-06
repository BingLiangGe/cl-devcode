/***
 * 
 * Date 2015-5-15 
 * Author: abin.ge
 * Title: 下架确认清单 -.js
 */

define(function(require,exports,module){
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	Clui = require('clui'),
	tabFldCfg=[],
	data=[],
	Utils =require('common').utils;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	DataSet = require('./barcodeprinting-ds')
	var bocode = Utils.request("bocode");
	var menuId = Utils.request('menuId');
	//获取条码打印查询条件数据集
	var dsBarCodePrintCriter = DataSet.dsBarCodePrintCriter;
	
	//获取条码打印表格数据集
	var dsBarCodePrint = DataSet.dsBarCodePrint;
	
	
	// 查询条件
	dsBarCodePrintCriter.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	  //初始化条码打印查询数据
	dsBarCodePrint.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	dsBarCodePrint.queryUrl('/cl-wms/barcodeprint/find.do');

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
	dsBarCodePrintCriter.setFieldValue('orderDate', datestart, 0);
	dsBarCodePrintCriter.setFieldValue('orderDate',dateend, 1);
	
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
	//增加入库订单审核明细链接
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '明细';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		showGoodsDetailWin();
        	}, 1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	
	//条码打印结果数据集
	barCodePrintTableCfg = { type:'DBTable',dataset:'dsBarCodePrint',onlySpecifiedCol: true ,hasSelectCol:true,fixedCols:0,  hasSeqCol:true,
           columns: [
                      {cellRender:  
                      commandCellRender, width:100, label:'操作'},
                      { field: "orderCode" },
                      { field: "customerId" },
                      { field: "totalQuantity" },
                      { field: "totalVolume" },
                      { field: "state" },
                      { field: "orderDate" },
                      { field: "remark" },
                      ]
    };
	   //判断订单号是否超过了500行
	   var skipTextareaChange = false;
	   dsBarCodePrintCriter.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "orderCode") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsBarCodePrintCriter,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   };
	    });
	 //事件组
	 var events = {
	  			   //查询
	  			   btnSearch:function(e){
	  					if(dsBarCodePrintCriter.getFieldValue('orderCode') != null){
	  						dsBarCodePrint.query({orderCode: dsBarCodePrintCriter.getFieldValue('orderCode') ,state: 1}).done(function(result){
	  							if(result){
	  								dsBarCodePrint.dataList(result.main);
	  							}
	  						});
	  					}else {
	  						var timeStart = dsBarCodePrintCriter.getFieldValue('orderDate',0).getTime();
	  						var timeEnd = dsBarCodePrintCriter.getFieldValue('orderDate',1).getTime();
	  						if(timeEnd < timeStart){
	  							Clui.show('查询的开始时间不能大于结束时间');
	  							return false;
	  						}
	  						if((timeEnd - timeStart)/(1000*60*60*24) > 31){
	  							Clui.show('订单时间查询跨度不能超过一个月！');
	  							return false;
	  						}else{
	  							dsBarCodePrint.query(dsBarCodePrintCriter).done(function(result){
	  								if(result){
	  									dsBarCodePrint.dataList(result.main);
	  								}
	  							});
	  						}
	  					}
	  		       },
		       //取消
		       btnCancle:function(e){
		    	   dsBarCodePrintCriter.dataList(null);
					//设置默认时间为当天00：00:00；
					var etd = new Date();
					etd.setHours(0);
					etd.setMinutes(0);
					etd.setSeconds(0);
					dsBarCodePrintCriter.setFieldValue('orderDate', etd, 0);
					//设置默认时间为当天23：59:59；
					var eta = new Date();
					eta.setHours(23);
					eta.setMinutes(59);
					eta.setSeconds(59);
					dsBarCodePrintCriter.setFieldValue('orderDate', eta, 1);
		       },
		       
		       //打印条码
		       btnPrint:function(e){
		    	   var tableData = dsBarCodePrint.selectedRecords();
					if(!tableData || tableData.length <= 0){
						Clui.show('请选择需要打印条码的数据');
						return false;
					}
					var obj = tableData[0];
					//将customerId转化为customerShortName
					var customerName = DataSet.dsShortCustomer.lookup('customerId',obj.customerId,'customerShortName');
					var dataList = [];
					for(var j = 0, len = obj.totalQuantity; j < len; j++){
						var m = j+1, temp = {};
						temp.barCode = obj.orderCode +formatNumber(m,'00000');
						temp.orderCode = obj.orderCode;
						temp.customerName = customerName;
						dataList.push(temp);
					 }
					BizCommonUtils.printVoucher(dataList, 3);
		       },
		            
       //重新打印条码
        btnRestPrint:function(e){
    	   showRestPrintCode();
        },
       //重打条码段(打印)
       btnRestPrintBarCodeSegment: function(){
    	   //获取条码号
		   var barCodeValue = dsBarCodePrint.getFieldValue("barCode");
		   //判断输入的条码是否为空
		   if(barCodeValue == null || barCodeValue == "" || barCodeValue == undefined ){
			   Clui.show("您输入的条码有误,请重新输入!");
			   return;
		   }
		   var barCodeMinValue = barCodeValue[0];
		   var barCodeMaxValue = barCodeValue[1];
		   
		   
		   if(barCodeMinValue == null || barCodeMinValue == ""|| barCodeMinValue == undefined){
			   Clui.show("您输入的条码有误,请重新输入!");
			   return ;
		   }
		   if(barCodeMaxValue == null || barCodeMaxValue == "" || barCodeMaxValue == undefined){
			   Clui.show("您输入的条码有误,请重新输入!");
			   return ;
		   }
		   //获取订单号orderCode
		   var orderCode  =  barCodeMinValue.substring(0,7);
		   //获取五位流水号
		   var serialNumberMinValue = parseInt(barCodeMinValue.substring(8,12));
		   var serialNumberMaxValue = parseInt(barCodeMaxValue.substring(8,12));
		   
		   //判断只有在确认跟到货状态的订单才可以进行条码重打
		   dsBarCodePrint.query({"orderCode":orderCode, state:1}).done(function(data){
			   if(data && data.main.length>0){
			   var dataList = [];
			   var obj = data.main;
			   //判断是否输入字母或者中文字符
			   var reg = new RegExp("^[0-9]*$");
			   var totalQuantity = obj[0].totalQuantity;
			   if(serialNumberMaxValue>totalQuantity||serialNumberMinValue<=0
					   ||!reg.test(serialNumberMinValue)
					   ||!reg.test(serialNumberMaxValue)){
				   Clui.show("您输入的条码有误,请重新输入!");
				   serialNumberMaxValue == null;
				   serialNumberMinValue == null;
				   return;
			   }
			   var customerName = DataSet.dsShortCustomer.lookup('customerId',obj[0].customerId,'customerShortName');
				for(var j = serialNumberMinValue; j <= serialNumberMaxValue; j++){
					var temp = {};
					temp.barCode = orderCode +formatNumber(j,'00000');
					temp.orderCode = orderCode;
					temp.customerName = customerName;
					dataList.push(temp);
			     }
			   }else {
				   Clui.show("您输入的条码有误,请重新输入!");
				   return;
			   }
			   BizCommonUtils.printVoucher(dataList, 3);
			 });
        }
	 };
	 
	//点击事件
	var actions = [
		       		{selector: '#btnSearch', evt:'click', func:events.btnSearch, actionCode: 'query'},
		       		{selector: '#btnCancle', evt:'click', func:events.btnCancle, actionCode: 'query'},
		       		{selector: '#btnPrint', evt:'click', func:events.btnPrint, actionCode: 'query'},
		       		{selector: '#btnRestPrint', evt:'click', func:events.btnRestPrint, actionCode: 'query'},
		       		{selector: '#btnRestPrintBarCodeSegment', evt:'click', func:events.btnRestPrintBarCodeSegment, actionCode: 'query'},
		       	];
	BizCommonUtils.createAction("w_barcodeprinting",actions);
	
	//-----------------------------------------------------明细-----------------------------------------------
    var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockinorder/goods/detail/find.do', isShowGoods: true});
	
	//商品明细 
	function showGoodsDetailWin(){
		var orderId = dsBarCodePrint.getFieldValue('orderId');
		stockInorderDetailDialog.show();
		goodsDetail.queryGoodsDetail(orderId);
	} 
	 
	//订单明细
	var stockInorderDetailDialog = Clui.createDialog({
		title: '订单明细',
		contentId: 'dialogInOrderDetail',
		width: '95%',
        height: 470,
         buttons:[]
	});
	
	//订单明细
	DataSet.showPage = function(){
		window.setTimeout(function(){
			stockInorderDetailDialog.show();
		}, 1);
	}
 //-----------------------------------------------------明细------------------------------------------------
	
 
	
	//重打条码 
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'dialogRestPrintCode',
		width: '540',
        height: '150',
		buttons:[]
	});
	
	//重打条码
	showRestPrintCode = function(){
		window.setTimeout(function(){
			dialog.show();
		}, 1);
	}
	
	//==========JS对象复制工具类 Start========================= 
	function clone(myObj) {
		if (typeof (myObj) != 'object')
			return myObj;
		if (myObj == null)
			return myObj;
		var myNewObj = new Object();
		for ( var i in myObj)
			myNewObj[i] = clone(myObj[i]);
		return myNewObj;
	} 
	
	//==========JS对象复制工具类 End========================= 
	
//==========数字格式化工具类 Start========================= 
	
	function formatNumber(num,pattern){  
		  var strarr = num?num.toString().split('.'):['0'];  
		  var fmtarr = pattern?pattern.split('.'):[''];  
		  var retstr='';  
		  // 整数部分  
		  var str = strarr[0];  
		  var fmt = fmtarr[0];  
		  var i = str.length-1;    
		  var comma = false;  
		  for(var f=fmt.length-1;f>=0;f--){  
		    switch(fmt.substr(f,1)){  
		      case '#':  
		        if(i>=0 ) retstr = str.substr(i--,1) + retstr;  
		        break;  
		      case '0':  
		        if(i>=0) retstr = str.substr(i--,1) + retstr;  
		        else retstr = '0' + retstr;  
		        break;  
		      case ',':  
		        comma = true;  
		        retstr=','+retstr;  
		        break;  
		    }  
		  }  
		  if(i>=0){  
		    if(comma){  
		      var l = str.length;  
		      for(;i>=0;i--){  
		        retstr = str.substr(i,1) + retstr;  
		        if(i>0 && ((l-i)%3)==0) retstr = ',' + retstr;   
		      }  
		    }  
		    else retstr = str.substr(0,i+1) + retstr;  
		  }  
		  retstr = retstr+'.';  
		  // 处理小数部分  
		  str=strarr.length>1?strarr[1]:'';  
		  fmt=fmtarr.length>1?fmtarr[1]:'';  
		  i=0;  
		  for(var f=0;f<fmt.length;f++){  
		    switch(fmt.substr(f,1)){  
		      case '#':  
		        if(i<str.length) retstr+=str.substr(i++,1);  
		        break;  
		      case '0':  
		        if(i<str.length) retstr+= str.substr(i++,1);  
		        else retstr+='0';  
		        break;  
		    }  
		  }  
		  return retstr.replace(/^,+/,'').replace(/\.$/,'');  
		}  
	//==========数字格式化工具类 End========================= 
	
	
	
    Utils.autoPageSize(100); 
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	
	
	
});