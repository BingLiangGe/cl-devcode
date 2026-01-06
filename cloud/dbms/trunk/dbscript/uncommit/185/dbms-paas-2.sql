use cl_paas;

/*系统管理-任务定义*/
UPDATE bo_bizobjectmeta SET productcode ='PAAS' WHERE bocode ='job_defination' AND  productcode ='' AND tenantid = 0;
UPDATE  bo_bizaction  SET actionname ='任务查询' WHERE bocode = 'job_defination' AND actioncode='query' AND tenantid = 0;
UPDATE  bo_bizaction  SET actionname ='任务编辑' WHERE bocode = 'job_defination' AND actioncode='edit' AND tenantid = 0;

/*系统管理 -任务调度*/
UPDATE bo_bizobjectmeta SET productcode ='PAAS' WHERE bocode = 'job_schedule'  AND productcode ='' AND tenantid = 0 ;

/*订单管理*/
UPDATE bo_bizmodule SET modulename='订单管理' WHERE productcode ='DBMS' AND moduleid=11 ;
/*订单管理 -订单导入*/
INSERT INTO bo_bizaction(tenantid , productcode , bocode, actioncode , actionname , remark) VALUES(0 , 'DBMS' , 'order_import_data' ,'import' ,'订单导入' , null);


/*服务管理*/
/*错位修改moduleId*/
UPDATE bo_bizobjectmeta SET moduleid = 17 WHERE  moduleid = 9 AND  bocode ='d_prosort' AND  productcode = 'DBMS' AND tenantid = 0;

UPDATE bo_bizobjectmeta SET boname='柜台到件扫描' WHERE boname ='柜台到件' AND  bocode = 'd_topiecesscan'   AND productcode = 'DBMS' AND tenantid = 0;
UPDATE bo_bizobjectmeta SET moduleid = 17 WHERE moduleid = 9  AND  bocode = 'd_topiecesscan'   AND productcode = 'DBMS'  AND tenantid = 0;

UPDATE bo_bizobjectmeta SET moduleid = 17 WHERE moduleid = 9  AND  bocode = 'd_pda_signbill'   AND productcode = 'DBMS'  AND tenantid = 0;

/*回单管理*/
UPDATE bo_bizobjectmeta SET moduleid = 6 WHERE moduleid = 3 AND productcode = 'DBMS' AND boname LIKE '%回单%' AND tenantid = 0;

/*货款管理*/
UPDATE bo_bizobjectmeta SET moduleid = 18 WHERE moduleid = 10 AND productcode = 'DBMS' AND boname in('网点收款','网点返款','中心收款' ,'货款查询' ) AND tenantid =0 ;

/*异常监控*/
UPDATE bo_bizobjectmeta SET moduleid = 10 WHERE moduleid = 6 AND  productcode = 'DBMS' AND boname in('问题件登记','问题件处理','问题件查询' ) AND tenantid =0 ; 

/**服务管理-跟踪信息查询*/
UPDATE bo_bizobjectmeta SET moduleid = 9 WHERE moduleid = 1 AND bocode ='d_goodstrackquery' AND productcode ='DBMS'  AND  boname = '跟踪信息查询' AND tenantid =0;

/*监控管理*/
UPDATE bo_bizobjectmeta  SET  moduleid = 14 WHERE moduleid = 7 AND  productcode = 'DBMS'  AND boname LIKE '%监控'  AND tenantid =0 ; 

/*报表管理*/
UPDATE bo_bizobjectmeta SET moduleid = 16 WHERE moduleid = 8 AND  productcode = 'DBMS'  AND boname LIKE '%统计%'  AND tenantid =0;

INSERT INTO bo_bizobjectmeta (
tenantid , productcode , bocode , boname , moduleid , keyfield , codefield , namefield , parentfield, templates ,
datasource , dbschema , dbtable ,  dbidentifycolumn , contextrule , querycontextrule, autoincfield , dbpk , recordclass , fixedindexfields ,
 indexfields , filter , readonly , remark , versionfield, istenantobject
)
VALUES
(
 0 , 'DBMS' , 'd_accountsheetstatistics' ,'账单统计' ,16 , 'orderNo', null , null , null, null,
'dbms' , 'cl_dms',null , null , null , null , null , null , null , null ,
null , null , 0 , null , null , 1
);

/*警示:这里是否要修改？认为tenantid 为0 没有对应的 159的 owner ,所以更改。*/
UPDATE auth_permission SET owner = 0 WHERE permissionid = 65323 AND owner=169  AND tenantid = 0  ;
UPDATE auth_permission SET owner = 0 WHERE permissionid = 65324 AND owner=169  AND tenantid = 0  ;


INSERT INTO  auth_permission 
(tenantid , ownertype , owner , productcode , bocode , actioncode , state)
VALUES
(58 , 1 , 169 , 'DBMS' ,'d_accountsheetstatistics' ,'query' , 1),
(58 , 1 , 169 , 'DBMS' , 'd_accountsheetstatistics' , 'edit' , 1);


