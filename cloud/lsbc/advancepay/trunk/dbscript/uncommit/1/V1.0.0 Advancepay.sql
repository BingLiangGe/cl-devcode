use cl_advancepay;


CREATE TABLE cl_advancepay.`fin_accountfeetype` (
  `accountfeetypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'accountFeeTypeId#预付款设置ID，主键',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `accountid` int(11) NOT NULL COMMENT 'accountId#预付款账号ID',
  `feecode` varchar(14) NOT NULL COMMENT 'feeCode#费用编码',
  PRIMARY KEY (`accountfeetypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预付款账号费用类型';


CREATE TABLE cl_advancepay.`fin_advanceaccount` (
  `accountid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'accountId#账户编号#自增长',
  `accountname` varchar(30) DEFAULT NULL COMMENT 'accountName#账户名称',
  `accounttype` tinyint(1) DEFAULT NULL COMMENT 'accountType#账户类型',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `center` varchar(30) NOT NULL COMMENT 'center#财务中心',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点',
  `currentbalance` decimal(10,2) NOT NULL COMMENT 'currentBalance#当前余额（元）',
  `alertbalance` decimal(10,2) NOT NULL COMMENT 'alertBalance#警戒金额（元）',
  `closesysamount` decimal(10,2) DEFAULT NULL COMMENT 'closeSysAmount#关闭系统金额（元）',
  `starttime` datetime DEFAULT NULL COMMENT 'startTime#启用时间',
  `accountstate` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'accountState#账户状态#可选值：1-启用；0-停用. 默认为1 ',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`accountid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预付款账户';


CREATE TABLE cl_advancepay.`fin_advancegeneralstage` (
  `generalstageid` int(11) NOT NULL COMMENT 'linksId#主键ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `accountfeetypeid` int(11) NOT NULL COMMENT 'accountFeeTypeId#预付款设置ID',
  `generalstage` tinyint(1) NOT NULL COMMENT 'genLink#产生环节 1：运单产生 2：收件 3：发件 4：到件 5：派件 6：签收 7：账单产生 8：账单计算',
  `generalcondition` tinyint(1) NOT NULL COMMENT 'genCondition#产生条件  0：无 1：已下单 2：已收件 3：已发件 4：已到件 5：已派件 6：已签收 7：已产生账单',
  `generalaction` tinyint(1) NOT NULL COMMENT 'genAction#产生动作 1：增加预付款 2：减少预付款',
  PRIMARY KEY (`generalstageid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预付款产生环节设置';



CREATE TABLE cl_advancepay.`fin_advancerecord` (
  `recordid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'recordId#流水号#自增长',
  `recordno` varchar(30) NOT NULL COMMENT 'recordNo#台账流水号#唯一不重复',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bookdate` datetime NOT NULL COMMENT 'bookDate#产生日期',
  `senddate` datetime DEFAULT NULL COMMENT 'sendDate#寄件日期',
  `waybillno` varchar(30) DEFAULT NULL COMMENT 'waybillNo#运单号',
  `center` varchar(30) NOT NULL COMMENT 'center#财务中心',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点',
  `accounttype` tinyint(1) NOT NULL COMMENT ' accountType#账户类型',
  `datafrom` tinyint(4) NOT NULL COMMENT 'dataFrom#来源#可选值：1-系统；2-用户',
  `feecode` varchar(14) NOT NULL COMMENT 'feeCode#费用类型#源自费用表(pub_fee)中当前租户及租户ID为0下的CODE',
  `beforebalance` decimal(10,2) NOT NULL COMMENT 'beforeBalance#前余额',
  `amount` decimal(10,2) NOT NULL COMMENT 'amount#发生金额',
  `afterbalance` decimal(10,2) NOT NULL COMMENT 'afterBalance#后余额',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `operator` int(11) NOT NULL COMMENT 'operator#操作人',
  `centerredstate` tinyint(4) DEFAULT NULL COMMENT 'centerRedState#中心阅读状态',
  `centerredtime` datetime DEFAULT NULL COMMENT 'centerRedTime#中心阅读时间',
  `centerreduser` int(11) DEFAULT NULL COMMENT 'centerRedUser#中心阅读人',
  `branchredstate` tinyint(4) DEFAULT NULL COMMENT 'branchRedState#网点阅读状态',
  `branchredtime` datetime DEFAULT NULL COMMENT 'branchRedTime#网点阅读时间',
  `branchreduser` int(11) DEFAULT NULL COMMENT 'branchRedUser#网点阅读人',
  `paydate` datetime DEFAULT NULL COMMENT 'payDate#交款日期#充值、提现的实际日期',
  PRIMARY KEY (`recordid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预付款台账';



-- 增加预付款类型字段
ALTER TABLE cl_advancepay.`fin_accountfeetype`	ADD COLUMN `advancepaytype` INT(11) NULL COMMENT 'advancepayType#预付款类型：1:货款预付款；2：结算预付款' AFTER `tenantid`;
ALTER TABLE cl_advancepay.`fin_advanceaccount`	ADD COLUMN `advancepaytype` INT(11) NULL COMMENT 'advancepayType#预付款类型：1:货款预付款；2：结算预付款' AFTER `remark`;
ALTER TABLE cl_advancepay.`fin_advancegeneralstage`	ADD COLUMN `advancepaytype` INT(11) NULL COMMENT 'advancepayType#预付款类型：1:货款预付款；2：结算预付款' AFTER `generalaction`;
ALTER TABLE cl_advancepay.`fin_advancerecord`	ADD COLUMN `advancepaytype` INT(11) NULL COMMENT 'advancepayType#预付款类型：1:货款预付款；2：结算预付款' AFTER `paydate`;

