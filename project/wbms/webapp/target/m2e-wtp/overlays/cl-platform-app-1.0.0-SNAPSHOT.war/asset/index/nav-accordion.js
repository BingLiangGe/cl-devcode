/**
 * Title: accordion系统菜单组件
 * Author: honger.zheng
 * Date: 2015-01-14
 * data: {menus:[{menuName:"a",children:[{menuName:"a1",children:[]},{menuName:"a2",children:[]}]},{b},{c}]}
 * */
define(function(require,exports,module){
    require("./nav-accordion.css");
    var $ = require("$"),
        Handlebars = require("handlebars");

    var Accordion = function(config){
        var _self = this;
        _self._data = config.data || [];
        _self._root = $("#"+config.root);
        _self.render();
        _self._tabMenus = $(".clui-accordion-tab");
        _self._tabContents = $(".clui-accordion-content");

        for(var i=0,l=_self._tabMenus.length;i<l;i++){
        	_self._tabMenus[i]._index = i;
            $(_self._tabMenus[i]).on("click",function(e){
            	e.stopPropagation();
            	_self.showItem(this._index);
            });
        };
        
        $(".sub-li").on("click","a",function(e){
        	e.stopPropagation();
        	if(this.dataset){//ie11才支持dataset
        		_self.openMenu(this.dataset);
        	}else{
        		var d = {
        			name: this.getAttribute('data-name'),
        			url: this.getAttribute('data-url'),
        			menuid: this.getAttribute('data-menuid')
        		}
        		_self.openMenu(d);
        	}
        	
        });
        
        var events = {
        	"mouseenter": function(){
        		var n = $(".clui-accordion-tab").index($(this));
        		var classCatName = "cat-x-"+n;
                $(this).find(".cat").addClass(classCatName);
        	},
        	"mouseleave": function(){
        		if(this.className.indexOf("active") === -1){
        			var n = $(".clui-accordion-tab").index($(this));
            		var classCatName = "cat-x-"+n;
                    $(this).find(".cat").removeClass(classCatName);
        		}
        	}
        }
        _self._tabMenus.on(events);
        
    };

    Accordion.prototype = {
        render: function(){
            var source = $("#tplAccordion").html();
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
        },
        showItem: function(n){
        	var _self = this;
        	_self._preTabMenu && _self._preTabMenu.removeClass("active");
        	_self._preTabMenu = $(_self._tabMenus[n]);
        	_self._preTabMenu.addClass("active");
            
        	_self._preContent && _self._preContent.hide();
        	_self._preContent = $(_self._tabContents[n]);
            var h = 10*n,$h = _self._preContent.height();
            h = h > $h-37 ? $h-37 : h;
            _self._preContent.css({top:-(h)+"px"});
            _self._preContent.show();

            _self._preBox && _self._preBox.removeClass("active");
            _self._preBox = _self._preTabMenu.find(".clui-accordion-box");
            _self._preBox.addClass("active");
            
            _self._prevCat && _self._classCatName && _self._prevCat.removeClass(_self._classCatName);
            _self._classCatName = "cat-x-"+n;
            _self._prevCat = _self._preTabMenu.find(".cat");
            _self._prevCat.addClass(_self._classCatName);
        },
        hideContents: function(){
        	this._preContent && this._preContent.hide();
        	this._preBox && this._preBox.removeClass("active");
        	$('.setting-drop').hide();
        }
    };

    module.exports = Accordion;
});