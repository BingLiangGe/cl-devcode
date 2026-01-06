/**
 * Title: template with query function
 * Author: Terry.Zhong
 * Date: 2015-04-21
 * */
define(function(require){
	// 定义数据集对象
	var dsCriteria = null;
	var dsTemplate = null;
	var dsTemplateSub = null;
	
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    Synchronizer = require("common").synchronizer,
	    Handlebars = require('handlebars'),
	    BizCache = require('common').bizcache;
	
	// 引入数据源
	var DataSet = require("./branch-ds");
	
	// 取得当前网点编码
	var _innerCode = sessionStorage.innerCode;
	var _branchType = sessionStorage.branchType;
	
	// 获取参数
	var bocode = Utils.request("bocode");
	var settings = {
		bocode: bocode
	};
	//产品编码
	var product = sessionStorage.productCode;
	// 定义请求地址
	var queryUrl = "/cl-restapi/dynamicentity/query.do";
	var submitUrl = "/cl-restapi/dynamicentity/save.do";
	
	/**
	 * 事件组
	 */
	var events = {
		doQuery:function(){
			dsCriteria.setFieldValue('bocode', bocode);

			var value = dsCriteria.getFieldValue("branchCode");
			if(value) {
				dsCriteria.setFieldValue("branchCodeBackup", "1");
			} else {
				dsCriteria.setFieldValue("branchCodeBackup", "0");
			}
			
			dsTemplate.query(dsCriteria.getRecord()).done(function(result){
				var treeData = Utils.sortTreeData(result.main, 'branchCode', 'parentBranch');
				dsTemplate.dataList(treeData);
			});
		},
		
		doCancel:function(){
			dsCriteria.dataList(null);
		},
		
		doInsert:function(){
			dsTemplate.insertRecord();
			dsTemplate.readOnly(false);
			
			// 新增时过滤数据
			doFilterData(true);
			
			// 自动定位到第一个可输入框
			var fields = dsTemplate.getEditableFields();//字段名数组
			dsTemplate.focusEditControl(fields[0]);
		},
		
		doEdit:function(){
			dsTemplate.readOnly(false);
		},
		
		doDelete:function(){
			Clui.confirm('您确认删除吗?',function(){
				dsTemplate.deleteRecord();
			});
		},
		
		doApply:function(){
		   dsTemplate.submit(settings).done(function(data){
			   if(!data) {
			        return;
			    }
				// 取得当前租户ID
				var tenantId = sessionStorage.getItem("tenantId");
				tenantId = tenantId ? tenantId: 0;
				
				//@@check 严重：不能写死产品代码 - Tony
				// 刷新缓存
				BizCache.deleteDB('cl-'+product.toLowerCase()+'-cache-' + tenantId, function(result) {
					//刷新网点缓存
					BizCache.refresh(true, false, queryBranch);
				});
				Clui.alert(data.errorMessage);
			});
		},
		
		doExport:function(){
		    var fileName = '网点维护.csv', data = dsTemplate.exportCsv(true, true);
		    Utils.exportsGbkCSV(data, fileName);
		}
	};
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnInsert', evt:'click', func:events.doInsert, actionCode: 'edit'},
		{selector: '#btnEdit', evt:'click', func:events.doEdit, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
		{selector: '#btnApply', evt:'click', func:events.doApply, actionCode: 'edit'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'query'}
	];
	Utils.createAction(bocode, actions);
	        	
	// 查询条件模板数据
	var dataQuery = {
		bocode: bocode + '_criteria',
		count: 4
	};
	var jsHtml = $('#jsQueryBody').html();
	var tplBody = Handlebars.compile(jsHtml);
	$('#tplQueryBody').append(tplBody(dataQuery));
	
	// 内容区的模板数据
	var dataBody = {
		bocode: bocode,
		count: 4
	};
	jsHtml = $('#jsBody').html();
	tplBody = Handlebars.compile(jsHtml);
	$('#tplBody').append(tplBody(dataBody));
	
	// 动态创建数据集
	var dsfactory = require('datasetfactory');
	if(product == 'TMS') {
		dsfactory.createDataset(['pub_branch', 'pub_branchsetting']);
	}else if(product=='DBMS'){
		dsfactory.createDataset(['pub_branch', 'd_pub_branchsetting']);	
	}else{
		dsfactory.createDataset(bocode);
	}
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
    	dsTemplate.fixedIndexFields('innerCode');
    	
    	if(product == 'TMS') {
    		dsTemplateSub = jslet.data.getDataset('pub_branchsetting');
        	dsTemplateSub.removeField('branchCode');
        	dsTemplate.addFieldFromDataset(dsTemplateSub);
    	}else if(product == 'DBMS'){
    		dsTemplateSub = jslet.data.getDataset('d_pub_branchsetting');
        	dsTemplateSub.removeField('branchCode');
        	dsTemplate.addFieldFromDataset(dsTemplateSub);
    	}
    	
    	// 如果是网点基础资料,则做如下处理
		// 1.过滤网点类型 1:总部(租户),2:中心,3:一级网点,4:二级网点,9:同行
		var records = DataSet.dsBranchType.dataList();
		var arrays = [];
		if(_branchType == 1) {
			// 总部
			arrays.push(records[0]);
			arrays.push(records[1]);
			arrays.push(records[2]);
			arrays.push(records[3]);
			arrays.push(records[4]);
			
			dsTemplate.getField('branchType').lookup().editFilter('[code] != "1"');
		} else if(_branchType == 2) {
			// 中心
			arrays.push(records[1]);
			arrays.push(records[2]);
			arrays.push(records[3]);
			arrays.push(records[4]);
			
			dsTemplate.getField('branchType').lookup().editFilter('[code] != "2"');
		} else if(_branchType == 3) {
			// 一级网点
			arrays.push(records[2]);
			arrays.push(records[3]);
			arrays.push(records[4]);
			
			dsTemplate.getField('branchType').lookup().editFilter('[code] != "3" && [code] != "9"');
		}
		DataSet.dsBranchType.dataList(arrays);
		
		// 2.过滤上级网点  1:总部(租户),2:中心,3:一级网点,4:二级网点,9:同行
		queryBranch();
    	
    	// 添加监听事件
    	dsTemplate.datasetListener(function(eventType, dataset) {
	 		if(eventType==jslet.data.DatasetEvent.AFTERSCROLL && dsTemplate.status() != 1) {
				dsTemplate.readOnly(true);
	 		}
     	});
    	
    	//生成树
    	buildTree();
    	
    	// 加载页面
    	jslet.ui.install(null, parent.globalModule.pageDone);
	};
	
	// 数据加载完成后执行
	dsfactory.onDatasetLoaded = function(data) {
		// 没有大区时不进行省份的过滤
		if(data == "pub_bigarea") {
			// 过滤省、片区、市及区县数据
			var dsBigArea = jslet.data.getDataset('pub_bigarea');
			if(dsBigArea && dsBigArea.dataList() && dsBigArea.dataList().length > 0) {
				// 过滤省、片区、市及区县数据
				var dsProvince = jslet.data.getDataset('pub_province');
				if(dsProvince) {
					dsProvince.filter('([areaCode]=="-1")');
					dsProvince.filtered(true);
				}
			}
		}
		
		if(data == "pub_province") {
			var dsBigArea = jslet.data.getDataset('pub_bigarea');
			// 没有大区时不进行省份的过滤
			if(dsBigArea && dsBigArea.dataList() && dsBigArea.dataList().length > 0) {
				// 过滤省、片区、市及区县数据
				var dsProvince = jslet.data.getDataset('pub_province');
				if(dsProvince) {
					dsProvince.filter('([areaCode]=="-1")');
					dsProvince.filtered(true);
				}
			}
		}
		
		if(data == "pub_area") {
			var dsArea = jslet.data.getDataset('pub_area');
			if(dsArea) {
				dsArea.filter('([areaCode]=="-1")');
				dsArea.filtered(true);
			}
		}
		
		if(data == "pub_city") {
			var dsCity = jslet.data.getDataset('pub_city');
			if(dsCity) {
				dsCity.filter('([areaCode]=="-1")');
				dsCity.filtered(true);
			}
		}
		
		if(data == "pub_district") {
			var dsDistrict = jslet.data.getDataset('pub_district');
			if(dsDistrict) {
				dsDistrict.filter('([areaCode]=="-1")');
				dsDistrict.filtered(true);
			}
		}
	};
	
	// 生成树
	function buildTree() {
		treeCfg = {
		    type: 'DBTreeView', 
			dataset: bocode, 
			displayFields: '[branchName]+"("+[branchCode]+")"',
		    hasCheckBox: false, 
		    expandLevel: 0
		};
	}
	
	// 过滤省、片区、市及区县数据
	function doFilterData(flag) {
		// 没有大区时不进行省份的过滤
		var dsBigArea = jslet.data.getDataset('pub_bigarea');
		if(dsBigArea && dsBigArea.dataList() && dsBigArea.dataList().length > 0) {
			var dsProvince = jslet.data.getDataset('pub_province');
			if(dsProvince) {
				dsProvince.filter('([areaCode]=="-1")');
				dsProvince.filtered(flag);
			}
		}
		
		var dsArea = jslet.data.getDataset('pub_area');
		if(dsArea) {
			dsArea.filter('([areaCode]=="-1")');
			dsArea.filtered(flag);
		}
		
		var dsCity = jslet.data.getDataset('pub_city');
		if(dsCity) {
			dsCity.filter('([areaCode]=="-1")');
			dsCity.filtered(flag);
		}
		
		var dsDistrict = jslet.data.getDataset('pub_district');
		if(dsDistrict) {
			dsDistrict.filter('([areaCode]=="-1")');
			dsDistrict.filtered(flag);
		}
	}
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 财务中心按编码及名称搜索
	window.doGetBranchCenterFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'settlementCenterCode';
		else return 'settlementCenterName';
	};
	
	// 获取上级网点
	function queryBranch() {
		// 根据当前用户财务中心过滤财务中心数据
    	var dsBranchCenter = jslet.data.getDataset("pub_branch_center");
    	if(dsBranchCenter) {
    		BizCache.queryData("view_settlementcenter").done(function(data){
    			dsBranchCenter.dataList(data);
			    dsBranchCenter.fixedFilter('like([innerCode], "' + _innerCode + '%")');
				dsBranchCenter.filtered(true);
				
				var datacenter = [], centerCodes = {};
				dsBranchCenter.first();
				var centerCode;
				while(!dsBranchCenter.isEof()) {
					centerCode = dsBranchCenter.getFieldValue("settlementCenterCode");
					if(!centerCodes[centerCode]) {
						centerCodes[centerCode] = dsBranchCenter.getRecord();
					}
					
					dsBranchCenter.next();
				}
				
				for(var centerCode in centerCodes) {
					datacenter.push(centerCodes[centerCode]);
				}
				dsBranchCenter.dataList(datacenter);
    		});
    	}
    	
		BizCache.queryData("pub_branch").done(function(data){
			DataSet.dsParentBranch.dataList(data);
			DataSet.dsParentBranch.fixedFilter('like([innerCode], "' + _innerCode + '%")');
			DataSet.dsParentBranch.filtered(true);
		});
	}
});