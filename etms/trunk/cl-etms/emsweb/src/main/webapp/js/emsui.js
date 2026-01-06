/**
 * nav-accordion
 * @param gloabl
 */
(function(gloabl){
	
	gloabl.EMSUI = {};
	
	EMSUI.NavAccordion = function(config){
        var This = this;
        this._data = config.data || [];
        this._root = $("#"+config.root);
        this.render();
        this._tabMenus = $(".clui-accordion-tab");
        this._tabContents = $(".clui-accordion-content");
        
        $('.clui-accordion').on('click','li',function(e){
        	e.stopPropagation();
            This.showItem($(this).index());
        });
        
        this._tabContents.on("click","li",function(e){
        	e.stopPropagation();
        	This.preLi && This.preLi.removeClass('active');
        	This.preLi = $(this);
        	This.preLi.addClass('active');
        	
        	if(this.dataset){
        		This.addMenu(this.dataset);
        	}else{
        		var d = {
        			name: this.getAttribute('data-name'),
        			url: this.getAttribute('data-url'),
        			id: this.getAttribute('data-id')
            	}
        		This.addMenu(d);
        	}
        });
        this.showItem(0);
    };

    EMSUI.NavAccordion.prototype = {
        render: function(){
        	for(var i in this._data){
                var $_template = $('<li class="clui-accordion-tab"><a href="javascript:void(0);"><i class="fa fa-th-large"></i><span class="clui-accordion-title"></span><i class="clui-accordion-arrow fa fa-angle-down"></i></a><ul class="clui-accordion-content"></ul></li>');
                var da = this._data[i];
                if(da.pid === "0"){
                    var li = "";
                    for(var j in this._data){
                        if(this._data[j].pid === da.id){
                            li += '<li data-url="'+this._data[j].url+'" data-name="'+this._data[j].name+'" data-id="'+this._data[j].id+'"><a href="javascript:;"><i class="fa fa-angle-right mr10"></i><span>'+this._data[j].name+'</span></a></li>';
                        }
                    }
                    $_template.find(".clui-accordion-title").html(this._data[i].name);
                    $_template.find(".clui-accordion-content").append(li).hide();
                    this._root.append($_template);
                }
            }
        },
        showItem: function(n){
        	this.preTab && this.preTab.removeClass('active');
        	this.preTab = $(this._tabMenus[n]);
        	this.preTab.addClass('active');
        	
        	this.preContent && this.preContent.hide();
            this.preContent = $(this._tabContents[n]);
            this.preContent.show();
        }
    };
    
})(window);

/**
 * tabnav
 * @param EMSUI
 */
