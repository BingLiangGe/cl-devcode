use cl_paas;


-- ª÷∏¥ø‚¥Ê≤È—Ø»®œﬁ---------------------------------------------------------------------
insert into cl_paas.auth_permission(tenantid,ownertype,owner,productcode,bocode,actioncode,state)
select a.tenantid,a.ownertype,a.owner,a.productcode,'st_stock','sender_query',a.state 
from cl_paas.auth_permission a 
where a.productcode='TMS' and a.bocode='wb_waybill'
union
select a.tenantid,a.ownertype,a.owner,a.productcode,'st_stock','receiver_query',a.state 
from cl_paas.auth_permission a 
where a.productcode='TMS' and a.bocode='wb_waybill';