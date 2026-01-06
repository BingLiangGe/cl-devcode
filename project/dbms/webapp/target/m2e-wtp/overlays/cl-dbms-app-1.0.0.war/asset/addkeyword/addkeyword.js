/**
 * Title: goodspayment  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var Cache = require("common").bizcache;
	var AreaDs =require("area-common-ds");
	var DataSet = require("./addkeyword-ds");
	
	var addKeywordDs = DataSet.addKeywordDs;
	var criteriaDs  = DataSet.criteriaDs;
	var templateDs = DataSet.templateDs;
	

	var events = {
		/**
		 * 查询
		 */
		doQuery: function(){
			//判断查询条件是否合法
			if(criteriaDs.confirm()) {	
				//查询
				addKeywordDs.query(criteriaDs.getRecord());
			}
		},
		/**
		 * 清除
		 */
		doCancel: function(){
			criteriaDs.cancel();
		},
		doNew: function(){
			addKeywordDs.appendRecord();
		},
		
		doDelete: function(){
			var records = addKeywordDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要删除的记录",null,"error");
				return false;
			}
			Clui.confirm("确认删除选择的记录？",function(){
				addKeywordDs.deleteSelected();	
			});
		},
		/**
		 *保存
		 */
		doSubmit: function(){
			addKeywordDs.submit().done(function(data){
				if(data){
					Clui.alert("保存数据成功.");
				}
			})
		},
		doImport: function(){
			showQueUplDialg();
		},
		doDown: function(){
			var fileName = '地址分拣模板.csv', data = templateDs.exportCsv(true, true);
		    Utils.exportsGbkCSV(data, fileName);
		},
		/**
		 * 导出
		 */
		dataExport: function(){
			var rows = addKeywordDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
		    var fileName = '地址分拣.csv', data = addKeywordDs.exportCsv(true, true);
		    Utils.exportsGbkCSV(data, fileName);
		},
		doReplace: function(){
			var records = addKeywordDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要替换的记录.",null,"error");
				return false;
			}
			var branchCode = DataSet.editDs.getFieldValue('branchCode');
			var destinationCode = DataSet.editDs.getFieldValue('destinationCode');
			if(branchCode || destinationCode){
				//循环替换网点
				addKeywordDs.iterate(function(){
					var isSelected = this.selected();
					if(isSelected){
						if(branchCode){
							this.setFieldValue("branchCode",branchCode);
						}
						if(destinationCode){
							this.setFieldValue("destinationCode",destinationCode);
						}
					}
				});
			}else{
				Clui.alert("请选择目的地或网点.",null,"error");
			}
		}
	};
	
	
	// 文件导入
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	//导入文件的对话框
	function showQueUplDialg(){

		dialog.show();
		//文件上传
		Clui.createQueUpload({
			browse_button:'uploader',
			url: '/cl-restapi/order/importdata/uploadfile.do?bocode=d_add_keyword',
			filters : [
    			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
			],
			chunk_size: '11mb',
			multipart_params: {},
			//初始化的时候，绑定事件
			init:{
				FileUploaded:function(up,file,result){	
					//上传成功回调函数
					var data = $.parseJSON(result.response);
					//1. 如果上传有异常就提示用户
					if(data && data.errorCode){
						Clui.alert(data.errorMessage, null, "error");
						//2. 如果没异常就添加在dataset中
					}else if(data.length > 0){
						var repeatOrderNo = [];
						for (var i = 0, count = data.length; i < count; i++) {
							var row = data[i];
							var idMap = row.idMap;
							//3. 查询该订单是否已经出现在列表中
							addKeywordDs.appendRecord();
							if(idMap){
								addKeywordDs.setFieldValue('provinceCode', idMap.provinceCode);
								addKeywordDs.setFieldValue('cityCode', idMap.cityCode);
								addKeywordDs.setFieldValue('districtCode', idMap.districtCode);3
								addKeywordDs.setFieldValue('branchCode', idMap.branchCode);
								addKeywordDs.setFieldValue('destinationCode', idMap.destinationCode);
							}
							addKeywordDs.setFieldValue('keyword1', row.keyword1);
							addKeywordDs.setFieldValue('keyword2', row.keyword2);
							addKeywordDs.setFieldValue('keyword3', row.keyword3);
							addKeywordDs.setFieldValue('keyword4', row.keyword4);
							
						}
					}
					dialog.close();
					//dsSignBill.readOnly(false);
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
	};
	
	AreaDs.cityDs.autoRefreshHostDataset(false);
	AreaDs.districtDs.autoRefreshHostDataset(false);
	/**
	 * 省市联动处理
	 */
	var fieldChange= function(dataDs,fldName, fldValue) {
		
		if(fldName == "provinceCode"){
			if(fldValue){
    			AreaDs.cityDs.fixedFilter('[parentAreaCode] == "'+fldValue+'"');
    			AreaDs.cityDs.filtered(true);
    		}else{
    			AreaDs.cityDs.fixedFilter('0');
    			AreaDs.cityDs.filtered(true);    	
    		}
			dataDs.setFieldValue("cityCode",null);
			dataDs.setFieldValue("districtCode",null);
		}else if(fldName == "cityCode"){
    		if(fldValue){
    			AreaDs.districtDs.fixedFilter('[parentAreaCode] == "'+fldValue+'"');
    			AreaDs.districtDs.filtered(true);		
    		}else{
    			AreaDs.districtDs.fixedFilter('0');
    			AreaDs.districtDs.filtered(true);
    		}
    		dataDs.setFieldValue("districtCode",null);
		}
	}
	
	//省市区级联
	addKeywordDs.onFieldChange( function(fldName, fldValue){
		fieldChange(addKeywordDs,fldName, fldValue);
	});
	criteriaDs.onFieldChange( function(fldName, fldValue){
		fieldChange(criteriaDs,fldName, fldValue);
	});
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'query'},
		{selector: '#btnImport', evt:'click', func:events.doImport, actionCode: 'edit'},
		{selector: '#btnDown', evt:'click', func:events.doDown, actionCode: 'edit'},
		
		{selector: '#btnNew', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnUpdate', evt:'click', func:events.doUpate, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnReplace', evt:'click', func:events.doReplace, actionCode: 'edit'}
		
	];
	Utils.autoPageSize(110);
	Utils.createAction('d_goodspayment', actions);
	jslet.ui.install(null,parent.globalModule.pageDone);
});
