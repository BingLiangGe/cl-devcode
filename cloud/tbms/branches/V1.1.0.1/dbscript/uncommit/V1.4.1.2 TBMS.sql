
-- V 1.4.2.0----------------------------------------------------------------------------------------------
USE `cl_tms`;


-- 运单导入设置表、原始的运单导入模板表这两张表改名-------------------------------------------------------------------------------------
ALTER TABLE cl_tms.wb_orderimportset RENAME pub_orderimportset;

ALTER TABLE cl_tms.wb_orderimportoriginal RENAME pub_orderimportoriginal;