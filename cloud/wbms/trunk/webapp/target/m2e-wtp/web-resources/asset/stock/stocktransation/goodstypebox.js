define(function(require,exports,module){
	
	var $ = require('$'),
		jslet = require('jslet-ui');
	
	var $btnGroup = $("#btnTypeGroup");
	
	var GoodsTypeBox = function(){
		this.attrData = {};
		this.firstTypeId = null; 
	}
	
	var STATIC_BTN_ID = "goods_type_id_";
	
	//属性
	GoodsTypeBox.prototype = {
		// 设置dataset
		dataset : function(_ds){
			this.ds = _ds;
		},
		// 查询数据
		query : function(criteriaRecord){
			var _self = this;
			_self.ds.query(criteriaRecord).done(function(data){
				var extraInfo = data.extraInfo || {};
				//设置货物类型
				_self._typeList(extraInfo.goodsTypes || []);
				//显示第一个类型
				_self._displayFirst();
			});
		},
		//需要展示货物类型
		_typeList: function(goodsTypesList){
			var _self = this;
			//清除原有按钮
			_self._clearButton();
			$.each(goodsTypesList,function(index,goodsType){
				var goodsTypeId = goodsType.goodsTypeId;
				_self.attrData[goodsTypeId] = goodsType;
				_self._appendButton(goodsType);
				//第一个typeid
				if(index == 0){
					_self.firstTypeId = goodsTypeId;
				}
			});
			//显示，隐藏分类区域
			if(goodsTypesList.length > 0){
				$("#btnTypeArea").show();
			}else{
				$("#btnTypeArea").hide();
			}
		},
		// 显示第个类型
		_displayFirst : function(){
			if(this.firstTypeId){
				this._queryGoods(this.firstTypeId);
			}
		},
		
		// 清除所有分类按钮
		_clearButton : function(){
			 $btnGroup.empty();
		},
		// 添加分类按钮
		_appendButton : function(goodsType){
			var _self = this;
			var $btn = $("<button type=\"button\" />")
				.attr("id", STATIC_BTN_ID+goodsType.goodsTypeId)
			 	.addClass("btn")
			 	.text(goodsType.goodsTypeName)
			 	.on('click',goodsType,function(e){
			 		_self._queryGoods(e.data.goodsTypeId);
			 	}).show();
			 $btnGroup.append($btn);
		},
		
		//获取货物类型
		_getType : function(goodsTypeId){
			return this.attrData[goodsTypeId];
		},
		
		 //过滤数据
		_queryGoods : function(goodsTypeId){
			//显示该类型的数据
			this.ds.fixedFilter('[goodsTypeId]=="'+ goodsTypeId +'"');
			this.ds.filtered(true);
			//刷新表格
			this._rander(goodsTypeId);
			
			var btnId = STATIC_BTN_ID+goodsTypeId;
			$("#"+btnId).addClass("btn-current btn-default").siblings().removeClass("btn-current btn-default");
		},
		
		//绘制表格
		_rander : function(goodsTypeId){
			var goodsTypeObj =  this._getType(goodsTypeId) || {};
			for(var i=1;  i<=10; i++){
				var key = 'ext'+i
				if(goodsTypeObj[key]){
					this.ds.getField(key).label(goodsTypeObj[key]).visible(true);
				}else{
					this.ds.getField(key).visible(false);
				}
			}
			jslet('#reportDsTbl').renderAll();//刷新表格
		}
	}
	return GoodsTypeBox ;
});