/*发现测试库和线上的bo_bizmodule表的主键不同
测试的是PRIMARY KEY (`productcode`,`moduleid`)
*/

/*
修改线上的用户授权
*/
use cl_paas;

/*监控管理-到件监控*/
UPDATE bo_bizobjectmeta SET moduleid = 7 WHERE moduleid = 14 AND bocode = 'd_arrive_monitor' AND  productcode ='DBMS' AND tenantid = 0;
/*监控管理-派件监控*/
UPDATE bo_bizobjectmeta SET moduleid = 7 WHERE moduleid = 14 AND bocode = 'd_dispatch_monitor' AND  productcode ='DBMS' AND tenantid = 0;
/*监控管理-订单监控*/
UPDATE bo_bizobjectmeta SET moduleid = 7 WHERE moduleid = 14 AND bocode = 'd_order_monitor' AND  productcode ='DBMS' AND tenantid = 0;
/*监控管理-收件监控*/
UPDATE bo_bizobjectmeta SET moduleid = 7 WHERE moduleid = 14 AND bocode = 'd_receiver_monitor' AND  productcode ='DBMS' AND tenantid = 0;
/*监控管理-发件监控*/
UPDATE bo_bizobjectmeta SET moduleid = 7 WHERE moduleid = 14 AND bocode = 'd_sender_monitor' AND  productcode ='DBMS' AND tenantid = 0;
/*监控管理-签收监控*/
UPDATE bo_bizobjectmeta SET moduleid = 7 WHERE moduleid = 14 AND bocode = 'd_sign_monitor' AND  productcode ='DBMS' AND tenantid = 0;


/*报表管理-网点货款统计*/
UPDATE bo_bizobjectmeta SET moduleid = 8 WHERE moduleid = 16 AND bocode = 'd_branchpaymentstatistics' AND  productcode ='DBMS' AND tenantid = 0;
/*报表管理-网点货量统计*/
UPDATE bo_bizobjectmeta SET moduleid = 8 WHERE moduleid = 16 AND bocode = 'd_branchshipmentsstatics' AND  productcode ='DBMS' AND tenantid = 0;
/*报表管理-客户费用统计*/
UPDATE bo_bizobjectmeta SET moduleid = 8 WHERE moduleid = 16 AND bocode = 'd_customerfeesstatistics' AND  productcode ='DBMS' AND tenantid = 0;
/*报表管理-客户货款统计*/
UPDATE bo_bizobjectmeta SET moduleid = 8 WHERE moduleid = 16 AND bocode = 'd_customerpaymentstatistics' AND  productcode ='DBMS' AND tenantid = 0;
/*报表管理-签收率统计*/
UPDATE bo_bizobjectmeta SET moduleid = 8 WHERE moduleid = 16 AND bocode = 'd_signratestatistics' AND  productcode ='DBMS' AND tenantid = 0;
/*报表管理-账单统计*/
UPDATE bo_bizobjectmeta SET moduleid = 8 WHERE moduleid = 16 AND bocode = 'd_accountsheetstatistics' AND  productcode ='DBMS' AND tenantid = 0;
/*报表管理-账单统计*/
INSERT INTO bo_bizobjectmeta 
(tenantid  , productcode, bocode , boname , moduleid , keyfield , datasource , dbschema , readonly , istenantobject )
VALUES
(58 , 'DBMS' , 'd_accountsheetstatistics' , '账单统计' , 8 , 'orderNo' , 'dbms' , 'cl_dms' , 0 ,1);

INSERT INTO ui_menu
(menuid , productcode , menucode , menuname , parentmenuid , url , bocode , displayorder ,visible , autoopen)
VALUES
(541002 , 'DBMS' , 161 , '账单管理' , 298 , '/dbms/view/finance/accountsheetstatistics.html' , 'd_accountsheetstatistics' , 5 , 1 ,0);



