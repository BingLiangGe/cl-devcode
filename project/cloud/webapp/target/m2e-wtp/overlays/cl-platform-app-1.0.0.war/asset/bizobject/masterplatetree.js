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
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    Synchronizer = require("common").synchronizer,
	    Handlebars = require('handlebars'),
	    filesaver  = require('common').filesaver ,
	    BizCache = require('common').bizcache;
	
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
	var submitUrl = "/cl-restapi/dynamicentity/save.do";
	
	// 包装类型是否被使用的数据集
	var packageFldCfg=[
	    { name: 'packageTypeId', type: 'N', length: 10, label: '包装类型ID'},
	    { name: 'inUse', type: 'N', length: 10, label: '使用中'}
	];
	DataSet.dsPackageTypeFromInUse = jslet.data.createDataset('dsPackageTypeFromInUse',
			packageFldCfg, {keyField: 'packageTypeId',codeField: 'packageTypeId', nameField: 'packageTypeId',  autoRefreshHostDataset: true});
	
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
			//查询货物类型是否已经被使用
			DataSet.dsPackageTypeFromInUse.query();
		},
		doInsertChild: function(){
			if(!dsTemplate||!dsTemplate.dataList()||dsTemplate.dataList().length==0){
				Clui.show('请先查询数据，再做新增操作');
				return;
			}
			dsTemplate.readOnly(false);
			dsTemplate.insertChild();
			window.setTimeout(function(){
				var packageObj = dsTemplate.getRecord();
				//1. 新增的包装类型如果是一级节点，就可以选择货物类型；如果不是一级节点，就直接继承其父级节点的货物类型，并且不允许修改货物类型
				if(packageObj && packageObj.parentId === 0){
					dsTemplate.getField('goodsTypeId').disabled(false);
				}else if(packageObj && packageObj.parentId !== 0){
					dsTemplate.getField('goodsTypeId').disabled(true);
					var dsTemplateData = dsTemplate.dataList();
					var count = dsTemplateData.length;
					for(var i = 0;i < count; i++){
						if(dsTemplateData[i].packageTypeId == packageObj.parentId){
							//2. 当父级节点的货物类型变化以后，它的所有子节点的货物类型也要通过程序被修改
							dsTemplate.setFieldValue('goodsTypeId', dsTemplateData[i].goodsTypeId);
							break;
						}
					}
				}
			},1)
			
			$('#butInsertChild').attr('disabled', true);
			$('#butInsertSibling').attr('disabled', true);
			$('#butConfirm').attr('disabled', false);
		},
		
		doInsertSibling: function(){
			if(!dsTemplate||!dsTemplate.dataList()||dsTemplate.dataList().length==0){
				Clui.show('请先查询数据，再做新增操作');
				return;
			}
			dsTemplate.readOnly(false);
			dsTemplate.insertSibling();
			window.setTimeout(function(){
				var packageObj = dsTemplate.getRecord();
				//1. 新增的包装类型如果是一级节点，就可以选择货物类型；如果不是一级节点，就直接继承其父级节点的货物类型，并且不允许修改货物类型
				if(packageObj && packageObj.parentId === 0){
					dsTemplate.getField('goodsTypeId').disabled(false);
				}else if(packageObj && packageObj.parentId !== 0){
					dsTemplate.getField('goodsTypeId').disabled(true);
					var dsTemplateData = dsTemplate.dataList();
					var count = dsTemplateData.length;
					for(var i = 0;i < count; i++){
						var packageTypeId = dsTemplateData[i].packageTypeId;
						var goodsTypeId = dsTemplateData[i].goodsTypeId;
						if(packageTypeId == packageObj.parentId){
							dsTemplate.setFieldValue('goodsTypeId', goodsTypeId);
							break;
						}
					}
				}
			},1)
			$('#butInsertChild').attr('disabled', true);
			$('#butInsertSibling').attr('disabled', true);
			$('#butConfirm').attr('disabled', false);
		},
		//编辑
		doEdit:function(){
			dsTemplate.readOnly(false);
			window.setTimeout(function(){
				var packageObj = dsTemplate.getRecord();
				//1. 如果是一级包装类型就可以重新选择货物类型，否则允许编辑货物类型
				if(packageObj && packageObj.parentId === 0){
					dsTemplate.getField('goodsTypeId').disabled(false);
				}else if(packageObj && packageObj.parentId !== 0){
					dsTemplate.getField('goodsTypeId').disabled(true);
				}
			},1)
		},
		doDeleteRecord: function(){
			var packageTypeObj = dsTemplate.getRecord();
			if(!packageTypeObj){
				Clui.show('请选中行再删除');
				return;
			}
			
			//1. 验证包装是否已经被使用过
			var isFoundRoute = DataSet.dsPackageTypeFromInUse.find('[packageTypeId] == "'+ packageTypeObj.packageTypeId +'"');
    		if(isFoundRoute){
    			var obj = DataSet.dsPackageTypeFromInUse.getRecord();
    			if(obj && obj.inUse === 1){
    				Clui.show('该包装类型已经被使用，不能执行删除操作');
    				return;
    			}else{
    				Clui.confirm("是否要删除该包装类型",function(){
    					//确认
    					dsTemplate.deleteRecord();
    		    	},function(){
    		    		//取消
    	    	    })
    			}
    		}else{
    			Clui.confirm("是否要删除该包装类型",function(){
					//确认
					dsTemplate.deleteRecord();
		    	},function(){
		    		//取消
	    	    })
    		}
	    	$('#butConfirm').attr('disabled', false);
		},
		doConfirm: function(){
			var packageTypeData = dsTemplate.dataList();
			var count = packageTypeData.length;
			var dataIsCorrect = true;
			for(var i = 0; i < count; i++){
				//1. 获取该包装的父级包装
				var parentPackage = packageTypeData.filter(function(item){
				    return item.packageTypeId === packageTypeData[i].parentId;
				});
				//2. 判断其长宽高是否大于父级包装的长宽高
				if(parentPackage && parentPackage.length > 0
						&& (parentPackage[0].length < packageTypeData[i].length || parentPackage[0].width < packageTypeData[i].width 
								||parentPackage[0].height < packageTypeData[i].height)){
					dataIsCorrect = false;
					Clui.show('下级包装的长宽高不能大于其父级包装的长宽高');
					return;
				}
				//3. 包装体积不能大于99999999(cm³)
				if(packageTypeData[i].length && packageTypeData[i].width && packageTypeData[i].height
						&& Utils.accMul(Utils.accMul(packageTypeData[i].length, packageTypeData[i].width), packageTypeData[i].height) > 99999999){
					Clui.show('包装体积不能大于999999999立方厘米');
					return;
				}
			}
			dsTemplate.submit(settings).done(function(data){
				 if(!data) { 
				        return;
				    }
				Clui.show('保存成功。');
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
			var fileName = '货物包装.csv', data = dsTemplate.exportCsv(true, true);
			var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    filesaver(blob, fileName);
		},
	};
	

	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
	    {selector: '#btnSearch', evt:'click', func:events.doQueryByCriteria, actionCode: 'query'},
	    {selector: '#btnCancelCriteria', evt:'click', func:events.doCancelCriteria, actionCode: 'clear_criteria'},
	    {selector: '#butInsertChild', evt:'click', func:events.doInsertChild, actionCode: 'insert_child'},
	    {selector: '#butInsertSibling', evt:'click', func:events.doInsertSibling, actionCode: 'insert_sibling'},
	    {selector: '#btnEdit', evt:'click', func:events.doEdit, actionCode: 'edit'},
	    
	    {selector: '#butDeleteRecord', evt:'click', func:events.doDeleteRecord, actionCode: 'delete'},
	    {selector: '#butConfirm', evt:'click', func:events.doConfirm, actionCode: 'confirm'},
	    {selector: '#butCancel', evt:'click', func:events.doCancel, actionCode: 'cancel_data'},
	    {selector: '#btnExport', evt:'click', func:events.dsTableExports, actionCode: 'export'}
	];
	Utils.createAction(bocode, actions);
	
	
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
    	//TODO.测试的时候直接查询
    	//dsTemplate.query({'bocode': 'w_pub_packagetype'});
    	DataSet.dsPackageTypeFromInUse.queryUrl(queryUrl);
    	DataSet.dsPackageTypeFromInUse.query();
    	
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
    	
    	// 添加监听事件
    	dsTemplate.datasetListener(function(eventType, dataset) {
	 		if(eventType==jslet.data.DatasetEvent.AFTERSCROLL && dsTemplate.status() != 1) {
	 			dsTemplate.readOnly(true);
	 		}
     	});
    	//过滤客户类型数据
    	if(bocode == 'w_pub_packagetype') {
    		dsTemplate.onFieldChange(function(fieldName, fieldValue){
    			var packagetypeObj = dsTemplate.getRecord();
    			if(fieldName == 'goodsTypeId' && packagetypeObj && packagetypeObj.parentId === 0){
    				//递归改变所有子节点的货物类型
    				recursiveSetFieldGoodsTypeId(packagetypeObj.packageTypeId, packagetypeObj.goodsTypeId);
    				dsTemplate.getField('goodsTypeId').disabled(false);

    				// 修改完下级包装以后，把当前选中行设置为编辑状态
    				window.setTimeout(function(){
    					dsTemplate.readOnly(false);
    					var packageObj = dsTemplate.getRecord();
    					//1. 如果是一级包装类型就可以重新选择货物类型，否则允许编辑货物类型
    					if(packageObj && packageObj.parentId === 0){
    						dsTemplate.getField('goodsTypeId').disabled(false);
    					}else if(packageObj && packageObj.parentId !== 0){
    						dsTemplate.getField('goodsTypeId').disabled(true);
    					}
    				},35)
    			}
    		});
    	}
    	
    	// 加载页面
    	jslet.ui.install(null, parent.globalModule.pageDone);
    	
    	// 判断导出按钮是否可见
    	if(exportFlag && exportFlag == 1) {
    		$('#btnExport').show();
    	}
	};
	/**
	 * 递归给下级节点设置货物类型，子集的货物类型和其父级的货物类型一样
	 * 
	 * @param dataSet 数据集对象
	 * @param parentPackageTypeId 父级节点的包装类型ID
	 * @param goodsTypeId 货物类型ID
	 */
	function recursiveSetFieldGoodsTypeId(parentPackageTypeId, goodsTypeId){
		var oldRecno = dsTemplate.recno();
		try {
			dsTemplate.first();
			dsTemplate.disableControls();
			while(!dsTemplate.isEof()) {
				var childParentId = dsTemplate.getFieldValue('parentId');
				var childPackageTypeId = dsTemplate.getFieldValue('packageTypeId');
				if(childParentId && parentPackageTypeId == childParentId){
					dsTemplate.setFieldValue('goodsTypeId', goodsTypeId);
					recursiveSetFieldGoodsTypeId(childPackageTypeId, goodsTypeId);
				}
				dsTemplate.next();
			}
		}
		finally {
			dsTemplate.enableControls();
			dsTemplate.recno(oldRecno);
		}
	}
	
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