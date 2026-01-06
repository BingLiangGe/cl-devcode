INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('0', '01', '多件', '1');
INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('0', '02', '少件', '1');

INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('43', '01', '多件', '1');
INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('43', '02', '少件', '1');

INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('46', '01', '多件', '1');
INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('46', '02', '少件', '1');

INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('47', '01', '多件', '1');
INSERT INTO `cl_tms`.`pub_troubletype` (`tenantid`, `troubletypecode`, `troubletypename`, `sysdefined`) VALUES ('47', '02', '少件', '1');


/*
* 数据库分库脚本
*/
ALTER TABLE `cl_tms`.`bo_bizobjectmeta` 
ADD COLUMN `datasource` VARCHAR(30) NULL default 'tbms' COMMENT 'datasource#数据来源#数据来源是指连接数据库的jdbc datasource的ID名，一般为产品名' AFTER `templates`;


/*
* 更新生产环境权限分配页面没有显示TMBS节点的bug
*/
UPDATE bo_bizobjectmeta INNER JOIN bo_bizmodule ON bo_bizobjectmeta.moduleid=bo_bizmodule.moduleid
SET bo_bizobjectmeta.moduleid=bo_bizmodule.modulecode;
DELETE FROM bo_bizmodule WHERE tenantid > 0;


/*
* 更新网点维护页面大区、省、片区、市级联的bug
*/
UPDATE bo_bizobjectmeta SET contextrule='[{"condition": "[largeArea]","rules": [{"field": "province", "lookup": {"filter": "[parentAreaCode] == \\"${largeArea}\\""}}]},{"condition": "[province]","rules": [{"field": "area", "lookup": {"filter": "[parentAreaCode] == \\"${province}\\""}},{"field": "city", "lookup": {"filter": "[parentAreaCode] == \\"${province}\\""}}]},{"condition": "[city]","rules": [{"field": "district", "lookup": {"filter": "[parentAreaCode] == \\"${city}\\""}}]},{"status": ["update","other"],"rules":[{"field":"branchCode","meta":{"disabled":true}},{"field":"innerCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"branchCode","meta":{"disabled":false}},{"field":"innerCode","meta":{"disabled":false}}]}]' WHERE bocode = 'pub_branch';


/*
* 修改手续费界面查询条件只读的bug
*/
UPDATE bo_bizobjectmeta SET readonly = 0 WHERE bocode = 'pub_servicefee';


-- vincent 权限修改数据
		

		-- 一，现金支出：
		-- 1，接货现金支出确认
		DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE  `tenantid`=0 AND `bocode`='fin_fee_confirm';
		---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'fin_cashinoutconfirm_expenddelivery', '接货现金支出确认', 8, 'confirmid', 'fin_cashinoutconfirm', 'confirmid', 'confirmid');
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_cashinoutconfirm_expenddelivery', '接货现金支出确认', 8, 'confirmid', 'fin_cashinoutconfirm', 'confirmid', 'confirmid');

		---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_cashinoutconfirm_expenddelivery', `actionname`='接货现金支出确认' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='expenddelivery_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_cashinoutconfirm_expenddelivery', `actionname`='接货现金支出确认查询' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='expenddelivery_query';



		-- 2，配置现金支出确认
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_cashinoutconfirm_expendstowage', '配载现金支出确认', 8, 'confirmid', 'fin_cashinoutconfirm', 'confirmid', 'confirmid');

		---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_cashinoutconfirm_expendstowage', `actionname`='配载现金支出确认' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='expendstowage_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_cashinoutconfirm_expendstowage', `actionname`='配载现金支出确认查询' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='expendstowage_query';

		-- 3，送货现金支出确认
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_cashinoutconfirm_expendshipping', '送货现金支出确认', 8, 'confirmid', 'fin_cashinoutconfirm', 'confirmid', 'confirmid');INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (43, 'fin_cashinoutconfirm_expendshipping', '送货现金支出确认', 8, 'confirmid', 'fin_cashinoutconfirm', 'confirmid', 'confirmid');

		---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_cashinoutconfirm_expendshipping', `actionname`='送货现金支出确认' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='expendshipping_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_cashinoutconfirm_expendshipping', `actionname`='送货现金支出确认查询' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='expendshipping_query';

		-- 4，干线费确认
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_Routepayablestatisticsconfirm', '干线费确认', 8, 'confirmid', 'fin_routepayableconfirm', 'confirmid', 'confirmid');

		------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_Routepayablestatisticsconfirm' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='finroutepayableconfirm_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_Routepayablestatisticsconfirm' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='finroutepayableconfirm_export';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_Routepayablestatisticsconfirm' WHERE  `tenantid`=2 AND `bocode`='fin_fee_confirm' AND `actioncode`='finroutepayableconfirm_query';



		-- 二，代收货款：

		-- 1，派件货款登记
		DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE  `tenantid`=0 AND `bocode`='fin_goodspaymentcollect';

		----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentcollect_sendpiecesfee', '派件货款登记', 8, 'goodspaymentcollectId', 'fin_goodspaymentcollect', 'goodspaymentcollectId', 'goodspaymentcollectId');

		-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentcollect_sendpiecesfee' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='goodspaymentcollect_edit';

		-- 2，寄件货款确认
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentcollect_sendgoodspayfeeconfirm', '寄件货款确认', 8, 'goodspaymentcollectId', 'fin_goodspaymentcollect', 'goodspaymentcollectId', 'goodspaymentcollectId');

		----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentcollect_sendgoodspayfeeconfirm' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='sendgoodspayfeeconfirm_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentcollect_sendgoodspayfeeconfirm', `actionname`='寄件货款确认查找' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='sendgoodspayfeeconfirm_query';


		-- 3，货款修改
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentcollect_sendgoodspayfeemodify', '货款修改', 8, 'goodspaymentcollectId', 'fin_goodspaymentcollect', 'goodspaymentcollectId', 'goodspaymentcollectId');

		-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentcollect_sendgoodspayfeemodify' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='sendgoodspayfeemodify_query';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentcollect_sendgoodspayfeemodify' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='sendgoodspayfeemodify_edit';


		-- 4，付款
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentaccount_goodspaymentaccount', '付款', 8, 'accountid', 'fin_goodspaymentaccount', 'accountid', 'accountid');

		---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentaccount_goodspaymentaccount' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='goodspaymentaccount_query';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentaccount_goodspaymentaccount' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='goodspaymentaccount_edit';


		-- 5，收款
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentaccount_goodspaymentreceive', '收款', 8, 'accountid', 'fin_goodspaymentaccount', 'accountid', 'accountid');

		--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentaccount_goodspaymentreceive' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='goodspaymentreceive_query';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentaccount_goodspaymentreceive' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='goodspaymentreceive_edit';


		-- 6，货款监控
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentaccount_paymentmonitor', '货款监控', 8, 'accountid', 'fin_goodspaymentaccount', 'accountid', 'accountid');

		------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentaccount_paymentmonitor' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='paymentmonitor_query';

		-- 7，货款查询
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_goodspaymentaccount_paymentsearch', '货款查询', 8, 'accountid', 'fin_goodspaymentaccount', 'accountid', 'accountid');

		--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_goodspaymentaccount_paymentsearch' WHERE  `tenantid`=2 AND `bocode`='fin_goodspaymentcollect' AND `actioncode`='paymentsearch_query';


		-- 三，跟踪
		-- 1，跟踪信息查询
		DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE  `tenantid`=0 AND `bocode`='st_servicemanagement';

		------------------------------------------------------------------------------------------------------

		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'st_goodstracking_goodstrackquery', '跟踪信息查询', 9, 'goodstrackingid', 'st_goodstracking', 'goodstrackingid', 'goodstrackingid');

		----------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='st_goodstracking_goodstrackquery' WHERE  `tenantid`=2 AND `bocode`='st_servicemanagement' AND `actioncode`='goodstrackquery_query';

		-- 2，车辆位置录入
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'st_gpsbinding_vehicleposition', '车辆位置录入', 9, 'gpsbindingid', 'st_gpsbinding', 'gpsbindingid', 'gpsbindingid');

		-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='st_gpsbinding_vehicleposition' WHERE  `tenantid`=2 AND `bocode`='st_servicemanagement' AND `actioncode`='vehicleposition_save';

		-- 3，跟踪信息修改
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'st_goodstracking_goodstrackmodify', '跟踪信息修改', 9, 'goodstrackingid', 'st_goodstracking', 'goodstrackingid', 'goodstrackingid');

		------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='st_goodstracking_goodstrackmodify' WHERE  `tenantid`=2 AND `bocode`='st_servicemanagement' AND `actioncode`='goodstrackmodify_edit';

		-- 四，问题件
		-- 1，问题件查询
		DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE  `tenantid`=0 AND `bocode`='wb_troublepackage';

		-----------------------------------------------------------------------------------------------------
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'wb_troublepackage_query', '问题件查询', 10, 'troublepackageId', 'wb_troublepackage', 'troublepackageId', 'troublepackageId');

		--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='wb_troublepackage_query' WHERE  `tenantid`=2 AND `bocode`='wb_troublepackage' AND `actioncode`='troublepackagequery_query';

		-- 2，问题件登记
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'wb_troublepackage_add', '问题件登记', 10, 'troublepackageId', 'wb_troublepackage', 'troublepackageId', 'troublepackageId');

		-------------------------------------------------------------------------------------------------------------

		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='wb_troublepackage_add' WHERE  `tenantid`=2 AND `bocode`='wb_troublepackage' AND `actioncode`='troublepackageadd_add';

		-- 3，问题件处理
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'wb_troublepackage_dispose', '问题件处理', 10, 'troublepackageId', 'wb_troublepackage', 'troublepackageId', 'troublepackageId');

		---------------------------------------------------------------------------------------------------------------------------------------------


		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='wb_troublepackage_dispose' WHERE  `tenantid`=2 AND `bocode`='wb_troublepackage' AND `actioncode`='goodstrackmodify_edit';
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (2, 'wb_troublepackage_dispose', 'query', '问题件修改查询', '问题件修改');


