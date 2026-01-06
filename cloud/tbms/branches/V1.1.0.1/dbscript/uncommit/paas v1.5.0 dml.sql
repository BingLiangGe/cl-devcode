use `cl_paas`;

-- 删除用户的编辑权限
DELETE FROM cl_paas.auth_permission WHERE bocode = 'pub_user' AND actioncode = 'edit';

-- “欢迎页面”控制由原来sys_product表中的mainpage字段来控制改由现在的ui_menu表来控制，通过菜单默认打开功能实现。

insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) values('DBMS','0','首页',NULL,NULL,'/dbms/view/common/welcome.html','d-logo',NULL,NULL,'0','1','1');
insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) values('DTMS','0','首页',NULL,NULL,'welcome.html','t-logo',NULL,NULL,'0','1','1');
insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) values('EMS','0','首页',NULL,NULL,'welcome.html','t-logo',NULL,NULL,'0','1','1');
insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) values('TMS','0','首页',NULL,NULL,'/tbms/view/common/welcome.html','t-logo',NULL,NULL,'0','1','1');
insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) values('WMS','0','首页',NULL,NULL,'/wbms/view/common/welcome.html','w-logo',NULL,NULL,'0','1','1');

