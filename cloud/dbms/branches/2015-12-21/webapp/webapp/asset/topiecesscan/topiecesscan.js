/**
 * Title: 柜台到件扫描
 * Author: Lance.Lin
 * Date: 2015-08-18
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DataSet = require('./topiecesscan-ds'),
		AreaDs =require("area-common-ds"),
		BizCache = require("bizcommon").bizcache;//引入缓存包
	var BizCommonUtils = require("bizcommon").bizutils;	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	//判断是否辰来浏览器
	var clcef = 0;
	if(!window.CLCef){
		$("#errmsg").text('浏览器不支持电子称，请使用辰来极速浏览器。');
		clcef = 1;
	}
	
	// 取得各个数据集
	var dsOrder = DataSet.dsOrder,
		dsSenderBranch = DataSet.dsSenderBranch,
		dsDestination = DataSet.dsDestination,
		dsTransportType = DataSet.dsTransportType,
		dsOrderCriteria  = DataSet.dsOrderCriteria,
		dsTransitBill  = DataSet.dsTransitBill,
		dsCustomer = DataSet.dsCustomer;
		provinceDs = AreaDs.provinceDs,
		cityDs = AreaDs.cityDs,
		districtDs = AreaDs.districtDs;
	
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	
	// 全局变量，是否有权限
	var hasRight = false;
	
	//定义连接
	var selectUrl = "/cl-restapi/pdascan/save.do";
	dsTransitBill.submitUrl(selectUrl);
	dsTransitBill.recordClass('com.chenlai.cloud.dms.transitbill.entity.TransitBill');
	
	dsOrder.queryUrl('/cl-restapi/order/findbystate.do');
	dsOrder.keyField("orderNo");
	dsOrder.submitUrl('/cl-restapi/accountsheet/topiecesscansave.do');
	dsOrder.recordClass('com.chenlai.cloud.dms.order.entity.Order');

	//分拣网点 与派件网点数据集
	BizCache.queryData('pub_branch').done(function(data){
		DataSet.dsSenderBranch.dataList(data);
		AreaDs.synchronizer.endTask();
	});
		
	//目的地数据集
	BizCache.queryData('pub_destination').done(function(data){
		dsDestination.dataList(data);
		AreaDs.synchronizer.endTask();
	});
	
	//运输类型数据集
	BizCache.queryData('pub_transporttype').done(function(data){
		dsTransportType.dataList(data);
		AreaDs.synchronizer.endTask();
	});
	
	//客户名称数据集
	BizCache.queryData('pub_customer').done(function(data){
		dsCustomer.dataList(data);
		AreaDs.synchronizer.endTask();
	});
	
	
	// 同步区，等待基础资料加载完才执行
	AreaDs.synchronizer.done(function(){
		// 加载未做柜台扫描的数据
		$('body').showLoading();
		dsOrder.query().done(function(){
			$('body').hideLoading();
		});
	});
	
	// 查询条件
	dsOrderCriteria.insertRecord();
	dsOrderCriteria.getField('sortedTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);

	//设置默认时间为当天00:00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsOrderCriteria.setFieldValue('sortedTime', etd, 0);
	//设置默认时间为当天23:59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsOrderCriteria.setFieldValue('sortedTime', eta, 1);
	//设置默认值1为电子称
	dsTransitBill.setFieldValue('isElect',1);
	
	/**
	 * 事件组
	 */
	var events = {
		queryAudit : function() {
	    	 if(dsOrderCriteria.confirm()) {
				etd = dsOrderCriteria.getFieldValue('sortedTime',0).getTime();
				eta = dsOrderCriteria.getFieldValue('sortedTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('分拣日期查询跨度不能超过一个月！');
					return false;
				}else{
					dsOrder.queryUrl('/cl-restapi/order/find.do');
					$('body').showLoading();
					dsOrder.query(dsOrderCriteria.getRecord()).done(function(result){
						$('body').hideLoading();
					});
				}
			}
		},
		
		criteriaCancel : function() {
			dsOrderCriteria.dataList(null);
			//设置默认时间为当天00:00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsOrderCriteria.setFieldValue('sortedTime', etd, 0);
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsOrderCriteria.setFieldValue('sortedTime', eta, 1);
		},
		
		printReport : function() {
			var orders  = dsOrder.dataList();
			if(!orders || orders.length < 1){
				Clui.alert("没有数据可以打印。。",null,"error");
				return;
			}
			print();//打印
		},
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryAudit, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnPrint', evt:'click', func:events.printReport, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('d_topiecesscan', actions);
	
    dsOrderCriteria.onFieldChange(function(fieldName, fieldValue){
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "sortedTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsOrderCriteria.getFieldValue('sortedTime',0).getTime();
        	   eta = dsOrderCriteria.getFieldValue('sortedTime',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('分拣日期查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
    
    //选择单选 框（1：保存并打印，2：保存并预览）
    var printstate = 1; //打印状态默认为保存并打印
    $(function(){
        $('input:radio').on('change', function(){
        	var radio = $('input:radio:checked').val();
            if(radio == 1) {
            	printstate = 1;
            }else{
            	printstate = 2;
            }
        })
    });
    
    //选择重量复选 框
    $(function(){
        $('input:checkbox').on('change', function(){
            if($('input:checkbox:checked').val()) {
            	//让输入重量框可编辑
            	dsTransitBill.getField("weight").readOnly(false);
            	dsTransitBill.setFieldValue('isElect',0);//0不是电子称
            }else{
            	//让输入重量框不可编辑
			    dsTransitBill.getField("weight").readOnly(true);
			    dsTransitBill.setFieldValue('isElect',1);//1是电子称
            }
        })
    });
    
    //回车时查询事件
    var enterState = false; //回车状态，防止数据还未保存后连续回车
    var numbe = 0;
    $(document).ready(function(){
        $("#text_orderNo").keydown(function(event){
        if(event.which == 13 && !enterState){//13等于回车键(Enter)键值
        	enterState = true;
        	var orderNo = $(this).val();//获取当前控件的值
        	if(!orderNo){
        		return;
        	}
        	//调用电子称数据
        	var isElect = dsTransitBill.getFieldValue('isElect');
        	if(clcef == 0 &&  isElect == 1){
        		BizCommonUtils.getWeight(function(result,errMsg){
        			if(!errMsg){
        				$("#errmsg").text('');
        				dsTransitBill.setFieldValue('weight',result);
        			}
        		});
        	}
        	
			//查询本地加载的数据
        	var no = dsOrder.find('[orderNo] == "'+ orderNo +'"');
        	if(no){
        		savePrint(orderNo);
        		return;
	    	}
    		//查询后台数据
    		Utils.ajax({
    			url : '/cl-restapi/order/findorderbyorderno.do',
    			type : 'post',	
    			async : true,
    			data : {orderNo:orderNo},
    			success : function(data) {
    				var main = data['main']||[];
    				if(main.length < 1 ){
    					$("#sortingbranch").text('');
    					$("#receiveraddress").text('');
    					$('#chatAudio')[0].play();//错误声音
    					dsTransitBill.focusEditControl("orderNo");
    					enterState = false;
    					Clui.show('没有此订单编号数据!');
    					return;
    				}
    				var record = main[0];
    				if(record.createTime){
    					var str = record.createTime;
    					str = str.replace(/-/g,"/");
    					record.createTime = new Date(str );
    				}
    				dsOrder.batchAppendRecords(main,false);
    				savePrint(orderNo);
    			}
    		});
          }       
        });
     });
    
    //保存打印
    function savePrint(orderNo){
    	var sortingBranch = dsOrder.getFieldValue('sortingBranch');
  		var sortingName = dsSenderBranch.lookup('branchCode',sortingBranch,'branchName');
  		var receiverProvince = dsOrder.getFieldValue('receiverProvince');
  		var provinceName = provinceDs.lookup('areaCode',receiverProvince,'areaName');
  		var receiverCity = dsOrder.getFieldValue('receiverCity');
  		var cityName = cityDs.lookup('areaCode',receiverCity,'areaName');
  		var receiverDistrict = dsOrder.getFieldValue('receiverDistrict');
  		var areaName = districtDs.lookup('areaCode',receiverDistrict,'areaName');
  		var receiverStreet = dsOrder.getFieldValue('receiverStreet');
  		var receiverAddress = dsOrder.getFieldValue('receiverAddress');
  		var state = dsOrder.getFieldValue('state');
  		var result = "";
  		if(provinceName){
  			result+=provinceName;
  		}
  		if(cityName){
  			result+=cityName;
  		}
  		if(areaName){
  			result+=areaName;
  		}
  		if(receiverStreet){
  			result+=receiverStreet;
  		}
  		if(receiverAddress){
  			result+=receiverAddress;
  		}
		$("#sortingbranch").text(sortingName); //分拣网点
		$("#receiveraddress").text(result);//地址
		if(state != 1 && state != 2 && state != 3){
			$('#chatAudio')[0].play();//错误声音
			dsTransitBill.focusEditControl("orderNo");
			enterState = false;
			Clui.show('请不要重复扫描！');
			return;
		}
		dsOrder.find('[orderNo] == "'+ orderNo +'"');//过虑信息
		var weight = dsTransitBill.getFieldValue('weight');//取出称重重量
		dsTransitBill.setFieldValue('state',state);
		dsTransitBill.submit().done(function(){
			numbe++;
			$("#numbe").text(numbe);
			//把订单列表的状态更新为4:已到件;已经签收的不做更新
			if(state != 9){
				dsOrder.setFieldValue('state',4);
			}
			dsOrder.setFieldValue('realWeight',weight);
			dsOrder.submit().done(function(){
				enterState = false;
				Clui.show('扫描成功!');
				//清空相关信息，重新获取光标
				dsTransitBill.dataList(null);
				dsTransitBill.focusEditControl("orderNo");
				if(clcef == 0){
					print();//打印
				}
  			});
		});
    };
    
    //打印功能
    function print(){
	    //取出当前光标选中的打印信息
	    var index = dsOrder.recno();
	    var row = dsOrder.dataList()[index];
	    var value =  jQuery.extend({}, row);//克隆对象
	    //转换成名称
	    value.sortingBranch = dsSenderBranch.lookup('branchCode',value.sortingBranch,'branchName');
	    value.receiverDestination = dsDestination.lookup('destinationCode',value.receiverDestination,'destinationName');
	    value.dispatchBranch = dsSenderBranch.lookup('branchCode',value.dispatchBranch,'branchName');
	    value.receiver = value.receiverCustomer;
	    value.transportTypeId = dsTransportType.lookup('transportTypeId', value.transportTypeId,'transportTypeName');
	    value.receiverProvince = provinceDs.lookup('areaCode', value.receiverProvince,'areaName');
	    value.receiverCity = cityDs.lookup('areaCode',value.receiverCity,'areaName');
	    value.receiverDistrict = districtDs.lookup('areaCode',value.receiverDistrict,'areaName');
  	    var result = [];
 	    result.push(value);//转换成数组
		//1：保存并打印，2：保存并预览
		if(printstate == 2){
			BizCommonUtils.printReport({'d_view_od_order': result},user.tenantId, '柜台到件扫描');
		}else{
			BizCommonUtils.printReport({'d_view_od_order': result},user.tenantId, '柜台到件扫描', true);
		}
    };
    
    //根据订单状态变色  
  	window.doOrderState = function(otr, dataset) {
		var state = dataset.getFieldValue('state');
		var jqTr = $(otr);
		if(state == 1 || state == 2 || state == 3){
			jqTr.addClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
		}else {
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
		}
    }
    
	dsOrderCriteria.focusEditControl('orderNo');
    
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};

	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	//适应全屏
	Utils.autoPageSize(190);
	//取消光标回车事件跳转到下一个
	jslet.ui.rootFocusManager.onChangingFocus(function(element, reserve, datasetObj, fieldName) {
		if(datasetObj && datasetObj.name() == 'dsTransitBill' && fieldName == 'orderNo') {
			return false;
		}
		return true;
	});
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
	
	dsTransitBill.focusEditControl("orderNo");
});