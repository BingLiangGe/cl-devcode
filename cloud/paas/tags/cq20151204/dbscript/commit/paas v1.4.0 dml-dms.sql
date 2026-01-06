use `cl_paas`;

-- 现场环境，修改订单配置信息
UPDATE `cl_paas`.`bo_bizfieldmeta` SET  `lookupsource`='dsSenderCustomer'  WHERE `tenantid` in ('0','50','51') AND (`bocode`='d_odr_order') AND (`fieldcode`='senderCustomerId') AND (`fieldtype`='0');

-- 现场库 修改职位管理规则配置
UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `contextrule`='[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"positionCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"positionCode\",\"meta\":{\"disabled\":false}}]},{\"condition\": \"[branchCode]\",\"rules\": [{\"field\": \"deptId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${branchCode}\\\"\"}}]}]' WHERE `tenantid` in ('0','50','51') AND (`bocode`='pub_position');

-- 货物ID指向dataset数据集
update cl_paas.`bo_bizfieldmeta` set lookupsource='dsGoodsName' where tenantid='1022' and bocode='d_odr_order' and fieldcode='goodsId';
-- 修改货物名称onGetFilterField值
update cl_paas.`bo_bizfieldmeta` set editcontrol='{"type": "DBAutoComplete","lookupField": "goodsId","onGetFilterField":"doGetGoodsFilterField"}' 
where tenantid='1022' and bocode='d_odr_order' and fieldcode='goodsName';

-- 修改50,51租户的公告业务对象的产品代码
UPDATE   `cl_paas`.`auth_permission` b SET b.productcode = 'PAAS' WHERE b.tenantid in (50,51) AND b.`owner` = '129' AND b.bocode IN ('pub_bulletin_query' ,'pub_bulletin_update' , 'pub_bulletin_create');
