/**
 * 货物明细
 */
define(function(require,exports,module){
	
	var $ = require('$'),
		Handlebars = require('handlebars'),
		jslet = require('jslet-ui'),
		DataSet = require('./goodsdetail-ds');
	var Utils = require('common').utils;
	var Clui = require('clui');// 引入公共包
	
	var	dsGoodsType = DataSet.dsGoodsType,
		dsOrderGoods = DataSet.dsOrderGoods;
	
	// 页面传递的参数
	var queryUrl;
	var isShowGoods;
	var GoodsDetail = function(config){
		var self = this;
		this._root = $(config.root);
		queryUrl = config.queryUrl;
		isShowGoods = config.isShowGoods;
		//指定查询url
		dsOrderGoods.queryUrl(queryUrl);
		this.render();
	}
	
	GoodsDetail.prototype = {
		render: function(){
			var source = 	'<div class="panel panel-default">'
							+'	<div class="panel-heading"><i class="fa fa-file-text-o"></i> 货物明细'
							+'  </div>'
							+'	<div class="panel-body">'
							+'		<div class="form-group-sm col-sm-12">'
							+'			<ul id="linkArea" class="btn-tabs">'
							+'			</ul>'
							+'		</div>'
							+'		<div class="form-group-sm col-sm-12">'
							+'			<div id="goodsDetailTbl" data-jslet="orderGoodsCfg" style="height:300px!important"></div>'	
							+'		</div>'
							+'	</div>'
							+'</div>'
							+'<div id="goodsImgDialog" class="fn-hide">'
							+'	<center>'
							+'		<img alt="phote" src="" data-jslet="type:\'DBImage\',dataset:\'dsOrderGoods\',field:\'imgUrl\',altField:\'goodsName\'"style="margin:auto;" />'
							+'	</center>'
							+'</div>'
							+'<div id="goodsNosDialog" class="fn-hide">'
							+'  <div id="goodsNosWinDiv" style="height:200px; width:250px;word-wrap: break-word; margin-right: auto; margin-left: auto; "></div>'
							+'</div>';
			
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
		},
		/**
		 * 查询明细
		 * @param orderId 订单ID
		 * @param callback 回调函数
		 */
		queryGoodsDetail: function(orderId, callback){
			dsOrderGoods.dataList(null);
			dsGoodsType.dataList(null);
			dsOrderGoods.query({orderId: orderId}).done(function(result){
				//1. 查询到货物类型和货物数据以后再呈现货物明细页面
				if(result && result.extraInfo.orderGoods && result.extraInfo.orderGoods.length > 0
						&& result.extraInfo.goodsTypes && result.extraInfo.goodsTypes.length > 0){
					dsOrderGoods.dataList(result.extraInfo.orderGoods);
					dsGoodsType.dataList(result.extraInfo.goodsTypes);
					createGoodsTypeBut(result.extraInfo.goodsTypes, orderId);
					//2. 默认选中第一个货物类型
					window.queryGoods(orderId, result.extraInfo.goodsTypes[0].goodsTypeId);
					if(callback){
						callback(result);
					}
				}else{
					Clui.show('该订单没有货物信息');
					if(callback){
						callback(null);
					}
				}
			})
		},
	}
	
	/**
	 * 创建[货物类型]链接按钮
	 * 
	 * @param goodTypeData 货物类型数据源
	 * @param orderId 订单ID
	 */
	function createGoodsTypeBut(goodTypeData, orderId){
		var butHtml = '';
		var count = goodTypeData.length;
		for(var i = 0; i < count; i++){
			var unitHtml;
			if(i == 0){
				unitHtml = '<li class="active btn-tabs-item"><a onclick="onChenageLiStyle(this,' + orderId + ',' +  goodTypeData[i].goodsTypeId +');">' + goodTypeData[i].goodsTypeName + '</a></li>'
						  +'<li class="spliter"></li>';
			}else if(i != count-1){
				unitHtml = '<li class="btn-tabs-item"><a onclick="onChenageLiStyle(this,' + orderId + ',' +  goodTypeData[i].goodsTypeId +');">' + goodTypeData[i].goodsTypeName + '</a></li>'
						  +'<li class="spliter"></li>';
			}else{
				unitHtml = '<li class="btn-tabs-item"><a onclick="onChenageLiStyle(this,' + orderId + ',' +  goodTypeData[i].goodsTypeId +');">' + goodTypeData[i].goodsTypeName + '</a></li>';
			}
			butHtml += unitHtml;
		}
		$('#linkArea').html(butHtml);
	}

	/**
	 * 点击货物类型按钮查询相应的货物数据
	 * 
	 * @param orderId 订单ID
	 * @param goodTypeId 货物类型ID
	 */
	window.queryGoods = function(orderId, goodsTypeId){
		// 1. 修改表格中的扩展列
		var goodsTypeObj;
		var isFoundRoute = dsGoodsType.find('[goodsTypeId] == "'+ goodsTypeId +'"');
		if(isFoundRoute){
			goodsTypeObj = dsGoodsType.getRecord();
		}
		
		for(var i=1; i<=10;i++){
			var key = 'ext'+i
			if(goodsTypeObj[key]){
				dsOrderGoods.getField(key).label(goodsTypeObj[key]).visible(true);
			}else{
				dsOrderGoods.getField(key).visible(false);
			}
		}
		// 2. 没有货物条码，就不显示这个列。在调用货物明细页面的时候要传递一个标示进来。
		if(isShowGoods){
			dsOrderGoods.getField('goodsNoWinColumn').visible(true);
		}else{
			dsOrderGoods.getField('goodsNoWinColumn').visible(false);
		}
		jslet('#goodsDetailTbl').renderAll();//刷新表格 
		//2. 显示该类型的数据
		dsOrderGoods.fixedFilter('[goodsTypeId]=="'+ goodsTypeId +'"');
		dsOrderGoods.filtered(true);
	}
	
	/**
	 * 点击tab按钮的时候改变li标签的样式
	 * 
	 * @param obj a标签对象
	 * @param orderId 订单ID
	 * @param goodTypeId 货物类型ID
	 */
	window.onChenageLiStyle = function(obj, orderId, goodsTypeId){
		//1. 改变按钮的样式
		obj = $(obj);
	    $('.btn-tabs-item').removeClass('active');
	    obj.parent().addClass('active');
	    //2. 查询货物数据
	    queryGoods(orderId, goodsTypeId);
	}
	//浏览货物图片
	var goodsImgDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'goodsImgDialog',
		width: 400,
        height: 400,
        buttons:[]
	});
	window.showGoodsImg = function(){
		goodsImgDialog.show();
	}

	//查看货物条码
	var goodsNosDialog = Clui.createDialog({
		title: '货物条码',
		contentId: 'goodsNosDialog',
		width: 280,
        height: 300,
        buttons:[]
	});
	window.showGoodsNos = function(goodsNos){
		$('#goodsNosWinDiv').html(goodsNos);
		goodsNosDialog.show();
	}
   
	return GoodsDetail;
})