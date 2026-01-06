/**
 * Title: 订单明细公共页面
 * Author: infi.wang
 * Date: 2015-08-26
 * */
define(function(require,exports,module){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Handlebars = require('handlebars'),
		Clui = require('clui'),
		DataSet = require('./orderdetaildialog-ds'),
		moment = require('moment'),
        Cache = require("bizcommon").bizcache;//引入缓存包;
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 取得各个数据集
	var dsOrderDetail = DataSet.dsOrderDetail;
				
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	//编写查找路径
	dsOrderDetail.queryUrl('/cl-restapi/order/detail/find.do');

	// 页面传递的参数
	var OrderDetail = function(config){
		var self = this;
		this._root = $(config.root);
		this.render();
	}
	
	OrderDetail.prototype = {
		//初始化
		render: function(){
			var source =' <div class="panel panel-default">'
						+'	<div class="panel-heading"><i class="fa fa-file-text-o"></i> 订单明细'
						+'		<div class="btn-group btn-group-sm fn-abs-right">'
						+'			<button class="button button-default" id="btnExport"  ><i class="fa fa-download"></i> 导出</button>'
						+'		</div>'
						+'  </div>'
						+'	<div class="panel-body">'
						+'		<div class="form-group-sm col-sm-12">'
						+'			<ul id="linkArea" class="btn-tabs">'
						+'			</ul>'
						+'		</div>'
						+'		<div class="form-group-sm col-sm-12">'
						+'			<div data-jslet=\'type:"DBTable", dataset:"dsOrderDetail", rowHeight:25\'  style="height:390px!important">'
						+'		</div>'
						+'	</div>'
						+'</div>';
			
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
		},
		/**
		 * 查询明细
		 * @param criteriaObj 查询条件
		 * @param callback 回调函数
		 */
		queryOrderDetail: function(criteriaObj, callback){
			dsOrderDetail.dataList(null);
			$('body').showLoading();
			dsOrderDetail.query(criteriaObj).done(function(result){
				console.log(result);
				$('body').hideLoading();
			})
		},
	}


	/**
	 * 事件组
	 */
	var events = {
		//运单信息导出
		exports: function(){
			//1. 打开模板选择窗口
			var fileName = '订单明细数据.xlsx', data = dsOrderDetail.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
	};

	// 点击事件
	var actions =  [
		{selector: '#btnExport', evt:'click', func:events.exports, actionCode: ''}
	];
	BizCommonUtils.createAction('d_odr_order', actions);
	
	return OrderDetail;
});
