/*
Navicat MySQL Data Transfer

Source Server         : testdb-w.chenlaisoft.sz
Source Server Version : 50622
Source Host           : testdb-w.chenlaisoft.sz:4200
Source Database       : cl_wms

Target Server Type    : MYSQL
Target Server Version : 50622
File Encoding         : 65001

Date: 2015-11-16 16:58:43
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for fin_feelist
-- ----------------------------
DROP TABLE IF EXISTS `fin_feelist`;
CREATE TABLE `fin_feelist` (
  `customerid` int(11) NOT NULL COMMENT 'customerId#所属客户id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#所属租户',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `feeid` int(11) NOT NULL COMMENT 'feeId#费用#数据来自pub_fee表',
  `amount` decimal(10,2) NOT NULL COMMENT 'amount#金额',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#登记人',
  `operatortime` datetime NOT NULL COMMENT 'operatorTime#登记时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='财务费用登记';

-- ----------------------------
-- Table structure for in_allocation
-- ----------------------------
DROP TABLE IF EXISTS `in_allocation`;
CREATE TABLE `in_allocation` (
  `allocationid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'allocationId#库位分配id',
  `allocationcode` varchar(30) NOT NULL COMMENT 'allocationCode#库位分配编码',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) NOT NULL COMMENT 'customerId#委托客户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#入库订单id',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#操作员',
  `operatetime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'operateTime#操作时间',
  PRIMARY KEY (`allocationid`),
  KEY `allocationid_idx` (`orderid`),
  CONSTRAINT `allocationid` FOREIGN KEY (`orderid`) REFERENCES `in_stockinorder` (`orderid`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8 COMMENT='库位分配表';

-- ----------------------------
-- Table structure for in_allocationdetail
-- ----------------------------
DROP TABLE IF EXISTS `in_allocationdetail`;
CREATE TABLE `in_allocationdetail` (
  `allocationdetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'allocationDetailId#库位分配明细id',
  `allocationid` int(11) NOT NULL COMMENT 'allocationId#库位分配id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) NOT NULL COMMENT 'customerId#委托客户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#入库订单id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `warehousecode` varchar(50) NOT NULL COMMENT 'warehouseCode#库位编号',
  `seqno` int(11) NOT NULL COMMENT 'seqNo#排序号',
  `quantity` int(11) NOT NULL COMMENT 'quantity#分配数量',
  PRIMARY KEY (`allocationdetailid`)
) ENGINE=InnoDB AUTO_INCREMENT=661 DEFAULT CHARSET=utf8 COMMENT='库位分配明细表';

-- ----------------------------
-- Table structure for in_ngscan
-- ----------------------------
DROP TABLE IF EXISTS `in_ngscan`;
CREATE TABLE `in_ngscan` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#所属租户id',
  `orderid` int(11) DEFAULT NULL COMMENT 'orderId#入库订单id',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#所属客户',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `goodsid` int(11) DEFAULT NULL COMMENT 'goodsId#货物id',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间',
  `operatorid` int(11) DEFAULT NULL COMMENT 'operatorId#操作员',
  `issuecode` varchar(10) NOT NULL COMMENT 'issuecode#问题编码'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='不合格扫描';

-- ----------------------------
-- Table structure for in_prestockinscan
-- ----------------------------
DROP TABLE IF EXISTS `in_prestockinscan`;
CREATE TABLE `in_prestockinscan` (
  `orderid` int(11) NOT NULL COMMENT 'orderId#订单Id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#客户id',
  `quantity` int(11) NOT NULL DEFAULT '1' COMMENT 'quantity#收货数量',
  `deviceno` varchar(30) NOT NULL COMMENT 'deviceNo#设备编号#用于记录扫描时的设备编号',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `operatorid` int(11) DEFAULT NULL COMMENT 'operatorId#操作员id',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间、界面显示到货时间',
  UNIQUE KEY `tenant_goods_UNIQUE` (`tenantid`,`orderid`,`goodsno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='收货扫描表，根据订单收取货物到暂存区';

-- ----------------------------
-- Table structure for in_stockinorder
-- ----------------------------
DROP TABLE IF EXISTS `in_stockinorder`;
CREATE TABLE `in_stockinorder` (
  `orderid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'orderId#订单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ordercode` varchar(50) NOT NULL COMMENT 'orderCode#订单编码#通过单号规则产生',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) NOT NULL COMMENT 'customerId#客户id',
  `orderdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'orderDate#订单日期',
  `chargemode` int(11) DEFAULT NULL COMMENT 'chargeMode#计费方式#1-标准计费，2-指定计费；',
  `pickup` int(1) NOT NULL DEFAULT '0' COMMENT 'pickup#上门取货:1-是，0-否',
  `pickupaddress` varchar(200) DEFAULT NULL COMMENT 'pickupAddress#取货地址',
  `sales` varchar(45) DEFAULT NULL COMMENT 'sales#业务员#值来自pub_staff',
  `totalquantity` int(11) DEFAULT NULL COMMENT 'totalQuantity#总件数',
  `totalvolume` decimal(10,2) DEFAULT NULL COMMENT 'totalVolume#总体积',
  `unstockqty` int(11) NOT NULL COMMENT 'unStockQty#未分配数',
  `state` int(11) DEFAULT NULL COMMENT 'state#状态#可选值：1-制单, 2-确认, 3-到货, 4-收货中, 5-已收货, 6-入库中, 7-完成',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#操作员Id',
  `operatetime` datetime DEFAULT CURRENT_TIMESTAMP COMMENT 'operateTime#系统操作时间、界面显示下单时间',
  `arrivingtime` datetime NOT NULL COMMENT 'arrivingTime#预到时间',
  `contactor` varchar(50) DEFAULT NULL COMMENT 'contactor#联系人',
  `contacttel` char(20) DEFAULT NULL COMMENT 'contactTel#联系电话',
  `ordersource` int(5) DEFAULT NULL COMMENT 'orderSource#订单来源#1-WEB, 2-APP',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `arrivedtime` datetime DEFAULT NULL COMMENT 'arrivedTime#实际到货时间',
  PRIMARY KEY (`orderid`)
) ENGINE=InnoDB AUTO_INCREMENT=628 DEFAULT CHARSET=utf8 COMMENT='入库订单表';

-- ----------------------------
-- Table structure for in_stockinordergoods
-- ----------------------------
DROP TABLE IF EXISTS `in_stockinordergoods`;
CREATE TABLE `in_stockinordergoods` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ordergoodsid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'orderGoodsId#入库订单货物id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#入库订单id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `quantity` int(11) NOT NULL COMMENT 'quantity#货物数量',
  `lotno` varchar(14) DEFAULT NULL COMMENT 'lotNo#批次号#',
  `packagetypeid` int(11) NOT NULL COMMENT 'packageTypeId#包装类型ID',
  PRIMARY KEY (`ordergoodsid`),
  KEY `stockinorderid_idx` (`orderid`),
  CONSTRAINT `stockinorderid` FOREIGN KEY (`orderid`) REFERENCES `in_stockinorder` (`orderid`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=949 DEFAULT CHARSET=utf8 COMMENT='入库明细表';

-- ----------------------------
-- Table structure for in_stockinscan
-- ----------------------------
DROP TABLE IF EXISTS `in_stockinscan`;
CREATE TABLE `in_stockinscan` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#客户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#入库订单Id',
  `warehousecode` varchar(30) NOT NULL COMMENT 'warehouseCode#仓位编码',
  `goodsid` int(11) DEFAULT NULL COMMENT 'goodsId#货物id',
  `seqno` varchar(45) DEFAULT NULL COMMENT 'seqNo#顺序号#扫描时由下往上扫描的顺序号，每一个仓位都是从1开始编码',
  `quantity` int(11) DEFAULT '1' COMMENT 'quantity#货物数量#根据目前的扫描规则，数量恒定为1',
  `deviceno` varchar(30) NOT NULL COMMENT 'deviceNo#设备编号#用于记录扫描时的设备编号',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `operatorid` int(11) DEFAULT NULL,
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间，界面对应上架时间',
  PRIMARY KEY (`tenantid`,`branchcode`,`warehousecode`,`goodsno`),
  UNIQUE KEY `tenant_goods_UNIQUE` (`tenantid`,`orderid`,`goodsno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='上架扫描表';

-- ----------------------------
-- Table structure for in_stockup
-- ----------------------------
DROP TABLE IF EXISTS `in_stockup`;
CREATE TABLE `in_stockup` (
  `stockupid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'stockupId#上架清单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  `stockupcode` varchar(50) NOT NULL COMMENT 'stockupCode#上架清单编号',
  `stockupdate` datetime DEFAULT NULL COMMENT 'stockupDate#下单日期',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#操作员编号',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间',
  PRIMARY KEY (`stockupid`)
) ENGINE=InnoDB AUTO_INCREMENT=41 DEFAULT CHARSET=utf8 COMMENT='上架清单，上架清单由入货订单产生，一张上架单可对应多张入货订单，也可多张上架单对应一张入货单';

-- ----------------------------
-- Table structure for in_stockupdetail
-- ----------------------------
DROP TABLE IF EXISTS `in_stockupdetail`;
CREATE TABLE `in_stockupdetail` (
  `stockupid` int(11) NOT NULL COMMENT 'stockupId#上架订单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#入库订单id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `warehousecode` varchar(50) DEFAULT NULL COMMENT 'warehouseCode#仓库编码',
  `seqno` int(11) DEFAULT NULL COMMENT 'seqNo#顺序号',
  `quantity` int(11) DEFAULT NULL COMMENT 'quantity#上架数量',
  `stockdetailid` int(11) NOT NULL COMMENT 'stockdetailId#库存明细id'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='上架明细表';

-- ----------------------------
-- Table structure for in_stockuporder
-- ----------------------------
DROP TABLE IF EXISTS `in_stockuporder`;
CREATE TABLE `in_stockuporder` (
  `stockupid` int(11) NOT NULL COMMENT 'stockupId#上架清单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#入库订单id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `quantity` int(11) NOT NULL COMMENT 'quantity#上架数量',
  PRIMARY KEY (`stockupid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='上架对应的入货订单表';

-- ----------------------------
-- Table structure for out_delivery
-- ----------------------------
DROP TABLE IF EXISTS `out_delivery`;
CREATE TABLE `out_delivery` (
  `sendorderid` int(15) NOT NULL AUTO_INCREMENT COMMENT 'sendOrderId#送货单号',
  `sendordercode` varchar(30) NOT NULL COMMENT 'sendOrderCode#送货订单编号',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户Id',
  `orderid` int(14) DEFAULT NULL COMMENT 'orderId#出库订单id',
  `customerid` int(11) NOT NULL COMMENT 'customerId#客户id，界面显示货主名称',
  `sendcompany` varchar(50) NOT NULL COMMENT 'sendCompany#送货公司',
  `contactor` varchar(30) NOT NULL COMMENT 'contactor#联系人，界面为收货人',
  `contactorphone` varchar(20) NOT NULL COMMENT 'contactorPhone#联系电话，界面为收货人电话',
  `sendcompanyorderid` char(50) DEFAULT NULL COMMENT 'sendCompanyOrderId#送货公司单号',
  `sendaddress` varchar(200) DEFAULT NULL COMMENT 'sendAddress#送货地址',
  `receiverid` int(11) DEFAULT NULL COMMENT 'receiverId#收货客户id',
  `receivername` varchar(100) NOT NULL COMMENT 'receiverName#收货客户名称',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#操作员',
  `operatetime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'operateTime#操作时间',
  `remark` varchar(200) DEFAULT NULL,
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `receivercompany` varchar(200) NOT NULL COMMENT 'receiverCompany#收货公司',
  `sendername` varchar(200) DEFAULT NULL COMMENT 'senderName#送货人',
  `sendertel` varchar(20) DEFAULT NULL COMMENT 'senderTel#送货人电话',
  `sendfee` decimal(10,2) DEFAULT NULL COMMENT 'sendFee#送货费用',
  PRIMARY KEY (`sendorderid`),
  KEY `orderid_idx` (`orderid`),
  CONSTRAINT `orderid` FOREIGN KEY (`orderid`) REFERENCES `out_stockoutorder` (`orderid`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=86 DEFAULT CHARSET=utf8 COMMENT='送货表';

-- ----------------------------
-- Table structure for out_packscan
-- ----------------------------
DROP TABLE IF EXISTS `out_packscan`;
CREATE TABLE `out_packscan` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户Id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#出库订单id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `cartonno` varchar(30) NOT NULL COMMENT 'cartonNo#箱号',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物ID',
  `deviceno` varchar(30) NOT NULL COMMENT 'deviceNo#设备编号',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#操作员id',
  `operatetime` datetime NOT NULL COMMENT 'operateTime#操作时间',
  UNIQUE KEY `tenant_goods_UNIQUE` (`tenantid`,`orderid`,`cartonno`,`goodsno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='装箱扫描表';

-- ----------------------------
-- Table structure for out_picklist
-- ----------------------------
DROP TABLE IF EXISTS `out_picklist`;
CREATE TABLE `out_picklist` (
  `picklistid` int(15) NOT NULL AUTO_INCREMENT COMMENT 'pickListId#拣货单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  `picklistcode` varchar(50) NOT NULL COMMENT 'pickListCode#拣货单编号',
  `pickupdate` datetime DEFAULT NULL COMMENT 'pickUpDate#下单日期',
  `operatorid` int(11) NOT NULL COMMENT 'operator#操作员',
  `operatetime` datetime DEFAULT CURRENT_TIMESTAMP COMMENT 'operateTime#操作时间',
  PRIMARY KEY (`picklistid`)
) ENGINE=InnoDB AUTO_INCREMENT=190 DEFAULT CHARSET=utf8 COMMENT='拣货清单，拣货清单由出货订单产生，一张拣货单可对应多张出货订单，也可多张拣货单对应一张出货单';

-- ----------------------------
-- Table structure for out_picklistdetail
-- ----------------------------
DROP TABLE IF EXISTS `out_picklistdetail`;
CREATE TABLE `out_picklistdetail` (
  `picklistid` int(11) NOT NULL COMMENT 'pickListId#拣货单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `stockdetailid` int(11) NOT NULL COMMENT 'stockDetailId#库存明细id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#出库订单号',
  `goodsid` int(11) DEFAULT NULL COMMENT 'goodsId#货物id',
  `warehousecode` varchar(50) DEFAULT NULL COMMENT 'warehouseCode#仓库编号',
  `seqno` int(11) DEFAULT NULL COMMENT 'seqNo#顺序号',
  `quantity` int(11) DEFAULT '1' COMMENT 'quantity#拣货数量',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `ngmark` int(1) NOT NULL COMMENT 'ngMark#不合格标识#1-合格, 2-不合格',
  `pickseqno` int(15) NOT NULL COMMENT 'pickSeqno#拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='拣货明细表';

-- ----------------------------
-- Table structure for out_picklistorder
-- ----------------------------
DROP TABLE IF EXISTS `out_picklistorder`;
CREATE TABLE `out_picklistorder` (
  `picklistid` int(11) NOT NULL COMMENT 'pickListId#拣货单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#订单id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `quantity` int(11) NOT NULL COMMENT 'quantity#拣货数量',
  PRIMARY KEY (`picklistid`),
  CONSTRAINT `picklist_order_id` FOREIGN KEY (`picklistid`) REFERENCES `out_picklist` (`picklistid`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='拣货对应的出货订单表';

-- ----------------------------
-- Table structure for out_pickupscan
-- ----------------------------
DROP TABLE IF EXISTS `out_pickupscan`;
CREATE TABLE `out_pickupscan` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `picklistid` int(11) NOT NULL COMMENT 'picklistId#拣货订单id',
  `picklistcode` varchar(50) NOT NULL COMMENT 'picklistCode#拣货单编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `warehousecode` varchar(50) NOT NULL COMMENT 'warehouseCode#库位编号',
  `seqno` int(11) DEFAULT NULL COMMENT 'seqNo#顺序号',
  `quantity` int(11) DEFAULT '1' COMMENT 'quantity#拣货数量',
  `deviceno` varchar(30) NOT NULL COMMENT 'deviceNo#设备编号#用于记录扫描时的设备编号',
  `operatorid` int(11) NOT NULL COMMENT 'operator#操作员',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `orderid` int(11) NOT NULL COMMENT 'orderId#订单id',
  UNIQUE KEY `tenan_goodsno_UNIQUE` (`tenantid`,`picklistcode`,`goodsno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='拣货扫描表';

-- ----------------------------
-- Table structure for out_stockoutorder
-- ----------------------------
DROP TABLE IF EXISTS `out_stockoutorder`;
CREATE TABLE `out_stockoutorder` (
  `orderid` int(14) NOT NULL AUTO_INCREMENT COMMENT 'orderId#订单id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ordercode` varchar(50) NOT NULL COMMENT 'orderCode#订单编号',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) NOT NULL COMMENT 'customerId#客户id',
  `receiverid` int(11) DEFAULT NULL COMMENT 'receiverId#收货客户id',
  `receivername` varchar(100) NOT NULL COMMENT 'receiverName#收货客户名称',
  `orderdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'orderDate#订单日期',
  `operatorid` int(11) NOT NULL COMMENT 'operator#操作员',
  `operatetime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'operateTime#操作时间',
  `sendaddress` varchar(200) DEFAULT NULL COMMENT 'sendAddress#送货地址',
  `totalquantity` int(11) DEFAULT NULL COMMENT 'totalQuantity#总件数',
  `totalvolume` decimal(10,2) DEFAULT NULL COMMENT 'totalVolume#总体积',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `contactorphone` varchar(20) DEFAULT NULL COMMENT 'contactorPhone#联系电话',
  `deliverytime` datetime DEFAULT NULL COMMENT 'deliveryTime#送货时间',
  `ordersource` int(1) DEFAULT '1' COMMENT 'orderSource#订单来源#1-WEB, 2-app',
  `receivetime` datetime NOT NULL COMMENT 'receiveTime#要求到货时间',
  `state` int(11) DEFAULT NULL COMMENT 'state#状态#可选值：1-制单, 2-确认, 3-拣货中, 4-已拣货, 5-出库, 6-已取消',
  `remark` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`orderid`)
) ENGINE=InnoDB AUTO_INCREMENT=254 DEFAULT CHARSET=utf8 COMMENT='出库订单表';

-- ----------------------------
-- Table structure for out_stockoutordergoods
-- ----------------------------
DROP TABLE IF EXISTS `out_stockoutordergoods`;
CREATE TABLE `out_stockoutordergoods` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#出货订单id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `lotno` varchar(50) DEFAULT NULL COMMENT 'lotNo#批次号',
  `quantity` int(14) NOT NULL COMMENT 'quantity#出货数量',
  `packagetypeid` int(11) NOT NULL COMMENT 'packageTypeId#包装类型ID',
  PRIMARY KEY (`orderid`,`tenantid`,`goodsid`),
  CONSTRAINT `FK_stockoutgoods` FOREIGN KEY (`orderid`) REFERENCES `out_stockoutorder` (`orderid`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='出货商品明细表';

-- ----------------------------
-- Table structure for out_stockoutscan
-- ----------------------------
DROP TABLE IF EXISTS `out_stockoutscan`;
CREATE TABLE `out_stockoutscan` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `orderid` int(11) NOT NULL COMMENT 'orderId#出货订单id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `lotno` varchar(50) NOT NULL COMMENT 'lotNo#批次号',
  `quantity` int(11) NOT NULL COMMENT 'quantity#出货数量',
  `deviceno` varchar(30) NOT NULL COMMENT 'deviceNo#设备编号#用于记录扫描时的设备编号',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间',
  `operatorid` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='出货扫描表';

-- ----------------------------
-- Table structure for pub_fee
-- ----------------------------
DROP TABLE IF EXISTS `pub_fee`;
CREATE TABLE `pub_fee` (
  `feeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'feeId#费用ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `feecode` varchar(14) NOT NULL COMMENT 'feeCode#费用编号',
  `feename` varchar(60) NOT NULL COMMENT 'feeName#费用名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'isEnabled#是否启用#可选值:1-已启用；0-未启用',
  PRIMARY KEY (`feeid`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8 COMMENT='费用定义（中心）';

-- ----------------------------
-- Table structure for pub_goods
-- ----------------------------
DROP TABLE IF EXISTS `pub_goods`;
CREATE TABLE `pub_goods` (
  `goodsid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'goodsId#货物ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `goodscode` varchar(14) NOT NULL COMMENT 'goodsCode#货物代码#条形码也是这个',
  `goodsname` varchar(200) NOT NULL COMMENT 'goodsName#货物名称',
  `goodstypeid` int(11) NOT NULL COMMENT 'goodsTypeId#货物类型',
  `packagetypeid` int(11) NOT NULL COMMENT 'packageTypeId#包装类型',
  `customerid` int(11) NOT NULL COMMENT 'customerCode#所属客户',
  `unitweight` decimal(10,2) DEFAULT NULL COMMENT 'unitWeight#单件重量(kg)',
  `length` decimal(10,2) DEFAULT NULL COMMENT 'length#长',
  `width` decimal(10,2) DEFAULT NULL COMMENT 'widht#宽',
  `height` decimal(10,2) DEFAULT NULL COMMENT 'height#高',
  `unitvolume` decimal(10,2) DEFAULT NULL COMMENT 'unitVolume#单件体积(m³)',
  `suppliername` varchar(60) NOT NULL COMMENT 'supplierName#供应商名称',
  `ext1` varchar(50) DEFAULT NULL COMMENT 'ext1#根据货物类型产生的属性值',
  `ext2` varchar(50) DEFAULT NULL COMMENT 'ext2#根据货物类型产生的属性值',
  `ext3` varchar(50) DEFAULT NULL COMMENT 'ext3#根据货物类型产生的属性值',
  `ext4` varchar(50) DEFAULT NULL COMMENT 'ext4#根据货物类型产生的属性值',
  `ext5` varchar(50) DEFAULT NULL COMMENT 'ext5#根据货物类型产生的属性值',
  `ext6` varchar(50) DEFAULT NULL COMMENT 'ext6#根据货物类型产生的属性值',
  `ext7` varchar(50) DEFAULT NULL COMMENT 'ext7#根据货物类型产生的属性值',
  `ext8` varchar(50) DEFAULT NULL COMMENT 'ext8#根据货物类型产生的属性值',
  `ext9` varchar(50) DEFAULT NULL COMMENT 'ext9#根据货物类型产生的属性值',
  `ext10` varchar(50) DEFAULT NULL COMMENT 'ext10#根据货物类型产生的属性值',
  `barcode` varchar(50) NOT NULL COMMENT 'barCode#客户货号',
  `brand` varchar(50) DEFAULT NULL COMMENT 'brand#品牌',
  `area` varchar(200) DEFAULT NULL COMMENT 'area#指定区域',
  `imgurl` varchar(200) DEFAULT NULL COMMENT 'imgUrl#商品图片保存路径',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`goodsid`)
) ENGINE=InnoDB AUTO_INCREMENT=95 DEFAULT CHARSET=utf8 COMMENT='货物（中心）';

-- ----------------------------
-- Table structure for pub_goodsarea
-- ----------------------------
DROP TABLE IF EXISTS `pub_goodsarea`;
CREATE TABLE `pub_goodsarea` (
  `goodsareaid` int(11) DEFAULT NULL COMMENT 'goodsareaId#货物区域id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsI#货物id',
  `areaid` int(11) NOT NULL COMMENT 'areaId#货物区域id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `goodstypeid` int(11) NOT NULL COMMENT 'goodsTypeId#货物类型id',
  `customerid` int(11) NOT NULL COMMENT 'customerId#所属客户Id',
  `areacode` varchar(45) DEFAULT NULL COMMENT 'areaCode#区域编号',
  PRIMARY KEY (`goodsid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='货物区域关联表';

-- ----------------------------
-- Table structure for pub_goodstype
-- ----------------------------
DROP TABLE IF EXISTS `pub_goodstype`;
CREATE TABLE `pub_goodstype` (
  `goodstypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'goodsTypeId#货物类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#财务中心',
  `goodstypecode` varchar(14) NOT NULL COMMENT 'goodsTypeCode#货物类型编号',
  `goodstypename` varchar(60) NOT NULL COMMENT 'goodsTypeName#货物类型名称',
  `extprop1` varchar(50) DEFAULT NULL COMMENT 'extprop1#货物属性1',
  `extprop2` varchar(50) DEFAULT NULL COMMENT 'extprop2#货物属性2',
  `extprop3` varchar(50) DEFAULT NULL COMMENT 'extprop3#货物属性3',
  `extprop4` varchar(50) DEFAULT NULL COMMENT 'extprop4#货物属性4',
  `extprop5` varchar(50) DEFAULT NULL COMMENT 'extprop5#货物属性5',
  `extprop6` varchar(50) DEFAULT NULL COMMENT 'extprop6#货物属性6',
  `extprop7` varchar(50) DEFAULT NULL COMMENT 'extprop7#货物属性7',
  `extprop8` varchar(50) DEFAULT NULL COMMENT 'extprop8#货物属性8',
  `extprop9` varchar(50) DEFAULT NULL COMMENT 'extprop9#货物属性9',
  `extprop10` varchar(50) DEFAULT NULL COMMENT 'extprop10#货物属性10',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`goodstypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8 COMMENT='货物类型（中心）';

-- ----------------------------
-- Table structure for pub_packagetype
-- ----------------------------
DROP TABLE IF EXISTS `pub_packagetype`;
CREATE TABLE `pub_packagetype` (
  `packagetypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'packageTypeId#包装类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#财务中心',
  `packagetypecode` varchar(14) NOT NULL COMMENT 'packageTypeCode#包装类型编码',
  `packagetypename` varchar(60) NOT NULL COMMENT 'packageTypeName#包装类型名称',
  `parentid` int(11) DEFAULT NULL COMMENT '父级id',
  `goodstypeid` int(11) NOT NULL COMMENT 'goodsTypeId#货物类型',
  `length` decimal(10,2) NOT NULL COMMENT 'length#长',
  `width` decimal(10,2) NOT NULL COMMENT 'width#宽',
  `height` decimal(10,2) NOT NULL COMMENT 'height#高',
  `level` int(5) DEFAULT NULL COMMENT 'level#包装等级',
  `packquantity` int(14) NOT NULL COMMENT 'packQty#包装数量',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `maxweight` decimal(10,2) DEFAULT NULL COMMENT 'maxWeight#限重',
  PRIMARY KEY (`packagetypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8 COMMENT='包装类型（中心）';

-- ----------------------------
-- Table structure for pub_troubletype
-- ----------------------------
DROP TABLE IF EXISTS `pub_troubletype`;
CREATE TABLE `pub_troubletype` (
  `troubletypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'troubletypeid#主键',
  `tenantid` int(11) NOT NULL COMMENT 'tenantid#租户ID',
  `troubletypecode` varchar(14) NOT NULL COMMENT 'troubletypecode#不合格类型编码',
  `troubletypename` varchar(60) NOT NULL COMMENT 'issuedesc#不合格类型名称',
  `sysdefined` tinyint(1) DEFAULT '0' COMMENT 'sysDefined#是否系统数据#可选值：1-系统数据,0-用户数据#系统数据用户不可编辑',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`troubletypeid`),
  UNIQUE KEY `issuecode_UNIQUE` (`troubletypecode`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='不合格原因';

-- ----------------------------
-- Table structure for pub_warehouse
-- ----------------------------
DROP TABLE IF EXISTS `pub_warehouse`;
CREATE TABLE `pub_warehouse` (
  `warehouseid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'warehouseId#仓库库位ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `warehousecode` varchar(20) NOT NULL COMMENT 'warehouseCode#编号',
  `wholecode` varchar(100) DEFAULT NULL COMMENT 'wholeCode#库位编码#为所有上级编码加本级编码的组合',
  `warehousename` varchar(30) NOT NULL COMMENT 'warehouseName#仓库名称',
  `parentid` int(11) DEFAULT NULL COMMENT 'parentId#父级id',
  `warehousetypeid` int(11) NOT NULL COMMENT 'warehouseTypeId#库位类型#库位类型来自于pub_warehousetype表',
  `sortorder` int(11) NOT NULL COMMENT 'sortOrder#排序号#排序号只是针对同一层级进行排序',
  `length` decimal(10,2) DEFAULT NULL COMMENT 'length#仓位长#最小仓位的长度(cm)',
  `width` decimal(10,2) DEFAULT NULL COMMENT 'width#宽',
  `height` decimal(10,2) DEFAULT NULL COMMENT 'height#高',
  `rows` int(11) DEFAULT NULL COMMENT 'rows#排数#指最后一级（一般是巷道）所包含的排数，只有最后一级才能输入值，而且是必填',
  `columns` int(14) DEFAULT NULL COMMENT 'columns#列数#指最后一级（一般是巷道）所包含的列数，只有最后一级才能输入值，而且是必填',
  `layers` int(14) DEFAULT NULL COMMENT 'layers#层数#指最后一级（一般是巷道）所包含的层数，只有最后一级才能输入值，而且是必填',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  PRIMARY KEY (`warehouseid`)
) ENGINE=InnoDB AUTO_INCREMENT=266 DEFAULT CHARSET=utf8 COMMENT='仓库维护表';

-- ----------------------------
-- Table structure for pub_warehouseroute
-- ----------------------------
DROP TABLE IF EXISTS `pub_warehouseroute`;
CREATE TABLE `pub_warehouseroute` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#所属租户',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `routeid` int(11) NOT NULL COMMENT 'routeId#路线ID',
  `areacode` varchar(30) NOT NULL COMMENT 'areaCode#分区编号',
  PRIMARY KEY (`routeid`),
  UNIQUE KEY `routeid_UNIQUE` (`routeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='库位路线表';

-- ----------------------------
-- Table structure for pub_warehouserouteConfig
-- ----------------------------
DROP TABLE IF EXISTS `pub_warehouserouteConfig`;
CREATE TABLE `pub_warehouserouteConfig` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户Id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `routeid` int(11) NOT NULL COMMENT 'routeId#路线ID',
  `seqno` int(11) NOT NULL COMMENT 'seqNo#排序号',
  `rowno1` int(5) NOT NULL COMMENT 'rowNo1#排1',
  `rowno2` int(5) NOT NULL COMMENT 'rowNo2#排2',
  `direction` int(5) NOT NULL COMMENT 'direction#方向#（1-正序，-1 – 反序）',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='库位路线配置表';

-- ----------------------------
-- Table structure for pub_warehousesequence
-- ----------------------------
DROP TABLE IF EXISTS `pub_warehousesequence`;
CREATE TABLE `pub_warehousesequence` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `areacode` varchar(30) NOT NULL COMMENT 'areaCode#分区编号',
  `warehousecode` varchar(20) NOT NULL COMMENT 'warehouseCode#库位编号',
  `seqno` int(11) NOT NULL COMMENT 'seqNo#排序号',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='库位路线中间表';

-- ----------------------------
-- Table structure for pub_warehousetype
-- ----------------------------
DROP TABLE IF EXISTS `pub_warehousetype`;
CREATE TABLE `pub_warehousetype` (
  `warehousetypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'warehouseTypeId#库位类型ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `warehousetypecode` varchar(10) NOT NULL COMMENT 'warehouseTypeCode#库位类型编码',
  `warehousetypename` varchar(30) NOT NULL COMMENT 'warehouseTypeName#库位类型名称',
  `parentid` int(11) DEFAULT NULL COMMENT 'parentId#父级ID',
  `length` int(11) DEFAULT NULL COMMENT 'length#编码长度#该级别的编码长度',
  `validchars` tinyint(4) DEFAULT '0' COMMENT 'validChars#有效字符#可选值：0-无限制，1-大写字母，2-数字，3-大写字母或者数字',
  `selfcontain` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'selfContain#是否自包含#自包含是指某种库位类型是否可以包含本身，缺省非自包含',
  `remark` varchar(100) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`warehousetypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8 COMMENT='库位类型表，用于对每一级库位进行定义，并对库位维护进行限定，如：库一级下只能新增区域';

-- ----------------------------
-- Table structure for st_stock
-- ----------------------------
DROP TABLE IF EXISTS `st_stock`;
CREATE TABLE `st_stock` (
  `stockid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'stockId#库存id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#客户id',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `prestockinqty` int(11) DEFAULT NULL COMMENT 'preStockinQty#收货数量',
  `quantity` int(11) DEFAULT NULL COMMENT 'quantity#库存数量',
  `stockoutqty` int(11) DEFAULT NULL COMMENT 'stockoutQty#出库数量',
  PRIMARY KEY (`stockid`)
) ENGINE=InnoDB AUTO_INCREMENT=345 DEFAULT CHARSET=utf8 COMMENT='货物库存';

-- ----------------------------
-- Table structure for st_stockdetail
-- ----------------------------
DROP TABLE IF EXISTS `st_stockdetail`;
CREATE TABLE `st_stockdetail` (
  `stockdetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'stockDetailId#库存明细id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `orderid` int(11) NOT NULL,
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `warehousecode` varchar(50) NOT NULL COMMENT 'warehouseCode#库位编号',
  `seqno` int(11) DEFAULT NULL COMMENT 'seqNo#顺序号',
  `quantity` int(11) NOT NULL DEFAULT '1' COMMENT 'quantiy#库存数量',
  `stocktype` varchar(45) NOT NULL DEFAULT '0' COMMENT 'stockType#库存类型#可选值：0-实际库存，1-预分配库存',
  `prefixcode` varchar(50) NOT NULL COMMENT 'prefixCode#库位码前缀#指库位码的除行、列、层的编码，一般是巷道编码',
  `rowno` int(11) NOT NULL COMMENT 'rowNo#行号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whareHouseCode',
  `columnno` int(11) NOT NULL COMMENT 'columnNo#列号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whareHouseCode',
  `layerno` int(11) NOT NULL COMMENT 'layerNo#层号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whareHouseCode',
  `stockintime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'stockinTime#入库时间#取stockinscan中operatetime',
  `goodsno` varchar(50) NOT NULL COMMENT 'goodsNo#货物编号',
  `ngmark` int(5) NOT NULL DEFAULT '1' COMMENT 'ngMark#不合格标识#1-合格, 2-不合格',
  `state` int(5) NOT NULL COMMENT 'state#货物状态#0-收货中，1-到货，2-预分配，3-可用库存，4-待下架，5-待出库，6-出库',
  `packagetypeid` int(11) NOT NULL COMMENT 'packageTypeId#包装类型ID',
  PRIMARY KEY (`stockdetailid`),
  UNIQUE KEY `tenantid_goods_UNIQUE` (`tenantid`,`warehousecode`,`goodsno`)
) ENGINE=InnoDB AUTO_INCREMENT=1240 DEFAULT CHARSET=utf8 COMMENT='库位库存表，记录每一个库位的每一件货物及其数量';

-- ----------------------------
-- Table structure for st_stockhistory
-- ----------------------------
DROP TABLE IF EXISTS `st_stockhistory`;
CREATE TABLE `st_stockhistory` (
  `historyid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'historyId#库位货物历史ID',
  `warehousecode` varchar(50) NOT NULL COMMENT 'wareHouseCode#库位编码',
  `prefixcode` varchar(50) NOT NULL COMMENT 'prefixCode#库位码前缀#指库位码的除行、列、层的编码，一般是巷道编码',
  `rowno` int(11) NOT NULL COMMENT 'rowNo#行号#字段关系为：prefixCode+rowNo + columnNo + layerNo = whareHouseCode',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `stockintime` datetime DEFAULT CURRENT_TIMESTAMP COMMENT 'stockinTime#入库时间#取stockinscan中operatetime',
  PRIMARY KEY (`historyid`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8 COMMENT='库位货物历史记录表';

-- ----------------------------
-- Table structure for st_stockinfo
-- ----------------------------
DROP TABLE IF EXISTS `st_stockinfo`;
CREATE TABLE `st_stockinfo` (
  `stockinfoid` int(11) NOT NULL COMMENT 'stockInfoId#库位信息id',
  `tenantid` int(11) DEFAULT NULL COMMENT 'tenantId#租户id',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#委托客户',
  `branchcode` varchar(45) DEFAULT NULL COMMENT 'branchCode#所属仓库',
  `warehousecode` varchar(45) NOT NULL COMMENT 'warehouseCode#库位编码',
  `volume` decimal(10,2) NOT NULL COMMENT 'volume#库位体积',
  `volumein` decimal(10,2) NOT NULL COMMENT 'volumeIn#剩余体积',
  `quantity` int(11) DEFAULT NULL COMMENT 'quantity#库位存放货物数量',
  PRIMARY KEY (`stockinfoid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='库位信息表';

-- ----------------------------
-- Table structure for st_stocktransation
-- ----------------------------
DROP TABLE IF EXISTS `st_stocktransation`;
CREATE TABLE `st_stocktransation` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#所属租户id',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属仓库',
  `goodsid` int(11) NOT NULL COMMENT 'goodsId#货物id',
  `transdate` datetime NOT NULL COMMENT 'transdate#发生时间',
  `customerid` int(11) NOT NULL COMMENT 'customerId#所属客户id',
  `beginqty` int(11) NOT NULL COMMENT 'beginQty#期初数量',
  `stockinqty` int(11) NOT NULL COMMENT 'stockinQty#入库数量',
  `stockoutqty` int(11) NOT NULL COMMENT 'stockoutQty#出库数量',
  `endqty` int(11) NOT NULL COMMENT 'endQty#期末数量'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='入库出库台帐';

-- ----------------------------
-- View structure for view_packscan
-- ----------------------------
DROP VIEW IF EXISTS `view_packscan`;
CREATE ALGORITHM=UNDEFINED DEFINER=`wmsadmin`@`%` SQL SECURITY DEFINER VIEW `view_packscan` AS (select `ps`.`orderid` AS `orderid`,`ps`.`tenantid` AS `tenantid`,`ps`.`cartonno` AS `cartonno`,`ps`.`goodsid` AS `goodsid`,`ps`.`goodsno` AS `goodsno`,count(1) AS `quantity`,max(`ps`.`operatetime`) AS `operatetime`,max(`ps`.`operatorid`) AS `operatorid`,'' AS `operatorname`,`g`.`barcode` AS `barcode`,`g`.`goodsname` AS `goodsname`,`g`.`packagetypeid` AS `packagetypeid`,(select `pt`.`packagetypename` from `pub_packagetype` `pt` where (`pt`.`packagetypeid` = `g`.`packagetypeid`)) AS `packagetypename`,`g`.`brand` AS `brand`,`g`.`suppliername` AS `suppliername`,`g`.`remark` AS `remark`,concat((case when (`g`.`ext1` is not null) then `g`.`ext1` else '' end),(case when (`g`.`ext2` is not null) then concat(',',`g`.`ext2`) else '' end),(case when (`g`.`ext3` is not null) then concat(',',`g`.`ext3`) else '' end),(case when (`g`.`ext4` is not null) then concat(',',`g`.`ext4`) else '' end),(case when (`g`.`ext5` is not null) then concat(',',`g`.`ext5`) else '' end),(case when (`g`.`ext6` is not null) then concat(',',`g`.`ext6`) else '' end),(case when (`g`.`ext7` is not null) then concat(',',`g`.`ext7`) else '' end),(case when (`g`.`ext8` is not null) then concat(',',`g`.`ext8`) else '' end),(case when (`g`.`ext9` is not null) then concat(',',`g`.`ext9`) else '' end),(case when (`g`.`ext10` is not null) then concat(',',`g`.`ext10`) else '' end)) AS `properties` from (`out_packscan` `ps` join `pub_goods` `g`) where ((`ps`.`tenantid` = `g`.`tenantid`) and (`ps`.`goodsid` = `g`.`goodsid`)) group by `ps`.`cartonno`,`ps`.`goodsid`) ;

-- ----------------------------
-- View structure for view_stockinorder
-- ----------------------------
DROP VIEW IF EXISTS `view_stockinorder`;
CREATE ALGORITHM=UNDEFINED DEFINER=`wmsadmin`@`%` SQL SECURITY DEFINER VIEW `view_stockinorder` AS (select `stin`.`orderid` AS `orderid`,`stin`.`ordercode` AS `ordercode`,`stin`.`customerid` AS `customerid`,`stin`.`branchcode` AS `branchcode`,`stin`.`tenantid` AS `tenantid`,`stin`.`orderdate` AS `orderdate`,`stin`.`pickupaddress` AS `pickupaddress`,`stin`.`operatorid` AS `operatorid`,`stin`.`arrivingtime` AS `arrivingtime`,`stin`.`contacttel` AS `contacttel`,`stin`.`remark` AS `remark`,`g`.`goodsid` AS `goodsid`,`g`.`barcode` AS `barcode`,`g`.`goodsname` AS `goodsname`,`package`.`packagetypename` AS `packagetypename`,`goodstype`.`goodstypename` AS `goodstypename`,`g`.`brand` AS `brand`,`g`.`suppliername` AS `suppliername`,`stg`.`quantity` AS `quantity`,concat((case when (`g`.`ext1` is not null) then `g`.`ext1` else '' end),(case when (`g`.`ext2` is not null) then concat(',',`g`.`ext2`) else '' end),(case when (`g`.`ext3` is not null) then concat(',',`g`.`ext3`) else '' end),(case when (`g`.`ext4` is not null) then concat(',',`g`.`ext4`) else '' end),(case when (`g`.`ext5` is not null) then concat(',',`g`.`ext5`) else '' end),(case when (`g`.`ext6` is not null) then concat(',',`g`.`ext6`) else '' end),(case when (`g`.`ext7` is not null) then concat(',',`g`.`ext7`) else '' end),(case when (`g`.`ext8` is not null) then concat(',',`g`.`ext8`) else '' end),(case when (`g`.`ext9` is not null) then concat(',',`g`.`ext9`) else '' end),(case when (`g`.`ext10` is not null) then concat(',',`g`.`ext10`) else '' end)) AS `properties` from ((((`in_stockinorder` `stin` left join `in_stockinordergoods` `stg` on((`stin`.`orderid` = `stg`.`orderid`))) left join `pub_goods` `g` on((`g`.`goodsid` = `stg`.`goodsid`))) left join `pub_packagetype` `package` on((`g`.`packagetypeid` = `package`.`packagetypeid`))) left join `pub_goodstype` `goodstype` on((`goodstype`.`goodstypeid` = `g`.`goodstypeid`)))) ;

-- ----------------------------
-- View structure for view_stockoutorder
-- ----------------------------
DROP VIEW IF EXISTS `view_stockoutorder`;
CREATE ALGORITHM=UNDEFINED DEFINER=`wmsadmin`@`%` SQL SECURITY DEFINER VIEW `view_stockoutorder` AS (select `stin`.`orderid` AS `orderid`,`stin`.`ordercode` AS `ordercode`,`stin`.`customerid` AS `customerid`,`stin`.`branchcode` AS `branchcode`,`stin`.`tenantid` AS `tenantid`,`stin`.`orderdate` AS `orderdate`,`stin`.`sendaddress` AS `sendaddress`,`stin`.`operatorid` AS `operatorid`,`stin`.`receivetime` AS `receivetime`,`stin`.`contactorphone` AS `contactorphone`,`stin`.`receivername` AS `receivername`,`stin`.`remark` AS `remark`,`g`.`goodsid` AS `goodsid`,`g`.`barcode` AS `barcode`,`g`.`goodsname` AS `goodsname`,`package`.`packagetypename` AS `packagetypename`,`goodstype`.`goodstypename` AS `goodstypename`,`g`.`brand` AS `brand`,`g`.`suppliername` AS `suppliername`,`stg`.`quantity` AS `quantity`,concat((case when (`g`.`ext1` is not null) then `g`.`ext1` else '' end),(case when (`g`.`ext2` is not null) then concat(',',`g`.`ext2`) else '' end),(case when (`g`.`ext3` is not null) then concat(',',`g`.`ext3`) else '' end),(case when (`g`.`ext4` is not null) then concat(',',`g`.`ext4`) else '' end),(case when (`g`.`ext5` is not null) then concat(',',`g`.`ext5`) else '' end),(case when (`g`.`ext6` is not null) then concat(',',`g`.`ext6`) else '' end),(case when (`g`.`ext7` is not null) then concat(',',`g`.`ext7`) else '' end),(case when (`g`.`ext8` is not null) then concat(',',`g`.`ext8`) else '' end),(case when (`g`.`ext9` is not null) then concat(',',`g`.`ext9`) else '' end),(case when (`g`.`ext10` is not null) then concat(',',`g`.`ext10`) else '' end)) AS `properties` from ((((`out_stockoutorder` `stin` left join `out_stockoutordergoods` `stg` on((`stin`.`orderid` = `stg`.`orderid`))) left join `pub_goods` `g` on((`g`.`goodsid` = `stg`.`goodsid`))) left join `pub_packagetype` `package` on((`g`.`packagetypeid` = `package`.`packagetypeid`))) left join `pub_goodstype` `goodstype` on((`goodstype`.`goodstypeid` = `g`.`goodstypeid`)))) ;