(function(EMSUI){

    var CLS_ITEM_TITLE = '.navtab-item-title',
        CLS_ITEM_CLOSE = '.navtab-item-close',
        CLS_ITEM_INNER = '.navtab-item-inner',
        CLS_NAV_ACTIVED = 'navtab-actived',
        CLS_CONTENT = '.navtab-content',
        CLS_CONTENT_CONTAINER = '.navtab-content-container',
        CLS_TAB = '.clui-navtab-item',
        CLS_INNER = '.navtab-inner',
        CLS_TAB_LIST = '.navtab-list';

    EMSUI.NavTab = function(config){
        var _self = this;
        this.config = $.extend({
            container: '#mainTab',
            childrens: [{
                id: '1111111',
                title: '首页',
                href: 'hello.html',
            }]
        },config);

        this.render();

        $(CLS_TAB_LIST).on('click','li',function(){
            var n = $(this).index();
            _self.showItem(n);
        });

        $(document).on('click',CLS_ITEM_CLOSE,function(){
            _self.removeTab($(this).parent().parent());
        });

        this.showItem(0);
    };

    EMSUI.NavTab.prototype = {
        render: function(){
            var resouce = $(' <div class="clui-navtab"><div class="navtab-bar"><s class="navtab-arrow arrow-left"></s><div class="navtab-wrapper"><div class="navtab-inner"><ul class="navtab-list"></ul></div></div><s class="navtab-arrow arrow-right"></s></div><div class="navtab-content-container"></div></div>');
            for(var i in this.config.childrens){
                resouce = this.addTab(this.config.childrens[i],resouce);
            }
            var h = $(".page-body").height();
            resouce.height(h);
            resouce.find(CLS_CONTENT_CONTAINER).height(h-21);
            $(this.config.container).append(resouce);
        },
        addTab: function(cfg,resouce){
        	var nx = this.is(cfg.id);
            if(!resouce && nx){
                this.showItem(nx-1);
                return;
            }
            var li = '<li class="clui-navtab-item" id="'+cfg.id+'"><s class="l"></s><div class="navtab-item-inner"><span class="navtab-item-title">'+cfg.title+'</span><s class="navtab-item-close"></s></div><s class="r"></s></li>';
            var content = '<div class="navtab-content fn-hide"><iframe src="'+cfg.href+'" frameborder="0" width="100%" height="100%"></iframe></div>'
            if(resouce){
                resouce.find(CLS_TAB_LIST).append(li)
                resouce.find(CLS_CONTENT_CONTAINER).append(content);
                return resouce;
            }else{
	            this.config.childrens.push(cfg);
	            var ln = parseInt($(CLS_INNER).width()/140);
	        	var cn = this.config.childrens.length;
	        	if(cn > ln){
	        		this.removeTab($('#'+this.config.childrens[0].id));
	        	}
	        	$(CLS_TAB_LIST).append(li);
                $(CLS_CONTENT_CONTAINER).append(content);
                var n = this.config.childrens.length-1;
	            this.showItem(n);
            }
        },
        removeTab: function(obj){
            var id = obj.attr('id');
            var n = this.rs(id);
            obj.remove();
            $($(CLS_CONTENT)[n]).remove();
            n = n > 1 ? n-1 : 0;
            this.showItem(n);
        },
        showItem: function(n){
            this.preTab && this.preTab.removeClass(CLS_NAV_ACTIVED);
            this.preTab = $($(CLS_TAB)[n]);
            this.preTab.addClass(CLS_NAV_ACTIVED);

            this.preCont && this.preCont.hide();
            this.preCont = $($(CLS_CONTENT)[n]);
            this.preCont.show();
        },
        is: function(id){
            for(var i in this.config.childrens){
                if(this.config.childrens[i].id === id) return Number(i)+1;
            }
            return false;
        },
        rs: function(id){
            for(var i in this.config.childrens){
                if(this.config.childrens[i].id === id){
                    this.config.childrens.splice(i,1);
                    return i;
                }
            }
        }
    };

})(EMSUI);


/**
 * ui-accordion
 */
(function(EMSUI){

    EMSUI.Accordion = function(config){
        var This = this;
        this._data = config.data || [];
        this._root = $("#"+config.root);
        this.render();
        this._tabMenus = $(".ui-accordion-bg");
        this._tabContents = $(".ui-accordion-sub");
        for(var i=0,l=this._tabMenus.length;i<l;i++){
            this._tabMenus[i]._index = i;
            $(this._tabMenus[i]).click(function(){
                This.showItem(this._index);
            });
        }
        this._tabContents.on("click","li",function(){
            $(".ui-accordion-sub-active").removeClass("ui-accordion-sub-active");
            $(this).addClass("ui-accordion-sub-active");
            $(".ui-accordion-sub-dot-active").removeClass("ui-accordion-sub-dot-active");
            $(this).find(".ui-accordion-sub-dot").addClass("ui-accordion-sub-dot-active");
        });
        this.showItem(0);
    };

    EMSUI.Accordion.prototype.render = function(){
    	console.log(this._data);
        for(var i in this._data){
            var $_template = $('<li><p class="ui-accordion-bg"><span class="ui-accordion-title"></span></p><ul class="ui-accordion-sub"></ul></li>');
            var da = this._data[i];
            if(da.pid === "0"){
                var li = "";
                for(var j in this._data){
                    if(this._data[j].pid === da.id){
                        li += '<li onclick="openMenu(\''+this._data[j].clicks+'\')"><span class="ui-accordion-sub-dot">'+this._data[j].name+'</span></li>';
                    }
                }
                $_template.find(".ui-accordion-title").html(this._data[i].name);
                $_template.find(".ui-accordion-sub").append(li).hide();
                this._root.append($_template);
            }
        }
    };

    EMSUI.Accordion.prototype.showItem = function(n){
        this._tabContents.hide();
        this._tabContents[n].style.display = "block";

        this._tabMenus.removeClass("ui-accordion-p-active");
        $(this._tabMenus[n]).addClass("ui-accordion-p-active");

        this._tabMenus.find(".ui-accordion-title").removeClass("ui-accordion-active");
        $(this._tabMenus[n]).find(".ui-accordion-title").addClass("ui-accordion-active");
    };


})(EMSUI);


