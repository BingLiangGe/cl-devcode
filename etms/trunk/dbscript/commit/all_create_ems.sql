DROP TABLE IF EXISTS administrator;
DROP TABLE IF EXISTS area;
DROP TABLE IF EXISTS bo_bizcacherecordversion;
DROP TABLE IF EXISTS bo_bizcacheversion;
DROP TABLE IF EXISTS bo_bizfieldmeta;
DROP TABLE IF EXISTS bo_bizobjectcacheconfig;
DROP TABLE IF EXISTS bo_bizobjectmeta;
DROP TABLE IF EXISTS customer;
DROP TABLE IF EXISTS destination;
DROP TABLE IF EXISTS device;
DROP TABLE IF EXISTS deviceitem;
DROP TABLE IF EXISTS dicitem;
DROP TABLE IF EXISTS dict;
DROP TABLE IF EXISTS pda_privilege;
DROP TABLE IF EXISTS role;
DROP TABLE IF EXISTS roleprivilege;
DROP TABLE IF EXISTS rule;
DROP TABLE IF EXISTS site;
DROP TABLE IF EXISTS tenant;
DROP TABLE IF EXISTS tenant_privilege;
DROP TABLE IF EXISTS user;
DROP TABLE IF EXISTS collectbill;
DROP TABLE IF EXISTS collectbill_error;
DROP TABLE IF EXISTS collectbill_history;
DROP TABLE IF EXISTS signbill;
DROP TABLE IF EXISTS signbill_error;
DROP TABLE IF EXISTS signbill_history;
DROP TABLE IF EXISTS transitbill;
DROP TABLE IF EXISTS transitbill_error;
DROP TABLE IF EXISTS transitbill_history;


