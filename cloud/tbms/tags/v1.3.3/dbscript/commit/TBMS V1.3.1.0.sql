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



-- bug2188：解决了子单打印页面中无法查询出来导入的运单的bug
UPDATE wb_waybill SET createbranch = branchcode WHERE createbranch is null;
-- -------------------------------------------------------------------------------


-- 更正运单表branchcode字段的注释
ALTER TABLE `cl_tms`.`wb_waybill` 
CHANGE COLUMN `branchcode` `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#当前所在网点编号' ;
-- -------------------------------------------------------------------------------

-- Test  0812 1418
