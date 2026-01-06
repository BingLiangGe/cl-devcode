SET FOREIGN_KEY_CHECKS=0;
USE cl_paas;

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
	`t`.`branchname` AS `settlementcentername`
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
		`m`.`branchname` AS `settlementcentername`
	FROM
		(
			`pub_branch` `t`
			LEFT JOIN `pub_branch` `m` ON (
				(
					`t`.`settlementcenter` = `m`.`branchcode`
				)
			)
		)
	WHERE
		(`t`.`issettlementcenter` = 0);
		
-- ----------------------------
-- 修改tbms库视图 `view_backpaid`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_backpaid` AS
SELECT
	`paid`.`tenantid` AS `tenantid`,
	`paid`.`backpaidlistno` AS `backpaidlistno`,
	`paid`.`backpaidamount` AS `backpaidamount`,
	`paid`.`customername` AS `customername`,
	`paid`.`createtime` AS `createtime`,
	`detail`.`waybillno` AS `waybillno`,
	`waybill`.`createtime` AS `createtimedetail`,
	`waybill`.`backpaidamount` AS `backpaidamountdetail`,
	`waybill`.`receivercustomer` AS `receivercustomer`,
	`waybill`.`receiverdestination` AS `receiverdestination`,
	`waybill`.`receiverbranch` AS `receiverbranch`,
	`waybill`.`remark` AS `remark`,
	`pb`.`branchname` AS `receiverbranchname`,
	`pd`.`destinationname` AS `receiverdestinationname`
FROM
	(
		(
			(
				(
					`fin_backpaidlist` `paid`
					JOIN `fin_backpaiddetail` `detail` ON (
						(
							(
								`paid`.`backpaidlistno` = `detail`.`backpaidlistno`
							)
							AND (
								`paid`.`tenantid` = `detail`.`tenantid`
							)
						)
					)
				)
				JOIN `wb_waybill` `waybill` ON (
					(
						(
							`detail`.`waybillno` = `waybill`.`waybillno`
						)
						AND (
							`detail`.`tenantid` = `waybill`.`tenantid`
						)
					)
				)
			)
			JOIN `cl_paas`.`pub_branch` `pb` ON (
				(
					(
						`waybill`.`senderbranch` = `pb`.`branchcode`
					)
					AND (
						`waybill`.`tenantid` = `pb`.`tenantid`
					)
				)
			)
		)
		JOIN `pub_destination` `pd` ON (
			(
				(
					`waybill`.`receiverdestination` = `pd`.`destinationcode`
				)
				AND (
					`waybill`.`tenantid` = `pd`.`tenantid`
				)
			)
		)
	);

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
SELECT
	`monthbill`.`tenantid` AS `tenantid`,
	`monthbill`.`customername` AS `customername`,
	`monthbill`.`monthlybillno` AS `monthlybillno`,
	`monthbill`.`monthlyamount` AS `monthlyamount`,
	`monthbill`.`createtime` AS `createtime`,
	`detail`.`waybillno` AS `waybillno`,
	`waybill`.`createtime` AS `createtimedetail`,
	`waybill`.`prepaidamount` AS `prepaidamount`,
	`waybill`.`receivercustomer` AS `receivercustomer`,
	`waybill`.`receiverdestination` AS `receiverdestination`,
	`waybill`.`receiverbranch` AS `receiverbranch`,
	`waybill`.`remark` AS `remark`,
	`pb`.`branchname` AS `receiverbranchname`,
	`pd`.`destinationname` AS `receiverdestinationname`
FROM
	(
		(
			(
				(
					`fin_monthlybill` `monthbill`
					JOIN `fin_monthlybilldetail` `detail` ON (
						(
							(
								`monthbill`.`monthlybillno` = `detail`.`monthlybillno`
							)
							AND (
								`monthbill`.`tenantid` = `detail`.`tenantid`
							)
						)
					)
				)
				JOIN `wb_waybill` `waybill` ON (
					(
						(
							`detail`.`waybillno` = `waybill`.`waybillno`
						)
						AND (
							`detail`.`tenantid` = `waybill`.`tenantid`
						)
					)
				)
			)
			JOIN `cl_paas`.`pub_branch` `pb` ON (
				(
					(
						`waybill`.`senderbranch` = `pb`.`branchcode`
					)
					AND (
						`waybill`.`tenantid` = `pb`.`tenantid`
					)
				)
			)
		)
		JOIN `pub_destination` `pd` ON (
			(
				(
					`waybill`.`receiverdestination` = `pd`.`destinationcode`
				)
				AND (
					`waybill`.`tenantid` = `pd`.`tenantid`
				)
			)
		)
	);
	
-- ----------------------------
-- 修改tbms库视图 `view_backpaid`
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_backpaid` AS
SELECT
	`paid`.`tenantid` AS `tenantid`,
	`paid`.`backpaidlistno` AS `backpaidlistno`,
	`paid`.`backpaidamount` AS `backpaidamount`,
	`paid`.`customername` AS `customername`,
	`paid`.`createtime` AS `createtime`,
	`detail`.`waybillno` AS `waybillno`,
	`waybill`.`createtime` AS `createtimedetail`,
	`waybill`.`backpaidamount` AS `backpaidamountdetail`,
	`waybill`.`receivercustomer` AS `receivercustomer`,
	`waybill`.`receiverdestination` AS `receiverdestination`,
	`waybill`.`receiverbranch` AS `receiverbranch`,
	`waybill`.`remark` AS `remark`,
	`pb`.`branchname` AS `receiverbranchname`,
	`pd`.`destinationname` AS `receiverdestinationname`
