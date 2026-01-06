/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		utils = require('common').utils,
		clui = require('clui'),
		DataSet = require('./role-ds');
	
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = utils.request('menuId');
	
	window.$ = window.jQuery = $;
	
	var Tree = require('bui/tree');
	var Tab = require('bui/tab');
	
	// 取得各个数据集
	var dsRole = DataSet.dsRole;
	
	//当前选择的网点编码
	var currentCode = null;
	
	//按钮和字段是否禁用
	var isDisable = true, isChange = false;
	
	//业务动作树形
	var treeBiz = null,treeUser = null;
	
	// 初始化控件
	dsRole.submitUrl('/cl-restapi/role/save.do');
	dsRole.queryUrl('/cl-restapi/role/find.do');
	dsRole.recordClass('com.chenlai.cloud.paas.permission.function.entity.Role');
	
	//表格滚动时间监听
	dsRole.datasetListener(function(evtType){
		if( evtType ===jslet.data.DatasetEvent.AFTERINSERT || 
			evtType ===jslet.data.DatasetEvent.AFTERUPDATE || 
			evtType ===jslet.data.DatasetEvent.AFTERDELETE ) {
			isChange = true;
		}
	});
	
	// 送货详情弹出框
	var dialogRoleConfig = clui.createDialog({
		title: '角色授权',
		contentId: 'dialogRoleConfig',
		width: 800,
        height: 450,
        buttons: []
	});
	
	//弹出框保存事件
	dialogRoleConfig.saveHandler = function(){
		var roleId = this.roleId;
		var branchCode = this.branchCode;
		submitData(roleId);
	}
	
	var URLS = {
		saveroledata:"/cl-restapi/role/saveroledata.do",
		roledata:"/cl-restapi/roleauth/roledata.do",
		branchdata:"/cl-restapi/roleauth/branchdata.do"
	};
	
	var Funs = {
		post : function(_url,_data, _callback){
			 var config = {
		    	url : _url,
		    	data: _data,
		    	dataType: 'json',
		    	successHandler : _callback
		    };
		    utils.ajax(config);
		}
	};
	
	/**
	 * 提交数据 
	 */
	var submitData = function(roleId){
		var bizNodes = treeBiz.getCheckedLeaf();
		if(!bizNodes ||bizNodes.length < 1){
			clui.alert("请选择业务权限.");
			return;
		}
		var arr = [] ;
		arr.push('roleId='+roleId);

		//新增codes
		$.each(bizNodes,function(i,node){
			arr.push('bocodes='+node.parentId);
			arr.push('actioncodes='+node.id);
		});
		
		var userNodes = treeUser.getCheckedLeaf();
		//新增codes
		$.each(userNodes,function(i,node){
			arr.push('userIds='+node.id);
		});
		
		var param =arr.join("&");
		//提交角色数据
		Funs.post(URLS["saveroledata"], param , function(data){
			clui.show(data.message,"success");
			isChange = false;
		});
	};
	
	// 弹出详情页
	DataSet.showPage = function(roleId,branchCode){
		var param = {roleId:roleId ,branchCode : branchCode  };
		Funs.post(URLS["roledata"], param , function(data){
			//打开窗口
			dialogRoleConfig.show();
			
			//清空原文本
    		$("#treeBiz").empty();
    		treeBiz = new Tree.TreeList({
    		     render : '#treeBiz',
    		     nodes : data.biz,
    		     height: 300,
    		     checkType: 'all',
    		     showLine : true //显示连接线
    		});
    		treeBiz.render();
    		
    		//清空原文本
    		$("#treeUser").empty();
    		treeUser = new Tree.TreeList({
    		     render : '#treeUser',
    		     nodes : data.user,
    		     height: 300,
    		     checkType: 'all',
    		     showLine : true //显示连接线
    		});
    		treeUser.render();
    		
    		//设置角色
    		dialogRoleConfig.roleId = roleId;
    		
    		//设置网点编号
    		dialogRoleConfig.branchCode = branchCode;
		});
	};
	
	var events = {
		find:function(branchCode){
			isChange = false;
			currentCode = branchCode;
			dsRole.query({'branchCode':branchCode});
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnNew', evt:'click', func:function(){
			dsRole.appendRecord();
			dsRole.setFieldValue("rowAction","");
			dsRole.setFieldValue('branchCode', currentCode);
			
			// 自动定位到输入框
			dsRole.focusEditControl('roleName');
		}, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:function(){
			dsRole.submit().done(function(){
				isChange = false;
				dsRole.query({'branchCode':currentCode});
				clui.show("保存成功。","success");
			});	
		}, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:function(){
			clui.confirm("确定删除该角色吗？" ,function(){
				//确定操作
				dsRole.deleteRecord();
			});
		}, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:function(){
			// 保存事件
			dialogRoleConfig.saveHandler();
		}, actionCode: 'edit'}
	];
	
	BizUtils.createAction('auth_role', actions);
	
	//按钮和文本修改为可操作
	var enableBtnAndTxt = function(){
		isDisable = false;
		if(!isDisable){
			$("#btnNew").removeAttr("disabled");
			$("#btnSubmit").removeAttr("disabled");
			$("#btnDelete").removeAttr("disabled");
			DataSet.dsRole.readOnly(false);
		}
	};
	
	//网点选择事件
	var selectBranch = function(ev){
		var branchCode = ev.item.id;
		
		//按钮和文本修改为可操作
		enableBtnAndTxt();
		
		//判断选择的网点是否与原来一致
		if(branchCode === currentCode){
			return;
		}
		
		//判断选择的网点如果与当前网点一致，则直接返回
		if(currentCode === branchCode){
			return;
		}
		
		if(isChange){
			//数据已改变
			clui.confirm("角色数据未保存，请确认是否继续切换网点。" ,function(){
				//确定操作
				events.find(branchCode);
			},function(){
				//取消操作
				treeBranch.setSelectedByField(currentCode);
			});
		}else{
			//数据未改变
			events.find(branchCode);
		}
	}
	
	var builderTab	= function(){
		 //实例化权限选项卡
		clui.createTabPanel();
	};
	
	/**
	 * 初始化网点
	 */
	var intiBranch = function(){
	    //提交角色数据
		Funs.post(URLS["branchdata"], null , function(data){
			treeBranch = new Tree.TreeList({
	   		    render : '#treeBranch',
	   		    nodes : data,
	   		    height: 500,
	   		    showLine : true //显示连接线
	   		});
	   		treeBranch.render();
	   		treeBranch.on('itemclick',selectBranch);
		});
	};
	
	//初始化网点
	intiBranch();
	
	//初始化弹出窗口的选项卡
	builderTab();
	
	// 展示jslet控件效果
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});
});