/*
SQLyog v10.2 
MySQL - 5.6.22-log : Database - cl_tms
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`cl_tms` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `cl_tms`;

/*Table structure for table `auth_delegation` */

DROP TABLE IF EXISTS `cl_tms`.`auth_delegation`;

CREATE TABLE `cl_tms`.`auth_delegation` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `delegationid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'delegationId#流水号',
  `fromuserid` int(11) NOT NULL COMMENT 'fromUserId#来自用户id',
  `touserid` int(11) NOT NULL COMMENT 'touserid#指定用户id',
  `starttime` datetime NOT NULL COMMENT 'startTime#开始时间',
  `endtime` datetime DEFAULT NULL COMMENT 'endTime#结束时间',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态(1=可用，0=禁用)',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`delegationid`),
  KEY `fromuserid` (`fromuserid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='权限指派';

/*Table structure for table `auth_permission` */

DROP TABLE IF EXISTS `cl_tms`.`auth_permission`;

CREATE TABLE `cl_tms`.`auth_permission` (
  `permissionid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'permissionId#权限id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ownertype` tinyint(4) NOT NULL COMMENT 'ownerType#所属对象:1=user、2=role、3=网点编号',
  `owner` varchar(30) NOT NULL COMMENT 'owner#用户ID或角色ID或网点编号',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `actioncode` varchar(50) NOT NULL COMMENT 'actionCode#业务动作编码',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态 1=可用，0=禁用',
  PRIMARY KEY (`permissionid`)
) ENGINE=InnoDB AUTO_INCREMENT=6729 DEFAULT CHARSET=utf8 COMMENT='权限';

/*Table structure for table `auth_role` */

DROP TABLE IF EXISTS `cl_tms`.`auth_role`;