CREATE TABLE `administrator` 
         (                                      
          `userid` int(11) NOT NULL AUTO_INCREMENT,                         
          `username` varchar(64) NOT NULL DEFAULT '' COMMENT '用户名',   
          `password` varchar(64) NOT NULL DEFAULT '' COMMENT '密码',      
          `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否禁用',  
           PRIMARY KEY (`userid`),                                           
           UNIQUE KEY `Uq_username` (`username`) USING BTREE                 
          ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;      
		  
CREATE TABLE `area` 
        (                                                           
          `areaId` int(11) NOT NULL AUTO_INCREMENT,                                     
          `areacode` varchar(2) DEFAULT NULL,                                           
          `areaname` varchar(20) DEFAULT NULL,                                          
          `parentcode` varchar(2) DEFAULT NULL,                                         
          PRIMARY KEY (`areaId`)                                                        
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='省市信息'; 
		
CREATE TABLE `bo_bizcacherecordversion` 
        (                                                                                                  
            `tenantid` int(11) NOT NULL COMMENT '租户ID',                                                                                          
            `boid` int(11) NOT NULL COMMENT '业务对象ID',                                                                                        
            `keyfield` varchar(30) NOT NULL COMMENT '主键字段名',                                                                               
            `keyvalue` varchar(100) NOT NULL COMMENT '主键值',                                                                                    
            `version` int(11) NOT NULL COMMENT '记录版本号',                                                                                    
            `deleted` int(3) DEFAULT '0' COMMENT '0:false,1:true'                                                                                    
         ) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='业务缓存对象的记录版本号，记录定位通过keyfield和keyvalue来定位。';   
		 
CREATE TABLE `bo_bizcacheversion` 
        (                                              
            `tenantid` int(11) NOT NULL COMMENT '租户ID',                                
            `boid` varchar(45) NOT NULL COMMENT '业务对象ID',                          
            `version` int(11) NOT NULL COMMENT '业务对象当前的版本号',           
            PRIMARY KEY (`tenantid`,`boid`)                                                
        ) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='业务对象的缓存版本表';
		
CREATE TABLE `bo_bizfieldmeta` 
       (                                                               
            `tenantid` int(11) NOT NULL COMMENT '租户ID',                                              
            `fieldid` int(11) NOT NULL AUTO_INCREMENT COMMENT '字段ID',                                
            `fieldname` varchar(30) NOT NULL COMMENT '字段名',                                        
            `datatype` varchar(2) NOT NULL COMMENT '数据类型: S-String, N-Number,B-Boolean,D-Date',  
            `label` varchar(50) DEFAULT NULL COMMENT '字段标题',                                     
            `dbcolumn` varchar(30) NOT NULL COMMENT '对应的数据字段',                             
            `length` int(11) DEFAULT NULL,                                                               
            `scale` tinyint(4) DEFAULT NULL,                                                             
            `remark` varchar(100) DEFAULT NULL,                                                          
            `boid` int(11) NOT NULL,                                                                     
            `deleted` tinyint(1) DEFAULT NULL,                                                           
            PRIMARY KEY (`fieldid`),                                                                     
            KEY `tenantid_UNIQUE` (`tenantid`) USING BTREE,                                              
            KEY `fieldname_UNIQUE` (`fieldname`) USING BTREE                                             
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;     
		
CREATE TABLE `bo_bizobjectcacheconfig` 
        (                                            
            `tenantid` int(11) NOT NULL COMMENT '租户ID',                                   
            `clientsystem` varchar(45) NOT NULL COMMENT '客户端：A-Android，B-Browser',  
            `boid` int(11) NOT NULL COMMENT '业务对象ID',                                 
             PRIMARY KEY (`tenantid`)                                                          
        ) ENGINE=InnoDB DEFAULT CHARSET=latin1;
		
CREATE TABLE `bo_bizobjectmeta` 
       (                                                  
            `tenantid` int(11) NOT NULL COMMENT '租户ID',                                  
            `boid` int(11) NOT NULL AUTO_INCREMENT COMMENT '业务对象ID',                 
            `bocode` varchar(50) NOT NULL COMMENT '业务对象编码',                      
            `boname` varchar(100) NOT NULL COMMENT '业务对象名称',                     
            `moduleid` int(11) DEFAULT NULL COMMENT '业务模块ID',                        
            `keyfield` varchar(30) DEFAULT NULL COMMENT '主键字段名',                   
            `dbtable` varchar(45) DEFAULT NULL COMMENT '对应的数据库表',              
            `dbidentifycolumn` varchar(45) DEFAULT NULL COMMENT '枚举表的表示字段',  
            `remark` varchar(45) DEFAULT NULL COMMENT '说明',                              
            PRIMARY KEY (`boid`),                                                            
            UNIQUE KEY `bocode_unique` (`bocode`),                                           
            KEY `tenantid_unique` (`tenantid`) USING BTREE                                   
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;
		
CREATE TABLE `customer` 
       (                                                           
            `customerid` int(11) NOT NULL AUTO_INCREMENT,                                     
            `tenantid` int(11) NOT NULL COMMENT '公司编号',                               
            `customercode` varchar(14) NOT NULL COMMENT '客户编号',                       
            `customername` varchar(60) DEFAULT NULL COMMENT '客户名称',                   
            `status` tinyint(4) DEFAULT NULL COMMENT '合作状态',                          
            `siteid` int(11) DEFAULT NULL COMMENT '所属网点',                             
            `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',            
            PRIMARY KEY (`customerid`)                                                        
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='客户信息表' ;
		  
CREATE TABLE `destination` 
       (                                                     
            `destinationid` int(11) NOT NULL AUTO_INCREMENT,                               
            `destinationcode` varchar(20) DEFAULT NULL COMMENT '目的地code',            
            `destinationname` varchar(45) DEFAULT NULL COMMENT '目的地名称',          
            `tenantid` int(11) DEFAULT NULL COMMENT '租户ID',                            
            `siteid` int(11) DEFAULT NULL,                                                 
            `province` varchar(20) DEFAULT NULL COMMENT '省',                             
            `city` varchar(20) DEFAULT NULL COMMENT '市',                                 
            PRIMARY KEY (`destinationid`)                                                  
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='目的地表';
		
CREATE TABLE `device` (                                                                                                                                                                    
          `deviceserialno` int(11) NOT NULL AUTO_INCREMENT,                                                                                                                                        
          `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                                                                                      
          `deviceno` varchar(60) NOT NULL COMMENT 'sn设备编号',                                                                                                                                
          `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                                                                                              
          `usercode` varchar(14) DEFAULT NULL COMMENT '用户编号',                                                                                                                              
          `model` varchar(60) DEFAULT NULL COMMENT '当前机型',                                                                                                                                 
          `status` tinyint(4) DEFAULT NULL COMMENT 'pda状态：\n0：登记\n1：领用\n2：维修\n3：归还\n4：作废\n',                                                                   
          `snnumber` varchar(20) DEFAULT NULL COMMENT 'PDA串码',                                                                                                                                 
          `receiveddate` timestamp NULL DEFAULT NULL COMMENT '实际归还日期',                                                                                                                 
          `purchesdate` timestamp NULL DEFAULT NULL COMMENT '购买日期',                                                                                                                        
          `assetsId` varchar(12) DEFAULT NULL COMMENT '资产型号',                                                                                                                              
          `returndate` timestamp NULL DEFAULT NULL COMMENT '归还日期',                                                                                                                         
          `fixeddate` timestamp NULL DEFAULT NULL COMMENT '送修时间',                                                                                                                          
          `actuallyfixdate` timestamp NULL DEFAULT NULL COMMENT '实际修好时间',                                                                                                              
          `fixstatus` tinyint(4) DEFAULT NULL COMMENT '维修状态\n0：已登记\n1：维修中\n2：已返厂\n3：已修复\n4：已返还\n5：报废',                                       
          `getdate` timestamp NULL DEFAULT NULL COMMENT '领用时间',                                                                                                                            
          `faultinfo` varchar(200) DEFAULT NULL COMMENT '故障信息',                                                                                                                            
          `isdevicemanage` tinyint(1) DEFAULT NULL COMMENT '用来判断是否是设备管理操作的记录\n1:代表是设备管理操作的记录\n0:代表不是设备管理操作的记录',  
          PRIMARY KEY (`deviceserialno`)                                                                                                                                                           
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='PDA资料登记';
		
CREATE TABLE `deviceitem` (            
              `deviceserialno` int(11) NOT NULL,   
              `deviceno` varchar(20) DEFAULT NULL  
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8;
			
CREATE TABLE `dicitem` (                                                           
           `dicitemid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',  
           `tenantid` int(11) NOT NULL COMMENT '公司编号',                              
           `dictcode` varchar(2) NOT NULL DEFAULT '' COMMENT '字典编号',                
           `itemcode` varchar(50) NOT NULL DEFAULT '' COMMENT '字典明细编号',         
           `itemvalue` varchar(50) DEFAULT NULL COMMENT '字典明细内容',               
           `remark` varchar(200) DEFAULT NULL COMMENT '字典明细描述',                 
           `updatetime` timestamp NULL DEFAULT NULL COMMENT '更新时间',                 
           PRIMARY KEY (`dicitemid`)                                                        
         ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='字典明细表';  

CREATE TABLE `dict` (                                                           
          `dictid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',  
          `tenantid` int(11) NOT NULL COMMENT '公司编号',                           
          `dictcode` varchar(2) NOT NULL COMMENT '字典编号',                        
          `dictname` varchar(50) DEFAULT NULL COMMENT '字典名称',                   
          `remark` varchar(200) DEFAULT NULL COMMENT '字典描述',                    
          `updatetime` timestamp NULL DEFAULT NULL COMMENT '更新时间',              
          PRIMARY KEY (`dictid`)                                                        
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='字典表'; 
	
CREATE TABLE `pda_privilege` (                                                                     
                 `privilegeId` int(11) NOT NULL AUTO_INCREMENT COMMENT '权限ID',                                
                 `privilegeName` varchar(45) COLLATE utf8_bin NOT NULL COMMENT '权限名称',                    
                 `privilegecode` varchar(2) COLLATE utf8_bin NOT NULL COMMENT '权限编码',                     
                 PRIMARY KEY (`privilegeId`),                                                                     
                 UNIQUE KEY `privilegeId_UNIQUE` (`privilegeId`),                                                 
                 UNIQUE KEY `privilegecode_UNIQUE` (`privilegecode`),                                             
                 UNIQUE KEY `privilegeName_UNIQUE` (`privilegeName`)                                              
               ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_bin COMMENT='PDA权限列表';
			   
CREATE TABLE `role` (                                                                        
          `roleid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色id',                               
          `rolename` varchar(45) COLLATE utf8_bin DEFAULT NULL COMMENT '角色名',                  
          `tenantid` int(11) NOT NULL,                                                               
          PRIMARY KEY (`roleid`),                                                                    
          UNIQUE KEY `rolename_UNIQUE` (`rolename`)                                                  
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_bin COMMENT='角色表';
		
CREATE TABLE `roleprivilege` (                                                                           
                 `roleprivilegeid` int(11) NOT NULL AUTO_INCREMENT COMMENT '角色权限主键',                        
                 `roleid` int(11) DEFAULT NULL COMMENT '角色ID',                                                      
                 `privilegeid` int(11) DEFAULT NULL COMMENT '权限ID',                                                 
                 `accessable` tinyint(1) DEFAULT NULL COMMENT '是否有权限，1代表有权限，0代表无权限',  
                 PRIMARY KEY (`roleprivilegeid`)                                                                        
               ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_bin COMMENT='角色权限';
			   
CREATE TABLE `rule` (                                                                                             
          `ruleid` int(11) NOT NULL AUTO_INCREMENT,                                                                       
          `tenantid` int(11) DEFAULT NULL COMMENT '租户ID',                                                             
          `ruletype` tinyint(1) DEFAULT NULL COMMENT '0:运单\n1:子单\n2:袋号\n3:操作员\n4:目的地\n5:网点',  
          `maxlen` int(2) DEFAULT NULL COMMENT '最大长度',                                                            
          `minlen` int(2) DEFAULT NULL COMMENT '最小长度',                                                            
          `prefix` varchar(5) DEFAULT NULL COMMENT '前缀',                                                              
          `surfix` varchar(5) DEFAULT NULL COMMENT '后缀',                                                              
          `checksum` int(1) DEFAULT NULL COMMENT '校验位',                                                             
          `expression` varchar(100) DEFAULT NULL COMMENT '表达式',                                                     
          PRIMARY KEY (`ruleid`)                                                                                          
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;
		
CREATE TABLE `site` (                                                               
          `siteid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',      
          `tenantid` int(11) NOT NULL COMMENT '公司编号',                               
          `sitecode` varchar(30) NOT NULL COMMENT '网点编号',                           
          `sitename` varchar(60) DEFAULT NULL COMMENT '网点名称 ',                      
          `province` varchar(30) DEFAULT NULL COMMENT '省',                                
          `city` varchar(30) DEFAULT NULL COMMENT '城市',                                 
          `deliveryresion` text COMMENT '派送区域',                                     
          `principal` varchar(20) DEFAULT NULL COMMENT '网点负责人',                   
          `phoneno` varchar(100) DEFAULT NULL COMMENT '联系电话',                       
          `address` varchar(60) DEFAULT NULL COMMENT '网点地址',                        
          `remark` varchar(200) DEFAULT NULL COMMENT '备注',                              
          `status` tinyint(1) DEFAULT NULL COMMENT '网点状态',                          
          `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',            
          `parentsitecode` varchar(14) DEFAULT NULL COMMENT '所属网点编号',           
          PRIMARY KEY (`siteid`)                                                            
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='网点信息表' ;
		
CREATE TABLE `tenant` (                                                                                           
          `tenantid` int(11) NOT NULL AUTO_INCREMENT COMMENT '公司编号',                                              
          `tenantname` varchar(60) DEFAULT NULL COMMENT '公司名称 ',                                                  
          `address` varchar(60) DEFAULT NULL COMMENT '注册地址 ',                                                     
          `startdate` timestamp NULL DEFAULT NULL COMMENT '开始合作日期',                                           
          `enddate` timestamp NULL DEFAULT NULL COMMENT '终止合作日期',                                             
          `status` tinyint(1) DEFAULT NULL COMMENT '合作状态\n0:可用\n1：不可用',                               
          `appversion` int(3) NOT NULL DEFAULT '0' COMMENT 'App版本信息',                                             
          `applink` varchar(100) NOT NULL COMMENT 'App升级版本地址',                                                
          `expresstraceurl` varchar(100) DEFAULT NULL COMMENT '快件跟踪web service地址',                            
          `username` varchar(15) DEFAULT NULL COMMENT '租户超级用户名',                                            
          `password` varchar(32) DEFAULT NULL COMMENT '租户超级用户密码',                                         
          `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',                                          
          `managedevice` tinyint(1) DEFAULT NULL COMMENT '1: 租户可以管理设备\n2：租户不可以管理设备',  
          `ruleversion` int(3) DEFAULT '0' COMMENT '运单规则版本号',                                               
          `interfacetype` char(3) DEFAULT NULL COMMENT '接口类型：\nK8\nE3\n',                                       
          `proviceversion` int(3) DEFAULT '0' COMMENT '省市记录版本号',                                            
          `email` varchar(100) DEFAULT NULL COMMENT '邮箱地址',                                                       
          PRIMARY KEY (`tenantid`)                                                                                        
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='公司(租户)信息表（服）' ;
		
CREATE TABLE `tenant_privilege` 
           (                                                                    
            `tenantPrivilegeId` int(11) NOT NULL AUTO_INCREMENT,                                               
            `tenantId` int(11) NOT NULL COMMENT '租户ID',                                                    
            `privilegeId` int(2) NOT NULL COMMENT '权限ID',                                                  
            `accessable` tinyint(1) NOT NULL COMMENT '是否有权限，1代表有权限，0代表无权限',  
             PRIMARY KEY (`tenantPrivilegeId`)                                                                  
            ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COLLATE=utf8_bin COMMENT='租户权限表';
				  			 
CREATE TABLE `user` (                                                                      
          `userid` int(11) NOT NULL AUTO_INCREMENT COMMENT '自增长的唯一主键',             
          `tenantid` int(11) NOT NULL COMMENT '公司编号',                                      
          `usercode` varchar(15) NOT NULL COMMENT '用户编号',                                  
          `username` varchar(20) DEFAULT NULL COMMENT '姓名',                                    
          `sitecode` varchar(14) DEFAULT NULL COMMENT '所属网点编号',                        
          `phoneno` varchar(11) DEFAULT NULL COMMENT '手机',                                     
          `email` varchar(50) DEFAULT NULL COMMENT '邮箱',                                       
          `password` varchar(100) DEFAULT NULL COMMENT '密码',                                   
          `status` tinyint(1) DEFAULT NULL COMMENT '用户状态',                                 
          `updatetime` timestamp NULL DEFAULT NULL COMMENT '最后更新时间',                   
          `pushAccount` varchar(20) DEFAULT NULL COMMENT 'APP推送云服务的唯一值',         
          `rolename` varchar(40) DEFAULT NULL COMMENT '角色,如果空代表没有任何权限',  
          `updated` tinyint(1) DEFAULT NULL COMMENT '该记录是否可更新',                    
          PRIMARY KEY (`userid`)                                                                   
        ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='用户信息表';           
 
 CREATE TABLE `collectbill` (                                                                                            
               `collectbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '揽件表主键',                                            
               `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                   
               `billcode` varchar(25) NOT NULL COMMENT '运单号码',                                                               
               `operationdate` varchar(8) DEFAULT NULL COMMENT '操作日期',                                                       
               `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                           
               `staffcode` varchar(25) DEFAULT NULL COMMENT '业务员编号',                                                       
               `collectdate` varchar(14) DEFAULT NULL COMMENT '揽收时间',                                                        
               `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                 
               `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',                                                 
               `customercode` varchar(14) DEFAULT NULL COMMENT '客户编号 ',                                                      
               `weight` double DEFAULT NULL COMMENT '重量',                                                                        
               `quantity` double DEFAULT NULL COMMENT '件数',                                                                      
               `paymentterm` varchar(2) DEFAULT NULL COMMENT '付款方式 ',                                                        
               `paymenttype` varchar(2) DEFAULT NULL COMMENT '支付方式 ',                                                        
               `freight` double DEFAULT NULL COMMENT '运费',                                                                       
               `agencyfund` double DEFAULT NULL COMMENT '代收款',                                                                 
               `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',                                                             
               `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类别',                                                           
               `servicemode` varchar(2) DEFAULT NULL COMMENT '服务方式 ',                                                        
               `returnno` varchar(25) DEFAULT NULL COMMENT '回单号码 ',                                                          
               `assessment` double DEFAULT NULL COMMENT '物品估价',                                                              
               `insurancefee` double DEFAULT NULL COMMENT '保价费 ',                                                              
               `messagenotice` varchar(11) DEFAULT NULL COMMENT '短信通知',                                                      
               `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',                                                             
               `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',  
               `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                
               PRIMARY KEY (`collectbillid`)                                                                                         
             ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='揽件录单表';

CREATE TABLE `collectbill_error` (                                                                                      
                     `collectbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '揽件表主键',                                            
                     `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                   
                     `billcode` varchar(25) NOT NULL COMMENT '运单号码',                                                               
                     `operationdate` varchar(8) DEFAULT NULL COMMENT '操作日期',                                                       
                     `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                           
                     `staffcode` varchar(25) DEFAULT NULL COMMENT '业务员编号',                                                       
                     `collectdate` varchar(14) DEFAULT NULL COMMENT '揽收时间',                                                        
                     `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                 
                     `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',                                                 
                     `customercode` varchar(14) DEFAULT NULL COMMENT '客户编号 ',                                                      
                     `weight` double DEFAULT NULL COMMENT '重量',                                                                        
                     `quantity` double DEFAULT NULL COMMENT '件数',                                                                      
                     `paymentterm` varchar(2) DEFAULT NULL COMMENT '付款方式 ',                                                        
                     `paymenttype` varchar(2) DEFAULT NULL COMMENT '支付方式 ',                                                        
                     `freight` double DEFAULT NULL COMMENT '运费',                                                                       
                     `agencyfund` double DEFAULT NULL COMMENT '代收款',                                                                 
                     `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',                                                             
                     `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类别',                                                           
                     `servicemode` varchar(2) DEFAULT NULL COMMENT '服务方式 ',                                                        
                     `returnno` varchar(25) DEFAULT NULL COMMENT '回单号码 ',                                                          
                     `assessment` double DEFAULT NULL COMMENT '物品估价',                                                              
                     `insurancefee` double DEFAULT NULL COMMENT '保价费 ',                                                              
                     `messagenotice` varchar(11) DEFAULT NULL COMMENT '短信通知',                                                      
                     `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',                                                             
                     `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',  
                     `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                
                     `customertel` varchar(60) DEFAULT NULL,                                                                               
                     PRIMARY KEY (`collectbillid`)                                                                                         
                   ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='揽件录单表';
				   
CREATE TABLE `collectbill_history` (                                                                                    
                       `collectbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '揽件表主键',                                            
                       `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                   
                       `billcode` varchar(25) NOT NULL COMMENT '运单号码',                                                               
                       `operationdate` varchar(8) DEFAULT NULL COMMENT '操作日期',                                                       
                       `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                           
                       `staffcode` varchar(25) DEFAULT NULL COMMENT '业务员编号',                                                       
                       `collectdate` varchar(14) DEFAULT NULL COMMENT '揽收时间',                                                        
                       `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                 
                       `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',                                                 
                       `customercode` varchar(14) DEFAULT NULL COMMENT '客户编号 ',                                                      
                       `weight` double DEFAULT NULL COMMENT '重量',                                                                        
                       `quantity` double DEFAULT NULL COMMENT '件数',                                                                      
                       `paymentterm` varchar(2) DEFAULT NULL COMMENT '付款方式 ',                                                        
                       `paymenttype` varchar(2) DEFAULT NULL COMMENT '支付方式 ',                                                        
                       `freight` double DEFAULT NULL COMMENT '运费',                                                                       
                       `agencyfund` double DEFAULT NULL COMMENT '代收款',                                                                 
                       `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',                                                             
                       `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类别',                                                           
                       `servicemode` varchar(2) DEFAULT NULL COMMENT '服务方式 ',                                                        
                       `returnno` varchar(25) DEFAULT NULL COMMENT '回单号码 ',                                                          
                       `assessment` double DEFAULT NULL COMMENT '物品估价',                                                              
                       `insurancefee` double DEFAULT NULL COMMENT '保价费 ',                                                              
                       `messagenotice` varchar(11) DEFAULT NULL COMMENT '短信通知',                                                      
                       `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',                                                             
                       `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',  
                       `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                
                       `customertel` varchar(60) DEFAULT NULL,                                                                               
                       PRIMARY KEY (`collectbillid`)                                                                                         
                     ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='揽件录单表';	

CREATE TABLE `signbill` (                                                                                                  
            `signbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '签收扫描表主键',                                            
            `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                      
            `billcode` varchar(25) NOT NULL COMMENT '运单条码',                                                                  
            `signname` varchar(20) DEFAULT NULL COMMENT '签收人',                                                                 
            `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                              
            `staffcode` varchar(14) DEFAULT NULL COMMENT '业务员编号',                                                          
            `createdate` varchar(14) DEFAULT NULL COMMENT '签收时间',                                                            
            `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                    
            `photograph` varchar(2) DEFAULT NULL COMMENT '扫描类型',                                                             
            `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错；',  
            `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                   
            PRIMARY KEY (`signbillid`)                                                                                               
          ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='签收扫描表';
		  
CREATE TABLE `signbill_error` (                                                                                            
                  `signbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '签收扫描表主键',                                            
                  `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                      
                  `billcode` varchar(25) NOT NULL COMMENT '运单条码',                                                                  
                  `signname` varchar(20) DEFAULT NULL COMMENT '签收人',                                                                 
                  `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                              
                  `staffcode` varchar(14) DEFAULT NULL COMMENT '业务员编号',                                                          
                  `createdate` varchar(14) DEFAULT NULL COMMENT '签收时间',                                                            
                  `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                    
                  `photograph` varchar(2) DEFAULT NULL COMMENT '扫描类型',                                                             
                  `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错；',  
                  `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                   
                  PRIMARY KEY (`signbillid`)                                                                                               
                ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='签收扫描表';	
				
CREATE TABLE `signbill_history` (                                                                                          
                    `signbillid` int(11) NOT NULL AUTO_INCREMENT COMMENT '签收扫描表主键',                                            
                    `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                      
                    `billcode` varchar(25) NOT NULL COMMENT '运单条码',                                                                  
                    `signname` varchar(20) DEFAULT NULL COMMENT '签收人',                                                                 
                    `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                              
                    `staffcode` varchar(14) DEFAULT NULL COMMENT '业务员编号',                                                          
                    `createdate` varchar(14) DEFAULT NULL COMMENT '签收时间',                                                            
                    `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                    
                    `photograph` varchar(2) DEFAULT NULL COMMENT '扫描类型',                                                             
                    `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错；',  
                    `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                   
                    PRIMARY KEY (`signbillid`)                                                                                               
                  ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='签收扫描表';			

CREATE TABLE `transitbill` (                                                                                                                                                                                                                                                                                                                                                                      
               `transitbillId` int(11) NOT NULL AUTO_INCREMENT COMMENT '扫描流水号',                                                                                                                                                                                                                                                                                                                      
               `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                                                                                                                                                                                                                                                                                             
               `operationdate` varchar(14) DEFAULT NULL COMMENT '操作日期',                                                                                                                                                                                                                                                                                                                                
               `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                                                                                                                                                                                                                                                                                                     
               `siteoperator` varchar(14) DEFAULT NULL COMMENT '业务员编号',                                                                                                                                                                                                                                                                                                                              
               `scandate` varchar(14) DEFAULT NULL COMMENT '扫描时间',                                                                                                                                                                                                                                                                                                                                     
               `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                                                                                                                                                                                                                                                                                           
               `scantype` varchar(2) DEFAULT NULL COMMENT '扫描类型\n01:收件扫描\n02:发件扫描\n03:到件扫描\n04:派件扫描\n05:装袋扫描\n06:拆袋扫描\n07：问题件扫描\n08：货件留仓扫描\n10：一票多件扫描\n11：到件确认扫描\n12：发件确认扫描\n13：退件发件扫描\n14：退件到件扫描\n15：货单发件扫描\n16：货件到件扫描',  
               `preornextstation` varchar(14) DEFAULT NULL COMMENT '上一站或下一站',                                                                                                                                                                                                                                                                                                                    
               `billcode` varchar(25) DEFAULT NULL COMMENT '运单条码',                                                                                                                                                                                                                                                                                                                                     
               `transitmode` double DEFAULT NULL COMMENT '运输方式',                                                                                                                                                                                                                                                                                                                                       
               `classtype` varchar(2) DEFAULT NULL COMMENT '班次',                                                                                                                                                                                                                                                                                                                                           
               `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',                                                                                                                                                                                                                                                                                                                           
               `weight` double DEFAULT NULL COMMENT '重量',                                                                                                                                                                                                                                                                                                                                                  
               `quantity` double DEFAULT NULL COMMENT '件数',                                                                                                                                                                                                                                                                                                                                                
               `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类型',                                                                                                                                                                                                                                                                                                                                     
               `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',                                                                                                                                                                                                                                                                                                                                       
               `agencyfund` varchar(11) DEFAULT NULL COMMENT '收款人',                                                                                                                                                                                                                                                                                                                                      
               `orderreceipt` varchar(1) DEFAULT NULL COMMENT '货单标识',                                                                                                                                                                                                                                                                                                                                  
               `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                                                                                                                                                                                                                                                                                          
               `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',                                                                                                                                                                                                                                                                                                                                       
               `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',                                                                                                                                                                                                                                                                            
               PRIMARY KEY (`transitbillId`),                                                                                                                                                                                                                                                                                                                                                                  
               KEY `transitbillindex` (`tenantid`,`scantype`,`billcode`,`scandate`,`siteoperator`)                                                                                                                                                                                                                                                                                                             
             ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='扫描表';

CREATE TABLE `transitbill_error` (                                                                                                                                                                                                                                                                                                                                                                
                     `transitbillId` int(11) NOT NULL AUTO_INCREMENT COMMENT '扫描流水号',                                                                                                                                                                                                                                                                                                                      
                     `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                                                                                                                                                                                                                                                                                             
                     `operationdate` varchar(14) DEFAULT NULL COMMENT '操作日期',                                                                                                                                                                                                                                                                                                                                
                     `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                                                                                                                                                                                                                                                                                                     
                     `siteoperator` varchar(14) DEFAULT NULL COMMENT '业务员编号',                                                                                                                                                                                                                                                                                                                              
                     `scandate` varchar(14) DEFAULT NULL COMMENT '扫描时间',                                                                                                                                                                                                                                                                                                                                     
                     `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                                                                                                                                                                                                                                                                                           
                     `scantype` varchar(2) DEFAULT NULL COMMENT '扫描类型\n01:收件扫描\n02:发件扫描\n03:到件扫描\n04:派件扫描\n05:装袋扫描\n06:拆袋扫描\n07：问题件扫描\n08：货件留仓扫描\n10：一票多件扫描\n11：到件确认扫描\n12：发件确认扫描\n13：退件发件扫描\n14：退件到件扫描\n15：货单发件扫描\n16：货件到件扫描',  
                     `preornextstation` varchar(14) DEFAULT NULL COMMENT '上一站或下一站',                                                                                                                                                                                                                                                                                                                    
                     `billcode` varchar(25) DEFAULT NULL COMMENT '运单条码',                                                                                                                                                                                                                                                                                                                                     
                     `transitmode` double DEFAULT NULL COMMENT '运输方式',                                                                                                                                                                                                                                                                                                                                       
                     `classtype` varchar(2) DEFAULT NULL COMMENT '班次',                                                                                                                                                                                                                                                                                                                                           
                     `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',                                                                                                                                                                                                                                                                                                                           
                     `weight` double DEFAULT NULL COMMENT '重量',                                                                                                                                                                                                                                                                                                                                                  
                     `quantity` double DEFAULT NULL COMMENT '件数',                                                                                                                                                                                                                                                                                                                                                
                     `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类型',                                                                                                                                                                                                                                                                                                                                     
                     `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',                                                                                                                                                                                                                                                                                                                                       
                     `agencyfund` varchar(11) DEFAULT NULL COMMENT '收款人',                                                                                                                                                                                                                                                                                                                                      
                     `orderreceipt` varchar(1) DEFAULT NULL COMMENT '货单标识',                                                                                                                                                                                                                                                                                                                                  
                     `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                                                                                                                                                                                                                                                                                          
                     `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',                                                                                                                                                                                                                                                                                                                                       
                     `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',                                                                                                                                                                                                                                                                            
                     PRIMARY KEY (`transitbillId`),                                                                                                                                                                                                                                                                                                                                                                  
                     KEY `transitbillindex` (`tenantid`,`scantype`,`billcode`,`scandate`,`siteoperator`)                                                                                                                                                                                                                                                                                                             
                   ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='扫描表' ;
				   
CREATE TABLE `transitbill_history` (                                                                                                                                                                                                                                                                                                                                                              
                       `transitbillId` int(11) NOT NULL AUTO_INCREMENT COMMENT '扫描流水号',                                                                                                                                                                                                                                                                                                                      
                       `tenantid` int(11) NOT NULL COMMENT '公司编号',                                                                                                                                                                                                                                                                                                                                             
                       `operationdate` varchar(14) DEFAULT NULL COMMENT '操作日期',                                                                                                                                                                                                                                                                                                                                
                       `sitecode` varchar(14) DEFAULT NULL COMMENT '网点编号',                                                                                                                                                                                                                                                                                                                                     
                       `siteoperator` varchar(14) DEFAULT NULL COMMENT '业务员编号',                                                                                                                                                                                                                                                                                                                              
                       `scandate` varchar(14) DEFAULT NULL COMMENT '扫描时间',                                                                                                                                                                                                                                                                                                                                     
                       `deviceno` varchar(20) DEFAULT NULL COMMENT 'SN码 ',                                                                                                                                                                                                                                                                                                                                           
                       `scantype` varchar(2) DEFAULT NULL COMMENT '扫描类型\n01:收件扫描\n02:发件扫描\n03:到件扫描\n04:派件扫描\n05:装袋扫描\n06:拆袋扫描\n07：问题件扫描\n08：货件留仓扫描\n10：一票多件扫描\n11：到件确认扫描\n12：发件确认扫描\n13：退件发件扫描\n14：退件到件扫描\n15：货单发件扫描\n16：货件到件扫描',  
                       `preornextstation` varchar(14) DEFAULT NULL COMMENT '上一站或下一站',                                                                                                                                                                                                                                                                                                                    
                       `billcode` varchar(25) DEFAULT NULL COMMENT '运单条码',                                                                                                                                                                                                                                                                                                                                     
                       `transitmode` double DEFAULT NULL COMMENT '运输方式',                                                                                                                                                                                                                                                                                                                                       
                       `classtype` varchar(2) DEFAULT NULL COMMENT '班次',                                                                                                                                                                                                                                                                                                                                           
                       `destinationcode` varchar(14) DEFAULT NULL COMMENT '目的地编号',                                                                                                                                                                                                                                                                                                                           
                       `weight` double DEFAULT NULL COMMENT '重量',                                                                                                                                                                                                                                                                                                                                                  
                       `quantity` double DEFAULT NULL COMMENT '件数',                                                                                                                                                                                                                                                                                                                                                
                       `goodstype` varchar(2) DEFAULT NULL COMMENT '物品类型',                                                                                                                                                                                                                                                                                                                                     
                       `emstype` varchar(2) DEFAULT NULL COMMENT '快件类型',                                                                                                                                                                                                                                                                                                                                       
                       `agencyfund` varchar(11) DEFAULT NULL COMMENT '收款人',                                                                                                                                                                                                                                                                                                                                      
                       `orderreceipt` varchar(1) DEFAULT NULL COMMENT '货单标识',                                                                                                                                                                                                                                                                                                                                  
                       `comments` varchar(100) DEFAULT NULL COMMENT '备注',                                                                                                                                                                                                                                                                                                                                          
                       `photograph` tinyint(4) DEFAULT NULL COMMENT '已拍照',                                                                                                                                                                                                                                                                                                                                       
                       `status` tinyint(4) DEFAULT NULL COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错',                                                                                                                                                                                                                                                                            
                       PRIMARY KEY (`transitbillId`),                                                                                                                                                                                                                                                                                                                                                                  
                       KEY `transitbillindex` (`tenantid`,`scantype`,`billcode`,`scandate`,`siteoperator`)                                                                                                                                                                                                                                                                                                             
                     ) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='扫描表'; 		

ALTER TABLE `transitbill`  CHANGE `status` `status` TINYINT(4) DEFAULT 0  NULL   COMMENT '上传状态如下：\n0：未上传；\n1：已上传\n2：上传出错';					 
ALTER TABLE `transitbill`  CHANGE `preornextstation` `preornextstation` VARCHAR(14) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT '上一站或者下一站或者袋号';