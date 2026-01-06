/**
 * 库位树形结构
 */
define(function(require,exports,module){
	
	var $ = require('$'),
		Handlebars = require('handlebars'),
		jslet = require('jslet-ui'),
		DataSet = require('./warehousetree-ds');
	var Clui = require('clui');// 引入公共包
	
	var	dsWarehouseTree = DataSet.dsWarehouseTree;
	//初始化数据
	dsWarehouseTree.queryUrl('/cl-wms/warehouse/tree/all/find.do');
	
	// 操作动作类型
	var _actionType;
	// 分页信息 保存
	var headPageInfo = {pageCount: 0, pageNo:0, nowId: 0,idList:[],pageSize:0};
	var myWarehouseTree;
	var warehousePlane;
	//保存查询条件(库存查询时用)
	var queryParam;
	// 精确到层的库位号
	var warehouseCodeByLayerno;
	var WarehouseTree = function(config){
		var self = this;
		this._root = $(config.root);
		this._warehousePlane = config.warehousePlane;
		warehousePlane = config.warehousePlane;
		this._warehouseHead = config.warehouseHead;
		_actionType = config.actionType;
		this._pageParam = config.pageParam;
		//stock表对应的仓位平面分布图
		this._warehousePlaneByStock = config.warehousePlaneByStock;
		//stock表对应的仓位平面分布图
		this._warehousePlaneByPDA = config.warehousePlaneByPDA;
		this._dsWarehouseTree = dsWarehouseTree;
		myWarehouseTree = this;
		this.render();
	}
	WarehouseTree.prototype = {
		render: function(){
			var self = this;
			var source = '<div class="panel panel-default"><div class="panel-heading"><i class="fa fa-list"></i> 库位树<div class="btn-group btn-group-sm fn-abs-right"></div></div><div class="panel-body"><div id="wtree" data-jslet="warehouseTreeCfg" style="height:400px!important"></div></div></div>';
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
            
            //如果是库位分配，就查询所有的树节点，并且展开
            if(_actionType == 'allocation'){
            	//查询库位树
            	dsWarehouseTree.query().done(function(result){
            		jslet("#wtree").expandAll();
            	});
            }else if(_actionType == 'stockinaffirm'){
            	//初始化数据
            	dsWarehouseTree.queryUrl('/cl-wms/stock/detail/warehousetree/find.do');
            	//查询库位树
            	dsWarehouseTree.query({orderId: self._pageParam.queryCriteria.orderId}).done(function(result){
            		jslet("#wtree").expandAll();
            	});
             }else if(_actionType == 'stockup'){
            	//初始化数据
             	dsWarehouseTree.queryUrl('/cl-wms/warehouse/tree/bygoods/find.do');
             	//查询库位树
             	dsWarehouseTree.query({orderId: self._pageParam.queryCriteria.orderId, goodsId: self._pageParam.queryCriteria.goodsId}).done(function(result){
             		jslet("#wtree").expandAll();
             	});
             }
             
        	dsWarehouseTree.datasetListener(function(evtType){
        		if (evtType == jslet.data.DatasetEvent.AFTERSCROLL) {// 光标移到后触发
        			var warehouse = dsWarehouseTree.getRecord();
    				if(self._warehousePlane){
    					self._warehousePlane.createWarehousePlanByCriteria(warehouse, warehouseCodeByLayerno);
    				}
        		}
        	});
        	
		},
		/**
		 * 查询库位树
		 * @param queryUrl 查询地址
		 * @param criteria 查询条件，可以为空
		 */
		queryWarehouseTree: function(queryUrl, criteria){
			dsWarehouseTree.queryUrl(queryUrl);
			//查询库位树
	    	dsWarehouseTree.query(criteria).done(function(result){
	    		//展开全部，测试用
	    		jslet("#wtree").expandAll();
	    	});
		},
		/**
		 * 设置查询条件
		 * @param warehouse 库位树排节点对象
		 * @param warehouseCode 输入的查询条件，库位号，精确到层
		 */
		setCriteriaData: function(warehouse, warehouseCode){
			warehouseCodeByLayerno = warehouseCode;
			if(warehouse && warehouseCode
					&& warehouseCode.length > 4){
				//拍的库位号，截取掉整个库位号的后四位
				var rowWarehouseCode = warehouseCode.substring(0, warehouseCode.length - 4)
				//当前被选中的库位树节点对象
				var selectedWarehouseObj = dsWarehouseTree.getRecord();
				if(selectedWarehouseObj && selectedWarehouseObj.warehouseCode == rowWarehouseCode){
					warehousePlane.createWarehousePlanByCriteria(warehouse, warehouseCode);
				}else{
					//选中相应的排
					dsWarehouseTree.findByField('warehouseCode', rowWarehouseCode);
				}
			}else{
				Clui.show('请输入正确的库位号，库位号必须精确到层');
			}
			
		},
		getDataSet: function(){
			return DataSet;
		},
		//刷新分页信息
		reflushPageInfo: function(){
			var columns = [];
			if(dsWarehouseTree && dsWarehouseTree.dataList() && dsWarehouseTree.dataList().length>0){
    			var dataList = dsWarehouseTree.dataList();
    			$.each(dataList, function(key, value){
    				//选出是列的
    				if(!value.warehouseType){
    					columns.push(value);
    				}
        		});
    		}
		},
//		//选中排时事件
//		selectedRowSendMsg : function(warehouse){
//			var self = this;
//			//只有查询库存才触发
//			if(_actionType && _actionType=="stockQuery"){
//			}
//		} 
	}
	
	/**
	 * 点击分页中事件,上一页，下一页，首页，末页
	 * @param warehouseId 库位Id
	 * 
	 */
	window.warehouseTreeOnPageChage = function(warehouseId){
		var dataList = dsWarehouseTree.dataList();
		$.each(dataList, function(key, value){
			if(warehouseId && value && value.warehouseId== warehouseId){
				if(!value.warehouseType){
    				dsWarehouseTree.findByField('warehouseId', warehouseId);
    			}
			}
		});
	}
	
	/**
	 * 根据条件查询库位树，比如给定商品条件，查询显示商品所在的排
	 * @param queryUrl 查询地址
	 * @param criteria 查询条件
	 */
	window.queryWarehouseTree = function(queryUrl, criteria){
		dsWarehouseTree.queryUrl(queryUrl);
		//查询库位树
    	dsWarehouseTree.query(criteria).done(function(result){

    		//展开全部，测试用
    		jslet("#wtree").expandAll();
    		
    		//如果是库存查询，就选中第一排
    		if(_actionType="stockQuery"){
    			//将查询条件保存在Tree中，供后面查询时用
    			queryParam = criteria;
    			var columns = [];
    			if(dsWarehouseTree && dsWarehouseTree.dataList() && dsWarehouseTree.dataList().length>0){
        			var dataList = dsWarehouseTree.dataList();
        			$.each(dataList, function(key, value){
        				//选出是列的 ,isRow-1:是;0:否
        				if(!value.warehouseType && value.isRow){
        					columns.push(value);
        				}
            		});
        		}
    			if(columns && columns.length>0){
    				dsWarehouseTree.findByField('warehouseId', columns[0].warehouseId);
    			}
    		}	
    	});
	}
	
	return WarehouseTree;
})