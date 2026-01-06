(function(gloabl){

	gloabl.openMenu = function(mnuName){
		var menus = gloabl.tabMenus;
        var itemCfg = menus[mnuName];
        if(itemCfg.selectedIndex !== undefined) {
            jslet('#mainTab').selectedIndex(itemCfg.selectedIndex);
        } else {

            var maxindex=0;//最大的selectindex索引
            for(var mnuItem in menus){
                if(menus[mnuItem].selectedIndex>maxindex){
                    maxindex=menus[mnuItem].selectedIndex;
                }
            }
            
            //添加随机数，避免iframe缓存
            if(itemCfg.url.indexOf("randomnumber")>-1){
            	itemCfg.url = itemCfg.url.substring(0,itemCfg.url.indexOf("?")) + "?randomnumber=" + Math.floor(Math.random()*100000);
            }else{
                itemCfg.url += "?randomnumber=" + Math.floor(Math.random()*100000);
            }
            
            jslet('#mainTab').addTabItem(itemCfg);
            //itemCfg.selectedIndex = jslet('#mainTab').selectedIndex();
            itemCfg.selectedIndex =maxindex+1;//给新增的tab赋最大索引号
            jslet('#mainTab').selectedIndex(maxindex+1);//打开最大索引的tab
        }
        //调整iframe大小
        var $bp = $(".page-body");
		$bp.find("iframe").height($bp.height()-49);
    }

    /**
     * 关闭tabitem时，需要更新菜单的状态，以便再次打开。
     **/
    gloabl.doRemoveTabItem = function(tabIndex, selected) {
    	var menus = gloabl.tabMenus;
        //先删除指定的item
        var remIndex;//记住被删除的tab的索引号码
        for(var mnuItem in menus){
            var index = menus[mnuItem].selectedIndex;
            if(index == tabIndex) {
                menus[mnuItem].selectedIndex = undefined;
                remIndex=tabIndex;
            }
        }

        //然后对索引进行修改，如：删除了2，就把大于2的索引都减去1，形成连续的索引值
        for(var mnuItem in menus){
            if(remIndex!=undefined&&menus[mnuItem].selectedIndex>remIndex){
                menus[mnuItem].selectedIndex -= 1;
            }
        }
        return true;
    }

})(window);