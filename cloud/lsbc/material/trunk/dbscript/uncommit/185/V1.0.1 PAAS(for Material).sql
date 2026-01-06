use cl_paas;


-- ############################################物料维护页面必填项维护#######################################################
UPDATE cl_paas.bo_bizfieldmeta SET required = 1 WHERE bocode = 'mat_materialmaintain' AND fieldcode = 'materialTypeId' AND fieldtype = 0;

UPDATE cl_paas.bo_bizfieldmeta SET required = 1 WHERE bocode = 'mat_materialmaintain' AND fieldcode = 'perPackNum' AND fieldtype = 0;

UPDATE cl_paas.bo_bizfieldmeta SET required = 1 WHERE bocode = 'mat_materialmaintain' AND fieldcode = 'purchasePrice' AND fieldtype = 0;

UPDATE cl_paas.bo_bizfieldmeta SET required = 1 WHERE bocode = 'mat_materialmaintain' AND fieldcode = 'sellPrice' AND fieldtype = 0;