define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
            var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '权限配置';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
            	setTimeout(function(){
            		DataSet.showPage();
            	}, 1);
            };
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	
	//定义列的表头属性
	var roleFldCfg = [
	    { name: 'roleId', type: 'N', length: 12, label: '角色ID',visible:false},
		{ name: 'tenantId', type: 'N', length: 12, label: '租户ID',visible:false},
	   	{ name: 'branchCode', type: 'S', length: 50,required: true, label: '网点编号',visible:false},
	   	{ name: 'roleName', type: 'S', length: 50,required: true, unique: true, label: '角色名称', displayWidth: 12},
	   	{ name: 'createtime', type: 'D', label: '创建时间',dateFormat:'yyyy-MM-dd'},
	   	{ name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12},
	    {name : 'rowAction',  type: 'S', length: 30, label: '操作', displayWidth: 10, fixedValue:'权限配置',urlExpr: '"javascript:rowAction("+[roleId] + ",\'"+[branchCode] + "\')"',urlTarget:'_self'}
	]; 
	DataSet.dsRole = jslet.data.createDataset('role',roleFldCfg);
	DataSet.dsRole.readOnly(true);
	
	/**
	 * 点击弹出详情
	 */
	window.rowAction = function(roleId,branchCode) {
		if(roleId){
			DataSet.showPage(roleId,branchCode);
		}
	}
	module.exports = DataSet;
});