-- jerry 权限修改数据
				
		UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户费用报价' WHERE `bocode`='fin_quoteprice';

		INSERT INTO `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES (2, 'fin_sendfee_quoteprice', '派件费用报价', 2, 'quoteId', NULL, NULL, NULL, NULL, NULL, 'fin_quoteprice', NULL, NULL, NULL, NULL, 'quoteid', NULL, NULL, 'createtime desc', NULL, NULL, NULL, NULL);
		INSERT INTO `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES (2, 'fin_transitfee_quoteprice', '中转费用报价', 2, 'quoteId', NULL, NULL, NULL, NULL, NULL, 'fin_quoteprice', NULL, NULL, NULL, NULL, 'quoteid', NULL, NULL, 'createtime desc', NULL, NULL, NULL, NULL);


		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_sendfee_quoteprice' WHERE `actioncode`='send_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_transitfee_quoteprice' WHERE `actioncode`='transit_edit';



		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_pettycashbook_query', '备用金查询', 8, 'bookid', 'fin_pettycashbook', 'bookid', 'bookid');


		UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='备用金登记' WHERE  `bocode`='fin_pettycashbook';

		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_pettycashbook_statistic', '备用金统计', 8, 'bookid', 'fin_pettycashbook', 'bookid', 'bookid');
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'fin_pettycashbook_edit', '网点费用登记', 8, 'bookid', 'fin_pettycashbook', 'bookid', 'bookid');



		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_pettycashbook_query' WHERE  `bocode`='fin_pettycashbook' AND `actioncode`='query';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_pettycashbook_statistic' WHERE `bocode`='fin_pettycashbook' AND `actioncode`='statistic';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_pettycashbook_edit' WHERE  `bocode`='fin_pettycashbook' AND `actioncode`='edit';


		DELETE FROM `auth_permission` WHERE bocode = 'fin_pettycashbook';
		
		

-- summer 权限修改数据

		-- 月结单
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`) VALUES (2, 'fin_monthlybill_create', '生成月结单', 8, 'monthlybillid', 'fin_monthlybill');
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`) VALUES (2, 'fin_monthlybill_update', '月结单修改', 8, 'monthlybillid', 'fin_monthlybill');
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`) VALUES (2, 'fin_monthlybill_cancle', '月结单核销', 8, 'monthlybillid', 'fin_monthlybill');
		
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_monthlybill_create' WHERE  `tenantid`=2 AND `bocode`='fin_monthlybill' AND `actioncode`='monthlybill_create_edit';
		
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_monthlybill_create' WHERE  `tenantid`=2 AND `bocode`='fin_monthlybill' AND `actioncode`='monthlybill_create_query';
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_monthlybill_update', 'monthlybill_update_edit', '月结单修改编辑');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_monthlybill_update', 'monthlybill_update_query', '月结单修改查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_monthlybill_cancle', 'monthlybill_cancle_edit', '月结单核销修改');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_monthlybill_cancle', 'monthlybill_cancle_query', '月结单核销查询');
		UPDATE `cl_tms`.`bo_bizaction` SET `actionname`='生成月结单查询' WHERE  `tenantid`=2 AND `bocode`='fin_monthlybill_create' AND `actioncode`='monthlybill_query';
		UPDATE `cl_tms`.`bo_bizaction` SET `actionname`='生成月结单保存' WHERE  `tenantid`=2 AND `bocode`='fin_monthlybill_create' AND `actioncode`='monthlybill_edit';
		
		-- 公告
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'pub_bulletin_query', '公告查询', 9, 'bulletinId', 'pub_bulletin', 'bulletinid', 'bulletinid');
		DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE  `tenantid`=2 AND `bocode`='pub_bulletin_update';
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'pub_bulletin_update', '公告维护', 9, 'bulletinId', 'pub_bulletin', 'bulletinid', 'bulletinid');
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `autoincfield`, `dbpk`) VALUES (2, 'pub_bulletin_create', '公告录入', 9, 'bulletinId', 'pub_bulletin', 'bulletinid', 'bulletinid');
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='pub_bulletin_create', `actioncode`='bulletin_create_submit', `actionname`='公告发布' WHERE  `tenantid`=2 AND `bocode`='pub_bulletin' AND `actioncode`='bulletin_query';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='pub_bulletin_update', `actioncode`='bulletin_update_submit', `actionname`='公告维护修改' WHERE  `tenantid`=2 AND `bocode`='pub_bulletin' AND `actioncode`='bulletin_submit';
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'pub_bulletin_update', 'bulletin_update_query', '公告维护查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'pub_bulletin_query', 'bulletin_query_query', '公告查询');
		
		-- 回付单
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`, `readonly`) VALUES (2, 'fin_backpaidlist_create', '生成回付单', 8, 'backpaidlistid', 'fin_backpaidlist', 'backpaidlistid', NULL);
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`, `readonly`) VALUES (2, 'fin_backpaidlist_update', '回付单修改', 8, 'backpaidlistid', 'fin_backpaidlist', 'backpaidlistid', NULL);
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`, `readonly`) VALUES (2, 'fin_backpaidlist_cancle', '回付单核销', 8, 'backpaidlistid', 'fin_backpaidlist', 'backpaidlistid', NULL);
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_backpaidlist_create', `actioncode`='backpaidlist_create_edit', `actionname`='生成回付单保存' WHERE  `tenantid`=2 AND `bocode`='fin_backpaidlist' AND `actioncode`='backpaidlist_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='fin_backpaidlist_create', `actioncode`='backpaidlist_create_query', `actionname`='生成回付单查询' WHERE  `tenantid`=2 AND `bocode`='fin_backpaidlist' AND `actioncode`='backpaidlist_query';
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_backpaidlist_update', 'backpaidlist_update_query', '回付单修改查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_backpaidlist_cancle', 'backpaidlist_cancle_query', '回付单核销查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_backpaidlist_cancle', 'backpaidlist_cancle_edit', '回付单核销');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'fin_backpaidlist_update', 'backpaidlist_update_edit', '回付单修改编辑');
		
		-- 短驳
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`) VALUES (2, 'sw_shortline', '短驳', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno');
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`) VALUES (2, 'sw_shortlinequery', '短驳查询', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'sw_shortline', 'shortline_query', '短驳查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'sw_shortlinequery', 'shortlinequery_query', '短驳查询查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'sw_shortlinequery', 'shortlinequery_edit', '短驳查询编辑');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'sw_shortline', 'shortline_edit', '短驳编辑');
		
		-- 转同行
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`, `readonly`) VALUES (2, 'sw_topeerorderadd', '转同行', 4, 'topeerorderno', 'sw_topeerorder', 'topeerorderno,tenantid', NULL);
		INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`, `readonly`) VALUES (2, 'sw_topeerorderquery', '转同行查询', 4, 'topeerorderno', 'sw_topeerorder', 'topeerorderno,tenantid', NULL);
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='sw_topeerorderadd' WHERE  `tenantid`=2 AND `bocode`='sw_topeerorder' AND `actioncode`='topeerorder_edit';
		UPDATE `cl_tms`.`bo_bizaction` SET `bocode`='sw_topeerorderadd' WHERE  `tenantid`=2 AND `bocode`='sw_topeerorder' AND `actioncode`='topeerorder_query';
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'sw_topeerorderquery', 'topeerorderquery_query', '转同行查询查询');
		INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES (2, 'sw_topeerorderquery', 'topeerorderquery_edit', '转同行查询编辑');
				

