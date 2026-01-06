/*
 * 
 * Date 2015-6-22
 * Author: abin.ge
 * Title: 到货登记
 */

define(function(require,exports,module){
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Cache = require('bizcommon').bizcache,
	Clui = require('clui'),
	tabFldCfg=[],
	data=[],
	Utils = require('common').utils,
	DataSet = require('./arrivalregistration-ds');
	var BizCommonUtils = require("bizcommon").bizutils;
	var bocode = Utils.request("bocode");
	var menuId = Utils.request('menuId');
	//到货登记查询数据集
	var dsArrivalRegistrationCriteria = DataSet.dsArrivalRegistrationCriteria;
	
	//到货登记表格数据集
	var dsArrivalRegistration = DataSet.dsArrivalRegistration,
		dsOperateTime= DataSet.dsOperateTime;
	
	// 查询条件
	dsArrivalRegistrationCriteria.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	  //到货登记查询数据
	dsArrivalRegistration.recordClass('com.chenlai.cloud.wms.stockin.order.entity.ArrivalRegistration');
	dsArrivalRegistration.queryUrl('/cl-wms/arrivalregistration/find.do');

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
	dsArrivalRegistrationCriteria.setFieldValue('orderDate', datestart, 0);
	dsArrivalRegistrationCriteria.setFieldValue('orderDate',dateend, 1);
	
	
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
	
	//到货登记明细链接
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
	
	//到货登记结果数据集
	arrivalRegistrationTableCfg = { type:'DBTable',dataset:'dsArrivalRegistration',onlySpecifiedCol: true ,hasSelectCol:true,fixedCols:0,  hasSeqCol:true,
           columns: [
                      {cellRender:  
                      commandCellRender, width:100, label:'操作'},
                      { field: "orderCode" },
                      { field: "customerId" },
                      { field: "totalQuantity" },
                      { field: "totalVolume" },
                      { field: "state" },
                      { field: "arrivedTime" },
                      { field: "orderDate" },
                      { field: "arrivingTime" },
                      { field: "contactor" },
                      { field: "contactTel" },
                      { field: "pickUpAddress" },
                      { field: "remark" },
                      ]
    };
	
	  //判断订单号是否超过了500行
	   var skipTextareaChange = false;
	   dsArrivalRegistrationCriteria.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "orderCode") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsArrivalRegistrationCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   };
	    });
	 //事件组
	 var events = {
			   //查询
			   btnSearch:function(e){
					if(dsArrivalRegistrationCriteria.getFieldValue('orderCode') != null){
					    dsArrivalRegistration.query({orderCode: dsArrivalRegistrationCriteria.getFieldValue('orderCode'), state: 1}).done(function(result){
							if(result){
								dsArrivalRegistration.dataList(result.main);
							}
						});
					}else {
						var timeStart = dsArrivalRegistrationCriteria.getFieldValue('orderDate',0).getTime();
						var timeEnd = dsArrivalRegistrationCriteria.getFieldValue('orderDate',1).getTime();
						if(timeEnd < timeStart){
							Clui.show('查询的开始时间不能大于结束时间');
							return false;
						}
						if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsArrivalRegistration.query(dsArrivalRegistrationCriteria).done(function(result){
								if(result){
									dsArrivalRegistration.dataList(result.main);
								}
							});
						}
					}
		       },
		       //取消
		       btnCancle:function(e){
		    	   dsArrivalRegistrationCriteria.dataList(null);
					//设置默认时间为当天00：00:00；
					var etd = new Date();
					etd.setHours(0);
					etd.setMinutes(0);
					etd.setSeconds(0);
					dsArrivalRegistrationCriteria.setFieldValue('orderDate', etd, 0);
					//设置默认时间为当天23：59:59；
					var eta = new Date();
					eta.setHours(23);
					eta.setMinutes(59);
					eta.setSeconds(59);
					dsArrivalRegistrationCriteria.setFieldValue('orderDate', eta, 1);
		       },
		       //到货登记
		       btnArrivalRegistration:function(e){
		    	   var orderData = dsArrivalRegistration.selectedRecords();
					if(!orderData || orderData.length <= 0){
						Clui.show('请选择要登记的数据');
						return false;
					}
					//设置到货时时间为系统的当前时间
					var etd = new Date();
					etd.setHours(etd.getHours());
					etd.setMinutes(etd.getMinutes());
					etd.setSeconds(etd.getSeconds());
					dsOperateTime.setFieldValue('arrivedTime', etd, 0);
					showTimeWin();
		       },
		       //到货取消
		       btnArrivalRegistrationCancle:function(e){
		    	   var orderData = dsArrivalRegistration.selectedRecords();
					if(!orderData || orderData.length <= 0){
						Clui.show('请选择需要取消登记的数据');
						return false;
					}
					
		    	   Clui.confirm("是否确认取消登记？",function(){
		    		   dsArrivalRegistration.recordClass('com.chenlai.cloud.wms.stockin.order.entity.StockInOrder');
			    	    var doneEvent =  dsArrivalRegistration.submitSelected("/cl-wms/arrivalregistration/arrive/update.do",null);
			    	    if(doneEvent){
			    	    	doneEvent.done(function(result) {
			    	    		   if(!result) { 
			    	    		        return;
			    	    		    }
			    	    		 //动态查询一次
			    	    		 events.btnSearch();
							})
			    	    }
		    	   },function(){
		    		   //取消之后,将选中置为空
		    		   dsArrivalRegistration.submitSelected(false);
		    		   return ;
		    	   })
		       },
		      //到货登记时间保存
		       btnSave : function(obj){
		    	   var arrivedTime = dsOperateTime.getFieldValue('arrivedTime');
		    	   
		    	    var etd = new Date();
					etd.setHours(0);
					etd.setMinutes(0);
					etd.setSeconds(0);
					dsOperateTime.setFieldValue('arrivedTime', etd, 0);
					var state  = dsArrivalRegistration.getFieldValue("state");
					if(state == 3){
						dialog.close();
						Clui.show("该订单已经做过到货登记了!,不能重复做到货登记");
					    return false;
					}else{
				     dsArrivalRegistration.recordClass('com.chenlai.cloud.wms.stockin.order.entity.ArrivalRegistration');
		    	     var doneEvent =  dsArrivalRegistration.submitSelected("/cl-wms/arrivalregistration/confirm/update.do", null, {'arrivedTime': arrivedTime});
		    	     if(doneEvent){
		    	    	doneEvent.done(function(result) {
		    	    		events.btnSearch();
						})
		    	      }
		    	    dialog.close();
				 }
		    	   
		       },
		       //取消保存
		       btnReset :function(){
		    	   dialog.close();
		       }
	 };

	//点击事件
	var actions = [
		       		{selector: '#btnSearch', evt:'click', func:events.btnSearch, actionCode: 'query'},
		       		{selector: '#btnCancle', evt:'click', func:events.btnCancle, actionCode: 'query'},
		       		{selector: '#btnArrivalRegistration', evt:'click', func:events.btnArrivalRegistration, actionCode: 'query'},
		       		{selector: '#btnArrivalRegistrationCancle', evt:'click', func:events.btnArrivalRegistrationCancle, actionCode: 'query'},
		       		{selector: '#btnSave', evt:'click', func:events.btnSave, actionCode: 'query'},
		       		{selector: '#btnReset', evt:'click', func:events.btnReset, actionCode: 'query'},
		       	];
	BizCommonUtils.createAction("w_arrivalregistration",actions);
	
    var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockinorder/goods/detail/find.do', isShowGoods: false});
	
	//商品明细 
	function showGoodsDetailWin(){
		var orderId = dsArrivalRegistration.getFieldValue('orderId');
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
	
	
	var dialog = Clui.createDialog({
		title : '到货登记',
		contentId : 'dialogUpdateOperateTime',
		width: '350',
        height: '150',
		buttons:[]
	});
	//货物到达时间修改
	showTimeWin = function(){
		window.setTimeout(function(){
			dialog.show();
		}, 1);
	}
	
    Utils.autoPageSize(100); 
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});

});


