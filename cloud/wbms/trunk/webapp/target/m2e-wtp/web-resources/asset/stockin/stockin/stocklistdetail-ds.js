define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象

	 //定义列表头属性
		 var fldCfg = [
		               { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false,required: false ,readOnly:true},
		               { name: 'orderCode', type: 'S', length: 11, label: '订单编号',visible:false,readOnly:true},
		               { name: 'goodsCode', type: 'S', length: 30, label: '货物编码', displayWidth: 5 ,aggraded: true,readOnly:true},  
		               { name: 'goodsName', type: 'S', length: 30, label: '货物名称', displayWidth: 10,readOnly:true},   
		               { name: 'quantity', type: 'N', length: 30, label: '数量', displayWidth: 10 ,aggraded: true,readOnly:true}, 
		               { name:'warehouseCode', type:'S', label:'库位号', displayWidth:10,readOnly:true},
		               { name:'goodsTypeId', type:'N', label:'类型', displayWidth:10,readOnly:true},
		       	       { name:'packageTypeId', type:'N', label:'包装', displayWidth:10,readOnly:true},
		       	       { name:'supplierName', type:'S', label:'名称', displayWidth:10,readOnly:true},
			       	   { name:'unitWeight', type:'N', label:'重量(kg)', displayWidth:10, scale: 2,readOnly:true},
			    	   { name:'length', type:'N', label:'长(cm)', displayWidth:10, scale: 2,readOnly:true},
			    	   { name:'width', type:'N', label:'宽(cm)', displayWidth:10, scale: 2,readOnly:true},
			    	   { name:'height', type:'N', label:'高(cm)', displayWidth:10, scale: 2,readOnly:true},
			    	   { name: 'color', type: 'S', length: 30, label: '货物属性', displayWidth: 10,readOnly:true},
			    	   { name: 'goodsCode', type: 'S', length: 30, label: '条码', displayWidth: 10,readOnly:true},  
			    	   { name: 'lotno', type: 'S', length: 30, label: '批次号', displayWidth: 10,readOnly:true},
		       	       { name:'color', type:'S', label:'颜色', displayWidth:10, visible:false,readOnly:true},
		       	       { name:'size', type:'S', label:'大小', displayWidth:10,visible:false,readOnly:true},
		              ];
	 
	 // 创建上架清单表的数据集
	DataSet.dsOrderConfirmDetail = jslet.data.createDataset('dsOrderConfirmDetail', fldCfg);
	
	//增加详情链接
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '详情';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		DataSet.showPage();
        	}, 1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	
	
	 //显示清单明细,显示清单明细弹出框
	var detailDialog = Clui.createDialog({
		title: '入库上架详情',
		//contentId: 'detailDialog',
		contentId: 'detailDialogDetail',
		width: '95%',
        height: 600,
        buttons:[]
	});
	
	
	DataSet.showPage = function(){
		var pageUrl = "stocklistconfirmdetailitem.html";
		$("#detailFrame").attr('src',pageUrl);
		detailDialog.show();
	}
	
	dsOrderConfirmDetail = { type:'DBTable',dataset:'dsOrderConfirmDetail',readOnly:false,fixedCols:0,
            columns: [
                      {cellRender: 
                      commandCellRender, width:100, label:'操作'},
                      { field: "goodsCode" },
                      { field: "goodsName" },
                      {field:  "quantity"},
                      { field: "warehouseCode" },
                      { field: "goodsTypeId" },
                      { field: "packageTypeId" },
                      { field: "supplierName" },
                      { field: "unitWeight" },
                      { field: "length" },
                      { field: "width" },
                      { field: "height" },
                      { field: "color" },
                      { field: "lotno" },
                      ]
     };
	module.exports = DataSet;
});			  
				  