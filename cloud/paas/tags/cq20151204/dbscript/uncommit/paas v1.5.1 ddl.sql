use `cl_paas`;

--  去除菜单表的menuid的自增长
ALTER TABLE `cl_paas`.`ui_menu` 
CHANGE COLUMN `menuid` `menuid` INT(11) NOT NULL COMMENT 'menuId#菜单项ID' ;

-- pub_customerreceiver
CREATE TABLE `cl_paas`.`pub_customerreceiver` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `receiverid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'receiverId#收货客户ID#自增长',
  `receivercode` varchar(20) NOT NULL COMMENT 'receiverCode#收货客户编号',
  `receivername` varchar(25) NOT NULL COMMENT 'receiverName#收货客户名称',
  `shortname` varchar(10) DEFAULT NULL COMMENT 'shortName#收货客户简称',
  `customerid` int(11) NOT NULL COMMENT 'customerId#所属客户ID',
  `address` varchar(50) NOT NULL COMMENT 'address#收货地址',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `contactorphone` varchar(20) NOT NULL COMMENT 'contactorPhone#联系电话#多个号码间用半角逗号隔开，禁存其它符号',
  `province` varchar(45) DEFAULT NULL COMMENT 'province#省',
  `city` varchar(45) DEFAULT NULL COMMENT 'city#市',
  `district` varchar(45) DEFAULT NULL COMMENT 'district#区',
  PRIMARY KEY (`receiverid`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8 COMMENT='收货客户表';



