/**
 * Title: 回单到件扫描
 * Author: wolf.lang
 * Date: 2015-03-18
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		BizCommonUtils = require("bizcommon").bizutils,
		Clui = require("clui"),
		DataSet = require("./arrivalscan-ds");
	
	var menuId = Utils.request('menuId');
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsArrivalScan = DataSet.dsArrivalScan,
		dsField = DataSet.dsField;
	
	//克隆一个数据集用于查询数据
	// 查询条件
	dsQuery = dsArrivalScan.clone('dsQuery', ['backBillNo','orderNo','status','preOrNextBranch','scanType','branchCode','operator','operateTime',
	                                      'senderCustomer','orderTime','signerDestination'
	                       	           		,'dispatchBranch','receiverCustomer','attachNameShow']);
	dsQuery.queryUrl('/cl-restapi/backbillscan/findscaninfo.do');
	
	// 初始化控件
	dsArrivalScan.dataList(null);
	dsArrivalScan.submitUrl('/cl-restapi/backbillscan/save.do');
	
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			$('body').showLoading();
			dsArrivalScan.submit().done(function(data){
				 if(!data) {
					 $('body').hideLoading();
			         return;
			    }
				if(data.extraInfo.msg="success"){
					Clui.show("保存成功");
					dsArrivalScan.dataList(null);
					dsField.focusEditControl("preOrNextBranch");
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
	BizCommonUtils.createAction('d_arrivalscan_menu', actions);
	
	var flag = 1;//结束回车循环标示
	var keyMap = {
			//绑定回车键的时间
	    	'13': function(){
	    		window.setTimeout(function(){
    			if(flag == 0){
	    			flag = 1;
	    			return;
	    		}
    			dsField.autoShowError(false);
	    		//选择框出错返回
				if(!dsField.confirm()) {
					return;
				}
				var backBillNo = dsField.getFieldValue('backBillNo');
				var preOrNextBranch = dsField.getFieldValue('preOrNextBranch');
				
				if(!preOrNextBranch){
					Clui.alert("请选择上一站网点",function(){
						dsField.focusEditControl("preOrNextBranch");
    					flag = 0;
					},"warning");
					return;
				}
				if(!backBillNo){
					Clui.alert("请输入回单号",function(){
						dsField.focusEditControl("backBillNo");
						flag = 0;
					},"warning");
					return;
				}
				var data={"backBillNo":backBillNo,"scanType":"3"};
				DataSet.saveRecord(data,preOrNextBranch);
	    		}, 10);
	    	}
	 };
	//保存回单
	DataSet.saveRecord = function(data,preOrNextBranch){
		$('body').showLoading();
		dsQuery.query(data).done(function(data){
			if(data.main[0].error == "1"){
				Clui.alert("输入的回单号无对应的订单信息，请重新输入",function() {
					//光标
					dsField.focusEditControl("backBillNo");
					flag = 0;
				},"warning");
			}else{
				dsArrivalScan.batchAppendRecords(data.main);
				dsArrivalScan.setFieldValue("preOrNextBranch",preOrNextBranch);
				dsField.setFieldValue("backBillNo",null);//清空输入栏，方便下一次扫描
				dsField.focusEditControl("backBillNo");
			}
			$('body').hideLoading();
		});
	};
	//删除记录
	DataSet.deleteRecord = function(){
		Clui.confirm('您确认删除吗?',function(){
			dsArrivalScan.deleteRecord();
			Clui.show("删除成功");
		});
	};
	
	Utils.fireKeyEvent(keyMap);

	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};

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
	//光标
	dsField.focusEditControl("preOrNextBranch");
});