CREATE TABLE `cl_tms`.`auth_role` (
  `tenantid` int(11) NOT NULL COMMENT '租户id',
  `branchcode` varchar(30) NOT NULL COMMENT '网点编号',
  `roleid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色id',
  `rolename` varchar(50) NOT NULL COMMENT '角色名称',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `createtime` datetime NOT NULL COMMENT '创建时间',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT '状态 1=可用，0=禁用',
  `creator` int(11) NOT NULL COMMENT '创建人',
  `delflag` tinyint(4) NOT NULL DEFAULT '0' COMMENT '删除状态0=未删除，1=已删除',
  PRIMARY KEY (`roleid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='角色';

/*Table structure for table `auth_userrole` */

DROP TABLE IF EXISTS `cl_tms`.`auth_userrole`;

CREATE TABLE `cl_tms`.`auth_userrole` (
  `roleid` int(11) NOT NULL COMMENT 'roleId#角色id',
  `userid` int(11) NOT NULL COMMENT 'userId#用户id',
  PRIMARY KEY (`roleid`,`userid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='用户角色关联';

/*Table structure for table `bo_bizaction` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizaction`;

CREATE TABLE `cl_tms`.`bo_bizaction` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `actioncode` varchar(45) NOT NULL COMMENT 'actionCode#动作编码',
  `actionname` varchar(45) NOT NULL COMMENT 'actionName#动作名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`tenantid`,`bocode`,`actioncode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象动作，用来标识一个业务对象有哪些业务动作，如：增删改查';

/*Table structure for table `bo_bizconfig` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizconfig`;

CREATE TABLE `cl_tms`.`bo_bizconfig` (
  `configid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'configId#业务场景配置ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `businesstype` int(11) NOT NULL COMMENT 'businessType#业务场景#可选值：1 运单打印；2 运单导入；3 运单画面导航；4 子单打印',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `required` tinyint(1) DEFAULT '0' COMMENT 'required#必填#可选值：1 是； 0 否',
  `tabindex` int(11) DEFAULT '0' COMMENT 'tabIndex#显示(操作)顺序',
  `lookupsource` varchar(50) DEFAULT NULL COMMENT 'lookupSource#来源业务对象#字段查找来源，此字段应填入bo_bizobjectmeta的bocode值',
  PRIMARY KEY (`configid`)
) ENGINE=InnoDB AUTO_INCREMENT=21962 DEFAULT CHARSET=utf8 COMMENT='业务场景配置表';

/*Table structure for table `bo_bizconfignavigate` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizconfignavigate`;

CREATE TABLE `cl_tms`.`bo_bizconfignavigate` (
  `navigateid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'navigateId#导航项ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `ownertype` tinyint(4) NOT NULL COMMENT 'ownerType#所属对象:1=user、2=网点编号',
  `owner` varchar(30) NOT NULL COMMENT 'owner#用户ID或网点编号',
  `configid` int(11) NOT NULL COMMENT 'configId#业务场景配置ID（外键）',
  `trackable` tinyint(4) DEFAULT NULL COMMENT 'trackable#可跟踪#即前一张单的该字段信息自动复制到下一张单',
  `navigational` tinyint(4) DEFAULT NULL COMMENT 'navigational#可导航',
  PRIMARY KEY (`navigateid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运单项目属性配置表';

/*Table structure for table `bo_bizexporttemplate` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizexporttemplate`;

CREATE TABLE `cl_tms`.`bo_bizexporttemplate` (
  `exportid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'exportId#导出列ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `ownertype` tinyint(4) NOT NULL COMMENT 'ownerType#所属对象:1=user、2=网点编号',
  `owner` varchar(30) NOT NULL COMMENT 'owner#用户ID或网点编号',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `templatename` varchar(100) NOT NULL COMMENT 'templateName#模板名称',
  `tabindex` int(11) DEFAULT '0' COMMENT 'tabIndex#字段排序',
  PRIMARY KEY (`exportid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='导出模板表';

/*Table structure for table `bo_bizfieldmeta` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizfieldmeta`;

CREATE TABLE `cl_tms`.`bo_bizfieldmeta` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `fieldname` varchar(30) DEFAULT NULL COMMENT 'fieldName#字段名称',
  `displayname` varchar(30) DEFAULT NULL COMMENT 'displayName#显示名称#即别名',
  `fieldtype` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'fieldType#字段类别#可选值：0-业务字段,1-查询条件字段',
  `datatype` varchar(2) NOT NULL COMMENT 'dataType#数据类型#可选值: S-String, N-Number,B-Boolean,D-Date',
  `dbcolumn` varchar(30) DEFAULT NULL COMMENT 'dbColumn#对应的数据字段',
  `length` smallint(6) DEFAULT NULL COMMENT 'length#数据存储长度',
  `scale` tinyint(4) DEFAULT '0' COMMENT 'scale#小数位数',
  `displayorder` smallint(6) DEFAULT '0' COMMENT 'displayOrder#显示顺序',
  `displaywidth` smallint(6) DEFAULT '0' COMMENT 'displayWidth#显示宽度',
  `displaytip` varchar(100) DEFAULT NULL COMMENT 'displayTip#提示信息',
  `uniqued` tinyint(1) DEFAULT '0' COMMENT 'unique#是否唯一#可选值：0-可重复 1-不可重复',
  `required` tinyint(1) DEFAULT '0' COMMENT 'required#必填',
  `readonly` tinyint(1) DEFAULT '0' COMMENT 'readOnly#只读',
  `disabled` tinyint(1) DEFAULT '0' COMMENT 'disabled#可编辑',
  `visible` tinyint(1) DEFAULT '1' COMMENT 'visible#可见性',
  `displayformat` varchar(50) DEFAULT NULL COMMENT 'displayFormat#显示格式#格式参考excel',
  `editmask` varchar(50) DEFAULT NULL COMMENT 'editMask#录入掩码#',
  `defaultexpr` varchar(100) DEFAULT NULL COMMENT 'defaultExpr#缺省值表达式#必须为javascript表达式',
  `defaultvalue` varchar(100) DEFAULT NULL COMMENT 'defaultValue#缺省值',
  `valuestyle` tinyint(1) DEFAULT '0' COMMENT 'valueStyle#字段值类型#可选值：0-正常，1-From...to类型值，2-多值',
  `valuecountlimit` tinyint(1) DEFAULT NULL COMMENT 'valueCountLimit#多值限制#当valuestyle为2-多值时有效',
  `parentfieldcode` varchar(30) DEFAULT NULL COMMENT 'parentFieldCode#父级字段ID',
  `nulltext` varchar(50) DEFAULT NULL COMMENT 'nullText#空值时的显示值',
  `editcontrol` varchar(300) DEFAULT NULL COMMENT 'editControl#缺省的编辑控件',
  `formula` varchar(200) DEFAULT NULL COMMENT 'formula#公式字段#如果此字段有值，则表示为公式字段，dbcolumn将无需配置，公式语法参考javascript',
  `urlexpr` varchar(200) DEFAULT NULL COMMENT 'urlExpr#点击字段值的跳转URL的表达式',
  `urltarget` varchar(200) DEFAULT NULL COMMENT 'urlTarget#URL跳转目标#点击字段值的跳转URL的目标，可选值：_self,_blank',
  `lookupsource` varchar(50) DEFAULT NULL COMMENT 'lookupSource#来源业务对象#字段查找来源，此字段应填入bo_bizobjectmeta的bocode值',
  `realsource` varchar(50) DEFAULT NULL COMMENT 'realSource#真实来源业务对象#如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource',
  `lookupparam` varchar(500) DEFAULT NULL COMMENT 'lookupParam#查找字段附加参数#格式为json格式：{属性名: 属性值}',
  `datarange` varchar(100) DEFAULT NULL COMMENT 'dataRange#数据范围#，值为json字符串，如：{min: xxx, max:yyy}',
  `customvalidator` varchar(100) DEFAULT NULL COMMENT 'customValidator#自定义的字段validator',
  `regularexpr` varchar(100) DEFAULT NULL COMMENT 'regularExpr#正则表达式校验规则',
  `regularmessage` varchar(100) DEFAULT NULL COMMENT 'regularMessage#校验错误信息#正则表达式校验不通过时的提示信息',
  `i18nsupport` tinyint(1) DEFAULT '0' COMMENT 'i18nSupport#国际化#是否支持国际化,1-支持，0-不支持，只有数据类型为字符型的字段才需设置此属性',
  `predefined` tinyint(1) DEFAULT '0' COMMENT 'predefined#预设字段#0-非预设，1-预设字段；\n预设字段不能删除，在代码里用来作判断的字段都必须为预设，以保证代码能正确运行',
  `detailbocode` varchar(50) DEFAULT NULL COMMENT 'detailBoCode#业务对象明细集',
  `sysdefined` tinyint(1) DEFAULT '0' COMMENT 'sysDefined#是否系统字段#系统字段对用户不可见, 1 - 系统字段, 0 - 非系统字段',
  `mergesame` tinyint(1) DEFAULT '0' COMMENT 'mergeSame#合并相同项#0-不合并，1-合并',
  `mergesameby` varchar(100) DEFAULT NULL COMMENT 'mergeSameBy#合并相同项分组字段#只有mergeSame=1时有效，多个字段之间用逗号分隔',
  `aggraded` tinyint(1) DEFAULT '0' COMMENT 'aggraded#是否汇总#0-不汇总，1-汇总',
  `aggradedby` varchar(100) DEFAULT NULL COMMENT 'aggradedBy#汇总的分组字段#aggratedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔',
  `tabindex` int(11) DEFAULT NULL COMMENT 'tabIndex#控件的tabindex',
  `queryoperator` varchar(30) DEFAULT NULL COMMENT 'queryOperator#查询操作符#用于查询条件时，可选值：=, like,likefirst(匹配开头), likelast(匹配结尾), >, >=, <, <=,likecode(匹配网点表的innercode)',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`tenantid`,`bocode`,`fieldcode`,`fieldtype`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象字段信息';

/*Table structure for table `bo_bizmodule` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizmodule`;

CREATE TABLE `cl_tms`.`bo_bizmodule` (
  `moduleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'moduleId#模块ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `productcode` varchar(30) NOT NULL COMMENT 'productCode#产品代码',
  `modulecode` varchar(50) NOT NULL COMMENT 'moduleCode#模块编码',
  `modulename` varchar(100) DEFAULT NULL COMMENT 'moduleName#业务模块名称',
  `parentmoduleid` int(11) DEFAULT NULL COMMENT 'parentModuleId#父级业务模块',
  `remark` varchar(45) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`moduleid`)
) ENGINE=InnoDB AUTO_INCREMENT=146 DEFAULT CHARSET=utf8 COMMENT='业务模块分类';

/*Table structure for table `bo_bizobjectmeta` */

DROP TABLE IF EXISTS `cl_tms`.`bo_bizobjectmeta`;

CREATE TABLE `cl_tms`.`bo_bizobjectmeta` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `boname` varchar(100) NOT NULL COMMENT 'boName#业务对象名称',
  `moduleid` int(11) DEFAULT NULL COMMENT 'moduleId#业务模块ID',
  `keyfield` varchar(30) NOT NULL COMMENT 'keyField#主键字段的属性名称',
  `codefield` varchar(30) DEFAULT NULL COMMENT 'codeField#编码字段的属性名称#一般基础资料需要配置',
  `namefield` varchar(30) DEFAULT NULL COMMENT 'nameField#名称字段的属性名称#业务对象的显示，一般基础资料需要配置',
  `parentfield` varchar(30) DEFAULT NULL COMMENT 'parentField#父级字段名#用于树形结构的数据',
  `templates` varchar(100) DEFAULT NULL COMMENT 'templates#模板表#字段可手工增加，也可先建立模板，从模板里导入',
  `dbschema` varchar(50) DEFAULT NULL COMMENT 'dbSchema#数据表所对应的schema',
  `dbtable` varchar(50) NOT NULL COMMENT 'dbTable#对应的数据库表',
  `dbidentifycolumn` varchar(30) DEFAULT NULL COMMENT 'dbIdentifyColumn#枚举表的表示字段',
  `contextrule` varchar(2000) DEFAULT NULL COMMENT 'contextRule#字段上下文规则#格式参考相应文档',
  `querycontextrule` varchar(2000) DEFAULT NULL COMMENT 'queryContextRule#查询条件字段上下文规则#格式与contextrule字段相同',
  `autoincfield` varchar(30) DEFAULT NULL COMMENT 'autoIncField#自增长字段名称',
  `dbpk` varchar(100) DEFAULT NULL COMMENT 'dbPk#数据库PK字段名称#多个字段用逗号分隔',
  `recordclass` varchar(100) DEFAULT NULL COMMENT 'recordClass#实体类名#实体类名为java的全限定名',
  `fixedindexfields` varchar(100) DEFAULT NULL COMMENT 'fixedIndexFields#固定排序字段#多个排序字段之间用逗号分隔',
  `indexfields` varchar(100) DEFAULT NULL COMMENT 'indexFields#排序字段#多个字段名用逗号分隔',
  `filter` varchar(100) DEFAULT NULL COMMENT 'filter#筛选条件#筛选条件为一个javascript表达式',
  `readonly` tinyint(1) DEFAULT '0' COMMENT 'readOnly#是否只读#1-只读，0-可编辑',
  `remark` varchar(100) DEFAULT NULL COMMENT 'remark#说明',
  `versionfield` varchar(30) DEFAULT NULL COMMENT 'versionField#版本字段的属性名称',
  PRIMARY KEY (`tenantid`,`bocode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='数据表信息';

/*Table structure for table `bo_cacheconfig` */

DROP TABLE IF EXISTS `cl_tms`.`bo_cacheconfig`;

CREATE TABLE `cl_tms`.`bo_cacheconfig` (
  `tenantid` int(11) NOT NULL DEFAULT '0' COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `location` varchar(45) NOT NULL COMMENT 'location#Cache的位置#可选值：S-Server端，B-Browser端，M-Android端',
  `updatealone` tinyint(4) DEFAULT '0' COMMENT 'updateAlone#单独查询#第一次更新时，业务对象的数据是否要单独查询，否则所有数据会打包一起查询。对于数据量比较大的，可设置为1，',
  `includefields` varchar(2000) DEFAULT NULL COMMENT 'includeFields#需缓存的字段#如果为空，则缓存所有字段',
  `excludefields` varchar(2000) DEFAULT NULL COMMENT 'excludeFields#无需缓存的字段#如果为空，则缓存所有includeFields所标识的字段',
  PRIMARY KEY (`bocode`,`location`,`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象的数据缓存配置，用于配置哪些业务对象需要缓存';

/*Table structure for table `bo_changeversion` */

DROP TABLE IF EXISTS `cl_tms`.`bo_changeversion`;

CREATE TABLE `cl_tms`.`bo_changeversion` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `version` int(11) DEFAULT NULL COMMENT 'version#变更版本号',
  PRIMARY KEY (`tenantid`,`bocode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象变更版本';

/*Table structure for table `bo_sequence` */

DROP TABLE IF EXISTS `cl_tms`.`bo_sequence`;

CREATE TABLE `cl_tms`.`bo_sequence` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `bocode` varchar(60) NOT NULL COMMENT 'boCode#业务对象',
  `fieldcode` varchar(60) NOT NULL COMMENT 'fieldCode#字段名',
  `prefixstr` varchar(30) DEFAULT NULL COMMENT 'prefixStr#单号规则前缀',
  `maxsequence` int(11) NOT NULL COMMENT 'maxSequence#最新的流水号'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='单号规则流水号(公司)';

/*Table structure for table `bo_sequencerule` */

DROP TABLE IF EXISTS `cl_tms`.`bo_sequencerule`;

CREATE TABLE `cl_tms`.`bo_sequencerule` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `ruleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ruleId#规则定义ID#自增长',
  `bocode` varchar(50) DEFAULT NULL COMMENT 'boCode#业务编号',
  `fieldcode` varchar(30) DEFAULT NULL COMMENT 'fieldCode#字段名称',
  `ruleversion` varchar(30) DEFAULT NULL COMMENT 'ruleVersion#规则版本号#一个字段的单号规则可以有多个版本，每个版本需有相应的有效期',
  `startdate` datetime DEFAULT NULL COMMENT 'startDate#有效期开始日期',
  `enddate` datetime DEFAULT NULL COMMENT 'endDate#有效期结束日期',
  `purpose` tinyint(4) DEFAULT NULL COMMENT 'purpose#使用目的#表示是用于产生单号，还是为了校验的目的，可选值：0-用于产生单号，1-用于校验',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#规则描述',
  PRIMARY KEY (`ruleid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `bo_sequenceruleitem` */

DROP TABLE IF EXISTS `cl_tms`.`bo_sequenceruleitem`;

CREATE TABLE `cl_tms`.`bo_sequenceruleitem` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ruleitemid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ruleItemId#单号规则项id#自增长',
  `ruleid` int(11) NOT NULL COMMENT 'ruleId#单号规则id',
  `itemorder` tinyint(4) NOT NULL COMMENT 'itemOrder#规则项排序号',
  `ruleitem` varchar(30) NOT NULL COMMENT 'ruleItem#规则分类#可选值： T-常量；P-连接符；F-字段；S-流水号；C-校验码',
  `itemarg` varchar(100) NOT NULL COMMENT 'itemArg#规则项参数#如果字段类型，值分为三段，用，隔开；普通字段第一个参数表示字段名，第二个表示字段类型：0普通字段，1日期字段，第三个表示需要截取的长度，日期类型为日期格式',
  PRIMARY KEY (`ruleitemid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='单号规则明细项表(公司）';

/*Table structure for table `fin_backpaiddetail` */

DROP TABLE IF EXISTS `cl_tms`.`fin_backpaiddetail`;

CREATE TABLE `cl_tms`.`fin_backpaiddetail` (
  `backpaiddetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'backPaidDetailId#回付清单明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `backpaidlistno` varchar(30) NOT NULL COMMENT 'backPaidListNo#回付清单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单号',
  PRIMARY KEY (`backpaiddetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='回付清单明细表';

/*Table structure for table `fin_backpaidlist` */

DROP TABLE IF EXISTS `cl_tms`.`fin_backpaidlist`;

CREATE TABLE `cl_tms`.`fin_backpaidlist` (
  `backpaidlistid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'backPaidListId#回付清单ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `backpaidlistno` varchar(30) NOT NULL COMMENT 'backPaidListNo#回付清单号#源自单号规则',
  `customername` varchar(60) NOT NULL COMMENT 'customerName#客户名称#寄件客户',
  `backpaidamount` decimal(10,2) NOT NULL COMMENT 'backPaidAmount#回付金额',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `paidamount` decimal(10,2) DEFAULT NULL COMMENT 'paidAmount#实收金额#即核销金额',
  `verifier` int(11) DEFAULT NULL COMMENT 'verifier#核销人',
  `verifytime` datetime DEFAULT NULL COMMENT 'verifyTime#核销时间',
  `verifystate` tinyint(4) DEFAULT NULL COMMENT 'verifyState#核销状态#可选值：0-未核销；1-已核销',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `differencestatus` tinyint(4) DEFAULT '0' COMMENT 'differenceStatus#差异记录#可选值：1-是；0-否，默认为0',
  PRIMARY KEY (`backpaidlistid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='回付清单主表';

/*Table structure for table `fin_cashinoutconfirm` */

DROP TABLE IF EXISTS `cl_tms`.`fin_cashinoutconfirm`;

CREATE TABLE `cl_tms`.`fin_cashinoutconfirm` (
  `confirmid` int(11) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT 'confirmId#确认ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点#中心（不限）或网点（不限）',
  `confirmtype` tinyint(4) NOT NULL COMMENT 'confirmType#确认类型#可选值：1 寄付现金收入；2 到付现金收入；3 回付现金收入；4 月结现金收入；5 接货现金支出；6 配载现金支出；7 送货现金支出；8 网点费用登记。  5-8四种支出都需在备用金登记表中',
  `billno` varchar(30) DEFAULT NULL COMMENT 'billNo#单号#确认类型：为1、2时运单号；3时回付清单号；4时月结单号；5时出车编号；6时配载单号；7时送货编号；8时为空',
  `costitem` varchar(100) DEFAULT NULL COMMENT 'costItem#费用',
  `amount` decimal(10,2) NOT NULL COMMENT 'amount#金额',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#操作员',
  `createtime` datetime NOT NULL COMMENT 'createTime#操作日期',
  `staffid` int(11) DEFAULT NULL COMMENT 'staffId#经手人',
  PRIMARY KEY (`confirmid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='网点现金收支确认表';

/*Table structure for table `fin_collectorder` */

DROP TABLE IF EXISTS `cl_tms`.`fin_collectorder`;

CREATE TABLE `cl_tms`.`fin_collectorder` (
  `collectorderid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'collectOrderId#收款ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `collectorderno` varchar(30) NOT NULL COMMENT 'collectOrderNo#收款单号',
  `center` varchar(30) NOT NULL COMMENT 'center#财务中心',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点#业务网点',
  `collecttype` tinyint(4) NOT NULL COMMENT 'collectType#收入种类#可选值：1 （属中心）网点业务收入；2 （属中心）客户月结转账； 3 （属中心）客户回付转账；4（属网点）客户月结现金；5（属网点）客户回付现金',
  `customername` varchar(60) DEFAULT NULL COMMENT 'customerName#客户名称',
  `billno` varchar(30) DEFAULT NULL COMMENT 'billNo#单号#collectType为1 时，此处为凭证编号；collectType为2、4时，此处为月结单号；collectType为3、5时，此处为回付清单号。',
  `collectamount` decimal(10,2) NOT NULL COMMENT 'collectAmount#收款金额',
  `paymethod` tinyint(4) NOT NULL COMMENT 'payMethod#收款方式#基础资料表支付方式中的现金、转账、POS、支票',
  `collectbranch` varchar(30) DEFAULT NULL COMMENT 'collectBranch#收款网点',
  `collector` int(11) NOT NULL COMMENT 'collector#收款人',
  `collecttime` datetime NOT NULL COMMENT 'collectTime#收款时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`collectorderid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='收款单';

/*Table structure for table `fin_goodspaymentaccount` */

DROP TABLE IF EXISTS `cl_tms`.`fin_goodspaymentaccount`;

CREATE TABLE `cl_tms`.`fin_goodspaymentaccount` (
  `accountid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'accountId#台账ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点#中心（不限）或网点（不限）',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `payamount` decimal(10,2) NOT NULL COMMENT 'payAmount#应付货款',
  `collectdifference` varchar(200) DEFAULT NULL COMMENT 'collectDifference#差异原因',
  `paytarget` varchar(60) DEFAULT NULL COMMENT 'payTarget#应付对象#下一网点（含中心）的网点代码或客户名称',
  `paymethod` int(11) DEFAULT NULL COMMENT 'payMethod#付款支付方式ID#现金与POS两种,详见基础资料',
  `paytime` datetime DEFAULT NULL COMMENT 'payTime#付款时间',
  `payer` int(11) DEFAULT NULL COMMENT 'payer#付款确认人',
  `targetcollectstate` tinyint(4) DEFAULT '0' COMMENT 'targetCollectState#收付款状态#可选值：0-待付款；1-待收款；2-已收款；',
  `targetcollecttime` datetime DEFAULT NULL COMMENT 'targetCollectTime#收款确认时间',
  `targetcollector` int(11) DEFAULT NULL COMMENT 'targetCollector#收款确认人',
  PRIMARY KEY (`accountid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='代收货款台账表';

/*Table structure for table `fin_goodspaymentcollect` */

DROP TABLE IF EXISTS `cl_tms`.`fin_goodspaymentcollect`;

CREATE TABLE `cl_tms`.`fin_goodspaymentcollect` (
  `collectid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'collectId#登记ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点#中心（不限）或网点（不限）',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `collectamount` decimal(10,2) NOT NULL COMMENT 'collectAmount#实收货款',
  `collectdate` datetime NOT NULL COMMENT 'collectDate#收款日期',
  `collector` int(11) DEFAULT NULL COMMENT 'collector#收款人',
  `collectdifference` varchar(200) DEFAULT NULL COMMENT 'collectDifference#差异原因',
  `collectstate` tinyint(4) NOT NULL COMMENT 'collectState#货款状态#可选值：1-派件已收；2-应返',
  `senderconfirm` varchar(200) DEFAULT NULL COMMENT 'senderConfirm#寄方确认说明',
  `paymethod` int(11) NOT NULL COMMENT 'payMethod#收款支付方式ID#现金与POS两种,详见基础资料',
  `updatetime` datetime NOT NULL COMMENT 'updateTime#更新时间#当前记录的更新（含新增）时间',
  `updateuser` int(11) NOT NULL COMMENT 'updateUser#更新人#当前记录的更新（含新增）用户',
  PRIMARY KEY (`collectid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='代收货款登记表';

/*Table structure for table `fin_monthlybill` */

DROP TABLE IF EXISTS `cl_tms`.`fin_monthlybill`;

CREATE TABLE `cl_tms`.`fin_monthlybill` (
  `monthlybillid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'monthlyBillId#月结单ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `monthlybillno` varchar(30) NOT NULL COMMENT 'monthlyBillNo#月结单号#源自单号规则',
  `customername` varchar(60) NOT NULL COMMENT 'customerName#客户名称#寄件客户',
  `monthlyamount` decimal(10,2) NOT NULL COMMENT 'monthlyAmount#月结金额',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `paidamount` decimal(10,2) DEFAULT NULL COMMENT 'paidAmount#实收金额#即核销金额',
  `verifier` int(11) DEFAULT NULL COMMENT 'verifier#核销人',
  `verifytime` datetime DEFAULT NULL COMMENT 'verifyTime#核销时间',
  `verifystate` tinyint(4) DEFAULT NULL COMMENT 'verifyState#核销状态#可选值：0-未核销；1-已核销',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `differencestatus` tinyint(4) DEFAULT '0' COMMENT 'differenceStatus#差异记录#可选值：1-是；0-否，默认为0',
  PRIMARY KEY (`monthlybillid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='月结单主表';

/*Table structure for table `fin_monthlybilldetail` */

DROP TABLE IF EXISTS `cl_tms`.`fin_monthlybilldetail`;

CREATE TABLE `cl_tms`.`fin_monthlybilldetail` (
  `monthlydetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'monthlyDetailId#月结单明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `monthlybillno` varchar(30) NOT NULL COMMENT 'monthlyBillNo#月结单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单号',
  PRIMARY KEY (`monthlydetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='月结单明细表';

/*Table structure for table `fin_pettycashbook` */

DROP TABLE IF EXISTS `cl_tms`.`fin_pettycashbook`;

CREATE TABLE `cl_tms`.`fin_pettycashbook` (
  `bookid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'bookId#登记ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `center` varchar(30) NOT NULL COMMENT 'center#财务中心',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点#财务中心所辖的直营一级网点',
  `inouttype` tinyint(4) NOT NULL COMMENT 'inOutType#收支类型#可选值：1 收入； 2 支出  (即直营网点的收还是支）',
  `costitem` varchar(60) DEFAULT NULL COMMENT 'costItem#费用科目',
  `beforeamount` decimal(10,2) NOT NULL COMMENT 'beforeAmount#交易前金额',
  `tradeamount` decimal(10,2) NOT NULL COMMENT 'tradeAmount#交易金额',
  `afteramount` decimal(10,2) NOT NULL COMMENT 'afterAmount#交易后金额',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `bookbranch` varchar(30) NOT NULL COMMENT 'bookBranch#登记网点',
  `booker` int(11) NOT NULL COMMENT 'booker#登记人',
  `booktime` datetime NOT NULL COMMENT 'bookTime#登记时间',
  PRIMARY KEY (`bookid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='备用金登记表';

/*Table structure for table `fin_quoteprice` */

DROP TABLE IF EXISTS `cl_tms`.`fin_quoteprice`;

CREATE TABLE `cl_tms`.`fin_quoteprice` (
  `quoteid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'quoteId#报价ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `quotename` varchar(200) NOT NULL COMMENT 'quoteName#报价名称#不能重复',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点编号',
  `calfeemode` int(11) NOT NULL COMMENT 'calFeeMode#计费方式#础资料维护的计费方式表中的weighingmethodcode',
  `getvaluemode` tinyint(4) NOT NULL COMMENT 'getValueMode#取重方式#可选值： 1- 实重；2- 进位；3- 取整；4- 四舍五入；5- 0.5进位',
  `goodstypeid` int(11) DEFAULT NULL COMMENT 'goodsTypeId#货物类型ID#关联基础资料维护的货物类型表，加载本网点所属的中心所定义的货物类型。',
  `transporttypeid` int(11) DEFAULT NULL COMMENT 'transportTypeId#运输类型ID#基础资料维护的运输类型',
  `pickupmethodid` int(11) DEFAULT NULL COMMENT 'pickupMethodId#收货方式ID#基础资料维护的收货方式',
  `shippingmethodid` int(11) DEFAULT NULL COMMENT 'shippingMethodId#送货方式ID#基础资料维护的送货方式',
  `ispaymentcollect` tinyint(4) DEFAULT '0' COMMENT 'isPaymentCollect#代收货款#可选值：1-是； 0-否',
  `isbackbill` tinyint(4) DEFAULT '0' COMMENT 'isBackBill#回单#可选值：1-是； 0-否',
  `quotetype` tinyint(4) NOT NULL COMMENT 'quoteType#报价类型#可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价',
  `customergroup` varchar(1000) DEFAULT NULL COMMENT 'customerGroup#客户组#源自客户组基础资料表，多个间用半角逗号分隔',
  `senderregion` varchar(10000) DEFAULT NULL COMMENT 'senderRegion#寄件区域#存网点，多个间用逗号分隔',
  `destinationregion` varchar(10000) NOT NULL COMMENT 'destinationRegion#目的区域#存目的地，多个间用逗号分隔',
  `minimumcharge` decimal(10,2) DEFAULT NULL COMMENT 'minimumCharge#最低收费',
  `starttime` datetime NOT NULL COMMENT 'startTime#开始时间',
  `endtime` datetime NOT NULL COMMENT 'endTime#结束时间',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`quoteid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='报价表(客户、中转、派件）';

/*Table structure for table `fin_quotepricedetail` */

DROP TABLE IF EXISTS `cl_tms`.`fin_quotepricedetail`;

CREATE TABLE `cl_tms`.`fin_quotepricedetail` (
  `detailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'detailId#报价明细ID#自增长',
  `quoteid` int(11) NOT NULL COMMENT 'quoteId#报价ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `rowno` int(11) NOT NULL COMMENT 'rowNo#序号',
  `pararange` varchar(100) NOT NULL COMMENT 'paraRange#参数范围',
  `calformula` varchar(100) NOT NULL COMMENT 'calFormula#计算公式',
  PRIMARY KEY (`detailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='报价明细表';

/*Table structure for table `fin_routepayableconfirm` */

DROP TABLE IF EXISTS `cl_tms`.`fin_routepayableconfirm`;

CREATE TABLE `cl_tms`.`fin_routepayableconfirm` (
  `confirmid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'confirmId#确认ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `payablebranch` varchar(30) NOT NULL COMMENT 'payableBranch#应付网点#即发车网点',
  `receivebranch` varchar(30) NOT NULL COMMENT 'receiveBranch#应收网点#为配载线路表中的网点，因承担了部分运费，此处需应收',
  `needpaytotal` decimal(10,2) NOT NULL COMMENT 'needPayTotal#应付金额',
  `creator` int(11) NOT NULL COMMENT 'creator#确认人',
  `createtime` datetime NOT NULL COMMENT 'createTime#确认时间',
  `confirmstate` tinyint(4) DEFAULT NULL COMMENT 'confirmState#确认状态#可选值：0 未确认；1 已确认',
  PRIMARY KEY (`confirmid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='干线费应付确认';

/*Table structure for table `fin_routepayabledetail` */

DROP TABLE IF EXISTS `cl_tms`.`fin_routepayabledetail`;

CREATE TABLE `cl_tms`.`fin_routepayabledetail` (
  `detailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'detailId#确认明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `confirmid` int(11) NOT NULL COMMENT 'confirmId#确认ID#自增长',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `needpayamount` decimal(10,2) NOT NULL COMMENT 'needPayAmount#需支付金额#该配载单下，应付网点需给应收网点的合计',
  PRIMARY KEY (`detailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='干线费应付确认明细';

/*Table structure for table `opr_tenantmodule` */

DROP TABLE IF EXISTS `cl_tms`.`opr_tenantmodule`;

CREATE TABLE `cl_tms`.`opr_tenantmodule` (
  `moduleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'moduleId#模块ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编号',
  `actioncode` varchar(50) NOT NULL COMMENT 'actionCode#业务动作编号',
  `userid` int(11) DEFAULT NULL COMMENT 'userId#操作用户Id',
  PRIMARY KEY (`moduleid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='供应商所购买的功能';

/*Table structure for table `pda_administrator` */

DROP TABLE IF EXISTS `cl_tms`.`pda_administrator`;

CREATE TABLE `cl_tms`.`pda_administrator` (
  `userid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'userId#管理员ID#自增长',
  `username` varchar(64) NOT NULL DEFAULT '' COMMENT 'userName#用户名',
  `password` varchar(64) NOT NULL DEFAULT '' COMMENT 'password#密码',
  `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT 'status#是否禁用#可选值：1 禁用；0 未禁用',
  PRIMARY KEY (`userid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='超级管理员表';

/*Table structure for table `pda_device` */

DROP TABLE IF EXISTS `cl_tms`.`pda_device`;

CREATE TABLE `cl_tms`.`pda_device` (
  `deviceserialno` int(11) NOT NULL AUTO_INCREMENT,
  `tenantid` int(11) NOT NULL COMMENT '公司编号',
  `deviceno` varchar(60) NOT NULL COMMENT 'SN设备编号',
  `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',
  `usercode` varchar(14) DEFAULT NULL COMMENT '用户编号',
  `model` varchar(60) DEFAULT NULL COMMENT '当前机型',
  `status` tinyint(4) DEFAULT NULL COMMENT 'pda状态： 0：登记 1：领用 2：维修 3：归还 4：作废',
  `snnumber` varchar(20) DEFAULT NULL COMMENT 'PDA串码',
  `receiveddate` timestamp NULL DEFAULT NULL COMMENT '实际归还日期',
  `purchesdate` timestamp NULL DEFAULT NULL COMMENT '购买日期',
  `assetsId` varchar(12) DEFAULT NULL COMMENT '资产型号',
  `returndate` timestamp NULL DEFAULT NULL COMMENT '归还日期',
  `fixeddate` timestamp NULL DEFAULT NULL COMMENT '送修时间',
  `actuallyfixdate` timestamp NULL DEFAULT NULL COMMENT '实际修好时间',
  `fixstatus` tinyint(4) DEFAULT NULL COMMENT '维修状态 0：已登记 1：维修中 2：已返厂 3：已修复 4：已返还 5：报废',
  `getdate` timestamp NULL DEFAULT NULL COMMENT '领用时间',
  `faultinfo` varchar(200) DEFAULT NULL COMMENT '故障信息',
  `isdevicemanage` tinyint(1) DEFAULT NULL COMMENT '用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录',
  PRIMARY KEY (`deviceserialno`),
  UNIQUE KEY `deviceseilno_UNIQUE` (`deviceserialno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_deviceitem` */

DROP TABLE IF EXISTS `cl_tms`.`pda_deviceitem`;

CREATE TABLE `cl_tms`.`pda_deviceitem` (
  `deviceserialno` int(11) NOT NULL,
  `deviceno` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_message` */

DROP TABLE IF EXISTS `cl_tms`.`pda_message`;

CREATE TABLE `cl_tms`.`pda_message` (
  `messageid` int(11) NOT NULL,
  `targetcode` varchar(20) DEFAULT NULL COMMENT '目标用户code或者pda串码',
  `messagecontent` text,
  `isread` tinyint(1) DEFAULT NULL COMMENT '是否已读 0：未读 1：已读',
  `sendtime` timestamp NULL DEFAULT NULL,
  `messagetype` tinyint(1) DEFAULT NULL COMMENT '消息类型： 0：公告 1：重要通知',
  `sourcecode` varchar(20) DEFAULT NULL COMMENT '发送标用户code或者pda串码',
  `issuccess` tinyint(1) DEFAULT NULL COMMENT '0:失败 1：成功',
  `targetName` varchar(45) DEFAULT NULL COMMENT '目标用户名',
  `sourceName` varchar(45) DEFAULT NULL COMMENT '发送方用户名',
  PRIMARY KEY (`messageid`),
  UNIQUE KEY `messageid_UNIQUE` (`messageid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_privilege` */

DROP TABLE IF EXISTS `cl_tms`.`pda_privilege`;

CREATE TABLE `cl_tms`.`pda_privilege` (
  `privilegeid` int(11) NOT NULL COMMENT '权限ID',
  `privilegeName` varchar(45) NOT NULL COMMENT '权限名称',
  `privilegecode` varchar(2) NOT NULL COMMENT '权限编码',
  PRIMARY KEY (`privilegeid`),
  UNIQUE KEY `privilegeid_UNIQUE` (`privilegeid`),
  UNIQUE KEY `pda_privilegecol_UNIQUE` (`privilegeName`),
  UNIQUE KEY `pda_privilegecol1_UNIQUE` (`privilegecode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_role` */

DROP TABLE IF EXISTS `cl_tms`.`pda_role`;

CREATE TABLE `cl_tms`.`pda_role` (
  `roleid` int(11) NOT NULL COMMENT '角色ID',
  `rolename` varchar(45) DEFAULT NULL COMMENT '角色名',
  `tenantid` int(11) NOT NULL,
  PRIMARY KEY (`roleid`),
  UNIQUE KEY `roleid_UNIQUE` (`roleid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_roleprivilege` */

DROP TABLE IF EXISTS `cl_tms`.`pda_roleprivilege`;

CREATE TABLE `cl_tms`.`pda_roleprivilege` (
  `roleprivilegeid` int(11) NOT NULL COMMENT '角色权限主键',
  `roleid` int(11) DEFAULT NULL COMMENT '角色ID',
  `privilegeid` int(11) DEFAULT NULL COMMENT '权限ID',
  `accessable` tinyint(1) DEFAULT NULL COMMENT '是否有权限，1代表有权限，0代表无权限',
  PRIMARY KEY (`roleprivilegeid`),
  UNIQUE KEY `roleprivilegeid_UNIQUE` (`roleprivilegeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_signbill` */

DROP TABLE IF EXISTS `cl_tms`.`pda_signbill`;

CREATE TABLE `cl_tms`.`pda_signbill` (
  `staffid` int(11) NOT NULL AUTO_INCREMENT,
  `branchcode` varchar(30) NOT NULL,
  `operatetime` varchar(14) NOT NULL COMMENT 'YYYYMMDD(24)hhmiss',
  `orderno` varchar(30) NOT NULL,
  `signedpeople` varchar(30) NOT NULL,
  `realcollectamount` decimal(10,2) DEFAULT NULL,
  `realgoodspayment` decimal(10,2) DEFAULT NULL,
  `collectdifference` varchar(200) DEFAULT NULL,
  `paymentdifference` varchar(200) DEFAULT NULL,
  `uploadtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'YYYYMMDD(24)hhmiss',
  `deviceno` varchar(14) NOT NULL,
  `status` tinyint(1) NOT NULL COMMENT '上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `photograph` tinyint(4) DEFAULT NULL,
  PRIMARY KEY (`staffid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_tenant_privilege` */

DROP TABLE IF EXISTS `cl_tms`.`pda_tenant_privilege`;

CREATE TABLE `cl_tms`.`pda_tenant_privilege` (
  `tenantPrivilegeId` int(11) NOT NULL,
  `tenantId` int(11) NOT NULL,
  `privilegeId` int(2) NOT NULL,
  `accessable` tinyint(1) NOT NULL,
  PRIMARY KEY (`tenantPrivilegeId`),
  UNIQUE KEY `tenantPrivilegeId_UNIQUE` (`tenantPrivilegeId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pda_transitbill` */

DROP TABLE IF EXISTS `cl_tms`.`pda_transitbill`;

CREATE TABLE `cl_tms`.`pda_transitbill` (
  `pickupuserid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `branchcode` varchar(30) NOT NULL COMMENT 'name',
  `operatetime` varchar(14) NOT NULL COMMENT 'YYYYMMDD(24)hhmiss',
  `orderno` varchar(30) NOT NULL,
  `uploadtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'YYYYMMDD(24)hhmiss',
  `deviceno` varchar(14) NOT NULL,
  `weight` decimal(10,2) DEFAULT NULL,
  `volume` decimal(10,2) DEFAULT NULL,
  `sitecode` varchar(30) NOT NULL,
  `customerid` int(11) NOT NULL COMMENT '1-提货客户，2-客户',
  `truckno` int(11) NOT NULL COMMENT '1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型',
  `servicemode` varchar(45) DEFAULT NULL,
  `status` char(1) NOT NULL COMMENT '上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `scantype` int(2) NOT NULL COMMENT '02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单收件，11回单发件，12回单返还',
  `photograph` tinyint(4) DEFAULT NULL,
  PRIMARY KEY (`pickupuserid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `pub_branch` */

DROP TABLE IF EXISTS `cl_tms`.`pub_branch`;

CREATE TABLE `cl_tms`.`pub_branch` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID#自增长',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点编号#禁止重复',
  `parentbranch` varchar(30) DEFAULT NULL COMMENT 'parentBranch#上级网点',
  `branchname` varchar(60) NOT NULL COMMENT 'branchName#网点名称',
  `innercode` varchar(20) NOT NULL COMMENT 'innerCode#内部网点编码#同行网点时为空，且仅供开发使用。按级别严格编码，每级两位长度，上级编码为当前的前缀。先纯数字、再数字字母、再纯字母。例：中国：01； 华南（大区）：0101；  广东：010101；  珠三角（片区）： 01010101；深圳：01010102...',
  `branchtype` tinyint(4) NOT NULL COMMENT 'branchType#网点类型#可选值：1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行',
  `issettlementcenter` tinyint(4) NOT NULL COMMENT 'isSettlementCenter#是否财务中心#可选值： 1-是  0-否#仅中心可备选',
  `settlementcenter` varchar(30) DEFAULT NULL COMMENT 'settlementCenter#所属财务中心# 不是财务中心的中心、或一级网点， 他们所属的财务中心',
  `largearea` varchar(30) DEFAULT NULL COMMENT 'largeArea#大区#对应区域等级： 15- 大区',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省#对应区域等级： 20- 省\\直辖市\\自治区\\州（国外）',
  `area` varchar(30) DEFAULT NULL COMMENT 'area#片区#对应区域等级： 25- 片区',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#地级市#对应区域等级：30-  地级市\\自治州',
  `district` varchar(30) DEFAULT NULL COMMENT 'district#区县# 对应区域等级： 40- 区\\县',
  `managemode` tinyint(4) NOT NULL COMMENT 'manageMode#管理方式#可选值：1- 直营； 2- 加盟',
  `stowagerights` tinyint(4) NOT NULL COMMENT 'stowageRights#配载权限#可选值：1- 短驳； 2- 干线',
  `currencyid` int(11) NOT NULL COMMENT 'currencyId#币种id#源自中心币种表',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#负责人',
  `chieftel` varchar(60) DEFAULT NULL COMMENT 'chiefTel#负责人电话#多个号码间用半角逗号隔开，禁存其它符号',
  `servicetel` varchar(60) DEFAULT NULL COMMENT 'serviceTel#客服电话#多个号码间用半角逗号隔开，禁存其它符号',
  `transferpwd` varchar(100) DEFAULT NULL COMMENT 'transferPwd#转账密码',
  `isfreightcollect` tinyint(4) NOT NULL COMMENT 'isFreightCollect#是否到付#可选值：1-支持到付； 0-不支持',
  `ispaymentcollect` tinyint(4) NOT NULL COMMENT 'isPaymentCollect#代收货款#可选值：1-是； 0-否',
  `paymentcollectlimit` float DEFAULT NULL COMMENT 'paymentCollectLimit#代收金额额度#支持代收货款时，该字段有效',
  `dispatchrange` varchar(2000) DEFAULT NULL COMMENT 'dispatchRange#送货范围',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL COMMENT 'isEnabled#是否启用#可选值:1-已启用； 0-未启用',
  PRIMARY KEY (`tenantid`,`branchcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='网点维护（中心）';

/*Table structure for table `pub_bulletin` */

DROP TABLE IF EXISTS `cl_tms`.`pub_bulletin`;

CREATE TABLE `cl_tms`.`pub_bulletin` (
  `bulletinid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'bulletinId#公告ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `publishbranchcode` varchar(30) NOT NULL COMMENT 'publishBranchCode#发布网点',
  `receivebranchcode` varchar(10000) NOT NULL COMMENT 'receiveBranchCode#适用网点#多个网点编号间用逗号隔开',
  `bulletinname` varchar(200) NOT NULL COMMENT 'bulletinName#公告名称',
  `bulletincontent` text COMMENT 'bulletinContent#公告内容',
  `attachname` varchar(100) DEFAULT NULL COMMENT 'attachName#文件名',
  `attachurl` varchar(200) DEFAULT NULL COMMENT 'attachUrl#附件URL',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人#存用户id',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间#格式：yyyy-mm',
  `state` tinyint(4) NOT NULL COMMENT 'state#公告状态#可选值：0-待阅读；1-阅读中',
  PRIMARY KEY (`bulletinid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='公告';

/*Table structure for table `pub_bulletinreadrecord` */

DROP TABLE IF EXISTS `cl_tms`.`pub_bulletinreadrecord`;

CREATE TABLE `cl_tms`.`pub_bulletinreadrecord` (
  `recordid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'recordId#公告阅读记录ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bulletinid` int(11) NOT NULL COMMENT 'bulletinId#公告ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#阅读网点',
  `userid` int(11) NOT NULL COMMENT 'userId#用户ID',
  `readtime` datetime NOT NULL COMMENT 'readTime#阅读时间#格式：yyyy-mm-dd hh24:mi:ss',
  PRIMARY KEY (`recordid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='公告阅读记录表';

/*Table structure for table `pub_childbillstart` */

DROP TABLE IF EXISTS `cl_tms`.`pub_childbillstart`;

CREATE TABLE `cl_tms`.`pub_childbillstart` (
  `recordid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'recordId#记录ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `aschildbill` tinyint(1) NOT NULL COMMENT 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`recordid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='子单起始（公司）';

/*Table structure for table `pub_companyarea` */

DROP TABLE IF EXISTS `cl_tms`.`pub_companyarea`;

CREATE TABLE `cl_tms`.`pub_companyarea` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `areacode` varchar(30) NOT NULL COMMENT 'areaCode#区域',
  `areaname` varchar(60) NOT NULL COMMENT 'areaName#区域名称#同一父级区域下的区域名称禁止重复',
  `arealevel` varchar(2) NOT NULL COMMENT 'areaLevel#区域等级#可选值：10- 国家； 15- 大区； 20- 省\\直辖市\\自治区\\州（国外）； 25- 片区； 30-  地级市\\自治州；  40- 区\\县； 50- 乡\\镇\\街道',
  `parentarea` varchar(30) DEFAULT NULL COMMENT 'parentArea#上级区域',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`tenantid`,`areacode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='公司区域：即“地址表”（公司）， 存储公司的各区域划分信息';

/*Table structure for table `pub_currency` */

DROP TABLE IF EXISTS `cl_tms`.`pub_currency`;

CREATE TABLE `cl_tms`.`pub_currency` (
  `currencyid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'currencyId#币种ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `currencycode` varchar(3) NOT NULL COMMENT 'currencyCode#币种编码',
  `currencyname` varchar(60) NOT NULL COMMENT 'currencyName#币种名称',
  `rate` float NOT NULL COMMENT 'rate#汇率',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`currencyid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='币种（公司）';

/*Table structure for table `pub_customer` */

DROP TABLE IF EXISTS `cl_tms`.`pub_customer`;

CREATE TABLE `cl_tms`.`pub_customer` (
  `customerid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'customerId#客户ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `customercode` varchar(14) DEFAULT NULL COMMENT 'customerCode#客户编号',
  `customername` varchar(60) NOT NULL COMMENT 'customerName#客户名称',
  `customershortname` varchar(60) DEFAULT NULL COMMENT 'customerShortName#客户简称',
  `customertypeid` int(11) DEFAULT NULL COMMENT 'customerTypeId#客户类型',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#电话#多个号码间用半角逗号隔开，禁存其它符号',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#负责人',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `contacttel` varchar(60) DEFAULT NULL COMMENT 'contactTel#联系电话#多个号码间用半角逗号隔开，禁存其它符号',
  `salesman` int(11) DEFAULT NULL COMMENT 'salesman#业务员#员工ID',
  `settlementtypeid` int(11) DEFAULT NULL COMMENT 'settlementTypeId#结算类型',
  `bankaccount` varchar(30) DEFAULT NULL COMMENT 'bankAccount#银行帐号',
  `settlementperiod` varchar(2) DEFAULT NULL COMMENT 'settlementPeriod#结算周期#5、7、10、15、30，代表天数',
  `settlementfrom` varchar(2) DEFAULT NULL COMMENT 'settlementFrom#出账单日#表示从结算周期后的第几天开始生成账单',
  `receiptprovince` varchar(30) DEFAULT NULL COMMENT 'receiptProvince#接货地址所属省#对应区域等级： 20- 省\\直辖市\\自治区\\州（国外）',
  `receiptcity` varchar(30) DEFAULT NULL COMMENT 'receiptCity#接货地址所属市#对应区域等级：30-  地级市\\自治州',
  `receiptdistrict` varchar(30) DEFAULT NULL COMMENT 'receiptDistrict#接货地址所属区县#对应区域等级： 40- 区\\县',
  `receiptplace` varchar(200) DEFAULT NULL COMMENT 'receiptPlace#接货地址',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址',
  `maxarreasamount` float DEFAULT NULL COMMENT 'maxArreasAmount#最大欠款额度',
  `arreasamount` float DEFAULT NULL COMMENT 'arreasAmount#已欠款',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`customerid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户（网点）';

/*Table structure for table `pub_customergroup` */

DROP TABLE IF EXISTS `cl_tms`.`pub_customergroup`;

CREATE TABLE `cl_tms`.`pub_customergroup` (
  `groupid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'groupId#客户组ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `groupname` varchar(100) NOT NULL COMMENT 'groupName#客户组名称',
  `customer` varchar(10000) DEFAULT NULL COMMENT '客户id，多个以,分开',
  PRIMARY KEY (`groupid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户组（网点）';

/*Table structure for table `pub_customertype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_customertype`;

CREATE TABLE `cl_tms`.`pub_customertype` (
  `customertypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'customerTypeId#客户类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `customertypecode` varchar(14) NOT NULL COMMENT 'customerTypeCode#客户类型编号',
  `customertypename` varchar(60) NOT NULL COMMENT 'customerTypeName#客户类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`customertypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户类型（中心）';

/*Table structure for table `pub_department` */

DROP TABLE IF EXISTS `cl_tms`.`pub_department`;

CREATE TABLE `cl_tms`.`pub_department` (
  `deptid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'deptId#部门ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `deptcode` varchar(14) NOT NULL COMMENT 'deptCode#部门编号',
  `deptname` varchar(60) NOT NULL COMMENT 'deptName#部门名称',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `parentid` int(11) DEFAULT NULL COMMENT 'parentId#上级部门',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#电话#多个号码间用半角逗号隔开，禁存其它符号',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#部门负责人',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`deptid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='部门（网点）';

/*Table structure for table `pub_destination` */

DROP TABLE IF EXISTS `cl_tms`.`pub_destination`;

CREATE TABLE `cl_tms`.`pub_destination` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `destinationcode` varchar(30) NOT NULL COMMENT 'destinationCode#目的地编号',
  `destinationname` varchar(60) NOT NULL COMMENT 'destinationName#目的地名称',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#市',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`tenantid`,`destinationcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='目的地资料表（租户），维护时挂在网点下';

/*Table structure for table `pub_fee` */

DROP TABLE IF EXISTS `cl_tms`.`pub_fee`;

CREATE TABLE `cl_tms`.`pub_fee` (
  `feeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'feeId#费用ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `feecode` varchar(14) NOT NULL COMMENT 'feeCode#费用编号',
  `feename` varchar(60) NOT NULL COMMENT 'feeName#费用名称',
  `feetype` int(11) NOT NULL COMMENT 'feeType#费用类型#可选值：1-应收； 2-应付',
  `stage` tinyint(4) NOT NULL COMMENT 'stage#业务环节#可选值：1-订单 2-接货 3-运单 4-短驳 5-干线 6-中转 7-送货 8-自提',
  `counttype` varchar(200) NOT NULL COMMENT 'countType#统计类型#手工输入',
  `isdefault` varchar(45) DEFAULT NULL COMMENT 'isDefault#是否默认#可选值：1-是；0-否',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL COMMENT 'isEnabled#是否启用#可选值:1-已启用；0-未启用',
  PRIMARY KEY (`feeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='费用定义（公司）';

/*Table structure for table `pub_goods` */

DROP TABLE IF EXISTS `cl_tms`.`pub_goods`;

CREATE TABLE `cl_tms`.`pub_goods` (
  `goodsid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'goodsId#货物ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `goodscode` varchar(14) NOT NULL COMMENT 'goodsCode#货物编号',
  `goodsname` varchar(200) NOT NULL COMMENT 'goodsName#货物名称',
  `goodstypeid` int(11) NOT NULL COMMENT 'goodsTypeId#货物类型',
  `packagetypeid` int(11) NOT NULL COMMENT 'packageTypeId#包装类型',
  `weighingmethodid` int(11) NOT NULL COMMENT 'weighingMethodId#计重方式',
  `unitweight` float DEFAULT NULL COMMENT 'unitWeight#单件重量(kg)',
  `unitvolume` float DEFAULT NULL COMMENT 'unitVolume#单件体积(m³)',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`goodsid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='货物（网点）';

/*Table structure for table `pub_goodstype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_goodstype`;

CREATE TABLE `cl_tms`.`pub_goodstype` (
  `goodstypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'goodsTypeId#货物类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `goodstypecode` varchar(14) NOT NULL COMMENT 'goodsTypeCode#货物类型编号',
  `goodstypename` varchar(60) NOT NULL COMMENT 'goodsTypeName#货物类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`goodstypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='货物类型（公司）';

/*Table structure for table `pub_ordernorule` */

DROP TABLE IF EXISTS `cl_tms`.`pub_ordernorule`;

CREATE TABLE `cl_tms`.`pub_ordernorule` (
  `noruleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'noRuleId#单号规则ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `norulecode` varchar(14) NOT NULL COMMENT 'noRuleCode#单号规则编号',
  `norulename` varchar(60) NOT NULL COMMENT 'noRuleName#单号规则名称',
  `ordernotype` tinyint(4) NOT NULL COMMENT 'orderNoType#单号类型#可选值：1- 主单；2- 子单；3- 回单，  目前只支持2子单',
  `totallength` int(11) NOT NULL COMMENT 'totalLength#总长度',
  `prefix` varchar(10) DEFAULT NULL COMMENT 'preFix#前缀',
  `postfix` varchar(10) DEFAULT NULL COMMENT 'postFix#后缀',
  `connector` varchar(10) DEFAULT NULL COMMENT 'connector#连接符',
  `showtotalpackages` tinyint(4) NOT NULL COMMENT 'showTotalPackages#显示总件数#可选值: 1-显示；  0-不显示',
  `containsequence` tinyint(4) NOT NULL COMMENT 'containSequence#包含序号#可选值：1- 是； 0- 否， ，  目前只支持1是',
  `sequencelength` varchar(45) DEFAULT NULL COMMENT 'sequenceLength#序号长度',
  `sequencebeforepackages` varchar(45) DEFAULT NULL COMMENT 'sequenceBeforePackages#序号在总件数前#可选值： 1- 是； 0-否。   ',
  `labelsaspackages` tinyint(4) NOT NULL COMMENT 'labelsAsPackages#标签数与件数一致#可选值：1 或 0。  为1时，子标签数=总件数；  为0时，子标签数=总件数-1',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL COMMENT 'isEnabled#是否启用#可选值:1-已启用； 0-未启用',
  PRIMARY KEY (`noruleid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='（子）单号规则（暂闲置）';

/*Table structure for table `pub_packagetype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_packagetype`;

CREATE TABLE `cl_tms`.`pub_packagetype` (
  `packagetypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'packageTypeId#包装类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `packagetypecode` varchar(14) NOT NULL COMMENT 'packageTypeCode#包装类型编码',
  `packagetypename` varchar(60) NOT NULL COMMENT 'packageTypeName#包装类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`packagetypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='包装类型（公司）';

/*Table structure for table `pub_paymethod` */

DROP TABLE IF EXISTS `cl_tms`.`pub_paymethod`;

CREATE TABLE `cl_tms`.`pub_paymethod` (
  `paymethodid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'payMethodId#支付方式ID#自增长',
  `paymethodcode` varchar(14) NOT NULL COMMENT 'payMethodCode#支付方式编号',
  `paymethodname` varchar(60) NOT NULL COMMENT 'payMethodName#支付方式名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`paymethodid`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8 COMMENT='支付方式（公司）';

/*Table structure for table `pub_pickupmethod` */

DROP TABLE IF EXISTS `cl_tms`.`pub_pickupmethod`;

CREATE TABLE `cl_tms`.`pub_pickupmethod` (
  `pickupmethodid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'pickupMethodId#收货方式ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `pickupmethodcode` varchar(14) NOT NULL COMMENT 'pickupMethodCode#收货方式代码',
  `pickupmethodname` varchar(60) NOT NULL COMMENT 'pickupMethodName#收货方式名称',
  `needpickup` tinyint(4) NOT NULL COMMENT 'needPickup#需要接货#可选值：1-需接货； 0-无需接货',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`pickupmethodid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='收货方式（公司）';

/*Table structure for table `pub_position` */

DROP TABLE IF EXISTS `cl_tms`.`pub_position`;

CREATE TABLE `cl_tms`.`pub_position` (
  `positionid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'positionId#职位ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `positioncode` varchar(14) NOT NULL COMMENT 'positionCode#职位编号',
  `positionname` varchar(60) NOT NULL COMMENT 'positionName#职位名称',
  `positionlevel` varchar(2) NOT NULL COMMENT 'positionLevel#职级#可选值：positionLevel#职级#可选值：0- 一级，1- 二级，2- 三级．．．9- 十级（一级最大）',
  `deptid` int(11) NOT NULL COMMENT 'deptId#部门',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `state` tinyint(4) DEFAULT NULL COMMENT 'state#状态#可选值：1-有效； 0-无效。  默认为1',
  PRIMARY KEY (`positionid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='职位（网点）';

/*Table structure for table `pub_printtemplate` */

DROP TABLE IF EXISTS `cl_tms`.`pub_printtemplate`;

CREATE TABLE `cl_tms`.`pub_printtemplate` (
  `templateid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'templateId#模板ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `templatename` varchar(100) NOT NULL COMMENT 'templateName#模板名称',
  `backimagename` varchar(100) DEFAULT NULL COMMENT 'backImageName#背景图片名称',
  `backimagenameurl` varchar(150) DEFAULT NULL COMMENT 'backImageNameUrl#背景图片名称Url地址',
  `ordertype` tinyint(4) NOT NULL DEFAULT '2' COMMENT 'orderType#单据类型#可选值：1-运单； 2-子单',
  `isdefault` tinyint(4) NOT NULL COMMENT 'isDefault#是否默认#可选值：1-是；0-否。 中心只能有一个默认',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) DEFAULT NULL COMMENT 'creator#创建人',
  `createtime` datetime DEFAULT NULL COMMENT 'createTime#创建时间',
  `interfaceversion` varchar(30) DEFAULT NULL COMMENT 'interfaceVersion#接口版本',
  `pageheight` int(11) DEFAULT NULL COMMENT 'pageHeight#页高',
  `pagewidth` int(11) DEFAULT NULL COMMENT 'pageWidth#页宽',
  `rows` int(11) DEFAULT NULL COMMENT 'rows#行数',
  `columns` int(11) DEFAULT NULL COMMENT 'columns#列数',
  `rowspace` int(11) DEFAULT NULL COMMENT 'rowSpace#行间距',
  `columnspace` int(11) DEFAULT NULL COMMENT 'columnSpace#列间距',
  `topmargin` int(11) DEFAULT NULL COMMENT 'topMargin#上边距',
  `leftmargin` int(11) DEFAULT NULL COMMENT 'leftMargin#左边距',
  `bwidth` int(11) DEFAULT NULL COMMENT 'bWidth#标签宽度',
  `bheight` int(11) DEFAULT NULL COMMENT 'bHeight#标签高度',
  `islabel` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'isLabel#标签打印#可选值：1-是；0-否，默认为0',
  PRIMARY KEY (`templateid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='打印模板表（公司）';

/*Table structure for table `pub_printtext` */

DROP TABLE IF EXISTS `cl_tms`.`pub_printtext`;

CREATE TABLE `cl_tms`.`pub_printtext` (
  `textid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'textId#模板明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `templateid` int(11) NOT NULL COMMENT 'templateId#模板Id',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `coordinatex` float NOT NULL COMMENT 'coordinateX#X坐标',
  `coordinatey` float NOT NULL COMMENT 'coordinateY#Y坐标',
  `width` float NOT NULL COMMENT 'width#宽度',
  `visible` tinyint(4) NOT NULL COMMENT 'visible#是否可见#可选值：1-可见； 0-不可见',
  `fontname` varchar(30) DEFAULT NULL COMMENT 'fontName#字体名',
  `fontsize` int(11) DEFAULT NULL COMMENT 'fontSize#字体大小',
  `fontcolor` varchar(30) DEFAULT NULL COMMENT 'fontColor#字体颜色',
  `fontstyle` varchar(100) DEFAULT NULL COMMENT 'fontStyle#字体样式',
  `type` tinyint(4) DEFAULT NULL COMMENT 'type#打印类型#可选值：1-单行文本；2-多行文本；3-条形码',
  `barcodetype` varchar(60) DEFAULT NULL COMMENT 'barcodeType#条码类型#录入实际的条码类型',
  `barcodeshowtext` tinyint(4) DEFAULT NULL COMMENT 'barcodeShowText#显示条码字符#可选值：1-是；0-否 ',
  PRIMARY KEY (`textid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='打印明细表（公司）';

/*Table structure for table `pub_quoteregion` */

DROP TABLE IF EXISTS `cl_tms`.`pub_quoteregion`;

CREATE TABLE `cl_tms`.`pub_quoteregion` (
  `regionid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'regionId#区域组ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `regionname` varchar(100) NOT NULL COMMENT 'regionName#区域组名称',
  `regiontype` tinyint(4) NOT NULL COMMENT 'regionType#区域组类型：1-寄件区域； 2-目的区域',
  `destination` varchar(10000) NOT NULL COMMENT 'destination#目的地#多个destinationCode以逗号拼接',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#网点代码',
  PRIMARY KEY (`regionid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='报价区域组表（公司）';

/*Table structure for table `pub_reporttemplate` */

DROP TABLE IF EXISTS `cl_tms`.`pub_reporttemplate`;

CREATE TABLE `cl_tms`.`pub_reporttemplate` (
  `reporttemplateid` int(11) NOT NULL AUTO_INCREMENT COMMENT '模板主键',
  `tenantid` int(11) DEFAULT NULL COMMENT '租户id',
  `tempaltename` varchar(45) NOT NULL COMMENT '模板名称',
  `tablerelationship` varchar(100) DEFAULT NULL COMMENT '表关系',
  `createdby` int(11) DEFAULT NULL COMMENT '创建人',
  `createtime` datetime DEFAULT NULL COMMENT '创建时间',
  `templatexml` text,
  PRIMARY KEY (`reporttemplateid`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8 COMMENT='报表模板主表';

/*Table structure for table `pub_reporttemplatetable` */

DROP TABLE IF EXISTS `cl_tms`.`pub_reporttemplatetable`;

CREATE TABLE `cl_tms`.`pub_reporttemplatetable` (
  `reporttableid` int(11) NOT NULL AUTO_INCREMENT,
  `reporttemplateid` int(11) NOT NULL,
  `tablename` varchar(45) DEFAULT NULL,
  `talbealias` varchar(45) DEFAULT NULL,
  `ismaster` tinyint(4) DEFAULT NULL COMMENT '是否是主表：1是，0否',
  PRIMARY KEY (`reporttableid`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8 COMMENT='打印模板相关的表信息';

/*Table structure for table `pub_reportuserdefinedfield` */

DROP TABLE IF EXISTS `cl_tms`.`pub_reportuserdefinedfield`;

CREATE TABLE `cl_tms`.`pub_reportuserdefinedfield` (
  `reporttemplatedetailid` int(11) NOT NULL AUTO_INCREMENT,
  `reporttemplateid` int(11) NOT NULL COMMENT '主模板id',
  `userdefinedfieddname` varchar(45) DEFAULT NULL COMMENT '用户自定义字段名称',
  `userdefinedfieldvalue` varchar(45) DEFAULT NULL COMMENT '用户自定义字段值',
  PRIMARY KEY (`reporttemplatedetailid`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8 COMMENT='报表子表，用来保存模板自定义的信息';

/*Table structure for table `pub_servicefee` */

DROP TABLE IF EXISTS `cl_tms`.`pub_servicefee`;

CREATE TABLE `cl_tms`.`pub_servicefee` (
  `feeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'feeId#手续费ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `feecode` varchar(14) NOT NULL COMMENT 'feeCode#手续费编号',
  `feename` varchar(60) NOT NULL COMMENT 'feeName#手续费名称#可选值：货款；  保费',
  `rate` float(11,4) NOT NULL COMMENT 'rate#费率',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`feeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='手续费（中心）';

/*Table structure for table `pub_settlementtype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_settlementtype`;

CREATE TABLE `cl_tms`.`pub_settlementtype` (
  `settlementtypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'settlementTypeId#结算类型ID#自增长',
  `settlementtypecode` varchar(14) NOT NULL COMMENT 'settlementTypeCode#结算类型编号',
  `settlementtypename` varchar(60) NOT NULL COMMENT 'settlementTypeName#结算类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`settlementtypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COMMENT='结算类型（全局）';

/*Table structure for table `pub_shippingmethod` */

DROP TABLE IF EXISTS `cl_tms`.`pub_shippingmethod`;

CREATE TABLE `cl_tms`.`pub_shippingmethod` (
  `shippingmethodid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'shippingMethodId#送货方式ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `shippingmethodcode` varchar(14) NOT NULL COMMENT 'shippingMethodCode#送货方式编码',
  `shippingmethodname` varchar(60) NOT NULL COMMENT 'shippingMethodName#送货方式名称',
  `shippingtype` tinyint(4) NOT NULL COMMENT 'shippingType#送货方式#可选值：1-自提；2-送货',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`shippingmethodid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='送货方式（公司）';

/*Table structure for table `pub_staff` */

DROP TABLE IF EXISTS `cl_tms`.`pub_staff`;

CREATE TABLE `cl_tms`.`pub_staff` (
  `staffid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'staffId#员工ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `staffcode` varchar(14) NOT NULL COMMENT 'staffCode#员工编号',
  `staffname` varchar(30) NOT NULL COMMENT 'staffName#员工姓名',
  `stafftypeid` int(11) NOT NULL COMMENT 'staffTypeId#员工类型',
  `sex` tinyint(4) NOT NULL COMMENT 'sex#性别#可选值：1-男； 2-女； 0-未知',
  `birthday` date DEFAULT NULL COMMENT 'birthday#出生年月#格式为yyyy-mm-dd，默认sysdate',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `deptid` int(11) NOT NULL COMMENT 'deptId#所属部门',
  `mobile` varchar(11) NOT NULL COMMENT 'mobile#手机',
  `positionid` int(11) NOT NULL COMMENT 'positionId#职位',
  `domiciledarea` varchar(30) DEFAULT NULL COMMENT 'domiciledArea#户籍所在地#源自公司区域表，到“区/县”一级',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址#区域下的详细地址',
  `idnumber` varchar(18) DEFAULT NULL COMMENT 'idNumber#身份证号',
  `pdapwd` varchar(100) DEFAULT NULL COMMENT 'pdaPwd#PDA密码',
  `emergencycontactor` varchar(30) DEFAULT NULL COMMENT 'emergencyContactor#紧急联系人',
  `emergencycontacttel` varchar(60) DEFAULT NULL COMMENT 'emergencyContactTel#紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `state` tinyint(4) NOT NULL COMMENT 'state#状态#可选值：1-在职；0-离职；2-休假',
  `pushaccount` varchar(20) DEFAULT 'NULL' COMMENT 'APP云推送唯一值',
  `rolename` varchar(40) DEFAULT 'NULL' COMMENT '角色名称，如果空代表没有任何权限',
  `updated` tinyint(1) DEFAULT NULL COMMENT '该记录是否可更新',
  PRIMARY KEY (`staffid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='员工（网点）';

/*Table structure for table `pub_stafftype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_stafftype`;

CREATE TABLE `cl_tms`.`pub_stafftype` (
  `stafftypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'staffTypeId#员工类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stafftypecode` varchar(14) NOT NULL COMMENT 'staffTypeCode#类型编号',
  `stafftypename` varchar(60) NOT NULL COMMENT 'staffTypeName#类型名称',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`stafftypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='员工类型（网点）';

/*Table structure for table `pub_transporttype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_transporttype`;

CREATE TABLE `cl_tms`.`pub_transporttype` (
  `transporttypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'transportTypeId#运输类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `transporttypecode` varchar(14) NOT NULL COMMENT 'transportTypeCode#运输编码',
  `transporttypename` varchar(60) NOT NULL COMMENT 'transportTypeName#运输名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`transporttypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运输类型（公司）';

/*Table structure for table `pub_troubletype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_troubletype`;

CREATE TABLE `cl_tms`.`pub_troubletype` (
  `troubletypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'troubleTypeId#问题件类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `troubletypecode` varchar(14) NOT NULL COMMENT 'troubleTypeCode#问题件类型编号',
  `troubletypename` varchar(60) NOT NULL COMMENT 'troubleTypeName#问题件类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `sysdefined` tinyint(1) DEFAULT '0' COMMENT 'sysDefined#是否系统数据#可选值：1-系统数据,0-用户数据#系统数据用户不可编辑',
  PRIMARY KEY (`troubletypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='问题件类型（公司）';

/*Table structure for table `pub_user` */

DROP TABLE IF EXISTS `cl_tms`.`pub_user`;

CREATE TABLE `cl_tms`.`pub_user` (
  `userid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'userId#用户ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `staffid` int(11) DEFAULT NULL COMMENT 'staffId#员工ID',
  `usercode` varchar(30) NOT NULL COMMENT 'userCode#用户编码',
  `isadmin` tinyint(4) DEFAULT '0' COMMENT 'isAdmin#是否管理员#可选值：0-普通用户，1-管理员，管理员可创建用户，授权',
  `username` varchar(30) NOT NULL COMMENT 'userName#用户名',
  `password` varchar(100) NOT NULL COMMENT 'password#用户密码',
  `tel` varchar(11) NOT NULL COMMENT 'tel#电话号码',
  `pushaccount` varchar(45) DEFAULT NULL COMMENT 'APP云推送唯一值',
  `computermarkup` varchar(50) DEFAULT NULL COMMENT 'computerMarkup#计算机标识#读自硬件，不可手工修改',
  `computermarkupenabled` tinyint(4) DEFAULT NULL COMMENT 'computerMarkupEnabled#计算机启用标识#可选值：1- 已启用；0- 未启用#默认为0未启用时： 用户不可以通过不同计算机同时登录系统。',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL COMMENT 'isEnabled#是否启用#可选值: 1-启用； 0-未启用',
  PRIMARY KEY (`userid`)
) ENGINE=InnoDB AUTO_INCREMENT=71 DEFAULT CHARSET=utf8 COMMENT='用户定义（网点）';

/*Table structure for table `pub_vehicle` */

DROP TABLE IF EXISTS `cl_tms`.`pub_vehicle`;

CREATE TABLE `cl_tms`.`pub_vehicle` (
  `vehicleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'vehicleId#车辆ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `vehicleno` varchar(10) NOT NULL COMMENT 'vehicleNo#车牌号',
  `supplierid` int(11) NOT NULL COMMENT 'supplierId#所属供应商',
  `vehicletypeid` int(11) NOT NULL COMMENT 'vehicleTypeId#车辆类型',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#联系电话#多个号码间用半角逗号隔开，禁存其它符号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`vehicleid`),
  KEY `fk_vehicleinfo(center)车辆信息维护（中心）_vehicl_idx` (`supplierid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='车辆信息维护（中心）';

/*Table structure for table `pub_vehiclesupplier` */

DROP TABLE IF EXISTS `cl_tms`.`pub_vehiclesupplier`;

CREATE TABLE `cl_tms`.`pub_vehiclesupplier` (
  `supplierid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'supplierId#车辆供应商ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `suppliercode` varchar(14) NOT NULL COMMENT 'supplierCode#供应商编号',
  `suppliername` varchar(60) NOT NULL COMMENT 'supplierName#供应商名称',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#联系电话#多个号码间用半角逗号隔开，禁存其它符号',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#负责人',
  `settlementperiod` varchar(3) NOT NULL COMMENT 'settlementPeriod#结算周期#正整数转换来的字符串',
  `bankaccount` varchar(30) DEFAULT NULL COMMENT 'bankAccount#银行帐号',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省#对应区域等级：20-省\\直辖市\\自治区\\州（国外）',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#市#对应区域等级：30-地级市\\自治州',
  `district` varchar(30) DEFAULT NULL COMMENT 'district#区县#对应区域等级：40-区\\县',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`supplierid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='车辆供应商（中心）';

/*Table structure for table `pub_vehicletype` */

DROP TABLE IF EXISTS `cl_tms`.`pub_vehicletype`;

CREATE TABLE `cl_tms`.`pub_vehicletype` (
  `vehicletypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'vehicleTypeId#车辆类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `vehicletypecode` varchar(14) NOT NULL COMMENT 'vehicleTypeCode#车辆类型编号',
  `vehicletypename` varchar(60) NOT NULL COMMENT 'vehicleTypeName#车辆类型名称',
  `weightcapacity` float(11,2) NOT NULL COMMENT 'weightCapacity#吨位(吨)',
  `volumecapacity` float(11,2) DEFAULT NULL COMMENT 'volumeCapacity#容量(m3)',
  `length` float(11,2) NOT NULL COMMENT 'length#长度(m)',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`vehicletypeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='车辆类型（中心）';

/*Table structure for table `pub_weighingmethod` */

DROP TABLE IF EXISTS `cl_tms`.`pub_weighingmethod`;

CREATE TABLE `cl_tms`.`pub_weighingmethod` (
  `weighingmethodid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'weighingMethodId#计费方式ID#自增长',
  `weighingmethodcode` varchar(14) NOT NULL COMMENT 'weighingMethodCode#计费方式编号',
  `weighingmethodname` varchar(60) NOT NULL COMMENT 'weighingMethodName#计费方式名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`weighingmethodid`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8 COMMENT='计费方式（全局）';

/*Table structure for table `st_arrivaldifference` */

DROP TABLE IF EXISTS `cl_tms`.`st_arrivaldifference`;

CREATE TABLE `cl_tms`.`st_arrivaldifference` (
  `arrivaldifferenceid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'arrivalDifferenceId#到货确认差异ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `goodsid` int(11) DEFAULT NULL COMMENT 'goodsId#货物ID',
  `goodsname` varchar(200) NOT NULL COMMENT 'goodsName#货物名称',
  `childbillno` varchar(30) NOT NULL COMMENT 'childBillNo#子单号',
  PRIMARY KEY (`arrivaldifferenceid`),
  UNIQUE KEY `流水号ID_UNIQUE` (`arrivaldifferenceid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='到货确认差异表';

/*Table structure for table `st_delivery` */

DROP TABLE IF EXISTS `cl_tms`.`st_delivery`;

CREATE TABLE `cl_tms`.`st_delivery` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `deliveryno` varchar(30) NOT NULL COMMENT 'deliveryNo#送货编号#根据单号规则产生',
  `vehiclesupplierid` int(11) DEFAULT NULL COMMENT 'vehicleSupplierId#车辆供应商ID',
  `vehiclesupplier` varchar(60) DEFAULT NULL COMMENT 'vehicleSupplier#车辆供应商名称',
  `driver` varchar(30) DEFAULT NULL COMMENT 'driver#司机',
  `vehicleno` varchar(10) NOT NULL COMMENT 'vehicleNo#车牌号',
  `drivertel` varchar(13) DEFAULT NULL COMMENT 'driverTel#司机电话',
  `deliverytime` datetime DEFAULT NULL COMMENT 'deliveryTime#送货时间',
  `backbilltime` datetime DEFAULT NULL COMMENT 'backBillTime#返回时间',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) DEFAULT NULL COMMENT 'creator#创建人',
  `createtime` datetime DEFAULT NULL COMMENT 'createTime#创建时间',
  `state` tinyint(4) NOT NULL COMMENT 'state#状态#可选值：1-已登记；2-已确认',
  PRIMARY KEY (`tenantid`,`deliveryno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='送货登记表';

/*Table structure for table `st_deliverydetail` */

DROP TABLE IF EXISTS `cl_tms`.`st_deliverydetail`;

CREATE TABLE `cl_tms`.`st_deliverydetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `deliveryno` varchar(30) NOT NULL COMMENT 'deliveryNo#送货编号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `billdetailid` int(11) NOT NULL COMMENT 'billDetailId#运单明细ID#匹配货物明细',
  `quantity` int(11) DEFAULT '0' COMMENT 'quantity#件数',
  `volume` decimal(10,2) DEFAULT '0.00' COMMENT 'volume#体积',
  `weight` decimal(10,2) DEFAULT '0.00' COMMENT 'weight#重量',
  PRIMARY KEY (`tenantid`,`deliveryno`,`waybillno`,`billdetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='送货登记明细表';

/*Table structure for table `st_deliveryfee` */

DROP TABLE IF EXISTS `cl_tms`.`st_deliveryfee`;

CREATE TABLE `cl_tms`.`st_deliveryfee` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `deliveryno` varchar(30) NOT NULL COMMENT 'deliveryNo#送货登记单号#根据单号规则生成',
  `feeid` int(11) NOT NULL COMMENT 'feeId#费用ID#关联基础资料维护的费用（中心）表。  ',
  `amount` decimal(10,2) DEFAULT '0.00' COMMENT 'amount#金额',
  PRIMARY KEY (`tenantid`,`deliveryno`,`feeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='送货登记费用明细表';

/*Table structure for table `st_goodsarrival` */

DROP TABLE IF EXISTS `cl_tms`.`st_goodsarrival`;

CREATE TABLE `cl_tms`.`st_goodsarrival` (
  `goodsarrivalid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'goodsArrivalId#到货确认ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#确认网点编号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `billdetailid` int(11) DEFAULT NULL COMMENT '货物明细ID',
  `goodsid` int(11) DEFAULT NULL COMMENT 'goodsId#货物ID',
  `goodsname` varchar(200) NOT NULL COMMENT 'goodsName#货物名称',
  `arrivalcount` int(11) NOT NULL DEFAULT '0' COMMENT 'arrivalCount#到货件数',
  `operator` varchar(30) DEFAULT NULL COMMENT 'operator#操作人',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `confirmstate` int(11) DEFAULT '0' COMMENT 'confirmState#确认状态 0:未确认, 1:已确认',
  `confirmtime` datetime DEFAULT NULL COMMENT 'confirmTime#确认时间',
  `isadditional` tinyint(4) DEFAULT '0' COMMENT 'isAdditional#是否追加#可选值：1-是；0-否。默认为0',
  PRIMARY KEY (`goodsarrivalid`),
  UNIQUE KEY `流水号ID_UNIQUE` (`goodsarrivalid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='到货确认表';

/*Table structure for table `st_goodstracking` */

DROP TABLE IF EXISTS `cl_tms`.`st_goodstracking`;

CREATE TABLE `cl_tms`.`st_goodstracking` (
  `goodstrackingid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'goodStrackingId#货物跟踪ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `vehicleno` varchar(10) NOT NULL COMMENT 'vehicleNo#车牌号',
  `tracktime` datetime DEFAULT NULL COMMENT 'trackTime#跟踪时间',
  `trackmode` tinyint(4) DEFAULT NULL COMMENT 'trackMode#跟踪方式#可选值 ：1-GPS ；2-电话；3-短信',
  `tracker` varchar(30) DEFAULT NULL COMMENT 'tracker#跟踪人#默认为当前登录用户',
  `drivingstate` tinyint(4) DEFAULT '1' COMMENT 'drivingState#行车状态#可选值：1- 正常； 0-异常，默认为正常',
  `vehiclestate` tinyint(4) DEFAULT '1' COMMENT 'vehicleState#车辆状态#可选值：1- 正常； 0-异常，默认为正常',
  `location` varchar(100) DEFAULT NULL COMMENT 'location#当前位置',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`goodstrackingid`),
  UNIQUE KEY `流水号ID_UNIQUE` (`goodstrackingid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='货物跟踪表';

/*Table structure for table `st_gpsbinding` */

DROP TABLE IF EXISTS `cl_tms`.`st_gpsbinding`;

CREATE TABLE `cl_tms`.`st_gpsbinding` (
  `gpsbindingid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'gpsBindingId#GPS绑定ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `vehicleno` varchar(10) NOT NULL COMMENT 'vehicleNo#车牌号',
  `vehicletypeid` int(11) DEFAULT NULL COMMENT 'vehicleTypeId#车辆类型',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#联系电话#多个号码间用半角逗号隔开，禁存其它符号',
  `gpsno` varchar(60) NOT NULL COMMENT 'gpsNo#GPS编号',
  `gpsinterface` varchar(200) DEFAULT NULL COMMENT 'gpsInterface#接口地址',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `getinterval` int(11) DEFAULT NULL COMMENT 'getInterval#读取间隔#单位分钟，指每多少分钟读取一次',
  PRIMARY KEY (`gpsbindingid`),
  UNIQUE KEY `流水号ID_UNIQUE` (`gpsbindingid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='GPS绑定设置表';

/*Table structure for table `st_signfor` */

DROP TABLE IF EXISTS `cl_tms`.`st_signfor`;

CREATE TABLE `cl_tms`.`st_signfor` (
  `signid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'signId#签收ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `shippingdate` datetime DEFAULT NULL COMMENT 'shippingDate#出货日期',
  `signedpeople` varchar(30) DEFAULT NULL COMMENT 'signedPeople#签收人',
  `confirmmode` tinyint(4) DEFAULT NULL COMMENT 'confirmMode#验证方式#可选值：1-身份证 2-密码',
  `idnumber` varchar(18) DEFAULT NULL COMMENT 'idNumber#身份证号码',
  `signremark` varchar(200) DEFAULT NULL COMMENT 'signRemark#签收说明',
  `realcollectamount` decimal(10,2) DEFAULT '0.00' COMMENT 'realCollectAmount#实际到付费用',
  `getcollectdate` datetime DEFAULT NULL COMMENT 'getCollectDate#到付收款日期',
  `collectpaymethod` tinyint(4) DEFAULT NULL COMMENT 'collectPayMethod#到付支付方式',
  `collectdifference` varchar(200) DEFAULT NULL COMMENT 'collectDifference#到付差异原因',
  `realgoodspayment` decimal(10,2) DEFAULT '0.00' COMMENT 'realGoodsPayment#实际代收费用',
  `getpaymentdate` datetime DEFAULT NULL COMMENT 'getPaymentDate#代收货收款日期',
  `paymentpaymethod` tinyint(4) DEFAULT NULL COMMENT 'paymentPayMethod#代收支付方式',
  `paymentdifference` varchar(200) DEFAULT NULL COMMENT 'paymentDifference#代收差异原因',
  `backbillstate` tinyint(4) DEFAULT NULL COMMENT 'backBillState#回单状态#可选值：1:已结清；0:未结清',
  `signdate` datetime DEFAULT NULL COMMENT 'signDate#签收日期',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `creator` int(11) DEFAULT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `operator` varchar(14) DEFAULT NULL COMMENT 'operator#操作人#PDA操作人的staffcode',
  PRIMARY KEY (`signid`),
  UNIQUE KEY `流水号ID_UNIQUE` (`signid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='签收表';

/*Table structure for table `st_stock` */

DROP TABLE IF EXISTS `cl_tms`.`st_stock`;

CREATE TABLE `cl_tms`.`st_stock` (
  `stockid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'stockId#库存ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所在网点编号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `billdetailid` int(11) NOT NULL COMMENT 'billDetailId#运单明细ID',
  `prestowagecount` int(11) NOT NULL DEFAULT '0' COMMENT 'preStowageCount#预配载数量',
  `stowagecount` int(11) NOT NULL DEFAULT '0' COMMENT 'stowageCount#配载数量',
  `currstock` int(11) NOT NULL DEFAULT '0' COMMENT 'currStock#当前库存',
  `dispatchedcount` int(11) NOT NULL DEFAULT '0' COMMENT 'dispatchedCount#已派送数量',
  `backcount` int(11) NOT NULL DEFAULT '0' COMMENT 'backCount#退回数量',
  `abnormalcount` int(11) NOT NULL DEFAULT '0' COMMENT 'abnormalCount#异常数量',
  `goodsstate` varchar(60) DEFAULT NULL COMMENT 'goodsState#货物状态#整理中',
  `version` int(11) DEFAULT '0' COMMENT 'version#版本号#每次更新成功后加1',
  PRIMARY KEY (`stockid`),
  UNIQUE KEY `流水号ID_UNIQUE` (`stockid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='库存表';

/*Table structure for table `st_stockchange` */

DROP TABLE IF EXISTS `cl_tms`.`st_stockchange`;

CREATE TABLE `cl_tms`.`st_stockchange` (
  `changeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'changeId#异动ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所在网点编号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `billdetailid` int(11) NOT NULL COMMENT 'billDetailId#运单明细ID',
  `orderno` varchar(30) NOT NULL COMMENT 'orderNo#业务单据编号#致库存异动的当前业务单据'',',
  `changetype` int(11) NOT NULL COMMENT 'changeType#异动类型#11收货库存增加,12收货变更库存减少,21配载变更库存增加,22配载库存减少,31到货库存增加,32到货变更库存减少,41送货变更库存增加,42送货库存减少',
  `quantity` int(11) NOT NULL DEFAULT '0' COMMENT 'quantity#异动数量#指件数，增加为正，减少为负',
  `updatetime` datetime NOT NULL COMMENT 'updateTime#更新时间',
  PRIMARY KEY (`changeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='库存异动表：';

/*Table structure for table `st_vehiclearrival` */

DROP TABLE IF EXISTS `cl_tms`.`st_vehiclearrival`;

CREATE TABLE `cl_tms`.`st_vehiclearrival` (
  `vehiclearrivalid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'vehicleArrivalId#车辆到达ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID ',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#途径网点或者目的网点',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `arrivaltime` datetime DEFAULT NULL COMMENT 'arrivalTime#到达时间',
  `arrivalstate` tinyint(4) NOT NULL COMMENT 'arrivalState#到达状态#可选值：0-未到达；  1-已到达',
  `operator` varchar(30) DEFAULT NULL COMMENT 'operator#操作人',
  `operatetime` datetime DEFAULT NULL COMMENT 'operateTime#操作时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime DEFAULT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`vehiclearrivalid`),
  UNIQUE KEY `流水号id_UNIQUE` (`vehiclearrivalid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='车辆到达确认表';

/*Table structure for table `sw_prestowage` */

DROP TABLE IF EXISTS `cl_tms`.`sw_prestowage`;

CREATE TABLE `cl_tms`.`sw_prestowage` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `prestowageno` varchar(30) NOT NULL COMMENT 'prestowageNo#预配载单号',
  `totalquantity` int(11) NOT NULL DEFAULT '0' COMMENT 'totalQuantity#件数',
  `totalvolume` decimal(10,2) DEFAULT '0.00' COMMENT 'totalVolume#体积',
  `totalweight` decimal(10,2) DEFAULT '0.00' COMMENT 'totalWeight#重量',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#操作人',
  `createtime` datetime NOT NULL COMMENT 'createTime#操作时间',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  PRIMARY KEY (`tenantid`,`prestowageno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预配载单';

/*Table structure for table `sw_prestowagedetail` */

DROP TABLE IF EXISTS `cl_tms`.`sw_prestowagedetail`;

CREATE TABLE `cl_tms`.`sw_prestowagedetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `prestowageno` varchar(30) NOT NULL COMMENT 'prestowageNo#预配载单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `subtotalquantity` int(11) NOT NULL DEFAULT '0' COMMENT 'subtotalQuantity#拆件数',
  `subtotalvolume` decimal(10,2) DEFAULT '0.00' COMMENT 'subtotalVolume#拆件体积',
  `subtotalweight` decimal(10,2) DEFAULT '0.00' COMMENT 'subtotalWeight#拆件重量',
  PRIMARY KEY (`tenantid`,`prestowageno`,`waybillno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预配载明细表：考虑线程安全，同步的问题。拆件数和可拆件数和总数的关系要维护好\n货物剩余数量去库存表中查询和维护\n';

/*Table structure for table `sw_prestowagesubdetail` */

DROP TABLE IF EXISTS `cl_tms`.`sw_prestowagesubdetail`;

CREATE TABLE `cl_tms`.`sw_prestowagesubdetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `prestowageno` varchar(30) NOT NULL COMMENT 'prestowageNo#预配载单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `billdetailid` int(11) NOT NULL COMMENT 'billDetailId#运单明细ID#源自运单货物明细表',
  `quantity` int(11) NOT NULL DEFAULT '0' COMMENT 'quantity#拆件数',
  `volume` decimal(10,2) DEFAULT '0.00' COMMENT 'volume#拆件体积',
  `weight` decimal(10,2) DEFAULT '0.00' COMMENT 'weight#拆件重量',
  `stockbranchcode` varchar(30) DEFAULT NULL COMMENT 'stockBranchCode#库存网点编号#仅用于区别是当前还是下属网点的库存用于预配载',
  PRIMARY KEY (`tenantid`,`prestowageno`,`waybillno`,`billdetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='预配载货物子明细';

/*Table structure for table `sw_stowage` */

DROP TABLE IF EXISTS `cl_tms`.`sw_stowage`;

CREATE TABLE `cl_tms`.`sw_stowage` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `prestowageno` varchar(30) DEFAULT NULL COMMENT 'prestowageNo#预配载单号',
  `stowagetype` tinyint(4) NOT NULL COMMENT 'stowageType#配载类型#可选值： 1-预配载确认，2-事后配载',
  `jobtype` tinyint(4) NOT NULL COMMENT 'jobType#作业类型#可选值：1-干线； 2-短驳',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `transportjobno` varchar(30) DEFAULT NULL COMMENT 'transportJobNo#运输作业编号',
  `etd` datetime DEFAULT NULL COMMENT 'etd#发车时间#estimated time of departure',
  `eta` datetime DEFAULT NULL COMMENT 'eta#预到时间:estimated time of arrival',
  `depaturebranch` varchar(30) NOT NULL COMMENT 'depatureBranch#发车网点',
  `viabranch` varchar(200) DEFAULT NULL COMMENT 'viaBranch#途经网点',
  `targetbranch` varchar(30) NOT NULL COMMENT 'targetBranch#目的网点',
  `vehiclesupplierid` int(11) DEFAULT NULL COMMENT 'vehicleSupplierId#车辆供应商ID',
  `vehiclesupplier` varchar(60) DEFAULT NULL COMMENT 'vehicleSupplier#车辆供应商名称',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `tel` varchar(13) DEFAULT NULL COMMENT 'tel#联系电话',
  `vehicleno` varchar(10) DEFAULT NULL COMMENT 'vehicleNo#车牌号',
  `vehiclelicense` varchar(30) DEFAULT NULL COMMENT 'vehicleLicense#行驶证号',
  `vehiclelicensename` varchar(100) DEFAULT NULL COMMENT 'vehicleLicenseName#行驶证附件名称',
  `vehiclelicenseattach` varchar(200) DEFAULT NULL COMMENT 'vehicleLicenseAttach#行驶证附件地址',
  `driver` varchar(30) DEFAULT NULL COMMENT 'driver#司机',
  `drivinglicense` varchar(30) DEFAULT NULL COMMENT 'drivingLicense#驾照号',
  `drivinglicensename` varchar(100) DEFAULT NULL COMMENT 'drivingLicenseName#驾照附件名称',
  `drivinglicenseattach` varchar(200) DEFAULT NULL COMMENT 'drivingLicenseAttach#驾照附件地址',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`tenantid`,`stowageno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='配载记录表:  配载确认、事后配载';

/*Table structure for table `sw_stowagedetail` */

DROP TABLE IF EXISTS `cl_tms`.`sw_stowagedetail`;

CREATE TABLE `cl_tms`.`sw_stowagedetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单号',
  `subquantity` int(11) NOT NULL DEFAULT '0' COMMENT 'subQuantity#拆件数',
  `subvolume` decimal(10,2) DEFAULT '0.00' COMMENT 'subVolume#拆件体积',
  `subweight` decimal(10,2) DEFAULT '0.00' COMMENT 'subWeight#拆件重量',
  PRIMARY KEY (`tenantid`,`stowageno`,`waybillno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='配载明细表:\n1：拆单相同运单号相同货物编号要在保存时合并\n2：显示运单和货物明细，直接在货物明细\n信息中修改配载数量。\n3：配载合计和车辆信息放在一起，做比较\n4：扫描信息导入，作用是数据对比、校验，已\n扫描信息为准';

/*Table structure for table `sw_stowagefee` */

DROP TABLE IF EXISTS `cl_tms`.`sw_stowagefee`;

CREATE TABLE `cl_tms`.`sw_stowagefee` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `feeid` int(11) NOT NULL COMMENT 'feeId#费用ID#关联基础资料维护的费用（中心）表。',
  `amount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT 'amount#金额',
  PRIMARY KEY (`tenantid`,`stowageno`,`feeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='配载费用';

/*Table structure for table `sw_stowageloadingmap` */

DROP TABLE IF EXISTS `cl_tms`.`sw_stowageloadingmap`;

CREATE TABLE `cl_tms`.`sw_stowageloadingmap` (
  `loadingmapid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'loadingMapId#装车图案ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `loadingmapname` varchar(500) DEFAULT NULL COMMENT 'loadingMapName#装车图案附件名称',
  `loadingmapattach` varchar(1000) NOT NULL COMMENT 'loadingMapAttach#装车图案附件地址',
  PRIMARY KEY (`loadingmapid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='装车图案表';

/*Table structure for table `sw_stowagesubdetail` */

DROP TABLE IF EXISTS `cl_tms`.`sw_stowagesubdetail`;

CREATE TABLE `cl_tms`.`sw_stowagesubdetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `billdetailid` int(11) NOT NULL COMMENT 'billDetailId#运单明细ID',
  `quantity` int(11) NOT NULL DEFAULT '0' COMMENT 'quantity#拆件数 ',
  `volume` decimal(10,2) DEFAULT '0.00' COMMENT 'volume#拆件体积',
  `weight` decimal(10,2) DEFAULT '0.00' COMMENT 'weight#拆件重量',
  PRIMARY KEY (`tenantid`,`stowageno`,`waybillno`,`billdetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='配载货物子明细表';

/*Table structure for table `sw_stowageviaroutes` */

DROP TABLE IF EXISTS `cl_tms`.`sw_stowageviaroutes`;

CREATE TABLE `cl_tms`.`sw_stowageviaroutes` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stowageno` varchar(30) NOT NULL COMMENT 'stowageNo#配载单号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点编号',
  `needpay` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT 'needPay#需支付金额',
  PRIMARY KEY (`tenantid`,`stowageno`,`branchcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='配送线路';

/*Table structure for table `sw_topeerorder` */

DROP TABLE IF EXISTS `cl_tms`.`sw_topeerorder`;

CREATE TABLE `cl_tms`.`sw_topeerorder` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `topeerorderno` varchar(30) NOT NULL COMMENT 'toPeerOrderNo#转同行单号',
  `peerbranchcode` varchar(30) NOT NULL COMMENT 'peerBranchCode#同行网点编号',
  `vehiclesupplierid` int(11) DEFAULT NULL COMMENT 'vehicleSupplierId#车辆供应商ID',
  `vehiclesupplier` varchar(60) DEFAULT NULL COMMENT 'vehicleSupplier#车辆供应商名称',
  `vehicleno` varchar(10) DEFAULT NULL COMMENT 'vehicleNo#车牌号',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `tel` varchar(13) DEFAULT NULL COMMENT 'tel#联系电话',
  `totalfreight` decimal(10,2) DEFAULT '0.00' COMMENT 'totalFreight#运输费',
  `etd` datetime DEFAULT NULL COMMENT 'ETD#发车时间',
  `eta` datetime DEFAULT NULL COMMENT 'ETA#到达时间',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  PRIMARY KEY (`tenantid`,`topeerorderno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='转同行运单表';

/*Table structure for table `sw_topeerorderdetail` */

DROP TABLE IF EXISTS `cl_tms`.`sw_topeerorderdetail`;

CREATE TABLE `cl_tms`.`sw_topeerorderdetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `topeerorderno` varchar(30) NOT NULL COMMENT 'toPeerOrderNo#转同行单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `peerbillno` varchar(30) NOT NULL COMMENT 'peerBillNo#对方单号',
  `freight` decimal(10,2) DEFAULT '0.00' COMMENT 'freight#金额',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`tenantid`,`topeerorderno`,`waybillno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='转同行运单明细表';

/*Table structure for table `sys_message` */

DROP TABLE IF EXISTS `cl_tms`.`sys_message`;

CREATE TABLE `cl_tms`.`sys_message` (
  `messagecode` varchar(50) NOT NULL COMMENT 'messageCode#消息编码',
  `messagename` varchar(200) DEFAULT NULL COMMENT 'messageName#消息内容',
  `productcode` varchar(45) DEFAULT NULL COMMENT 'productCode#产品编码',
  PRIMARY KEY (`messagecode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='提示信息';

/*Table structure for table `sys_product` */

DROP TABLE IF EXISTS `cl_tms`.`sys_product`;

CREATE TABLE `cl_tms`.`sys_product` (
  `productcode` varchar(30) NOT NULL COMMENT 'productCode#产品编码',
  `shortcode` varchar(6) NOT NULL COMMENT 'shortCode#简短编码',
  `productname` varchar(45) DEFAULT NULL COMMENT 'productName#产品名称',
  `dbschema` varchar(50) DEFAULT NULL COMMENT 'dbSchema#数据库schema#产品所对应的数据库schema，bo_bizobjectmeta表如果没有配置，则取该值',
  `mainpage` varchar(45) NOT NULL COMMENT 'mainPage#产品主页地址',
  `remark` varchar(45) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`productcode`),
  UNIQUE KEY `shortcode_UNIQUE` (`shortcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='云产品表，如EMS，TMS等';

/*Table structure for table `sys_tenant` */

DROP TABLE IF EXISTS `cl_tms`.`sys_tenant`;

CREATE TABLE `cl_tms`.`sys_tenant` (
  `tenantid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'tenantId#租户ID#自增长',
  `tenantcode` varchar(50) NOT NULL COMMENT 'tenantCode#租户编号',
  `tenantshortcode` varchar(3) NOT NULL COMMENT 'tenantShortCode#租户代号#用于系统单号的生成。  2-3位，仅英文字母组成。',
  `tenantname` varchar(200) NOT NULL COMMENT 'tenantName#租户名称',
  `shortname` varchar(50) DEFAULT NULL COMMENT 'shortName#租户简称',
  `startdate` datetime DEFAULT NULL COMMENT 'startDate#开通服务时间',
  `enddate` datetime DEFAULT NULL COMMENT 'endDate#结束服务时间',
  `status` tinyint(4) NOT NULL COMMENT 'status#状态# 0-正常 1-欠费 9-注销',
  `contactman` varchar(100) DEFAULT NULL COMMENT 'contactMan#联系人',
  `legalperson` varchar(60) DEFAULT NULL COMMENT 'legalPerson#法人代表',
  `officephone` varchar(45) DEFAULT NULL COMMENT 'officePhone#办公电话',
  `email` varchar(45) NOT NULL COMMENT 'email#电子邮件',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#市',
  `registedaddress` varchar(200) DEFAULT NULL COMMENT 'registedAddress#注册地址',
  `officeaddress` varchar(200) DEFAULT NULL COMMENT 'officeAddress#办公地址',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#地址',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `appversion` int(3) NOT NULL DEFAULT '0' COMMENT 'App版本信息',
  `applink` varchar(100) NOT NULL COMMENT 'App升级版本地址',
  `expresstraceurl` varchar(100) DEFAULT NULL COMMENT '快件跟踪web service地址',
  `managedevice` tinyint(1) DEFAULT NULL COMMENT '设备管理状态：1启用 0禁用',
  `ruleversion` int(3) DEFAULT '0' COMMENT '运单规则版本号',
  `interfacetype` char(3) DEFAULT NULL COMMENT '接口类型',
  `loginlogo` varchar(200) DEFAULT NULL COMMENT '登录的图标地址',
  `statusbarlogo` varchar(200) DEFAULT NULL COMMENT '状态栏图标地址',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB AUTO_INCREMENT=43 DEFAULT CHARSET=utf8 COMMENT='租户信息';

/*Table structure for table `sys_vendorapp` */

DROP TABLE IF EXISTS `cl_tms`.`sys_vendorapp`;

CREATE TABLE `cl_tms`.`sys_vendorapp` (
  `appcode` varchar(50) NOT NULL COMMENT 'venderCode#App编码',
  `appname` varchar(100) NOT NULL COMMENT 'venderName#app名称',
  `appversion` varchar(45) DEFAULT NULL COMMENT 'appVersion#版本号',
  `apptype` varchar(45) DEFAULT '0' COMMENT 'appType#应用类型#可选值：0-浏览器APP，1-手机APP，2-平板APP',
  `authcode` varchar(100) NOT NULL COMMENT 'authCode#授权码#授权码由辰来颁发，只有有效的授权码才能接入我们的系统',
  `applink` varchar(100) DEFAULT NULL,
  `vendorname` varchar(100) NOT NULL COMMENT 'vendorName#供应商名称',
  `province` varchar(20) DEFAULT NULL COMMENT 'province#省份',
  `city` varchar(20) DEFAULT NULL COMMENT 'city#城市',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#供应商地址',
  `phone` varchar(50) DEFAULT NULL COMMENT 'phone#供应商电话',
  `startdate` datetime NOT NULL COMMENT 'startDate#开始服务日期',
  `enddate` datetime NOT NULL COMMENT 'endDate#服务结束时间',
  `status` int(1) NOT NULL DEFAULT '1' COMMENT 'status#状态',
  `remark` varchar(100) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`appcode`),
  UNIQUE KEY `vendername_UNIQUE` (`appname`),
  UNIQUE KEY `authcode_UNIQUE` (`authcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='第三方开发商应用';

/*Table structure for table `ui_menu` */

DROP TABLE IF EXISTS `cl_tms`.`ui_menu`;

CREATE TABLE `cl_tms`.`ui_menu` (
  `menuid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'menuId#菜单项ID#自增长',
  `productcode` varchar(30) DEFAULT NULL COMMENT 'productCode#产品编码',
  `menucode` varchar(30) DEFAULT NULL COMMENT 'menuCode#菜单项编码',
  `menuname` varchar(100) NOT NULL COMMENT 'menuName#菜单名称',
  `parentmenuid` int(11) DEFAULT NULL COMMENT 'parentMenuId#父级菜单项',
  `icon` varchar(200) DEFAULT NULL COMMENT 'icon#图标',
  `url` varchar(200) DEFAULT NULL COMMENT 'url#url路径',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#说明',
  `bocode` varchar(50) DEFAULT NULL COMMENT 'boCode#业务对象编号',
  `actioncode` varchar(50) DEFAULT NULL COMMENT 'actionCode#业务动作编号',
  `displayorder` int(11) DEFAULT '0' COMMENT 'displayOrder#显示顺序',
  PRIMARY KEY (`menuid`)
) ENGINE=InnoDB AUTO_INCREMENT=169 DEFAULT CHARSET=utf8 COMMENT='界面项菜单配置';

/*Table structure for table `wb_backbillscan` */

DROP TABLE IF EXISTS `cl_tms`.`wb_backbillscan`;

CREATE TABLE `cl_tms`.`wb_backbillscan` (
  `backbillscanid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'backBillScanId#回单扫描ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `backbillno` varchar(30) NOT NULL COMMENT 'backBillNo#回单号',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点',
  `operator` int(11) NOT NULL COMMENT 'operator#操作人',
  `operatetime` datetime NOT NULL COMMENT 'operateTime#操作时间',
  `scantype` tinyint(4) NOT NULL COMMENT 'scanType#扫描类型#可选值：1-收件扫描；2-发件扫描；3-到件扫描；4-返件扫描',
  `preornextbranch` varchar(60) DEFAULT NULL COMMENT 'preOrNextBranch#上一站下一站',
  `status` varchar(30) DEFAULT NULL COMMENT 'status#状态描述# 操作网点拼接上相应的扫描类型组成。（例：XXX网点已到件）',
  `attachname` varchar(100) DEFAULT NULL COMMENT 'attachName#回单附件名称',
  `attachurl` varchar(200) DEFAULT NULL COMMENT 'attachUrl#回单附件Url',
  `remark` varchar(45) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`backbillscanid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='回单扫描表';

/*Table structure for table `wb_orderimportoriginal` */

DROP TABLE IF EXISTS `cl_tms`.`wb_orderimportoriginal`;

CREATE TABLE `cl_tms`.`wb_orderimportoriginal` (
  `originalid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'originalId#原始模板ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `customerid` int(11) NOT NULL COMMENT 'customerId#客户ID',
  `ordertype` int(11) NOT NULL COMMENT 'orderType#单据类型#可选值：1-订单； 2-运单   注：与基础资料中的单据类型无关',
  `headname` varchar(60) NOT NULL COMMENT 'headName#表头名称',
  PRIMARY KEY (`originalid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='原始的运单导入模板表';

/*Table structure for table `wb_orderimportset` */

DROP TABLE IF EXISTS `cl_tms`.`wb_orderimportset`;

CREATE TABLE `cl_tms`.`wb_orderimportset` (
  `setid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'setId#模板ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `customerid` int(11) NOT NULL COMMENT 'customerId#客户ID',
  `ordertype` int(11) NOT NULL COMMENT 'orderType#单据类型#可选值：1-订单； 2-运单   注：与基础资料中的单据类型无关',
  `headname` varchar(60) DEFAULT NULL COMMENT 'headName#表头名称',
  `fieldname` varchar(60) DEFAULT NULL COMMENT 'fieldName#字段名称',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`setid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运单导入设置表';

/*Table structure for table `wb_pdabillscan` */

DROP TABLE IF EXISTS `cl_tms`.`wb_pdabillscan`;

CREATE TABLE `cl_tms`.`wb_pdabillscan` (
  `pdabillscanid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'pdaBillScanId#PDA扫描ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `billno` varchar(30) NOT NULL COMMENT 'billNo#运单条码',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点',
  `scantype` varchar(2) NOT NULL COMMENT 'scanType#扫描类型#可选值——10接货扫描；11收货扫描；20装车扫描；30卸车扫描；40送货扫描；41自提办理；50问题件扫描；60库存扫描；70回单收件扫描；71回单发件扫描；72回单到件扫描；73回单返还扫描。',
  `preornextbranch` varchar(30) DEFAULT NULL COMMENT 'preOrNextBranch#(车辆)上一站下一站',
  `operator` varchar(14) NOT NULL COMMENT 'operator#操作人#存员工编码staffcode',
  `operatetime` date NOT NULL COMMENT 'operateTime#操作时间',
  `vehicleno` varchar(10) DEFAULT NULL COMMENT 'vehicleNo#车牌号',
  `deviceno` varchar(20) NOT NULL COMMENT 'deviceNo#SN码',
  `uploadtime` date NOT NULL COMMENT 'uploadTime#上传时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `photograph` tinyint(4) DEFAULT NULL COMMENT 'photoGraph#已拍照#可选值—1是；0否',
  PRIMARY KEY (`pdabillscanid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='PDA扫描表';

/*Table structure for table `wb_pdasignscan` */

DROP TABLE IF EXISTS `cl_tms`.`wb_pdasignscan`;

CREATE TABLE `cl_tms`.`wb_pdasignscan` (
  `pdasignscanid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'pdaSignScanId#PDA签收扫描ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点',
  `operator` varchar(14) NOT NULL COMMENT 'operator#操作人#存员工编码staffcode',
  `operatetime` date NOT NULL COMMENT 'operateTime#操作时间',
  `signedpeople` varchar(30) DEFAULT NULL COMMENT 'signedPeople#签收人',
  `signremark` varchar(200) DEFAULT NULL COMMENT 'signRemark#签收说明',
  `realcollectamount` decimal(10,2) DEFAULT '0.00' COMMENT 'realCollectAmount#实际到付费用',
  `collectdifference` varchar(200) DEFAULT NULL COMMENT 'collectDifference#到付差异原因',
  `realgoodspayment` decimal(10,2) DEFAULT '0.00' COMMENT 'realGoodsPayment#实际代收费用',
  `paymentdifference` varchar(200) DEFAULT NULL COMMENT 'paymentDifference#代收差异原因',
  `deviceno` varchar(20) NOT NULL COMMENT 'deviceNo#SN码',
  `uploadtime` date NOT NULL COMMENT 'uploadTime#上传时间',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `photograph` tinyint(4) DEFAULT NULL COMMENT 'photoGraph#已拍照#可选值—1是；0否',
  PRIMARY KEY (`pdasignscanid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='PDA签收扫描表';

/*Table structure for table `wb_pickupdispatch` */

DROP TABLE IF EXISTS `cl_tms`.`wb_pickupdispatch`;

CREATE TABLE `cl_tms`.`wb_pickupdispatch` (
  `dispatchid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'dispatchId#接货派车ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `dispatchno` varchar(30) NOT NULL COMMENT 'dispatchNo#出车编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `vehiclesupplierid` int(11) DEFAULT NULL COMMENT 'vehicleSupplierId#车辆供应商ID',
  `vehiclesupplier` varchar(60) DEFAULT NULL COMMENT 'vehicleSupplier#车辆供应商名称',
  `vehicleno` varchar(10) DEFAULT NULL COMMENT 'vehicleNo#车牌号',
  `driver` varchar(30) DEFAULT NULL COMMENT 'driver#司机',
  `drivertel` varchar(13) DEFAULT NULL COMMENT 'driverTel#司机电话',
  `departuretime` datetime DEFAULT NULL COMMENT 'departureTime#出车时间',
  `returntime` datetime DEFAULT NULL COMMENT 'returnTime#返回时间',
  `pickupaddress` varchar(200) DEFAULT NULL COMMENT 'pickupAddress#接货地',
  `calfeemode` int(11) DEFAULT NULL COMMENT 'calfeeMode#计费方式#可选值：1-体积；2-重量；3-件数',
  `bindorderstate` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'bindOrderState#绑定运单状态#可选值：0-未绑定； 1-已绑定',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`dispatchid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='接货派车';

/*Table structure for table `wb_pickupdispatchdetail` */

DROP TABLE IF EXISTS `cl_tms`.`wb_pickupdispatchdetail`;

CREATE TABLE `cl_tms`.`wb_pickupdispatchdetail` (
  `dispatchdetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'dispatchDetailId#接货派车明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `dispatchno` varchar(30) NOT NULL COMMENT 'dispatchNo#出车编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `bindordertype` tinyint(4) NOT NULL COMMENT 'bindOrderType#接单类型#可选值：1-运单接货；2-订单接货。',
  `bindorderno` varchar(30) NOT NULL COMMENT 'bindOrderNo#单据编号#运单号或订单号',
  PRIMARY KEY (`dispatchdetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='接货派车明细';

/*Table structure for table `wb_pickupdispatchfee` */

DROP TABLE IF EXISTS `cl_tms`.`wb_pickupdispatchfee`;

CREATE TABLE `cl_tms`.`wb_pickupdispatchfee` (
  `dispatchfeeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'dispatchFeeId#派车费用明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `dispatchno` varchar(30) NOT NULL COMMENT 'dispatchNo#出车编号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `feeid` int(11) NOT NULL COMMENT 'feeId#费用ID#关联基础资料维护的费用（中心）表',
  `amount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT 'amount#金额',
  PRIMARY KEY (`dispatchfeeid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='接货派车费用明细';

/*Table structure for table `wb_troublepackage` */

DROP TABLE IF EXISTS `cl_tms`.`wb_troublepackage`;

CREATE TABLE `cl_tms`.`wb_troublepackage` (
  `troublepackageid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'troublePackageId#问题件ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号#可关联运单信息表',
  `receivebranchcode` varchar(30) NOT NULL COMMENT 'receiveBranchCode#接收网点编号',
  `troubletypeid` int(11) NOT NULL COMMENT 'troubleTypeId#问题件类型编号',
  `remark` varchar(500) NOT NULL COMMENT 'remark#问题描述',
  `attachname` varchar(100) DEFAULT NULL COMMENT 'attachName#附件名称',
  `attachurl` varchar(200) DEFAULT NULL COMMENT 'attachUrl#附件地址',
  `booker` int(11) DEFAULT NULL COMMENT 'booker#登记人编号#staffcode',
  `bookbranchcode` varchar(30) NOT NULL COMMENT 'bookBranchCode#登记网点编号',
  `booktime` datetime NOT NULL COMMENT 'bookTime#登记时间',
  `state` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'state#处理状态#可选值：0-未处理，1-处理中，2-已处理',
  `handler` int(11) DEFAULT NULL COMMENT 'handler#处理人编号',
  `handlebranchcode` varchar(30) DEFAULT NULL COMMENT 'handleBranchCode#处理网点编号',
  `handletime` datetime DEFAULT NULL COMMENT 'handleTime#处理时间',
  `handleresult` varchar(500) DEFAULT NULL COMMENT 'handleResult#处理结果',
  PRIMARY KEY (`troublepackageid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='问题件登记';

/*Table structure for table `wb_troublepackagereply` */

DROP TABLE IF EXISTS `cl_tms`.`wb_troublepackagereply`;

CREATE TABLE `cl_tms`.`wb_troublepackagereply` (
  `replyid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'replyId#回复ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `troublepackageid` int(11) NOT NULL COMMENT 'troublePackageId#问题件ID',
  `replyer` int(11) NOT NULL COMMENT 'replyer#回复人编号',
  `replybranchcode` varchar(30) NOT NULL COMMENT 'replyBranchCode#回复网点编号',
  `replytime` datetime NOT NULL COMMENT 'replyTime#回复时间',
  `replycontent` varchar(500) NOT NULL COMMENT 'replyContent#回复内容',
  PRIMARY KEY (`replyid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='问题件回复';

/*Table structure for table `wb_waybill` */

DROP TABLE IF EXISTS `cl_tms`.`wb_waybill`;

CREATE TABLE `cl_tms`.`wb_waybill` (
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号#手动输入',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `orderno` varchar(500) DEFAULT NULL COMMENT 'orderNo#订单编号#关联订单表，运单关联的订单号。多个订单号之间用逗号（,）分隔。',
  `senderbranch` varchar(30) NOT NULL COMMENT 'senderBranch#寄件网点编号#关联基础资料维护的网点信息表，默认是寄件网点的网点名称。',
  `sendercustomerid` int(11) DEFAULT NULL COMMENT 'senderCustomerId#寄件客户ID',
  `sendercustomer` varchar(60) NOT NULL COMMENT 'senderCustomer#寄件客户名称#关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。表中保存客户的名称。自动带出联系人及联系人电话及地址信息。',
  `sender` varchar(30) DEFAULT NULL COMMENT 'sender#寄件联系人#可手动输入也可由寄件客户带出。',
  `sendertel` varchar(60) NOT NULL COMMENT 'senderTel#寄件联系人电话#可手动输入也可由寄件客户带出。',
  `senderprovince` varchar(30) DEFAULT NULL COMMENT 'senderProvince#寄件省份',
  `sendercity` varchar(30) DEFAULT NULL COMMENT 'senderCity#寄件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。',
  `pickupmethodid` int(11) NOT NULL COMMENT 'pickupMethodId#收货方式ID#基础资料维护的收货方式',
  `pickupstate` tinyint(4) NOT NULL COMMENT 'pickupState#接货状态#可选值：0-未接货；1-已接货；9-无需接货',
  `pickupaddress` varchar(200) DEFAULT NULL COMMENT 'pickupAddress#取件地址#可手动输入也可由寄件客户带出。',
  `pickupuserid` int(11) DEFAULT NULL COMMENT 'pickupUserId#取件人ID#关联基础资料维护的员工信息表，加载寄件网点下的所有员工。',
  `receiverdestination` varchar(30) NOT NULL COMMENT 'receiverDestination#目的地编号',
  `receiverbranch` varchar(30) NOT NULL COMMENT 'receiverBranch#目的网点#关联基础资料维护的网点信息表，加载全部网点以供选择，可以由收件客户带出所属网点名称。',
  `receivercustomerid` int(11) DEFAULT NULL COMMENT 'receiverCustomerId#收件客户ID',
  `receivercustomer` varchar(60) NOT NULL COMMENT 'receiverCustomer#收件客户名称#关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。',
  `receiver` varchar(30) DEFAULT NULL COMMENT 'receiver#收件联系人#可手动输入也可由收件客户带出。',
  `receivertel` varchar(60) NOT NULL COMMENT 'receiverTel#收件联系人电话#可手动输入也可由收件客户带出。',
  `receiverprovince` varchar(30) DEFAULT NULL COMMENT 'receiverProvince#收件省份',
  `receivercity` varchar(30) DEFAULT NULL COMMENT 'receiverCity#收件城市#关联基础资料维护的地址（公司）表的市一级，可手动下拉选择也可由寄件客户带出。',
  `receiveraddress` varchar(200) DEFAULT NULL COMMENT 'receiverAddress#收件地址#可手动输入也可由收件客户带出。',
  `prepaidamount` decimal(10,2) DEFAULT '0.00' COMMENT 'prepaidAmount#寄付金额#全名理解为：freight prepaid amount',
  `prepaidpaymethod` int(11) DEFAULT NULL COMMENT 'prepaidPayMethod#支付方式ID#基础资料维护的支付方式',
  `collectamount` decimal(10,2) DEFAULT '0.00' COMMENT 'collectAmount#到付金额',
  `backpaidamount` decimal(10,2) DEFAULT '0.00' COMMENT 'backPaidAmount#回付金额',
  `totalamount` decimal(10,2) DEFAULT '0.00' COMMENT 'totalAmount#合计#寄付金额、到付金额、回付金额的合计值，自动计算生成。',
  `transporttypeid` int(11) NOT NULL COMMENT 'transportTypeId#运输类型ID#基础资料维护的运输类型',
  `shippingmethodid` int(11) NOT NULL COMMENT 'shippingMethodId#送货方式ID#基础资料维护的送货方式',
  `goodspayment` decimal(10,2) DEFAULT NULL COMMENT 'goodsPayment#代收货款',
  `releasecondition` varchar(200) DEFAULT NULL COMMENT 'releaseCondition#放货条件#当货物到达一个网点，客户来取货时，必须满足的条件即放货条件，只有条件满足方可让客户取走货物。',
  `smsmobileno` varchar(11) DEFAULT NULL COMMENT 'smsMobileNo#短信通知手机号',
  `deliverypwd` varchar(100) DEFAULT NULL COMMENT 'deliveryPwd#提货密码',
  `backbillstate` tinyint(4) DEFAULT NULL COMMENT 'backBillState#回单状态#可选值：0-无需回单；1-未回单；2-回单中；3-已回单',
  `backbillno` varchar(30) DEFAULT NULL COMMENT 'backBillNo#回单号#回单状态为1未回单时有效',
  `backbillremark` varchar(200) DEFAULT NULL COMMENT 'backBillRemark#回单备注##回单状态为1未回单时有效，记录回单类型及特殊要求',
  `totalquantity` int(11) DEFAULT '0' COMMENT 'totalQuantity#总件数#运单明细表的货物件数总和',
  `totalweight` decimal(10,2) DEFAULT '0.00' COMMENT 'totalWeight#总重量#运单明细表的货物重量总和',
  `totalvolume` decimal(10,2) DEFAULT '0.00' COMMENT 'totalVolume#总体积#运单明细表的货物体积总和',
  `totalgoodsvalue` decimal(10,2) DEFAULT '0.00' COMMENT 'totalGoodsValue#总保价#运单明细表的货物价值总和',
  `totalfreight` decimal(10,2) DEFAULT '0.00' COMMENT 'totalFreight#总运费#运单明细表的运费总和',
  `otherfee` decimal(10,2) DEFAULT '0.00' COMMENT 'otherFee#其它费用#运单明细表中除运费、中转费、派件费之外的费用总和',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  `state` tinyint(4) NOT NULL COMMENT 'state#运单状态#可选值：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收',
  `auditstate` tinyint(4) NOT NULL COMMENT 'auditState#审核状态#可选值：0-未审核；  1-已审核',
  `prepaidauditstate` tinyint(4) DEFAULT '0' COMMENT 'prepaidAuditState#寄付金额审核状态#可选值：0-未审核；  1-已审核',
  `collectauditstate` tinyint(4) DEFAULT '0' COMMENT 'collectAuditState#到付金额审核状态#可选值：0-未审核；  1-已审核',
  `troublecount` int(11) DEFAULT '0' COMMENT 'troublecount#问题件处理件数#登记时加1； 处理时减1，最小为0；签收时直接置为0',
  `version` int(11) DEFAULT '0' COMMENT 'version#版本号#每次更新成功后加1',
  PRIMARY KEY (`waybillno`,`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运单信息表';

/*Table structure for table `wb_waybillchildbills` */

DROP TABLE IF EXISTS `cl_tms`.`wb_waybillchildbills`;

CREATE TABLE `cl_tms`.`wb_waybillchildbills` (
  `childbilldetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'childBillDetailId#明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号#可关联运单信息表',
  `billdetailid` int(11) NOT NULL COMMENT 'billDetailId#运单货物明细ID',
  `childbillno` varchar(30) NOT NULL COMMENT 'childBillNo#子单号',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  PRIMARY KEY (`childbilldetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='子单明细表';

/*Table structure for table `wb_waybillfee` */

DROP TABLE IF EXISTS `cl_tms`.`wb_waybillfee`;

CREATE TABLE `cl_tms`.`wb_waybillfee` (
  `billfeedetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'billFeeDetailId#运单费用明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号#可关联运单信息表',
  `feeid` int(11) NOT NULL COMMENT 'feeId#费用ID# 关联基础资料维护的费用（中心）表。',
  `amount` decimal(10,2) DEFAULT '0.00' COMMENT 'amount#金额',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  PRIMARY KEY (`billfeedetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运单费用明细表';

/*Table structure for table `wb_waybillgoods` */

DROP TABLE IF EXISTS `cl_tms`.`wb_waybillgoods`;

CREATE TABLE `cl_tms`.`wb_waybillgoods` (
  `billdetailid` int(11) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT 'billDetailId#运单货物明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号#可关联运单信息表',
  `goodsid` int(11) DEFAULT NULL COMMENT 'goodsId#货物ID',
  `goodsname` varchar(200) NOT NULL COMMENT 'goodsName#货物名称#关联基础资料维护的货物信息表，加载本网点所属的中心所定义的所有的货物。可以手工输入也可以下拉选择。',
  `goodstypeid` int(11) NOT NULL COMMENT 'goodsTypeId#货物类型ID#关联基础资料维护的货物类型表，加载本网点所属的中心所定义的货物类型。',
  `packagetypeid` int(11) NOT NULL COMMENT 'packageTypeId#包装类型ID#关联基础资料维护的包装类型表，加载本网点所属中心定义的包装类型。',
  `quantity` int(11) NOT NULL DEFAULT '0' COMMENT 'quantity#件数',
  `weight` decimal(10,2) DEFAULT '0.00' COMMENT 'weight#重量#手动输入，单位：千克。',
  `length` decimal(10,2) DEFAULT '0.00' COMMENT 'length#长#手动输入，单位：米。',
  `width` decimal(10,2) DEFAULT '0.00' COMMENT 'width#宽#手动输入，单位：米。',
  `height` decimal(10,2) DEFAULT '0.00' COMMENT 'height#高#手动输入，单位：米。',
  `volume` decimal(10,2) DEFAULT '0.00' COMMENT 'volume#体积#计算或手工输入，单位：立方米。',
  `calfeemode` int(11) NOT NULL COMMENT 'calFeeMode#计费方式#基础资料维护的计',
  `goodsvalue` decimal(10,2) DEFAULT '0.00' COMMENT 'goodsValue#货物价值#手动输入',
  `freight` decimal(10,2) DEFAULT '0.00' COMMENT 'freight#运费#可函数进行计算，也可以手动输入。',
  `insurance` decimal(10,2) DEFAULT '0.00' COMMENT 'insurance#保费#使用函数计算，不可输入',
  `transferfee` decimal(10,2) DEFAULT '0.00' COMMENT 'transferFee#中转费#使用函数计算，不可输入',
  `deliveryfee` decimal(10,2) DEFAULT '0.00' COMMENT 'deliveryFee#派件费#使用函数计算，此字段隐藏',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#操作网点编号',
  `childbill` varchar(500) DEFAULT NULL COMMENT 'childBill#子单号# 空：按自动规则生成子单号；（多个）子单号：表示直接录入子单号； 子单号规则：表示根据该规则生成子单号',
  PRIMARY KEY (`billdetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运单货物明细表';

/* Function  structure for function  `fn_getbranchnames` */

/*!50003 DROP FUNCTION IF EXISTS `cl_tms`.`fn_getbranchnames` */;
DELIMITER $$

/*!50003 CREATE DEFINER=`tms`@`%` FUNCTION `fn_getbranchnames`(branchcodes varchar(2000),tenant int) RETURNS varchar(4000) CHARSET utf8
SQL SECURITY DEFINER
BEGIN
declare _branchname  varchar(60);         -- 网点名称  
declare _branchcode  varchar(30);     -- 网点代码   
declare branchnames varchar(4000);   -- 网点名称集合
set branchnames='';
while (LOCATE(',',branchcodes)>0) do
  set _branchcode=substring(branchcodes,1,LOCATE(',',branchcodes)-1);
  select branchname into _branchname from pub_branch where tenantid=tenant and branchcode=_branchcode;
  if (length(branchnames)=0) then
    set branchnames=_branchname;
  else
    set branchnames=concat(branchnames,',',_branchname);
  end if;
  set branchcodes = substring(branchcodes,LOCATE(',',branchcodes)+1) ;
   if (LOCATE(',',branchcodes)=0 ) then
     select branchname into _branchname from pub_branch where tenantid=tenant and branchcode=branchcodes;
     set branchnames=concat(branchnames,',',_branchname);
   end if;
end while;
RETURN branchnames;
END */$$
DELIMITER ;

/*Table structure for table `import_excel` */

DROP TABLE IF EXISTS `cl_tms`.`import_excel`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`import_excel` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`import_excel` */;

/*!50001 CREATE TABLE  `import_excel`(
 `configId` int(11) ,
 `tenantId` int(11) ,
 `businessType` int(11) ,
 `boCode` varchar(50) ,
 `fieldCode` varchar(30) ,
 `required` tinyint(1) ,
 `tabIndex` int(11) ,
 `lookupSource` varchar(50) ,
 `fieldName` varchar(30) 
)*/;

/*Table structure for table `stowageFeeList` */

DROP TABLE IF EXISTS `cl_tms`.`stowageFeeList`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`stowageFeeList` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`stowageFeeList` */;

/*!50001 CREATE TABLE  `stowageFeeList`(
 `tenantid` int(11) ,
 `stowageno` varchar(30) ,
 `feename` varchar(60) ,
 `amount` decimal(10,2) 
)*/;

/*Table structure for table `stowageViaroutesList` */

DROP TABLE IF EXISTS `cl_tms`.`stowageViaroutesList`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`stowageViaroutesList` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`stowageViaroutesList` */;

/*!50001 CREATE TABLE  `stowageViaroutesList`(
 `tenantid` int(11) ,
 `stowageno` varchar(30) ,
 `branchname` varchar(60) ,
 `needpay` decimal(10,2) 
)*/;

/*Table structure for table `view_area` */

DROP TABLE IF EXISTS `cl_tms`.`view_area`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_area` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_area` */;

/*!50001 CREATE TABLE  `view_area`(
 `tenantid` int(11) ,
 `areacode` varchar(30) ,
 `areaname` varchar(60) ,
 `parentareacode` varchar(6) 
)*/;

/*Table structure for table `view_bigarea` */

DROP TABLE IF EXISTS `cl_tms`.`view_bigarea`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_bigarea` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_bigarea` */;

/*!50001 CREATE TABLE  `view_bigarea`(
 `tenantid` int(11) ,
 `areacode` varchar(30) ,
 `areaname` varchar(60) ,
 `parentareacode` varchar(6) 
)*/;

/*Table structure for table `view_city` */

DROP TABLE IF EXISTS `cl_tms`.`view_city`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_city` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_city` */;

/*!50001 CREATE TABLE  `view_city`(
 `tenantid` int(11) ,
 `areacode` varchar(30) ,
 `areaname` varchar(60) ,
 `parentareacode` varchar(6) 
)*/;

/*Table structure for table `view_delivery` */

DROP TABLE IF EXISTS `cl_tms`.`view_delivery`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_delivery` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_delivery` */;

/*!50001 CREATE TABLE  `view_delivery`(
 `tenantid` int(11) ,
 `deliveryno` varchar(30) ,
 `waybillno` varchar(30) ,
 `billdetailid` int(11) ,
 `currstock` int(11) ,
 `volume` decimal(10,2) ,
 `weight` decimal(10,2) ,
 `vehiclesupplierid` int(11) ,
 `vehiclesupplier` varchar(60) ,
 `driver` varchar(30) ,
 `vehicleno` varchar(10) ,
 `drivertel` varchar(13) ,
 `deliverytime` datetime ,
 `backbilltime` datetime ,
 `deliverybranch` varchar(30) ,
 `deliveryremark` varchar(200) ,
 `deliverycreator` int(11) ,
 `createtime` datetime ,
 `orderno` varchar(500) ,
 `senderbranch` varchar(30) ,
 `sendercustomerid` int(11) ,
 `sendercustomer` varchar(60) ,
 `sender` varchar(30) ,
 `sendertel` varchar(60) ,
 `senderprovince` varchar(30) ,
 `sendercity` varchar(30) ,
 `pickupaddress` varchar(200) ,
 `pickupuserid` int(11) ,
 `receiverbranch` varchar(30) ,
 `receivercustomerid` int(11) ,
 `receivercustomer` varchar(60) ,
 `receiver` varchar(30) ,
 `receivertel` varchar(60) ,
 `receiverprovince` varchar(30) ,
 `receivercity` varchar(30) ,
 `receiveraddress` varchar(200) ,
 `prepaidamount` decimal(10,2) ,
 `prepaidpaymethod` int(11) ,
 `collectamount` decimal(10,2) ,
 `backpaidamount` decimal(10,2) ,
 `totalamount` decimal(10,2) ,
 `transporttypeid` int(11) ,
 `shippingmethodid` int(11) ,
 `pickupmethodid` int(11) ,
 `goodspayment` decimal(10,2) ,
 `releasecondition` varchar(200) ,
 `smsmobileno` varchar(11) ,
 `deliverypwd` varchar(100) ,
 `backbillno` varchar(30) ,
 `backbillremark` varchar(200) ,
 `totalquantity` int(11) ,
 `totalweight` decimal(10,2) ,
 `totalvolume` decimal(10,2) ,
 `totalgoodsvalue` decimal(10,2) ,
 `totalfreight` decimal(10,2) ,
 `otherfee` decimal(10,2) ,
 `waybillremark` varchar(200) ,
 `branchcode` varchar(30) ,
 `creator` int(11) ,
 `sendertime` datetime ,
 `state` tinyint(4) ,
 `receiverdestination` varchar(30) ,
 `goodsname` varchar(200) ,
 `quantity` int(11) ,
 `goodsarrivaldate` datetime ,
 `packagetype` varchar(60) 
)*/;

/*Table structure for table `view_deliveryfee` */

DROP TABLE IF EXISTS `cl_tms`.`view_deliveryfee`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_deliveryfee` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_deliveryfee` */;

/*!50001 CREATE TABLE  `view_deliveryfee`(
 `tenantid` int(11) ,
 `deliveryno` varchar(30) ,
 `feename` varchar(60) ,
 `amount` decimal(10,2) ,
 `vehiclesupplier` varchar(60) ,
 `driver` varchar(30) ,
 `vehicleno` varchar(10) ,
 `drivertel` varchar(13) ,
 `deliverytime` datetime ,
 `backbilltime` datetime ,
 `remark` varchar(200) ,
 `creator` int(11) ,
 `createtime` datetime ,
 `branchcode` varchar(60) 
)*/;

/*Table structure for table `view_district` */

DROP TABLE IF EXISTS `cl_tms`.`view_district`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_district` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_district` */;

/*!50001 CREATE TABLE  `view_district`(
 `tenantid` int(11) ,
 `areacode` varchar(30) ,
 `areaname` varchar(60) ,
 `parentareacode` varchar(6) 
)*/;

/*Table structure for table `view_province` */

DROP TABLE IF EXISTS `cl_tms`.`view_province`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_province` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_province` */;

/*!50001 CREATE TABLE  `view_province`(
 `tenantid` int(11) ,
 `areacode` varchar(30) ,
 `areaname` varchar(60) ,
 `parentareacode` varchar(4) 
)*/;

/*Table structure for table `view_settlementcenter` */

DROP TABLE IF EXISTS `cl_tms`.`view_settlementcenter`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_settlementcenter` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_settlementcenter` */;

/*!50001 CREATE TABLE  `view_settlementcenter`(
 `branchcode` varchar(30) ,
 `branchname` varchar(60) ,
 `isenabled` tinyint(4) ,
 `tenantid` int(11) ,
 `innercode` varchar(20) ,
 `settlementcentercode` varchar(30) ,
 `settlementcentername` varchar(60) 
)*/;

/*Table structure for table `view_stowagefeelist` */

DROP TABLE IF EXISTS `cl_tms`.`view_stowagefeelist`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowagefeelist` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowagefeelist` */;

/*!50001 CREATE TABLE  `view_stowagefeelist`(
 `tenantid` int(11) ,
 `stowageno` varchar(30) ,
 `feeid` varchar(60) ,
 `amount` decimal(10,2) 
)*/;

/*Table structure for table `view_stowagelist` */

DROP TABLE IF EXISTS `cl_tms`.`view_stowagelist`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowagelist` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowagelist` */;

/*!50001 CREATE TABLE  `view_stowagelist`(
 `tenantid` int(11) ,
 `prestowageno` varchar(30) ,
 `stowagetype` varchar(5) ,
 `jobtype` varchar(2) ,
 `stowageno` varchar(30) ,
 `transportjobno` varchar(30) ,
 `etd` datetime ,
 `eta` datetime ,
 `depaturebranch` varchar(60) ,
 `viabranch` text ,
 `targetbranch` varchar(60) ,
 `vehiclesupplierid` int(11) ,
 `vehiclesupplier` varchar(60) ,
 `contactor` varchar(30) ,
 `tel` varchar(13) ,
 `vehicleno` varchar(10) ,
 `vehiclelicense` varchar(30) ,
 `driver` varchar(30) ,
 `vehiclelicensename` varchar(100) ,
 `vehiclelicenseattach` varchar(200) ,
 `drivinglicense` varchar(30) ,
 `drivinglicensename` varchar(100) ,
 `drivinglicenseattach` varchar(200) ,
 `branchcode` varchar(60) ,
 `remark` varchar(200) ,
 `creator` varchar(30) ,
 `createtime` datetime 
)*/;

/*Table structure for table `view_stowagesubdetaillist` */

DROP TABLE IF EXISTS `cl_tms`.`view_stowagesubdetaillist`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowagesubdetaillist` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowagesubdetaillist` */;

/*!50001 CREATE TABLE  `view_stowagesubdetaillist`(
 `tenantid` int(11) ,
 `prestowageno` varchar(30) ,
 `billdetailid` int(11) ,
 `stowageno` varchar(30) ,
 `waybillno` varchar(30) ,
 `stowagetype` varchar(5) ,
 `jobtype` varchar(2) ,
 `etd` datetime ,
 `eta` datetime ,
 `depaturebranch` varchar(60) ,
 `viabranch` text ,
 `targetbranch` varchar(60) ,
 `vehiclesupplier` varchar(60) ,
 `contactor` varchar(30) ,
 `tel` varchar(13) ,
 `vehicleno` varchar(10) ,
 `driver` varchar(30) ,
 `createbranch` varchar(60) ,
 `remark` varchar(200) ,
 `creator` varchar(30) ,
 `createtime` datetime ,
 `goodsname` varchar(200) ,
 `quantity` int(11) ,
 `volume` decimal(10,2) ,
 `weight` decimal(10,2) ,
 `transporttypeid` varchar(60) ,
 `shippingmethodid` varchar(60) ,
 `pickupmethodid` varchar(60) ,
 `receivercustomer` varchar(60) ,
 `senderbranch` varchar(60) ,
 `receiverdestination` varchar(60) ,
 `receiverbranch` varchar(60) ,
 `arrivalcount` int(11) ,
 `arrivalvolume` decimal(10,2) ,
 `arrivalweight` decimal(10,2) ,
 `deliveryno` varchar(30) ,
 `totalfee` decimal(32,2) 
)*/;

/*Table structure for table `view_stowageviarouteslist` */

DROP TABLE IF EXISTS `cl_tms`.`view_stowageviarouteslist`;

/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowageviarouteslist` */;
/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowageviarouteslist` */;

/*!50001 CREATE TABLE  `view_stowageviarouteslist`(
 `tenantid` int(11) ,
 `stowageno` varchar(30) ,
 `branchcode` varchar(60) ,
 `needpay` decimal(10,2) 
)*/;

/*View structure for view import_excel */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`import_excel` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`import_excel` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `import_excel` AS select distinct `e`.`configid` AS `configId`,`e`.`tenantid` AS `tenantId`,`e`.`businesstype` AS `businessType`,`e`.`bocode` AS `boCode`,`e`.`fieldcode` AS `fieldCode`,`e`.`required` AS `required`,`e`.`tabindex` AS `tabIndex`,`e`.`lookupsource` AS `lookupSource`,`t`.`fieldname` AS `fieldName` from (`bo_bizconfig` `e` left join `bo_bizfieldmeta` `t` on(((`e`.`fieldcode` = `t`.`fieldcode`) and (`t`.`bocode` in ('wb_waybill','wb_waybillgoods'))))) where (`e`.`businesstype` = 2) */;

/*View structure for view stowageFeeList */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`stowageFeeList` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`stowageFeeList` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `stowageFeeList` AS select `swsf`.`tenantid` AS `tenantid`,`swsf`.`stowageno` AS `stowageno`,`pubf`.`feename` AS `feename`,`swsf`.`amount` AS `amount` from (`sw_stowagefee` `swsf` left join `pub_fee` `pubf` on(((`pubf`.`tenantid` = `swsf`.`tenantid`) and (`swsf`.`feeid` = `pubf`.`feeid`)))) */;

/*View structure for view stowageViaroutesList */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`stowageViaroutesList` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`stowageViaroutesList` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `stowageViaroutesList` AS select `sws`.`tenantid` AS `tenantid`,`sws`.`stowageno` AS `stowageno`,`pubb`.`branchname` AS `branchname`,`sws`.`needpay` AS `needpay` from (`sw_stowageviaroutes` `sws` left join `pub_branch` `pubb` on(((`sws`.`tenantid` = `pubb`.`tenantid`) and (`sws`.`branchcode` = `pubb`.`branchcode`)))) */;

/*View structure for view view_area */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_area` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_area` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_area` AS select `t`.`tenantid` AS `tenantid`,`t`.`areacode` AS `areacode`,`t`.`areaname` AS `areaname`,left(`t`.`parentarea`,6) AS `parentareacode` from `pub_companyarea` `t` where (`t`.`arealevel` = '25') */;

/*View structure for view view_bigarea */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_bigarea` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_bigarea` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_bigarea` AS select `t`.`tenantid` AS `tenantid`,`t`.`areacode` AS `areacode`,`t`.`areaname` AS `areaname`,left(`t`.`parentarea`,6) AS `parentareacode` from `pub_companyarea` `t` where (`t`.`arealevel` = '15') */;

/*View structure for view view_city */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_city` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_city` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_city` AS select `t`.`tenantid` AS `tenantid`,`t`.`areacode` AS `areacode`,`t`.`areaname` AS `areaname`,left(`t`.`parentarea`,6) AS `parentareacode` from `pub_companyarea` `t` where (`t`.`arealevel` = '30') */;

/*View structure for view view_delivery */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_delivery` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_delivery` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_delivery` AS select `st`.`tenantid` AS `tenantid`,`st`.`deliveryno` AS `deliveryno`,`st`.`waybillno` AS `waybillno`,`st`.`billdetailid` AS `billdetailid`,`st`.`quantity` AS `currstock`,`st`.`volume` AS `volume`,`st`.`weight` AS `weight`,`s`.`vehiclesupplierid` AS `vehiclesupplierid`,`s`.`vehiclesupplier` AS `vehiclesupplier`,`s`.`driver` AS `driver`,`s`.`vehicleno` AS `vehicleno`,`s`.`drivertel` AS `drivertel`,`s`.`deliverytime` AS `deliverytime`,`s`.`backbilltime` AS `backbilltime`,`s`.`branchcode` AS `deliverybranch`,`s`.`remark` AS `deliveryremark`,`s`.`creator` AS `deliverycreator`,`s`.`createtime` AS `createtime`,`wb`.`orderno` AS `orderno`,`wb`.`senderbranch` AS `senderbranch`,`wb`.`sendercustomerid` AS `sendercustomerid`,`wb`.`sendercustomer` AS `sendercustomer`,`wb`.`sender` AS `sender`,`wb`.`sendertel` AS `sendertel`,`wb`.`senderprovince` AS `senderprovince`,`wb`.`sendercity` AS `sendercity`,`wb`.`pickupaddress` AS `pickupaddress`,`wb`.`pickupuserid` AS `pickupuserid`,`wb`.`receiverbranch` AS `receiverbranch`,`wb`.`receivercustomerid` AS `receivercustomerid`,`wb`.`receivercustomer` AS `receivercustomer`,`wb`.`receiver` AS `receiver`,`wb`.`receivertel` AS `receivertel`,`wb`.`receiverprovince` AS `receiverprovince`,`wb`.`receivercity` AS `receivercity`,`wb`.`receiveraddress` AS `receiveraddress`,`wb`.`prepaidamount` AS `prepaidamount`,`wb`.`prepaidpaymethod` AS `prepaidpaymethod`,`wb`.`collectamount` AS `collectamount`,`wb`.`backpaidamount` AS `backpaidamount`,`wb`.`totalamount` AS `totalamount`,`wb`.`transporttypeid` AS `transporttypeid`,`wb`.`shippingmethodid` AS `shippingmethodid`,`wb`.`pickupmethodid` AS `pickupmethodid`,`wb`.`goodspayment` AS `goodspayment`,`wb`.`releasecondition` AS `releasecondition`,`wb`.`smsmobileno` AS `smsmobileno`,`wb`.`deliverypwd` AS `deliverypwd`,`wb`.`backbillno` AS `backbillno`,`wb`.`backbillremark` AS `backbillremark`,`wb`.`totalquantity` AS `totalquantity`,`wb`.`totalweight` AS `totalweight`,`wb`.`totalvolume` AS `totalvolume`,`wb`.`totalgoodsvalue` AS `totalgoodsvalue`,`wb`.`totalfreight` AS `totalfreight`,`wb`.`otherfee` AS `otherfee`,`wb`.`remark` AS `waybillremark`,`wb`.`branchcode` AS `branchcode`,`wb`.`creator` AS `creator`,`wb`.`createtime` AS `sendertime`,`wb`.`state` AS `state`,`wb`.`receiverdestination` AS `receiverdestination`,`wbd`.`goodsname` AS `goodsname`,`wbd`.`quantity` AS `quantity`,`gr`.`operatetime` AS `goodsarrivaldate`,`pt`.`packagetypename` AS `packagetype` from (((((`st_deliverydetail` `st` join `st_delivery` `s` on(((`st`.`deliveryno` = `s`.`deliveryno`) and (`st`.`tenantid` = `s`.`tenantid`)))) left join `wb_waybill` `wb` on(((`st`.`waybillno` = `wb`.`waybillno`) and (`st`.`tenantid` = `wb`.`tenantid`)))) left join `wb_waybillgoods` `wbd` on(((`st`.`billdetailid` = `wbd`.`billdetailid`) and (`st`.`tenantid` = `wbd`.`tenantid`)))) left join `st_goodsarrival` `gr` on(((`gr`.`waybillno` = `st`.`waybillno`) and (`gr`.`tenantid` = `st`.`tenantid`) and (`gr`.`billdetailid` = `wbd`.`billdetailid`)))) left join `pub_packagetype` `pt` on(((`wbd`.`packagetypeid` = `pt`.`packagetypeid`) and (`wbd`.`tenantid` = `pt`.`tenantid`)))) */;

/*View structure for view view_deliveryfee */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_deliveryfee` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_deliveryfee` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_deliveryfee` AS select `f`.`tenantid` AS `tenantid`,`f`.`deliveryno` AS `deliveryno`,`pf`.`feename` AS `feename`,`f`.`amount` AS `amount`,`s`.`vehiclesupplier` AS `vehiclesupplier`,`s`.`driver` AS `driver`,`s`.`vehicleno` AS `vehicleno`,`s`.`drivertel` AS `drivertel`,`s`.`deliverytime` AS `deliverytime`,`s`.`backbilltime` AS `backbilltime`,`s`.`remark` AS `remark`,`s`.`creator` AS `creator`,`s`.`createtime` AS `createtime`,`pb`.`branchname` AS `branchcode` from (((`st_deliveryfee` `f` join `st_delivery` `s` on(((`s`.`tenantid` = `f`.`tenantid`) and (`s`.`deliveryno` = `f`.`deliveryno`)))) left join `pub_fee` `pf` on(((`f`.`tenantid` = `pf`.`tenantid`) and (`f`.`feeid` = `pf`.`feeid`)))) left join `pub_branch` `pb` on(((`pb`.`branchcode` = `s`.`branchcode`) and (`pb`.`tenantid` = `s`.`tenantid`)))) */;

/*View structure for view view_district */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_district` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_district` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_district` AS select `t`.`tenantid` AS `tenantid`,`t`.`areacode` AS `areacode`,`t`.`areaname` AS `areaname`,left(`t`.`parentarea`,6) AS `parentareacode` from `pub_companyarea` `t` where (`t`.`arealevel` = '40') */;

/*View structure for view view_province */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_province` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_province` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_province` AS select `t`.`tenantid` AS `tenantid`,`t`.`areacode` AS `areacode`,`t`.`areaname` AS `areaname`,left(`t`.`parentarea`,4) AS `parentareacode` from `pub_companyarea` `t` where (`t`.`arealevel` = '20') */;

/*View structure for view view_settlementcenter */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_settlementcenter` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_settlementcenter` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_settlementcenter` AS select `t`.`branchcode` AS `branchcode`,`t`.`branchname` AS `branchname`,`t`.`isenabled` AS `isenabled`,`t`.`tenantid` AS `tenantid`,`t`.`innercode` AS `innercode`,`t`.`branchcode` AS `settlementcentercode`,`t`.`branchname` AS `settlementcentername` from `pub_branch` `t` where (`t`.`issettlementcenter` = 1) union select `t`.`branchcode` AS `branchcode`,`t`.`branchname` AS `branchname`,`t`.`isenabled` AS `isenabled`,`t`.`tenantid` AS `tenantid`,`t`.`innercode` AS `innercode`,`m`.`branchcode` AS `settlementcentercode`,`m`.`branchname` AS `settlementcentername` from (`pub_branch` `t` left join `pub_branch` `m` on((`t`.`settlementcenter` = `m`.`branchcode`))) where (`t`.`issettlementcenter` = 0) */;

/*View structure for view view_stowagefeelist */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowagefeelist` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowagefeelist` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_stowagefeelist` AS select `swsf`.`tenantid` AS `tenantid`,`swsf`.`stowageno` AS `stowageno`,`pubf`.`feename` AS `feeid`,`swsf`.`amount` AS `amount` from (`sw_stowagefee` `swsf` left join `pub_fee` `pubf` on(((`pubf`.`tenantid` = `swsf`.`tenantid`) and (`swsf`.`feeid` = `pubf`.`feeid`)))) */;

/*View structure for view view_stowagelist */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowagelist` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowagelist` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_stowagelist` AS select `sw`.`tenantid` AS `tenantid`,`sw`.`prestowageno` AS `prestowageno`,(case `sw`.`stowagetype` when 1 then '预配载确认' when 2 then '事后配载' end) AS `stowagetype`,(case `sw`.`jobtype` when 1 then '干线' when 2 then '短驳' end) AS `jobtype`,`sw`.`stowageno` AS `stowageno`,`sw`.`transportjobno` AS `transportjobno`,`sw`.`etd` AS `etd`,`sw`.`eta` AS `eta`,`pubbd`.`branchname` AS `depaturebranch`,(select `fn_getbranchnames`(`sw`.`viabranch`,`sw`.`tenantid`)) AS `viabranch`,`pubbt`.`branchname` AS `targetbranch`,`sw`.`vehiclesupplierid` AS `vehiclesupplierid`,`sw`.`vehiclesupplier` AS `vehiclesupplier`,`sw`.`contactor` AS `contactor`,`sw`.`tel` AS `tel`,`sw`.`vehicleno` AS `vehicleno`,`sw`.`vehiclelicense` AS `vehiclelicense`,`sw`.`driver` AS `driver`,`sw`.`vehiclelicensename` AS `vehiclelicensename`,`sw`.`vehiclelicenseattach` AS `vehiclelicenseattach`,`sw`.`drivinglicense` AS `drivinglicense`,`sw`.`drivinglicensename` AS `drivinglicensename`,`sw`.`drivinglicenseattach` AS `drivinglicenseattach`,`pubbs`.`branchname` AS `branchcode`,`sw`.`remark` AS `remark`,`pubu`.`username` AS `creator`,`sw`.`createtime` AS `createtime` from ((((`sw_stowage` `sw` left join `pub_branch` `pubbt` on(((`sw`.`tenantid` = `pubbt`.`tenantid`) and (`sw`.`targetbranch` = `pubbt`.`branchcode`)))) left join `pub_branch` `pubbd` on(((`sw`.`tenantid` = `pubbd`.`tenantid`) and (`sw`.`depaturebranch` = `pubbd`.`branchcode`)))) left join `pub_branch` `pubbs` on(((`sw`.`tenantid` = `pubbs`.`tenantid`) and (`sw`.`branchcode` = `pubbs`.`branchcode`)))) left join `pub_user` `pubu` on(((`sw`.`creator` = `pubu`.`userid`) and (`sw`.`tenantid` = `pubu`.`tenantid`)))) */;

/*View structure for view view_stowagesubdetaillist */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowagesubdetaillist` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowagesubdetaillist` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_stowagesubdetaillist` AS select `sw`.`tenantid` AS `tenantid`,`sw`.`prestowageno` AS `prestowageno`,`std`.`billdetailid` AS `billdetailid`,`sw`.`stowageno` AS `stowageno`,`sws`.`waybillno` AS `waybillno`,(case `sw`.`stowagetype` when 1 then '预配载确认' when 2 then '事后配载' end) AS `stowagetype`,(case `sw`.`jobtype` when 1 then '干线' when 2 then '短驳' end) AS `jobtype`,`sw`.`etd` AS `etd`,`sw`.`eta` AS `eta`,`pubbd`.`branchname` AS `depaturebranch`,(select `fn_getbranchnames`(`sw`.`viabranch`,`sw`.`tenantid`)) AS `viabranch`,`pubbt`.`branchname` AS `targetbranch`,`sw`.`vehiclesupplier` AS `vehiclesupplier`,`sw`.`contactor` AS `contactor`,`sw`.`tel` AS `tel`,`sw`.`vehicleno` AS `vehicleno`,`sw`.`driver` AS `driver`,`pubbs`.`branchname` AS `createbranch`,`sw`.`remark` AS `remark`,`pubu`.`username` AS `creator`,`sw`.`createtime` AS `createtime`,`wbwg`.`goodsname` AS `goodsname`,`sws`.`quantity` AS `quantity`,`sws`.`volume` AS `volume`,`sws`.`weight` AS `weight`,`pubt`.`transporttypename` AS `transporttypeid`,`pubs`.`shippingmethodname` AS `shippingmethodid`,`pubp`.`pickupmethodname` AS `pickupmethodid`,`wb`.`receivercustomer` AS `receivercustomer`,`pubw`.`branchname` AS `senderbranch`,`pubd`.`destinationname` AS `receiverdestination`,`pubr`.`branchname` AS `receiverbranch`,`std`.`quantity` AS `arrivalcount`,`std`.`volume` AS `arrivalvolume`,`std`.`weight` AS `arrivalweight`,`std`.`deliveryno` AS `deliveryno`,(select sum(`swf`.`amount`) from `sw_stowagefee` `swf` where ((`swf`.`tenantid` = `sw`.`tenantid`) and (`swf`.`stowageno` = `sw`.`stowageno`))) AS `totalfee` from ((((((((((((((`sw_stowage` `sw` left join `pub_branch` `pubbt` on(((`sw`.`tenantid` = `pubbt`.`tenantid`) and (`sw`.`targetbranch` = `pubbt`.`branchcode`)))) left join `pub_branch` `pubbd` on(((`sw`.`tenantid` = `pubbd`.`tenantid`) and (`sw`.`depaturebranch` = `pubbd`.`branchcode`)))) left join `pub_branch` `pubbs` on(((`sw`.`tenantid` = `pubbs`.`tenantid`) and (`sw`.`branchcode` = `pubbs`.`branchcode`)))) left join `sw_stowagesubdetail` `sws` on(((`sws`.`tenantid` = `sw`.`tenantid`) and (`sws`.`stowageno` = `sw`.`stowageno`)))) left join `wb_waybillgoods` `wbwg` on(((`wbwg`.`tenantid` = `sw`.`tenantid`) and (`wbwg`.`billdetailid` = `sws`.`billdetailid`)))) left join `pub_user` `pubu` on(((`sw`.`creator` = `pubu`.`userid`) and (`sw`.`tenantid` = `pubu`.`tenantid`)))) left join `wb_waybill` `wb` on(((`sws`.`waybillno` = `wb`.`waybillno`) and (`sw`.`tenantid` = `wb`.`tenantid`)))) left join `pub_transporttype` `pubt` on(((`pubt`.`transporttypeid` = `wb`.`transporttypeid`) and (`pubt`.`tenantid` = `sw`.`tenantid`)))) left join `pub_shippingmethod` `pubs` on(((`pubs`.`tenantid` = `sw`.`tenantid`) and (`pubs`.`shippingmethodid` = `wb`.`shippingmethodid`)))) left join `pub_pickupmethod` `pubp` on(((`pubp`.`tenantid` = `sw`.`tenantid`) and (`pubp`.`pickupmethodid` = `wb`.`pickupmethodid`)))) left join `pub_branch` `pubw` on(((`pubw`.`tenantid` = `sw`.`tenantid`) and (`pubw`.`branchcode` = `wb`.`senderbranch`)))) left join `pub_branch` `pubr` on(((`pubr`.`tenantid` = `sw`.`tenantid`) and (`pubr`.`branchcode` = `wb`.`receiverbranch`)))) left join `pub_destination` `pubd` on(((`pubd`.`tenantid` = `sw`.`tenantid`) and (`pubd`.`destinationcode` = `wb`.`receiverdestination`)))) left join `st_deliverydetail` `std` on(((`std`.`tenantid` = `sw`.`tenantid`) and (`std`.`waybillno` = `wb`.`waybillno`) and (`std`.`billdetailid` = `wbwg`.`billdetailid`)))) */;

/*View structure for view view_stowageviarouteslist */

/*!50001 DROP TABLE IF EXISTS `cl_tms`.`view_stowageviarouteslist` */;
/*!50001 DROP VIEW IF EXISTS `cl_tms`.`view_stowageviarouteslist` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`tms`@`%` SQL SECURITY DEFINER VIEW `view_stowageviarouteslist` AS select `sws`.`tenantid` AS `tenantid`,`sws`.`stowageno` AS `stowageno`,`pubb`.`branchname` AS `branchcode`,`sws`.`needpay` AS `needpay` from (`sw_stowageviaroutes` `sws` left join `pub_branch` `pubb` on(((`sws`.`tenantid` = `pubb`.`tenantid`) and (`sws`.`branchcode` = `pubb`.`branchcode`)))) */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;


ALTER TABLE `cl_tms`.`pub_user` CHANGE COLUMN `tel` `tel` VARCHAR(45) NOT NULL COMMENT 'tel#电话号码' ;

DROP VIEW IF EXISTS `cl_tms`.`import_excel` ;
USE `cl_tms`;
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_importexcel` AS
    select distinct
        `e`.`configid` AS `configId`,
        `e`.`tenantid` AS `tenantId`,
        `e`.`businesstype` AS `businessType`,
        `e`.`bocode` AS `boCode`,
        `e`.`fieldcode` AS `fieldCode`,
        `e`.`required` AS `required`,
        `e`.`tabindex` AS `tabIndex`,
        `e`.`lookupsource` AS `lookupSource`,
        `t`.`fieldname` AS `fieldName`
    from
        (`cl_tms`.`bo_bizconfig` `e`
        left join `cl_tms`.`bo_bizfieldmeta` `t` ON (((`e`.`fieldcode` = `t`.`fieldcode`)
            and (`t`.`bocode` in ('wb_waybill' , 'wb_waybillgoods')))))
    where
        (`e`.`businesstype` = 2);


DROP VIEW IF EXISTS `cl_tms`.`view_stowagelist` ;
USE `cl_tms`;
CREATE 
    ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_stowagelist` AS
    select 
        `sw`.`tenantid` AS `tenantid`,
        `sw`.`prestowageno` AS `prestowageno`,
        (case `sw`.`stowagetype`
            when 1 then '预配载确认'
            when 2 then '事后配载'
        end) AS `stowagetype`,
        (case `sw`.`jobtype`
            when 1 then '干线'
            when 2 then '短驳'
        end) AS `jobtype`,
        `sw`.`stowageno` AS `stowageno`,
        `sw`.`transportjobno` AS `transportjobno`,
        `sw`.`etd` AS `etd`,
        `sw`.`eta` AS `eta`,
        `pubbd`.`branchname` AS `depaturebranch`,
        (select fn_getbranchnames(`sw`.`viabranch`, `sw`.`tenantid`)) AS `viabranch`,
        `pubbt`.`branchname` AS `targetbranch`,
        `sw`.`vehiclesupplierid` AS `vehiclesupplierid`,
        `sw`.`vehiclesupplier` AS `vehiclesupplier`,
        `sw`.`contactor` AS `contactor`,
        `sw`.`tel` AS `tel`,
        `sw`.`vehicleno` AS `vehicleno`,
        `sw`.`vehiclelicense` AS `vehiclelicense`,
        `sw`.`driver` AS `driver`,
        `sw`.`vehiclelicensename` AS `vehiclelicensename`,
        `sw`.`vehiclelicenseattach` AS `vehiclelicenseattach`,
        `sw`.`drivinglicense` AS `drivinglicense`,
        `sw`.`drivinglicensename` AS `drivinglicensename`,
        `sw`.`drivinglicenseattach` AS `drivinglicenseattach`,
        `pubbs`.`branchname` AS `branchcode`,
        `sw`.`remark` AS `remark`,
        `pubu`.`username` AS `creator`,
        `sw`.`createtime` AS `createtime`
    from
        ((((`sw_stowage` `sw`
        left join `pub_branch` `pubbt` ON (((`sw`.`tenantid` = `pubbt`.`tenantid`)
            and (`sw`.`targetbranch` = `pubbt`.`branchcode`))))
        left join `pub_branch` `pubbd` ON (((`sw`.`tenantid` = `pubbd`.`tenantid`)
            and (`sw`.`depaturebranch` = `pubbd`.`branchcode`))))
        left join `pub_branch` `pubbs` ON (((`sw`.`tenantid` = `pubbs`.`tenantid`)
            and (`sw`.`branchcode` = `pubbs`.`branchcode`))))
        left join `pub_user` `pubu` ON (((`sw`.`creator` = `pubu`.`userid`)
            and (`sw`.`tenantid` = `pubu`.`tenantid`))));
			
		
	
DROP VIEW IF EXISTS `cl_tms`.`view_stowagesubdetaillist` ;
USE `cl_tms`;	
	CREATE 
    ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_stowagesubdetaillist` AS
    select 
        `sw`.`tenantid` AS `tenantid`,
        `sw`.`prestowageno` AS `prestowageno`,
        `std`.`billdetailid` AS `billdetailid`,
        `sw`.`stowageno` AS `stowageno`,
        `sws`.`waybillno` AS `waybillno`,
        (case `sw`.`stowagetype`
            when 1 then '预配载确认'
            when 2 then '事后配载'
        end) AS `stowagetype`,
        (case `sw`.`jobtype`
            when 1 then '干线'
            when 2 then '短驳'
        end) AS `jobtype`,
        `sw`.`etd` AS `etd`,
        `sw`.`eta` AS `eta`,
        `pubbd`.`branchname` AS `depaturebranch`,
        (select fn_getbranchnames(`sw`.`viabranch`, `sw`.`tenantid`)) AS `viabranch`,
        `pubbt`.`branchname` AS `targetbranch`,
        `sw`.`vehiclesupplier` AS `vehiclesupplier`,
        `sw`.`contactor` AS `contactor`,
        `sw`.`tel` AS `tel`,
        `sw`.`vehicleno` AS `vehicleno`,
        `sw`.`driver` AS `driver`,
        `pubbs`.`branchname` AS `createbranch`,
        `sw`.`remark` AS `remark`,
        `pubu`.`username` AS `creator`,
        `sw`.`createtime` AS `createtime`,
        `wbwg`.`goodsname` AS `goodsname`,
        `sws`.`quantity` AS `quantity`,
        `sws`.`volume` AS `volume`,
        `sws`.`weight` AS `weight`,
        `pubt`.`transporttypename` AS `transporttypeid`,
        `pubs`.`shippingmethodname` AS `shippingmethodid`,
        `pubp`.`pickupmethodname` AS `pickupmethodid`,
        `wb`.`receivercustomer` AS `receivercustomer`,
        `pubw`.`branchname` AS `senderbranch`,
        `pubd`.`destinationname` AS `receiverdestination`,
        `pubr`.`branchname` AS `receiverbranch`,
        `std`.`quantity` AS `arrivalcount`,
        `std`.`volume` AS `arrivalvolume`,
        `std`.`weight` AS `arrivalweight`,
        `std`.`deliveryno` AS `deliveryno`,
        (select 
                sum(`swf`.`amount`)
            from
                `sw_stowagefee` `swf`
            where
                ((`swf`.`tenantid` = `sw`.`tenantid`)
                    and (`swf`.`stowageno` = `sw`.`stowageno`))) AS `totalfee`
    from
        ((((((((((((((`sw_stowage` `sw`
        left join `pub_branch` `pubbt` ON (((`sw`.`tenantid` = `pubbt`.`tenantid`)
            and (`sw`.`targetbranch` = `pubbt`.`branchcode`))))
        left join `pub_branch` `pubbd` ON (((`sw`.`tenantid` = `pubbd`.`tenantid`)
            and (`sw`.`depaturebranch` = `pubbd`.`branchcode`))))
        left join `pub_branch` `pubbs` ON (((`sw`.`tenantid` = `pubbs`.`tenantid`)
            and (`sw`.`branchcode` = `pubbs`.`branchcode`))))
        left join `sw_stowagesubdetail` `sws` ON (((`sws`.`tenantid` = `sw`.`tenantid`)
            and (`sws`.`stowageno` = `sw`.`stowageno`))))
        left join `wb_waybillgoods` `wbwg` ON (((`wbwg`.`tenantid` = `sw`.`tenantid`)
            and (`wbwg`.`billdetailid` = `sws`.`billdetailid`))))
        left join `pub_user` `pubu` ON (((`sw`.`creator` = `pubu`.`userid`)
            and (`sw`.`tenantid` = `pubu`.`tenantid`))))
        left join `wb_waybill` `wb` ON (((`sws`.`waybillno` = `wb`.`waybillno`)
            and (`sw`.`tenantid` = `wb`.`tenantid`))))
        left join `pub_transporttype` `pubt` ON (((`pubt`.`transporttypeid` = `wb`.`transporttypeid`)
            and (`pubt`.`tenantid` = `sw`.`tenantid`))))
        left join `pub_shippingmethod` `pubs` ON (((`pubs`.`tenantid` = `sw`.`tenantid`)
            and (`pubs`.`shippingmethodid` = `wb`.`shippingmethodid`))))
        left join `pub_pickupmethod` `pubp` ON (((`pubp`.`tenantid` = `sw`.`tenantid`)
            and (`pubp`.`pickupmethodid` = `wb`.`pickupmethodid`))))
        left join `pub_branch` `pubw` ON (((`pubw`.`tenantid` = `sw`.`tenantid`)
            and (`pubw`.`branchcode` = `wb`.`senderbranch`))))
        left join `pub_branch` `pubr` ON (((`pubr`.`tenantid` = `sw`.`tenantid`)
            and (`pubr`.`branchcode` = `wb`.`receiverbranch`))))
        left join `pub_destination` `pubd` ON (((`pubd`.`tenantid` = `sw`.`tenantid`)
            and (`pubd`.`destinationcode` = `wb`.`receiverdestination`))))
        left join `st_deliverydetail` `std` ON (((`std`.`tenantid` = `sw`.`tenantid`)
            and (`std`.`waybillno` = `wb`.`waybillno`)
            and (`std`.`billdetailid` = `wbwg`.`billdetailid`))));		
	
ALTER TABLE `cl_tms`.`sys_tenant` 
CHANGE COLUMN `tenantshortcode` `tenantshortcode` VARCHAR(10) NOT NULL COMMENT 'tenantShortCode#租户代号#用于系统单号的生成。  仅英文字母组成。' ;




CREATE DEFINER=`tms`@`%` FUNCTION `cl_tms`.`fn_getbranchnames`(branchcodes varchar(2000),tenant int) RETURNS varchar(4000) CHARSET utf8
SQL SECURITY DEFINER
BEGIN
declare _branchname  varchar(60);         -- 网点名称  
declare _branchcode  varchar(30);     -- 网点代码   
declare branchnames varchar(4000);   -- 网点名称集合

set branchnames='';

while (LOCATE(',',branchcodes)>0) do

  set _branchcode=substring(branchcodes,1,LOCATE(',',branchcodes)-1);

  select branchname into _branchname from pub_branch where tenantid=tenant and branchcode=_branchcode;

  if (length(branchnames)=0) then
    set branchnames=_branchname;
  else
    set branchnames=concat(branchnames,',',_branchname);
  end if;

  set branchcodes = substring(branchcodes,LOCATE(',',branchcodes)+1) ;

   if (LOCATE(',',branchcodes)=0 ) then
     select branchname into _branchname from pub_branch where tenantid=tenant and branchcode=branchcodes;
     set branchnames=concat(branchnames,',',_branchname);
   end if;

end while;

RETURN branchnames;

END


ALTER TABLE `cl_tms`.`sys_tenant` CHANGE COLUMN `ruleversion` `ruleversion` INT(3) NOT NULL DEFAULT '0' COMMENT '运单规则版本号' ;

--	.数据库分库：增加了业务对象跨库的支持——分库准备工作
 ALTER TABLE `cl_tms`.`bo_bizobjectmeta` 
 ADD COLUMN `datasource` VARCHAR(30) NULL default 'tbms' COMMENT 'datasource#数据来源#数据来源是指连接数据库的jdbc datasource的ID名，一般为产品名' AFTER `templates`;

 ALTER TABLE `cl_tms`.`pub_user` ADD COLUMN `usertype` TINYINT(4) NOT NULL DEFAULT '0' COMMENT 'userType#用户类型#可选值：0-租户内部用户，1-租户客户用户',
 ADD COLUMN `customerid` INT(11) DEFAULT NULL COMMENT 'customerId#客户ID#userType=1时有效';
-- -----------------------------------------------------

-- .打印设置及修改：增加高度字段
ALTER TABLE `cl_tms`.`pub_printtext` ADD COLUMN `height` FLOAT NULL COMMENT 'Height#高度' AFTER `barcodeshowtext`;
-- ----------------

-- 修改appversion字段为非空
ALTER TABLE `cl_tms`.`sys_tenant` CHANGE COLUMN `appversion` `appversion` INT(3) NOT NULL DEFAULT '0' COMMENT 'App版本信息 ' ;
update `cl_tms`.`sys_tenant` set appversion=0 where appversion is null;
-- ------------------------------------------------------------------

-- 修改视图 `view_settlementcenter`;
DROP VIEW IF EXISTS `cl_tms`.`view_settlementcenter`;
USE `cl_tms`;
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_settlementcenter` AS
    select 
        `t`.`branchcode` AS `branchcode`,
        `t`.`branchname` AS `branchname`,
        `t`.`isenabled` AS `isenabled`,
        `t`.`tenantid` AS `tenantid`,
        `t`.`innercode` AS `innercode`,
        `t`.`branchcode` AS `settlementcentercode`,
        `t`.`branchname` AS `settlementcentername`
    from
        `pub_branch` `t`
    where
        (`t`.`issettlementcenter` = 1) 
    union select 
        `t`.`branchcode` AS `branchcode`,
        `t`.`branchname` AS `branchname`,
        `t`.`isenabled` AS `isenabled`,
        `t`.`tenantid` AS `tenantid`,
        `t`.`innercode` AS `innercode`,
        `m`.`branchcode` AS `settlementcentercode`,
        `m`.`branchname` AS `settlementcentername`
    from
        `pub_branch` `t`
        left join `pub_branch` `m` ON `t`.`settlementcenter` = `m`.`branchcode`
            and `t`.`tenantid` = `m`.`tenantid`
    where
        (`t`.`issettlementcenter` = 0);
	
-- ------------------------------------






/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/09
 * TMS系统新开通租户的基础资料初始化
*/
ALTER TABLE `cl_tms`.`pub_vehiclesupplier`   
MODIFY `settlementperiod` VARCHAR(3) NULL   COMMENT 'settlementPeriod#结算周期#正整数转换来的字符串';
-- --------------------------------------



--  库存表等表的索引优化
ALTER TABLE `cl_tms`.`st_stock` 
ADD INDEX `ix_st_stock_1` (`branchcode` ASC, `waybillno` ASC);

ALTER TABLE `cl_tms`.`st_goodsarrival` 
ADD INDEX `ix_st_goodsarrival_1` (`stowageno` ASC);

ALTER TABLE `cl_tms`.`wb_waybillgoods` 
ADD INDEX `ix_wb_waybillgoods_1` (`waybillno` ASC);

ALTER TABLE `cl_tms`.`st_goodsarrival` 
ADD INDEX `ix_st_goodsarrival_2` (`waybillno` ASC);
--  --------------------------------------------------------------------------------------------------------------------



-- 运单录入表增加创建网点字段
ALTER TABLE `cl_tms`.`wb_waybill` 
ADD COLUMN `createbranch` VARCHAR(30) NULL COMMENT 'createBranch#创建网点' AFTER `version`;
--  --------------------------------------------------------------------------------------------------------------------


/*
网点维护：1）币种取消必填；  2）“是否财...”、“代收金额...”需显示完整
*/
  ALTER TABLE `cl_tms`.`pub_branch`   
  MODIFY `currencyid` VARCHAR(11) NULL   COMMENT 'currencyId#币种id#源自中心币种表';



/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/09
 * TMS系统新开通租户的基础资料初始化
*/
-- ----------------SQL BEGIN----------------------
ALTER TABLE `cl_tms`.`pub_vehiclesupplier`   
MODIFY `settlementperiod` VARCHAR(3) NULL   COMMENT 'settlementPeriod#结算周期#正整数转换来的字符串';

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementPeriod';
-- ----------------SQL END----------------------

-- menu表增加字段visible
ALTER TABLE `cl_tms`.`ui_menu` ADD COLUMN `visible` TINYINT(1) NOT NULL DEFAULT 1 COMMENT 'visible#是否显示#可选值：1-显示；0-不显示。 默认为0' AFTER `displayorder`;

	

/* 
 * Feature ID: 579
 * Bugzilla ID: N/A
 * Author: Terry.Zhong
 * Date: 2015/07/17
 * 租户表、网点表的字段按平台、TMS两个库分开，涉及引用字段的地方、基础资料页面等都需要修改
*/
-- ----------------SQL BEGIN----------------------
/*新增网点参数配置表*/
-- DROP TABLE IF EXISTS `pub_branchsetting`;
CREATE TABLE `cl_tms`.`pub_branchsetting` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#分支机构编码',
  `stowagerights` tinyint(3) DEFAULT NULL COMMENT '配载权限#可选值：1- 短驳； 2- 干线',
  `isfreightcollect` tinyint(3) DEFAULT NULL COMMENT '是否到付#可选值：1-支持到付； 0-不支持',
  `ispaymentcollect` tinyint(3) DEFAULT NULL COMMENT '代收货款#可选值：1-是； 0-否',
  `paymentcollectlimit` decimal(10,2) DEFAULT NULL COMMENT '代收金额额度#支持代收货款时，该字段有效',
  `dispatchrange` varchar(2000) DEFAULT NULL COMMENT '送货范围',
  PRIMARY KEY (`tenantid`,`branchcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='存储租户的各级分支机构的业务选项';


/*新增租户参数配置配置表*/
DROP TABLE IF EXISTS `cl_tms`.`pub_tenantsetting`;
CREATE TABLE `cl_tms`.`pub_tenantsetting` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `scanchildbilltype` tinyint(3) NOT NULL DEFAULT '1' COMMENT 'scanChildBillType#子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单',
  `goodsarrivaltype` tinyint(3) NOT NULL DEFAULT '1' COMMENT 'goodsArrivalType#先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认 \r',
  `ruleversion` tinyint(3) DEFAULT '0' COMMENT '运单规则版本号',
  `expresstraceurl` varchar(200) DEFAULT NULL COMMENT '快件跟踪web service地址',
  `managedevice` tinyint(3) DEFAULT '1' COMMENT '设备管理状态：1启用 0禁用',
  `interfacetype` varchar(3) DEFAULT NULL COMMENT '接口类型',
  `aschildbill` tinyint(3) NOT NULL COMMENT '主单作为子单#可选值：1-是；0-否。是表示子单数比件数少1.',
  `appversion` tinyint(3) NOT NULL DEFAULT '0' COMMENT 'App版本信息',
  `applink` varchar(200) NOT NULL COMMENT 'App升级版本地址',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='存储各个租户的业务选项';



/*删除网点表多余字段*/
alter table `cl_tms`.`pub_branch` drop column stowagerights;
alter table `cl_tms`.`pub_branch` drop column isfreightcollect;
alter table `cl_tms`.`pub_branch` drop column ispaymentcollect;
alter table `cl_tms`.`pub_branch` drop column paymentcollectlimit;
alter table `cl_tms`.`pub_branch` drop column dispatchrange;


/*删除租户表多余字段*/
alter table `cl_tms`.`sys_tenant` drop column ruleversion;
alter table `cl_tms`.`sys_tenant` drop column expresstraceurl;
alter table `cl_tms`.`sys_tenant` drop column managedevice;
alter table `cl_tms`.`sys_tenant` drop column interfacetype;
alter table `cl_tms`.`sys_tenant` drop column appversion;
alter table `cl_tms`.`sys_tenant` drop column applink;



/*删除子单起始表及其权限数据*/
DROP TABLE IF EXISTS `cl_tms`.`pub_childbillstart`;



/*创建登录日志表*/
create table cl_tms.log_loginlog
(
   logid                int not null auto_increment comment 'logId#日志ID',
   tenantid             int not null comment 'tenantId#租户ID',
   userid               int not null comment 'userId#用户ID',
   username             varchar(32) not null comment 'userName#用户名称',
   usercode             varchar(32) not null comment 'userCode#用户编码',
   logintime            datetime not null comment 'logintTime#登录时间',
   logouttime           datetime comment 'logoutTime#退出时间',
   productcode          varchar(32) not null comment 'productCode#产品编码',
   token                varchar(64) not null comment 'token#会话令牌',
   clientip             varchar(32) not null comment 'clientIp#客户端IP地址',
   primary key (logid)
);
alter table cl_tms.log_loginlog comment '用户登录日志';



/*
Feature ID:574
Author:Summer.Wu
Description: 1,卸车扫描基本完成；2，接货扫描基本完成；
SQL: -----------------------SummerSqlStart---------------------
*/
ALTER TABLE cl_tms.st_delivery ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE cl_tms.sw_stowage ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE cl_tms.wb_pickupdispatch ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
-- ---------------------SummerSqlEnd---------------------



/* 
 * Feature ID: ：560
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 到货是否必须做车辆到达确认的节点控制配置
*/
ALTER TABLE `cl_tms`.`st_vehiclearrival` ADD COLUMN `ignorearrivalstate` TINYINT(4) NULL DEFAULT '0' COMMENT 'ignoreArrivalState#忽略车辆到达状态#可选值：0- 不忽略；1-忽略' AFTER `createtime`;
--  --------------------------------------------------------------------------------------------------------------------



ALTER TABLE `cl_tms`.`pub_vehicle`   
  CHANGE `supplierid` `supplierid` INT(11) NULL   COMMENT 'supplierId#所属供应商',
  CHANGE `contactor` `contactor` VARCHAR(30) CHARSET utf8 COLLATE utf8_general_ci NOT NULL   COMMENT 'contactor#联系人';
  
  
 
  /* 
 * Feature ID: 567
 * Bugzilla ID: N/A
 * Author: Elvis.cai
 * Date: 2015/07/20
 * Change Description: 打印：月结清单、回付清单打印模板的设置
*/
CREATE  OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
	VIEW `cl_tms`.view_monthlybill AS 
SELECT monthbill.tenantid,monthbill.customername,monthbill.monthlybillno,monthbill.monthlyamount,monthbill.createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.prepaidamount,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
pb.branchname AS receiverbranchname,pd.destinationname AS receiverdestinationname 
FROM cl_tms.fin_monthlybill monthbill 
INNER JOIN cl_tms.fin_monthlybilldetail detail ON monthbill.monthlybillno = detail.monthlybillno AND monthbill.tenantid = detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid 
INNER JOIN cl_tms.pub_branch pb ON waybill.senderbranch = pb.branchcode AND waybill.tenantid= pb.tenantid 
INNER JOIN cl_tms.pub_destination pd ON waybill.receiverdestination = pd.destinationcode AND waybill.tenantid= pd.tenantid;

CREATE  OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
	VIEW `cl_tms`.view_backpaid AS 
SELECT paid.tenantid,paid.backpaidlistno,paid.backpaidamount backpaidamount,paid.customername,paid.createtime AS createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.backpaidamount AS backpaidamountdetail,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
pb.branchname AS receiverbranchname,pd.destinationname AS receiverdestinationname
FROM cl_tms.fin_backpaidlist paid 
INNER JOIN cl_tms.fin_backpaiddetail detail ON paid.backpaidlistno=detail.backpaidlistno AND paid.tenantid=detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid 
INNER JOIN pub_branch pb ON waybill.senderbranch = pb.branchcode AND waybill.tenantid= pb.tenantid 
INNER JOIN pub_destination pd ON waybill.receiverdestination = pd.destinationcode AND waybill.tenantid= pd.tenantid; 



/*
wb_backbillscan 添加索引
*/
Alter table `cl_tms`.`wb_backbillscan`   
  add  FULLTEXT index `回单号索引` (`backbillno`);
--  --------------------------------------------------------------------------------------------------------------------



-- 开始   TMS库建PDA扫描表、PDA签收表 ------------------------------
DROP TABLE IF EXISTS `cl_tms`.`pda_signbill`;

CREATE TABLE `cl_tms`.`pda_signbill` (
  `signbillid` BIGINT(11) NOT NULL AUTO_INCREMENT COMMENT 'signBillId#流水号',
  `staffcode` VARCHAR(14) NOT NULL COMMENT 'staffCode#操作员编号',
  `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#网点编号',
  `operatetime` VARCHAR(14) NOT NULL COMMENT 'operateTime#操作时间 格式:YYYYMMDD(24)hhmiss',
  `orderno` VARCHAR(30) NOT NULL COMMENT 'orderNo#单号',
  `signedpeople` VARCHAR(30) NOT NULL COMMENT 'signedPeople#签收人',
  `realcollectamount` DECIMAL(10,2) DEFAULT NULL COMMENT 'realCollectAmount#实收到付款',
  `realgoodspayment` DECIMAL(10,2) DEFAULT NULL COMMENT 'realGoodsPayment#实收代收货款',
  `collectdifference` VARCHAR(200) DEFAULT NULL COMMENT 'collectDifference#到付款差异说明',
  `paymentdifference` VARCHAR(200) DEFAULT NULL COMMENT 'paymentDifference#代收款差异说明',
  `uploadtime` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'uploadTime#上传时间 格式：YYYYMMDD(24)hhmiss',
  `deviceno` VARCHAR(20) NOT NULL COMMENT 'deviceNo#PDA编号',
  `status` TINYINT(1) NOT NULL COMMENT 'status#上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `photograph` TINYINT(4) DEFAULT NULL COMMENT 'photoGraph#是否拍照 1=已拍照，0=未拍照',
  `tenantid` INT(11) DEFAULT NULL COMMENT 'tenantId#公司编号',
  `comments` VARCHAR(100) DEFAULT NULL COMMENT 'comments#备注',
  `troubletypename` VARCHAR(60) DEFAULT NULL COMMENT 'troubleTypeName#问题件类型名称',
  `operatetimeconvert` DATETIME DEFAULT NULL COMMENT 'operateTimeConvert#操作时间（时间格式）',
  PRIMARY KEY (`signbillid`)
);


DROP TABLE IF EXISTS `cl_tms`.`pda_transitbill`;

CREATE TABLE `cl_tms`.`pda_transitbill` (
  `transitbillid` BIGINT(11) NOT NULL AUTO_INCREMENT COMMENT 'transitBillId#流水号',
  `staffcode` VARCHAR(14) NOT NULL COMMENT 'staffCode#操作员编号',
  `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#网点编号',
  `operatetime` VARCHAR(14) NOT NULL COMMENT 'operateTime#操作时间 格式:YYYYMMDD(24)hhmiss',
  `orderno` VARCHAR(30) NOT NULL COMMENT 'orderNo#单号',
  `uploadtime` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'uploadTime#上传时间YYYYMMDD(24)hhmiss',
  `deviceno` VARCHAR(20) NOT NULL COMMENT 'deviceNo#PDA编号',
  `weight` DECIMAL(10,2) DEFAULT NULL COMMENT 'weight#重量',
  `volume` DECIMAL(10,2) DEFAULT NULL COMMENT 'volume#体积',
  `sitecode` VARCHAR(14) DEFAULT NULL COMMENT 'siteCode#网点编号：发车网点，目的网点，上一网点，下一网点',
  `customerid` INT(11) DEFAULT NULL COMMENT 'customerId#1-提货客户，2-客户',
  `truckno` VARCHAR(60) DEFAULT NULL COMMENT 'truckNo#1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型',
  `status` TINYINT(4) NOT NULL COMMENT 'status#上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `scantype` CHAR(2) NOT NULL COMMENT 'scanType#02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单收件，11回单发件，12回单返还',
  `photograph` TINYINT(4) DEFAULT NULL COMMENT 'photoGraph#是否拍照 1=已拍照，0=未拍照',
  `tenantid` INT(11) DEFAULT NULL COMMENT 'tenantId#公司编码',
  `comments` VARCHAR(100) DEFAULT NULL COMMENT 'comments#备注',
  `quantity` INT(11) DEFAULT NULL COMMENT 'quantity#备注',
  `operatetimeconvert` DATETIME DEFAULT NULL COMMENT 'operateTimeConvert#操作时间（时间格式）',
  PRIMARY KEY (`transitbillid`)
);
-- 结束   TMS库建PDA扫描表、PDA签收表 ------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1823,1875
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1875:问题件登记>”问题描述“字段去掉必填;1828:异常监控>问题件查询>修改问题件记录，点击清除，数据清除错误.
*
/
/*
BUG 1875修改sql：
*/
  ALTER TABLE `cl_tms`.`wb_troublepackage`   
MODIFY `remark` VARCHAR(500) NULL  COMMENT '#问题描述';
------------------------------------------------------------------------------------------------------



/*
Bugzilla ID:1843，1861，1864，1871
Reviewer:Terry.zhong
Author:Summer.Wu
Date: 2015/07/22
Change Description:
1, 修复了bug1843 服务管理>公告录入，界面缺少上传图片按钮;
2,修复了bug1861 服务管理>公告录入，接收网点为空，报“服务器错误”;
3,修复了bug1864 服务管理>公告查询/公告维护，发布人信息错误，且公告查询只显示接收网点为发布网点的发布人名称;
4,修复了bug1871 服务管理>公告录入，超过期限的公告信息仍然可以推广显示;
SQL: ---无SQL脚本----------------------
*/

-- 开始   建面单类型表 ------------------------------
CREATE TABLE `cl_paas`.`bo_printsheet` (
  `printsheetid` INT NOT NULL AUTO_INCREMENT COMMENT 'printSheetId#面单类型ID#自增长',
  `printsheetname` VARCHAR(45) NOT NULL COMMENT 'printSheetName#面单类型名称',
  `productcode` VARCHAR(10) NOT NULL COMMENT 'productCode#产品编码',
  `businesstype` TINYINT NOT NULL COMMENT 'businessType#业务场景#关联bo_bizconfig表',
  PRIMARY KEY (`printsheetid`))
COMMENT = '面单类型';



CREATE TABLE `cl_tms`.`bo_printsheet` (
  `printsheetid` INT NOT NULL AUTO_INCREMENT COMMENT 'printSheetId#面单类型ID#自增长',
  `printsheetname` VARCHAR(45) NOT NULL COMMENT 'printSheetName#面单类型名称',
  `productcode` VARCHAR(10) NOT NULL COMMENT 'productCode#产品编码',
  `businesstype` TINYINT NOT NULL COMMENT 'businessType#业务场景#关联bo_bizconfig表',
  PRIMARY KEY (`printsheetid`))
COMMENT = '面单类型';

-- 结束   建面单类型表 ------------------------------



/*
创建日志表 和日志明细表
*/
CREATE TABLE `cl_tms`.`log_bizlog` (
	`logid` INT(11) NOT NULL AUTO_INCREMENT COMMENT 'logId#操作日志ID',
	`tenantid` INT(11) NOT NULL COMMENT 'tenantId#租户ID',
	`bocode` VARCHAR(50) NOT NULL COMMENT 'boCode#业务对象编码',
	`action` VARCHAR(3) NOT NULL COMMENT 'actionCode#动作编码#U-修改，D-删除',
	`keyfield` VARCHAR(100) NOT NULL COMMENT 'keyField#关键字字段名',
	`keyvalue` VARCHAR(100) NOT NULL COMMENT 'keyValue#关键字值#关键字值用于标识某个业务对象的某一行记录',
	`operatorid` INT(11) NOT NULL COMMENT 'operatorId#操作人ID',
	`operator` VARCHAR(60) NOT NULL COMMENT 'operator#操作人#此字段的值内容为：用户名（用户编码）,冗余字段，用于显示',
	`operatetime` DATETIME NOT NULL COMMENT 'operateTime#操作时间',
	PRIMARY KEY (`logid`)
)
COMMENT='业务操作日志'
COLLATE='utf8_general_ci'
ENGINE=InnoDB
AUTO_INCREMENT=176;

CREATE TABLE `cl_tms`.`log_bizlogdetail` (
	`tenantid` INT(11) NOT NULL COMMENT 'tenantId#租户ID',
	`logid` INT(11) NOT NULL COMMENT 'logId#操作日志ID',
	`fieldcode` VARCHAR(30) NOT NULL COMMENT 'fieldCode#字段名#对于明细数据的字段名为：明细数据集.明细字段名，例如：waybillgoods.quantiry',
	`fieldvalue` VARCHAR(200) NOT NULL COMMENT 'fieldValue#当前值',
	`oldvalue` VARCHAR(200) NULL DEFAULT NULL COMMENT 'oldvalue#原值'
)
COMMENT='用户操作日志明细'
COLLATE='utf8_general_ci'
ENGINE=InnoDB;
--  --------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2015
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 员工>报错报错500
*/
Alter table `cl_tms`.`pub_staff`   
  change `stafftypeid` `stafftypeid` int(11) NULL   COMMENT 'staffTypeId#员工类型',
  change `sex` `sex` tinyint(4) NULL   COMMENT 'sex#性别#可选值：1-男； 2-女； 0-未知',
  change `deptid` `deptid` int(11) NULL   COMMENT 'deptId#所属部门',
  change `mobile` `mobile` varchar(11) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'mobile#手机',
  change `positionid` `positionid` int(11) NULL   COMMENT 'positionId#职位';


-- 调整两个字段的长度
ALTER TABLE `cl_tms`.`pub_tenantsetting` 
CHANGE COLUMN `ruleversion` `ruleversion` INT NULL DEFAULT '0' COMMENT '运单规则版本号' ,
CHANGE COLUMN `appversion` `appversion` INT NOT NULL DEFAULT '0' COMMENT 'App版本信息' ;
--  --------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2031
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 用户定义>保存报错500
*/
--------Elvis----------sql START-----------------
ALTER TABLE `cl_tms`.`pub_user`   
  CHANGE `tel` `tel` VARCHAR(45) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'tel#电话号码';
  ---------Elvis----------sql end----------
  
  
  
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2051
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:2051:操作日志>网点信息显示错误（没有显示名称，显示的编码）.
*/
ALTER TABLE `cl_tms`.`log_bizlogdetail` 
ADD COLUMN `converted` TINYINT(1) NULL COMMENT 'converted#值已转换' AFTER `oldvalue`;
---------------------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2122
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2122 设备管理>新增重复的数据后，报错500;     - 无SQL脚本
*/

-- 更新打印模板表的字段ordertype注释---------------------------------------------------------------------------------------------
ALTER TABLE `cl_tms`.`pub_printtemplate` 
CHANGE COLUMN `ordertype` `ordertype` TINYINT(4) NOT NULL DEFAULT '2' COMMENT 'orderType#单据类型#可选值：1-运单； 4-子单' ;

ALTER TABLE `cl_paas`.`pub_printtemplate` 
CHANGE COLUMN `ordertype` `ordertype` TINYINT(4) NOT NULL DEFAULT '2' COMMENT 'orderType#单据类型#可选值：1-运单； 4-子单' ;
--  --------------------------------------------------------------------------------------------------------------------



-- 创建枚举参数集合表
CREATE TABLE `cl_tms`.`pub_enumvalues` (
  `enumid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'enumId#枚举ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `enumcode` varchar(100) NOT NULL COMMENT 'enumCode#参数',
  `enumvalue` varchar(200) NOT NULL COMMENT 'enumValue#参数值',
  PRIMARY KEY (`enumid`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8 COMMENT='枚举参数集合表';

			
			

			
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
UPDATE `cl_tms`.wb_waybill SET createbranch = branchcode WHERE createbranch is null;
-- -------------------------------------------------------------------------------


-- 更正运单表branchcode字段的注释
ALTER TABLE `cl_tms`.`wb_waybill` 
CHANGE COLUMN `branchcode` `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#当前所在网点编号' ;
-- -------------------------------------------------------------------------------





-- V 1.3.2.0----------------------------------------------------------------------------------

-- TMS库-----------------------------------------
-- 更新视图view_stowagesubdetaillist-----------------------------------------------------------------------------
CREATE 
     OR REPLACE 
    ALGORITHM = UNDEFINED 
    DEFINER = `root`@`%` 
    SQL SECURITY DEFINER
view `cl_tms`.`view_stowagesubdetaillist` AS 
 select 
        `sw`.`tenantid` AS `tenantid`,
        `sw`.`prestowageno` AS `prestowageno`,
        `std`.`billdetailid` AS `billdetailid`,
        `sw`.`stowageno` AS `stowageno`,
        `sws`.`waybillno` AS `waybillno`,
        (case `sw`.`stowagetype`
            when 1 then '预配载确认'
            when 2 then '事后配载'
        end) AS `stowagetype`,
        (case `sw`.`jobtype`
            when 1 then '干线'
            when 2 then '短驳'
        end) AS `jobtype`,
        `sw`.`etd` AS `etd`,
        `sw`.`eta` AS `eta`,
        `sw`.`depaturebranch` AS `depaturebranch`,
        `sw`.`viabranch` AS `viabranch`,
        `sw`.`targetbranch` AS `targetbranch`,
        `sw`.`vehiclesupplier` AS `vehiclesupplier`,
        `sw`.`contactor` AS `contactor`,
        `sw`.`tel` AS `tel`,
        `sw`.`vehicleno` AS `vehicleno`,
        `sw`.`driver` AS `driver`,
        `sw`.`branchcode` AS `createbranch`,
        `sw`.`remark` AS `remark`,
        `sw`.`creator` AS `creator`,
        `sw`.`createtime` AS `createtime`,
        `wbwg`.`goodsname` AS `goodsname`,
        `sws`.`quantity` AS `quantity`,
        `sws`.`volume` AS `volume`,
        `sws`.`weight` AS `weight`,
        `wb`.`transporttypeid` AS `transporttypeid`,
        `wb`.`shippingmethodid` AS `shippingmethodid`,
        `pubp`.`pickupmethodname` AS `pickupmethodid`,
        `wb`.`receivercustomer` AS `receivercustomer`,
        `wb`.`senderbranch` AS `senderbranch`,
        `wb`.`receiverdestination` AS `receiverdestination`,
        `wb`.`receiverbranch` AS `receiverbranch`,
        `std`.`quantity` AS `arrivalcount`,
        `std`.`volume` AS `arrivalvolume`,
        `std`.`weight` AS `arrivalweight`,
        `std`.`deliveryno` AS `deliveryno`,
        (select 
                sum(`swf`.`amount`)
            from
                `sw_stowagefee` `swf`
            where
                ((`swf`.`tenantid` = `sw`.`tenantid`)
                    and (`swf`.`stowageno` = `sw`.`stowageno`))) AS `totalfee`
    from
        (((((`sw_stowage` `sw`
        left join `sw_stowagesubdetail` `sws` ON (((`sws`.`tenantid` = `sw`.`tenantid`)
            and (`sws`.`stowageno` = `sw`.`stowageno`))))
        left join `wb_waybillgoods` `wbwg` ON (((`wbwg`.`tenantid` = `sw`.`tenantid`)
            and (`wbwg`.`billdetailid` = `sws`.`billdetailid`))))
        left join `wb_waybill` `wb` ON (((`sws`.`waybillno` = `wb`.`waybillno`)
            and (`sw`.`tenantid` = `wb`.`tenantid`))))
        left join `pub_pickupmethod` `pubp` ON (((`pubp`.`tenantid` = `sw`.`tenantid`)
            and (`pubp`.`pickupmethodid` = `wb`.`pickupmethodid`))))
        left join `st_deliverydetail` `std` ON (((`std`.`tenantid` = `sw`.`tenantid`)
            and (`std`.`waybillno` = `wb`.`waybillno`)
            and (`std`.`billdetailid` = `wbwg`.`billdetailid`))));
-- ------------------------------------------------------------------------------------------------------------------



-- 代收货款登记表中增加路由字段-----------------------------------------------------------------------------
ALTER TABLE `cl_tms`.`fin_goodspaymentcollect`
	ADD COLUMN `route` VARCHAR(500) NULL COMMENT 'route#路由#记录动态路由' AFTER `updateuser`;
-- ------------------------------------------------------------------------------------------------------------------

	
	
-- 开始创建PAAS库表、视图---------------------------------------------------------------------------------------  
-- ----------------------------
-- Table structure for auth_delegation
-- ----------------------------
CREATE TABLE `cl_paas`.`auth_delegation` (
  `delegationid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'delegationId#流水号',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `fromuserid` int(11) NOT NULL COMMENT 'fromUserId#来自用户id',
  `touserid` int(11) NOT NULL COMMENT 'touserid#指定用户id',
  `starttime` datetime NOT NULL COMMENT 'startTime#开始时间',
  `endtime` datetime DEFAULT NULL COMMENT 'endTime#结束时间',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态(1=可用，0=禁用)',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间',
  PRIMARY KEY (`delegationid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='权限指派';

-- ----------------------------
-- Table structure for auth_permission
-- ----------------------------
CREATE TABLE `cl_paas`.`auth_permission` (
  `permissionid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'permissionId#权限id',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ownertype` tinyint(4) NOT NULL COMMENT 'ownerType#所属对象:1=user、2=role、3=网点编号',
  `owner` varchar(30) NOT NULL COMMENT 'owner#用户ID或角色ID或网点编号',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `actioncode` varchar(50) NOT NULL COMMENT 'actionCode#业务动作编码',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'state#状态 1=可用，0=禁用',
  PRIMARY KEY (`permissionid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='权限';

-- ----------------------------
-- Table structure for auth_role
-- ----------------------------
CREATE TABLE `cl_paas`.`auth_role` (
  `roleid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色id',
  `tenantid` int(11) NOT NULL COMMENT '租户id',
  `branchcode` varchar(30) NOT NULL COMMENT '网点编号',
  `rolename` varchar(50) NOT NULL COMMENT '角色名称',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `createtime` datetime NOT NULL COMMENT '创建时间',
  `state` tinyint(4) NOT NULL DEFAULT '1' COMMENT '状态 1=可用，0=禁用',
  `creator` int(11) NOT NULL COMMENT '创建人',
  `delflag` tinyint(4) NOT NULL DEFAULT '0' COMMENT '删除状态0=未删除，1=已删除',
  PRIMARY KEY (`roleid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='角色';

-- ----------------------------
-- Table structure for auth_userrole
-- ----------------------------
CREATE TABLE `cl_paas`.`auth_userrole` (
  `roleid` int(11) NOT NULL COMMENT 'roleId#角色id',
  `userid` int(11) NOT NULL COMMENT 'userId#用户id',
  PRIMARY KEY (`roleid`,`userid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='用户角色关联';

-- ----------------------------
-- Table structure for bo_bizaction
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizaction` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `actioncode` varchar(45) NOT NULL COMMENT 'actionCode#动作编码',
  `actionname` varchar(45) NOT NULL COMMENT 'actionName#动作名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`tenantid`,`bocode`,`actioncode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象动作，用来标识一个业务对象有哪些业务动作，如：增删改查';

-- ----------------------------
-- Table structure for bo_bizconfig
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizconfig` (
  `configid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'configId#业务场景配置ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `businesstype` int(11) NOT NULL COMMENT 'businessType#业务场景#可选值：1 运单打印；2 运单导入；3 运单画面导航；4 子单打印',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `required` tinyint(1) DEFAULT '0' COMMENT 'required#必填#可选值：1 是； 0 否',
  `tabindex` int(11) DEFAULT '0' COMMENT 'tabIndex#显示(操作)顺序',
  `lookupsource` varchar(50) DEFAULT NULL COMMENT 'lookupSource#来源业务对象#字段查找来源，此字段应填入bo_bizobjectmeta的bocode值',
  PRIMARY KEY (`configid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='业务场景配置表';

-- ----------------------------
-- Table structure for bo_bizconfignavigate
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizconfignavigate` (
  `navigateid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'navigateId#导航项ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `ownertype` tinyint(4) NOT NULL COMMENT 'ownerType#所属对象:1=user、2=网点编号',
  `owner` varchar(30) NOT NULL COMMENT 'owner#用户ID或网点编号',
  `configid` int(11) NOT NULL COMMENT 'configId#业务场景配置ID（外键）',
  `trackable` tinyint(4) DEFAULT NULL COMMENT 'trackable#可跟踪#即前一张单的该字段信息自动复制到下一张单',
  `navigational` tinyint(4) DEFAULT NULL COMMENT 'navigational#可导航',
  PRIMARY KEY (`navigateid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='运单项目属性配置表';

-- ----------------------------
-- Table structure for bo_bizexporttemplate
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizexporttemplate` (
  `exportid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'exportId#导出列ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `ownertype` tinyint(4) NOT NULL COMMENT 'ownerType#所属对象:1=user、2=网点编号',
  `owner` varchar(30) NOT NULL COMMENT 'owner#用户ID或网点编号',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `templatename` varchar(100) NOT NULL COMMENT 'templateName#模板名称',
  `tabindex` int(11) DEFAULT '0' COMMENT 'tabIndex#字段排序',
  PRIMARY KEY (`exportid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='导出模板表';

-- ----------------------------
-- Table structure for bo_bizfieldmeta
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizfieldmeta` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `productcode` varchar(30) DEFAULT NULL COMMENT '产品代码',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `fieldname` varchar(30) DEFAULT NULL COMMENT 'fieldName#字段名称',
  `displayname` varchar(30) DEFAULT NULL COMMENT 'displayName#显示名称#即别名',
  `fieldtype` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'fieldType#字段类别#可选值：0-业务字段,1-查询条件字段',
  `datatype` varchar(2) NOT NULL COMMENT 'dataType#数据类型#可选值: S-String, N-Number,B-Boolean,D-Date',
  `dbcolumn` varchar(30) DEFAULT NULL COMMENT 'dbColumn#对应的数据字段',
  `length` smallint(6) DEFAULT NULL COMMENT 'length#数据存储长度',
  `scale` tinyint(4) DEFAULT '0' COMMENT 'scale#小数位数',
  `displayorder` smallint(6) DEFAULT '0' COMMENT 'displayOrder#显示顺序',
  `displaywidth` smallint(6) DEFAULT '0' COMMENT 'displayWidth#显示宽度',
  `displaytip` varchar(100) DEFAULT NULL COMMENT 'displayTip#提示信息',
  `uniqued` tinyint(1) DEFAULT '0' COMMENT 'unique#是否唯一#可选值：0-可重复 1-不可重复',
  `required` tinyint(1) DEFAULT '0' COMMENT 'required#必填',
  `readonly` tinyint(1) DEFAULT '0' COMMENT 'readOnly#只读',
  `disabled` tinyint(1) DEFAULT '0' COMMENT 'disabled#可编辑',
  `visible` tinyint(1) DEFAULT '1' COMMENT 'visible#可见性',
  `displayformat` varchar(50) DEFAULT NULL COMMENT 'displayFormat#显示格式#格式参考excel',
  `editmask` varchar(50) DEFAULT NULL COMMENT 'editMask#录入掩码#',
  `defaultexpr` varchar(100) DEFAULT NULL COMMENT 'defaultExpr#缺省值表达式#必须为javascript表达式',
  `defaultvalue` varchar(100) DEFAULT NULL COMMENT 'defaultValue#缺省值',
  `valuestyle` tinyint(1) DEFAULT '0' COMMENT 'valueStyle#字段值类型#可选值：0-正常，1-From...to类型值，2-多值',
  `valuecountlimit` tinyint(1) DEFAULT NULL COMMENT 'valueCountLimit#多值限制#当valuestyle为2-多值时有效',
  `parentfieldcode` varchar(30) DEFAULT NULL COMMENT 'parentFieldCode#父级字段ID',
  `nulltext` varchar(50) DEFAULT NULL COMMENT 'nullText#空值时的显示值',
  `editcontrol` varchar(300) DEFAULT NULL COMMENT 'editControl#缺省的编辑控件',
  `formula` varchar(200) DEFAULT NULL COMMENT 'formula#公式字段#如果此字段有值，则表示为公式字段，dbcolumn将无需配置，公式语法参考javascript',
  `urlexpr` varchar(200) DEFAULT NULL COMMENT 'urlExpr#点击字段值的跳转URL的表达式',
  `urltarget` varchar(200) DEFAULT NULL COMMENT 'urlTarget#URL跳转目标#点击字段值的跳转URL的目标，可选值：_self,_blank',
  `lookupsource` varchar(50) DEFAULT NULL COMMENT 'lookupSource#来源业务对象#字段查找来源，此字段应填入bo_bizobjectmeta的bocode值',
  `realsource` varchar(50) DEFAULT NULL COMMENT 'realSource#真实来源业务对象#如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource',
  `lookupparam` varchar(500) DEFAULT NULL COMMENT 'lookupParam#查找字段附加参数#格式为json格式：{属性名: 属性值}',
  `datarange` varchar(100) DEFAULT NULL COMMENT 'dataRange#数据范围#，值为json字符串，如：{min: xxx, max:yyy}',
  `customvalidator` varchar(100) DEFAULT NULL COMMENT 'customValidator#自定义的字段validator',
  `regularexpr` varchar(100) DEFAULT NULL COMMENT 'regularExpr#正则表达式校验规则',
  `regularmessage` varchar(100) DEFAULT NULL COMMENT 'regularMessage#校验错误信息#正则表达式校验不通过时的提示信息',
  `i18nsupport` tinyint(1) DEFAULT '0' COMMENT 'i18nSupport#国际化#是否支持国际化,1-支持，0-不支持，只有数据类型为字符型的字段才需设置此属性',
  `predefined` tinyint(1) DEFAULT '0' COMMENT 'predefined#预设字段#0-非预设，1-预设字段；\n预设字段不能删除，在代码里用来作判断的字段都必须为预设，以保证代码能正确运行',
  `detailbocode` varchar(50) DEFAULT NULL COMMENT 'detailBoCode#业务对象明细集',
  `sysdefined` tinyint(1) DEFAULT '0' COMMENT 'sysDefined#是否系统字段#系统字段对用户不可见, 1 - 系统字段, 0 - 非系统字段',
  `mergesame` tinyint(1) DEFAULT '0' COMMENT 'mergeSame#合并相同项#0-不合并，1-合并',
  `mergesameby` varchar(100) DEFAULT NULL COMMENT 'mergeSameBy#合并相同项分组字段#只有mergeSame=1时有效，多个字段之间用逗号分隔',
  `aggraded` tinyint(1) DEFAULT '0' COMMENT 'aggraded#是否汇总#0-不汇总，1-汇总',
  `aggradedby` varchar(100) DEFAULT NULL COMMENT 'aggradedBy#汇总的分组字段#aggratedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔',
  `tabindex` int(11) DEFAULT NULL COMMENT 'tabIndex#控件的tabindex',
  `queryoperator` varchar(30) DEFAULT NULL COMMENT 'queryOperator#查询操作符#用于查询条件时，可选值：=, like,likefirst(匹配开头), likelast(匹配结尾), >, >=, <, <=,likecode(匹配网点表的innercode)',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`tenantid`,`bocode`,`fieldcode`,`fieldtype`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象字段信息';

-- ----------------------------
-- Table structure for bo_bizmodule
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizmodule` (
  `moduleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'moduleId#模块ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `productcode` varchar(30) NOT NULL COMMENT 'productCode#产品代码',
  `modulecode` varchar(50) NOT NULL COMMENT 'moduleCode#模块编码',
  `modulename` varchar(100) DEFAULT NULL COMMENT 'moduleName#业务模块名称',
  `parentmoduleid` int(11) DEFAULT NULL COMMENT 'parentModuleId#父级业务模块',
  `remark` varchar(45) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`moduleid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='业务模块分类';

-- ----------------------------
-- Table structure for bo_bizobjectmeta
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_bizobjectmeta` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `productcode` varchar(30) DEFAULT NULL COMMENT '产品代码',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `boname` varchar(100) NOT NULL COMMENT 'boName#业务对象名称',
  `moduleid` int(11) DEFAULT NULL COMMENT 'moduleId#业务模块ID',
  `keyfield` varchar(30) NOT NULL COMMENT 'keyField#主键字段的属性名称',
  `codefield` varchar(30) DEFAULT NULL COMMENT 'codeField#编码字段的属性名称#一般基础资料需要配置',
  `namefield` varchar(30) DEFAULT NULL COMMENT 'nameField#名称字段的属性名称#业务对象的显示，一般基础资料需要配置',
  `parentfield` varchar(30) DEFAULT NULL COMMENT 'parentField#父级字段名#用于树形结构的数据',
  `templates` varchar(100) DEFAULT NULL COMMENT 'templates#模板表#字段可手工增加，也可先建立模板，从模板里导入',
  `datasource` varchar(30) DEFAULT 'tbms' COMMENT 'datasource#数据来源#数据来源是指连接数据库的jdbc datasource的ID名，一般为产品名',
  `dbschema` varchar(50) DEFAULT NULL COMMENT 'dbSchema#数据表所对应的schema',
  `dbtable` varchar(50) NOT NULL COMMENT 'dbTable#对应的数据库表',
  `dbidentifycolumn` varchar(30) DEFAULT NULL COMMENT 'dbIdentifyColumn#枚举表的表示字段',
  `contextrule` varchar(2000) DEFAULT NULL COMMENT 'contextRule#字段上下文规则#格式参考相应文档',
  `querycontextrule` varchar(2000) DEFAULT NULL COMMENT 'queryContextRule#查询条件字段上下文规则#格式与contextrule字段相同',
  `autoincfield` varchar(30) DEFAULT NULL COMMENT 'autoIncField#自增长字段名称',
  `dbpk` varchar(100) DEFAULT NULL COMMENT 'dbPk#数据库PK字段名称#多个字段用逗号分隔',
  `recordclass` varchar(100) DEFAULT NULL COMMENT 'recordClass#实体类名#实体类名为java的全限定名',
  `fixedindexfields` varchar(100) DEFAULT NULL COMMENT 'fixedIndexFields#固定排序字段#多个排序字段之间用逗号分隔',
  `indexfields` varchar(100) DEFAULT NULL COMMENT 'indexFields#排序字段#多个字段名用逗号分隔',
  `filter` varchar(100) DEFAULT NULL COMMENT 'filter#筛选条件#筛选条件为一个javascript表达式',
  `readonly` tinyint(1) DEFAULT '0' COMMENT 'readOnly#是否只读#1-只读，0-可编辑',
  `remark` varchar(100) DEFAULT NULL COMMENT 'remark#说明',
  `versionfield` varchar(30) DEFAULT NULL COMMENT 'versionField#版本字段的属性名称',
  PRIMARY KEY (`tenantid`,`bocode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='数据表信息';

-- ----------------------------
-- Table structure for bo_cacheconfig
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_cacheconfig` (
  `tenantid` int(11) NOT NULL DEFAULT '0' COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `location` varchar(45) NOT NULL COMMENT 'location#Cache的位置#可选值：S-Server端，B-Browser端，M-Android端',
  `updatealone` tinyint(4) DEFAULT '0' COMMENT 'updateAlone#单独查询#第一次更新时，业务对象的数据是否要单独查询，否则所有数据会打包一起查询。对于数据量比较大的，可设置为1，',
  `includefields` varchar(2000) DEFAULT NULL COMMENT 'includeFields#需缓存的字段#如果为空，则缓存所有字段',
  `excludefields` varchar(2000) DEFAULT NULL COMMENT 'excludeFields#无需缓存的字段#如果为空，则缓存所有includeFields所标识的字段',
  PRIMARY KEY (`bocode`,`location`,`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象的数据缓存配置，用于配置哪些业务对象需要缓存';

-- ----------------------------
-- Table structure for bo_changeversion
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_changeversion` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `version` int(11) DEFAULT NULL COMMENT 'version#变更版本号',
  PRIMARY KEY (`tenantid`,`bocode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='业务对象变更版本';

-- ----------------------------
-- Table structure for bo_printsheet
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_printsheet` (
  `printsheetid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'printSheetId#面单类型ID#自增长',
  `printsheetname` varchar(45) NOT NULL COMMENT 'printSheetName#面单类型名称',
  `productcode` varchar(10) NOT NULL COMMENT 'productCode#产品编码',
  `businesstype` tinyint(4) NOT NULL COMMENT 'businessType#业务场景#关联bo_bizconfig表',
  PRIMARY KEY (`printsheetid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='面单类型';

-- ----------------------------
-- Table structure for bo_sequence
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_sequence` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `bocode` varchar(60) NOT NULL COMMENT 'boCode#业务对象',
  `fieldcode` varchar(60) NOT NULL COMMENT 'fieldCode#字段名',
  `prefixstr` varchar(30) DEFAULT NULL COMMENT 'prefixStr#单号规则前缀',
  `maxsequence` int(11) NOT NULL COMMENT 'maxSequence#最新的流水号'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='单号规则流水号(公司)';

-- ----------------------------
-- Table structure for bo_sequencerule
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_sequencerule` (
  `ruleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ruleId#规则定义ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) DEFAULT NULL COMMENT 'boCode#业务编号',
  `fieldcode` varchar(30) DEFAULT NULL COMMENT 'fieldCode#字段名称',
  `ruleversion` varchar(30) DEFAULT NULL COMMENT 'ruleVersion#规则版本号#一个字段的单号规则可以有多个版本，每个版本需有相应的有效期',
  `startdate` datetime DEFAULT NULL COMMENT 'startDate#有效期开始日期',
  `enddate` datetime DEFAULT NULL COMMENT 'endDate#有效期结束日期',
  `purpose` tinyint(4) DEFAULT NULL COMMENT 'purpose#使用目的#表示是用于产生单号，还是为了校验的目的，可选值：0-用于产生单号，1-用于校验',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#规则描述',
  PRIMARY KEY (`ruleid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for bo_sequenceruleitem
-- ----------------------------
CREATE TABLE `cl_paas`.`bo_sequenceruleitem` (
  `ruleitemid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ruleItemId#单号规则项id#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户id',
  `ruleid` int(11) NOT NULL COMMENT 'ruleId#单号规则id',
  `itemorder` tinyint(4) NOT NULL COMMENT 'itemOrder#规则项排序号',
  `ruleitem` varchar(30) NOT NULL COMMENT 'ruleItem#规则分类#可选值： T-常量；P-连接符；F-字段；S-流水号；C-校验码',
  `itemarg` varchar(100) NOT NULL COMMENT 'itemArg#规则项参数#如果字段类型，值分为三段，用，隔开；普通字段第一个参数表示字段名，第二个表示字段类型：0普通字段，1日期字段，第三个表示需要截取的长度，日期类型为日期格式',
  PRIMARY KEY (`ruleitemid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='单号规则明细项表(公司）';

-- ----------------------------
-- Table structure for log_bizlog
-- ----------------------------
CREATE TABLE `cl_paas`.`log_bizlog` (
  `logid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'logId#操作日志ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `action` varchar(3) NOT NULL COMMENT 'actionCode#动作编码#U-修改，D-删除',
  `keyfield` varchar(100) NOT NULL COMMENT 'keyField#关键字字段名',
  `keyvalue` varchar(100) NOT NULL COMMENT 'keyValue#关键字值#关键字值用于标识某个业务对象的某一行记录',
  `operatorid` int(11) NOT NULL COMMENT 'operatorId#操作人ID',
  `operator` varchar(60) NOT NULL COMMENT 'operator#操作人#此字段的值内容为：用户名（用户编码）,冗余字段，用于显示',
  `operatetime` datetime NOT NULL COMMENT 'operateTime#操作时间',
  PRIMARY KEY (`logid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='业务操作日志';

-- ----------------------------
-- Table structure for log_bizlogdetail
-- ----------------------------
CREATE TABLE `cl_paas`.`log_bizlogdetail` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `logid` int(11) NOT NULL COMMENT 'logId#操作日志ID',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段名#对于明细数据的字段名为：明细数据集.明细字段名，例如：waybillgoods.quantiry',
  `fieldvalue` varchar(200) NOT NULL COMMENT 'fieldValue#当前值',
  `oldvalue` varchar(200) DEFAULT NULL COMMENT 'oldvalue#原值',
  `converted` tinyint(1) DEFAULT NULL COMMENT 'converted#值已转换'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='用户操作日志明细';

-- ----------------------------
-- Table structure for log_loginlog
-- ----------------------------
CREATE TABLE `cl_paas`.`log_loginlog` (
  `logid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'logId#日志ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `userid` int(11) NOT NULL COMMENT 'userId#用户ID',
  `username` varchar(32) NOT NULL COMMENT 'userName#用户名称',
  `usercode` varchar(32) NOT NULL COMMENT 'userCode#用户编码',
  `logintime` datetime NOT NULL COMMENT 'logintTime#登录时间',
  `logouttime` datetime DEFAULT NULL COMMENT 'logoutTime#退出时间',
  `productcode` varchar(32) NOT NULL COMMENT 'productCode#产品编码',
  `token` varchar(64) NOT NULL COMMENT 'token#会话令牌',
  `clientip` varchar(32) NOT NULL COMMENT 'clientIp#客户端IP地址',
  PRIMARY KEY (`logid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='用户登录日志';

-- ----------------------------
-- Table structure for opr_tenantmodule
-- ----------------------------
CREATE TABLE `cl_paas`.`opr_tenantmodule` (
  `moduleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'moduleId#模块ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编号',
  `actioncode` varchar(50) NOT NULL COMMENT 'actionCode#业务动作编号',
  `userid` int(11) DEFAULT NULL COMMENT 'userId#操作用户Id',
  PRIMARY KEY (`moduleid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='供应商所购买的功能';

-- ----------------------------
-- Table structure for pub_branch
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_branch` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID#自增长',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#网点编号#禁止重复',
  `parentbranch` varchar(30) DEFAULT NULL COMMENT 'parentBranch#上级网点',
  `branchname` varchar(60) NOT NULL COMMENT 'branchName#网点名称',
  `innercode` varchar(20) NOT NULL COMMENT 'innerCode#内部网点编码#同行网点时为空，且仅供开发使用。按级别严格编码，每级两位长度，上级编码为当前的前缀。先纯数字、再数字字母、再纯字母。例：中国：01； 华南（大区）：0101；  广东：010101；  珠三角（片区）： 01010101；深圳：01010102...',
  `branchtype` tinyint(4) NOT NULL COMMENT 'branchType#网点类型#可选值：1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行',
  `issettlementcenter` tinyint(4) NOT NULL COMMENT 'isSettlementCenter#是否财务中心#可选值： 1-是  0-否#仅中心可备选',
  `settlementcenter` varchar(30) DEFAULT NULL COMMENT 'settlementCenter#所属财务中心# 不是财务中心的中心、或一级网点， 他们所属的财务中心',
  `largearea` varchar(30) DEFAULT NULL COMMENT 'largeArea#大区#对应区域等级： 15- 大区',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省#对应区域等级： 20- 省\\直辖市\\自治区\\州（国外）',
  `area` varchar(30) DEFAULT NULL COMMENT 'area#片区#对应区域等级： 25- 片区',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#地级市#对应区域等级：30-  地级市\\自治州',
  `district` varchar(30) DEFAULT NULL COMMENT 'district#区县# 对应区域等级： 40- 区\\县',
  `managemode` tinyint(4) NOT NULL COMMENT 'manageMode#管理方式#可选值：1- 直营； 2- 加盟',
  `currencyid` int(11) NULL COMMENT 'currencyId#币种id#源自中心币种表',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#负责人',
  `chieftel` varchar(60) DEFAULT NULL COMMENT 'chiefTel#负责人电话#多个号码间用半角逗号隔开，禁存其它符号',
  `servicetel` varchar(60) DEFAULT NULL COMMENT 'serviceTel#客服电话#多个号码间用半角逗号隔开，禁存其它符号',
  `transferpwd` varchar(100) DEFAULT NULL COMMENT 'transferPwd#转账密码',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL COMMENT 'isEnabled#是否启用#可选值:1-已启用； 0-未启用',
  PRIMARY KEY (`tenantid`,`branchcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='网点维护（中心）';

-- ----------------------------
-- Table structure for pub_bulletin
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_bulletin` (
  `bulletinid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'bulletinId#公告ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `publishbranchcode` varchar(30) NOT NULL COMMENT 'publishBranchCode#发布网点',
  `receivebranchcode` varchar(10000) NOT NULL COMMENT 'receiveBranchCode#适用网点#多个网点编号间用逗号隔开',
  `bulletinname` varchar(200) NOT NULL COMMENT 'bulletinName#公告名称',
  `bulletincontent` text COMMENT 'bulletinContent#公告内容',
  `attachname` varchar(100) DEFAULT NULL COMMENT 'attachName#文件名',
  `attachurl` varchar(200) DEFAULT NULL COMMENT 'attachUrl#附件URL',
  `creator` int(11) NOT NULL COMMENT 'creator#创建人#存用户id',
  `createtime` datetime NOT NULL COMMENT 'createTime#创建时间#格式：yyyy-mm',
  `state` tinyint(4) NOT NULL COMMENT 'state#公告状态#可选值：0-待阅读；1-阅读中',
  PRIMARY KEY (`bulletinid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='公告';

-- ----------------------------
-- Table structure for pub_bulletinreadrecord
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_bulletinreadrecord` (
  `recordid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'recordId#公告阅读记录ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bulletinid` int(11) NOT NULL COMMENT 'bulletinId#公告ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#阅读网点',
  `userid` int(11) NOT NULL COMMENT 'userId#用户ID',
  `readtime` datetime NOT NULL COMMENT 'readTime#阅读时间#格式：yyyy-mm-dd hh24:mi:ss',
  PRIMARY KEY (`recordid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='公告阅读记录表';

-- ----------------------------
-- Table structure for pub_companyarea
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_companyarea` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `areacode` varchar(30) NOT NULL COMMENT 'areaCode#区域',
  `areaname` varchar(60) NOT NULL COMMENT 'areaName#区域名称#同一父级区域下的区域名称禁止重复',
  `arealevel` varchar(2) NOT NULL COMMENT 'areaLevel#区域等级#可选值：10- 国家； 15- 大区； 20- 省\\直辖市\\自治区\\州（国外）； 25- 片区； 30-  地级市\\自治州；  40- 区\\县； 50- 乡\\镇\\街道',
  `parentarea` varchar(30) DEFAULT NULL COMMENT 'parentArea#上级区域',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`tenantid`,`areacode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='公司区域：即“地址表”（公司）， 存储公司的各区域划分信息';

-- ----------------------------
-- Table structure for pub_currency
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_currency` (
  `currencyid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'currencyId#币种ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `currencycode` varchar(3) NOT NULL COMMENT 'currencyCode#币种编码',
  `currencyname` varchar(60) NOT NULL COMMENT 'currencyName#币种名称',
  `rate` float NOT NULL COMMENT 'rate#汇率',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`currencyid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='币种（公司）';

-- ----------------------------
-- Table structure for pub_customer
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_customer` (
  `customerid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'customerId#客户ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `customercode` varchar(14) DEFAULT NULL COMMENT 'customerCode#客户编号',
  `customername` varchar(60) NOT NULL COMMENT 'customerName#客户名称',
  `customershortname` varchar(60) DEFAULT NULL COMMENT 'customerShortName#客户简称',
  `customertypeid` int(11) DEFAULT NULL COMMENT 'customerTypeId#客户类型',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#电话#多个号码间用半角逗号隔开，禁存其它符号',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#负责人',
  `contactor` varchar(30) DEFAULT NULL COMMENT 'contactor#联系人',
  `contacttel` varchar(60) DEFAULT NULL COMMENT 'contactTel#联系电话#多个号码间用半角逗号隔开，禁存其它符号',
  `salesman` int(11) DEFAULT NULL COMMENT 'salesman#业务员#员工ID',
  `settlementtypeid` int(11) DEFAULT NULL COMMENT 'settlementTypeId#结算类型',
  `bankaccount` varchar(30) DEFAULT NULL COMMENT 'bankAccount#银行帐号',
  `settlementperiod` varchar(2) DEFAULT NULL COMMENT 'settlementPeriod#结算周期#5、7、10、15、30，代表天数',
  `settlementfrom` varchar(2) DEFAULT NULL COMMENT 'settlementFrom#出账单日#表示从结算周期后的第几天开始生成账单',
  `receiptprovince` varchar(30) DEFAULT NULL COMMENT 'receiptProvince#接货地址所属省#对应区域等级： 20- 省\\直辖市\\自治区\\州（国外）',
  `receiptcity` varchar(30) DEFAULT NULL COMMENT 'receiptCity#接货地址所属市#对应区域等级：30-  地级市\\自治州',
  `receiptdistrict` varchar(30) DEFAULT NULL COMMENT 'receiptDistrict#接货地址所属区县#对应区域等级： 40- 区\\县',
  `receiptplace` varchar(200) DEFAULT NULL COMMENT 'receiptPlace#接货地址',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址',
  `maxarreasamount` float DEFAULT NULL COMMENT 'maxArreasAmount#最大欠款额度',
  `arreasamount` float DEFAULT NULL COMMENT 'arreasAmount#已欠款',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`customerid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='客户（网点）';

-- ----------------------------
-- Table structure for pub_customertype
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_customertype` (
  `customertypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'customerTypeId#客户类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#财务中心',
  `customertypecode` varchar(14) NOT NULL COMMENT 'customerTypeCode#客户类型编号',
  `customertypename` varchar(60) NOT NULL COMMENT 'customerTypeName#客户类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`customertypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='客户类型（中心）';

-- ----------------------------
-- Table structure for pub_department
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_department` (
  `deptid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'deptId#部门ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `deptcode` varchar(14) NOT NULL COMMENT 'deptCode#部门编号',
  `deptname` varchar(60) NOT NULL COMMENT 'deptName#部门名称',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `parentid` int(11) DEFAULT NULL COMMENT 'parentId#上级部门',
  `tel` varchar(60) DEFAULT NULL COMMENT 'tel#电话#多个号码间用半角逗号隔开，禁存其它符号',
  `chief` varchar(30) DEFAULT NULL COMMENT 'chief#部门负责人',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`deptid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='部门（网点）';

-- ----------------------------
-- Table structure for pub_destination
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_destination` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `destinationcode` varchar(30) NOT NULL COMMENT 'destinationCode#目的地编号',
  `destinationname` varchar(60) NOT NULL COMMENT 'destinationName#目的地名称',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#市',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`tenantid`,`destinationcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='目的地资料表（租户），维护时挂在网点下';

-- ----------------------------
-- Table structure for pub_enumvalues
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_enumvalues` (
  `enumid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'enumId#枚举ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `enumcode` varchar(100) NOT NULL COMMENT 'enumCode#参数',
  `enumvalue` varchar(200) NOT NULL COMMENT 'enumValue#参数值',
  PRIMARY KEY (`enumid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='枚举参数集合表';

-- ----------------------------
-- Table structure for pub_paymethod
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_paymethod` (
  `paymethodid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'payMethodId#支付方式ID#自增长',
  `paymethodcode` varchar(14) NOT NULL COMMENT 'payMethodCode#支付方式编号',
  `paymethodname` varchar(60) NOT NULL COMMENT 'payMethodName#支付方式名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`paymethodid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='支付方式（公司）';

-- ----------------------------
-- Table structure for pub_position
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_position` (
  `positionid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'positionId#职位ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `positioncode` varchar(14) NOT NULL COMMENT 'positionCode#职位编号',
  `positionname` varchar(60) NOT NULL COMMENT 'positionName#职位名称',
  `positionlevel` varchar(2) NOT NULL COMMENT 'positionLevel#职级#可选值：positionLevel#职级#可选值：0- 一级，1- 二级，2- 三级．．．9- 十级（一级最大）',
  `deptid` int(11) NOT NULL COMMENT 'deptId#部门',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `state` tinyint(4) DEFAULT NULL COMMENT 'state#状态#可选值：1-有效； 0-无效。  默认为1',
  PRIMARY KEY (`positionid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='职位（网点）';

-- ----------------------------
-- Table structure for pub_printtemplate
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_printtemplate` (
  `templateid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'templateId#模板ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `templatename` varchar(100) NOT NULL COMMENT 'templateName#模板名称',
  `backimagename` varchar(100) DEFAULT NULL COMMENT 'backImageName#背景图片名称',
  `backimagenameurl` varchar(150) DEFAULT NULL COMMENT 'backImageNameUrl#背景图片名称Url地址',
  `ordertype` tinyint(4) NOT NULL DEFAULT '2' COMMENT 'orderType#单据类型#可选值：1-运单； 2-子单',
  `isdefault` tinyint(4) NOT NULL COMMENT 'isDefault#是否默认#可选值：1-是；0-否。 中心只能有一个默认',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `creator` int(11) DEFAULT NULL COMMENT 'creator#创建人',
  `createtime` datetime DEFAULT NULL COMMENT 'createTime#创建时间',
  `interfaceversion` varchar(30) DEFAULT NULL COMMENT 'interfaceVersion#接口版本',
  `pageheight` int(11) DEFAULT NULL COMMENT 'pageHeight#页高',
  `pagewidth` int(11) DEFAULT NULL COMMENT 'pageWidth#页宽',
  `rows` int(11) DEFAULT NULL COMMENT 'rows#行数',
  `columns` int(11) DEFAULT NULL COMMENT 'columns#列数',
  `rowspace` int(11) DEFAULT NULL COMMENT 'rowSpace#行间距',
  `columnspace` int(11) DEFAULT NULL COMMENT 'columnSpace#列间距',
  `topmargin` int(11) DEFAULT NULL COMMENT 'topMargin#上边距',
  `leftmargin` int(11) DEFAULT NULL COMMENT 'leftMargin#左边距',
  `bwidth` int(11) DEFAULT NULL COMMENT 'bWidth#标签宽度',
  `bheight` int(11) DEFAULT NULL COMMENT 'bHeight#标签高度',
  `islabel` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'isLabel#标签打印#可选值：1-是；0-否，默认为0',
  PRIMARY KEY (`templateid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='打印模板表（公司）';

-- ----------------------------
-- Table structure for pub_printtext
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_printtext` (
  `textid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'textId#模板明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `templateid` int(11) NOT NULL COMMENT 'templateId#模板Id',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `fieldcode` varchar(30) NOT NULL COMMENT 'fieldCode#字段编码',
  `coordinatex` float NOT NULL COMMENT 'coordinateX#X坐标',
  `coordinatey` float NOT NULL COMMENT 'coordinateY#Y坐标',
  `width` float NOT NULL COMMENT 'width#宽度',
  `visible` tinyint(4) NOT NULL COMMENT 'visible#是否可见#可选值：1-可见； 0-不可见',
  `fontname` varchar(30) DEFAULT NULL COMMENT 'fontName#字体名',
  `fontsize` int(11) DEFAULT NULL COMMENT 'fontSize#字体大小',
  `fontcolor` varchar(30) DEFAULT NULL COMMENT 'fontColor#字体颜色',
  `fontstyle` varchar(100) DEFAULT NULL COMMENT 'fontStyle#字体样式',
  `type` tinyint(4) DEFAULT NULL COMMENT 'type#打印类型#可选值：1-单行文本；2-多行文本；3-条形码',
  `barcodetype` varchar(60) DEFAULT NULL COMMENT 'barcodeType#条码类型#录入实际的条码类型',
  `barcodeshowtext` tinyint(4) DEFAULT NULL COMMENT 'barcodeShowText#显示条码字符#可选值：1-是；0-否 ',
  `height` float DEFAULT NULL COMMENT 'Height#高度',
  PRIMARY KEY (`textid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='打印明细表（公司）';

-- ----------------------------
-- Table structure for pub_reporttemplate
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_reporttemplate` (
  `reporttemplateid` int(11) NOT NULL AUTO_INCREMENT COMMENT '模板主键',
  `tenantid` int(11) DEFAULT NULL COMMENT '租户id',
  `tempaltename` varchar(45) NOT NULL COMMENT '模板名称',
  `tablerelationship` varchar(100) DEFAULT NULL COMMENT '表关系',
  `createdby` int(11) DEFAULT NULL COMMENT '创建人',
  `createtime` datetime DEFAULT NULL COMMENT '创建时间',
  `templatexml` text,
  PRIMARY KEY (`reporttemplateid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='报表模板主表';

-- ----------------------------
-- Table structure for pub_reporttemplatetable
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_reporttemplatetable` (
  `reporttableid` int(11) NOT NULL AUTO_INCREMENT,
  `reporttemplateid` int(11) NOT NULL,
  `tablename` varchar(45) DEFAULT NULL,
  `talbealias` varchar(45) DEFAULT NULL,
  `ismaster` tinyint(4) DEFAULT NULL COMMENT '是否是主表：1是，0否',
  PRIMARY KEY (`reporttableid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='打印模板相关的表信息';

-- ----------------------------
-- Table structure for pub_reportuserdefinedfield
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_reportuserdefinedfield` (
  `reporttemplatedetailid` int(11) NOT NULL AUTO_INCREMENT,
  `reporttemplateid` int(11) NOT NULL COMMENT '主模板id',
  `userdefinedfieddname` varchar(45) DEFAULT NULL COMMENT '用户自定义字段名称',
  `userdefinedfieldvalue` varchar(45) DEFAULT NULL COMMENT '用户自定义字段值',
  PRIMARY KEY (`reporttemplatedetailid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='报表子表，用来保存模板自定义的信息';

-- ----------------------------
-- Table structure for pub_settlementtype
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_settlementtype` (
  `settlementtypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'settlementTypeId#结算类型ID#自增长',
  `settlementtypecode` varchar(14) NOT NULL COMMENT 'settlementTypeCode#结算类型编号',
  `settlementtypename` varchar(60) NOT NULL COMMENT 'settlementTypeName#结算类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`settlementtypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='结算类型（全局）';

-- ----------------------------
-- Table structure for pub_shippingmethod
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_shippingmethod` (
  `shippingmethodid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'shippingMethodId#送货方式ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `shippingmethodcode` varchar(14) NOT NULL COMMENT 'shippingMethodCode#送货方式编码',
  `shippingmethodname` varchar(60) NOT NULL COMMENT 'shippingMethodName#送货方式名称',
  `shippingtype` tinyint(4) NOT NULL COMMENT 'shippingType#送货方式#可选值：1-自提；2-送货',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`shippingmethodid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='送货方式（公司）';

-- ----------------------------
-- Table structure for pub_staff
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_staff` (
  `staffid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'staffId#员工ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `staffcode` varchar(14) NOT NULL COMMENT 'staffCode#员工编号',
  `staffname` varchar(30) NOT NULL COMMENT 'staffName#员工姓名',
  `stafftypeid` int(11) NULL COMMENT 'staffTypeId#员工类型',
  `sex` tinyint(4) NULL COMMENT 'sex#性别#可选值：1-男； 2-女； 0-未知',
  `birthday` date DEFAULT NULL COMMENT 'birthday#出生年月#格式为yyyy-mm-dd，默认sysdate',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `deptid` int(11) NULL COMMENT 'deptId#所属部门',
  `mobile` varchar(11) NULL COMMENT 'mobile#手机',
  `positionid` int(11) NULL COMMENT 'positionId#职位',
  `domiciledarea` varchar(30) DEFAULT NULL COMMENT 'domiciledArea#户籍所在地#源自公司区域表，到“区/县”一级',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#详细地址#区域下的详细地址',
  `idnumber` varchar(18) DEFAULT NULL COMMENT 'idNumber#身份证号',
  `pdapwd` varchar(100) DEFAULT NULL COMMENT 'pdaPwd#PDA密码',
  `emergencycontactor` varchar(30) DEFAULT NULL COMMENT 'emergencyContactor#紧急联系人',
  `emergencycontacttel` varchar(60) DEFAULT NULL COMMENT 'emergencyContactTel#紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `state` tinyint(4) NOT NULL COMMENT 'state#状态#可选值：1-在职；0-离职；2-休假',
  `pushaccount` varchar(20) DEFAULT 'NULL' COMMENT 'APP云推送唯一值',
  `rolename` varchar(40) DEFAULT 'NULL' COMMENT '角色名称，如果空代表没有任何权限',
  `updated` tinyint(1) DEFAULT NULL COMMENT '该记录是否可更新',
  PRIMARY KEY (`staffid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='员工（网点）';

-- ----------------------------
-- Table structure for pub_stafftype
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_stafftype` (
  `stafftypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'staffTypeId#员工类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `stafftypecode` varchar(14) NOT NULL COMMENT 'staffTypeCode#类型编号',
  `stafftypename` varchar(60) NOT NULL COMMENT 'staffTypeName#类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`stafftypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='员工类型（网点）';

-- ----------------------------
-- Table structure for pub_transporttype
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_transporttype` (
  `transporttypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'transportTypeId#运输类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `transporttypecode` varchar(14) NOT NULL COMMENT 'transportTypeCode#运输编码',
  `transporttypename` varchar(60) NOT NULL COMMENT 'transportTypeName#运输名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`transporttypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='运输类型（公司）';

-- ----------------------------
-- Table structure for pub_troubletype
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_troubletype` (
  `troubletypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'troubleTypeId#问题件类型ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `troubletypecode` varchar(14) NOT NULL COMMENT 'troubleTypeCode#问题件类型编号',
  `troubletypename` varchar(60) NOT NULL COMMENT 'troubleTypeName#问题件类型名称',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `sysdefined` tinyint(1) DEFAULT '0' COMMENT 'sysDefined#是否系统数据#可选值：1-系统数据,0-用户数据#系统数据用户不可编辑',
  PRIMARY KEY (`troubletypeid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='问题件类型（公司）';

-- ----------------------------
-- Table structure for pub_user
-- ----------------------------
CREATE TABLE `cl_paas`.`pub_user` (
  `userid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'userId#用户ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#所属网点',
  `staffid` int(11) DEFAULT NULL COMMENT 'staffId#员工ID',
  `usercode` varchar(30) NOT NULL COMMENT 'userCode#用户编码',
  `isadmin` tinyint(4) DEFAULT '0' COMMENT 'isAdmin#是否管理员#可选值：0-普通用户，1-管理员，管理员可创建用户，授权',
  `username` varchar(30) NOT NULL COMMENT 'userName#用户名',
  `password` varchar(100) NOT NULL COMMENT 'password#用户密码',
  `tel` varchar(45) NULL COMMENT 'tel#电话号码',
  `pushaccount` varchar(45) DEFAULT NULL COMMENT 'APP云推送唯一值',
  `computermarkup` varchar(50) DEFAULT NULL COMMENT 'computerMarkup#计算机标识#读自硬件，不可手工修改',
  `computermarkupenabled` tinyint(4) DEFAULT NULL COMMENT 'computerMarkupEnabled#计算机启用标识#可选值：1- 已启用；0- 未启用#默认为0未启用时： 用户不可以通过不同计算机同时登录系统。',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `isenabled` tinyint(4) NOT NULL COMMENT 'isEnabled#是否启用#可选值: 1-启用； 0-未启用',
  `usertype` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'userType#用户类型#可选值：0-租户内部用户，1-租户客户用户',
  `customerid` int(11) DEFAULT NULL COMMENT 'customerId#客户ID#userType=1时有效',
  PRIMARY KEY (`userid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='用户定义（网点）';

-- ----------------------------
-- Table structure for sys_message
-- ----------------------------
CREATE TABLE `cl_paas`.`sys_message` (
  `messagecode` varchar(50) NOT NULL COMMENT 'messageCode#消息编码',
  `messagename` varchar(200) DEFAULT NULL COMMENT 'messageName#消息内容',
  `productcode` varchar(45) DEFAULT NULL COMMENT 'productCode#产品编码',
  PRIMARY KEY (`messagecode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='提示信息';

-- ----------------------------
-- Table structure for sys_product
-- ----------------------------
CREATE TABLE `cl_paas`.`sys_product` (
  `productcode` varchar(30) NOT NULL COMMENT 'productCode#产品编码',
  `shortcode` varchar(6) NOT NULL COMMENT 'shortCode#简短编码',
  `productname` varchar(45) DEFAULT NULL COMMENT 'productName#产品名称',
  `dbschema` varchar(50) DEFAULT NULL COMMENT 'dbSchema#数据库schema#产品所对应的数据库schema，bo_bizobjectmeta表如果没有配置，则取该值',
  `mainpage` varchar(45) NOT NULL COMMENT 'mainPage#产品主页地址',
  `remark` varchar(45) DEFAULT NULL COMMENT 'remark#备注',
  PRIMARY KEY (`productcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='云产品表，如EMS，TBMS等';

-- ----------------------------
-- Table structure for sys_tenant
-- ----------------------------
CREATE TABLE `cl_paas`.`sys_tenant` (
  `tenantid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'tenantId#租户ID#自增长',
  `tenantcode` varchar(50) NOT NULL COMMENT 'tenantCode#租户编号',
  `tenantshortcode` varchar(10) NOT NULL COMMENT 'tenantShortCode#租户代号#用于系统单号的生成。  仅英文字母组成。',
  `tenantname` varchar(200) NOT NULL COMMENT 'tenantName#租户名称',
  `shortname` varchar(50) DEFAULT NULL COMMENT 'shortName#租户简称',
  `startdate` datetime DEFAULT NULL COMMENT 'startDate#开通服务时间',
  `enddate` datetime DEFAULT NULL COMMENT 'endDate#结束服务时间',
  `status` tinyint(4) NOT NULL COMMENT 'status#状态# 0-正常 1-欠费 9-注销',
  `contactman` varchar(100) DEFAULT NULL COMMENT 'contactMan#联系人',
  `legalperson` varchar(60) DEFAULT NULL COMMENT 'legalPerson#法人代表',
  `officephone` varchar(45) DEFAULT NULL COMMENT 'officePhone#办公电话',
  `email` varchar(45) NOT NULL COMMENT 'email#电子邮件',
  `province` varchar(30) DEFAULT NULL COMMENT 'province#省',
  `city` varchar(30) DEFAULT NULL COMMENT 'city#市',
  `registedaddress` varchar(200) DEFAULT NULL COMMENT 'registedAddress#注册地址',
  `officeaddress` varchar(200) DEFAULT NULL COMMENT 'officeAddress#办公地址',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#地址',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#备注',
  `loginlogo` varchar(200) DEFAULT NULL COMMENT '登录的图标地址',
  `statusbarlogo` varchar(200) DEFAULT NULL COMMENT '状态栏图标地址',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='租户信息';

-- ----------------------------
-- Table structure for sys_vendorapp
-- ----------------------------
CREATE TABLE `cl_paas`.`sys_vendorapp` (
  `appcode` varchar(50) NOT NULL COMMENT 'venderCode#App编码',
  `appname` varchar(100) NOT NULL COMMENT 'venderName#app名称',
  `appversion` varchar(45) DEFAULT NULL COMMENT 'appVersion#版本号',
  `apptype` varchar(45) DEFAULT '0' COMMENT 'appType#应用类型#可选值：0-浏览器APP，1-手机APP，2-平板APP',
  `authcode` varchar(100) NOT NULL COMMENT 'authCode#授权码#授权码由辰来颁发，只有有效的授权码才能接入我们的系统',
  `applink` varchar(100) DEFAULT NULL,
  `vendorname` varchar(100) NOT NULL COMMENT 'vendorName#供应商名称',
  `province` varchar(20) DEFAULT NULL COMMENT 'province#省份',
  `city` varchar(20) DEFAULT NULL COMMENT 'city#城市',
  `address` varchar(200) DEFAULT NULL COMMENT 'address#供应商地址',
  `phone` varchar(50) DEFAULT NULL COMMENT 'phone#供应商电话',
  `startdate` datetime NOT NULL COMMENT 'startDate#开始服务日期',
  `enddate` datetime NOT NULL COMMENT 'endDate#服务结束时间',
  `status` int(1) NOT NULL DEFAULT '1' COMMENT 'status#状态',
  `remark` varchar(100) DEFAULT NULL COMMENT 'remark#说明',
  PRIMARY KEY (`appcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='第三方开发商应用';

-- ----------------------------
-- Table structure for ui_menu
-- ----------------------------
CREATE TABLE `cl_paas`.`ui_menu` (
  `menuid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'menuId#菜单项ID#自增长',
  `productcode` varchar(30) DEFAULT NULL COMMENT 'productCode#产品编码',
  `menucode` varchar(30) DEFAULT NULL COMMENT 'menuCode#菜单项编码',
  `menuname` varchar(100) NOT NULL COMMENT 'menuName#菜单名称',
  `parentmenuid` int(11) DEFAULT NULL COMMENT 'parentMenuId#父级菜单项',
  `icon` varchar(200) DEFAULT NULL COMMENT 'icon#图标',
  `url` varchar(200) DEFAULT NULL COMMENT 'url#url路径',
  `remark` varchar(200) DEFAULT NULL COMMENT 'remark#说明',
  `bocode` varchar(50) DEFAULT NULL COMMENT 'boCode#业务对象编号',
  `actioncode` varchar(50) DEFAULT NULL COMMENT 'actionCode#业务动作编号',
  `displayorder` int(11) DEFAULT '0' COMMENT 'displayOrder#显示顺序',
  `visible` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'visible#是否显示#可选值：1-显示；0-不显示。 默认为0',
  PRIMARY KEY (`menuid`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='界面项菜单配置';


-- ----------------------------
-- 新增paas库视图 `view_area`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_paas`.`view_area` AS
SELECT
	`t`.`tenantid` AS `tenantid`,
	`t`.`areacode` AS `areacode`,
	`t`.`areaname` AS `areaname`,
	LEFT (`t`.`parentarea`, 6) AS `parentareacode`
FROM
	`pub_companyarea` `t`
WHERE
	(`t`.`arealevel` = '25');

	
-- ----------------------------
-- 新增paas库视图 `view_bigarea`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_paas`.`view_bigarea` AS
SELECT
	`t`.`tenantid` AS `tenantid`,
	`t`.`areacode` AS `areacode`,
	`t`.`areaname` AS `areaname`,
	LEFT (`t`.`parentarea`, 6) AS `parentareacode`
FROM
	`pub_companyarea` `t`
WHERE
	(`t`.`arealevel` = '15');


-- ----------------------------
-- 新增paas库视图 `view_city`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_paas`.`view_city` AS
SELECT
	`t`.`tenantid` AS `tenantid`,
	`t`.`areacode` AS `areacode`,
	`t`.`areaname` AS `areaname`,
	LEFT (`t`.`parentarea`, 6) AS `parentareacode`
FROM
	`pub_companyarea` `t`
WHERE
	(`t`.`arealevel` = '30');

-- ----------------------------
-- 新增paas库视图 `view_district`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_paas`.`view_district` AS
SELECT
	`t`.`tenantid` AS `tenantid`,
	`t`.`areacode` AS `areacode`,
	`t`.`areaname` AS `areaname`,
	LEFT (`t`.`parentarea`, 6) AS `parentareacode`
FROM
	`pub_companyarea` `t`
WHERE
	(`t`.`arealevel` = '40');

-- ----------------------------
-- 新增paas库视图 `view_province`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_paas`.`view_province` AS
SELECT
	`t`.`tenantid` AS `tenantid`,
	`t`.`areacode` AS `areacode`,
	`t`.`areaname` AS `areaname`,
	LEFT (`t`.`parentarea`, 4) AS `parentareacode`
FROM
	`pub_companyarea` `t`
WHERE
	(`t`.`arealevel` = '20');
	
-- ----------------------------
-- 新增paas库视图 `view_settlementcenter`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_paas`.`view_settlementcenter` AS
SELECT
	`t`.`branchcode` AS `branchcode`,
	`t`.`branchname` AS `branchname`,
	`t`.`isenabled` AS `isenabled`,
	`t`.`tenantid` AS `tenantid`,
	`t`.`branchcode` AS `settlementcentercode`,
	`t`.`branchname` AS `settlementcentername`,
	`t`.`innercode` AS `innerCode`
FROM
	`pub_branch` `t`
WHERE
	(`t`.`issettlementcenter` = 1)
UNION
	SELECT
		`t`.`branchcode` AS `branchcode`,
		`t`.`branchname` AS `branchname`,
		`t`.`isenabled` AS `isenabled`,
		`t`.`tenantid` AS `tenantid`,
		`m`.`branchcode` AS `settlementcentercode`,
		`m`.`branchname` AS `settlementcentername`,
		`t`.`innercode` AS `innerCode`
	FROM
		(
			`pub_branch` `t`
			inner JOIN `pub_branch` `m` ON (
				(
					`t`.`settlementcenter` = `m`.`branchcode` and `t`.`tenantid` = `m`.`tenantid`
				)
			)
		)
	WHERE
		(`t`.`issettlementcenter` = 0);
		

		

-- TMS库-----------------------------------------

-- ----------------------------
-- 修改tbms库视图 `view_deliveryfee`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_deliveryfee` AS
SELECT
	`f`.`tenantid` AS `tenantid`,
	`f`.`deliveryno` AS `deliveryno`,
	`pf`.`feename` AS `feename`,
	`f`.`amount` AS `amount`,
	`s`.`vehiclesupplier` AS `vehiclesupplier`,
	`s`.`driver` AS `driver`,
	`s`.`vehicleno` AS `vehicleno`,
	`s`.`drivertel` AS `drivertel`,
	`s`.`deliverytime` AS `deliverytime`,
	`s`.`backbilltime` AS `backbilltime`,
	`s`.`remark` AS `remark`,
	`s`.`creator` AS `creator`,
	`s`.`createtime` AS `createtime`,
	`pb`.`branchname` AS `branchcode`
FROM
	(
		(
			(
				`st_deliveryfee` `f`
				JOIN `st_delivery` `s` ON (
					(
						(
							`s`.`tenantid` = `f`.`tenantid`
						)
						AND (
							`s`.`deliveryno` = `f`.`deliveryno`
						)
					)
				)
			)
			LEFT JOIN `pub_fee` `pf` ON (
				(
					(
						`f`.`tenantid` = `pf`.`tenantid`
					)
					AND (`f`.`feeid` = `pf`.`feeid`)
				)
			)
		)
		LEFT JOIN `cl_paas`.`pub_branch` `pb` ON (
			(
				(
					`pb`.`branchcode` = `s`.`branchcode`
				)
				AND (
					`pb`.`tenantid` = `s`.`tenantid`
				)
			)
		)
	);
	
-- ----------------------------
-- 修改tbms库视图 `view_importexcel`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_importexcel` AS
SELECT DISTINCT
	`e`.`configid` AS `configId`,
	`e`.`tenantid` AS `tenantId`,
	`e`.`businesstype` AS `businessType`,
	`e`.`bocode` AS `boCode`,
	`e`.`fieldcode` AS `fieldCode`,
	`e`.`required` AS `required`,
	`e`.`tabindex` AS `tabIndex`,
	`e`.`lookupsource` AS `lookupSource`,
	`t`.`fieldname` AS `fieldName`
FROM
	(
		`cl_paas`.`bo_bizconfig` `e`
		LEFT JOIN `cl_paas`.`bo_bizfieldmeta` `t` ON (
			(
				(
					`e`.`fieldcode` = `t`.`fieldcode`
				)
				AND (
					`t`.`bocode` IN (
						'wb_waybill',
						'wb_waybillgoods'
					)
				)
			)
		)
	)
WHERE
	(`e`.`businesstype` = 2);
	
-- ----------------------------
-- 修改tbms库视图 `view_monthlybill`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_monthlybill` AS
SELECT monthbill.tenantid,monthbill.customername,monthbill.monthlybillno,monthbill.monthlyamount,monthbill.createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.prepaidamount,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
waybill.senderbranch AS receiverbranchname,waybill.receiverdestination AS receiverdestinationname 
FROM cl_tms.fin_monthlybill monthbill 
INNER JOIN cl_tms.fin_monthlybilldetail detail ON monthbill.monthlybillno = detail.monthlybillno AND monthbill.tenantid = detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid; 

	
-- ----------------------------
-- 修改tbms库视图 `view_backpaid`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_backpaid` AS
SELECT paid.tenantid,paid.backpaidlistno,paid.backpaidamount backpaidamount,paid.customername,paid.createtime AS createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.backpaidamount AS backpaidamountdetail,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
waybill.senderbranch AS receiverbranchname,waybill.receiverdestination AS receiverdestinationname 
FROM cl_tms.fin_backpaidlist paid 
INNER JOIN cl_tms.fin_backpaiddetail detail ON paid.backpaidlistno=detail.backpaidlistno AND paid.tenantid=detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid; 

