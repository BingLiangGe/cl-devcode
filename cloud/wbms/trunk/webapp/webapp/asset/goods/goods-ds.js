define(function(require,exports,module){
	// 引入jslet包
	var $ = require('$'),jslet = require('jslet-ui'),Clui = require('clui');
	
	// 定义数据集对象
	var DataSet = {};
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'customerCode';
        }  else{
        	return 'customerName';
        }
	};
	
	var fldCfg =[{ name: 'goodsTypeId', type: 'N', visible:false},
	         { name: 'goodsTypeCode', type: 'S'},
	         { name: 'goodsTypeName', type: 'S'}];
	DataSet.goodstypeDs = jslet.data.createDataset('goodstypeDs', fldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	fldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'goodsTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', fldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});

	//所属仓库下拉框
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10, visible:false},
	                     { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//货物类型属性
	var typeAttrFldCfg  = [
								{ name: 'goodsTypeId', type: 'N'},{ name: 'goodsTypeName', type: 'S'},
								{ name: 'ext1', type: 'S'},{ name: 'ext2', type: 'S'},{ name: 'ext3', type: 'S'},{ name: 'ext4', type: 'S'},{ name: 'ext5', type: 'S'},
								{ name: 'ext6', type: 'S'},{ name: 'ext7', type: 'S'},{ name: 'ext8', type: 'S'},{ name: 'ext9', type: 'S'},{ name: 'ext10', type: 'S'}
	                       ];
	 DataSet.typeAttrDs = jslet.data.createDataset('typeAttrDs', typeAttrFldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	
	 
	//订单入库前的的提示清单显示配置
	var childTblFldCfg = [
	    { name:'goodsId', type:'N', label:'货物ID', displayWidth:10, visible:false},
  	    { name: 'goodsCode', type: 'N', length: 12, label: '货物编码',visible:true ,readOnly: true},
  	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false ,readOnly: true},
	    { name:'ext1', type:'S', label:'属性1', visible:false,displayWidth:6},
	    { name:'ext2', type:'S', label:'属性2', visible:false,displayWidth:6},
	    { name:'ext3', type:'S', label:'属性3', visible:false,displayWidth:6},
	    { name:'ext4', type:'S', label:'属性4', visible:false,displayWidth:6},
	    { name:'ext5', type:'S', label:'属性5', visible:false,displayWidth:6},
	    { name:'ext6', type:'S', label:'属性6', visible:false,displayWidth:6},
	    { name:'ext7', type:'S', label:'属性7', visible:false,displayWidth:6},
	    { name:'ext8', type:'S', label:'属性8', visible:false,displayWidth:6},
	    { name:'ext9', type:'S', label:'属性8', visible:false,displayWidth:6},
	    { name:'ext10', type:'S', label:'属性10', visible:false,displayWidth:6},
  	    { name: 'deleteAction',  type: 'S', displayOrder : 100 , length: 6, label: '操作'}
	];
	DataSet.childrenDs = jslet.data.createDataset('childrenDs',childTblFldCfg);
	 
	 
	//定义列的表头属性
	var goodsTblFldCfg = [
  			{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10, visible:false },
		    { name:'goodsCode', type:'S', label:'货物编码', displayWidth:10,visible:false},
		    { name:'barCode', type:'S', label:'货号', displayWidth:10,required:true},
		    { name:'goodsName', type:'S', label:'货物名称', displayWidth:10,required:true},
			{ name:'customerId', type:'N', label:'所属货主',displayWidth:10,lookupSource: "customerDs",required:true,editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
			{ name:'goodsTypeId', type:'N', label:'类型', displayWidth:10,lookupSource: "goodstypeDs",required:true},
			{ name:'packageTypeId', type:'N', label:'包装', displayWidth:10,lookupSource: "packageTypeDs",required:true},
			{ name:'brand', type:'S', label:'品牌', displayWidth:10},
			{ name:'length', type:'N', label:'长（cm）', displayWidth:8,visible:false},
		    { name:'width', type:'N', label:'宽（cm）', displayWidth:8,visible:false},
		    { name:'height', type:'N', label:'高（cm）', displayWidth:8,visible:false},
			{ name:'supplierName', type:'S', label:'供应商', displayWidth:10,length:60,required:true},
			{ name:'unitWeight', type:'N', label:'重量(kg)', displayWidth:8,length:11, scale: 2},
			{ name:'imgUrl', type:'S', label:'图片', displayWidth:5,visible:true},
			{ name: 'children', type: 'V', label: '明细列表', subDataset: DataSet.childrenDs}
	]; 
	DataSet.goodsDs = jslet.data.createDataset('goodsDs',goodsTblFldCfg);
	
	//货物查询条件
	DataSet.goodsCriteriaDs = DataSet.goodsDs.clone('goodsCriteriaDs', [ 'goodsCode', 'goodsName','customerId', 'packageTypeId', 'barCode','supplierName' ,'brand']);
	DataSet.goodsCriteriaDs.getField("goodsCode").required(false);
	DataSet.goodsCriteriaDs.getField("goodsName").required(false);
	DataSet.goodsCriteriaDs.getField("customerId").required(false);
	DataSet.goodsCriteriaDs.getField("packageTypeId").required(false);
	DataSet.goodsCriteriaDs.getField("barCode").required(false);
	DataSet.goodsCriteriaDs.getField("supplierName").required(false);
	DataSet.goodsCriteriaDs.getField("brand").required(false);
	
	
	//货物图片
	

	//浏览货物图片
	var goodsImgDialog = Clui.createDialog({
		title: '货物图片预览',
		contentId: 'goodsImgDialog',
		width: 310,
        height: 365,
        buttons:[]
	});
	
	var showGoodsImg = function(){
		goodsImgDialog.show();
	}
	
	var photoCellRender = {
        createCell: function (otd, colCfg) {
        	var  $div = $("<div/>"), $img = $("<img class='photo'/>").hide();
        	$div.css("text-align","center").css("width","30px").append("&nbsp;").append($img)
        	$(otd).append($div);
        },
        refreshCell: function (otd, colCfg) {
        	var _phontSrc = this.dataset().getFieldValue(colCfg.field);
        	var $otd= $(otd), $img = $otd.find(".photo");
        	if(_phontSrc){
        		$img.attr("src",_phontSrc);
        		$img.css("width","29px");
        		$img.show();
        		$img.on("click", showGoodsImg);
        	}else{
        		$img.hide();
        		$img.off("click", showGoodsImg);
        	}
        }
	};
	goodsTblCfg = { type: "DBTable", dataset: "goodsDs",readOnly:true, hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: true, rowHeight:30,
            columns: [{ field: "tenantId"},{ field: "goodsCode"}, 
                      { field: "imgUrl", cellRender: photoCellRender}, { field: "barCode"},{ field: "goodsName"},
                      { field: "customerId"},{ field: "goodsTypeId"},{ field: "packageTypeId"},
                      { field: "length"},{ field: "width"},{ field: "height"},
                      { field: "brand"},{ field: "supplierName"},{ field: "unitWeight"}
                     ]
    };
	
	
	

	
	//删除操作列
	var deleteCellRender = {
	        createCell: function (otd, colCfg) {
	        	var $div = $("<div/>") ,$span = $("<span/>");
	        	$div.css("text-align","center").append($span);
	        	$span.addClass("tbl-cell-event").css("cursor","pointer").text("删除")
	        	$span.on("click",function(){
	        		Clui.confirm("确认删除货物明细？",function(){
		        		rowDeleteAction();
	        		});
	        	})
	        	$(otd).append($div);
	        },
	        refreshCell: function (otd, colCfg) {
	        }
		};

	childTblCfg = { type: "DBTable", dataset: "childrenDs",readOnly:false, hasSeqCol: false, onlySpecifiedCol: true, rowHeight:34,
            columns: [
	                      { field: "goodsId"}, 
	                      { field: "goodsCode"},
	                      { field: "ext1"},{ field: "ext2"},{ field: "ext3"},
	                      { field: "ext4"},{ field: "ext5"},{ field: "ext6"},
	                      { field: "ext7"},{ field: "ext8"},{ field: "ext9"},{ field: "ext10"},
	                      { field: "deleteAction", cellRender: deleteCellRender}
                     ]
    };
	
	var rowDeleteAction = function(){
		DataSet.childrenDs.deleteRecord();
	}
	
	//货物数据查询
	DataSet.query = function(){
		DataSet.goodsDs.query( DataSet.goodsCriteriaDs.getRecord());
	}
	
	//清空查询条件
	DataSet.clear = function(){
		 DataSet.goodsCriteriaDs.cancel();
	}
	module.exports = DataSet;
});