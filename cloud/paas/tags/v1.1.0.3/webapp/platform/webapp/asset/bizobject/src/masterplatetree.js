/**
 * Title: template with query function
 * Author: Terry.Zhong
 * Date: 2015-04-21
 * */
define(function(require){
	// 定义数据集对象
	var dsCriteria = null;
	var dsTemplate = null;
	
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("utils"),
	    Clui = require("clui"),
	    Synchronizer = require("synchronizer"),
	    Handlebars = require('handlebars'),
	    Filesystem = require('filesystem'),
	    BizCache = require('bizcache');
	
	// 引入数据源
	var DataSet = require("./masterplate-ds");
	
	// 取得当前网点编码
	var _branchCode = sessionStorage.branchCode;
	var _innerCode = sessionStorage.innerCode;
	var _settlementCenter = sessionStorage.settlementCenter;
	var _userCode = sessionStorage.userCode;
	
	// 获取参数
	var bocode = Utils.request("bocode");
	var displayfields = Utils.request("displayfields");
	var exportFlag = Utils.request("export");
	var settings = {
		bocode: bocode
	};
	
	//定义树结构
	var treeCfg;
	
	// 定义请求地址
	var queryUrl = "/cl-restapi/packagetype/tree/find.do";
//	var queryUrl = "/cl-restapi/dynamicentity/query.do";
	var submitUrl = "/cl-restapi/dynamicentity/save.do";
	
	
	/**
	 * 事件组
	 */
	var events = {
		doQueryByCriteria: function(){
			dsCriteria.setFieldValue('bocode', bocode);
			dsTemplate.query(dsCriteria.getRecord());
		},
		doCancelCriteria: function(){
			dsCriteria.dataList(null);
		},
		doQuery:function(){
			dsTemplate.query({'bocode': bocode});
		},
		doInsertChild: function(){
			dsTemplate.insertChild();
			
			$('#butInsertChild').attr('disabled', true);
			$('#butInsertSibling').attr('disabled', true);
			$('#butConfirm').attr('disabled', false);
		},
		
		doInsertSibling: function(){
			dsTemplate.insertSibling();
			$('#butInsertChild').attr('disabled', true);
			$('#butInsertSibling').attr('disabled', true);
			$('#butConfirm').attr('disabled', false);
		},
		doDeleteRecord: function(){
			Clui.confirm("是否要删除该包装类型",function(){
					//确认
					dsTemplate.deleteRecord();
	    	   },function(){
	    		   //取消
	    	   })
	    	   $('#butConfirm').attr('disabled', false);
		},
		doConfirm: function(){
			dsTemplate.submit(settings).done(function(data){
				events.doQuery();
			});
			$('#butInsertChild').attr('disabled', false);
			$('#butInsertSibling').attr('disabled', false);
		},
		
		doCancel: function(){
			dsTemplate.cancel();
			$('#butInsertChild').attr('disabled', false);
			$('#butInsertSibling').attr('disabled', false);
			$('#butConfirm').attr('disabled', false);
		},
		//14. 导出
		dsTableExports: function(e){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '货物包装.csv', data = dsTemplate.exportCsv(true, true);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
		},
	};
	
	/**
	 * 动态为按钮绑定事件
	 */
	var eventMap = {
		'#btnSearch click': events.doQueryByCriteria,
		'#btnCancelCriteria click': events.doCancelCriteria,
		'#butInsertChild click': events.doInsertChild,
		'#butInsertSibling click': events.doInsertSibling,
		'#butDeleteRecord click': events.doDeleteRecord,
		'#butConfirm click': events.doConfirm,
		'#butCancel click': events.doCancel,
		'#btnExport click': events.dsTableExports,
	};
	Utils.fireEvent(eventMap);
	
	
	// 查询条件模板数据
	var dataQuery = {
		bocode: bocode + '_criteria',
		count: 3
	};
	var jsHtml = $('#jsQueryBody').html();
	var tplBody = Handlebars.compile(jsHtml);
	$('#tplQueryBody').append(tplBody(dataQuery));
	
	// 内容区的模板数据
	var dataBody = {
		bocode: bocode,
		count: 4,
		displayfields: displayfields
	};
	var jsHtml = $('#jsBody').html();
	var tplBody = Handlebars.compile(jsHtml);
	$('#tplBody').append(tplBody(dataBody));
	
	// 动态创建数据集
	var dsfactory = require('datasetfactory');
	dsfactory.createDataset(bocode);
	dsfactory.onAllDatasetCreated = function(data){
		
		// 取得查询数据集
		dsCriteria = jslet.data.getDataset(bocode + '_criteria');
		
		// 新增字段
	    var fldObj = jslet.data.createStringField('bocode', 30);
	    fldObj.label('业务对象编码');
	    fldObj.visible(false);
	    dsCriteria.addField(fldObj);
	    
	    fldObj = jslet.data.createStringField('branchCodeBackup', 30);
	    fldObj.label('所属网点的备份值');
	    fldObj.visible(false);
	    dsCriteria.addField(fldObj);
	    
	    // 插入空数据
		dsCriteria.insertRecord();
		
		// 取得业务对象数据集
    	dsTemplate = jslet.data.getDataset(bocode);
    	dsTemplate.queryUrl(queryUrl);
    	dsTemplate.submitUrl(submitUrl);
    	
    	// 启用规则
    	dsTemplate.enableContextRule();
    	
    	// 如果是员工基础资料，则不用预加载数据
    	if(bocode != 'pub_staff') {
    		// 过滤员工数据
    		var dsStaff = jslet.data.getDataset("pub_staff");
    		if(dsStaff) {
    			BizCache.queryData("pub_staff").done(
					function(data){
						dsStaff.dataList(data);
						if(data) {
							dsStaff.fixedFilter('([branchCode]=="' + _branchCode + '")');								
							dsStaff.filtered(true);
						}
					});
    		}
    	}
    	
    	// 过滤财务中心数据
    	var dsBranchCenter = jslet.data.getDataset("pub_branch_center");
    	if(dsBranchCenter) {
    		BizCache.queryData("view_settlementcenter").done(
    		function(data){
    			dsBranchCenter.dataList(data);
    			if(data) {
    			    dsBranchCenter.fixedFilter('like([branchCode], "' + _branchCode + '%")');	
    				dsBranchCenter.filtered(true);
    			}
    		});
    	}
    	
    	// 为车辆类型的账务中心设置默认值
    	if(bocode == 'pub_vehicletype') {
    		var dsVehicleType = jslet.data.getDataset(bocode + "_criteria");
    		if(dsVehicleType) {
    			dsVehicleType.setFieldValue('branchCode', _settlementCenter);
    		}
    	}
    	
    	//过滤客户类型数据
    	if(bocode == 'pub_customer') {
    		var dsCustomerType = jslet.data.getDataset("pub_customertype");
        	if(dsCustomerType) {
        		BizCache.queryData("pub_customertype").done(
        		function(data){
        			dsCustomerType.dataList(data);
        			if(data) {
        				dsCustomerType.fixedFilter('([branchCode]=="' + _settlementCenter + '")');								
        				dsCustomerType.filtered(true);
        			}
        		});
        	}
    	}
    	
    	//过滤用户下的员工数据
    	if(bocode == 'pub_user') {
    		var dsStaff = jslet.data.getDataset("pub_staff");
        	if(dsStaff) {
        		BizCache.queryData("pub_staff").done(
        		function(data){
        			dsStaff.dataList(data);
        			if(data) {
        				dsStaff.fixedFilter('like([branchCode], "' + _branchCode + '%")');	
        				dsStaff.filtered(true);
        			}
        		});
        	}
    	}
    	
    	// 如果是网点基础资料，则不用预加载数据
    	if(bocode != 'pub_branch') {
    		//过滤所属网点数据
        	var dsBranchCode = jslet.data.getDataset("pub_branch");
        	if(dsBranchCode) {
        		BizCache.queryData("pub_branch").done(
        		function(data){
        			dsBranchCode.dataList(data);
        			if(data) {
        				// 过滤当前的网点
            			dsBranchCode.fixedFilter('like([innerCode], "' + _innerCode + '%")');
            			dsBranchCode.filtered(true);
        			}
        		});
        	}
    	}
    	
    	// 加载页面
    	jslet.ui.install(null, parent.globalModule.pageDone);
    	
    	// 判断导出按钮是否可见
    	if(exportFlag && exportFlag == 1) {
    		$('#btnExport').show();
    	}
	};
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	//供应商模糊查询
	window.doGetSupplierFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'supplierCode';
		else return 'supplierName';
	};
	
	// 货物按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
});