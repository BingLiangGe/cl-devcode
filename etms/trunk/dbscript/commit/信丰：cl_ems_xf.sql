/*
SQLyog Community v12.12 (64 bit)
MySQL - 5.6.26-log : Database - cl_ems_xf
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`cl_ems_xf` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `cl_ems_xf`;

/*Table structure for table `area` */

DROP TABLE IF EXISTS `area`;

CREATE TABLE `area` (
  `areaId` int(11) NOT NULL AUTO_INCREMENT,
  `areacode` varchar(3) DEFAULT NULL,
  `areaname` varchar(20) DEFAULT NULL,
  `parentcode` varchar(3) DEFAULT NULL,
  PRIMARY KEY (`areaId`),
  UNIQUE KEY `areaname` (`areaname`)
) ENGINE=InnoDB AUTO_INCREMENT=1887 DEFAULT CHARSET=utf8 COMMENT='省市信息';

/*Table structure for table `collectbill` */

DROP TABLE IF EXISTS `collectbill`;

CREATE TABLE `collectbill` (
  `collectbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '揽件表主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `billcode` varchar(20) NOT NULL COMMENT '运单号码',
  `operationdate` datetime DEFAULT NULL COMMENT '操作日期',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '网点编号',
  `staffcode` varchar(20) DEFAULT NULL COMMENT '业务员编号',
  `collectdate` datetime DEFAULT NULL COMMENT '揽收时间',
  `deviceno` varchar(20) DEFAULT NULL COMMENT 'deviceNo#SN码BarCom：; BarId：',
  `destinationcode` varchar(20) DEFAULT NULL COMMENT '目的地编号',
  `customercode` varchar(20) DEFAULT NULL COMMENT '客户编号 ',
  `weight` double(12,2) DEFAULT NULL COMMENT '重量',
  `quantity` int(11) DEFAULT NULL COMMENT '件数',
  `paymentterm` varchar(10) DEFAULT NULL COMMENT '付款方式 ',
  `paymenttype` varchar(10) DEFAULT NULL COMMENT '支付方式 ',
  `freight` double(12,2) DEFAULT NULL COMMENT '运费',
  `agencyfund` double(12,2) DEFAULT NULL COMMENT '代收款',
  `emstype` varchar(20) DEFAULT NULL COMMENT '快件类型',
  `goodstype` varchar(10) DEFAULT NULL COMMENT '物品类别',
  `servicemode` varchar(10) DEFAULT NULL COMMENT '服务方式 ',
  `returnno` varchar(20) DEFAULT NULL COMMENT '回单号码 ',
  `assessment` varchar(50) DEFAULT NULL COMMENT '物品估价',
  `insurancefee` double(10,2) DEFAULT NULL COMMENT '保价费 ',
  `messagenotice` varchar(20) DEFAULT NULL COMMENT '短信通知',
  `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',
  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',
  `comments` varchar(100) DEFAULT NULL COMMENT '备注',
  `customertel` varchar(50) DEFAULT NULL,
  `tranchannel` varchar(10) NOT NULL DEFAULT 'T02' COMMENT '运输管道',
  `goodsmtype` varchar(10) NOT NULL DEFAULT 'Y50' COMMENT '代收币别',
  `goodsname` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`collectbillid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='揽件录单表';

/*Data for the table `collectbill` */

/*Table structure for table `collectbill_history` */

DROP TABLE IF EXISTS `collectbill_history`;

CREATE TABLE `collectbill_history` (
  `collectbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '揽件表主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `billcode` varchar(20) NOT NULL COMMENT '运单号码',
  `operationdate` datetime DEFAULT NULL COMMENT '操作日期',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '网点编号',
  `staffcode` varchar(20) DEFAULT NULL COMMENT '业务员编号',
  `collectdate` datetime DEFAULT NULL COMMENT '揽收时间',
  `deviceno` varchar(20) DEFAULT NULL COMMENT 'deviceNo#SN码BarCom：; BarId：',
  `destinationcode` varchar(20) DEFAULT NULL COMMENT '目的地编号',
  `customercode` varchar(20) DEFAULT NULL COMMENT '客户编号 ',
  `weight` double(12,2) DEFAULT NULL COMMENT '重量',
  `quantity` int(11) DEFAULT NULL COMMENT '件数',
  `paymentterm` varchar(10) DEFAULT NULL COMMENT '付款方式 ',
  `paymenttype` varchar(10) DEFAULT NULL COMMENT '支付方式 ',
  `freight` double(12,2) DEFAULT NULL COMMENT '运费',
  `agencyfund` double(12,2) DEFAULT NULL COMMENT '代收款',
  `emstype` varchar(20) DEFAULT NULL COMMENT '快件类型',
  `goodstype` varchar(10) DEFAULT NULL COMMENT '物品类别',
  `servicemode` varchar(10) DEFAULT NULL COMMENT '服务方式 ',
  `returnno` varchar(20) DEFAULT NULL COMMENT '回单号码 ',
  `assessment` varchar(50) DEFAULT NULL COMMENT '物品估价',
  `insurancefee` double(10,2) DEFAULT NULL COMMENT '保价费 ',
  `messagenotice` varchar(20) DEFAULT NULL COMMENT '短信通知',
  `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',
  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',
  `comments` varchar(100) DEFAULT NULL COMMENT '备注',
  `customertel` varchar(50) DEFAULT NULL,
  `tranchannel` varchar(10) NOT NULL DEFAULT 'T02' COMMENT '运输管道',
  `goodsmtype` varchar(10) NOT NULL DEFAULT 'Y50' COMMENT '代收币别',
  `goodsname` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`collectbillid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='揽件录单表';

/*Data for the table `collectbill_history` */

/*Table structure for table `customer` */

DROP TABLE IF EXISTS `customer`;

CREATE TABLE `customer` (
  `customerid` int(11) NOT NULL AUTO_INCREMENT,
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `customercode` varchar(20) NOT NULL COMMENT '客户编号',
  `customername` varchar(60) DEFAULT NULL COMMENT '客户名称',
  `status` tinyint(4) DEFAULT NULL COMMENT '合作状态',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '所属网点编号',
  `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  `allname` varchar(100) DEFAULT NULL COMMENT '客户全称',
  PRIMARY KEY (`customerid`),
  UNIQUE KEY `customercode` (`customercode`)
) ENGINE=InnoDB AUTO_INCREMENT=307334 DEFAULT CHARSET=utf8 COMMENT='客户信息表';


/*Table structure for table `destination` */

DROP TABLE IF EXISTS `destination`;

CREATE TABLE `destination` (
  `destinationid` int(11) NOT NULL AUTO_INCREMENT,
  `destinationcode` varchar(20) DEFAULT NULL COMMENT '目的地code',
  `destinationname` varchar(45) DEFAULT NULL COMMENT '目的地名称',
  `tenantid` int(11) DEFAULT NULL COMMENT '租户ID',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '所属网点编号',
  `province` varchar(20) DEFAULT NULL COMMENT '省',
  `city` varchar(20) DEFAULT NULL COMMENT '市',
  `arrivemoney` decimal(10,2) DEFAULT NULL COMMENT 'arriveMoney#最大到付金额',
  `goodsmax` decimal(10,2) DEFAULT NULL COMMENT 'goodsMax#最大代收金额',
  `signbills` tinyint(2) DEFAULT NULL COMMENT 'signBills#可否代签货单,1:是,0:否 ',
  `modifytime` date DEFAULT NULL COMMENT 'modifyTime#最后修改时间',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  PRIMARY KEY (`destinationid`),
  UNIQUE KEY `code_sitecode_UNIQUE` (`sitecode`,`destinationcode`)
) ENGINE=InnoDB AUTO_INCREMENT=16666 DEFAULT CHARSET=utf8 COMMENT='目的地表';

/*Data for the table `destination` */



/*Table structure for table `dicitem` */

DROP TABLE IF EXISTS `dicitem`;

CREATE TABLE `dicitem` (
  `dicitemid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `dictcode` varchar(10) NOT NULL DEFAULT '' COMMENT '字典编号',
  `itemcode` varchar(50) NOT NULL DEFAULT '' COMMENT '字典明细编号',
  `itemvalue` varchar(50) DEFAULT NULL COMMENT '字典明细内容',
  `remark` varchar(200) DEFAULT NULL COMMENT '字典明细描述',
  `updatetime` timestamp NULL DEFAULT NULL COMMENT '更新时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  PRIMARY KEY (`dicitemid`)
) ENGINE=InnoDB AUTO_INCREMENT=71497 DEFAULT CHARSET=utf8 COMMENT='字典明细表';


/*Table structure for table `dict` */

DROP TABLE IF EXISTS `dict`;

CREATE TABLE `dict` (
  `dictid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `dictcode` varchar(10) NOT NULL COMMENT '字典编号',
  `dictname` varchar(50) DEFAULT NULL COMMENT '字典名称',
  `remark` varchar(200) DEFAULT NULL COMMENT '字典描述',
  `updatetime` timestamp NULL DEFAULT NULL COMMENT '更新时间',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  PRIMARY KEY (`dictid`),
  UNIQUE KEY `code_name_UNIQUE` (`dictcode`)
) ENGINE=InnoDB AUTO_INCREMENT=9643 DEFAULT CHARSET=utf8 COMMENT='字典表';

/*Data for the table `dict` */

insert  into `dict`(`dictid`,`tenantid`,`dictcode`,`dictname`,`remark`,`updatetime`,`syntime`,`deleteflag`) values (9609,1,'1033',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9610,1,'1034','留仓原因','留仓原因信息',NULL,'2015-07-28 09:40:55',0),(9611,1,'1030',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9612,1,'1025',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9613,1,'1027',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9614,1,'1023',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9615,1,'1014',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9616,1,'1015',NULL,'运营类型',NULL,'2015-07-28 09:40:55',0),(9617,1,'1017',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9618,1,'1001',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9619,1,'1016',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9620,1,'1020',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9621,1,'1021',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9622,1,'1022',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9623,1,'1018',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9624,1,'1002',NULL,'扫描类别',NULL,'2015-07-28 09:40:55',0),(9625,1,'1004','付款方式','付款方式',NULL,'2015-07-28 09:40:55',0),(9626,1,'1005','支付方式','支付类型',NULL,'2015-07-28 09:40:55',0),(9627,1,'1006','服务方式','服务类别',NULL,'2015-07-28 09:40:55',0),(9628,1,'1007','物品类型','物品类别',NULL,'2015-07-28 09:40:55',0),(9629,1,'1008','运输方式','运输方式',NULL,'2015-07-28 09:40:55',0),(9630,1,'1009',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9631,1,'1010',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9632,1,'1011','代收币别','代收币别',NULL,'2015-07-28 09:40:55',0),(9633,1,'1012',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9634,1,'1013',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9635,1,'1003','快件类型','快件类型',NULL,'2015-07-28 09:40:55',0),(9636,1,'1019',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9637,1,'1024','异常原因','签收问题件类别',NULL,'2015-07-28 09:40:55',0),(9638,1,'1026',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9639,1,'1028',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9640,1,'1029',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9641,1,'1032',NULL,NULL,NULL,'2015-07-28 09:40:55',0),(9642,1,'1031',NULL,NULL,NULL,'2015-07-28 09:40:55',0);

/*Table structure for table `dstarea` */

DROP TABLE IF EXISTS `dstarea`;

CREATE TABLE `dstarea` (
  `id` int(6) NOT NULL COMMENT 'Id#ID号',
  `ofsites` varchar(10) NOT NULL COMMENT 'ofSites#所属网点编号',
  `ofareas` varchar(10) DEFAULT NULL COMMENT 'ofAreas#目的地编号',
  `outregions` blob COMMENT 'outRegions#超区信息',
  `regions` blob COMMENT 'Regions#可派区域信息',
  `tel` blob COMMENT 'Tel#联系方式',
  `faxs` varchar(50) DEFAULT NULL COMMENT 'Faxs#传真号',
  `mobiles` varchar(255) DEFAULT NULL COMMENT 'Mobiles#负责人电话',
  `fldadddayregions` blob COMMENT 'AdddayRegions#需加工作日派送区',
  `owners` varchar(40) DEFAULT NULL COMMENT 'Owners#负责人',
  `updatetime` datetime DEFAULT NULL COMMENT 'upDatet#更新日期',
  `hided` tinyint(1) DEFAULT '0' COMMENT 'Hided#不显示标识,0:显示,1不显示',
  `addresss` varchar(150) DEFAULT NULL COMMENT 'Addresss#站点详细地址',
  `runtypes` varchar(4) DEFAULT NULL COMMENT 'runTypes#运作方式',
  `daofuflag` tinyint(1) DEFAULT NULL COMMENT 'DaoFuFlag#到付标识',
  `daishouflag` tinyint(1) DEFAULT NULL COMMENT 'DaiShouFlag#代收标识',
  `jiriflag` tinyint(1) DEFAULT NULL COMMENT 'JiriFlag#即日件标识',
  `daiqianflag` tinyint(1) DEFAULT NULL COMMENT 'DaiQianFlag#代签标识',
  `ofsite` varchar(60) DEFAULT NULL COMMENT 'ofSite#所属网点名称,对应fldofsites',
  `ofarea` varchar(40) DEFAULT NULL COMMENT 'ofArea#所属目的地名称,对应fldOfAreaS',
  `ofregion` varchar(40) DEFAULT NULL COMMENT 'ofRegion#所属省',
  `ofcity` varchar(40) DEFAULT NULL COMMENT 'ofCity#所属市',
  `daishoumax` varchar(14) DEFAULT NULL COMMENT 'daishouMax#最大代收额',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  `runstatus` varchar(4) NOT NULL COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_ofsites_UNIQUE` (`id`,`ofsites`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='区域表';

/*Table structure for table `pda_privilege` */

DROP TABLE IF EXISTS `pda_privilege`;

CREATE TABLE `pda_privilege` (
  `privilegeId` int(11) NOT NULL AUTO_INCREMENT COMMENT '权限ID',
  `privilegeName` varchar(45) NOT NULL COMMENT '权限名称',
  `privilegecode` varchar(2) NOT NULL COMMENT '权限编码',
  PRIMARY KEY (`privilegeId`),
  UNIQUE KEY `privilegeId_UNIQUE` (`privilegeId`),
  UNIQUE KEY `privilegecode_UNIQUE` (`privilegecode`),
  UNIQUE KEY `privilegeName_UNIQUE` (`privilegeName`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8 COMMENT='PDA权限列表';

/*Data for the table `pda_privilege` */

insert  into `pda_privilege`(`privilegeId`,`privilegeName`,`privilegecode`) values (1,'揽件录单','1'),(2,'收件扫描','2'),(3,'发件扫描','3'),(4,'到件扫描','4'),(5,'派件扫描','5'),(6,'留仓件扫描','6'),(7,'签收录入','7'),(8,'未签收录入','8'),(9,'退件发件扫描','9'),(10,'退件到件扫描','10'),(11,'回单发件扫描','11'),(12,'回单到件扫描','12'),(13,'发件确认','13'),(14,'到件确认','14'),(15,'区域浏览','15'),(16,'快件跟踪','16'),(17,'资料更新','17'),(18,'数据上传','18'),(19,'生成扫描文件','19'),(20,'功能设置','20');

/*Table structure for table `role` */

DROP TABLE IF EXISTS `role`;

CREATE TABLE `role` (
  `roleid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色id',
  `rolename` varchar(45) DEFAULT NULL COMMENT '角色名',
  `tenantid` int(11) NOT NULL,
  PRIMARY KEY (`roleid`),
  UNIQUE KEY `rolename_UNIQUE` (`rolename`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='角色表';

/*Data for the table `role` */

insert  into `role`(`roleid`,`rolename`,`tenantid`) values (1,'1',1),(2,'2',1),(3,'3',1);

/*Table structure for table `roleprivilege` */

DROP TABLE IF EXISTS `roleprivilege`;

CREATE TABLE `roleprivilege` (
  `roleprivilegeid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色权限主键',
  `roleid` int(11) DEFAULT NULL COMMENT '角色ID',
  `privilegeid` int(11) DEFAULT NULL COMMENT '权限ID',
  `accessable` tinyint(1) DEFAULT NULL COMMENT '是否有权限，1代表有权限，0代表无权限',
  PRIMARY KEY (`roleprivilegeid`)
) ENGINE=InnoDB AUTO_INCREMENT=436 DEFAULT CHARSET=utf8 COMMENT='角色权限';

/*Data for the table `roleprivilege` */

insert  into `roleprivilege`(`roleprivilegeid`,`roleid`,`privilegeid`,`accessable`) values (380,1,3,1),(381,1,4,1),(382,1,6,1),(383,1,9,1),(384,1,10,1),(385,1,11,1),(386,1,12,1),(387,1,13,1),(388,1,14,1),(389,1,15,1),(390,1,16,1),(391,1,17,1),(392,1,18,1),(393,1,19,1),(394,1,20,1),(395,2,1,1),(396,2,2,1),(397,2,3,1),(398,2,4,1),(399,2,5,1),(400,2,7,1),(401,2,8,1),(402,2,9,1),(403,2,10,1),(404,2,11,1),(405,2,12,1),(406,2,15,1),(407,2,16,1),(408,2,17,1),(409,2,18,1),(410,2,19,1),(411,2,20,1),(426,3,3,1),(427,3,4,1),(428,3,11,1),(429,3,12,1),(430,3,15,1),(431,3,16,1),(432,3,17,1),(433,3,18,1),(434,3,19,1),(435,3,20,1);

/*Table structure for table `signbill` */

DROP TABLE IF EXISTS `signbill`;

CREATE TABLE `signbill` (
  `signbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '签收扫描表主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `billcode` varchar(20) NOT NULL COMMENT '运单条码',
  `signname` varchar(30) DEFAULT NULL COMMENT 'signName#签收人#如是签收，就是签收人；如果是未送达，这里为空',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '网点编号',
  `staffcode` varchar(20) DEFAULT NULL COMMENT '业务员编号',
  `createdate` datetime DEFAULT NULL COMMENT '签收时间',
  `deviceno` varchar(30) DEFAULT NULL COMMENT 'deviceNo#SN码BarCom：; BarId：',
  `photograph` varchar(2) DEFAULT NULL COMMENT '扫描类型',
  `statusxf` varchar(10) DEFAULT NULL COMMENT 'statusxf#状态编号：0：未签收，1：签收',
  `seqid` varchar(15) DEFAULT NULL COMMENT 'SeqId#ID号',
  `reason` varchar(100) DEFAULT NULL COMMENT 'reason#未送达原因',
  `lastflag` tinyint(1) DEFAULT '1' COMMENT 'LastFlag#最后录入标识，保存时，写入1',
  `centerid` varchar(20) DEFAULT NULL COMMENT 'centerId#所属中心',
  `qsttype` varchar(10) DEFAULT NULL COMMENT 'qsttype#问题件类别',
  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',
  `comments` varchar(100) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`signbillid`),
  UNIQUE KEY `seqid_UNIQUE` (`seqid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='签收扫描表';

/*Data for the table `signbill` */

/*Table structure for table `signbill_history` */

DROP TABLE IF EXISTS `signbill_history`;

CREATE TABLE `signbill_history` (
  `signbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '签收扫描表主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `billcode` varchar(20) NOT NULL COMMENT '运单条码',
  `signname` varchar(30) DEFAULT NULL COMMENT 'signName#签收人#如是签收，就是签收人；如果是未送达，这里为空',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '网点编号',
  `staffcode` varchar(20) DEFAULT NULL COMMENT '业务员编号',
  `createdate` datetime DEFAULT NULL COMMENT '签收时间',
  `deviceno` varchar(30) DEFAULT NULL COMMENT 'deviceNo#SN码BarCom：; BarId：',
  `photograph` varchar(2) DEFAULT NULL COMMENT '扫描类型',
  `statusxf` varchar(10) DEFAULT NULL COMMENT 'statusxf#状态编号：0：未签收，1：签收',
  `seqid` varchar(15) DEFAULT NULL COMMENT 'SeqId#ID号',
  `reason` varchar(100) DEFAULT NULL COMMENT 'reason#未送达原因',
  `lastflag` tinyint(1) DEFAULT '1' COMMENT 'LastFlag#最后录入标识，保存时，写入1',
  `centerid` varchar(20) DEFAULT NULL COMMENT 'centerId#所属中心',
  `qsttype` varchar(10) DEFAULT NULL COMMENT 'qsttype#问题件类别',
  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',
  `comments` varchar(100) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`signbillid`),
  UNIQUE KEY `seqid_UNIQUE` (`seqid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='签收扫描表';

/*Data for the table `signbill_history` */

/*Table structure for table `site` */

DROP TABLE IF EXISTS `site`;

CREATE TABLE `site` (
  `siteid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `sitecode` varchar(30) NOT NULL COMMENT '网点编号',
  `sitename` varchar(60) DEFAULT NULL COMMENT '网点名称 ',
  `province` varchar(30) DEFAULT NULL COMMENT '省',
  `city` varchar(30) DEFAULT NULL COMMENT '城市',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `status` tinyint(1) DEFAULT NULL COMMENT 'status#网点状态#是否启用,1:是,0:否 ',
  `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',
  `parentsitecode` varchar(14) DEFAULT NULL COMMENT '所属网点编号',
  `paycenter` varchar(20) NOT NULL COMMENT 'Paycenter#所属财务中心',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  PRIMARY KEY (`siteid`),
  UNIQUE KEY `sitecode` (`sitecode`)
) ENGINE=InnoDB AUTO_INCREMENT=40894 DEFAULT CHARSET=utf8 COMMENT='网点信息表';

/*Table structure for table `tenant` */

DROP TABLE IF EXISTS `tenant`;

CREATE TABLE `tenant` (
  `tenantid` int(11) NOT NULL AUTO_INCREMENT COMMENT '公司编号',
  `tenantname` varchar(60) DEFAULT NULL COMMENT '公司名称 ',
  `address` varchar(60) DEFAULT NULL COMMENT '注册地址 ',
  `startdate` timestamp NULL DEFAULT NULL COMMENT '开始合作日期',
  `enddate` timestamp NULL DEFAULT NULL COMMENT '终止合作日期',
  `status` tinyint(1) DEFAULT NULL COMMENT '合作状态\n0:可用\n1：不可用',
  `appversion` int(3) NOT NULL DEFAULT '0' COMMENT 'App版本信息',
  `applink` varchar(100) NOT NULL COMMENT 'App升级版本地址',
  `expresstraceurl` varchar(100) DEFAULT NULL COMMENT '快件跟踪web service地址',
  `username` varchar(15) DEFAULT NULL COMMENT '租户超级用户名',
  `password` varchar(32) DEFAULT NULL COMMENT '租户超级用户密码',
  `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',
  `managedevice` tinyint(1) DEFAULT NULL COMMENT '1: 租户可以管理设备\n2：租户不可以管理设备',
  `ruleversion` int(3) DEFAULT '0' COMMENT '运单规则版本号',
  `interfacetype` char(3) DEFAULT NULL COMMENT '接口类型：\nK8\nE3\n',
  `proviceversion` int(3) DEFAULT '0' COMMENT '省市记录版本号',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱地址',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='公司(租户)信息表（服）';

/*Data for the table `tenant` */

insert  into `tenant`(`tenantid`,`tenantname`,`address`,`startdate`,`enddate`,`status`,`appversion`,`applink`,`expresstraceurl`,`username`,`password`,`updatetime`,`managedevice`,`ruleversion`,`interfacetype`,`proviceversion`,`email`) values (1,'信丰',NULL,'2015-07-20 14:48:24','2015-08-30 14:48:28',1,1,'http://dl.chenlaisoft.local/group1/M00/00/0E/wKgK8lXB41WAE9xiAC81fedGKwk742.apk',NULL,NULL,NULL,NULL,NULL,0,NULL,4,NULL);

/*Table structure for table `tenant_privilege` */

DROP TABLE IF EXISTS `tenant_privilege`;

CREATE TABLE `tenant_privilege` (
  `tenantPrivilegeId` int(11) NOT NULL AUTO_INCREMENT,
  `tenantId` int(11) NOT NULL COMMENT '租户ID',
  `privilegeId` int(2) NOT NULL COMMENT '权限ID',
  `accessable` tinyint(1) NOT NULL COMMENT '是否可见',
  PRIMARY KEY (`tenantPrivilegeId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='租户权限表';

/*Data for the table `tenant_privilege` */

/*Table structure for table `transitbill` */

DROP TABLE IF EXISTS `transitbill`;

CREATE TABLE `transitbill` (
  `transitbillId` int(11) NOT NULL AUTO_INCREMENT COMMENT '扫描流水号',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `operationdate` datetime DEFAULT NULL COMMENT '操作日期',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '网点编号',
  `siteoperator` varchar(20) DEFAULT NULL COMMENT '业务员编号',
  `scandate` datetime DEFAULT NULL COMMENT '扫描时间',
  `deviceno` varchar(20) DEFAULT NULL COMMENT 'deviceNo#SN码BarCom：; BarId： ',
  `scantype` varchar(10) DEFAULT NULL COMMENT '扫描类型\n01:收件扫描\n02:发件扫描\n03:到件扫描、快速到件\n04:派件扫描\n05:装袋扫描\n06:拆袋扫描\n07：问题件扫描\n08：货件留仓扫描\n10：一票多件扫描\n11：到件确认扫描\n12：发件确认扫描\n21：退件发件扫描\n17：退件到件扫描\n15：货单发件扫描\n16：货件到件扫描\n88：签收件扫描\n89：未签收件扫描',
  `preornextstation` varchar(20) DEFAULT NULL COMMENT '上一站或下一站',
  `billcode` varchar(20) DEFAULT NULL COMMENT '运单条码',
  `transitmode` varchar(10) DEFAULT NULL COMMENT '运输方式',
  `classtype` varchar(2) DEFAULT NULL COMMENT '班次',
  `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',
  `weight` double(12,2) DEFAULT NULL COMMENT '重量',
  `quantity` double DEFAULT NULL COMMENT '件数',
  `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类型',
  `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',
  `agencyfund` varchar(11) DEFAULT NULL COMMENT '收款人',
  `orderreceipt` varchar(1) DEFAULT NULL COMMENT '货单标识',
  `comments` varchar(100) DEFAULT NULL COMMENT '备注',
  `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',
  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',
  `sendman` varchar(15) DEFAULT NULL COMMENT 'SendMan#收派业务员编号',
  `entertime` datetime DEFAULT NULL COMMENT 'EnterTime#录入时间',
  `enteruser` varchar(15) DEFAULT NULL COMMENT 'EnterUser#录入人编号',
  `iselect` tinyint(2) DEFAULT NULL COMMENT 'IsElect#是否为电子称扫描，1：是，0：否',
  `centerid` varchar(10) DEFAULT NULL COMMENT 'Centerid#所属中心',
  `eweight` double(12,2) DEFAULT NULL COMMENT 'EWeight#本次重量',
  `lctype` varchar(20) DEFAULT NULL COMMENT 'LCTYPE#留仓子类',
  `seqid` varchar(20) DEFAULT NULL COMMENT 'SeqId#ID号',
  PRIMARY KEY (`transitbillId`),
  UNIQUE KEY `seqid_UNIQUE` (`seqid`),
  KEY `transitbillindex` (`tenantid`,`scantype`,`billcode`,`scandate`,`siteoperator`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='扫描表';

/*Table structure for table `transitbill_history` */

DROP TABLE IF EXISTS `transitbill_history`;

CREATE TABLE `transitbill_history` (
  `transitbillId` int(11) NOT NULL AUTO_INCREMENT COMMENT '扫描流水号',
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `operationdate` datetime DEFAULT NULL COMMENT '操作日期',
  `sitecode` varchar(20) DEFAULT NULL COMMENT '网点编号',
  `siteoperator` varchar(20) DEFAULT NULL COMMENT '业务员编号',
  `scandate` datetime DEFAULT NULL COMMENT '扫描时间',
  `deviceno` varchar(20) DEFAULT NULL COMMENT 'deviceNo#SN码BarCom：; BarId： ',
  `scantype` varchar(10) DEFAULT NULL COMMENT '扫描类型\n01:收件扫描\n02:发件扫描\n03:到件扫描、快速到件\n04:派件扫描\n05:装袋扫描\n06:拆袋扫描\n07：问题件扫描\n08：货件留仓扫描\n10：一票多件扫描\n11：到件确认扫描\n12：发件确认扫描\n21：退件发件扫描\n17：退件到件扫描\n15：货单发件扫描\n16：货件到件扫描\n88：签收件扫描\n89：未签收件扫描',
  `preornextstation` varchar(20) DEFAULT NULL COMMENT '上一站或下一站',
  `billcode` varchar(20) DEFAULT NULL COMMENT '运单条码',
  `transitmode` varchar(10) DEFAULT NULL COMMENT '运输方式',
  `classtype` varchar(2) DEFAULT NULL COMMENT '班次',
  `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',
  `weight` double(12,2) DEFAULT NULL COMMENT '重量',
  `quantity` double DEFAULT NULL COMMENT '件数',
  `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类型',
  `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',
  `agencyfund` varchar(11) DEFAULT NULL COMMENT '收款人',
  `orderreceipt` varchar(1) DEFAULT NULL COMMENT '货单标识',
  `comments` varchar(100) DEFAULT NULL COMMENT '备注',
  `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',
  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',
  `sendman` varchar(15) DEFAULT NULL COMMENT 'SendMan#收派业务员编号',
  `entertime` datetime DEFAULT NULL COMMENT 'EnterTime#录入时间',
  `enteruser` varchar(15) DEFAULT NULL COMMENT 'EnterUser#录入人编号',
  `iselect` tinyint(2) DEFAULT NULL COMMENT 'IsElect#是否为电子称扫描，1：是，0：否',
  `centerid` varchar(10) DEFAULT NULL COMMENT 'Centerid#所属中心',
  `eweight` double(12,2) DEFAULT NULL COMMENT 'EWeight#本次重量',
  `lctype` varchar(20) DEFAULT NULL COMMENT 'LCTYPE#留仓子类',
  `seqid` varchar(20) DEFAULT NULL COMMENT 'SeqId#ID号',
  PRIMARY KEY (`transitbillId`),
  UNIQUE KEY `seqid_UNIQUE` (`seqid`),
  KEY `transitbillindex` (`tenantid`,`scantype`,`billcode`,`scandate`,`siteoperator`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='扫描表';

/*Data for the table `transitbill_history` */

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `userid` int(11) NOT NULL AUTO_INCREMENT,
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `usercode` varchar(20) NOT NULL COMMENT '用户编号',
  `username` varchar(20) NOT NULL COMMENT '姓名',
  `sitecode` varchar(14) NOT NULL COMMENT '所属网点编号',
  `phoneno` varchar(11) DEFAULT NULL COMMENT '手机',
  `email` varchar(50) DEFAULT NULL COMMENT '邮箱',
  `password` varchar(100) DEFAULT NULL COMMENT 'password#pda密码',
  `status` tinyint(1) DEFAULT NULL COMMENT 'status#用户状态是否在职,1:是,0:否',
  `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',
  `pushAccount` varchar(20) DEFAULT NULL COMMENT 'APP推送云服务的唯一值',
  `rolename` varchar(40) DEFAULT NULL COMMENT '角色名称,如果空代表没有任何权限',
  `updated` tinyint(1) DEFAULT NULL COMMENT '该记录是否可更新',
  `isbaruser` tinyint(2) DEFAULT NULL COMMENT 'IsBarUser#巴枪用户标识:1是,0否',
  `syntime` datetime NOT NULL COMMENT '同步时间',
  `deleteflag` int(1) NOT NULL DEFAULT '0' COMMENT '删除状态：默认0=不删除 1=删除',
  PRIMARY KEY (`userid`),
  UNIQUE KEY `usercode` (`usercode`)
) ENGINE=InnoDB AUTO_INCREMENT=379824 DEFAULT CHARSET=utf8 COMMENT='用户信息表';

ALTER TABLE `dicitem`  ADD COLUMN `mainType` VARCHAR(20) NULL   COMMENT '主类型' AFTER `syntime`;
ALTER TABLE `dicitem`  CHANGE `mainType` `mainType` VARCHAR(20) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT '主类型'  AFTER `itemvalue`;
ALTER TABLE `dicitem`  CHANGE `mainType` `maintype` VARCHAR(20) CHARSET utf8 COLLATE utf8_general_ci NULL  COMMENT '主类型';

ALTER TABLE `cl_ems_xf`.`signbill` CHANGE `deviceno` `deviceno` VARCHAR(50) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'deviceNo#SN码BarCom：; BarId：';
ALTER TABLE `cl_ems_xf`.`signbill_history` CHANGE `deviceno` `deviceno` VARCHAR(50) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'deviceNo#SN码BarCom：; BarId：';
ALTER TABLE `cl_ems_xf`.`transitbill` CHANGE `deviceno` `deviceno` VARCHAR(50) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'deviceNo#SN码BarCom：; BarId： ';
ALTER TABLE `cl_ems_xf`.`transitbill_history` CHANGE `deviceno` `deviceno` VARCHAR(50) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'deviceNo#SN码BarCom：; BarId： ';
