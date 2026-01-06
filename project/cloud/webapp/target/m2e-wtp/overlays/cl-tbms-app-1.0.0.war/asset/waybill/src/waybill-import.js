/**
 * Title: 运单导入JS 
 * Author: wolf.lang 
 * Date: 2015-02-03
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
	Utils = require("utils"),
	Clui = require("clui");
	
	// 创建文件上传框
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	
	//查询运单导入模版的URL
	var queryUrl = "/cl-restapi/waybill/import/find-template.do";
	
	// 引入数据集
	var DataSet = require("./waybill-import-ds"),
	    dsCustomer = DataSet.dsCustomer,
	    dsCriteria = DataSet.dsCriteria;
	
	// 设置客户数据集
	dsCustomer.recordClass("com.chenlai.cloud.tms.customer.entity.Customer");
	dsCustomer.queryUrl("/cl-restapi/waybill/import/find-customers.do");
	dsCustomer.query();
	
	//这是一个动态的数据集，由下面动态的创建.这里只是定义
	var dsImportWayBill=null;
	
	//定义动态表格html
	var wayBillImportHtml ='<div data-jslet=\'type:"DBTable",dataset:"dsImportWayBill", readOnly:false\'></div>';
	
	// 判断导入的模版是否有数据
	var existRow = false;
	
	//当用户发生改变时，ajax到后台去进行查询
	dsCriteria.onFieldChange(fieldChange);
	
	var errMsg="";
	//事件集
	var events = {
		//提交模版
		submitTemplate : function(){
			var customerId = dsCriteria.getFieldValue('customer');
			
			if(!customerId){
				Clui.alert("请选择客户后再进行保存");
				return false;
			}
			
			var tableData = dsImportWayBill.dataList();
			if(!tableData){
				Clui.alert("请导入数据后再进行保存");
				return false;
			}
			if(errMsg){
				Clui.alert(errMsg);
				return false;
			}
			Clui.confirm("确认进行保存？",function(){
				dsImportWayBill.selectAll(true);
				var callBack = dsImportWayBill.submitSelected("/cl-restapi/waybill/import/submit.do");
				if(callBack) {
					callBack.done(function(result) {
						Clui.alert('保存成功!');
						dsImportWayBill.dataList(null);
					});
					callBack.fail(function(){
						Clui.alert('保存失败!');
					});
				}
			});
		},
		
		//导入文件的对话框
		showQueUplDialg: function(){
			var customerId = dsCriteria.getFieldValue('customer');
			if(!customerId){	//客户为空，不能进行导入
				Clui.alert("请选择客户后再进行导入操作");
				return false;
			}
			if(!existRow){
				Clui.alert("请先为客户导入模版后再进行导入数据操作");
				return false;
			}
			dialog.show();
			Clui.createQueUpload({
				browse_button:'uploader',
				url:'/cl-restapi/waybill/import/excel.do',
				filters : [
	    			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
				],
				chunk_size: '11mb',
				
				//初始化的时候，绑定事件
				init:{
					FileUploaded:function(up,file,result){
						var data = $.parseJSON(result.response);
						dsImportWayBill.dataList(null);	//清空原页面的数据
						var colErrMsg = data.main[0].colErrMsg;
						if(colErrMsg){	//缺少列，是不会传过来数据的
							Clui.alert(colErrMsg);
						}else{	//不缺少列，才填充数据
							errMsg=data.errorMessage;
							dsImportWayBill.dataList(data.main);
						}
						dialog.close();
					},
					FilesAdded: function (up, files) {
					    $.each(up.files, function (i, file) {
					        if (up.files.length <= 1) {	//限制文件上传的个数
					            return;
					        }
					        up.removeFile(file);
					    });
					}
				}
			});
		}
	};
	
	//绑定事件
	var eventMap = {
		"#btnSubmit click" : events.submitTemplate,
		"#btnQueUplDialog click": events.showQueUplDialg
	};
	//启用事件
   	Utils.fireEvent(eventMap);
   	
	//当用户发生改变时，ajax到后台去进行查询模版
	function fieldChange(fldName, fldValue) {
		if(fldName == "defaultTemplate"){
			var defaultTemplate = dsCriteria.getFieldValue("defaultTemplate");
			if(defaultTemplate == '1'){
				dsCriteria.setFieldValue("customer","-1");
				dsCriteria.getField("customer").readOnly(true);	//客户选择框不能再进行操作
			}else{
				// 将查询出来的数据放入数据集中
				dsImportWayBill.dataList(null);
				dsCriteria.getField("customer").readOnly(false);
			}
		}
		
		var customerId = dsCriteria.getFieldValue('customer');
		if(customerId){	//客户不为空才进行查询
			Utils.ajax({
				url : "/cl-restapi/waybill/import/find-template.do",
				data : {"customerId" : customerId },
				successHandler : function(data){
					  // 展现运单明细界面
					   dsImportWayBill = jslet.data.createDataset('dsImportWayBill', data.extraEntities.waybillImport,{
					   		keyField : 'waybillno',
					   		codeField : 'waybillno',
					   		nameField : 'waybillno',
					   		autoRefreshHostDataset:true
					   	});
					   $('#detail').empty();
			           $('#detail').append(wayBillImportHtml);
			           if(data.extraEntities.waybillImport.length > 0){
			        	   existRow = true;
			           }else{
			        	   existRow = false;
			           }
				       // 运单信息数据集
				       dsImportWayBill.recordClass("com.chenlai.cloud.tms.customer.entity.Customer");
				       dsImportWayBill.submitUrl("/cl-restapi/waybill/import/submit.do");
			           jslet.ui.install($('#detail'), parent.globalModule.pageDone);
				},
				error : function(){
					Clui.alert('获取运单导入模版失败，请联系管理员！');
				}
			});
		}
	};
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
});