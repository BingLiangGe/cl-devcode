/**
 * Title: 各个库的关联信息、版本信息
 * Author: honger.zheng
 * Date: 2015-01-14
 * */
seajs.config({
    alias: {

    	   //xxx管理
        //'xxx': '/wbms/asset/xxx/src/xxx'
    	//欢迎页
    	'welcome': '/wbms/asset/common/welcome',
    	
    	//库位分配公共脚本
    	'allocationutils': '/wbms/asset/common/allocationutils',
    	//公共库位界面
    	'warehouse': '/wbms/asset/common/warehouse',
    	//库位树
    	'warehousetree': '/wbms/asset/common/warehousetree',
    	//库位排对象的平面图
    	'warehouseplane': '/wbms/asset/common/warehouseplane',
    	
    	//库位中的货物明细
    	'warehousegoods': '/wbms/asset/common/warehousegoods',
    	//库位分配头部
    	'warehousehead': '/wbms/asset/common/warehousehead',
    	//货物明细（公共脚本）
    	'goodsdetail': '/wbms/asset/common/goodsdetail',
    	
    	//二期上架确认
    	'putawayaffirm': '/wbms/asset/stockin/putaway/putawayaffirm',
    	//二期上架清单
    	'putawaydetail': '/wbms/asset/stockin/putaway/putawaydetail',
    	
    	
    	
    	//上架确认：库位弹窗页面详情
    	'stockinaffirmbywarehouse': '/wbms/asset/common/stockinaffirm/stockinaffirmbywarehouse',
    	//上架确认：库存中货物库位排对象的平面图,
    	'warehouseplanebystock': '/wbms/asset/common/stockinaffirm/warehouseplanebystock',
    	//上架确认：PDA商品库位排对象的平面图
    	'warehouseplanebypda': '/wbms/asset/common/stockinaffirm/warehouseplanebypda',

        //出库订单管理
    	'importtemplate': '/wbms/asset/stockout/order/importtemplate',
    	'stockoutorderimport': '/wbms/asset/stockout/order/stockoutorderimport',
    	//出库订单查询
    	'stockoutorderfind': '/wbms/asset/stockout/order/stockoutorderfind',
    	//生成拣货作业单
    	'stockoutorderlist': '/wbms/asset/stockout/order/stockoutorderlist',
        'stockoutorder': '/wbms/asset/stockout/order/stockoutorder',
        //装箱单扫描
        'packscan': '/wbms/asset/stockout/order/packscan',
        
    	//入库订单管理
    	'stockinorder' : '/wbms/asset/stockin/order/stockinorder',

    	//入库订单管理
    	'stockinorder' : '/wbms/asset/stockin/order/stockinorder',
    	//入库订单查询
    	'stockinorderquery' : '/wbms/asset/stockin/order/stockinorderquery',
    	//库存分配
        'allocation': '/wbms/asset/stockin/allocation/allocation',

        //发货查询
        'deliveryinfo':'/wbms/asset/delivery/deliveryinfo',
        //发货管理
        'deliverymanage':'/wbms/asset/delivery/deliverymanage',
    	//上架清单
    	'stocklist' : '/wbms/asset/stockin/stockin/stocklist',
    	'stocklistdetail' : '/wbms/asset/stockin/stockin/stocklistdetail',
    	
    	 //入库确认
      	'stocklistconfirm':'/wbms/asset/stockin/stockin/stocklistconfirm',
      	 //入库确认明细
      	'stocklistconfirmdetail':'/wbms/asset/stockin/stockin/stocklistconfirmdetail',
   
      	 //生成入库单明细详情
      	'stocklistconfirmdetailitem':'/wbms/asset/stockin/stockin/stocklistconfirmdetailitem',
     
      	//下架确认
    	'stockoutconfirm':'/wbms/asset/stockout/stockout/stockoutconfirm',

    	//下架确认右侧面
        'warehousepanelcommon':'/wbms/asset/common/inoutwarehouseplane-ds',
    	
    	//客户库存查询
    	'customerstockinfo': '/wbms/asset/stock/stock/customerstockinfo',
    		
    	//仓库管理
        'warehousemanage': '/wbms/asset/warehouse/warehousemanage',
        	  
        //库存查询
        'stockinfo': '/wbms/asset/stock/stock/stockinfo',
         
        //客户登陆
        'customerlogin': '/wbms/asset/customer/customerlogin',
          	
        //客户index
        'customerindex': '/wbms/asset/customer/customerindex',
        
        //扫描查询
        'scanquery': '/wbms/asset/scan/scanquery',
        
        'customerindex': '/wbms/asset/customer/customerindex',
        //入库订单审核			 
       'storageinorderaudit':'/wbms/asset/stockin/stockin/storageinorderaudit',
        //出库订单审核
       'storageoutorderaudit' : '/wbms/asset/stockout/order/storageoutorderaudit',
        //条码打印
       'barcodeprinting' :'/wbms/asset/stockin/stockin/barcodeprinting',
        //到货登记
       'arrivalregistration' :'/wbms/asset/stockin/stockin/arrivalregistration',
       
       //货物管理
       'goods': '/wbms/asset/goods/goods',
       
       //进销存报表
       'stocktransationreport': '/wbms/asset/stock/stocktransation/stocktransationreport',
       
       //财务数据输入
       'feelist': '/wbms/asset/fee/feelist',
    }
});
