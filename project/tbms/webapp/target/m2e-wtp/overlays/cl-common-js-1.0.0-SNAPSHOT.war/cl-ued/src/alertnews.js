
require('./alertnews.css');

var Handlebars = require('handlebars'); 

var AlertNews  = { 
		showNews:function(title,message,callback){
			var $ret = this.render({title:title,message:message});
			$(".clui-page").append($ret);
			$ret.find('.clui-alertmesfoot').one('click',function(){
				callback.call();
				$ret.remove();
	        });
		},
		render:function(data){
			this._prtBody = $(document.body);
			var source = '<div class="clui-alertmes"><a href="#"><span class="x-icon-close" >×</span></a><div class="clui-alertmeshead">{{title}}</div><div class="clui-alertmescont">{{message}}</div><div class="clui-alertmesfoot">已阅</div></div>'
			var template = Handlebars.compile(source);
			var $result = $(template(data));
			$result.find('.x-icon-close').one('click',function(){
	            $result.remove();
	        });
			return $result;
		}
}
module.exports = AlertNews;