/********************************
 *        ui-progress           *
 * * * * * * * * * * * * * * * **/
(function(EMSUI){

    EMSUI.Progress = function(config){
        this.autoHide = config.isMask || false;
        this.isMask = config.isMask || false;
        this.$mask = $('<div class="mask"></div>');
        this.$progress = $('<div class="ui-progress"><div class="ui-progress-text">正在下载...</div><div class="progress"><div class="progress-bar progress-bar-striped active" role="progressbar" aria-valuenow="45" aria-valuemin="0" aria-valuemax="100" style="width: 1%"></div></div></div>');
        this.ptext = this.$progress.find(".ui-progress-text");
        this.ptext.css({"text-align":"center","margin":"10px"});
        this.mask_css = $.extend({
            "position": "absolute",
            "top": "0",
            "bottom": "0",
            "background": "#ccc",
            "opacity": "0.5"
        },config.mask_css);
        this.progress_css = $.extend({
            "width": "300px",
            "height": "100px",
            "margin": "auto",
            "padding":"10px",
            "background": "#fff",
            "box-shadow": "5px 5px 5px rgb(123, 105, 105)",
            "position": "absolute",
            "top": "0","left": "0","bottom": "0","right": "0"
        },config.progress_css);
        this.render();
        this.run();
    };

    EMSUI.Progress.prototype.render = function(){
        if(this.isMask){
            this.$mask.width($(window).width());
            this.$mask.height($(window).height());
            this.$mask.css(this.mask_css);
            $("body").append(this.$mask);
        }
        this.$progress.css(this.progress_css);
        $("body").append(this.$progress);
    };

    EMSUI.Progress.prototype.run = function(){
        var This = this;
        var $bp = this.$progress.find(".progress-bar");
        var i = 1;
        var interval = setInterval(function(){
            i = i+3;
            $bp.css({"width":i+"%"});
            if(i >= 110){
                if(This.autoHide){
                    This.hide();
                }
                clearInterval(interval);
            };
        },100);
    };

    EMSUI.Progress.prototype.hide =function(){
        this.$mask.hide();
        this.$progress.hide();
    };

})(window.EMSUI);

/********************************
 *        ui-message
 *    text: 显示文本
 *    type：消息类型 info success warning error question
 *    isMask: 是否显示遮罩层 true：显示     false：不显示   默认不显示
 *    showBtn: 是否显示按钮  true：不隐藏   false：隐藏   默认隐藏
 *    autoHide：是否自动消失 true：不消失   false：消失   默认自动消失
 *    timer：自动消失的话，消失时间 默认3s
 *    用例：EMSUI.Message.Alert("操作失败！","error",true,true);//显示遮罩层 不隐藏按钮 3s自动消失
 * * * * * * * * * * * * * * * **/
