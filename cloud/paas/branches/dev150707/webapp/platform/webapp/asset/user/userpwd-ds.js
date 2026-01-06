/**
 * Title: user 
 * Author: Terry.Zhong 
 * Date: 2015-04-15
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	//定义列的表头属性
	var userFldCfg = [{ name: 'userCode', type: 'S', length: 10, label: '用户名：', readOnly: true, displayWidth: 10},
	                  { name: 'oldPassword', type: 'S', length: 10, label: '原密码：', displayWidth: 10, required: true},
	                  { name: 'password', type: 'S', length: 10, label: '新密码：', displayWidth: 10, required: true},
	                  { name: 'confirmPassword', type: 'S', length: 10, label: '确认密码：', displayWidth: 10, required: true}
	];
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg);
	        		
	module.exports = DataSet;
});