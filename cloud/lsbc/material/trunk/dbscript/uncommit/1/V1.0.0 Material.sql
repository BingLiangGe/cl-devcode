use cl_material;



CREATE TABLE `cl_material`.`pub_material` (
  `materialid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'materialId#物料ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `materialcode` varchar(30) NOT NULL COMMENT 'materialCode#物料编码',
  `materialname` varchar(60) NOT NULL COMMENT 'materialName#物料名称',
  `supplier` varchar(60) DEFAULT NULL COMMENT 'supplier#供应商',
  `materialpackunitid` varchar(60) DEFAULT NULL COMMENT 'materialPackUnitId#包装#取ma_materialmaintainunit表的值',
  `perpacknum` int(11) DEFAULT NULL COMMENT 'perPackNum#每包数量',
  `purchaseprice` decimal(10,2) DEFAULT NULL COMMENT 'purchasePrice#采购单价#指:单个数量的采购单价',
  `safetystock` int(11) DEFAULT NULL COMMENT 'safetyStock#安全库存#指最小单位的数量',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态#可选值：1-启用；0-停用，默认启用',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `sellprice` decimal(10,2) DEFAULT NULL COMMENT 'sellPrice#销售单价#指:单个数量的销售单价',
  `materialtypeid` int(11) DEFAULT NULL COMMENT 'materialTypeId#物料种类#取pub_materaltype表的值',
  `materialunitid` int(11) DEFAULT NULL COMMENT 'materialUnitId#物料单位#取ma_materialmaintainunit表中的值',
  PRIMARY KEY (`materialid`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8 COMMENT='物料维护';


CREATE TABLE `cl_material`.`ma_materialapplication` (
  `applicationid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'applicationId#申购ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `applicationno` varchar(100) NOT NULL COMMENT 'applicationNo#申购单号',
  `materialid` int(11) NOT NULL COMMENT 'materialId#物料ID',
  `applypacks` int(11) NOT NULL COMMENT 'applyPacks#申购包数',
  `applyquantity` int(11) NOT NULL COMMENT 'applyQuantity#申购数量',
  `shouldpay` decimal(10,2) DEFAULT NULL COMMENT 'shouldPay#应付款',
  `paymethod` int(11) DEFAULT NULL COMMENT 'payMethod#付款方式#见基础资料支付方式ID',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `applybranch` varchar(30) NOT NULL COMMENT 'applyBranch#申购网点',
  `applicant` int(11) NOT NULL COMMENT 'applicant#申购人#用户ID',
  `applytime` datetime NOT NULL COMMENT 'applyTime#申购时间',
  `auditstate` tinyint(4) DEFAULT '0' COMMENT 'auditState#操作状态#可选值:0-未审核；1-已审核；2-审核取消；3-已作废',
  `auditor` int(11) DEFAULT NULL COMMENT 'auditor##操作人',
  `auditbranch` varchar(30) DEFAULT NULL COMMENT 'auditBranch#操作网点',
  `audittime` datetime DEFAULT NULL COMMENT 'auditTime#操作时间',
  `auditremark` varchar(200) DEFAULT NULL COMMENT 'auditRemark#操作原因',
  `releasestate` tinyint(4) DEFAULT '0' COMMENT 'releaseState#发放状态0:未发放，1:已发放',
  PRIMARY KEY (`applicationid`)
) ENGINE=InnoDB AUTO_INCREMENT=68 DEFAULT CHARSET=utf8 COMMENT='物料申购';


CREATE TABLE `cl_material`.`ma_materialreceipts` (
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
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8 COMMENT='物料入库单';


CREATE TABLE `cl_material`.`ma_materialrelease` (
  `releaseid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'releaseId#发放ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `applicationno` varchar(30) NOT NULL COMMENT 'applicationNo#申购单号',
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
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=utf8 COMMENT='物料发放表';


CREATE TABLE `cl_material`.`ma_materialstock` (
  `stockid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'stockId#库存ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#库存网点',
  `materialid` int(11) NOT NULL COMMENT 'materialId#物料ID',
  `materialtypeid` int(11) DEFAULT NULL COMMENT 'materialTypeId#物料种类ID',
  `materialpackunitid` int(11) DEFAULT NULL COMMENT 'materialPackUnitId#物料包装单位',
  `materialunitid` int(11) DEFAULT NULL COMMENT 'materialUnitId#物料单位ID',
  `quantity` int(11) NOT NULL COMMENT 'quantity#库存数量#最小单位的库存数量',
  `updatetime` datetime NOT NULL COMMENT 'updateTime#最后更新时间',
  `version` int(11) NOT NULL DEFAULT '0' COMMENT 'version#版本号#每次更新成功后加1',
  PRIMARY KEY (`stockid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=COMPACT COMMENT='物料库存表';



CREATE TABLE `cl_material`.`pub_materialpackunit` (
  `materialpackunitid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'materialPackUnitId#物料包装单位ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `materialpackunitcode` varchar(30) NOT NULL COMMENT 'materialPackUnitCode#物料包装单位编号',
  `materialpackunitname` varchar(60) NOT NULL COMMENT 'materialPackUnitName#物料包装单位名称',
  `settlementcenter` varchar(30) NOT NULL COMMENT 'settlementCenter#所属财务中心',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`materialpackunitid`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='物料包装单位表';


CREATE TABLE `cl_material`.`pub_materialtype` (
  `materialtypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'materialTypeId#物料种类ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `materialtypecode` varchar(30) NOT NULL COMMENT 'materialTypeCode#物料种类编号',
  `materialtypename` varchar(60) NOT NULL COMMENT 'materialTypeName#物料种类名称',
  `settlementcenter` varchar(30) NOT NULL COMMENT 'settlementCenter#所属财务中心',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`materialtypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='物料种类表';


CREATE TABLE `cl_material`.`pub_materialunit` (
  `materialunitid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'materialUnitId#物料单位ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `materialunitcode` varchar(30) NOT NULL COMMENT 'materialUnitCode#物料单位编号',
  `materialunitname` varchar(60) NOT NULL COMMENT 'materialUnitName#物料单位名称',
  `settlementcenter` varchar(30) NOT NULL COMMENT 'settlementCenter#所属财务中心',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`materialunitid`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='物料单位表';


-- 删除表中所属财务中心字段
ALTER TABLE cl_material.pub_materialunit DROP column settlementcenter;
ALTER TABLE cl_material.pub_materialpackunit DROP column settlementcenter;
ALTER TABLE cl_material.pub_materialtype DROP column settlementcenter;


 -- 删除库存表中单位等ID字段
ALTER TABLE cl_material.`ma_materialstock` DROP column `materialtypeid`,DROP column  `materialpackunitid`,DROP column  `materialunitid`;
