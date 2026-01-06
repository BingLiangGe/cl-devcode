/**
 * Title: 消息明细公共dialog
 * Author:abin.ge
 * Date: 2016-01-04
 * */
define(function(require,exports,module){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Handlebars = require('handlebars'),
		Clui = require('clui'),
		DataSet = require('./msgpublishdetaildialog-ds'),
		moment = require('moment'),
        Cache = require("bizcommon").bizcache;//引入缓存包;
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 取得各个数据集
	var dsMsgPublishDetail = DataSet.dsMsgPublishDetail;
				
	dsMsgPublishDetail.recordClass('com.chenlai.cloud.boss.onlinemessage.entity.MessageQueryInfo');
	dsMsgPublishDetail.queryUrl("/cl-restapi/bulkmessaging/detail/find.do"); 
	
	// 页面传递的参数
	var MsgPublishDetail = function(config){
		var self = this;
		this._root = $(config.root);
		this.render();
	}
	
	MsgPublishDetail.prototype = {
		//初始化
		render: function(){
			var source =
				'<div class="panel panel-default">'
				+'	<div class="panel-body">'
				+'		<div class="form-group-sm col-sm-12">'
				+'		   <div data-jslet=\'type:"DBTable", dataset:"dsMsgPublishDetail", rowHeight:25\'  style="height:390px!important">'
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
		queryPublishDetail: function(msgId, callback){
			dsMsgPublishDetail.dataList(null);
			$('body').showLoading();
			dsMsgPublishDetail.query({msgId:msgId}).done(function(result){
				console.log(result);
				$('body').hideLoading();
			})
		},
	}

	return MsgPublishDetail;
});
