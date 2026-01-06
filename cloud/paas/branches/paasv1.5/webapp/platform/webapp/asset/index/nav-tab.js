/**
 * Title: TabMunes导航菜单
 * Author: honger.zheng
 * Date: 2015-01-14
 * */
define(function(require,exports,module){

    var $ = require("$");

    window.$ = window.jQuery = $;

    var Tab = require("bui/tab");

    var Utils = require("utils");
    
    var TabNav = {};

    var wh = $(window).height()-98;
    
    TabNav.createTabNav = function(config){
        config = $.extend({
        	//forceFit : true,
        	autoRender: true,
            render:'#tab',
            height:wh,
            children : [{
            	title : '首页',
                href : Utils.baseUrl()+'/view/index/welcome.html',
                actived: true
            }],
            listeners: {
            	itemclick : function(ev){
            	},
            	itemrendered: function(ev){
            	}
            }
        },config);
        
        var tab = new Tab.NavTab(config);
        
        return tab;
    }

    module.exports = TabNav;

});