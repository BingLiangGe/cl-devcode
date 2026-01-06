/**
 * 商品明细共用页面
 */
define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	
	//一、货物类型
	tabFldCfg = [
  		{ name: 'goodsTypeId', label: '货物类型ID', type: 'N', length: 30, displayWidth: 10},
  		{ name: 'goodsTypeName', label: '货物类型名称', type: 'S', length: 30, displayWidth: 10},
  		
  		{ name: 'ext1', label: '扩展字段1', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext2', label: '扩展字段2', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext3', label: '扩展字段3', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext4', label: '扩展字段4', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext5', label: '扩展字段5', type: 'S', length: 30, displayWidth: 10},
  		
  		{ name: 'ext6', label: '扩展字段6', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext7', label: '扩展字段7', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext8', label: '扩展字段8', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext9', label: '扩展字段9', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext10', label: '扩展字段10', type: 'S', length: 30, displayWidth: 10},
  	  ];
  	DataSet.dsGoodsType = jslet.data.createDataset('dsGoodsType', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'goodsTypeId', codeField: 'goodsTypeName', nameField: 'goodsTypeName'});

	//二、商品明细
  	tabFldCfg = [
  	        { name: 'imgUrl', type: 'S', length: 12, label: '图片链接',visible:false , aggraded: true, readOnly: true},
  	        { name: 'img', type:'S', label:'图片', displayWidth:10},
  	        
  	        { name: 'goodsTypeId', label: '货物类型ID', type: 'N', length: 30, displayWidth: 10, visible: false},
    		{ name: 'goodsId', type:'N', label:'货物ID', displayWidth:10, visible: true},
    		{ name: 'goodsCode', type:'S', label:'货物编码', displayWidth:10,aggraded: true},
    		{ name: 'goodsName', type:'S', label:'货物名称', displayWidth:10},
    		{ name: 'barCode', type:'S', label:'货号', displayWidth:10},
    		{ name: 'quantity', type:'N', label:'数量', displayWidth:5,aggraded: true},
    		{ name: 'brand', type:'S', label:'品牌', displayWidth:10},
    		{ name: 'supplierName', type:'S', label:'供应商', displayWidth:10},
    		
    		{ name: 'ext1', type:'S', label:'扩展属性1', displayWidth:10},
    		{ name: 'ext2', type:'S', label:'扩展属性2', displayWidth:10},
    		{ name: 'ext3', type:'S', label:'扩展属性3', displayWidth:10},
    		{ name: 'ext4', type:'S', label:'扩展属性4', displayWidth:10},
    		{ name: 'ext5', type:'S', label:'扩展属性5', displayWidth:10},
    		
    		{ name: 'ext6', type:'S', label:'扩展属性6', displayWidth:10},
    		{ name: 'ext7', type:'S', label:'扩展属性7', displayWidth:10},
    		{ name: 'ext8', type:'S', label:'扩展属性8', displayWidth:10},
    		{ name: 'ext9', type:'S', label:'扩展属性9', displayWidth:10},
    		{ name: 'ext10', type:'S', label:'扩展属性10', displayWidth:10},
    		
    		{ name: 'packageTypeId', type:'N', label:'包装类型ID', displayWidth:10, visible: false},
    		{ name: 'packageTypeName', type:'S', label:'包装', displayWidth:8},
    		{ name: 'unitWeight', type:'N', label:'重量(kg)', displayWidth:10, scale: 2,aggraded: true},
    		
    		{ name: 'packageVolumeStr', type:'S', label:'包装体积（cm3）', displayWidth:10},
    		{ name: 'goodsNos', type:'S', label:'货物条码', displayWidth:10, visible: false, readOnly:true},
    		{ name: 'imgUrl', type:'S', label:'图片', displayWidth:10, visible: false},
    		{ name: 'goodsNoWinColumn', type:'S', label:'货物条码', displayWidth:10},
    		]; 
    DataSet.dsOrderGoods = jslet.data.createDataset('dsOrderGoods', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'goodsId', codeField: 'goodsCode', nameField: 'goodsName'});
   
    var commandCellRenderForImg = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("img");
				detail.onclick=function(){
					window.setTimeout(function(){
						showGoodsImg();
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var imgUrl = DataSet.dsOrderGoods.getFieldValue('imgUrl');
				if(imgUrl){
					$(cellPanel.firstChild).find("img:last").css({"visibility": "visible", "width": "35px", "height": "35px"}).attr('src', imgUrl);
					
				}else{
					$(cellPanel.firstChild).find("img:last").css({"visibility": "hidden"});
				}
			}
	};
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '明细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){
						var goodsObj = DataSet.dsOrderGoods.getRecord();
						showGoodsNos(goodsObj.goodsNos);
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var goodsNos = DataSet.dsOrderGoods.getFieldValue('goodsNos');
				if(goodsNos){
					$(cellPanel.firstChild).find("a:last").css({"visibility": "visible"});
				}else{
					$(cellPanel.firstChild).find("a:last").css({"visibility": "hidden"});
				}
			}
	};
	
	orderGoodsCfg = { type: "DBTable", dataset: "dsOrderGoods", onlySpecifiedCol: true, rowHeight: 40,
		columns: [
			{ field: 'img', cellRender: commandCellRenderForImg, width: 80, label: '图片'},

	    	{ field: 'goodsCode'},
	    	{ field: 'goodsName'},
	    	{ field: 'barCode'},
	    	{ field: 'quantity'},
	    	{ field: 'brand'},
	    	{ field: 'supplierName'},

	    	{ field: 'ext1'},
	    	{ field: 'ext2'},
	    	{ field: 'ext3'},
	    	{ field: 'ext4'},
	    	{ field: 'ext5'},

	    	{ field: 'ext6'},
	    	{ field: 'ext7'},
	    	{ field: 'ext8'},
	    	{ field: 'ext9'},
	    	{ field: 'ext10'},

	    	{ field: 'packageTypeName'},
	    	{ field: 'unitWeight'},
	    	{ field: 'packageVolumeStr'},
	    	{ field: 'goodsNoWinColumn', cellRender: commandCellRender, width: 80, label: '货物条码'},
          ]
		};
	
	module.exports = DataSet;
});