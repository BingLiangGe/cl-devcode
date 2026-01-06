
-- V 1.4.1.2---------------------------------------------------------------------------------------------
USE `cl_tms`;


-- 应客户要求，删除运单900232647的货款收、付款记录----------------------------------------------------------------
delete from cl_tms.fin_goodspaymentaccount where waybillno='900232647';
delete from cl_tms.fin_goodspaymentcollect where waybillno='900232647';
update cl_tms.wb_waybill set paymentstate='' where waybillno='900232647';



-- 初始化运单导入的字段--------------------------------------------------------------------------------------
delete from cl_tms.pub_orderimportoriginal where tenantid<>47;

insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'运单编号' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'寄件网点' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'寄件客户' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'寄件人联系电话' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'下单时间' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'目的地' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'目的网点' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'当前位置' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'运单状态' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'收件客户' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'收件联系人' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'收件人电话' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'审核状态' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'运费' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'保费' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'其他费用' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'运单备注' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'寄付金额' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'支付方式' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'到付金额' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'回付金额' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'合计金额' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'运输方式' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'送货方式' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'收货方式' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'代收货款' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'取件人' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'放货条件' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'回单号' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'回单备注' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportoriginal(`tenantid`,`customerid`,`ordertype`,`headname`) select tenantid,-1,2,'货款状态' from cl_paas.sys_tenant where tenantid<>47;



delete from cl_tms.pub_orderimportset where tenantid<>47;

insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'运单编号','waybillNo',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'寄件网点','senderBranch',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'目的地','receiverDestination',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'目的网点','receiverBranch',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'寄件客户','senderCustomer',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'寄件人联系电话','senderTel',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'收件客户','receiverCustomer',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'收件人电话','receiverTel',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'运输方式','transportTypeId',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'送货方式','shippingMethodId',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'收货方式','pickupMethodId',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'下单时间','goodsName',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'运单备注','packageTypeId',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'运费','goodsTypeId',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'收件联系人','quantity',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'下单时间','calFeeMode',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','sender',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','senderProvince',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','senderCity',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','pickupAddress',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'收件联系人','receiver',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','receiverProvince',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','receiverCity',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','receiverAddress',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'取件人','pickupUserId',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'寄付金额','prepaidAmount',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'支付方式','prepaidPayMethod',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'到付金额','collectAmount',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'回付金额','backPaidAmount',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'代收货款','goodsPayment',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'放货条件','releaseCondition',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'回单号','backBillNo',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'回单备注','backBillRemark',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'运单备注','remark',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','childBill',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','weight',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','length',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','width',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','height',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','volume',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'','goodsValue',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;
insert  into cl_tms.pub_orderimportset(`tenantid`,`customerid`,`ordertype`,`headname`,`fieldname`,`creator`,`createtime`) select tenantid,-1,2,'运费','freight',(select a.userid from cl_paas.pub_user a where a.usercode='cladmin'),'2015-09-21 14:21:06' from cl_paas.sys_tenant where tenantid<>47;