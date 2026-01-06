/**
 * Title: 运单导入设置JS 
 * Author: wolf.lang 
 * Date: 2015-01-28
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./template-import-ds");
	
	// 取得各个数据集
	var dsTable = DataSet.dsTable,
		dsCriteria = DataSet.dsCriteria,
		dsCustomer = DataSet.dsCustomer,
		dsTemplateType = DataSet.dsTemplateType;
	
	//让默认值显示出来
	dsCriteria.insertRecord();
	
	//设置客户数据集
	dsCustomer.recordClass("com.chenlai.cloud.tms.customer.entity.Customer");
	dsCustomer.queryUrl("/cl-restapi/waybill/orderset/find-customers.do");
	dsCustomer.query();
	
	//设置表格数据集
	dsTable.submitUrl('/cl-restapi/waybill/orderset/save.do');
	
	//设置匹配项目数据集
	dsTemplateType.queryUrl('/cl-restapi/waybill/orderset/find-excelhead.do');
	
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	
	//事件组
	var events = {
		//提交模版
		submitTemplate : function(){
			var customerId = dsCriteria.getFieldValue('customer'),
			 	orderType = dsCriteria.getFieldValue('orderType');
			
			if(!customerId || !orderType){
				Clui.alert("请选择客户和单据类型后再进行保存",null,"warning");
				return false;
			}
			
			var tableData = dsTable.dataList();
			if(!tableData){
				Clui.alert("请导入模版后再进行保存",null,"warning");
				return false;
			}

			var requiredField = 1;
			var errMsg="";
			for(var i=0,len=tableData.length; i<len; i++){
				//检查必填项
				if(tableData[i]["dbHeadName"].indexOf("*") != -1){	//说明为必填项
					if(!tableData[i]["headName"]){
						errMsg = "请将必填项填写完整后再进行保存操作！"
						requiredField = 0;	
						break;
					}
				}
				
				//存在未匹配的项目，弹出提示信息
				if(!tableData[i]["headName"]){
					errMsg = "存在未匹配的项目，是否还要进行保存？"
					break;
				}
			}
			if(requiredField == 0){
				Clui.alert(errMsg,null,"warning");
				return false;
			}
			if(errMsg){
				Clui.confirm(errMsg,function(){
					var settings = {
						"customerId": customerId,
						"orderType": orderType
					};
					dsTable.submit(settings).done(function(){
						Clui.show('保存成功!',"success");
					});
				},null,"warning");
			}else{
				var settings = {
						"customerId": customerId,
						"orderType": orderType
				};
				dsTable.submit(settings).done(function(){
					Clui.show('保存成功!',"success");
				});
			}
		},
		
		//导入文件的对话框
		showQueUplDialg: function(){
			var customerId = dsCriteria.getFieldValue('customer'),
		 	orderType = dsCriteria.getFieldValue('orderType');                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         
		
			if(!customerId || !orderType){
				Clui.alert("请选择客户和单据类型后再进行上传操作",null,"warning");
				return false;
			}

			dialog.show();
			
			//文件上传
			Clui.createQueUpload({
				browse_button:'uploader',
				url:'/cl-restapi/waybill/orderset/import.do',
				filters : [
	    			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
				],
				chunk_size: '11mb',
				multipart_params: {
					"customerId" : customerId,
					"orderType" : orderType
				},
				//初始化的时候，绑定事件
				init:{
					FileUploaded:function(up,file,result){	
						//上传成功回调函数
						dialog.close();
						events.matchTemplate(customerId,orderType);
					},
					
					FilesAdded: function (up, files) {	
						//限制文件上传的个数
					    $.each(up.files, function (i, file) {
					        if (up.files.length <= 1) {	
					            return;
					        }
					        up.removeFile(file);
					    });
					},
				}
			});
		},
		
		//匹配模版
		matchTemplate : function(customerId,orderType){
		    var setting={
					"customerId" : customerId,
					"orderType" : orderType	
		    };
		    
			if(!customerId || !orderType){
				Clui.alert("请选择客户和单据类型后再进行上传操作",null,"warning");
				return false;
			};
			
			dsTemplateType.query(setting).done(function(){
				Utils.ajax({
					url : '/cl-restapi/waybill/orderset/match.do',
					type : 'post',	
					async : false,
					data : {
						"customerId" : customerId,
						"orderType" : orderType
					},
					success : function(data){ //上传成功回调函数
						// 将查询出来的数据放入数据集中
						DataSet.dsTable.dataList(null);
						DataSet.dsTable.batchAppendRecords(data.main);
						DataSet.dsTable.first();
					}
				});
			});	//加载动态的下拉值
		}
	}
	
	//点击事件
	var actions =  [
		{selector: '#btnSubmit', evt:'click', func:events.submitTemplate, actionCode: 'edit'},
		{selector: '#btnQueUplDialog', evt:'click', func:events.showQueUplDialg, actionCode: 'edit'},
		{selector: '#btnMatch', evt:'click', func:events.matchTemplate, actionCode: 'edit'}
	];
	Utils.createAction('wb_orderimportset', actions);
	
	//当用户或者单据类型发生改变时，ajax到后台去进行查询
	dsCriteria.onFieldChange(function(fldName, fldValue) {
		if(fldName == "defaultTemplate"){
			var defaultTemplate = dsCriteria.getFieldValue("defaultTemplate");
			if(defaultTemplate == '1'){
				dsCriteria.setFieldValue("customer","-1");
				dsCriteria.getField("customer").readOnly(true);	//客户选择框不能再进行操作
			}else{
				DataSet.dsTable.dataList(null);
				dsCriteria.getField("customer").readOnly(false);
				return ;//如果是选择默认客户，就不进行查询
			}
		}
		
		
		var customerId = DataSet.dsCriteria.getFieldValue('customer');
		var orderType = DataSet.dsCriteria.getFieldValue('orderType');
		if(customerId && orderType){	//必须两个条件都有值，才进行查询
		var setting = {"customerId" : customerId,
			"orderType" : orderType
		};
		dsTemplateType.query(setting).done(function(){
				Utils.ajax({
					url : '/cl-restapi/waybill/orderset/find-template.do',
					data : {"customerId" : customerId,
						"orderType" : orderType
					},
					success:function(data){
						// 将查询出来的数据放入数据集中
						DataSet.dsTable.dataList(null);
						DataSet.dsTable.batchAppendRecords(data.main);
						DataSet.dsTable.first();
					}
				});
			});
		}
	});
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	// 展示jslet控件效果
	Utils.autoPageSize(45);
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone();
		
		// 自动定位到输入框
		dsCriteria.focusEditControl('customer');
	});
});