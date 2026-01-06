/**
 * Title: user 
 * Author: Terry.Zhong 
 * Date: 2015-04-15
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Utils = require('common').utils,
	    Cache = require("bizcommon").bizcache;//引入缓存包
	var BizCommonUtils = require('bizcommon').bizutils;
	
	// 获取参数（wbms客户用户管理）
	var userid = Utils.request("userid");
	var readonly = Utils.request("readonly");
	
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	
	//定义列的表头属性
	var userFldCfg = [{ name: 'userId', type: 'N', length: 11, label: '用户ID', displayWidth: 10, visible: false},
	                  { name: 'userCode', type: 'S', length: 30, label: '用户账号', displayWidth: 10},
	                  { name: 'userName', type: 'S', length: 30, label: '用户姓名', displayWidth: 10},
	                  { name: 'branchCode', type: 'S', length: 30, label: '网点编码', displayWidth: 10, visible: false}
	];
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset: true});
	Cache.queryData("pub_user").done(function(users){
		Cache.queryData("pub_branch").done(function(branches){
			// 填充数据
			DataSet.dsUser.dataList(BizCommonUtils.filterByInnerCode(users, branches, user.innerCode));
			
			// wbms客户用户管理的重置密码设值
			if(userid) {
				for(var i in users){
					if(userid == users[i].userId) {
						//设置默认值
						DataSet.dsResetUserPwd.setFieldValue('userId', userid);
						DataSet.dsResetUserPwd.setFieldValue('userCode',  users[i].userCode);
						if(readonly){DataSet.dsResetUserPwd.readOnly(true);}
						break;
					}
				}
			}
		});
	});
	
	//定义列的表头属性
	var resetUserFldCfg = [{ name: 'userId', type: 'N', length: 11, label: '用户姓名', displayWidth: 10, required: true, lookup: {dataset: 'dsUser', returnFieldMap:{userId:'userId', userCode: 'userCode'}}},
	                       { name: 'userCode', type: 'S', length: 30, label: '用户账号', displayWidth: 10, readOnly: true},
	                       { name: 'password', type: 'S', length: 30, label: '用户密码', displayWidth: 10, readOnly: true}
	];
	DataSet.dsResetUserPwd = jslet.data.createDataset('dsResetUserPwd', resetUserFldCfg);
	
	module.exports = DataSet;
});