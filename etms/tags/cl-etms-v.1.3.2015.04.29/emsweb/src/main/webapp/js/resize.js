/**
 * resize
 */
(function(gloabl){

    var winWidth,
        winHeight

    window.onload = function(){
    	
		$.get("../getMenus.do",function(data){
			if(data.status === "1"){
				loadMenus(data.menus);
				$("#index-userName").attr("title",data.user.loginUser).text(data.user.loginUser);
			}else{
				gloabl.EMSUI.Message.Alert(data.message || "加载菜单出现异常.","error");
			}
		});
		
		$("#loginOut").on("click",function(){
    		gloabl.EMSUI.Message.Alert("您正在退出系统，确定退出?","question",true,true,loginout,true);
    	});
		
        resizeWin();
        
    };
    
    window.onresize = resizeWin;

    //resize
    function resizeWin(){
        var $box = $(".box-bg");
        var $bp = $(".page-body");
        winWidth = $(window).width();
        winHeight = $(window).height();
        $box.width(winWidth-30);
        $box.height(winHeight-65);
        $bp.height(winHeight-159);
        $bp.find(".clui-navtab").height($bp.height());
        $(".clui-navtab").find(".navtab-content-container").height($bp.height()-21);
    };
    
    //加载菜单
    function loadMenus(data){
	    var menus = {};
	    for(var i in data){
	    	var one = data[i];
	    	if(one.pid !== "0"){
	    		var menuName = "menu"+i;
	    		menus[menuName] = {header:one.name,url:one.url, height:648, closable:true,useIFrame: true};
	    		one.clicks = menuName;
	    	}
	    }
	    var navTab = new EMSUI.NavTab({container: '#mainTab'});
	    var accordion = new gloabl.EMSUI.NavAccordion({data:data,root:"clui-accordion"});
	    accordion.addMenu = function(data){
	    	navTab.addTab({
	    		id:data.id,
	    		href:data.url,
	    		title:data.name
	    	});
	    }
	    gloabl.tabMenus = menus;
    };
    
    //登出事件
    function loginout(){
    	$.post("../logout.do",function(data){
    		if(data.status === "1"){
    			location.replace("../login.html");
    		}else{
    			gloabl.EMSUI.Message.Alert(data.message,"error");
    		}
    	});
    }
    

})(window);