(function(EMSUI){

    EMSUI.Message = {
        source: '<div class="ui-message ui-dialog"><div class="ui-stdmod-header"><div class="header-title">{{title}}</div></div><div class="ui-stdmod-body"><div class="x-icon x-icon-success"><i class="fa fa-info"></i></div><div class="ui-stdmod-content">{{content}}</div></div><div class="ui-stdmod-footer"><button class="btn btn-default btn-sm btn-sure">确&nbsp;定</button>&nbsp;<button class="btn btn-default btn-sm btn-cancle">取&nbsp;消</button></div><a tabindex="0" href="javascript:void(0)" class="ui-ext-close"><span class="x-icon x-icon-normal ui-stdmod-close">×</span></a></div>',
        Alert: function(text,type,isMask,showBtn,handler,autoHide,timer){
            var $result = $(".ui-message"),$btn,$mask = $(".ui-mask");
            if(!$result.html()){
                var template = Handlebars.compile(this.source);
                var data = {"content": text};
                $result = $(template(data));
                $btn = $result.find(".btn");
                if(showBtn) $btn.show();
                else $btn.hide();
                $("body").append($result);
            }else{
                $btn = $result.find(".btn");
                if(showBtn) $btn.show();
                else $btn.hide();
                $result.find(".ui-stdmod-content").html(text);
                $result.show();
            }
            if(isMask){
                if(!$mask.attr("class")){
                    $mask = $('<div class="ui-mask"></div>');
                    $("body").append($mask);
                }else{
                    $mask.show();
                }
            }
            var timer = timer || 2000,
                type = type || 'info';
            this.center($result);
            this.whatType($result,type);
            if(!autoHide){
                setTimeout(function(){
                    $result.hide();
                    $mask.hide();
                },timer);
            }
            $result.find(".ui-stdmod-close").on("click",function(){
                $result.hide();
                $mask.hide();
            });
            $result.find(".btn-sure").on("click",function(){
            	handler.call(this);
                $result.hide();
                $mask.hide();
            });
            $result.find(".btn-cancle").on("click",function(){
                $result.hide();
                $mask.hide();
            });
        },
        center: function($obj){
            var top = ($("body").height()-$obj.height()) / 2,
                left = ($("body").width()-$obj.width()) / 2;
            $obj.css({"top":top,"left":left});
        },
        whatType: function($obj,type){
            var $icon = $obj.find("div.x-icon"),
                $i = $icon.find("i");
            switch(type){
                case "info":
                    $i.removeClass().addClass("fa fa-info");
                    $icon.removeClass().addClass("x-icon x-icon-info");
                    break;
                case "error":
                    $i.removeClass().addClass("fa fa-times");
                    $icon.removeClass().addClass("x-icon x-icon-error");
                    break;
                case "success":
                    $i.removeClass().addClass("fa fa-check");
                    $icon.removeClass().addClass("x-icon x-icon-success");
                    break;
                case "warning":
                    $i.removeClass().addClass("fa fa-exclamation");
                    $icon.removeClass().addClass("x-icon x-icon-warning");
                    break;
                case "question":
                    $i.removeClass().addClass("fa fa-question");
                    $icon.removeClass().addClass("x-icon x-icon-question");
                    break;
                default :
            }
        }
    };

})(window.EMSUI);

/********************************
 *             Helper           *
 * * * * * * * * * * * * * * * **/
(function(EMSUI){

    EMSUI.query = function(selector){
        var reg = /^(#)?(\.)?(\w+)$/img;
        var regRet = reg.exec(selector);
        // ID选择器
        if(regRet[1] && regRet[3]){
            return document.getElementById(regRet[3]);
        }
        // class选择器
        if(regRet[2] && regRet[3]){
            if(typeof document.getElementsByClassName === "function"){
                return document.getElementsByClassName(regRet[3]);
            }
            else{
                var allDoms = document.getElementsByTagName("*"),ret = [];
                for(var i=0,l=allDoms.length;i<l;i++){
                    var r = new RegExp("(^| )"+regRet[3]+"( |$)");
                    if(allDoms[i].className.search(r) > -1) {
                        ret.push(allDoms[i]);
                    }
                }
                return ret;
            }
        }
        // 标签选择器
        if(!regRet[1] && !regRet[2] && regRet[3]){
            return document.getElementsByTagName(regRet[3]);
        }
    };

    EMSUI.addClass = function(node,str){
        if(!new RegExp("(^|\\s+)"+str).test(node.className)){
            node.className += " " + str;
        }
    };

    EMSUI.removeClass = function(node,str){
        node.className = node.className.replace(new RegExp("(^|\\s+)"+str),"");
    };

})(window.EMSUI);