/*财务管理*/
/*客户运费结算
客户货款结算
与网点结算
网点财务对账*/
UPDATE  bo_bizobjectmeta 
SET moduleid = 8
WHERE productcode = 'DBMS' AND moduleid = 4 AND tenantid = 0 
AND bocode in('d_customerfreight' ,'d_fin_accountsheet' ,'d_fin_accountsheetfind' ,'d_goodspayment');

/*删除pda管理*/
DELETE FROM auth_permission WHERE bocode = 'd_monitororder' AND tenantid = 0 AND productcode = 'DBMS' AND actioncode in ('edit' , 'query');
DELETE FROM bo_bizaction WHERE actionname ='监控管理编辑' AND productcode = 'DBMS' AND bocode ='d_monitororder' AND actioncode ='edit' and tenantid = 0;
DELETE FROM bo_bizaction WHERE actionname ='监控管理查询' AND productcode = 'DBMS' AND bocode ='d_monitororder' AND actioncode ='query' and tenantid = 0;
DELETE FROM bo_bizmodule WHERE productcode = 'DBMS' AND moduleid = 7 AND modulename = 'PDA管理' AND parentmoduleid = 0   AND tenantid = 0 ;


/*删除财务管理-结算预付款费用类型*/
DELETE FROM auth_permission WHERE permissionid ='72232' AND  bocode = 'ap_js_advancefeetype' AND productcode = 'DBMS' AND tenantid = 0;
DELETE FROM auth_permission WHERE permissionid ='72263' AND  bocode = 'ap_js_advancefeetype' AND productcode = 'DBMS' AND tenantid = 0;
DELETE FROM bo_bizaction WHERE productcode ='DBMS' AND bocode = 'ap_js_advancefeetype'  AND actioncode ='query'  AND actionname = '结算预付款费用类型查询' AND  tenantid =0  ; 
DELETE FROM bo_bizaction WHERE productcode ='DBMS' AND bocode = 'ap_js_advancefeetype'  AND actioncode ='edit'  AND actionname = '结算预付款费用类型编辑' AND  tenantid =0  ; 
DELETE FROM bo_bizobjectmeta WHERE bocode = 'ap_js_advancefeetype'  AND productcode = 'DBMS'  AND boname ='结算预付款费用类型' AND moduleid = 8 AND tenantid =0;
/*补*/
/*基础资料：客户费用报价 - 客户运费报价 **/
UPDATE bo_bizobjectmeta SET boname ='客户运费报价' WHERE boname ='客户费用报价' AND productcode ='DBMS' AND bocode = 'd_fin_quoteprice' AND tenantid in(0,58);

/*财务管理：货款预付款费用类型-结算预付款费用设置*/
UPDATE bo_bizobjectmeta SET boname ='结算预付款费用设置' WHERE boname ='货款预付款费用类型' AND productcode ='DBMS' AND bocode = 'ap_fin_advancefeetype' AND tenantid in(0,58);

/**基础资料 订单导入设置*/
INSERT INTO bo_bizaction (tenantid , productcode , bocode , actioncode , actionname ) VALUES (0 , 'DBMS' , 'd_orderimport','import', '订单导入设置' ),(58 , 'DBMS' , 'd_orderimport','import', '订单导入设置' );

/**警示：删除基础资料-收货方式*/

DELETE FROM auth_permission WHERE permissionid IN (48501 , 48502) AND productcode = 'DBMS' AND bocode = 'd_pub_pickupmethod' AND actioncode IN ('query' , 'edit') AND  tenantid = 0;

/*如果是owner = 169 改成 tenantid = 58 会是N多条*/
DELETE FROM auth_permission WHERE permissionid IN (54130 , 54131) AND productcode = 'DBMS' AND bocode = 'd_pub_pickupmethod' AND actioncode IN ('query' , 'edit') AND  owner = 169;

DELETE FROM bo_bizaction WHERE tenantid = 0 AND productcode ='DBMS' AND bocode = 'd_pub_pickupmethod' and actionname  IN ('收货方式编辑' ,'收货方式查询') AND actioncode IN ('edit' ,'query');

DELETE FROM bo_bizobjectmeta WHERE productcode = 'DBMS' AND bocode ='d_pub_pickupmethod'  AND boname='收货方式（中心）' AND moduleid = 2 AND tenantid = 0;

DELETE FROM bo_bizobjectmeta WHERE productcode = 'DBMS' AND bocode ='d_pub_pickupmethod'  AND boname='收货方式（中心）' AND moduleid = 2 AND tenantid = 58;

/*增加手续费*/
INSERT INTO auth_permission
(tenantid , ownertype , owner , productcode , bocode , actioncode , state)
VALUES
(58, 1, 169 , 'DBMS' , 'd_pub_servicefee' , 'edit', 1),
(58, 1, 169 , 'DBMS' , 'd_pub_servicefee' , 'query', 1);
