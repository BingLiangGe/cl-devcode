-- 修改DBMS中费用类型业务环节字段dataset数据集
UPDATE cl_paas.bo_bizfieldmeta SET lookupsource='dsDbmsStage' WHERE productcode='DBMS' AND bocode='d_pub_fee' AND fieldcode='stage';