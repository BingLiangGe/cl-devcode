ALTER TABLE `cl_paas`.`bo_bizfieldmeta` 
ADD COLUMN `shortcode` VARCHAR(10) NULL COMMENT 'shortCode#字段短名#该字段一般用于大数据量查询中，如果设置了字段短名，则前后端均采用短名，用于减少前后端数据传输量。如：\"waybillNo\"可使用短名\"a\"。' AFTER `fieldcode`;

