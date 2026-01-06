USE `cl_paas`;


-- 创建租户产品表
CREATE TABLE `cl_paas`.`sys_tenantproduct` ( 
`tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID', 
`productcode` varchar(30) NOT NULL COMMENT 'productCode#产品代码', 
`startdate` datetime DEFAULT NULL COMMENT 'startDate#开通服务时间', 
`enddate` datetime DEFAULT NULL COMMENT 'endDate#结束服务时间', 
`state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态#1-开通；0-停用', 
PRIMARY KEY (`tenantid`,`productcode`) 
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='租户产品表' 


