/***
 * 
 * Date 2015-5-15 
 * Author: abin.ge
 * Title: 下架确认清单 -.js
 */

define(function(require,exports,module){
	var $ = require("$"),
	jslet = require("jslet-ui"),// 引入jslet包
	Cache = require("bizcommon").bizcache,//引入缓存包
	Clui = require('clui'),// 引入公共包
	DataSet = {},// 定义数据集对象
	tabFldCfg=[],// 定义dataset结构对象
	data=[],// 定义dataset数据对象
	Utils = require("common").utils;
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var DataSet = require("./stockoutconfirm-ds");
	//详情页面需要用到全局变量
	//拣货库位面板变量(key：rowCode value:对应排拣货面板的data)
	var leftPanelRow;
	//pda拣货库位面板变量(key：rowCode value:对应排拣货面板的data)
	var rightPanelRow;
	//拣货库位对应的商品列表(key：库位号 value:拥有的拣货商品)
	var leftGoods;
	//pda库位对应的商品列表(key：库位号 value:拥有的拣货商品)
	var rightGoods;
	var diffNum;		//差异总数
	var diffRowList;		//差异排列表
	//是否pda数据覆盖过  false:未覆盖  true:已覆盖 
	var coverFlag=false;
	//左侧库位树对应排的ID集合
	var rowIdList;
	
	//库位面板平面图对象引入
	var warePanelDataSet = require("warehousepanelcommon");
	var leftPanelDataSet = warePanelDataSet.dsWarehouseLeft;
	var leftGoodsDataSet = warePanelDataSet.dsGoodsLeft;
	var rightPanelDataSet = warePanelDataSet.dsWarehouseRight;
	var rightGoodsDataSet = warePanelDataSet.dsGoodsRight;
	
	//下单确认详情弹出框内容js
	//初始化左侧库位树信息
	var WarehouseTree = require('warehousetree');
	var warehouseTree = new WarehouseTree({root: "#warehouseTree"});
	var dsWarehouseTree = warehouseTree.getDataSet().dsWarehouseTree;
	//树节点点击事件监听
	dsWarehouseTree.datasetListener(function(evtType){
		if (evtType == jslet.data.DatasetEvent.AFTERSCROLL) {// 光标移到后触发
			var warehouse = dsWarehouseTree.getRecord();
			if(warehouse && warehouse.columns > 0 && warehouse.layers > 0){
				if(!warehouse.warehouseType){
					createWarehousePlan(warehouse);
					if($('#labTotal').text()!='0'){
						var flag =false;
						for(var i=0;i<diffRowList.length;i++){
							if(warehouse.warehouseId==diffRowList[i]){
								$('#labPageNum').text(i+1);
								flag = true;
							}
						}
						if(!flag){
							$('#labPageNum').text(0);
						}
					}
				}else{
					rightPanelDataSet.dataList(null);
					leftPanelDataSet.dataList(null);
					setGoodsDataSetNull();
					$('#labPageNum').text(0);
				}
			}else{
				rightPanelDataSet.dataList(null);
				leftPanelDataSet.dataList(null);
				setGoodsDataSetNull();
				$('#labPageNum').text(0);
			}
		}
	 });
	
	//将商品列表dataSet置空
	function setGoodsDataSetNull(){
		leftGoodsDataSet.dataList(null);
		rightGoodsDataSet.dataList(null);
	}
	
	
	//获取下架清单查询数据集
	
	var dsCriteria = DataSet.dsCriteria;
	var dsStockoutConfirmDetail = DataSet.dsStockoutConfirmDetail;
	
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	//将默认时间绑定到field上
	dsCriteria.setFieldValue('orderDate', datestart, 0);
	dsCriteria.setFieldValue('orderDate',dateend, 1);
	
    //初始化数据
	dsStockoutConfirmDetail.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
    dsStockoutConfirmDetail.queryUrl('/cl-wms/stockoutconfirm/findstockoutlist.do');
    // 从本地缓存中读取数据
	var branchCode = user.branchCode;
	
	//货主数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('like([branchCode], "' + branchCode + '%")');
			DataSet.dsCustomer.filtered(true);
		}
	})
	
	//客户数据集
	Cache.queryData('pub_customerreceiver').done(function(data){
		if(data){
			DataSet.receiverCusDs.dataList(data);
			DataSet.receiverCusDs.fixedFilter('like([branchCode], "' + branchCode + '%")');
			DataSet.receiverCusDs.filtered(true);
		}
	});
	
	//货物类型缓存数据集
	Cache.queryData('w_pub_goodstype').done(function(data){
		if(data){
			warePanelDataSet.goodstypeDs.dataList(data);
		}
	});
	
	//包装类型缓存数据集
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			warePanelDataSet.packageTypeDs.dataList(data);
		}
	});
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('orderDate', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('orderDate', eta, 1);
	
	// 下单确认详情弹出框
	var dialogStockOutConfirm = Clui.createDialog({
		title: '库位详情',
		contentId: 'dialogStockOutConfirm',
		width: '90%',
        height: '90%',
        buttons: []
	});
	
	//左侧面板点击事件监听
	leftPanelDataSet.selection.onChanged(function(startRecno, endRecno, fields, selected){ 
		var code = leftPanelDataSet.getFieldValue(fields[0]);
		var key = $(code).find(".warecode").html();
		if(coverFlag){
			//覆盖了,读取pda的商品数据
			leftGoodsDataSet.dataList(rightGoods[key]);
		}else{
			//没有，还是读取拣货单的商品数据
			leftGoodsDataSet.dataList(leftGoods[key]);
		}
		//按照顺序号字段进行倒序排列
		leftGoodsDataSet.fixedIndexFields("seqNo desc");
	});
	
	//右侧面板点击事件监听
	rightPanelDataSet.selection.onChanged(function(startRecno, endRecno, fields, selected){ 
		var code = rightPanelDataSet.getFieldValue(fields[0]);
		var key = $(code).find(".warecode").html();
		rightGoodsDataSet.dataList(rightGoods[key]);
		//按照顺序号字段进行倒序排列
		rightGoodsDataSet.fixedIndexFields("seqNo desc");
	});
	//出库订单ID
	var pickListId;
    //增加明细链接
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '详细';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		pickListId = dsStockoutConfirmDetail.getFieldValue("pickListId");
        		$('#labStockOutOrderCode').text(dsStockoutConfirmDetail.getFieldValue("pickListCode"));
        		var planGoodsTotal = dsStockoutConfirmDetail.getFieldValue("totalQuantity");
        		$('#labPlanQuantity').text(planGoodsTotal);
        		$('#labPlanVolume').text(dsStockoutConfirmDetail.getFieldValue("totalVolume"));
        		var dat = {"simpleCriteria":{"pickListId":dsStockoutConfirmDetail.getFieldValue("pickListId")}};
        		Utils.ajax({
     			   url: "/cl-wms/stockoutconfirm/findstockoutdetail.do",
     			   dataJson: dat,
     			   success: function(data){
     				  //填充库位树数据
     				  dsWarehouseTree.dataList(data.main[0].warehouseTreeList);
     				  //解析页面需要数据
     				  resolveRowPanelDataToMap(data);
     				  
     				  //填充头部数据项
     				 $('#labRealQuantity').text(data.main[0].pdaGoodsNumTotal);
     				 $('#labRealVolume').text((data.main[0].pdaGoodsVolumeSum).toFixed(2));
     				 $('#labDifference').text(diffNum);
     				 $('#labTotal').text(diffRowList.length);
     				 $('#labPageNum').text(diffRowList.length==0?0:1);
     				 
     				 //判断后台返回字段isEqual是否为0，0：商品类型及对应数据完全匹配  1：不匹配
     				 if(data.main[0].isEqual=='1'){
     					 //相等
     					 $("#btnPdaCover").attr('disabled',true);
     				 }
     				 
     				//判断是否有差异，有责默认跳转到第一个有差异的排，无则默认调到第一排
     				 if(diffRowList.length==0){
     					 //无，跳转到第一排
     					dsWarehouseTree.findByField('warehouseId', rowIdList[0]);
     				 }else{
     					 //有，跳转到第一差异页
     					dsWarehouseTree.findByField('warehouseId', diffRowList[0]);
     				 }
     				
     				 
     				 //显示弹出框
     				 dialogStockOutConfirm.show();
     				 //展开全部，测试用
     				 jslet("#wtree").expandAll();
     			   },
     			   error:function(){
     				   Clui.alert("查询出库详情数据出错",null,'error');
     			   }
     			 });
        	},1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	//解析面板数据到对应排
	function resolveRowPanelDataToMap(data){
		//重新初始化
		rowIdList = data.main[0].rowIdList;
		leftPanelRow = new Array();
		rightPanelRow = new Array();
		leftGoods = new Array();
		rightGoods = new Array();
		var tempLDataset = data.main[0].leftPanelDataSet;
		var tempRDataset = data.main[0].rightPanelDataSet;
		var tempLGoods = data.main[0].leftGoodsList;
		var tempRGoods = data.main[0].rightGoodsList;
		diffNum = data.main[0].diffNum;		
		diffRowList = data.main[0].diffRowList;
		
		var rowCode;
		for(var i=0;i<tempLDataset.length;i++){
			for(var key in tempLDataset[i]){
				leftPanelRow[key]=tempLDataset[i][key];
			}
			for(var key in tempRDataset[i]){
				rightPanelRow[key]=tempRDataset[i][key];
			}
		}
		for(var key in tempLGoods){
			leftGoods[key]=tempLGoods[key];
		}
		
		for(var key in tempRGoods){
			rightGoods[key]=tempRGoods[key];
		}
	}
	
	//定义显示列表数据集
	tableCfg = { type:'DBTable',dataset:'dsStockoutConfirmDetail',onlySpecifiedCol: true ,rowHeight:28 ,
            columns: [
                      {cellRender: 
                      commandCellRender, width:100, label:'操作'},
                      { field: "pickListCode" },
                      { field: "customerId" },
                      { field: "receiverId"},
                      { field: "contactor" },
                      { field: "contactorPhone" },
                      { field: "totalQuantity" },
                      { field: "totalVolume" },
                      { field: "sendAddress" },
                      { field: "orderDate" },
                      ]
     };
	
	//库位树排节点点击触发事件
	function createWarehousePlan(warehouse){
		//1. 根据实际排的列、层来画左侧表格
		for(var i = 1; i <= 50; i++){
			var fieldRow = leftPanelDataSet.getField('column' + i);
			if(i <= warehouse.columns){
				fieldRow.visible(true);//现实列
			}else{
				fieldRow.visible(false);//隐藏列
			}
		}
		jslet('#tabWarehouse_pick').renderAll();//刷新表格 
		//2. 根据实际排的列、层来画侧表格
		for(var i = 1; i <= 50; i++){
			var fieldRow = rightPanelDataSet.getField('column' + i);
			if(i <= warehouse.columns){
				fieldRow.visible(true);//现实列
			}else{
				fieldRow.visible(false);//隐藏列
			}
		}
		jslet('#tabWarehouse_pda').renderAll();//刷新表格 
		rightPanelDataSet.dataList(rightPanelRow[warehouse.warehouseCode]);
		if(coverFlag){
			//已覆盖，这里填充Pda的数据
			leftPanelDataSet.dataList(rightPanelRow[warehouse.warehouseCode]);
			//将有差异的库位名称颜色变为正常(灰色)
			$('#tabWarehouse_pick .diffClass').css('color','grey');
			$('#tabWarehouse_pda .diffClass').css('color','grey');
		}else{
			//未覆盖，这里填充拣货清单的数据
			leftPanelDataSet.dataList(leftPanelRow[warehouse.warehouseCode]);
		}
		
		setGoodsDataSetNull();
	}
	
	var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "pickListCode") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "orderDate" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('orderDate',0).getTime();
        	   eta = dsCriteria.getFieldValue('orderDate',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('订单时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
    
    //根据是否覆盖调整差异总数和差异排分页数
    function adjustDiffNum(){
    	if(coverFlag){
    		//覆盖了，将数量调整为0
    		$('#labDifference').text(0);
    		$('#labTotal').text(0);
    		$('#labPageNum').text(0);
    	}else{
    		$('#labDifference').text(diffNum);
			 $('#labTotal').text(diffRowList.length);
			 $('#labPageNum').text(diffRowList.length==0?0:1);
    	}
    }
    
	   //事件组
		 var events = {
			 //查询		
			 orderDetailQuery : function() {
					if(dsCriteria.getFieldValue('pickListCode') != null){
						dsStockoutConfirmDetail.query(dsCriteria.getRecord());
					}else {
						etd = dsCriteria.getFieldValue('orderDate',0).getTime();
						eta = dsCriteria.getFieldValue('orderDate',1).getTime();
						if((eta - etd)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsStockoutConfirmDetail.query(dsCriteria);
						}
					}
			},
			
			//查询条件清空
			orderDetailCancel:function(){
				dsCriteria.dataList(null);
				//设置默认时间为当天00：00:00；
				var etd = new Date();
				etd.setHours(0);
				etd.setMinutes(0);
				etd.setSeconds(0);
				dsCriteria.setFieldValue('orderDate', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				dsCriteria.setFieldValue('orderDate', eta, 1);
				},
			//确认拣货单数据保存	
			confirmSave:function(){
				//提交当前拣货单商品数据到后台
				var goodsList = new Array();
				var goodsTempList;
				var commitGoodsList;
				if(coverFlag){
					//提交的是pda覆盖的商品库位信息
					commitGoodsList = rightGoods;
				}else{
					commitGoodsList = leftGoods;
				}
				//进行商品数据的提取封装
				for(var key in commitGoodsList){
					goodsTempList = commitGoodsList[key];
					for(var i=0;i<goodsTempList.length;i++){
						goodsList.push(goodsTempList[i]);
					}
				}
				
				var param = {"simpleCriteria":{"stockGoodsDetail":goodsList,"pickListId":pickListId}};
				Utils.ajax({
	     			   url: "/cl-wms/stockoutconfirm/savestockoutconfirmgoods.do",
	     			   dataJson: param,
	     			   success: function(data){
	     				  Clui.alert("下架确认成功",null,'success');
	     				  //重新查询刷新一下列表数据
	     				  	if(dsCriteria.getFieldValue('pickListCode') != null){
		 						dsStockoutConfirmDetail.query(dsCriteria.getRecord());
		 					}else {
		 						etd = dsCriteria.getFieldValue('orderDate',0).getTime();
		 						eta = dsCriteria.getFieldValue('orderDate',1).getTime();
		 						if((eta - etd)/(1000*60*60*24) > 31){
		 							Clui.show('订单时间查询跨度不能超过一个月！');
		 							return false;
		 						}else{
		 							dsStockoutConfirmDetail.query(dsCriteria);
		 						}
		 					}
	     				  dialogStockOutConfirm.hide();
	     			   },
	     			   error:function(){
	     				   Clui.alert("保存下架确认数据出错",null,'error');
	     			   }
	     		});
			},
			//pda数据覆盖
			pdaCover:function(){
				if(!coverFlag){
					coverFlag = true;
					//重新填充拣货单的数据为pda数据
					leftPanelDataSet.dataList(rightPanelRow[currentRow]);
					setGoodsDataSetNull();	
					//将有差异的库位名称颜色变为正常(灰色)
					$('#tabWarehouse_pick .diffClass').css('color','grey');
					$('#tabWarehouse_pda .diffClass').css('color','grey');
					adjustDiffNum();
				}
			},
			//导出商品事件实现
			exportData : function() {
				var fileName = '拣货单信息.csv', data = dsStockoutConfirmDetail.exportCsv(true, true);
				//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
			    //filesaver(blob, fileName);
			    ENI.exports(data, fileName);
			},
			//取消Pda数据覆盖
			cancelPdaCover:function(){
				if(coverFlag){
					coverFlag = false;
					//重新填充拣货单为原始数据
					leftPanelDataSet.dataList(leftPanelRow[currentRow]);
					//将商品dataSet置空
					setGoodsDataSetNull();				
					//将有差异的库位名称颜色变为正常(灰色)
					$('#tabWarehouse_pick .diffClass').css('color','red');
					$('#tabWarehouse_pda .diffClass').css('color','red');
					adjustDiffNum();
				}
			},
			//差异首页跳转
			toFirstDiffRow:function(){
				if($('#labDifference').text()=='0'){
					Clui.show('当前对比无差异排数据！');
				}else{
					dsWarehouseTree.findByField('warehouseId', diffRowList[0]);
					$('#labPageNum').text(1);
				}
			},
			//差异上一页跳转
			toPreDiffRow:function(){
				if($('#labDifference').text()=='0'){
					Clui.show('当前对比无差异排数据！');
				}else{
					var currentPage = parseInt($('#labPageNum').text());
					if(currentPage==1){
						Clui.show('当前已是第一页！');
					}else{
						if(currentPage>0){
							$('#labPageNum').text(currentPage-1);
							dsWarehouseTree.findByField('warehouseId', diffRowList[currentPage-2]);
						}
					}
				}
			},
			//差异下一页跳转
			toNextDiffRow:function(){
				if($('#labDifference').text()=='0'){
					Clui.show('当前对比无差异排数据！');
				}else{
					var currentPage = parseInt($('#labPageNum').text());
					if(currentPage==diffRowList.length){
						Clui.show('当前已是最后一页！');
					}else{
						$('#labPageNum').text(currentPage+1);
						dsWarehouseTree.findByField('warehouseId', diffRowList[currentPage]);
					}
				}
			},
			//差异最后一个跳转
			toLastDiffRow:function(){
				if($('#labDifference').text()=='0'){
					Clui.show('当前对比无差异排数据！');
				}else{
					var currentPage = parseInt($('#labPageNum').text());
					$('#labPageNum').text(diffRowList.length);
					dsWarehouseTree.findByField('warehouseId', diffRowList[diffRowList.length-1]);
				}
			}
		};
		 // 点击事件
			var eventMap = {
				"#btnSearch click" : events.orderDetailQuery,
				"#btnCancle click" : events.orderDetailCancel,
				"#btnConfirmSave click" : events.confirmSave,
				"#btnPdaCover click" : events.pdaCover,
				"#btnExport click" : events.exportData,
				"#btnPdaCoverCancel click" : events.cancelPdaCover,
				"#firstPage click" : events.toFirstDiffRow,
				"#prePage click" : events.toPreDiffRow,
				"#nextPage click" : events.toNextDiffRow,
				"#lastPage click" : events.toLastDiffRow,
			};
			
			
			//获取焦点
			dsCriteria.focusEditControl('pickListCode');
			//下架清单合计start,订单号,总件数,已拣货总件数,总体积
			function stockoutConfirmDetail(){
			    var data = dsStockoutConfirmDetail.dataList();
			    var orderCodeNoCount = 0,  //订单号
			    	quantitySum = 0,  //总件数
			    	volumeSum = 0, //总体积 
			    	quantity = 0;//已拣货总件数
			    var orderCodeNo = {};
			    if(data && data.length > 0){
			    	$.each(data, function(key,value){
			    		quantitySum = quantitySum + value.totalQuantity;
			    		quantity = quantity + value.quantity;
			    		volumeSum = volumeSum + value.totalVolume;
			    		if(!or[value.ordercode]){
			    			orderCodeNo[value.ordercode] = value.ordercode;
			    			orderCodeNoCount++;
			    		}
			    	})
			    }
			    $('#orderCodeCountLab').text(orderCodeNoCount);
		    	$('#quantitySumLab').text(quantitySum);
		    	$('#volumeSumLab').text(volumeSum);
		    	$('#pickSumLab"').text(quantity);
			}
			
			// 启用事件
			Utils.autoPageSize(147);
			Utils.fireEvent(eventMap);
			jslet.ui.install(null, function(){
				parent.globalModule.pageDone(menuId);
			});
			
			//获取焦点
			dsCriteria.focusEditControl('pickListCode');
});