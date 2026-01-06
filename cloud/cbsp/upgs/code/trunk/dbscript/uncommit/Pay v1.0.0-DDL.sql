
-- V 1.0.0----------------------------------------------------------------------------------------------
use `cl_common`;

-- 支付平台的三张表---------------------------------------------------------------------------------------
CREATE TABLE `pay_payorder` (
  `payno` varchar(32) NOT NULL COMMENT 'payNo#支付订单编号',
  `productcode` varchar(20) NOT NULL COMMENT 'productCode#产品编号',
  `tenantid` int(11) DEFAULT NULL COMMENT 'tenantId#租户id',
  `businessno` varchar(64) NOT NULL COMMENT 'businessNo#业务系统编号，最大64位',
  `subject` varchar(265) NOT NULL COMMENT 'subject#商品名称',
  `body` varchar(1000) DEFAULT NULL COMMENT 'body#详细描述',
  `totalfee` decimal(10,2) NOT NULL COMMENT 'totalFee#交易金额',
  `extraparm` varchar(5000) DEFAULT NULL COMMENT 'extraParm#附加参数，原样返回',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `tradestatus` varchar(20) DEFAULT NULL COMMENT 'tradeStatus#交易状态',
  `paymentmethod` varchar(20) DEFAULT NULL COMMENT 'paymentMethod#支付方式',
  `paymenttime` datetime DEFAULT NULL COMMENT 'paymentTime#付款时间，以第三方交易时间为准',
  `outtradeno` varchar(64) DEFAULT NULL COMMENT 'outTradeNo#第三方支付交易号',
  `closetime` datetime DEFAULT NULL COMMENT 'closeTime#关闭时间',
  `refundstatus` varchar(20) DEFAULT NULL COMMENT 'refundStatus#退款状态 退款成功=REFUND_SUCCESS  其它为空',
  `refundtime` datetime DEFAULT NULL COMMENT 'refundTime#退款时间 无退款为空',
  `payeracc` varchar(32) DEFAULT NULL COMMENT 'payerAcc#付款人账号 支付宝id或银行账号',
  `notifyurl` varchar(200) NOT NULL COMMENT 'notifyUrl#服务器异步通知URL',
  `returnurl` varchar(200) NOT NULL COMMENT 'returnUrl#支付完成同步通知页面',
  PRIMARY KEY (`payno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='支付订单';


CREATE TABLE `pay_product` (
  `productcode` varchar(20) NOT NULL COMMENT 'productCode#产品编号',
  `productname` varchar(100) NOT NULL COMMENT 'productName#产品名称',
  `productkey` varchar(32) NOT NULL COMMENT 'productKey#产品密钥',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`productcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='接入产品';


CREATE TABLE `pay_sysnotify` (
  `notifyId` varchar(32) NOT NULL COMMENT 'notifyId#通知Id',
  `notifytype` varchar(10) NOT NULL COMMENT 'notifyType#通知类型 PAY=支付订单，REFUND=退款订单',
  `orderNo` varchar(32) NOT NULL COMMENT 'orderNo#订单编号',
  `createtime` datetime NOT NULL COMMENT 'createTime#通知创建时间',
  `notifyresult` varchar(20) DEFAULT NULL COMMENT 'notifyResult#通知结果 是否成功：SUCCESS=成功，FAILED=失败',
  `notifynum` int(2) NOT NULL DEFAULT '1' COMMENT 'notifyNum#通知次数，最多8次',
  `notifystatus` int(1) NOT NULL COMMENT 'notifyStatus#状态 0=等待执行，1=正在执行 2=结束',
  `notifytime` datetime DEFAULT NULL COMMENT 'notifyTime#通知时间',
  `nextnotifytime` datetime DEFAULT NULL COMMENT 'nextNotifyTime#下次通知时间',
  `responsetext` varchar(1000) DEFAULT NULL COMMENT 'responseText#响应内容',
  PRIMARY KEY (`notifyId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='系统通知';


-- 支付消息发送表增加字段 
ALTER TABLE `cl_common`.`pay_sysnotify`   
  CHANGE `notifyresult` `status` VARCHAR(20) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'status#状态 CREATE=创建,SUCCESS=成功，FAILED=失败',
  CHANGE `notifystatus` `runstatus` INT(1) NOT NULL   COMMENT 'runStatus#运行状态 0=等待执行，1=正在执行 2=结束'  AFTER `status`;