FROM
	(
		(
			(
				(
					`fin_backpaidlist` `paid`
					JOIN `fin_backpaiddetail` `detail` ON (
						(
							(
								`paid`.`backpaidlistno` = `detail`.`backpaidlistno`
							)
							AND (
								`paid`.`tenantid` = `detail`.`tenantid`
							)
						)
					)
				)
				JOIN `wb_waybill` `waybill` ON (
					(
						(
							`detail`.`waybillno` = `waybill`.`waybillno`
						)
						AND (
							`detail`.`tenantid` = `waybill`.`tenantid`
						)
					)
				)
			)
			JOIN `cl_paas`.`pub_branch` `pb` ON (
				(
					(
						`waybill`.`senderbranch` = `pb`.`branchcode`
					)
					AND (
						`waybill`.`tenantid` = `pb`.`tenantid`
					)
				)
			)
		)
		JOIN `pub_destination` `pd` ON (
			(
				(
					`waybill`.`receiverdestination` = `pd`.`destinationcode`
				)
				AND (
					`waybill`.`tenantid` = `pd`.`tenantid`
				)
			)
		)
	);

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
-- 修改tbms库视图 `view_monthlybill`;
-- ----------------------------
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_monthlybill` AS
SELECT
	`monthbill`.`tenantid` AS `tenantid`,
	`monthbill`.`customername` AS `customername`,
	`monthbill`.`monthlybillno` AS `monthlybillno`,
	`monthbill`.`monthlyamount` AS `monthlyamount`,
	`monthbill`.`createtime` AS `createtime`,
	`detail`.`waybillno` AS `waybillno`,
	`waybill`.`createtime` AS `createtimedetail`,
	`waybill`.`prepaidamount` AS `prepaidamount`,
	`waybill`.`receivercustomer` AS `receivercustomer`,
	`waybill`.`receiverdestination` AS `receiverdestination`,
	`waybill`.`receiverbranch` AS `receiverbranch`,
	`waybill`.`remark` AS `remark`,
	`pb`.`branchname` AS `receiverbranchname`,
	`pd`.`destinationname` AS `receiverdestinationname`
FROM
	(
		(
			(
				(
					`fin_monthlybill` `monthbill`
					JOIN `fin_monthlybilldetail` `detail` ON (
						(
							(
								`monthbill`.`monthlybillno` = `detail`.`monthlybillno`
							)
							AND (
								`monthbill`.`tenantid` = `detail`.`tenantid`
							)
						)
					)
				)
				JOIN `wb_waybill` `waybill` ON (
					(
						(
							`detail`.`waybillno` = `waybill`.`waybillno`
						)
						AND (
							`detail`.`tenantid` = `waybill`.`tenantid`
						)
					)
				)
			)
			JOIN `cl_paas`.`pub_branch` `pb` ON (
				(
					(
						`waybill`.`senderbranch` = `pb`.`branchcode`
					)
					AND (
						`waybill`.`tenantid` = `pb`.`tenantid`
					)
				)
			)
		)
		JOIN `pub_destination` `pd` ON (
			(
				(
					`waybill`.`receiverdestination` = `pd`.`destinationcode`
				)
				AND (
					`waybill`.`tenantid` = `pd`.`tenantid`
				)
			)
		)
	);

-- ----------------------------
-- 修改原先tbms库的表名
-- ----------------------------
alter table `cl_tms`.`auth_delegation` rename `cl_tms`.`auth_delegation_bak`;
alter table `cl_tms`.`auth_permission` rename `cl_tms`.`auth_permission_bak`;
alter table `cl_tms`.`auth_role` rename `cl_tms`.`auth_role_bak`;
alter table `cl_tms`.`auth_userrole` rename `cl_tms`.`auth_userrole_bak`;
alter table `cl_tms`.`bo_bizaction` rename `cl_tms`.`bo_bizaction_bak`;
alter table `cl_tms`.`bo_bizconfig` rename `cl_tms`.`bo_bizconfig_bak`;
alter table `cl_tms`.`bo_bizconfignavigate` rename `cl_tms`.`bo_bizconfignavigate_bak`;
alter table `cl_tms`.`bo_bizexporttemplate` rename `cl_tms`.`bo_bizexporttemplate_bak`;
alter table `cl_tms`.`bo_bizfieldmeta` rename `cl_tms`.`bo_bizfieldmeta_bak`;
alter table `cl_tms`.`bo_bizmodule` rename `cl_tms`.`bo_bizmodule_bak`;
alter table `cl_tms`.`bo_bizobjectmeta` rename `cl_tms`.`bo_bizobjectmeta_bak`;
alter table `cl_tms`.`bo_cacheconfig` rename `cl_tms`.`bo_cacheconfig_bak`;
alter table `cl_tms`.`bo_changeversion` rename `cl_tms`.`bo_changeversion_bak`;
alter table `cl_tms`.`bo_printsheet` rename `cl_tms`.`bo_printsheet_bak`;
alter table `cl_tms`.`bo_sequence` rename `cl_tms`.`bo_sequence_bak`;
alter table `cl_tms`.`bo_sequencerule` rename `cl_tms`.`bo_sequencerule_bak`;
alter table `cl_tms`.`bo_sequenceruleitem` rename `cl_tms`.`bo_sequenceruleitem_bak`;
alter table `cl_tms`.`log_bizlog` rename `cl_tms`.`log_bizlog_bak`;
alter table `cl_tms`.`log_bizlogdetail` rename `cl_tms`.`log_bizlogdetail_bak`;
alter table `cl_tms`.`log_loginlog` rename `cl_tms`.`log_loginlog_bak`;
alter table `cl_tms`.`opr_tenantmodule` rename `cl_tms`.`opr_tenantmodule_bak`;
alter table `cl_tms`.`pub_branch` rename `cl_tms`.`pub_branch_bak`;
alter table `cl_tms`.`pub_bulletin` rename `cl_tms`.`pub_bulletin_bak`;
alter table `cl_tms`.`pub_bulletinreadrecord` rename `cl_tms`.`pub_bulletinreadrecord_bak`;
alter table `cl_tms`.`pub_companyarea` rename `cl_tms`.`pub_companyarea_bak`;
alter table `cl_tms`.`pub_currency` rename `cl_tms`.`pub_currency_bak`;
alter table `cl_tms`.`pub_customer` rename `cl_tms`.`pub_customer_bak`;
alter table `cl_tms`.`pub_customertype` rename `cl_tms`.`pub_customertype_bak`;
alter table `cl_tms`.`pub_department` rename `cl_tms`.`pub_department_bak`;
alter table `cl_tms`.`pub_enumvalues` rename `cl_tms`.`pub_enumvalues_bak`;
alter table `cl_tms`.`pub_paymethod` rename `cl_tms`.`pub_paymethod_bak`;
alter table `cl_tms`.`pub_position` rename `cl_tms`.`pub_position_bak`;
alter table `cl_tms`.`pub_printtemplate` rename `cl_tms`.`pub_printtemplate_bak`;
alter table `cl_tms`.`pub_printtext` rename `cl_tms`.`pub_printtext_bak`;
alter table `cl_tms`.`pub_reporttemplate` rename `cl_tms`.`pub_reporttemplate_bak`;
alter table `cl_tms`.`pub_reporttemplatetable` rename `cl_tms`.`pub_reporttemplatetable_bak`;
alter table `cl_tms`.`pub_reportuserdefinedfield` rename `cl_tms`.`pub_reportuserdefinedfield_bak`;
alter table `cl_tms`.`pub_settlementtype` rename `cl_tms`.`pub_settlementtype_bak`;
alter table `cl_tms`.`pub_staff` rename `cl_tms`.`pub_staff_bak`;
alter table `cl_tms`.`pub_stafftype` rename `cl_tms`.`pub_stafftype_bak`;
alter table `cl_tms`.`pub_user` rename `cl_tms`.`pub_user_bak`;
alter table `cl_tms`.`sys_message` rename `cl_tms`.`sys_message_bak`;
alter table `cl_tms`.`sys_product` rename `cl_tms`.`sys_product_bak`;
alter table `cl_tms`.`sys_tenant` rename `cl_tms`.`sys_tenant_bak`;
alter table `cl_tms`.`sys_vendorapp` rename `cl_tms`.`sys_vendorapp_bak`;
alter table `cl_tms`.`ui_menu` rename `cl_tms`.`ui_menu_bak`;
alter table `cl_tms`.`pub_transporttype` rename `cl_tms`.`pub_transporttype_bak`;
alter table `cl_tms`.`pub_troubletype` rename `cl_tms`.`pub_troubletype_bak`;
alter table `cl_tms`.`pub_destination` rename `cl_tms`.`pub_destination_bak`;
alter table `cl_tms`.`pub_shippingmethod` rename `cl_tms`.`pub_shippingmethod_bak`;
