/**
 * Title: menu
 * Author: Lance.Lin
 * Date: 2015-01-22
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./menu-ds');
	
	var BizUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	
	var TreePicker = require('bui/extensions/treepicker');
	var Tree = require('bui/tree');
	
	// 取得各个数据集
	var dsMenu = DataSet.dsMenu,
		dsParentMenu = DataSet.dsParentMenu;
	
	//事件来源
	var sourceEvent = null; //表格滚动  = scroll
	
	// 初始化控件
	dsMenu.submitUrl('/cl-restapi/menu/save.do');
	dsMenu.recordClass('com.chenlai.cloud.paas.ui.entity.Menu');
	dsMenu.queryUrl('/cl-restapi/menu/queryMenu.do');
	
	//父菜单名称下拉框
	dsParentMenu.queryUrl('/cl-restapi/menu/queryparentmenu.do');
	dsParentMenu.query();
	dsParentMenu.recordClass('com.chenlai.cloud.paas.ui.entity.Menu');
	
	//启用事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:function(){dsMenu.query(dsMenu.getRecord());}, actionCode: 'query'},
		{selector: '#btnNew', evt:'click', func:function(){dsMenu.appendRecord();dsMenu.focusEditControl("productCode");}, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:function(){dsMenu.submit();}, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:function(){dsMenu.deleteRecord();}, actionCode: 'edit'}
	];
	
	BizUtils.createAction('ui_menu', actions);
	        	
	//菜单监听滚动事件
	dsMenu.datasetListener(function(evtType){
		if( evtType ===jslet.data.DatasetEvent.AFTERSCROLL) {
			var boCode = dsMenu.getFieldValue("boCode");
			var actionCode = dsMenu.getFieldValue("actionCode");
			//设置事件来源
			sourceEvent = "scroll";
			//设置业务对象编号
			setBoCodeVal(boCode);
			//加载业务动作数据
			loadActionData(boCode,actionCode);
		}
	});
	
	var Funs = {
		post : function(_url,_data, _callback){
			 var config = {
		    	url : _url,
		    	data: _data,
		    	dataType: 'json',
		    	successHandler : _callback
		    };
			Utils.ajax(config);
		}
	}
	
	var  bocodePicker  = null;
	/**
	 * 初始化业务对象和动作控件
	 */
	var initBizBox = function(){
		var url = "/cl-restapi/bizview/getbiztree.do";
		Funs.post(url,null, function(data){
			var  tree = new Tree.TreeList({
		        nodes : data.nodeList || [],
				height : 200,
		        dirSelectable : false,//阻止树节点选中
		        showLine : true //显示连接线
		    });
			bocodePicker = new TreePicker({
		        trigger : '#txtBoCode', 
		        width:300,  //指定宽度
				height:200,
		        children : [tree] //配置picker内的列表
		    });
			bocodePicker.on("selectedchange",function( e ){
				//来自表格滚动事件，不需要处理actionCode，滚动事件会处理。
				if(sourceEvent !== "scroll"){
					var bocode = e.value;
					dsMenu.setFieldValue("boCode", bocode);
					//不等于空才执行
					if(bocode){
						loadActionData(bocode);
					}
				}
			});
			bocodePicker.render();
		});
	}
	
	//清空业务动作编号
	var setBoCodeVal = function(boCode){
		bocodePicker.setSelectedValue(boCode);
	}
	
	//业务动作编号选择框
	var selectAction = $("#selectAction");
	//监听业务动作修改事件
	selectAction.on("change",function(){
		if(sourceEvent !== "scroll"){
			dsMenu.setFieldValue("actionCode", $(this).val());
		}
	});
	
	//清空业务动作编号
	var setActionCodeVal = function(actionCdoe){
		selectAction.val(actionCdoe);
		dsMenu.setFieldValue("actionCode", actionCdoe);
	}
	
	//加载action数据
	var loadActionData = function(boCode,checkCode){
		//事件来源清空
		sourceEvent = null;
		//清空原有选项
		if(!boCode){
			selectAction.empty();
			setActionCodeVal("");
			return;
		}
		
		//动态获取业务动作编号
		var url = "/cl-restapi/bizview/getactionitems.do";
		var param = {"boCode" : boCode };
		Funs.post(url, param , function(data){
			selectAction.empty();
			if($.isArray(data.items) && data.items.length > 0){
				selectAction.append($("<option/>"));
				$.each(data.items,function(i,item){
					var opt = $("<option/>");
					opt.attr("value",item.actionCode).text(item.actionName);
					selectAction.append(opt);
				});
			}
			//判断actionCode是否有值
			setActionCodeVal(checkCode);
		});
	}	
	
	//初始化业务编号 控件
	initBizBox();
	
	// 展示jslet控件效果
	jslet.ui.install(null,function() {
		parent.globalModule.pageDone(menuId);
	});
});
