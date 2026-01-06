use cl_advancepay;


-- ############################################ 预付款表结构更改 #######################################################
ALTER TABLE cl_advancepay.`fin_advanceaccount`
	CHANGE COLUMN `accounttype` `accounttype` TINYINT(1) NOT NULL COMMENT 'accountType#账户类型#0：常用费用账户（结算预付款）；1：代收货款账户（货款预付款）' AFTER `accountname`,
	DROP COLUMN `advancepaytype`;

ALTER TABLE cl_advancepay.`fin_advancegeneralstage`
	ADD COLUMN `accounttype` TINYINT(1) NOT NULL COMMENT 'accountType#账户类型#0：常用费用账户（结算预付款）；1：代收货款账户（货款预付款）' AFTER `generalaction`,
	DROP COLUMN `advancepaytype`;

ALTER TABLE cl_advancepay.`fin_advancerecord`
	CHANGE COLUMN `accounttype` `accounttype` TINYINT(1) NOT NULL COMMENT 'accountType#账户类型#0：常用费用账户（结算预付款）；1：代收货款账户（货款预付款）' AFTER `branchcode`,
	DROP COLUMN `advancepaytype`;