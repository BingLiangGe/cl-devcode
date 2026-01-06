

/* 
BUG ID: 1628，解决用户授权页面权限列表显示所有的权限项的问题
*/
DELETE FROM 
cl_tms.auth_permission
WHERE bocode IN (SELECT bocode FROM cl_tms.ui_menu WHERE menuname IN ('缓存配置管理','菜单管理','业务对象定制',
'租户管理','租户图标管理','打印设置','打印设置修改','支付方式','结算类型','计费方式'))
AND ownertype=1 AND owner NOT IN (SELECT userid FROM pub_user WHERE usercode='cladmin');
-- ---------------------------------------------------------------------------------------------------------------


/* 
BUG ID: 1630，解决PDA管理页面打开500异常的问题 ，无SQL脚本
*/


/* 
TASK ID: 565，
Description: 一期功能优化，修复了TBMS边界值的有关问题 
from: summer.wu
SQL:----------Summer-SQL-start----------
*/
-- 租户ID为0
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[A-Za-z0-9]+$/', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[0-9\\(\\),/|\\-]{0,45}$/', `regularmessage`='电话格式不正确' WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为43
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=43 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=43 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[A-Za-z0-9]+$/', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=43 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[0-9\\(\\),/|\\-]{0,45}$/', `regularmessage`='电话格式不正确' WHERE  `tenantid`=43 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为46
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=46 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=46 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[A-Za-z0-9]+$/', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=46 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[0-9\\(\\),/|\\-]{0,45}$/', `regularmessage`='电话格式不正确' WHERE  `tenantid`=46 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为47
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=47 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=47 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[A-Za-z0-9]+$/', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=47 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
	UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='/^[0-9\\(\\),/|\\-]{0,45}$/', `regularmessage`='电话格式不正确' WHERE  `tenantid`=47 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;
-- ----------Summer-SQL-end-----------


/* 
BUG ID: 空。  Task ID:空   PDA权限菜单修复
*/
UPDATE cl_tms.ui_menu SET url='/ttms/view/pdaprivilege/pdarole.html',remark='修改之前的地址：../permission/role.html'
WHERE productcode='TBMS' AND menuname='角色管理';

UPDATE cl_tms.ui_menu SET url='/ttms/view/pdaprivilege/pdastaff.html',remark='修改之前的地址：../permission/userauth.html'
WHERE productcode='TBMS' AND menuname='用户授权';
-- -------------------------------------


/* 
*
*/


-- -------------------------------------