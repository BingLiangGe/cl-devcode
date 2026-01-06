
-- V 1.4.1.0----------------------------------------------------------------------------------------------

-- 费用类型脚本调整---------------------------------------------------------------------------------------
UPDATE cl_paas.bo_bizfieldmeta SET fieldname = '手续费名称', editcontrol = 'DBSelect', lookupsource = 'dsServicefee' WHERE bocode = 'pub_servicefee' AND fieldcode = 'feeCode' ; 
UPDATE cl_paas.bo_bizfieldmeta SET required = 0, visible = 0, editcontrol = 'DBText', lookupsource = null WHERE bocode = 'pub_servicefee' AND fieldcode = 'feeName' ; 
DELETE FROM cl_paas.bo_bizfieldmeta WHERE bocode = 'pub_servicefee' AND fieldcode = 'feeName' AND fieldtype = 1 ; 
UPDATE cl_paas.bo_bizfieldmeta SET queryoperator = null WHERE bocode = 'pub_servicefee' AND fieldcode = 'feeCode' AND fieldtype = 1;

------------------------------------------------------------------------------------------------------------------------------------------------