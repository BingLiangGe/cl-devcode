CREATE TABLE `cl_paas`.`job_defination` (
  `taskid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'taskId#主键ID',
  `productcode` varchar(10) NOT NULL COMMENT 'productcode#产品代码',
  `taskname` varchar(100) NOT NULL COMMENT 'taskname#任务名称',
  `tasktype` varchar(60) NOT NULL COMMENT 'tasktype#任务类型#可选值：schedule, java, bean',
  `taskobject` varchar(100) NOT NULL COMMENT 'taskobject#任务对象，spring中bean的ID',
  `description` varchar(200) DEFAULT NULL COMMENT 'description#任务简单描述',
  `threadnum` tinyint(4) NOT NULL COMMENT 'threadnum#线程数，执行该任务需要多少个线程',
  `strategyname` varchar(60) DEFAULT NULL COMMENT 'strategyname#策略名称',
  `maxthreadgroup` tinyint(4) DEFAULT NULL COMMENT 'maxthreadgroup#单JVM最大线程组数量',
  `allmaxthreadgroup` tinyint(4) DEFAULT NULL COMMENT 'allmaxthreadgroup#所有服务器集群最大线程组数量',
  PRIMARY KEY (`taskid`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8 COMMENT='定时任务的定义，按产品分开';

CREATE TABLE `cl_paas`.`job_schedule` (
  `scheduleid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'scheduleId#主键ID',
  `taskid` int(11) NOT NULL COMMENT 'taskId#任务ID',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `starttimestr` varchar(30) DEFAULT NULL COMMENT 'starttimestr#执行开始时间',
  `endtimestr` varchar(30) DEFAULT NULL COMMENT 'endtimestr#结束时间',
  `sleeptime` double(12,0) DEFAULT NULL COMMENT 'sleeptime#每次处理完数据后休眠时间(秒)',
  `customparam` varchar(100) DEFAULT NULL COMMENT 'customparam#自定义参数',
  `status` tinyint(4) NOT NULL COMMENT 'status#任务状态，可选值：0 - 停止, 1 - 启动，2 - 失效',
  PRIMARY KEY (`scheduleid`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COMMENT='定时任务的调度配置';
