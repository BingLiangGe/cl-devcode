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
	    BizCache = require('common').bizcache;
	
	//网点类别
	var BRANCHTYPE_HEADQUARTERS = 1;	//总部
	
	// 引入数据源
	var DataSet = require("./masterplate-ds");
	
	// 取得当前网点编码
	var _branchCode = sessionStorage.branchCode;
	var _innerCode = sessionStorage.innerCode;
	var _settlementCenter = sessionStorage.settlementCenter;
	var _userCode = sessionStorage.userCode;
	var _branchType = sessionStorage.branchType;
	var _staffId = sessionStorage.staffId;
	
	// 获取参数
	var bocode = Utils.request("bocode");
	var settings = {
		bocode: bocode
	};
	
	// 用户授权弹出对话框
	var newDialog = Clui.createDialog({
		title : '用户授权',
		contentId : 'dialog',
		width: '80%',
        height: '500',
		buttons:[]
	});
	
	// wbms客户用户密码重置
	var newPasswordResetDialog = Clui.createDialog({
		title : '密码重置',
		contentId : 'passwordDialog',
		width: '50%',
        height: '270',
		buttons:[]
	});
	
	// 定义请求地址
	var queryUrl = "/cl-restapi/dynamicentity/query.do";
	var submitUrl = "/cl-restapi/dynamicentity/save.do";
	
	//员工姓名
	BizCache.queryData('pub_staff').done(function(data){
		DataSet.dsStaff.dataList(data);
	});
	
	//如果是用户定义新增，随机产生密码
	var password = null;
	if(bocode == 'pub_user' || bocode == 'pub_user_customer'){
		Utils.ajax({
			url : '/cl-restapi/user/getPassword.do',
			type : 'post',	
			async : true,
			data : {},
			success : function(data){
				password = data;
			}
		});
	}
	
	/**
	 * 事件组
	 */
	var events = {
		doQuery:function(){
			if(!dsCriteria.confirm()){
				dsTemplate.dataList(null);
				return ;
			}
			
			dsCriteria.setFieldValue('bocode', bocode);
			
			// 如果是职位、员工、员工类型、用户定义、客户、货物、网点基础资料的查询，则所属网点值为空的情况下用当前网点替换
			if(bocode == 'pub_position' || bocode == 'pub_staff' 
				|| bocode == 'pub_user' 
				|| bocode == 'pub_customer' || bocode == 'pub_goods'
			    || bocode == 'pub_branch' || bocode == 'pub_user_customer') {
				var value = dsCriteria.getFieldValue("branchCode");
				if(value) {
					dsCriteria.setFieldValue("branchCodeBackup", "1");
				} else {
					dsCriteria.setFieldValue("branchCodeBackup", "0");
				}
			}
			
			dsTemplate.query(dsCriteria.getRecord());
		},
		
		doCancel:function(){
			dsCriteria.dataList(null);
			
			// 为客户类型、车辆类型、车辆信息维护、车辆供应商、手续费、的财务中心设置默认值
	    	if(bocode == 'pub_customertype' ||　bocode == 'pub_vehicletype' 
	    		||　bocode == 'pub_vehicle' ||　bocode == 'pub_vehiclesupplier' 
	    		||　bocode == 'pub_servicefee' ) {
	    		//总部用户不设置默认值
	    		if(_branchType != BRANCHTYPE_HEADQUARTERS) {
	    			var branchCodeField = dsCriteria.getField('branchCode');
	    			if(branchCodeField){
		    			dsCriteria.setFieldValue('branchCode', _settlementCenter);
		    			dsCriteria.getField('branchCode').readOnly(true);
	    			}
	    		}
	    	}
	    	
	    	// 如果是职位、员工、员工类型、用户定义、客户、货物基础资料的查询，则所属网点值为空的情况下用当前网点替换
			if(bocode == 'pub_position' || bocode == 'pub_staff' 
				|| bocode == 'pub_user' 
				|| bocode == 'pub_customer' || bocode == 'pub_goods'
				|| bocode == 'pub_user_customer') {
				dsCriteria.setFieldValue("branchCodeBackup", "0");
			}
		},
		
		doInsert:function(){
			dsTemplate.insertRecord();
			dsTemplate.readOnly(false);
			
			// 如果是员工、客户基础资料的新增，则所属网点展示当前的用户所在网点
			if(bocode == 'pub_staff' || bocode == 'pub_customer') {
				dsTemplate.setFieldValue('branchCode', _branchCode);
				if(bocode == 'pub_customer'){
					var dsStaff = jslet.data.getDataset("pub_staff");
		        	if(dsStaff) {
						dsStaff.fixedFilter('([state] != 0)');								
						dsStaff.filtered(true);
		        	}
				}
			}
			
			// 如果是车辆信息基础资料的新增，则所属财务中心默认为当前网点的财务中心
			if(bocode == 'pub_vehicle') {
				dsTemplate.setFieldValue('branchCode', _settlementCenter);
			}
			
			//如果是用户定义新增，随机产生密码
			if(bocode == 'pub_user' || bocode == 'pub_user_customer'){
				dsTemplate.setFieldValue('password', password);
				dsTemplate.queryUrl('/cl-restapi/dynamicentity/query.do');
			}
			
			// 自动定位到第一个可输入框
			var fields = dsTemplate.getEditableFields();//字段名数组
			dsTemplate.focusEditControl(fields[0]);
			
			//wbms给客户用户管理添加默认值
	    	if(bocode == 'pub_user_customer') {
	    	    dsTemplate.setFieldValue('createTime', new Date());
	    	    dsTemplate.setFieldValue('creator', _staffId);
	    	    dsTemplate.setFieldValue('branchCode', _branchCode);
	    	}
		},
		
		doEdit:function(){
			if (bocode == 'pub_troubletype' ||　bocode == 'pub_fee') {
				var sysDefined = dsTemplate.getFieldValue('sysDefined');
				if(sysDefined == 0){
					dsTemplate.readOnly(false);
				}
			} else {
				dsTemplate.readOnly(false);
			}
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
			
			if (bocode == 'pub_troubletype' ||　bocode == 'pub_fee') {
				var sysDefined = dsTemplate.getFieldValue('sysDefined');
				if(sysDefined == 1){
					Clui.show("不能删除当前系统数据!");
					return;
				}
			} 
			
			Clui.confirm('您确认删除吗?',function(){
				dsTemplate.deleteRecord();
			});
		},
		
		doApply:function(){
			 var addStatus = dsTemplate.status();
			 
			 // 如果是手续费定义，需要回填手续费名称
			 if(bocode == 'pub_servicefee') {
				 dsTemplate.iterate(function(){
					 var fldText = this.getFieldText('feeCode');
					 this.setFieldValue('feeName', fldText);
				 });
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
				
				//wbms给客户用户管理随机生成密码
				if(bocode == 'pub_user_customer' && addStatus == 1) {
					Clui.alert('密码为：'+password).done(function() {
						Clui.alert(data.errorMessage);
					});	
				}else{
					Clui.alert(data.errorMessage);
				}
			});
		},
		
		doAuth: function() {
			//创建弹出窗
			var record = dsTemplate.getRecord();
			var userId = '';
			if(record && record.userId) {
				userId = record.userId;
			}
			$("#iframe").attr('src','../permission/userauth.html?userid=' + userId);
			newDialog.show();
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
				
				if(bocode == 'pub_staff' || bocode == 'w_pub_staff') {
					// 导出文件
					var data = dsTemplate.exportCsv({excludeFields: ['pdaPwd']});
					Utils.exportsGbkCSV(data, fileName);
				} else {
					// 导出文件
					var data = dsTemplate.exportCsv(true, true);
					Utils.exportsGbkCSV(data, fileName);
				}
			});
		},
		
		doPassword: function() {
			//创建弹出窗
			var record = dsTemplate.getRecord();
			var userId = '';
			if(record && record.userId) {
				userId = record.userId;
			}
			$("#password").attr('src','../user/resetpwd.html?userid=' + userId);
			newPasswordResetDialog.show();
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
		{selector: '#btnAuth', evt:'click', func:events.doAuth, actionCode: 'auth'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'query'},
		{selector: '#btnPassword', evt:'click', func:events.doPassword, actionCode: 'resetpwd'}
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
    			BizCache.queryData("pub_staff").done(function(staffs){
    				BizCache.queryData("pub_branch").done(function(branchs){
    					// 填充数据
    					var datas = Utils.filterByInnerCode(staffs, branchs, _innerCode);
    					dsStaff.dataList(datas);
    					
    					var dsStaffCriteria = jslet.data.getDataset("pub_staff_criteria");
						if(dsStaffCriteria) {
							dsStaffCriteria.dataList(datas);
						}
    				});
    			});
    		}
    	}
    	
    	// 根据当前用户财务中心过滤财务中心数据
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
    	
    	// 为客户类型、车辆类型、车辆信息维护、车辆供应商、手续费、的财务中心设置默认值
    	if(bocode == 'pub_customertype' ||　bocode == 'pub_vehicletype' 
    		||　bocode == 'pub_vehicle' ||　bocode == 'pub_vehiclesupplier' 
    		||　bocode == 'pub_servicefee') {
    		//总部用户不设置默认值
    		if(_branchType != BRANCHTYPE_HEADQUARTERS) {
    			var branchCodeField = dsCriteria.getField('branchCode');
    			if(branchCodeField){
	    			dsCriteria.setFieldValue('branchCode', _settlementCenter);
	    			dsCriteria.getField('branchCode').readOnly(true);
    			}
    		}
    	}

    	// 为车辆信息基础资料时，过滤所属供应商及车型类型的列表数据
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
        	
        	var dsStaff = jslet.data.getDataset("pub_staff");
        	if(dsStaff) {
        		BizCache.queryData("pub_staff").done(function(staffs){
					dsStaff.dataList(staffs);
					dsStaff.fixedFilter('([state] != 0)');								
					dsStaff.filtered(true);
    			});
        	}
        	// 选择所属网点之后过滤业务员列表即员工列表
        	dsCriteria.onFieldChange(function(fieldName, fieldValue) {
	     	    if(fieldName == "branchCode") {
		     	    // 过滤员工数据
		     	    var dsStaff = jslet.data.getDataset("pub_staff_criteria");
					dsStaff.fixedFilter('like([branchCode], "' + fieldValue + '%")');
					dsStaff.filtered(true);
	     	    }
        	});
        	dsTemplate.onFieldChange(function(fieldName, fieldValue) {
	     	    if(fieldName == "branchCode") {
		     	    // 过滤员工数据
		     	    var dsStaff = jslet.data.getDataset("pub_staff");
					dsStaff.fixedFilter('like([branchCode], "' + fieldValue + '%")');
					dsStaff.filtered(true);
	     	    }
        	});
    	}
    	
    	//新增用户时给用户名赋员工名称
    	if(bocode == 'pub_user' || bocode == 'pub_user_customer') {
        	dsTemplate.onFieldChange(function(fieldName, fieldValue) {
	     	    if(fieldName == "staffId") {
		     	    // 过滤员工数据
	     	    	var userName = DataSet.dsStaff.lookup('staffId',fieldValue,'staffName');
	     	    	dsTemplate.setFieldValue('userName',userName);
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
    					dsStaff.fixedFilter('([state] != 0)');								
    					dsStaff.filtered(true);
    				});
    			});
        	}
    	}
    	
    	//过滤客户
    	if(bocode == 'pub_user_customer') {
    		var dsCustomer = jslet.data.getDataset("pub_customer");
        	if(dsCustomer) {
        		BizCache.queryData("pub_customer").done(function(customers){
    				BizCache.queryData("pub_branch").done(function(branchs){
    					// 填充数据
    					var datas = Utils.filterByInnerCode(customers, branchs, _innerCode);
    					dsCustomer.dataList(datas);
    				});
    			});
        	}
    	}
    	
    	// 如果是员工，则需要过滤其下的无效的职位数据
    	if(bocode == 'pub_staff') {
    		var dsPosition = jslet.data.getDataset("pub_position");
    		var records = dsPosition.dataList();
    		var filter = '';
    		for(var i in records) {
    			if(records[i].state == 0) {
    				filter += '[positionId] !=' + records[i].positionId + '&&';
    			}
    		}
    		
    		if(filter) {
    			// 删除最后两个&&
    			filter = filter.substring(0, filter.length - 2);
    			dsTemplate.getField('positionId').lookup().editFilter(filter);
    		}
    	}
    	
    	// 如果是网点基础资料，则不用预加载数据
    	if(bocode != 'pub_branch') {
    		//过滤所属网点数据
        	var dsBranch = jslet.data.getDataset("pub_branch");
        	if(dsBranch) {
        		BizCache.queryData("pub_branch").done(
        		function(data){
        			dsBranch.dataList(data);
    				// 过滤当前的网点
        			dsBranch.fixedFilter('like([innerCode], "' + _innerCode + '%")');
        			dsBranch.filtered(true);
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
    		BizCache.queryData("pub_branch").done(function(data){
				DataSet.dsParentBranch.dataList(data);
				DataSet.dsParentBranch.fixedFilter('like([innerCode], "' + _innerCode + '%")');
				DataSet.dsParentBranch.filtered(true);
			});
    	}
    	
    	if(bocode == 'pub_material'){
    		BizCache.queryData("pub_material").done(function(data){
				DataSet.dsMaterial.dataList(data);
			});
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
	
	// 财务中心按编码及名称搜索
	window.doGetBranchCenterFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'settlementCenterCode';
		else return 'settlementCenterName';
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
	//按客户编码货名称搜索
	window.doGetConsumerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	//按省份编码货名称搜索
	window.doGetProvinceFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'provinceCode';
        }  else{
        	return 'provinceName';
        }
	};
	
	//按城市编码货名称搜索
	window.doGetCityFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'cityCode';
        }  else{
        	return 'cityName';
        }
	};
	
	//按县区称编码货名称搜索
	window.doGetDistrictFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'districtCode';
        }  else{
        	return 'districtName';
        }
	};
});