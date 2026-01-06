use `cl_paas`;

-- 设置订单表发件客户字段
UPDATE cl_paas.bo_bizfieldmeta SET required='1' WHERE bocode='d_odr_order' AND fieldcode='senderCustomerId' AND productcode='DBMS';
-- 设置订单表商品名称字段
UPDATE cl_paas.`bo_bizfieldmeta` SET lookupsource='dsGoodsName' WHERE AND bocode='d_odr_order' AND fieldcode='goodsId' AND productcode='DBMS';
-- 设置订单表商品名称字段
UPDATE cl_paas.`bo_bizfieldmeta` SET editcontrol='{"type": "DBAutoComplete","lookupField": "goodsId","onGetFilterField":"doGetGoodsFilterField"}' WHERE bocode='d_odr_order' AND fieldcode='goodsName' AND productcode='DBMS';

-- 删除收货方式（中心）的bizobjectmeta
DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode = 'd_pub_pickupmethod' AND productcode = 'DBMS';

-- 删除收货方式（中心）的bo_bizfieldmeta 
DELETE FROM cl_paas.bo_bizfieldmeta WHERE bocode = 'd_pub_pickupmethod' AND productcode = 'DBMS';

-- 删除收货方式（中心）的action
DELETE FROM  `cl_paas`.`bo_bizaction`  WHERE  bocode = 'd_pub_pickupmethod' AND productcode = 'DBMS' ; 
-- 删除收货方式（中心）的权限
DELETE FROM  `cl_paas`.`auth_permission`  WHERE  bocode = 'd_pub_pickupmethod' AND productcode = 'DBMS' ;

-- 生产库 修改订单表寄件网点字段配置
UPDATE `cl_paas`.`bo_bizfieldmeta` SET `lookupparam`='{\"returnFieldMap\":{\"senderCustomer\":\"customerName\",\"senderTel\":\"tel\",\"senderAddress\":\"address\"}}' WHERE `tenantid` in ('0','50','51') AND (`bocode`='d_odr_order') AND (`fieldcode`='senderCustomerId') AND (`fieldtype`='0') AND productcode = 'DBMS';

-- DSA版本信息
insert into `cl_paas`.`sys_vendorapp` (`appcode`, `appname`, `appversion`, `applink`, `vendorname`) values ('DSA', 'DSA-release.apk', '18', 'http://dl.chenlaisoft.sz/group1/M00/02/15/wKgKR1YpyhyAKLtbAEJwq-xtv_0267.apk', 'vendor');

-- 更新日期
UPDATE `cl_paas`.`sys_vendorapp` SET `enddate` = (SELECT DATE_ADD(NOW(),INTERVAL 1 YEAR) FROM DUAL),`startdate` = (SELECT NOW() FROM DUAL) WHERE `appcode` = 'DSA';
