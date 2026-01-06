
-- V 1.4.2.0----------------------------------------------------------------------------------------------
use `cl_common`;


-- 创建消息发送表
CREATE TABLE `cl_common`.`pub_message` (
  `recordid` int(11) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `tenantid` int(11) DEFAULT NULL COMMENT '租户ID',
  `branchcode` varchar(45) DEFAULT NULL COMMENT '网点编码',
  `productcode` varchar(30) DEFAULT NULL COMMENT '产品编码',
  `senderid` varchar(45) DEFAULT NULL COMMENT '发送方用户代码',
  `sendername` varchar(45) DEFAULT NULL COMMENT '发送方用户名称',
  `receiverid` varchar(45) DEFAULT NULL COMMENT '目标用户编码或者pda串码',
  `receivername` varchar(45) DEFAULT NULL COMMENT '目标用户名称',
  `messageid` varchar(50) NOT NULL COMMENT '消息ID',
  `messagetype` int(11) DEFAULT NULL COMMENT '消息类型：0：公告1：重要通知',
  `messagesource` int(11) DEFAULT NULL COMMENT '消息来源，1：百度消息  2：MQTT消息',
  `keyword` varchar(200) DEFAULT NULL COMMENT '关键词，由用户自定义，用于标识消息的类型',
  `title` varchar(200) NULL COMMENT '消息标题',
  `messagecontent` text NOT NULL COMMENT '消息内容',
  `issuccess` tinyint(1) DEFAULT NULL COMMENT '是否发送成功，0：失败 1：成功',
  `sendtime` timestamp NULL DEFAULT NULL COMMENT '发送时间',
  `isread` tinyint(1) DEFAULT NULL COMMENT '是否已读，0：未读 1：已读',
  `readtime` timestamp NULL COMMENT '消息阅读时间',
  PRIMARY KEY (`recordid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='消息发送表';



CREATE TABLE `cl_common`.`pub_message_config` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'Id#主键ID',
  `productcode` varchar(30) NOT NULL COMMENT 'productCode#产品编码',
  `apikey` varchar(200) NOT NULL COMMENT 'apikey#访问令牌，可通过该值获得开发者app的信息',
  `secretkey` varchar(200) NOT NULL COMMENT 'secretkey#与apiKey成对出现，用于app的合法身份验证',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='消息发送配置表';