-- lmiky 修改权限数据的sql
		/*租户图标*/
		insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		values
		('0','sys_tenant_logo','租户图标管理','1','tenantId','tenantCode','tenantName',NULL,NULL,NULL,'sys_tenant',NULL,NULL,NULL,'tenantid','tenantid',NULL,NULL,NULL,NULL,'0',NULL,NULL),
		('2','sys_tenant_logo','租户图标管理','1','tenantId','tenantCode','tenantName',NULL,NULL,NULL,'sys_tenant',NULL,NULL,NULL,'tenantid','tenantid',NULL,NULL,NULL,NULL,'0',NULL,NULL);

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','sys_tenant_logo','upload','租户图标上传','租户图标管理'),
		('2','sys_tenant_logo','upload','租户图标上传','租户图标管理');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'sys_tenant' AND actioncode = 'upload';

		/*打印设置修改*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','pub_printtemplate_edit','打印设置修改','1','templateId','templateId','templateName',NULL,NULL,NULL,'pub_printtemplate',NULL,NULL,NULL,'templateid','templateid',NULL,NULL,NULL,NULL,NULL,NULL,NULL),
		('2','pub_printtemplate_edit','打印设置修改','1','templateId','templateId','templateName',NULL,NULL,NULL,'pub_printtemplate',NULL,NULL,NULL,'templateid','templateid',NULL,NULL,NULL,NULL,NULL,NULL,NULL);

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','pub_printtemplate_edit','edit','打印设置修改','打印设置修改'),
		('2','pub_printtemplate_edit','edit','打印设置修改','打印设置修改');

		/*用户密码修改*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','pub_user_editpwd','用户密码修改','1','userId','userCode','userName',NULL,NULL,NULL,'pub_user',NULL,'[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'userid','userid',NULL,NULL,NULL,NULL,'0',NULL,NULL),
		('2','pub_user_editpwd','用户密码修改','1','userId','userCode','userName',NULL,NULL,NULL,'pub_user',NULL,'[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'userid','userid',NULL,NULL,NULL,NULL,'0',NULL,NULL);

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','pub_user_editpwd','editpwd','用户密码修改','用户管理'),
		('2','pub_user_editpwd','editpwd','用户密码修改','用户管理');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'pub_user' AND actioncode = 'editpwd';

		/*重置用户密码*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','pub_user_resetpwd','重置用户密码','1','userId','userCode','userName',NULL,NULL,NULL,'pub_user',NULL,'[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'userid','userid',NULL,NULL,NULL,NULL,'0',NULL,NULL),
		('2','pub_user_resetpwd','重置用户密码','1','userId','userCode','userName',NULL,NULL,NULL,'pub_user',NULL,'[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'userid','userid',NULL,NULL,NULL,NULL,'0',NULL,NULL);

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','pub_user_resetpwd','resetpwd','重置用户密码','用户管理'),
		('2','pub_user_resetpwd','resetpwd','重置用户密码','用户管理');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'pub_user' AND actioncode = 'resetpwd';

		/*地址信息*/
		UPDATE cl_tms.bo_bizobjectmeta SET moduleid = 1 WHERE bocode = 'pub_companyarea';

		/*网点查询*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','pub_branch_query','网点查询','2','branchCode','branchCode','branchName','parentBranch',NULL,NULL,'pub_branch',NULL,'[{\"condition\": \"[province]\",\"rules\": [{\"field\": \"city\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${province}\\\"\"}}]},{\"condition\": \"[city]\",\"rules\": [{\"field\": \"district\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${city}\\\"\"}}]},{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"branchCode\",\"meta\":{\"disabled\":true}},{\"field\":\"innerCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"branchCode\",\"meta\":{\"disabled\":false}},{\"field\":\"innerCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'','tenantid,branchcode',NULL,NULL,'innercode asc',NULL,'0',NULL,NULL),
		('2','pub_branch_query','网点查询','2','branchCode','branchCode','branchName','parentBranch',NULL,NULL,'pub_branch',NULL,'[{\"condition\": \"[province]\",\"rules\": [{\"field\": \"city\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${province}\\\"\"}}]},{\"condition\": \"[city]\",\"rules\": [{\"field\": \"district\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${city}\\\"\"}}]},{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"branchCode\",\"meta\":{\"disabled\":true}},{\"field\":\"innerCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"branchCode\",\"meta\":{\"disabled\":false}},{\"field\":\"innerCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'','tenantid,branchcode',NULL,NULL,'innercode asc',NULL,'0',NULL,NULL);

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','pub_branch_query','branch_query','网点查询',NULL),
		('2','pub_branch_query','branch_query','网点查询',NULL);

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'pub_branch' AND actioncode = 'branch_query';

		/*运单录入*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','wb_waybill_add','运单录入','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version'),
		('2','wb_waybill_add','运单录入','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version');

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_add','waybillsave','运单保存','运单录入'),
		('2','wb_waybill_add','waybillsave','运单保存','运单录入');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'waybillsave';

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_add','waybillprint','运单打印','运单录入'),
		('2','wb_waybill_add','waybillprint','运单打印','运单录入');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'waybillprint';

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_add','childbillprint','子单打印','运单录入'),
		('2','wb_waybill_add','childbillprint','子单打印','运单录入');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'childbillprint';

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_add','customersave','客户保存','运单录入'),
		('2','wb_waybill_add','customersave','客户保存','运单录入');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'customersave';

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_add','navigateset','导航设置','运单录入'),
		('2','wb_waybill_add','navigateset','导航设置','运单录入');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'navigateset';


		/*运单打印*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','wb_waybill_print','运单打印','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version'),
		('2','wb_waybill_print','运单打印','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version');


		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_print','waybillprint','运单打印','运单打印'),
		('2','wb_waybill_print','waybillprint','运单打印','运单打印');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'waybillprint';


		/*子单打印*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','wb_waybill_childbill_print','子单打印','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version'),
		('2','wb_waybill_childbill_print','子单打印','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version');


		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_childbill_print','childbillprint','子单打印','子单打印'),
		('2','wb_waybill_childbill_print','childbillprint','子单打印','子单打印');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'childbillprint';

		/*运单导入*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','wb_waybill_import','运单导入','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version'),
		('2','wb_waybill_import','运单导入','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version');

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_import','waybillupload','运单上传保存','运单导入'),
		('2','wb_waybill_import','waybillupload','运单上传保存','运单导入');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'waybillupload';


		/*运单审核*/
		INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
		VALUES
		('0','wb_waybill_audit','运单审核','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version'),
		('2','wb_waybill_audit','运单审核','3','tenantId,waybillNo',NULL,NULL,NULL,NULL,NULL,'wb_waybill',NULL,'[{\"condition\": \"[senderProvince]\",\"rules\": [{\"field\": \"senderCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${senderProvince}\\\"\"}}]},{\"condition\": \"[receiverProvince]\",\"rules\": [{\"field\": \"receiverCity\", \"lookup\": {\"filter\": \"[parentAreaCode] == \\\"${receiverProvince}\\\"\"}}]},{\"condition\": \"![backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": true}},{\"field\": \"backBillRemark\", \"value\": \"无需回单\"}]},{\"condition\": \"[backBillNo]\", \"rules\":[{\"field\": \"backPaidAmount\", \"meta\": {\"disabled\": false}},{\"field\": \"backBillRemark\", \"value\": \"\"}]},{\"condition\": \"[senderBranch]\",\"rules\": [{\"field\": \"senderCustomerId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}},{\"field\": \"pickupUserId\", \"lookup\": {\"fixedFilter\": \"[branchCode] == \\\"${senderBranch}\\\"\"}}]}]',NULL,'','tenantid,waybillno',NULL,NULL,NULL,NULL,'0',NULL,'version');

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_audit','query','运单查询','运单审核'),
		('2','wb_waybill_audit','query','运单查询','运单审核');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'query';

		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill_audit','audit','运单审核','运单审核'),
		('2','wb_waybill_audit','audit','运单审核','运单审核');

		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'audit';
		-- 补上因为权限重复而被删除的数据
		INSERT INTO cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) 
		VALUES
		('0','wb_waybill','query','运单查询','运单查询'),
		('2','wb_waybill','query','运单查询','运单查询');
		-- 删掉无用的权限
		DELETE FROM cl_tms.bo_bizaction WHERE bocode = 'wb_waybill' AND actioncode = 'childbillquery';

-- terry 修改权限数据的sql
					
		INSERT INTO cl_tms.bo_bizobjectmeta (tenantid, bocode, boname, moduleid, keyfield, codefield, namefield, parentfield, templates, dbschema, dbtable, dbidentifycolumn, contextrule, querycontextrule, autoincfield, dbpk, recordclass, fixedindexfields, indexfields, filter, readonly, remark, versionfield) VALUES ('2', 'fin_cashinoutconfirm_monthlybill', '月结现金收入确认', '8', 'confirmId', NULL, NULL, NULL, NULL, NULL, 'fin_cashinoutconfirm', NULL, NULL, NULL, 'confirmid', 'confirmid', NULL, NULL, NULL, NULL, '0', NULL, NULL);
		UPDATE cl_tms.bo_bizaction set bocode = 'fin_cashinoutconfirm_monthlybill' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'monthlybillquery';
		UPDATE cl_tms.bo_bizaction set bocode = 'fin_cashinoutconfirm_monthlybill' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'monthlybillsave';
		UPDATE cl_tms.auth_permission set bocode = 'fin_cashinoutconfirm_monthlybill' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'monthlybillquery';
		UPDATE cl_tms.auth_permission set bocode = 'fin_cashinoutconfirm_monthlybill' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'monthlybillsave';


		INSERT INTO cl_tms.bo_bizobjectmeta (tenantid, bocode, boname, moduleid, keyfield, codefield, namefield, parentfield, templates, dbschema, dbtable, dbidentifycolumn, contextrule, querycontextrule, autoincfield, dbpk, recordclass, fixedindexfields, indexfields, filter, readonly, remark, versionfield) VALUES ('2', 'fin_cashinoutconfirm_sendpay', '寄件现金收入确认', '8', 'confirmId', NULL, NULL, NULL, NULL, NULL, 'fin_cashinoutconfirm', NULL, NULL, NULL, 'confirmid', 'confirmid', NULL, NULL, NULL, NULL, '0', NULL, NULL);
		UPDATE cl_tms.bo_bizaction set bocode = 'fin_cashinoutconfirm_sendpay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'sendpayquery';
		UPDATE cl_tms.bo_bizaction set bocode = 'fin_cashinoutconfirm_sendpay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'sendpaysave';
		UPDATE cl_tms.auth_permission set bocode = 'fin_cashinoutconfirm_sendpay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'sendpayquery';
		UPDATE cl_tms.auth_permission set bocode = 'fin_cashinoutconfirm_sendpay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'sendpaysave';


		INSERT INTO cl_tms.bo_bizobjectmeta (tenantid, bocode, boname, moduleid, keyfield, codefield, namefield, parentfield, templates, dbschema, dbtable, dbidentifycolumn, contextrule, querycontextrule, autoincfield, dbpk, recordclass, fixedindexfields, indexfields, filter, readonly, remark, versionfield) VALUES ('2', 'fin_cashinoutconfirm_toppay', '到付现金收入确认', '8', 'confirmId', NULL, NULL, NULL, NULL, NULL, 'fin_cashinoutconfirm', NULL, NULL, NULL, 'confirmid', 'confirmid', NULL, NULL, NULL, NULL, '0', NULL, NULL);
		UPDATE cl_tms.bo_bizaction set bocode = 'fin_cashinoutconfirm_toppay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'toppayquery';
		UPDATE cl_tms.bo_bizaction set bocode = 'fin_cashinoutconfirm_toppay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'toppaysave';
		UPDATE cl_tms.auth_permission set bocode = 'fin_cashinoutconfirm_toppay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'toppayquery';
		UPDATE cl_tms.auth_permission set bocode = 'fin_cashinoutconfirm_toppay' WHERE bocode = 'fin_cashinoutconfirm' AND actioncode = 'toppaysave';


		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'wb_pickupdispatch','query','接货查询','接货查询');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'wb_pickupdispatch','edit','接货派件','接货查询');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_collectorder','query','中心收款查询','中心收款管理');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_collectorder','edit','中心收款新增','中心收款管理');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm_sendpay','sendpayquery','寄件现金收入查询','寄件现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm_sendpay','sendpaysave','寄件现金收入编辑','寄件现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm_toppay','toppayquery','到付现金收入查询','到付现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm_toppay','toppaysave','到付现金收入编辑','到付现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm','backpaidquery','回付现金收入查询','回付现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm','backpaidsave','回付现金收入编辑','回付现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm_monthlybill','monthlybillquery','月结现金收入查询','月结现金收入确认');
		INSERT  INTO cl_tms.bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'fin_cashinoutconfirm_monthlybill','monthlybillsave','月结现金收入编辑','月结现金收入确认');

