use cl_complaint;


-- 投诉单号类型表
CREATE TABLE `cl_complaint`.`pub_complaintwaynotype` (
`complaintwaynotypeid`  int(11) NOT NULL AUTO_INCREMENT COMMENT 'complaintWayNoTypeId#投诉单号类型ID' ,
`tenantid`  int(11) NOT NULL COMMENT 'tenantId#租户ID' ,
`complaintwaynotypecode`  varchar(30) NOT NULL COMMENT 'complaintWayNoTypeCode#投诉单号类型编号' ,
`complaintwaynotypename`  varchar(60) NOT NULL COMMENT 'complaintWayNoTypeName#投诉单号类型名称' ,
`complaintwaynotypeurl`  varchar(100) NOT NULL COMMENT 'complaintWayNoTypeUrl#投诉单号类型URL' ,
`remark`  varchar(200) NULL COMMENT 'remark#备注' ,
PRIMARY KEY (`complaintwaynotypeid`)
)COMMENT '投诉单号类型表';



-- 投诉表
CREATE TABLE `cl_complaint`.`wb_complaints` (
`complaintid`  int(11) NOT NULL AUTO_INCREMENT COMMENT 'complaintId#投诉ID#自增长主键' ,
`tenantid`  int(11) NOT NULL COMMENT 'tenantId#租户ID' ,
`complaintno`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'complaintNo#投诉流水号' ,
`complaintbranch`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'complaintBranch#投诉网点' ,
`complainter`  int(11) NOT NULL COMMENT 'complainter#投诉人' ,
`contactsphone`  varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'contactsPhone#联系电话' ,
`waybillno`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'waybillNo#投诉单号' ,
`complainttype`  int(11) NOT NULL COMMENT 'complaintType#投诉类型#投诉类型ID即typeid' ,
`complaintedbranch`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'complaintedBranch#被投诉网点' ,
`complaintedpeople`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'complaintedPeople#被投诉人' ,
`claimamount`  decimal(10,2) NULL DEFAULT NULL COMMENT 'claimAmount#索赔金额' ,
`payforamount`  decimal(10,2) NULL DEFAULT NULL COMMENT 'payforAmount#赔偿金额' ,
`complaintcontent`  varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'complaintContent#投诉内容' ,
`complainttime`  datetime NULL DEFAULT NULL COMMENT 'complaintTime#投诉时间' ,
`handler`  int(11) NULL DEFAULT NULL COMMENT 'handler#中心处理人' ,
`handletime`  datetime NULL DEFAULT NULL COMMENT 'handleTime#中心处理时间' ,
`handlebranch`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'handleBranch#中心处理网点' ,
`handleresult`  varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'handleResult#中心调查结果' ,
`auditstate`  tinyint(3) NULL DEFAULT 0 COMMENT 'auditState#审批状态#可选值： 0-未处理 1-已处理； 2-已审批 ' ,
`auditor`  int(11) NULL DEFAULT NULL COMMENT 'auditor#审批人' ,
`auditbranch`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'auditBranch#审批网点' ,
`audittime`  datetime NULL DEFAULT NULL COMMENT 'auditTime#审批时间' ,
`attachname`  varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'attachName#附件名称' ,
`attachurl`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'attachUrl#附件地址' ,
`complaintwaynotypeid`  int(11) NOT NULL COMMENT 'complaintWayNoTypeId#投诉单号类型Id' ,
PRIMARY KEY (`complaintid`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='投诉表'
AUTO_INCREMENT=69
ROW_FORMAT=COMPACT
;


-- 投诉回复表
CREATE TABLE `cl_complaint`.`wb_complaintreply` (
`replyid`  int(11) NOT NULL AUTO_INCREMENT COMMENT 'replyId#投诉ID#自增长主键' ,
`tenantid`  int(11) NOT NULL COMMENT 'tenantId#租户ID' ,
`complaintid`  int(11) NOT NULL COMMENT 'complaintId#投诉ID' ,
`replyer`  int(11) NOT NULL COMMENT 'replyer#回复人' ,
`replybranchcode`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'replyBranchCode#回复网点编号' ,
`replytime`  datetime NOT NULL COMMENT 'replyTime#回复时间' ,
`replycontent`  varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'replyContent#回复内容' ,
PRIMARY KEY (`replyid`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='投诉回复表'
AUTO_INCREMENT=42
ROW_FORMAT=COMPACT
;


-- 投诉类型表
CREATE TABLE `cl_complaint`.`pub_complainttype` (
`typeid`  int(11) NOT NULL AUTO_INCREMENT COMMENT 'typeId#投诉类型ID#自增长主键' ,
`tenantid`  int(11) NOT NULL COMMENT 'tenantId#租户ID' ,
`typecode`  varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'typeCode#类型编号' ,
`typename`  varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'typeName#类型名称' ,
`remark`  varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'remark#备注' ,
PRIMARY KEY (`typeid`)
)
ENGINE=InnoDB
DEFAULT CHARACTER SET=utf8 COLLATE=utf8_general_ci
COMMENT='投诉类型表'
AUTO_INCREMENT=21
ROW_FORMAT=COMPACT
;


-- 修改投诉表被投诉人字段属性值
ALTER TABLE cl_complaint.wb_complaints MODIFY complaintedpeople int(11) DEFAULT NULL COMMENT 'complaintedPeople#被投诉人ID';


