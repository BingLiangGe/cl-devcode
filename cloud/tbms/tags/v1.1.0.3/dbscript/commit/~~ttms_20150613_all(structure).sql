/*
SQLyog v10.2 
MySQL - 5.6.22-log : Database - cl_TTMS
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`cl_TTMS` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `cl_TTMS`;

/*Table structure for table `pda_device` */

DROP TABLE IF EXISTS `pda_device`;

CREATE TABLE `pda_device` (
  `deviceserialno` int(11) NOT NULL AUTO_INCREMENT,
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `deviceno` varchar(60) NOT NULL COMMENT 'SN设备编号',
  `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',
  `usercode` varchar(14) DEFAULT NULL COMMENT '用户编号',
  `model` varchar(60) DEFAULT NULL COMMENT '当前机型',
  `status` tinyint(4) DEFAULT NULL COMMENT 'pda状态： 0：登记 1：领用 2：维修 3：归还 4：作废',
  `snnumber` varchar(20) DEFAULT NULL COMMENT 'PDA串码',
  `receiveddate` timestamp NULL DEFAULT NULL COMMENT '实际归还日期',
  `purchesdate` timestamp NULL DEFAULT NULL COMMENT '购买日期',
  `assetsId` varchar(12) DEFAULT NULL COMMENT '资产型号',
  `returndate` timestamp NULL DEFAULT NULL COMMENT '归还日期',
  `fixeddate` timestamp NULL DEFAULT NULL COMMENT '送修时间',
  `actuallyfixdate` timestamp NULL DEFAULT NULL COMMENT '实际修好时间',
  `fixstatus` tinyint(4) DEFAULT NULL COMMENT '维修状态 0：已登记 1：维修中 2：已返厂 3：已修复 4：已返还 5：报废',
  `getdate` timestamp NULL DEFAULT NULL COMMENT '领用时间',
  `faultinfo` varchar(200) DEFAULT NULL COMMENT '故障信息',
  `isdevicemanage` tinyint(1) DEFAULT NULL COMMENT '用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录',
  PRIMARY KEY (`deviceserialno`),
  UNIQUE KEY `deviceseilno_UNIQUE` (`deviceserialno`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8;

/*Table structure for table `pda_deviceitem` */

DROP TABLE IF EXISTS `pda_deviceitem`;

CREATE TABLE `pda_deviceitem` (
  `deviceserialno` int(11) NOT NULL,
  `deviceno` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_message` */

DROP TABLE IF EXISTS `pda_message`;

CREATE TABLE `pda_message` (
  `messageid` int(11) NOT NULL,
  `targetcode` varchar(20) DEFAULT NULL COMMENT '目标用户code或者pda串码',
  `messagecontent` text,
  `isread` tinyint(1) DEFAULT NULL COMMENT '是否已读 0：未读 1：已读',
  `sendtime` timestamp NULL DEFAULT NULL,
  `messagetype` tinyint(1) DEFAULT NULL COMMENT '消息类型： 0：公告 1：重要通知',
  `sourcecode` varchar(20) DEFAULT NULL COMMENT '发送标用户code或者pda串码',
  `issuccess` tinyint(1) DEFAULT NULL COMMENT '0:失败 1：成功',
  `targetName` varchar(45) DEFAULT NULL COMMENT '目标用户名',
  `sourceName` varchar(45) DEFAULT NULL COMMENT '发送方用户名',
  PRIMARY KEY (`messageid`),
  UNIQUE KEY `messageid_UNIQUE` (`messageid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_privilege` */

DROP TABLE IF EXISTS `pda_privilege`;

CREATE TABLE `pda_privilege` (
  `privilegeid` int(11) NOT NULL AUTO_INCREMENT COMMENT '权限ID',
  `privilegename` varchar(45) NOT NULL COMMENT '权限名称',
  `privilegecode` varchar(2) NOT NULL COMMENT '权限编码',
  PRIMARY KEY (`privilegeid`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8 COMMENT='PDA权限列表';

/*Table structure for table `pda_role` */

DROP TABLE IF EXISTS `pda_role`;

CREATE TABLE `pda_role` (
  `roleid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `rolename` varchar(45) DEFAULT NULL COMMENT '角色名',
  `tenantid` int(11) NOT NULL,
  PRIMARY KEY (`roleid`),
  UNIQUE KEY `roleid_UNIQUE` (`roleid`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Table structure for table `pda_roleprivilege` */

DROP TABLE IF EXISTS `pda_roleprivilege`;

CREATE TABLE `pda_roleprivilege` (
  `roleprivilegeid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色权限主键',
  `roleid` int(11) DEFAULT NULL COMMENT '角色ID',
  `privilegeid` int(11) DEFAULT NULL COMMENT '权限ID',
  `accessable` tinyint(1) DEFAULT NULL COMMENT '是否有权限，1代表有权限，0代表无权限',
  PRIMARY KEY (`roleprivilegeid`),
  UNIQUE KEY `roleprivilegeid_UNIQUE` (`roleprivilegeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_signbill` */

DROP TABLE IF EXISTS `pda_signbill`;

CREATE TABLE `pda_signbill` (
  `signbillid` bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'signBillId#流水号',
  `staffcode` varchar(14) NOT NULL COMMENT 'staffCode#操作员编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点编号',
  `operatetime` varchar(14) NOT NULL COMMENT 'operateTime#操作时间 格式:YYYYMMDD(24)hhmiss',
  `orderno` varchar(30) NOT NULL COMMENT 'orderNo#单号',
  `signedpeople` varchar(30) NOT NULL COMMENT 'signedPeople#签收人',
  `realcollectamount` decimal(10,2) DEFAULT NULL COMMENT 'realCollectAmount#实收到付款',
  `realgoodspayment` decimal(10,2) DEFAULT NULL COMMENT 'realGoodsPayment#实收代收货款',
  `collectdifference` varchar(200) DEFAULT NULL COMMENT 'collectDifference#到付款差异说明',
  `paymentdifference` varchar(200) DEFAULT NULL COMMENT 'paymentDifference#代收款差异说明',
  `uploadtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'uploadTime#上传时间 格式：YYYYMMDD(24)hhmiss',
  `deviceno` varchar(20) NOT NULL COMMENT 'deviceNo#PDA编号',
  `status` tinyint(1) NOT NULL COMMENT 'status#上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `photograph` tinyint(4) DEFAULT NULL COMMENT 'photoGraph#是否拍照 1=已拍照，0=未拍照',
  `tenantid` int(11) DEFAULT NULL COMMENT 'tenantId#公司编号',
  `comments` varchar(100) DEFAULT NULL COMMENT 'comments#备注',
  `troubletypename` varchar(60) DEFAULT NULL COMMENT 'troubleTypeName#问题件类型名称',
  `operatetimeconvert` datetime DEFAULT NULL COMMENT 'operateTimeConvert#操作时间（时间格式）',
  PRIMARY KEY (`signbillid`)
) ENGINE=InnoDB AUTO_INCREMENT=473 DEFAULT CHARSET=utf8;

/*Table structure for table `pda_tenant_privilege` */

DROP TABLE IF EXISTS `pda_tenant_privilege`;

CREATE TABLE `pda_tenant_privilege` (
  `tenantPrivilegeId` int(11) NOT NULL AUTO_INCREMENT,
  `tenantId` int(11) NOT NULL,
  `privilegeId` int(2) NOT NULL,
  `accessable` tinyint(1) NOT NULL,
  PRIMARY KEY (`tenantPrivilegeId`),
  UNIQUE KEY `tenantPrivilegeId_UNIQUE` (`tenantPrivilegeId`)
) ENGINE=InnoDB AUTO_INCREMENT=86 DEFAULT CHARSET=utf8;

/*Table structure for table `pda_transitbill` */

DROP TABLE IF EXISTS `pda_transitbill`;

CREATE TABLE `pda_transitbill` (
  `transitbillid` bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'transitBillId#流水号',
  `staffcode` varchar(14) NOT NULL COMMENT 'staffCode#操作员编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点编号',
  `operatetime` varchar(14) NOT NULL COMMENT 'operateTime#操作时间 格式:YYYYMMDD(24)hhmiss',
  `orderno` varchar(30) NOT NULL COMMENT 'orderNo#单号',
  `uploadtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'uploadTime#上传时间YYYYMMDD(24)hhmiss',
  `deviceno` varchar(20) NOT NULL COMMENT 'deviceNo#PDA编号',
  `weight` decimal(10,2) DEFAULT NULL COMMENT 'weight#重量',
  `volume` decimal(10,2) DEFAULT NULL COMMENT 'volume#体积',
  `sitecode` varchar(14) DEFAULT NULL COMMENT 'siteCode#网点编号：发车网点，目的网点，上一网点，下一网点',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#1-提货客户，2-客户',
  `truckno` varchar(60) DEFAULT NULL COMMENT 'truckNo#1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型',
  `status` tinyint(4) NOT NULL COMMENT 'status#上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `scantype` char(2) NOT NULL COMMENT 'scanType#02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单收件，11回单发件，12回单返还',
  `photograph` tinyint(4) DEFAULT NULL COMMENT 'photoGraph#是否拍照 1=已拍照，0=未拍照',
  `tenantid` int(11) DEFAULT NULL COMMENT 'tenantId#公司编码',
  `comments` varchar(100) DEFAULT NULL COMMENT 'comments#备注',
  `quantity` int(11) DEFAULT NULL COMMENT 'quantity#备注',
  `operatetimeconvert` datetime DEFAULT NULL COMMENT 'operateTimeConvert#操作时间（时间格式）',
  PRIMARY KEY (`transitbillid`)
) ENGINE=InnoDB AUTO_INCREMENT=4571 DEFAULT CHARSET=utf8;

/*Table structure for table `pub_staff` */

DROP TABLE IF EXISTS `pub_staff`;

CREATE TABLE `pub_staff` (
  `staffid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'staffId#员工ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `staffcode` varchar(14) NOT NULL COMMENT 'staffCode#员工编号',
  `staffname` varchar(30) NOT NULL COMMENT 'staffName#员工姓名',
  `stafftypeid` int(11) NOT NULL COMMENT 'staffTypeId#员工类型',
  `sex` tinyint(1) NOT NULL COMMENT 'sex#性别#可选值：1-男； 2-女； 0-未知',
  `birthday` date DEFAULT NULL COMMENT 'birthday#出生年月#格式为yyyy-mm-dd，默认sysdate',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `deptid` int(11) NOT NULL COMMENT 'deptId#所属部门',
  `mobile` varchar(11) NOT NULL COMMENT 'mobile#手机',
  `positionid` int(11) NOT NULL COMMENT 'positionId#职位',
  `domiciledarea` varchar(30) DEFAULT NULL COMMENT 'domiciledArea#户籍所在地#源自公司区域表，到“区/县”一级',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址#区域下的详细地址',
  `idnumber` varchar(18) DEFAULT NULL COMMENT 'idNumber#身份证号',
  `pdapwd` varchar(100) DEFAULT NULL COMMENT 'pdaPwd#PDA密码',
  `emergencycontactor` varchar(30) DEFAULT NULL COMMENT 'emergencyContactor#紧急联系人',
  `emergencycontacttel` varchar(60) DEFAULT NULL COMMENT 'emergencyContactTel#紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `state` tinyint(4) NOT NULL COMMENT 'state#状态#可选值：1-在职；0-离职；2-休假',
  PRIMARY KEY (`staffid`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='员工（网点）';

/*Table structure for table `rule` */

DROP TABLE IF EXISTS `rule`;

CREATE TABLE `rule` (
  `ruleid` int(11) NOT NULL AUTO_INCREMENT,
  `tenantid` int(11) DEFAULT NULL,
  `ruletype` tinyint(1) DEFAULT NULL COMMENT '0:运单 1:子单 2:袋号 3:操作员 4:目的地 5:网点 6:客户 7:回单',
  `maxlen` int(2) DEFAULT NULL COMMENT '最大长度',
  `minlen` int(2) DEFAULT NULL COMMENT '最小长度',
  `prefix` varchar(5) DEFAULT NULL COMMENT '前缀',
  `surfix` varchar(5) DEFAULT NULL COMMENT '后缀',
  `checksum` int(1) DEFAULT NULL COMMENT '校验位',
  `expression` varchar(100) DEFAULT NULL COMMENT '表达式',
  PRIMARY KEY (`ruleid`),
  UNIQUE KEY `ruleid_UNIQUE` (`ruleid`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
