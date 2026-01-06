/*
SQLyog Community v12.12 (64 bit)
MySQL - 5.6.22-log : Database - cl_common
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`cl_common` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `cl_common`;

/*Table structure for table `file_max_config` */

DROP TABLE IF EXISTS `file_max_config`;

CREATE TABLE `file_max_config` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `productname` varchar(100) DEFAULT NULL,
  `filesize` int(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

/*Data for the table `file_max_config` */

/*Table structure for table `pub_message` */

DROP TABLE IF EXISTS `pub_message`;

CREATE TABLE `pub_message` (
  `messageid` int(11) NOT NULL AUTO_INCREMENT,
  `sourcecode` varchar(45) DEFAULT NULL,
  `sourcename` varchar(45) DEFAULT NULL COMMENT '发送方用户名',
  `targetcode` varchar(20) DEFAULT NULL COMMENT '目标用户code或者pda串码',
  `targetname` varchar(45) DEFAULT NULL COMMENT '目标用户名',
  `messagecontent` text NOT NULL COMMENT '消息内容',
  `isread` tinyint(1) DEFAULT NULL COMMENT '是否已读\n0：未读\n1：已读',
  `sendtime` timestamp NULL DEFAULT NULL COMMENT '发送时间',
  `messagetype` int(11) DEFAULT NULL COMMENT '消息类型：\n0：公告\n1：重要通知',
  `tenantid` varchar(20) DEFAULT NULL COMMENT '租户id',
  `issuccess` tinyint(1) DEFAULT NULL COMMENT '0:失败\n1：成功',
  `productname` varchar(50) DEFAULT NULL COMMENT '产品名称',
  `branchcode` varchar(45) DEFAULT NULL COMMENT '网点信息',
  PRIMARY KEY (`messageid`)
) ENGINE=InnoDB AUTO_INCREMENT=519 DEFAULT CHARSET=utf8 COMMENT='消息发送表';

/*Data for the table `pub_message` */

/*Table structure for table `upload_file` */

DROP TABLE IF EXISTS `upload_file`;

CREATE TABLE `upload_file` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `productname` varchar(100) DEFAULT NULL COMMENT '产品名称',
  `tenentid` varchar(20) DEFAULT NULL COMMENT '租户ID',
  `originalfilename` varchar(100) DEFAULT NULL COMMENT '原始文件名',
  `distributedfilename` varchar(255) DEFAULT NULL COMMENT '分布式文件名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=889 DEFAULT CHARSET=utf8 COMMENT='文件上传表';

/*Data for the table `upload_file` */
