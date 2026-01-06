
-- V 1.4.2.2----------------------------------------------------------------------------------------------
use `cl_tms`;


-- 更新货款
ALTER TABLE `cl_tms`.`fin_goodspaymentcollect` 
ALTER `collectstate` DROP DEFAULT; 
ALTER TABLE `fin_goodspaymentcollect` 
CHANGE COLUMN `collectstate` `collectstate` TINYINT(4) NOT NULL COMMENT 'collectState#货款状态#可选值：0-未收；1-派件已收；2-应返' AFTER `collectdifference`; 

ALTER TABLE `cl_tms`.`fin_goodspaymentcollect`
	ALTER `collectamount` DROP DEFAULT,
	ALTER `collectdate` DROP DEFAULT,
	ALTER `paymethod` DROP DEFAULT,
	ALTER `updatetime` DROP DEFAULT,
	ALTER `updateuser` DROP DEFAULT;
	
ALTER TABLE `cl_tms`.`fin_goodspaymentcollect`
	CHANGE COLUMN `collectamount` `collectamount` DECIMAL(10,2) NULL COMMENT 'collectAmount#实收货款' AFTER `waybillno`,
	CHANGE COLUMN `collectdate` `collectdate` DATETIME NULL COMMENT 'collectDate#收款日期' AFTER `collectamount`,
	CHANGE COLUMN `paymethod` `paymethod` INT(11) NULL COMMENT 'payMethod#收款支付方式ID#现金与POS两种,详见基础资料' AFTER `senderconfirm`,
	CHANGE COLUMN `updatetime` `updatetime` DATETIME NULL COMMENT 'updateTime#更新时间#当前记录的更新（含新增）时间' AFTER `paymethod`,
	CHANGE COLUMN `updateuser` `updateuser` INT(11) NULL COMMENT 'updateUser#更新人#当前记录的更新（含新增）用户' AFTER `updatetime`;
	

	
-- bug2983 移除客户类型、车辆类型的财务中心字段【需要手工删除线上的数据】 
ALTER TABLE `cl_tms`.`pub_vehicletype` CHANGE COLUMN `branchcode` `branchcode` VARCHAR(30) NULL COMMENT 'branchCode#财务中心' ;



-- 对账单增加货物类型字段
ALTER TABLE cl_tms.`fin_accountsheet` ADD COLUMN `goodstypeid` INT(11) NULL DEFAULT NULL COMMENT 'goodsTypeId#货物类型' AFTER `transporttypeid`;



-- 修改PDA扫描表、签收表的
ALTER TABLE `cl_tms`.`pda_transitbill` 
CHANGE COLUMN `photograph` `photograph` VARCHAR(200) NULL DEFAULT NULL COMMENT 'photoGraph#拍照文件名' ;

ALTER TABLE `cl_tms`.`pda_signbill` 
CHANGE COLUMN `photograph` `photograph` VARCHAR(200) NULL DEFAULT NULL COMMENT 'photoGraph#拍照文件名' ;


-- 修改表中的注释，与PDA的一致
ALTER TABLE cl_tms.wb_backbillscan MODIFY COLUMN scantype VARCHAR(100) COMMENT 'scanType#扫描类型#可选值:10:回单到件扫描,11:回单发件扫描,12:回单返件扫描,13:回单收件扫描';



-- 扫描表的字段更改 
ALTER TABLE `cl_tms`.`pda_transitbill`
	ALTER `scantype` DROP DEFAULT;
ALTER TABLE `cl_tms`.`pda_transitbill`
	CHANGE COLUMN `customerid` `customercode` VARCHAR(30) NULL DEFAULT NULL COMMENT 'customerCode#1-提货客户，2-客户' AFTER `sitecode`,
	CHANGE COLUMN `scantype` `scantype` CHAR(2) NOT NULL COMMENT 'scanType#02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单到件，11回单发件，12回单返还，13回单收件' AFTER `status`;
	
	