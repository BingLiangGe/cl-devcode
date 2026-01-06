/**
 * Title: template
 * Author: Terry.Zhong
 * Date: 2015-01-20
 * */
define(function(require){
	// 定义数据集对象
	var dsTemplate = null;
	
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    Synchronizer = require("common").synchronizer,
	    Handlebars = require('handlebars'),
	    filesaver = require('common').filesaver,
	    BizCache = require('common').bizcache;
	
	// 引入数据源
	var DataSet = require("./template-ds");
	
	// 取得当前网点编码
	var _branchCode = sessionStorage.branchCode;
	var _innerCode = sessionStorage.innerCode;
	var _settlementCenter = sessionStorage.settlementCenter;
	var _userCode = sessionStorage.userCode;
	var _branchType = sessionStorage.branchType;
	
	// 获取参数
	var bocode = Utils.request("bocode");
	var canDelete = Utils.request("delete");
	var settings = {
		bocode: bocode
	};
	
	// 定义请求地址
	var queryUrl = "/cl-restapi/dynamicentity/query.do";
	var submitUrl = "/cl-restapi/dynamicentity/save.do";
	
	/**
	 * 事件组
	 */
	var events = {
		doQuery:function(){
			dsTemplate.query(settings);
		},
		
		doInsert:function(){			
			dsTemplate.insertRecord();
			dsTemplate.readOnly(false);
			
			// 如果是员工、客户基础资料的新增，则所属网点展示当前的用户所在网点
			if(bocode == 'pub_staff' || bocode == 'pub_customer') {
				dsTemplate.setFieldValue('branchCode', _branchCode);
			}
			
			// 如果是车辆信息基础资料的新增，则所属财务中心默认为当前网点的财务中心
			if(bocode == 'pub_vehicle') {
				dsTemplate.setFieldValue('branchCode', _settlementCenter);
			}
			
			//如果是用户定义新增，随机产生密码
			if(bocode == 'pub_user' || bocode == 'pub_user_customer'){
				dsTemplate.queryUrl('/cl-restapi/user/getPassword.do');
				dsTemplate.query(settings).done(function(data){
					dsTemplate.setFieldValue('password', data);
				});
				dsTemplate.queryUrl('/cl-restapi/dynamicentity/query.do');
			}
			
			// 自动定位到第一个可输入框
			var fields = dsTemplate.getEditableFields();//字段名数组
			dsTemplate.focusEditControl(fields[0]);
		},
		
		doEdit:function(){
			dsTemplate.readOnly(false);
		},
		
		doDelete:function(){
			//如果是用户定义业务对象，那么在删除用户时需要判断是否是删除的当前登录用户，是：则不让删除，并且给出提示
			if(bocode == 'pub_user') {
				var userCode = dsTemplate.getFieldValue("userCode");
				if(userCode == _userCode) {
					Clui.show("不能删除当前登录账户!");
					return;
				}
			}
			Clui.confirm('您确认删除吗?',function(){
				dsTemplate.deleteRecord();
			});
		},
		
		doApply:function(){
			if(bocode == 'pub_servicefee'){
				// 当前编辑的记录
				var feeId = dsTemplate.getFieldValue("feeId");
				var feeName = dsTemplate.getFieldValue("feeName");
				
				// 循环遍历列表中数据
				var data = dsTemplate.dataList();
				if(feeName && data && data.length > 0){
					for(var i in data){
						var _feeId = data[i]["feeId"];
						var _feeName = data[i]["feeName"];
						
						if(feeId != _feeId && feeName==_feeName){  
							Clui.alert("手续费名称已存在，请重新输入手续费名称！");
							return false;
						 }
					 }
				}																					
			}
			
			dsTemplate.submit(settings).done(function(data){
				 if(!data) { 
				        return;
				    }
				// 取得当前租户ID
				var tenantId = sessionStorage.getItem("tenantId");
				tenantId = tenantId ? tenantId: 0;
					
				//@@check 严重：不能写死产品代码 - Tony
				// 刷新缓存
				BizCache.deleteDB('cl-tms-cache-' + tenantId, function(result) {
					BizCache.refresh(true, false);
				});
				
				//用户密码保存成功后设为'****'
				if(bocode == 'pub_user'  || bocode == 'pub_user_customer'){
					dsTemplate.setFieldValue('password', '****');
				}
				
				Clui.alert(data.errorMessage);
			});
		},
		
		doExport:function(){
			// 根据bocode查询业务对象名称
			BizCache.queryData("bo_bizobjectmeta").done(function(data){
				var fileName = '基础资料数据.csv';
				for(var i in data) {
					if(data[i].boCode == bocode) {
						fileName = data[i].boName + ".csv";
						break;
					}
				}
				
				// 导出文件
				var data = dsTemplate.exportCsv(true, true);
				var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
			    filesaver(blob, fileName);
			});
		}
	};
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnInsert', evt:'click', func:events.doInsert, actionCode: 'edit'},
		{selector: '#btnEdit', evt:'click', func:events.doEdit, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
		{selector: '#btnApply', evt:'click', func:events.doApply, actionCode: 'edit'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'query'}
	];
	Utils.createAction(bocode, actions);
	
	// 模板数据
	var data = {
		bocode: bocode,
		count: 4
	};
	
	var source = $('#tplTemplate').html();
	var template = Handlebars.compile(source);
	    
	// 展示运单界面
	$('#template').append(template(data));
	
	// 动态创建数据集
	var dsfactory = require('datasetfactory');
	dsfactory.createDataset(bocode);
	dsfactory.onAllDatasetCreated = function(data){
		// 取得数据集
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
	    		BizCache.queryData("pub_staff").done(function(staffs){
    				BizCache.queryData("pub_branch").done(function(branchs){
    					// 填充数据
    					var datas = Utils.filterByInnerCode(staffs, branchs, _innerCode);
    					dsStaff.dataList(datas);
    				});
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
	    			}   						
	    		});
    	}
    	
    	// 为车辆信息基础资料时，过滤所属供应商的列表数据
    	if(bocode == 'pub_vehicle') {
    		var dsVehicleSupplier = jslet.data.getDataset("pub_vehiclesupplier");
    		if(dsVehicleSupplier) {
    			dsVehicleSupplier.fixedFilter('([branchCode]=="' + _settlementCenter + '")');								
    			dsVehicleSupplier.filtered(true);
    		}
    		
    		//获取数据集,根据不同的财务中心带出对应的车辆类型
    		var pub_vehicle_edit= jslet.data.getDataset("pub_vehicle");
    		pub_vehicle_edit.onFieldChange(function(fieldName, fieldValue){
    			if(fieldName == "branchCode") {
    				var dsVehicleType = jslet.data.getDataset("pub_vehicletype");
    	    		if(dsVehicleType) {
    	    			dsVehicleType.fixedFilter('([branchCode]=="' + fieldValue + '")');
    	    			dsVehicleType.filtered(true);
    	    		}
	     	    }
    		});
    		
    		// 车辆类型按财务中心过滤
    		var dsVehicleType = jslet.data.getDataset("pub_vehicletype");
    		if(dsVehicleType) {
    			dsVehicleType.fixedFilter('([branchCode]=="' + _settlementCenter + '")');								
    			dsVehicleType.filtered(true);
    		}
    	}
    	
    	//过滤客户类型数据
    	if(bocode == 'pub_customer') {
	    	var dsCustomerType = jslet.data.getDataset("pub_customertype");
	    	if(dsCustomerType) {
	    		BizCache.queryData("pub_customertype").done(
	    		function(data){
	    			dsCustomerType.dataList(data);
    				dsCustomerType.fixedFilter('([branchCode]=="' + _settlementCenter + '")');								
    				dsCustomerType.filtered(true);
	    		});
	    	}
	    	
	    	dsTemplate.onFieldChange(function(fieldName, fieldValue) {
	     	    if(fieldName == "branchCode") {
		     	    // 过滤员工数据
		     	    var dsStaff = jslet.data.getDataset("pub_staff");
					dsStaff.fixedFilter('like([branchCode], "' + fieldValue + '%")');
					dsStaff.filtered(true);
	     	    }
        	});
    	}
    	
    	//过滤用户下的员工数据
    	if(bocode == 'pub_user') {
    		var dsStaff = jslet.data.getDataset("pub_staff");
        	if(dsStaff) {
        		BizCache.queryData("pub_staff").done(function(staffs){
    				BizCache.queryData("pub_branch").done(function(branchs){
    					// 填充数据
    					var datas = Utils.filterByInnerCode(staffs, branchs, _innerCode);
    					dsStaff.dataList(datas);
    				});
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
    				// 过滤当前的网点
        			dsBranchCode.fixedFilter('like([innerCode], "' + _innerCode + '%")');
        			dsBranchCode.filtered(true);
	    		});
	    	}
    	}
    	
    	// 如果是网点基础资料,则做如下处理
    	if(bocode == 'pub_branch') {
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
    		BizCache.queryData("pub_branch").done(
				function(data){
					DataSet.dsParentBranch.dataList(data);
					if(_branchType == 1) {
						// 中心的上级是总部
						DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==1)');
					} else if(_branchType == 2) {
						// 一级网点的上级是中心
						DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==2)');
		    		} else if(_branchType == 3) {
		    			// 二级网点的上级是一级网点
		    			DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==3)');
		    		} else {
		    			// 二级网点、同行不能使用该功能，应无数据展示
		    			DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==0)');
		    		}
		    		DataSet.dsParentBranch.filtered(true);
			});
        	
    		// 3.网点类型改变时触发上级网点数据变化
        	dsTemplate.onFieldChange(function(fieldName, fieldValue) {
	     	    if(fieldName == "branchType") {
	     	        // 根据网点类型过滤数据 1:总部(租户),2:中心,3:一级网点,4:二级网点,9:同行
	     	    	if(_branchType == 1) {
						if(fieldValue == 2) {
							// 租户添加中心，上级网点只能是租户
			     	    	DataSet.dsParentBranch.fixedFilter('([branchCode]=="' + _branchCode + '")');	
			    		} else if(fieldValue == 3) {
			    			// 租户添加一级网点，上级网点可能是所有中心
			    			DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==2)');
			    		} else if(fieldValue == 4) {
			    			// 租户添加二级网点，上级网点可能是所有一级网点
			    			DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==3)');
			    		} else if(fieldValue == 9) {
			    			// 租户添加同行，上级网点可能是所有中心
			    			DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==2)');
			    		}
					} else if(_branchType == 2) {
						if(fieldValue == 3) {
							// 中心添加一级网点，上级网点只能是本中心
							DataSet.dsParentBranch.fixedFilter('([branchCode]=="' + _branchCode + '")');
			    		} else if(fieldValue == 4) {
			    			// 中心添加二级网点，上级网点可能是本中心下的一级网点
			    			DataSet.dsParentBranch.fixedFilter('(like([innerCode], "' + _innerCode + '%") && [branchType]==3)');
			    		} else if(fieldValue == 9) {
			    			// 中心添加同行，上级网点只能是本中心
			    			DataSet.dsParentBranch.fixedFilter('([branchCode]=="' + _branchCode + '")');
			    		}
		    		} else if(_branchType == 3) {
		    			if(fieldValue == 4) {
		    				// 一级网点添加二级网点，上级网点只能是本一级网点
		    				DataSet.dsParentBranch.fixedFilter('([branchCode]=="' + _branchCode + '")');
			    		} 
		    		}
		     	    
		     	    DataSet.dsParentBranch.filtered(true);
	     	    }
        	});
    	}
    	
    	// 显示删除按钮
    	if(canDelete && canDelete == 0) {
    		$('#btnDelete').hide();
    	}
    	
    	// 添加监听事件
    	dsTemplate.datasetListener(function(eventType, dataset) {
	 		if(eventType==jslet.data.DatasetEvent.AFTERSCROLL && dsTemplate.status() != 1) {
	 			dsTemplate.readOnly(true);
	 		}
     	});
    	
    	// 加载页面
    	jslet.ui.install(null, parent.globalModule.pageDone);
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