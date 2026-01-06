
-- V 1.4.2.2----------------------------------------------------------------------------------------------
use `cl_TTMS`;


-- 修改PDA扫描表、签收表的
ALTER TABLE `cl_TTMS`.`pda_transitbill` 
CHANGE COLUMN `photograph` `photograph` VARCHAR(200) NULL DEFAULT NULL COMMENT 'photoGraph#拍照文件名' ;

ALTER TABLE `cl_TTMS`.`pda_signbill` 
CHANGE COLUMN `photograph` `photograph` VARCHAR(200) NULL DEFAULT NULL COMMENT 'photoGraph#拍照文件名' ;



-- 扫描表的字段更改 
	ALTER TABLE `cl_TTMS`.`pda_transitbill`
	ALTER `scantype` DROP DEFAULT;
ALTER TABLE `cl_TTMS`.`pda_transitbill`
	CHANGE COLUMN `customerid` `customercode` VARCHAR(30) NULL DEFAULT NULL COMMENT 'customerCode#1-提货客户，2-客户' AFTER `sitecode`,
	CHANGE COLUMN `scantype` `scantype` CHAR(2) NOT NULL COMMENT 'scanType#02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单到件，11回单发件，12回单返还，13回单收件' AFTER `status`;