/*货款管理-收款中心*/
UPDATE bo_bizobjectmeta SET moduleid = 10 WHERE moduleid = 18 AND bocode = 'd_fin_goodspaymentaccount_cr' AND  productcode ='DBMS' AND tenantid = 0;
/*货款管理-货款查询*/
UPDATE bo_bizobjectmeta SET moduleid = 10 WHERE moduleid = 18 AND bocode = 'd_fin_goodspaymentaccount_find' AND  productcode ='DBMS' AND tenantid = 0;
/*货款管理-网点返款*/
UPDATE bo_bizobjectmeta SET moduleid = 10 WHERE moduleid = 18 AND bocode = 'd_fin_goodspaymentcollect_bc' AND  productcode ='DBMS' AND tenantid = 0;
/*货款管理-网点收款*/
UPDATE bo_bizobjectmeta SET moduleid = 10 WHERE moduleid = 18 AND bocode = 'd_fin_goodspaymentcollect_br' AND  productcode ='DBMS' AND tenantid = 0;


/*操作管理-扫描记录查询*/
UPDATE bo_bizobjectmeta SET moduleid = 9 WHERE moduleid = 17 AND bocode = 'd_pda_signbill' AND  productcode ='DBMS' AND tenantid = 0;
/*操作管理-预分拣管理*/
UPDATE bo_bizobjectmeta SET moduleid = 9 WHERE moduleid = 17 AND bocode = 'd_prosort' AND  productcode ='DBMS' AND tenantid = 0;
/*操作管理-柜台到件扫描*/
UPDATE bo_bizobjectmeta SET moduleid = 9 WHERE moduleid = 17 AND bocode = 'd_topiecesscan' AND  productcode ='DBMS' AND tenantid = 0;

/*回单管理-回单收件扫描*/
UPDATE bo_bizobjectmeta SET moduleid = 3  WHERE moduleid = 6 AND bocode = 'd_pickupscan_menu' AND  productcode ='DBMS' AND tenantid = 0;
/*回单到件扫描*/
UPDATE bo_bizobjectmeta SET moduleid = 3  WHERE moduleid = 6 AND bocode = 'd_arrivalscan_menu' AND  productcode ='DBMS' AND tenantid = 0;
/*回单发件扫描*/
UPDATE bo_bizobjectmeta SET moduleid = 3  WHERE moduleid = 6 AND bocode = 'd_sendscan_menu' AND  productcode ='DBMS' AND tenantid = 0;
/*回单返件扫描*/
UPDATE bo_bizobjectmeta SET moduleid = 3  WHERE moduleid = 6 AND bocode = 'd_tocustomerscan_menu' AND  productcode ='DBMS' AND tenantid = 0;
/*回单查询*/
UPDATE bo_bizobjectmeta SET moduleid = 3  WHERE moduleid = 6 AND bocode = 'd_backbillquery_menu' AND  productcode ='DBMS' AND tenantid = 0;
/*中心回单监控*/
UPDATE bo_bizobjectmeta SET moduleid = 3  WHERE moduleid = 6 AND bocode = 'd_monitorofmidbranch_menu' AND  productcode ='DBMS' AND tenantid = 0;

/*财务管理-结算预付款充值*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_js_fin_advancerecord_recharge'  ;
/*财务管理-客户运费结算*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'd_customerfreight' AND  productcode ='DBMS' ;
/*财务管理-客户货款结算*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'd_goodspayment' AND  productcode ='DBMS' ;

/*财务管理-与网点结算*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'd_fin_accountsheet' AND  productcode ='DBMS' ;
/*财务管理-网点账务对账*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'd_fin_accountsheetfind' AND  productcode ='DBMS';
/*财务管理-货款预付款充值*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_fin_advancerecord_recharge' AND  productcode ='DBMS' ;
/*财务管理-货款预付款冲账*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_fin_advancerecord_strike_balance' AND  productcode ='DBMS' ;

/*财务管理-货款预付款查询*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_fin_advancerecord_query' AND  productcode ='DBMS' ;
/*财务管理-货款预付款账户管理*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_advanceaccount_add' AND  productcode ='DBMS' ;
/*财务管理-结算预付款冲账*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_js_fin_advancerecord_strike_balance' AND  productcode ='DBMS' ;
/*财务管理-结算预付款查询*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_js_fin_advancerecord_query' AND  productcode ='DBMS' ;
/*财务管理-结算预付款账户管理*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_js_advanceaccount_add' AND  productcode ='DBMS' ;
/*财务管理-结算预付款费用设置*/
UPDATE bo_bizobjectmeta SET moduleid = 4  WHERE moduleid = 8 AND bocode = 'ap_fin_advancefeetype' AND  productcode ='DBMS' ;


