/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		clui = require('clui');
	
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');
	
	window.$ = window.jQuery = $;
	
	var Tree = require('bui/tree');
	
	var treeUser = null,treeBiz = null;
	
	// 获取参数
	var userid = Utils.request("userid");
	
	var URLS = {
		getusertree : "/cl-restapi/userauth/getusertree.do",
		getbiztree : "/cl-restapi/userauth/getbiztree.do",
		getuserauth : "/cl-restapi/userauth/getuserauth.do",
		saveuserauth:"/cl-restapi/permission/saveuserauth.do"
	}
	
	/*
	 * 提交数据 
	 */
	var submitData = function(_url){
		var userNodes = treeUser.getCheckedLeaf();
		if(!userNodes || userNodes.length < 1){
			clui.alert("请选择用户.",null, "error");
			return;
		}
		
		var bizNodes = treeBiz.getCheckedLeaf();		
		var arr = [] ;
		arr.push('ownerType=1');
		$.each(userNodes,function(i,node){
			arr.push('userIds='+node.id);
		});
		$.each(bizNodes,function(i,node){
			arr.push('actioncodes='+node.id);
			arr.push('bocodes='+node.parentId);
		});
		var param =arr.join("&");
		
		Funs.post(_url,param,function(data){
			 clui.show(data.message,"success");
	    });
	}
	
	//网点选择事件
	var selectUser = function(userId){
		var param = {userId:userId}
	    Funs.post(URLS['getuserauth'],param,function(data){
	    	if(!data || !data.rows){
    			return;
    		}
    		$.each(data.rows,function(i,nodeId){
    			treeBiz.setChecked(nodeId);
    		});
	    });
	};
	
	var Funs = {
		post : function(_url,_data, _callback){
			 var config = {
		    	url : _url,
		    	data: _data,
		    	dataType: 'json',
		    	successHandler : _callback
		    };
		    Utils.ajax(config);
		},
		builerUser: function (){
			Funs.post(URLS['getusertree'],null,function(data){
				 //由于这个树，不显示根节点，所以可以不指定根节点
			      treeUser = new Tree.TreeList({
			        render : '#treeUser',
			        nodes : data || [],
					checkType: 'all',
					height:500,
					showLine : true //显示连接线
			      });
			      
			      treeUser.render();
					
			      //绑定checked事件
				  treeUser.on('checkedchange',function(e){
					if(treeBiz != null && treeBiz != undefined){
						treeBiz.clearAllChecked();
					}
					var node = e.node;
					if(node.type !== 'USER'){
						return;
					}
					if(e.checked){
						var nodes = treeUser.getCheckedLeaf();
						if(nodes.length == 1){
							selectUser(nodes[0].id);
						}
					}
			      });
				  
				  // 如果用户不为空，则默认选中用户
				  if(userid){
					  treeUser.setChecked("U-" + userid);
				  }
			});
		},
		builerBiz: function (){
			Funs.post(URLS['getbiztree'],null,function(data){
				treeBiz = new Tree.TreeList({
					render : '#treeBiz',
					nodes : data.nodeList||[],
					checkType: 'all',
					height:500,
					showLine : true //显示连接线
				});
				treeBiz.render();
			});
		}
	};
	
	//初始化网点
	Funs.builerBiz();
	Funs.builerUser();
	
	//点击事件
	var actions =  [
		{selector: '#btnSubmit', evt:'click', func:function(){
			submitData(URLS["saveuserauth"]);
		}, actionCode: 'edit'}
	];
	
	BizUtils.createAction('auth_permission', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		top.globalModule.pageDone(menuId);
	});
});