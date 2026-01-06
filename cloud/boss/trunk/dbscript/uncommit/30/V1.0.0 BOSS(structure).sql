USE `cl_boss`;

-- 创建问题录入表和问题处理表
-- DROP TABLE IF EXISTS `problem_handle`;
CREATE TABLE `cl_boss`.`problem_handle` (
  `handleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'handleId#问题处理ID',
  `questionid` int(11) NOT NULL COMMENT 'questionId#问题ID',
  `handler` int(11) NOT NULL COMMENT 'handler#处理人',
  `handletime` datetime NOT NULL COMMENT 'handleTime#处理时间',
  `handlemethod` tinyint(4) NOT NULL COMMENT 'handleMethod#处理方式#可选值：1-处理；2-转发；3-已解决',
  `handlecontent` varchar(500) DEFAULT NULL COMMENT 'handleContent处理内容',
  `nexthandler` int(11) DEFAULT NULL COMMENT 'nextHandler#转发对象',
  PRIMARY KEY (`handleid`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8 COMMENT='问题处理表';


-- DROP TABLE IF EXISTS `problem_register`;
CREATE TABLE `cl_boss`.`problem_register` (
  `questionid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'questionId#问题ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `productcode` varchar(30) NOT NULL COMMENT 'productCode#产品编码',
  `topmenucode` varchar(30) DEFAULT NULL COMMENT 'topmenucode#模块编码',
  `menucode` varchar(30) DEFAULT NULL COMMENT 'menuCode#菜单项编码',
  `questiontype` tinyint(4) DEFAULT NULL COMMENT 'questionType#问题类型#可选值：1-界面优化；2-界面操作；3-系统响应；4-数据异常；5-其它',
  `questioncontent` varchar(500) NOT NULL COMMENT 'questionContent#问题描述',
  `questioner` varchar(30) DEFAULT NULL COMMENT 'questioner#提出人',
  `proposetime` datetime DEFAULT NULL COMMENT 'proposeTime#提出时间',
  `questionertel` varchar(45) DEFAULT NULL COMMENT 'questionerTel#提出人电话',
  `booker` int(11) NOT NULL COMMENT 'booker#登记人',
  `booktime` datetime NOT NULL COMMENT 'bookTime#登记时间',
  `state` tinyint(4) NOT NULL COMMENT 'state#状态#可选值：1-已注销；2-已提交；3-待处理；4-处理中；5-已处理（本次用到3、4、5三个状态）',
  `currhandler` int(11) DEFAULT NULL COMMENT 'currHandler#当前处理人',
  PRIMARY KEY (`questionid`)
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8 COMMENT='问题登记表';


-- 创建消息发布表、消息发布对象表
CREATE TABLE `cl_boss`.`info_msgpublish` (
  `msgid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'msgId#消息ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `msgtype` tinyint(4) NOT NULL COMMENT 'msgType#消息类型#可选值：1-群发消息； 2-短信； 3-邮件',
  `msgtitle` varchar(500) NOT NULL COMMENT 'msgTitle#消息标题',
  `msgcontent` varchar(2000) DEFAULT NULL COMMENT 'msgContent#消息内容',
  `publisher` int(11) DEFAULT NULL COMMENT 'publisher#发布人',
  `publishtime` datetime NOT NULL COMMENT 'publishTime#发布时间',
  PRIMARY KEY (`msgid`)
) ENGINE=InnoDB AUTO_INCREMENT=162 DEFAULT CHARSET=utf8 COMMENT='消息发布表';


CREATE TABLE `cl_boss`.`info_msgpublishreceiver` (
  `msgdetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'msgDetailId#消息发送明细ID#自增长',
  `msgid` int(11) NOT NULL COMMENT 'msgId#消息ID#自增长',
  `receivertype` tinyint(4) NOT NULL COMMENT 'receiverType#接收者类型#可选值：1-租户；2-用户',
  `receiverid` int(11) NOT NULL COMMENT 'receiverId#接收者ID#租户ID或用户ID，与接收者类型对应',
  `sendtime` datetime DEFAULT NULL COMMENT 'sendTime#发送时间',
  PRIMARY KEY (`msgdetailid`)
) ENGINE=InnoDB AUTO_INCREMENT=394 DEFAULT CHARSET=utf8 COMMENT='消息发布对象表';