/*服务管理  改变操作管理moduleid 影响到其他租户*/
UPDATE bo_bizmodule SET moduleid = 17 , modulecode = 17 WHERE moduleid = 9 AND modulecode = 9 AND modulename ='操作管理' AND productcode ='DBMS' ;
UPDATE bo_bizmodule SET modulename ='服务管理' , moduleid = 9 , modulecode = 9  WHERE moduleid = 5 AND modulecode = 5 AND productcode ='DBMS';

/*操作管理-预分拣管理*/
UPDATE bo_bizobjectmeta SET moduleid = 17 WHERE bocode = 'd_prosort' AND  productcode = 'DBMS'  AND boname ='预分拣管理' AND moduleid = 9;
/*操作管理-柜台到件扫描*/
UPDATE bo_bizobjectmeta SET moduleid = 17 WHERE bocode ='d_topiecesscan' AND productcode = 'DBMS' AND moduleid = 9;
UPDATE bo_bizobjectmeta SET boname ='柜台到件扫描' WHERE bocode ='d_topiecesscan' AND productcode = 'DBMS' AND tenantid = '58' AND boname ='柜台到件';
/*操作管理 - 扫描记录查询*/
UPDATE bo_bizobjectmeta SET moduleid = 17 WHERE bocode = 'd_pda_signbill' AND productcode ='DBMS' AND moduleid = 9;

/*异常监控 -问题件登记*/
UPDATE bo_bizobjectmeta SET moduleid = 6 WHERE bocode = 'd_odr_troublepackage_add' AND productcode = 'DBMS' AND moduleid = 10 AND tenantid = 0;
/*异常监控 -问题件处理*/
UPDATE bo_bizobjectmeta SET moduleid = 6 WHERE bocode = 'd_odr_troublepackage_dispose' AND productcode = 'DBMS' AND moduleid = 10 AND tenantid = 0;
/*异常监控 -问题件查询*/
UPDATE bo_bizobjectmeta SET moduleid = 6 WHERE bocode = 'd_odr_troublepackage' AND productcode = 'DBMS' AND moduleid = 10 AND tenantid = 0;


/*基础设置-
寄件区域维护*/
INSERT INTO  bo_bizobjectmeta
(tenantid , productcode ,bocode , boname, moduleid , keyfield ,datasource , dbtable ,dbpk ,  indexfields , istenantobject)
VALUES
(0 , 'DBMS' , 'sendregion_menu' , '寄件区域维护' , 2 , 'quoteId' , 'tbms' , 'fin_quoteprice' , 'quoteid' ,'createtime desc' , 1);
/*基础设置-
中转费用报价*/
INSERT INTO  bo_bizobjectmeta
(tenantid , productcode ,bocode , boname, moduleid , keyfield ,datasource , dbtable ,dbpk ,  indexfields , istenantobject)
VALUES
(0 , 'DBMS' , 'fin_transitfee_quoteprice' , '中转费用报价' , 2 , 'quoteId' , 'dbms' , 'fin_quoteprice' , 'quoteid' ,'createtime desc' , 1);


/*物料管理*/
INSERT INTO bo_bizmodule 
(moduleid , tenantid , productcode , modulecode , modulename , parentmoduleid ,remark)
VALUES 
('12', '0', 'DBMS', '12', '物料管理', '0', null);
/*物料管理-物料申购*/
INSERT INTO ui_menu
(menuid, productcode , menuname , parentmenuid , url , bocode , displayorder , visible , autoopen)
VALUES
(541003 , 'DBMS' , '物料申购' , 52002,'/lsbc/view/material/materialapplication.html' , 'mat_materialapplication' , 0 , 1, 0);

