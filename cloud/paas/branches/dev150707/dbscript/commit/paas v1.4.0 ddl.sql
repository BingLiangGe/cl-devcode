use `cl_paas`;

--  用户个性化数据存储表
CREATE TABLE `ui_userpreference` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `userid` int(11) NOT NULL COMMENT 'userId#用户ID',
  `menuid` int(11) NOT NULL COMMENT 'menuId#菜单ID',
  `preftype` int(11) NOT NULL DEFAULT '0' COMMENT 'prefType#用户偏好类型#可选值：0 - Dataset配置，1 - 界面Layout配置',
  `prefitemcode` varchar(50) NOT NULL COMMENT 'prefItemCode#用户偏好项编码#如果为0，则此处为数据集的名称，如果是1，则为ui上的元素id',
  `settings` varchar(8000) NOT NULL COMMENT 'settings#用户配置信息#配置信息为json格式，如：{name: ''yyy'',fields:[{name: ''xxx'', visible: false, disabled: true, defaultValue: 12,displayOrder: 2 , displayWidth: 12,tabIndex: 1, valueFollow: true}]}\n\n',
  PRIMARY KEY (`tenantid`,`userid`,`menuid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='用于存放用户偏好配置';
