/**
 * 库位中商品明细表格
 */
define(function(require,exports,module){
	
	var $ = require('$'),
		Handlebars = require('handlebars'),
		jslet = require('jslet-ui'),
		DataSet = require('./warehousegoods-ds');
	
	
	var WarehouseGoods = function(config){
		var self = this;
		this._root = $(config.root);
		this.render();
	}
	
	WarehouseGoods.prototype = {
		render: function(){
			var self = this;
			var source = '<div class="panel panel-default"><div class="panel-heading"><i class="fa fa-list"></i> 库位商品明细<div class="btn-group btn-group-sm fn-abs-right"></div></div><div class="panel-body"><div class="clui-display-form" data-jslet="type:\'DBTable\',dataset:\'dsGoods\',readOnly:false,fixedCols:0" style="height:145px!important"></div></div>';
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
		}	
	}
	
	return WarehouseGoods;
})