DROP TABLE IF EXISTS `sys_vendorapp`;

CREATE TABLE `sys_vendorapp` (
  `appcode` varchar(50) NOT NULL COMMENT 'venderCode#App编码',
  `appname` varchar(100) NOT NULL COMMENT 'venderName#app名称',
  `appversion` varchar(45) DEFAULT NULL COMMENT 'appVersion#版本号',
  `apptype` varchar(45) DEFAULT '0' COMMENT 'appType#应用类型#可选值：0-浏览器APP，1-手机APP，2-平板APP',
  `authcode` varchar(100) NOT NULL COMMENT 'authCode#授权码#授权码由辰来颁发，只有有效的授权码才能接入我们的系统',
  `applink` varchar(100) DEFAULT NULL,
  `vendorname` varchar(100) NOT NULL COMMENT 'vendorName#供应商名称',
  `province` varchar(20) DEFAULT NULL COMMENT 'province#省份',
  `city` varchar(20) DEFAULT NULL COMMENT 'city#城市',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#供应商地址',
  `phone` varchar(50) DEFAULT NULL COMMENT 'phone#供应商电话',
  `startdate` datetime NOT NULL COMMENT 'startDate#开始服务日期',
  `enddate` datetime NOT NULL COMMENT 'endDate#服务结束时间',
  `status` int(1) NOT NULL DEFAULT '1' COMMENT 'status#状态',
  `remark` varchar(100) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`appcode`),
  UNIQUE KEY `vendername_UNIQUE` (`appname`),
  UNIQUE KEY `authcode_UNIQUE` (`authcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='第三方开发商应用';