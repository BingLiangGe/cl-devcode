define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Clui = require('clui');
	
	// 定义数据集对象
	var DataSet = {};
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
	
	
	//寄件客户/收件客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:5 },
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 60, displayWidth:10, visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	 
	//包装类型数据源
	fldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', fldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});

	//定义列的表头属性
	var tblFldCfg = [
	        { name:'barCode', type:'S', label:'货号', displayWidth:10,required:true,mergeSame:true},
			{ name:'goodsName', type:'S', label:'货物名称', displayWidth:10,required:true},
			{ name:'customerId', type:'N', label:'货主名称', displayWidth:10,lookupSource: "customerDs"},
			{ name:'ext1', type:'S', label:'属性1', visible:false, displayWidth:6},
		    { name:'ext2', type:'S', label:'属性2', visible:false, displayWidth:6},
		    { name:'ext3', type:'S', label:'属性3', visible:false, displayWidth:6},
		    { name:'ext4', type:'S', label:'属性4', visible:false, displayWidth:6},
		    { name:'ext5', type:'S', label:'属性5', visible:false, displayWidth:6},
		    { name:'ext6', type:'S', label:'属性6', visible:false, displayWidth:6},
		    { name:'ext7', type:'S', label:'属性7', visible:false, displayWidth:6},
		    { name:'ext8', type:'S', label:'属性8', visible:false, displayWidth:6},
		    { name:'ext9', type:'S', label:'属性8', visible:false, displayWidth:6},
		    { name:'ext10', type:'S', label:'属性10', visible:false, displayWidth:6},
			{ name:'beginQty', type:'N', label:'期初数量', displayWidth:6},
			{ name:'stockinQty', type:'N', label:'入库数量', displayWidth:6},
			{ name:'stockoutQty', type:'N', label:'出库数量', displayWidth:6},
			{ name:'endQty', type:'N', label:'期末数量', displayWidth:6},
			{ name:'goodsTypeId', type:'N', label:'类型', displayWidth:10,visible:false},
			{ name:'packageTypeId', type:'N', label:'包装', displayWidth:10,lookupSource: "packageTypeDs"},
			{ name:'brand', type:'S', label:'品牌', displayWidth:10},
			{ name:'supplierName', type:'S', label:'供应商', displayWidth:10},			
			{ name:'imgUrl', type:'S', label:'图片', displayWidth:6}
	]; 
	DataSet.reportDs = jslet.data.createDataset('reportDs',tblFldCfg);
	
	//货物查询条件
	DataSet.criteriaDs = jslet.data.createDataset('criteriaDs', [
	    { name: 'barCodes', type: 'S', label:'货号', editControl:'DBTextArea',length:5000},  
	    { name: 'customerId', type: 'N', label:'货主名称', lookup: {dataset:"customerDs"}, editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	    { name: 'transdate', type: 'D', label: '查询时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true, valueStyle: 1},
	 ]);
	
	//浏览货物图片
	var goodsImgDialog = Clui.createDialog({
		title: '',
		contentId: 'goodsImgDialog',
		width: 280,
        height: 300,
        buttons:[]
	});
	
	
	
	var showGoodsImg = function(){
		goodsImgDialog.show();
	}
	
	var photoCellRender = {
        createCell: function (otd, colCfg) {
        	var $img = $("<img/>").hide();
        	$(otd).append($img);
        },
        refreshCell: function (otd, colCfg) {
        	var _phontSrc = this.dataset().getFieldValue(colCfg.field);
        	var $otd= $(otd), $img = $otd.children("img");
        	if(_phontSrc){
        		$img.attr("src",_phontSrc);
        		$img.css("width","28px");
        		$img.show();
        		$otd.on("click", showGoodsImg);
        	}else{
        		$img.hide();
        		$otd.off("click", showGoodsImg);
        	}
        }
    };
	
	
	dataTblCfg = { type: "DBTable", dataset: "reportDs",readOnly:true, hasSeqCol: true,hasSelectCol:false, onlySpecifiedCol: true, rowHeight:28,
			columns: [
			          { field: "imgUrl", cellRender: photoCellRender},
			          { field: "barCode" }, { field: "goodsName" }, { field: "customerId" }, 
			          { field: "ext1" }, { field: "ext2" }, { field: "ext3" },
			          { field: "ext4" }, { field: "ext5" }, { field: "ext6" },
			          { field: "ext7" }, { field: "ext8" }, { field: "ext9" },
			          { field: "ext10" }, { field: "beginQty" }, { field: "stockinQty" },
			          { field: "stockoutQty" }, { field: "endQty" }, { field: "packageTypeId" },
			          { field: "brand" }, { field: "supplierName" },{ field: "goodsTypeId" }
			]
	};
	
	//货物数据查询
	DataSet.query = function(){
		DataSet.reportDs.query( DataSet.criteriaDs.getRecord());
	}
	
	//清空查询条件
	DataSet.clear = function(){
		 DataSet.criteriaDs.cancel();
	}
	module.exports = DataSet;
});