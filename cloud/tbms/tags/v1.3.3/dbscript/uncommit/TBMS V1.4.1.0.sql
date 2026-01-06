-- 三期前段时间已建的------------------------------

-- 开始创建物料、投诉的表----------------------------------------------------------
CREATE TABLE `cl_tms`.`ma_materialapplication` (
  `applicationid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'applicationId#申购ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `materialid` int(11) NOT NULL COMMENT 'materialId#物料ID',
  `applypacks` int(11) NOT NULL COMMENT 'applyPacks#申购包数',
  `applyquantity` int(11) NOT NULL COMMENT 'applyQuantity#申购数量',
  `paymethod` int(11) DEFAULT NULL COMMENT 'payMethod#付款方式#见基础资料支付方式ID',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `applybranch` varchar(30) NOT NULL COMMENT 'applyBranch#申购网点',
  `applicant` int(11) NOT NULL COMMENT 'applicant#申购人#用户ID',
  `applytime` datetime NOT NULL COMMENT 'applyTime#申购时间',
  `auditstate` tinyint(4) DEFAULT '0' COMMENT 'auditState#审核状态#可选值:0-未审核；1-已审核# 默认为0，审核与作废只能二选一，已审核时不能已作废；已作废时不能已审核',
  `auditbranch` varchar(30) DEFAULT NULL COMMENT 'auditBranch#审核网点',
  `auditor` int(11) DEFAULT NULL COMMENT 'auditor#审核人',
  `audittime` datetime DEFAULT NULL COMMENT 'auditTime#审核时间',
  `cancelstate` tinyint(4) DEFAULT '0' COMMENT 'cancelState#作废状态:0-未作废，1-已作废# 默认为0，审核与作废只能二选一，已审核时不能已作废；已作废时不能已审核',
  `cancelbranch` varchar(30) DEFAULT NULL COMMENT 'cancelBranch#作废网点',
  `cancelpeople` int(11) DEFAULT NULL COMMENT 'cancelPeople#作废人',
  `canceltime` datetime DEFAULT NULL COMMENT 'cancelTime#作废时间',
  PRIMARY KEY (`applicationid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='物料申购';


CREATE TABLE `cl_tms`.`ma_materialreceipts` (
  `receiptsid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'receiptsId#入库ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `receiptsno` varchar(30) NOT NULL COMMENT 'receiptsNo#入库序号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#入库网点',
  `receiptdate` datetime NOT NULL COMMENT 'receiptDate#进货日期',
  `materialid` int(11) NOT NULL COMMENT 'materialId#物料ID',
  `packquantity` int(11) DEFAULT NULL COMMENT 'packQuantity#包装数',
  `quantity` int(11) NOT NULL COMMENT 'quantity#实际数量',
  `needpay` decimal(10,2) DEFAULT NULL COMMENT 'needPay#应付款',
  `supplier` varchar(60) DEFAULT NULL COMMENT 'supplier#供应商',
  `paystate` tinyint(4) NOT NULL COMMENT 'payState#付款状态#可选值:1-已付款； 0-未付款',
  `startno` varchar(30) DEFAULT NULL COMMENT 'startNo#起始单号',
  `endno` varchar(30) DEFAULT NULL COMMENT 'endNo#终止单号',
  `operator` int(11) NOT NULL COMMENT 'operator#操作人#用户ID',
  `operatebranch` varchar(30) NOT NULL COMMENT 'operateBranch#操作网点',
  `operatetime` datetime NOT NULL COMMENT 'operateTime#操作时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`receiptsid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='物料入库单';


CREATE TABLE `cl_tms`.`ma_materialrelease` (
  `releaseid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'releaseId#发放ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `releaseno` varchar(30) NOT NULL COMMENT 'releaseNo#发放序号',
  `releasedate` datetime NOT NULL COMMENT 'releaseDate#发放日期',
  `materialid` int(11) NOT NULL COMMENT 'materialId#物料ID',
  `useofbranch` varchar(30) NOT NULL COMMENT 'useOfBranch#使用网点',
  `packs` int(11) DEFAULT NULL COMMENT 'packs#包装数',
  `quantity` int(11) NOT NULL COMMENT 'quantity#实际数量',
  `needreceive` decimal(10,2) DEFAULT NULL COMMENT 'needReceive#应收款',
  `receivestate` tinyint(4) DEFAULT NULL COMMENT 'receiveState#收款状态#可选值:1-已收款；  0-未收款   ',
  `startno` varchar(30) DEFAULT NULL COMMENT 'startNo#起始单号',
  `endno` varchar(30) DEFAULT NULL COMMENT 'endNo#终止单号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `checkexisting` tinyint(4) DEFAULT NULL COMMENT 'checkExisting#检查是否入库',
  `operator` int(11) NOT NULL COMMENT 'operator#操作人#用户ID',
  `operatebranch` varchar(30) NOT NULL COMMENT 'operateBranch#操作网点',
  `operatetime` datetime NOT NULL COMMENT 'operateTime#操作时间',
  PRIMARY KEY (`releaseid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='物料发放表';


CREATE TABLE `cl_tms`.`ma_materialstock` (
  `stockid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'stockId#库存ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#库存网点',
  `materialid` int(11) NOT NULL COMMENT 'materialId#物料ID',
  `quantity` int(11) NOT NULL COMMENT 'quantity#库存数量#最小单位的库存数量',
  `updatetime` datetime NOT NULL COMMENT 'updateTime#最后更新时间',
  `version` int(11) NOT NULL DEFAULT '0' COMMENT 'version#版本号#每次更新成功后加1',
  PRIMARY KEY (`stockid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='物料库存表';


CREATE TABLE `cl_tms`.`pub_complainttype` (
  `typeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'typeId#投诉类型ID#自增长主键',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `typecode` varchar(30) NOT NULL COMMENT 'typeCode#类型编号',
  `typename` varchar(60) NOT NULL COMMENT 'typeName#类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`typeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='投诉类型表';


CREATE TABLE `cl_tms`.`pub_material` (
  `materialid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'materialId#物料ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `materialcode` varchar(30) NOT NULL COMMENT 'materialCode#物料编码',
  `materialname` varchar(60) NOT NULL COMMENT 'materialName#物料名称',
  `supplier` varchar(60) DEFAULT NULL COMMENT 'supplier#供应商',
  `packagetype` varchar(60) DEFAULT NULL COMMENT 'packageType#包装',
  `perpack` int(11) DEFAULT NULL COMMENT 'perPack#每包数量',
  `price` decimal(10,2) DEFAULT NULL COMMENT 'price#单价#指:单个数量的单价',
  `safetystock` int(11) DEFAULT NULL COMMENT 'safetyStock#安全库存#指最小单位的数量',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态#可选值：1-启用；0-停用，默认启用',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`materialid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='物料维护';


CREATE TABLE `cl_tms`.`wb_complaintreply` (
  `replyid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'replyId#投诉ID#自增长主键',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `complaintid` int(11) NOT NULL COMMENT 'complaintId#投诉ID',
  `replyer` int(11) NOT NULL COMMENT 'replyer#回复人',
  `replybranchcode` varchar(30) NOT NULL COMMENT 'replyBranchCode#回复网点编号',
  `replytime` datetime NOT NULL COMMENT 'replyTime#回复时间',
  `replycontent` varchar(500) NOT NULL COMMENT 'replyContent#回复内容',
  PRIMARY KEY (`replyid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='投诉回复表';


CREATE TABLE `cl_tms`.`wb_complaints` (
  `complaintid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'complaintId#投诉ID#自增长主键',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `complaintno` varchar(30) NOT NULL COMMENT 'complaintNo#投诉流水号',
  `complaintbranch` varchar(30) NOT NULL COMMENT 'complaintBranch#投诉网点',
  `complainter` int(11) NOT NULL COMMENT 'complainter#投诉人',
  `contactsphone` varchar(60) NOT NULL COMMENT 'contactsPhone#联系电话',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#投诉单号',
  `complainttype` int(11) NOT NULL COMMENT 'complaintType#投诉类型#投诉类型ID即typeid',
  `complaintedbranch` varchar(30) NOT NULL COMMENT 'complaintedBranch#被投诉网点',
  `complaintedpeople` varchar(30) DEFAULT NULL COMMENT 'complaintedPeople#被投诉人',
  `claimamount` decimal(10,2) DEFAULT NULL COMMENT 'claimAmount#索赔金额',
  `payforamount` decimal(10,2) DEFAULT NULL COMMENT 'payforAmount#赔偿金额',
  `complaintcontent` varchar(500) NOT NULL COMMENT 'complaintContent#投诉内容',
  `complainttime` datetime DEFAULT NULL COMMENT 'complaintTime#投诉时间',
  `handler` int(11) DEFAULT NULL COMMENT 'handler#中心处理人',
  `handletime` datetime DEFAULT NULL COMMENT 'handleTime#中心处理时间',
  `handlebranch` varchar(30) DEFAULT NULL COMMENT 'handleBranch#中心处理网点',
  `handleresult` varchar(500) DEFAULT NULL COMMENT 'handleResult#中心调查结果',
  `auditstate` tinyint(3) DEFAULT '0' COMMENT 'auditState#审批状态#可选值： 0-未处理 1-已处理； 2-已审批 ',
  `auditor` int(11) DEFAULT NULL COMMENT 'auditor#审批人',
  `auditbranch` varchar(30) DEFAULT NULL COMMENT 'auditBranch#审批网点',
  `audittime` datetime DEFAULT NULL COMMENT 'auditTime#审批时间',
  PRIMARY KEY (`complaintid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='投诉表';
-- 结束创建物料、投诉的表----------------------------------------------------------








-- V 1.4.1.0----------------------------------------------------------------------------------------------

-- 创建预付款账户、预付款台账两张表-----------------------------------------------------------------------------
CREATE TABLE `cl_tms`.`fin_accountsheet` (
  `sheetid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'sheetId#对账单ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `sheetno` varchar(30) NOT NULL COMMENT 'sheetNo#账单编号',
  `sheetstate` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'sheetSate#0:未批带 1：已批带 2：批带后修改',
  `createtime` datetime NOT NULL COMMENT 'createTime#账单时间',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#当前所在网点',
  `center` varchar(30) NOT NULL COMMENT 'center#当前所在网点中心',
  `customerorderno` varchar(30) DEFAULT NULL COMMENT 'customerOrderNo#客户订单编号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `waybillcreatetime` datetime DEFAULT NULL COMMENT 'waybillCreateTime#运单创建时间',
  `senderbranch` varchar(30) DEFAULT NULL COMMENT 'senderBranch#寄件网点编号',
  `receiverdestination` varchar(30) DEFAULT NULL COMMENT 'receiverDestination#目的地编号',
  `receiverbranch` varchar(30) DEFAULT NULL COMMENT 'receiverBranch#目的网点',
  `quantity` int(11) DEFAULT NULL COMMENT 'quantity#件数',
  `weight` decimal(10,2) DEFAULT NULL COMMENT 'weight#重量',
  `volume` decimal(10,2) DEFAULT NULL COMMENT 'volume#体积',
  `pickupmethodid` int(11) DEFAULT NULL COMMENT 'pickupMethodId#收货方式ID',
  `shippingmethodid` int(11) DEFAULT NULL COMMENT 'shippingMethodId#送货方式ID',
  `transporttypeid` int(11) DEFAULT NULL COMMENT 'transportTypeId#运输类型ID',
  `totalfreight` decimal(10,2) DEFAULT '0.00' COMMENT 'totalFreight#总运费#运单明细表的运费总和',
  `goodspayment` decimal(10,2) DEFAULT NULL COMMENT 'goodsPayment#代收货款',
  `collectamount` decimal(10,2) DEFAULT NULL COMMENT 'collectAmount#到付款',
  `prepaidpaymethod` int(11) DEFAULT NULL COMMENT 'prepaidPayMethod#支付方式ID#基础资料维护的支付方式',
  `backbillremark` varchar(200) DEFAULT NULL COMMENT 'backBillRemark#回单备注##回单状态为1未回单时有效，记录回单类型及特殊要求',
  `presitecode` varchar(30) DEFAULT NULL COMMENT 'preSiteCode#上一站',
  `presitecenter` varchar(30) DEFAULT NULL COMMENT 'preSiteCenter#上一站财务中心',
  `nextsitecode` varchar(30) DEFAULT NULL COMMENT 'nextSiteCode#下一站',
  `nextsiteCenter` varchar(30) DEFAULT NULL COMMENT 'nextSiteCenter#下一站财务中心',
  `artransferfee` decimal(10,2) DEFAULT NULL COMMENT 'arTransferFee#应收中转费',
  `arcollectfee` decimal(10,2) DEFAULT NULL COMMENT 'arCollectFee#应收到付手续费',
  `argoodspaymentfee` decimal(10,2) DEFAULT NULL COMMENT 'arGoodsPaymentFee#应收货款手续费',
  `arotherfee` decimal(10,2) DEFAULT NULL COMMENT 'arOtherFee#其他应收费',
  `apdeliveryfee` decimal(10,2) DEFAULT NULL COMMENT 'apDeliveryFee#应付派件费',
  `apcollectfee` decimal(10,2) DEFAULT NULL COMMENT 'apCollectFee#应付到付手续费',
  `apgoodspaymentfee` decimal(10,2) DEFAULT NULL COMMENT 'apGoodsPaymentFee#应付货款手续费',
  `apotherfee` decimal(10,2) DEFAULT NULL COMMENT 'apOtherFee#其他应付费',
  `signstate` tinyint(4) DEFAULT NULL COMMENT 'signState#签收状态#可选值：0-未签收 1-已签收',
  `signbranch` varchar(30) DEFAULT NULL COMMENT 'signBranch#签收网点',
  `signdate` datetime DEFAULT NULL COMMENT 'signDate#签收时间',
  `lastmodifier` int(11) DEFAULT NULL COMMENT 'lastModifier#最后修改人',
  `lastmodifytime` datetime DEFAULT NULL COMMENT 'lastModifyTime#最后修改时间',
  `lastmodifybranch` varchar(30) DEFAULT NULL COMMENT 'lastModifyTime#最后修改网点',
  `confirmstate` tinyint(2) NOT NULL DEFAULT '0' COMMENT 'confirmState#确认状态 0：未确认 1：已确认',
  `confirmer` int(11) DEFAULT NULL COMMENT 'comfirmer#确认人',
  `confirmtime` datetime DEFAULT NULL COMMENT 'confirmTime#确认时间',
  `manual` tinyint(4) DEFAULT NULL COMMENT 'manual#手工算费#可选值：1-已手工算费；0-未手工算费',
  `datafrom` varchar(45) DEFAULT NULL COMMENT 'dataFrom#来源#记录账单产生的环节，包括：录单、中心到货、签收',
  `calfeemode` int(11) DEFAULT NULL COMMENT 'calFeeMode#计费方式',
  `scanner` int(11) DEFAULT NULL COMMENT 'scanner#扫描人',
  PRIMARY KEY (`sheetid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='对账单';


CREATE TABLE `cl_tms`.`fin_advanceaccount` (
  `accountid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'accountId#账户编号#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `center` varchar(30) NOT NULL COMMENT 'center#财务中心',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点',
  `currentbalance` decimal(10,2) NOT NULL COMMENT 'currentBalance#当前余额（元）',
  `alertbalance` decimal(10,2) NOT NULL COMMENT 'alertBalance#警戒金额（元）',
  `closesysamount` decimal(10,2) DEFAULT NULL COMMENT 'closeSysAmount#关闭系统金额（元）',
  `starttime` datetime NOT NULL COMMENT 'startTime#启用时间',
  `accountstate` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'accountState#账户状态#可选值：1-启用；0-停用. 默认为1 ',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`accountid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预付款账户';


CREATE TABLE `cl_tms`.`fin_advancerecord` (
  `recordid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'recordId#流水号#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bookdate` datetime NOT NULL COMMENT 'bookDate#产生日期',
  `senddate` datetime DEFAULT NULL COMMENT 'sendDate#寄件日期',
  `waybillno` varchar(30) NULL COMMENT 'waybillNo#运单号',
  `center` varchar(30) NOT NULL COMMENT 'center#财务中心',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点',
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
  `paydate` DATETIME DEFAULT NULL COMMENT 'payDate#交款日期#充值、提现的实际日期',
  PRIMARY KEY (`recordid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预付款台账';
--------------------------------------------------------------------------------------------------------------------

