define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcommon").bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require("common").utils;
	var DataSet = require("./stocklistconfirm-ds");
	var menuId = Utils.request('menuId');
	//查询条件数据集
	var dsCriteria = DataSet.dsCriteria;
	//上架清单数据
	var dsOrder = DataSet.dsOrder;

  //初始化数据上架清单数据
//  dsOrder.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
  dsOrder.queryUrl('/cl-wms/stockinscan/count/find.do');
  
  
   //委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.filtered(true);
			//测试用,查询订单数据
			  dsOrder.query();
		}
	})
  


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
	
	
	
     //事件组
	 var events = {
			 orderDetailQuery : function() {
				 if(dsCriteria.getFieldValue('orderCode') != null){
					 dsOrder.query(dsCriteria.getRecord());
					}else {
						etd = dsCriteria.getFieldValue('orderDate',0).getTime();
						eta = dsCriteria.getFieldValue('orderDate',1).getTime();
						if((eta - etd)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsOrder.query(dsCriteria);
						}
					}
		},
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
		
		//生成入库单
		orderDetailGenerate: function(){
			var orderCode = dsOrder.getFieldValue("orderCode");
			console.log(orderCode)
			if(!orderCode){
				Clui.alert("请选择入库订单！",null,"error");
				return;
			}
			PackingList.builderList(orderCode);
		 }
	  };
	 
	 
		var eventMap = {
			"#btnSearch click" : events.orderDetailQuery,
			"#btnCancle click" : events.orderDetailCancel,
		};
		//增加明细链接
		var commandCellRender = {createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '入库确认明细';
			a.href = 'javascript:void(0);';
	        a.onclick=function(){
	        	setTimeout(function(){
	        		DataSet.showPage();
	        	}, 1);
	        }
	        oDiv.style.textAlign = 'center';
	        $(oDiv).addClass('tbl-cell-event')
	        otd.appendChild(oDiv);
	        oDiv.appendChild(a);
		}};
		
		tableCfg = { type:'DBTable',dataset:'dsOrder', fixedCols:0,  hasSeqCol:true,
	            columns: [{cellRender: commandCellRender, width:100, label:'操作'}]
	     };
	
		//----显示入库单详细数据start
		var detailDialog = Clui.createDialog({
			title: '',
			contentId: 'detailDialog',
			width: '95%',
	        height: 750,
	        buttons:[]
		});
		
		//选中的订单对象
		var orderGoodsObj;
		DataSet.showPage = function(){
			
			var pageUrl = "/wbms/view/common/stockinaffirmbywarehouse.html"
				$("#detailFrame").attr('src',pageUrl);
				 window.setTimeout(function(){
					 orderGoodsObj = dsOrder.getRecord();
					 detailDialog.show();
				}, 1);
				
		}
		//全局事件  打开库位分配页面时调用
		window.getCriteriaByAffirm = function() {
			//queryType: 查询类型，queryCriteria: 查询条件
			return {queryType: 'stockinaffirm', queryCriteria: orderGoodsObj};
		}
		
		
		//----------------------------------------显示入库单详细数据end
		// 启用事件
		Utils.fireEvent(eventMap);
		jslet.ui.install(null, function(){
			parent.globalModule.pageDone(menuId);
		});
		Utils.autoPageSize();
});