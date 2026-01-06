/*
 * Title: loginlog 
 * Author: lmiky.lin 
 * Date: 2015-07-07
 */
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
		fldCfg=[] ,// 定义dataset结构对象
		DataSet = {} ;// 定义数据集对象
   	
	//查询
	fldCfg = [ 
	         {name : 'userName',type : 'S',length : 20,displayWidth : 10,label : '用户名' }, 
	         {name : 'productCode',type : 'S',length : 20,displayWidth : 10,label : '产品编码' },  
	         {name : 'loginTime',type : 'D',label : '登录时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 20, valueStyle: 1}, 
	];
	
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg);
	
	fldCfg = [ 
	         {name : 'logId' , type : 'N' , length : 20 , displayWidth : 10,label : '日志ID' , visible: false}, 
	         {name : 'userName' , type : 'S' , length : 15 , displayWidth : 10 , label : '用户名'}, 
	         {name : 'productCode' , type : 'S' , length : 15 , displayWidth : 10 , label : '产品编码'}, 
	  	     {name : 'loginTime' , type : 'D' ,label : '登录时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20},
	  	     {name : 'logoutTime' , type : 'D' ,label : '退出时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20},
	  	     {name : 'clientIp' , type : 'S' , length : 15 , displayWidth : 10 , label : '客户端IP'}, 
	];
		
	DataSet.dsLoginlog = new jslet.data.createDataset('dsLoginlog', fldCfg);
	module.exports = DataSet;
});