/*
 *	整合用户体系，添加外部用户定义 add by lmiky 2015/06/30 17:07
 */

/*修改用户表*/
ALTER TABLE cl_tms.pub_user ADD COLUMN `usertype` TINYINT(4) NOT NULL DEFAULT '0' COMMENT 'userType#用户类型#可选值：0-租户内部用户，1-租户客户用户',
 ADD COLUMN `customerid` INT(11) DEFAULT NULL COMMENT 'customerId#客户ID#userType=1时有效';
 
/* 拷贝“用户定义”业务对象 */
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values
('0','pub_user_customer','外部用户定义（网点）','1','userId','userCode','userName',NULL,NULL,NULL,'pub_user',NULL,'[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'userid','userid',NULL,NULL,NULL,NULL,'0',NULL,NULL),
('2','pub_user_customer','外部用户定义（网点）','1','userId','userCode','userName',NULL,NULL,NULL,'pub_user',NULL,'[{\"status\": [\"update\",\"other\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":true}}]},{\"status\": [\"insert\"],\"rules\":[{\"field\":\"userCode\",\"meta\":{\"disabled\":false}}]}]',NULL,'userid','userid',NULL,NULL,NULL,NULL,'0',NULL,NULL);

/* 拷贝“用户定义”已有的业务字段，剔除掉“员工名称”查询字段 */
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values
('0','pub_user_customer','branchCode','所属网点',NULL,'0','S','branchcode','30','0','3','10',NULL,'0','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}',NULL,NULL,NULL,'pub_branch',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'branchCode'),
('0','pub_user_customer','branchCode','所属网点',NULL,'1','S','branchcode','30','0','3','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}',NULL,NULL,'_blank','pub_branch',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'likecode','branchCode'),
('0','pub_user_customer','computerMarkup','计算机标识',NULL,'0','S','computermarkup','50','0','7','10',NULL,'0','0','0','1','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'computerMarkup'),
('0','pub_user_customer','computerMarkupEnabled','计算机启用标识',NULL,'0','N','computermarkupenabled','3','0','8','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsIsEnabled',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'computerMarkupEnabled'),
('0','pub_user_customer','isAdmin','是否管理员',NULL,'0','N','isadmin','3','0','4','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsIsAdmin',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'isAdmin'),
('0','pub_user_customer','isEnabled','是否启用',NULL,'0','N','isenabled','3','0','9','10',NULL,'0','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsIsEnabled',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'isEnabled'),
('0','pub_user_customer','isEnabled','是否启用',NULL,'1','N','isenabled','3','0','9','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,'_blank','dsIsEnabled',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'isEnabled'),
('0','pub_user_customer','password','用户密码',NULL,'0','S','password','100','0','5','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBPassword',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'password'),
('0','pub_user_customer','remark','备注',NULL,'0','S','remark','200','0','10','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'remark'),
('0','pub_user_customer','tel','电话号码',NULL,'0','S','tel','45','0','6','10',NULL,'0','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tel'),
('0','pub_user_customer','tenantId','租户ID',NULL,'0','N','tenantid','10','0','0','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('0','pub_user_customer','tenantId','租户ID',NULL,'1','N','tenantid','10','0','0','10',NULL,'0','0','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'tenantId'),
('0','pub_user_customer','userCode','用户编码',NULL,'0','S','usercode','30','0','1','10',NULL,'1','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('0','pub_user_customer','userCode','用户编码',NULL,'1','S','usercode','30','0','1','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userCode'),
('0','pub_user_customer','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('0','pub_user_customer','userName','用户名',NULL,'0','S','username','30','0','2','10',NULL,'1','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userName'),
('0','pub_user_customer','userName','用户名',NULL,'1','S','username','30','0','2','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName'),
('2','pub_user_customer','branchCode','所属网点',NULL,'0','S','branchcode','30','0','3','10',NULL,'0','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}',NULL,NULL,NULL,'pub_branch',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'branchCode'),
('2','pub_user_customer','branchCode','所属网点',NULL,'1','S','branchcode','30','0','3','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}',NULL,NULL,'_blank','pub_branch',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'likecode','branchCode'),
('2','pub_user_customer','computerMarkup','计算机标识',NULL,'0','S','computermarkup','50','0','7','10',NULL,'0','0','0','1','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'computerMarkup'),
('2','pub_user_customer','computerMarkupEnabled','计算机启用标识',NULL,'0','N','computermarkupenabled','3','0','8','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsIsEnabled',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'computerMarkupEnabled'),
('2','pub_user_customer','isAdmin','是否管理员',NULL,'0','N','isadmin','3','0','4','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsIsAdmin',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'isAdmin'),
('2','pub_user_customer','isEnabled','是否启用',NULL,'0','N','isenabled','3','0','9','10',NULL,'0','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsIsEnabled',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'isEnabled'),
('2','pub_user_customer','isEnabled','是否启用',NULL,'1','N','isenabled','3','0','9','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,'_blank','dsIsEnabled',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'isEnabled'),
('2','pub_user_customer','password','用户密码',NULL,'0','S','password','100','0','5','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBPassword',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'password'),
('2','pub_user_customer','remark','备注',NULL,'0','S','remark','200','0','10','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'remark'),
('2','pub_user_customer','tel','电话号码',NULL,'0','S','tel','45','0','6','10',NULL,'0','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tel'),
('2','pub_user_customer','tenantId','租户ID',NULL,'0','N','tenantid','10','0','0','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('2','pub_user_customer','tenantId','租户ID',NULL,'1','N','tenantid','10','0','0','10',NULL,'0','0','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'tenantId'),
('2','pub_user_customer','userCode','用户编码',NULL,'0','S','usercode','30','0','1','10',NULL,'1','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('2','pub_user_customer','userCode','用户编码',NULL,'1','S','usercode','30','0','1','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userCode'),
('2','pub_user_customer','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('2','pub_user_customer','userName','用户名',NULL,'0','S','username','30','0','2','10',NULL,'1','1','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userName'),
('2','pub_user_customer','userName','用户名',NULL,'1','S','username','30','0','2','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');

/* 插入新增的“用户类型”业务字段和查询字段 */
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values
('0','pub_user','userType','用户类型',NULL,'0','N','userType','3','0','9','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,0,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('0','pub_user_customer','userType','用户类型',NULL,'0','N','userType','3','0','9','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,1,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('2','pub_user','userType','用户类型',NULL,'0','N','userType','3','0','9','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,0,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('2','pub_user_customer','userType','用户类型',NULL,'0','N','userType','3','0','9','10',NULL,'0','1','0','0','0',NULL,NULL,NULL,1,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('0','pub_user','userType','用户类型',NULL,'1','N','userType','3','0','9','10',NULL,'0','0','0','0','0',NULL,NULL,NULL,0,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('0','pub_user_customer','userType','用户类型',NULL,'1','N','userType','3','0','9','10',NULL,'0','0','0','0','0',NULL,NULL,NULL,1,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('2','pub_user','userType','用户类型',NULL,'1','N','userType','3','0','9','10',NULL,'0','0','0','0','0',NULL,NULL,NULL,0,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType'),
('2','pub_user_customer','userType','用户类型',NULL,'1','N','userType','3','0','9','10',NULL,'0','0','0','0','0',NULL,NULL,NULL,1,'0',NULL,NULL,NULL,'DBSelect',NULL,NULL,NULL,'dsUserType',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userType');

/* 插入新增的“客户ID”业务字段和查询字段 */
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values
('0','pub_user_customer','customerId','客户名称',NULL,'0','N','customerid','10','0','3','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetConsumerFilterField\"}',NULL,NULL,NULL,'pub_customer',NULL,'{\"returnFieldMap\":{\"tel\":\"contactTel\",\"branchCode\":\"branchCode\"}}',NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'customerId'),
('0','pub_user_customer','customerId','客户名称',NULL,'1','N','customerid','10','0','3','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetConsumerFilterField\"}',NULL,NULL,'_blank','pub_customer',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'customerId'),
('2','pub_user_customer','customerId','客户名称',NULL,'0','N','customerid','10','0','3','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetConsumerFilterField\"}',NULL,NULL,NULL,'pub_customer',NULL,'{\"returnFieldMap\":{\"tel\":\"contactTel\",\"branchCode\":\"branchCode\"}}',NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'customerId'),
('2','pub_user_customer','customerId','客户名称',NULL,'1','N','customerid','10','0','3','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetConsumerFilterField\"}',NULL,NULL,'_blank','pub_customer',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'customerId');

/* 修正原有的“用户定义”查询条件中选择员工之后，员工下拉框不隐藏的BUG */
update bo_bizfieldmeta set lookupparam = null where bocode = 'pub_user' and fieldcode = 'staffId' and fieldtype = 1;

/* 插入菜单 */
insert into `ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('PAAS','外部用户定义','13',NULL,'../bizobject/masterplate.html?bocode=pub_user_customer',NULL,NULL,'','1');
update ui_menu set menucode = menuid where menuname = '外部用户定义';
/* 权限 */
INSERT  INTO bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (0,'pub_user_customer','query','外部用户查询','外部用户定义');
INSERT  INTO bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (0,'pub_user_customer','edit','外部用户修改','外部用户定义');
INSERT  INTO bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'pub_user_customer','query','外部用户查询','外部用户定义');
INSERT  INTO bo_bizaction(tenantid,bocode,actioncode,actionname,remark) VALUES (2,'pub_user_customer','edit','外部用户修改','外部用户定义');

/*
 *	手续费、客户类型、车辆类型、车辆信息维护、车辆供应商对象的“财务中心”查询条件改为非只读 add by lmiky 2015/07/01 14:15
 */
/*手续费*/
UPDATE bo_bizfieldmeta SET readonly = 0 WHERE bocode = 'pub_servicefee' AND fieldcode = 'branchCode' AND fieldtype = 1;
/*客户类型*/
UPDATE bo_bizfieldmeta SET readonly = 0 WHERE bocode = 'pub_customertype' AND fieldcode = 'branchCode' AND fieldtype = 1;
/*车辆类型*/
UPDATE bo_bizfieldmeta SET readonly = 0 WHERE bocode = 'pub_vehicletype' AND fieldcode = 'branchCode' AND fieldtype = 1;
/*车辆信息维护*/
UPDATE bo_bizfieldmeta SET readonly = 0 WHERE bocode = 'pub_vehicle' AND fieldcode = 'branchCode' AND fieldtype = 1;
/*车辆供应商*/
UPDATE bo_bizfieldmeta SET readonly = 0 WHERE bocode = 'pub_vehiclesupplier' AND fieldcode = 'branchCode' AND fieldtype = 1;



-- 增加字段控制菜单是否显示
ALTER TABLE `cl_tms`.`ui_menu` ADD COLUMN `visible` TINYINT(1) NOT NULL DEFAULT 1 COMMENT 'visible#是否显示#可选值：1-显示；0-不显示。 默认为0' AFTER `displayorder`;



-- 添加转同行业务字段   add by summer 
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','branchCode','操作网点',NULL,'0','S','branchcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','contactor','联系人',NULL,'0','S','contactor','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','createTime','创建时间',NULL,'0','D','createtime','19','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','creator','创建人',NULL,'0','N','creator','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','eta','到达时间',NULL,'0','D','eta','19','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','etd','发车时间',NULL,'0','D','etd','19','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','peerBranchCode','同行网点编号',NULL,'0','S','peerbranchcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','tel','联系电话',NULL,'0','S','tel','13','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','toPeerOrderNo','转同行单号',NULL,'0','S','topeerorderno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','totalfreight','运输费用',NULL,'0','N','totalFreight','11','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','vehicleNo','车牌号',NULL,'0','S','vehicleno','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','vehicleSupplier','车辆供应商',NULL,'0','S','vehiclesupplier','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into cl_tms.bo_bizfieldmeta(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','sw_topeerorder','vehicleSupplierId','车辆供应商ID',NULL,'0','N','vehiclesupplierid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


-- 修改权限数据相关数据 菜单表，动作表，业务对象表。 add by summer 2015年7月2日14:45:06

-- ui_menu
		
	DELETE FROM cl_tms.ui_menu ;
	
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('1','TBMS','1','系统管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('2','TBMS','2','基础资料',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('3','TBMS','3','运单管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('4','TBMS','4','运输管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('5','TBMS','5','到货管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('6','TBMS','6','回单管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('7','TBMS','7','PDA管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('8','TBMS','8','财务管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('9','TBMS','9','服务管理',NULL,NULL,'',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('10','TBMS','10','异常监控',NULL,NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('11','PAAS','11','系统管理A','1',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('12','PAAS','12','系统管理B','1',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('13','PAAS','13','系统管理C','1',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('14','TBMS','14','基础资料A','2',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('15','TBMS','15','基础资料B','2',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('16','TBMS','16','基础资料C','2',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('17','TBMS','17','基础资料D','2',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('18','TBMS','18','基础资料E','2',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('19','TBMS','19','运单管理A','3',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('20','TBMS','20','运输管理A','4',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('21','TBMS','21','运输管理B','4',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('22','TBMS','22','到货管理A','5',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('23','TBMS','23','到货管理B','5',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('24','TBMS','24','回单管理A','6',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('25','TBMS','25','回单管理B','6',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('26','TBMS','26','PDA管理A','7',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('27','TBMS','27','PDA管理B','7',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('28','TBMS','28','财务管理A','8',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('29','TBMS','29','财务管理B','8',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('30','TBMS','30','财务管理C','8',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('31','TBMS','31','财务管理D','8',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('32','TBMS','32','财务管理E','8',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('33','TBMS','33','服务管理A','9',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('34','TBMS','34','服务管理B','9',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('35','TBMS','35','异常监控A','10',NULL,'',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('36','PAAS','36','缓存配置管理','11',NULL,'../bizobject/cacheconfig.html',NULL,'bo_cacheconfig',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('37','PAAS','37','菜单管理','11',NULL,'../ui/menu.html',NULL,'ui_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('38','PAAS','38','业务对象定制','11',NULL,'../bizobject/bizobjectmeta.html',NULL,'bo_bizobjectmeta',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('40','PAAS','40','租户管理','12',NULL,'../tenant/tenant.html',NULL,'sys_tenant',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('41','PAAS','41','租户图标管理','12',NULL,'../tenant/tenantlogo.html',NULL,'sys_tenant_logo',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('42','PAAS','42','单号规则','12',NULL,'../sequencerule/sequencerule.html',NULL,'bo_sequencerule',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('43','PAAS','43','打印设置','12',NULL,'../printvoucher/printvoucher.html',NULL,'pub_printtemplate',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('44','PAAS','44','打印设置修改','12',NULL,'../printvoucher/editprintvoucher.html',NULL,'pub_printtemplate_edit',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('45','PAAS','45','地址信息维护','12',NULL,'../bizobject/companyarea.html',NULL,'pub_companyarea',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('46','PAAS','46','角色管理','13',NULL,'../permission/role.html',NULL,'auth_role',NULL,'2');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('47','PAAS','47','用户授权','13',NULL,'../permission/userauth.html',NULL,'auth_permission',NULL,'3');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('48','PAAS','48','用户密码修改','13',NULL,'../user/userpwd.html',NULL,'pub_user_editpwd',NULL,'4');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('49','PAAS','49','重置用户密码','13',NULL,'../user/resetpwd.html',NULL,'pub_user_resetpwd',NULL,'5');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('50','TBMS','50','网点维护','14',NULL,'../bizobject/branch.html?bocode=pub_branch',NULL,'pub_branch',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('51','TBMS','51','网点查询','14',NULL,'../bizobject/branchquery.html',NULL,'pub_branch_query',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('52','TBMS','52','目的地维护','14',NULL,'../bizobject/destination.html',NULL,'pub_destination',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('53','TBMS','53','员工','14',NULL,'../bizobject/masterplate.html?bocode=pub_staff',NULL,'pub_staff',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('54','TBMS','54','客户','14',NULL,'../bizobject/masterplate.html?bocode=pub_customer',NULL,'pub_customer',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('55','TBMS','55','车辆供应商','14',NULL,'../bizobject/masterplate.html?bocode=pub_vehiclesupplier',NULL,'pub_vehiclesupplier',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('56','TBMS','56','GPS绑定','14',NULL,'/tbms/view/gps/binding.html',NULL,'st_gpsbinding',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('57','TBMS','57','导入设置','14',NULL,'/tbms/view/waybill/template-import.html',NULL,'wb_orderimportset',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('58','TBMS','58','支付方式','15',NULL,'../bizobject/masterplate.html?bocode=pub_paymethod',NULL,'pub_paymethod',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('59','TBMS','59','结算类型','15',NULL,'../bizobject/masterplate.html?bocode=pub_settlementtype',NULL,'pub_settlementtype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('60','TBMS','60','计费方式','15',NULL,'../bizobject/masterplate.html?bocode=pub_weighingmethod',NULL,'pub_weighingmethod',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('61','TBMS','61','币种','15',NULL,'../bizobject/masterplate.html?bocode=pub_currency',NULL,'pub_currency',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('62','TBMS','62','费用类型','15',NULL,'../bizobject/masterplate.html?bocode=pub_fee',NULL,'pub_fee',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('63','TBMS','63','手续费','15',NULL,'../bizobject/masterplate.html?bocode=pub_servicefee',NULL,'pub_servicefee',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('64','TBMS','64','职位管理','16',NULL,'../bizobject/masterplate.html?bocode=pub_position',NULL,'pub_position',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('65','TBMS','65','员工类型','16',NULL,'../bizobject/masterplate.html?bocode=pub_stafftype',NULL,'pub_stafftype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('66','TBMS','66','部门信息','16',NULL,'../bizobject/department.html',NULL,'pub_department',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('67','TBMS','67','客户类型','16',NULL,'../bizobject/masterplate.html?bocode=pub_customertype',NULL,'pub_customertype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('68','TBMS','68','货物类型','16',NULL,'../bizobject/masterplate.html?bocode=pub_goodstype',NULL,'pub_goodstype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('69','TBMS','69','问题件类型','16',NULL,'../bizobject/masterplate.html?bocode=pub_troubletype',NULL,'pub_troubletype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('70','TBMS','70','车辆类型','16',NULL,'../bizobject/masterplate.html?bocode=pub_vehicletype',NULL,'pub_vehicletype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('71','TBMS','71','货物','17',NULL,'../bizobject/masterplate.html?bocode=pub_goods',NULL,'pub_goods',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('72','TBMS','72','包装','17',NULL,'../bizobject/masterplate.html?bocode=pub_packagetype',NULL,'pub_packagetype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('73','TBMS','73','收货方式','17',NULL,'../bizobject/masterplate.html?bocode=pub_pickupmethod',NULL,'pub_pickupmethod',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('74','TBMS','74','送货方式','17',NULL,'../bizobject/masterplate.html?bocode=pub_shippingmethod',NULL,'pub_shippingmethod',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('75','TBMS','75','运输类型','17',NULL,'../bizobject/masterplate.html?bocode=pub_transporttype',NULL,'pub_transporttype',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('76','TBMS','76','车辆信息','17',NULL,'../bizobject/masterplate.html?bocode=pub_vehicle',NULL,'pub_vehicle',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('77','TBMS','77','客户组维护','18',NULL,'/tbms/view/quote/customergroupmaintain.html',NULL,'pub_customergroup',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('78','TBMS','78','寄件区域维护','18',NULL,'/tbms/view/quote/sendregion.html',NULL,'sendregion_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('79','TBMS','79','目的区域维护','18',NULL,'/tbms/view/quote/targetregion.html',NULL,'targetregion_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('80','TBMS','80','客户运费报价','18',NULL,'/tbms/view/quote/quoteprice.html',NULL,'fin_quoteprice',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('81','TBMS','81','中转费报价','18',NULL,'/tbms/view/quote/quotepricetransitfee.html',NULL,'fin_transitfee_quoteprice',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('82','TBMS','82','派件费报价','18',NULL,'/tbms/view/quote/quotepricesendfee.html',NULL,'fin_sendfee_quoteprice',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('83','TBMS','83','报价试算','18',NULL,'/tbms/view/quote/trycalculation.html',NULL,'trycalculation_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('84','TBMS','84','报价查询','18',NULL,'/tbms/view/quote/quotepricequery.html',NULL,'quotepricequery_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('85','TBMS','85','运单录入','19',NULL,'/tbms/view/waybill/waybilladd.html?waybill=wb_waybill&waybillgoods=wb_waybillgoods&fee=pub_fee&waybillfee=wb_waybillfee',NULL,'wb_waybill_add',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('86','TBMS','86','运单查询','19',NULL,'/tbms/view/waybill/waybill.html?waybill=wb_waybill&waybillgoods=wb_waybillgoods&fee=pub_fee&waybillfee=wb_waybillfee',NULL,'wb_waybill',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('87','TBMS','87','运单打印','19',NULL,'/tbms/view/waybill/waybill-print.html',NULL,'wb_waybill_print',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('88','TBMS','88','子单打印','19',NULL,'/tbms/view/waybill/waybillchildbills.html',NULL,'wb_waybill_childbill_print',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('89','TBMS','89','运单导入','19',NULL,'/tbms/view/waybill/waybill-import.html',NULL,'wb_waybill_import',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('90','TBMS','90','运单审核','19',NULL,'/tbms/view/waybill/waybillaudit.html',NULL,'wb_waybill_audit',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('91','TBMS','91','库存查询','19',NULL,'/tbms/view/stock/query.html',NULL,'st_stock',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('92','TBMS','92','短驳','20',NULL,'/tbms/view/stowage/shortline.html',NULL,'sw_shortline',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('93','TBMS','93','预配载','20',NULL,'/tbms/view/stowage/prestowage.html',NULL,'prestowage_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('94','TBMS','94','预配载确认','20',NULL,'/tbms/view/stowage/affirmstowage.html',NULL,'affirmstowage_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('95','TBMS','95','接货派车','20',NULL,'/tbms/view/waybill/pickupdispatchadd.html',NULL,'wb_pickupdispatch_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('96','TBMS','96','事后配载','20',NULL,'/tbms/view/stowage/stowage.html',NULL,'stowage_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('97','TBMS','97','转同行','20',NULL,'/tbms/view/topeerorder/topeerorder.html',NULL,'sw_topeerorderadd',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('98','TBMS','98','短驳查询','21',NULL,'/tbms/view/stowage/shortlinedit.html',NULL,'sw_shortlinequery',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('99','TBMS','99','配载查询','21',NULL,'/tbms/view/stowage/stowagedit.html',NULL,'stowagedit_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('100','TBMS','100','转同行查询','21',NULL,'/tbms/view/topeerorder/topeerorderquery.html',NULL,'sw_topeerorderquery',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('101','TBMS','101','接货查询','21',NULL,'/tbms/view/waybill/pickupdispatch.html',NULL,'wb_pickupdispatch_query',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('102','TBMS','102','车辆到达确认','22',NULL,'/tbms/view/vehiclearrive/vehiclearrive.html',NULL,'st_vehiclearrival',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('103','TBMS','103','到货确认','22',NULL,'/tbms/view/goodsarrive/goodsarrive.html',NULL,'st_goodsarrival',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('104','TBMS','104','到货预报','22',NULL,'/tbms/view/vehiclearrive/forecastarrival.html',NULL,'st_prevehiclearrival',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('105','TBMS','105','自提管理','23',NULL,'/tbms/view/sign/sign.html',NULL,'st_signfor',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('106','TBMS','106','送货登记','23',NULL,'/tbms/view/delivery/delivery.html',NULL,'st_delivery',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('107','TBMS','107','送货查询','23',NULL,'/tbms/view/delivery/delivery-query.html',NULL,'st_deliveryquery',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('108','TBMS','108','送货确认','23',NULL,'/tbms/view/delivery/delivery-verify.html',NULL,'st_deliveryverify',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('109','TBMS','109','回单查询','24',NULL,'/tbms/view/backbill/backbillquery.html',NULL,'backbillquery_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('110','TBMS','110','回单收件扫描','24',NULL,'/tbms/view/backbill/pickupscan.html',NULL,'tocustomerscan_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('111','TBMS','111','回单到件扫描','24',NULL,'/tbms/view/backbill/arrivalscan.html',NULL,'arrivalscan_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('112','TBMS','112','回单发件扫描','24',NULL,'/tbms/view/backbill/sendscan.html',NULL,'sendscan_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('113','TBMS','113','回单返件扫描','24',NULL,'/tbms/view/backbill/tocustomerscan.html',NULL,'tocustomerscan_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('114','TBMS','114','网点回单监控','25',NULL,'/tbms/view/backbill/monitorofbranch.html',NULL,'monitorofbranch_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('115','TBMS','115','中心回单监控','25',NULL,'/tbms/view/backbill/monitorofmidbranch.html',NULL,'monitorofmidbranch_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('116','TBMS','116','设备管理','26',NULL,'/ttms/view/device/device.html',NULL,NULL,'','0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('117','TBMS','117','领用管理','26',NULL,'/ttms/view/device/deviceget.html',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('118','TBMS','118','维修管理','26',NULL,'/ttms/view/device/devicefix.html',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('119','TBMS','119','状态查询','26',NULL,'/ttms/view/device/devicemonitor.html',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('120','TBMS','120','权限管理','27',NULL,'/ttms/view/pdaprivilege/pdaprivilege.html',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('121','TBMS','121','租户授权','27',NULL,'/ttms/view/pdaprivilege/pdatenantprivilege.html',NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('122','TBMS','122','角色管理','27',NULL,'../permission/role.html',NULL,'auth_role',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('123','TBMS','123','用户授权','27',NULL,'../permission/userauth.html',NULL,'auth_permission',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('124','TBMS','124','备用金登记','28',NULL,'/tbms/view/pettycashbook/pettycashbookadd.html',NULL,'fin_pettycashbook',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('125','TBMS','125','备用金查询','28',NULL,'/tbms/view/pettycashbook/pettycashbookquery.html',NULL,'fin_pettycashbook_query',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('126','TBMS','126','备用金统计','28',NULL,'/tbms/view/pettycashbook/pettycashbookstatistic.html',NULL,'fin_pettycashbook_statistic',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('127','TBMS','127','网点费用登记','28',NULL,'/tbms/view/cashinoutconfirm/cashadd.html',NULL,'fin_pettycashbook_edit',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('128','TBMS','128','生成月结单','29',NULL,'/tbms/view/monthlybillmanage/createmonthlybill.html',NULL,'fin_monthlybill_create',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('129','TBMS','129','月结单修改','29',NULL,'/tbms/view/monthlybillmanage/updatemonthlybill.html',NULL,'fin_monthlybill_update',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('130','TBMS','130','月结单核销','29',NULL,'/tbms/view/monthlybillmanage/verifycancelmonthlybill.html',NULL,'fin_monthlybill_cancle',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('131','TBMS','131','生成回付单','29',NULL,'/tbms/view/backpaid/backpaidlistadd.html',NULL,'fin_backpaidlist_create',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('132','TBMS','132','回付单修改','29',NULL,'/tbms/view/backpaid/backpaidmodify.html',NULL,'fin_backpaidlist_update',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('133','TBMS','133','回付单核销','29',NULL,'/tbms/view/backpaid/backpaidcancel.html',NULL,'fin_backpaidlist_cancle',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('134','TBMS','134','中心收款管理','30',NULL,'/tbms/view/financialcenter/proceedsmanage.html',NULL,'fin_collectorder',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('135','TBMS','135','寄件现金收入确认','30',NULL,'/tbms/view/cashinoutconfirm/sendepaycashconfirm.html',NULL,'fin_cashinoutconfirm_sendpay',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('136','TBMS','136','到付现金收入确认','30',NULL,'/tbms/view/cashinoutconfirm/topaycashconfirm.html',NULL,'fin_cashinoutconfirm_toppay',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('137','TBMS','137','回付现金收入','30',NULL,'/tbms/view/cashinoutconfirm/backpaidcash.html',NULL,'fin_cashinoutconfirm',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('138','TBMS','138','月结现金收入确认','30',NULL,'/tbms/view/cashinoutconfirm/monthlybill.html',NULL,'fin_cashinoutconfirm_monthlybill',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('139','TBMS','139','接货现金支付确认','31',NULL,'/tbms/view/cashinoutconfirm/expenddelivery.html',NULL,'fin_cashinoutconfirm_expenddelivery',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('140','TBMS','140','配载现金支出确认','31',NULL,'/tbms/view/cashinoutconfirm/expendstowage.html',NULL,'fin_cashinoutconfirm_expendstowage',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('141','TBMS','141','送货现金支出确认','31',NULL,'/tbms/view/cashinoutconfirm/expendshipping.html',NULL,'fin_cashinoutconfirm_expendshipping',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('142','TBMS','142','干线费确认','31',NULL,'/tbms/view/financialcenter/finroutepayableconfirm.html',NULL,'fin_Routepayablestatisticsconfirm',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('143','TBMS','143','网点营业收入统计','32',NULL,'/tbms/view/financialcenter/branchincomestatistics.html',NULL,'branchincomestatistics_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('144','TBMS','144','中心收款统计查询','32',NULL,'/tbms/view/financialcenter/proceedscount.html',NULL,'proceedscount_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('145','TBMS','145','干线费统计','32',NULL,'/tbms/view/financialcenter/finRoutepayablestatistics.html',NULL,'finRoutepayablestatistics_menu',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('146','TBMS','146','跟踪信息查询','33',NULL,'/tbms/view/goodstrack/goodstrackquery.html',NULL,'st_goodstracking_goodstrackquery',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('147','TBMS','147','车辆位置录入','33',NULL,'/tbms/view/gps/vehicleposition.html',NULL,'st_gpsbinding_vehicleposition',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('148','TBMS','148','跟踪信息修改','33',NULL,'/tbms/view/goodstrack/goodstrackmodify.html',NULL,'st_goodstracking_goodstrackmodify',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('149','TBMS','149','公告查询','34',NULL,'../bulletin/bulletinquery.html',NULL,'pub_bulletin_query',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('150','TBMS','150','公告维护','34',NULL,'../bulletin/bulletinupdate.html',NULL,'pub_bulletin_update',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('151','TBMS','151','公告录入','34',NULL,'../bulletin/bulletinadd.html',NULL,'pub_bulletin_create',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('152','TBMS','152','问题件查询','35',NULL,'/tbms/view/waybill/troublepackage.html',NULL,'wb_troublepackage_query',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('153','TBMS','153','问题件登记','35',NULL,'/tbms/view/waybill/troublepackageadd.html',NULL,'wb_troublepackage_add',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('154','TBMS','154','问题件处理','35',NULL,'/tbms/view/waybill/troublepackagedispose.html',NULL,'wb_troublepackage_dispose',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('155','PAAS','155','用户定义','13',NULL,'../bizobject/masterplate.html?bocode=pub_user',NULL,'pub_user',NULL,'1');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('156','TBMS','156','扫描记录查询','157',NULL,'/ttms/view/pdascan/pdascanquery.html',NULL,'pda_signbill',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('157','TBMS','157','服务管理C','10',NULL,NULL,NULL,NULL,NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('158','TBMS','158','派件收款登记','164',NULL,'/tbms/view/collectionfee/sendpiecesfee.html',NULL,'fin_goodspaymentcollect_sendpiecesfee',NULL,'1');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('159','TBMS','159','子单号起始配置','15',NULL,'../bizobject/template.html?bocode=pub_childbillstart',NULL,'pub_childbillstart',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('160','TBMS','160','寄件收款确认','164',NULL,'/tbms/view/collectionfee/sendgoodspayfeeconfirm.html',NULL,'fin_goodspaymentcollect_sendgoodspayfeeconfirm',NULL,'2');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('161','TBMS','161','付款','164',NULL,'/tbms/view/collectionfee/goodspaymentaccount.html',NULL,'fin_goodspaymentaccount_goodspaymentaccount',NULL,'4');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('162','TBMS','162','货款修改','164',NULL,'/tbms/view/collectionfee/sendgoodspayfeemodify.html',NULL,'fin_goodspaymentcollect_sendgoodspayfeemodify',NULL,'3');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('163','TBMS','163','收款','164',NULL,'/tbms/view/collectionfee/goodspaymentreceive.html',NULL,'fin_goodspaymentaccount_goodspaymentreceive',NULL,'5');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('164','TBMS','164','代收货款','8',NULL,NULL,NULL,'',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('165','TBMS','164','货款监控','164',NULL,'/tbms/view/collectionfee/paymentmonitor.html',NULL,'fin_goodspaymentaccount_paymentmonitor',NULL,'6');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('166','PAAS','165','报表模板设计','12',NULL,'../printvoucher/printreport.html',NULL,'pub_reporttemplate',NULL,'1');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('167','PAAS','167','货款查询','164',NULL,'/tbms/view/collectionfee/paymentsearch.html',NULL,'fin_goodspaymentaccount_paymentsearch',NULL,'7');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('168','TBMS','168','异常数据监控','157',NULL,'/ttms/view/exceptionmonitor/exportscan.html',NULL,'pda_transitbill',NULL,'0');
	insert into cl_tms.ui_menu(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`) values('169','PAAS','169','外部用户定义','13',NULL,'../bizobject/masterplate.html?bocode=pub_user_customer',NULL,'pub_user_customer',NULL,'1');
	
	
	-- bo_bizobjectmeta表
	
	INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('2','wb_pickupdispatch_menu','接货派车','4','dispatchid',NULL,NULL,NULL,NULL,'tbms',NULL,'wb_pickupdispatch',NULL,NULL,NULL,NULL,'dispatchid',NULL,NULL,NULL,NULL,'0',NULL,NULL);
	INSERT INTO cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('2','wb_pickupdispatch_query','接货查询','4','dispatchid',NULL,NULL,NULL,NULL,'tbms',NULL,'wb_pickupdispatch',NULL,NULL,NULL,NULL,'dispatchid',NULL,NULL,NULL,NULL,'0',NULL,NULL);
	INSERT INTO cl_tms.`bo_bizobjectmeta`  (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('2','pda_signbill','扫描记录查询','10','signbillid',NULL,NULL,NULL,NULL,'ttms',NULL,'pda_signbill',NULL,'',NULL,'','pda_signbill',NULL,NULL,NULL,NULL,'0',NULL,NULL);
	INSERT INTO cl_tms.`bo_bizobjectmeta`  (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('2','pda_transitbill','异常数据监控','10','transitbillid',NULL,NULL,NULL,NULL,'ttms',NULL,'pda_transitbill',NULL,'',NULL,'','pda_transitbill',NULL,NULL,NULL,NULL,'0',NULL,NULL);

	
	UPDATE cl_tms.bo_bizobjectmeta SET moduleid = 1 WHERE bocode = 'pub_companyarea' AND tenantid = 2;
	UPDATE cl_tms.bo_bizobjectmeta SET boname = '计费方式（中心）' WHERE bocode = 'pub_weighingmethod' AND tenantid = 2;
	UPDATE cl_tms.bo_bizobjectmeta SET boname = '客户费用报价' WHERE bocode = 'fin_quoteprice' AND tenantid = 2;
	UPDATE cl_tms.bo_bizobjectmeta SET moduleid = 3,boname = '库存查询' WHERE bocode = 'st_stock' AND tenantid = 2;
	UPDATE cl_tms.bo_bizobjectmeta SET moduleid = 10,boname='问题件录入' WHERE bocode = 'wb_troublepackage' AND tenantid = 2;
	UPDATE cl_tms.bo_bizobjectmeta SET boname = '问题件登记' WHERE bocode = 'wb_troublepackage_add' AND tenantid = 2;
	UPDATE cl_tms.bo_bizobjectmeta SET boname = '派件收款登记' WHERE bocode = 'fin_goodspaymentcollect_sendpiecesfee' AND tenantid = 2;
	
	
	-- action 表

	-- 删除原有数据
	DELETE FROM cl_tms.bo_bizaction where tenantid = 2;

	-- 插入数据
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','affirmstowage_menu','stowage_confirm_edit','预配载确认编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','affirmstowage_menu','stowage_confirm_query','预配载确认查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','arrivalscan_menu','backbill_edit','回单到件扫描编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','auth_permission','edit','用户授权','用户授权');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','auth_role','edit','角色编辑','角色管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','backbillquery_menu','backbill_query','回单查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','bo_bizobjectmeta','edit','业务对象定制编辑','业务对象定制管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','bo_bizobjectmeta','query','业务对象定制查询','业务对象定制管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','bo_cacheconfig','edit','缓存配置编辑','缓存配置管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','bo_cacheconfig','query','缓存配置查询','缓存配置管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','bo_sequence','edit','单号规则编辑','单号规则管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','bo_sequence','query','单号规则查询','单号规则管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','branchincomestatistics_menu','branchincomestatistics_query','网点营业收入统计查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','customergroupmaintain_menu','customergroupmaintain_edit','客户组维护编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','customergroupmaintain_menu','customergroupmaintain_query','客户组维护查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','finRoutepayablestatistics_menu','routepayablestatistics_query','干线费统计查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_backpaidlist_cancle','backpaidlist_cancle_edit','回付单核销',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_backpaidlist_cancle','backpaidlist_cancle_query','回付单核销查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_backpaidlist_create','backpaidlist_create_edit','生成回付单保存',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_backpaidlist_create','backpaidlist_create_query','生成回付单查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_backpaidlist_update','backpaidlist_update_edit','回付单修改编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_backpaidlist_update','backpaidlist_update_query','回付单修改查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm','backpaidquery','回付现金收入查询','回付现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm','backpaidsave','回付现金收入编辑','回付现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_expenddelivery','expenddelivery_edit','接货现金支出确认编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_expenddelivery','expenddelivery_query','接货现金支出确认查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_expendshipping','expendshipping_edit','送货现金支出确认编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_expendshipping','expendshipping_query','送货现金支出确认查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_expendstowage','expendstowage_edit','配载现金支出确认编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_expendstowage','expendstowage_query','配载现金支出确认查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_monthlybill','monthlybillquery','月结现金收入查询','月结现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_monthlybill','monthlybillsave','月结现金收入编辑','月结现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_sendpay','sendpayquery','寄件现金收入查询','寄件现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_sendpay','sendpaysave','寄件现金收入编辑','寄件现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_toppay','toppayquery','到付现金收入查询','到付现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_cashinoutconfirm_toppay','toppaysave','到付现金收入编辑','到付现金收入确认');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_collectorder','edit','中心收款新增','中心收款管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_collectorder','query','中心收款查询','中心收款管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentaccount_goodspaymentaccount','goodspaymentaccount_edit','付款确认',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentaccount_goodspaymentaccount','goodspaymentaccount_query','付款查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentaccount_goodspaymentreceive','goodspaymentreceive_edit','收款确认',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentaccount_goodspaymentreceive','goodspaymentreceive_query','收款查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentaccount_paymentmonitor','paymentmonitor_query','货款监控查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentaccount_paymentsearch','paymentsearch_query','货款查询查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentcollect_sendgoodspayfeeconfirm','sendgoodspayfeeconfirm_edit','寄件货款确认',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentcollect_sendgoodspayfeeconfirm','sendgoodspayfeeconfirm_query','寄件货款确认查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentcollect_sendgoodspayfeemodify','sendgoodspayfeemodify_edit','货款修改保存',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentcollect_sendgoodspayfeemodify','sendgoodspayfeemodify_query','货款修改查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_goodspaymentcollect_sendpiecesfee','goodspaymentcollect_edit','派件货款登记',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_monthlybill_cancle','monthlybill_cancle_edit','月结单核销编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_monthlybill_cancle','monthlybill_cancle_query','月结单核销查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_monthlybill_create','monthlybill_create_edit','生成月结单保存',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_monthlybill_create','monthlybill_create_query','生成月结单查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_monthlybill_update','monthlybill_update_edit','月结单修改编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_monthlybill_update','monthlybill_update_query','月结单修改查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_pettycashbook','add','备用金登记',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_pettycashbook_edit','edit','网点费用编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_pettycashbook_query','query','备用金查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_pettycashbook_statistic','statistic','备用金统计',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_quoteprice','customer_edit','客户报价编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_Routepayablestatisticsconfirm','finroutepayableconfirm_edit','干线费确认编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_Routepayablestatisticsconfirm','finroutepayableconfirm_query','干线费确认查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_sendfee_quoteprice','send_edit','派件费报价编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','fin_transitfee_quoteprice','transit_edit','中转费报价编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','monitorofbranch_menu','backbill_query','网点回单监控查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','monitorofmidbranch_menu','backbill_query','中心回单监控查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pickupscan_menu','backbill_edit','回单收件扫描编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','prestowage_menu','prestowage_edit','预配载编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','prestowage_menu','prestowage_query','预配载查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','proceedscount_menu','proceedscount_query','中心收款统计查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_branch','edit','网点编辑','网点维护');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_branch','query','网点查询','网点维护');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_branch_query','branch_query','网点查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_bulletin_create','bulletin_create_submit','公告发布',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_bulletin_query','bulletin_query_query','公告查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_bulletin_update','bulletin_update_query','公告维护查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_bulletin_update','bulletin_update_submit','公告维护编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_childbillstart','edit','子单号起始规则编辑','子单号起始规则管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_childbillstart','query','子单号起始规则查询','子单号起始规则管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_companyarea','companyarea_edit','地址编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_companyarea','companyarea_query','地址查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_currency','edit','币种编辑','币种管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_currency','query','币种查询','币种管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_customer','edit','客户编辑','客户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_customer','query','客户查询','客户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_customertype','edit','客户类型编辑','客户类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_customertype','query','客户类型查询','客户类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_department','department_edit','部门编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_department','department_query','部门查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_destination','destination_edit','目的地编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_destination','destination_query','目的地查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_fee','edit','费用类型编辑','费用类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_fee','query','费用类型查询','费用类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_goods','edit','货物编辑','货物管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_goods','query','货物查询','货物管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_goodstype','edit','货物类型编辑','货物类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_goodstype','query','货物类型查询','货物类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_packagetype','edit','包装类型编辑','包装类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_packagetype','query','包装类型查询','包装类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_paymethod','edit','支付方式编辑','支付方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_paymethod','query','支付方式查询','支付方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_pickupmethod','edit','收货方式编辑','收货方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_pickupmethod','query','收货方式查询','收货方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_position','edit','职位编辑','职位管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_position','query','职位查询','职位管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_printtemplate','edit','打印设置编辑','打印设置管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_printtemplate_edit','edit','打印设置编辑','打印设置编辑');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_reporttemplate','edit','报表模板设计','报表模板设计');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_servicefee','edit','手续费编辑','手续费管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_servicefee','query','手续费查询','手续费管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_settlementtype','edit','结算类型编辑','结算类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_settlementtype','query','结算类型查询','结算类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_shippingmethod','edit','送货方式编辑','送货方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_shippingmethod','query','送货方式查询','送货方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_staff','edit','员工编辑','员工管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_staff','query','员工查询','员工管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_stafftype','edit','员工类型编辑','员工类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_stafftype','query','员工类型查询','员工类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_transporttype','edit','运输类型编辑','运输类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_transporttype','query','运输类型查询','运输类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_troubletype','edit','问题件类型编辑','问题件类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_troubletype','query','问题件类型查询','问题件类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user','auth','用户授权','用户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user','edit','用户编辑','用户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user','query','用户查询','用户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user_customer','edit','外部用户编辑','外部用户定义');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user_customer','query','外部用户查询','外部用户定义');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user_editpwd','editpwd','用户密码修改','用户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_user_resetpwd','resetpwd','重置用户密码','用户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_vehicle','edit','车辆编辑','车辆管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_vehicle','query','车辆查询','车辆管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_vehiclesupplier','edit','车辆供应商编辑','车辆供应商管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_vehiclesupplier','query','车辆供应商查询','车辆供应商管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_vehicletype','edit','车辆类型编辑','车辆类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_vehicletype','query','车辆类型查询','车辆类型管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_weighingmethod','edit','计费方式编辑','计费方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pub_weighingmethod','query','计费方式查询','计费方式管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','quotepricequery_menu','trycalc_query','报价查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sendregion_menu','sendregion_edit','寄件区域维护编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sendregion_menu','sendregion_query','寄件区域维护查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sendscan_menu','backbill_edit','回单发件扫描编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','stowagedit_menu','stowage_edit','配载编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','stowagedit_menu','stowage_query','配载查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','stowage_menu','after_stowage_edit','事后配载编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','stowage_menu','after_stowage_query','事后配载查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_delivery','query','库存查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_delivery','save','送货登记',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_deliveryquery','edit','送货信息编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_deliveryquery','query','送货查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_deliveryverify','query','送货信息查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_deliveryverify','save','送货确认保存',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_goodsarrival','edit','到货编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_goodsarrival','query','到货查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_goodstracking_goodstrackmodify','goodstrackmodify_edit','跟踪信息修改查询','跟踪信息修改查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_goodstracking_goodstrackquery','goodstrackquery_query','跟踪信息查询','跟踪信息查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_gpsbinding','edit','GPS绑定编辑','GPS绑定管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_gpsbinding','query','GPS绑定查询','GPS绑定管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_gpsbinding_vehicleposition','vehicleposition_save','车辆信息录入','车辆信息录入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_prevehiclearrival','query','到货预报查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_signfor','query','自提查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_signfor','save','自提签收保存',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_stock','receiver_query','到货库存查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_stock','sender_query','寄货库存查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','st_vehiclearrival','query','到车查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_shortline','shortline_edit','短驳编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_shortline','shortline_query','短驳查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_shortlinequery','shortlinequery_edit','短驳查询编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_shortlinequery','shortlinequery_query','短驳查询查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_topeerorderadd','topeerorder_edit','转同行编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_topeerorderadd','topeerorder_query','转同行查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_topeerorderquery','topeerorderquery_edit','转同行查询编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sw_topeerorderquery','topeerorderquery_query','转同行查询查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sys_tenant','edit','租户编辑','租户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sys_tenant','query','租户查询','租户管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','sys_tenant_logo','upload','租户图标上传','租户图标管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','targetregion_menu','targetregion_edit','目的区域维护编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','targetregion_menu','targetregion_query','目的区域维护查询',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','tocustomerscan_menu','backbill_edit','回单返件扫描编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','trycalculation_menu','trycalc_edit','报价试算编辑',NULL);
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','ui_menu','edit','菜单编辑','菜单管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','ui_menu','query','菜单查询','菜单管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_orderimportset','edit','导入设置编辑','导入设置管理');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_pickupdispatch','edit','接货派件','接货查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_pickupdispatch','query','接货查询','接货查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_troublepackage_add','troublepackageadd_add','问题件登记','问题件登记');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_troublepackage_dispose','query','问题件修改查询','问题件修改');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_troublepackage_query','troublepackagequery_query','问题件查询','问题件查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill','query','运单查询','运单查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_add','childbillprint','子单打印','运单录入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_add','customersave','客户保存','运单录入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_add','navigateset','导航设置','运单录入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_add','waybillprint','运单打印','运单录入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_add','waybillsave','运单保存','运单录入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_audit','audit','运单审核','运单审核');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_audit','query','运单查询','运单审核');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_childbill_print','childbillprint','子单打印','子单打印');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_import','waybillupload','运单上传保存','运单导入');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_waybill_print','waybillprint','运单打印','运单打印');

	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_pickupdispatch_menu','pickupdispatchedit','接货派车编辑','接货派车');
    INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','wb_pickupdispatch_query','pickupdispatchquery','接货派车查询','接货查询');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pda_signbill','signbill_query','扫描记录查询','');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pda_signbill','signbill_edit','扫描记录编辑','');
	INSERT INTO cl_tms.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('2','pda_transitbill','transitbill_edit','异常数据监控编辑','');

	
/*
 *	更新业务对象属性的默认值
 */
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_user' AND fieldcode = 'isEnabled';
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_user_customer' AND fieldcode = 'isEnabled';
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_branch' AND fieldcode = 'isEnabled';
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_staff' AND fieldcode = 'state';
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_position' AND fieldcode = 'state';

/*
 *	更新手续费名称字段的唯一性
 */
UPDATE bo_bizfieldmeta SET uniqued = 0 WHERE bocode = 'pub_servicefee' AND fieldcode = 'feeName';
