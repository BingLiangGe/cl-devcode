/**
 * Title: 回单返件扫描
 * Author: 
 * Date: 2015-03-18
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./tocustomerscan-ds");
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require("bizcommon").bizutils;
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsField = DataSet.dsField,
	    dsToCustomerScan = DataSet.dsToCustomerScan;
	
	//克隆一个数据集用于查询数据
	// 查询条件
	dsQuery = dsToCustomerScan.clone('dsQuery', ['backBillNo','orderNo','status','scanType','branchCode','operator','operateTime',
	                                      'preOrNextBranch','orderTime','receiverDestination'
	                       	           		,'dispatchBranch','receiverCustomer'
	                       	           		,'attachNameShow'
	                       	           		]);
	dsQuery.queryUrl('/cl-restapi/backbillscan/findscaninfo.do');
	
	// 初始化控件
	dsToCustomerScan.dataList(null);
	dsToCustomerScan.submitUrl('/cl-restapi/backbillscan/save.do');
	
	/**
	 * 事件组
	 */
	var events = {
			save : function(){
				$('body').showLoading();
				dsToCustomerScan.submit({"validate":"4"}).done(function(data){
					if(!data) {
						$('body').hideLoading();
				        return;
				    }
					if(data.extraInfo.backBillNos){
						Clui.alert("回单号: " + data.extraInfo.backBillNos + " 已进行过返件扫描",null,"warning");
						$('body').hideLoading();
						return;
					}
					
					if(data.extraInfo.msg="success"){
						Clui.show("保存成功");
						dsToCustomerScan.dataList(null);
						//光标
						dsField.focusEditControl("backBillNo");
					}else{
						Clui.show("保存失败");
					}
					$('body').hideLoading();
				});
			}
		};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'backbill_edit'}
	];
	BizCommonUtils.createAction('d_tocustomerscan_menu', actions);
	var flag = 1; //结束回车循环标示
	var keyMap = {
			//绑定回车键的时间
	    	'13': function(){
	    		window.setTimeout(function(){
	    			if(flag == 0){
	    				flag = 1;
	    				return;
	    			}
				var backBillNo = dsField.getFieldValue('backBillNo');
				var preOrNextBranch = dsField.getFieldValue('preOrNextBranch');
				if(!backBillNo){
					Clui.alert("请输入回单号",function(){
						dsField.focusEditControl("backBillNo");
						flag =0;
					},"warning");
					return;
				}
				var data={"backBillNo":backBillNo,"scanType":"4","validate":"4"};
				if(dsQuery.confirm()) {
					$('body').showLoading();
		    		dsQuery.query(data).done(function(data){
		    			if(data.extraInfo){
		    				var backBillNos = data.extraInfo.backBillNos;
			    			if(data.extraInfo.backBillNos){
			    				Clui.alert("回单："+backBillNos + " 已做过返件扫描！",null,"warnning");
			    				dsField.setFieldValue('backBillNo',null);//清空输入栏，方便下一次扫描
			    				dsField.focusEditControl("backBillNo");
			    				$('body').hideLoading();
			    				return;
			    			}
		    			}
		    			if(data.main[0].error == "1"){
		    				Clui.alert("输入的回单号无对应的订单信息，请重新输入",function() {
		    					//光标
		    					dsField.focusEditControl("backBillNo");
		    					flag = 0;
		    				},"warning");
		    			}else{
		    				dsToCustomerScan.batchAppendRecords(data.main);
		    				if(preOrNextBranch){
		    					dsToCustomerScan.setFieldValue('preOrNextBranch',preOrNextBranch);
		    				}else{
		    					dsToCustomerScan.setFieldValue('preOrNextBranch',null);
		    				}
		    				$("#pickfiles").attr("disabled",false);
		    				$("#uploadfiles").attr("disabled",false);
		    				dsField.setFieldValue('backBillNo',null);//清空输入栏，方便下一次扫描
		    				dsField.focusEditControl("backBillNo");
		    			}
		    			$('body').hideLoading();
		    		});
				}
	    		}, 50);
	    	}
	 };
	
	//删除记录
	DataSet.deleteRecord = function(){
		Clui.confirm('您确认删除吗?',function(){
			dsToCustomerScan.deleteRecord();
			Clui.show("删除成功");
		});
	};
	
	Utils.fireKeyEvent(keyMap);
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
	Utils.autoPageSize(60);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	//光标
	dsField.focusEditControl("backBillNo");
});