DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '装箱打印');
DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '发货打印');
DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '入库订单打印');
DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '出库订单打印');
DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '拣货作业单打印');
DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '进销存报表打印');
DELETE FROM `cl_paas`.`pub_reporttemplatetable` WHERE reporttemplateid = (SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '上架清单报表打印');
  
DELETE FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63;  

INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','装箱打印',NULL,NULL,NULL);
INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','发货打印',NULL,NULL,NULL);
INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','入库订单打印',NULL,NULL,'2015-06-25 10:10:10');
INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','出库订单打印',NULL,NULL,'2015-06-26 13:39:08');
INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','拣货作业单打印',NULL,NULL,NULL);
INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','进销存报表打印',NULL,NULL,NULL);
INSERT INTO `cl_paas`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`) VALUES('63','上架清单报表打印',NULL,NULL,NULL);

INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '装箱打印'),'w_view_stockinorder','in_stockinorder','1');
INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '发货打印'),'w_view_packscan','packscan','1');
INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '入库订单打印'),'w_view_packscan','packscan','1');
INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '出库订单打印'),'w_view_stockoutorder','out_stockoutorder','1');
INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '拣货作业单打印'),'w_view_pickdetail','pickdetail','1');
INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '进销存报表打印'),'w_view_stocktransation','stocktransation','1');
INSERT INTO `cl_paas`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) VALUES((SELECT reporttemplateid FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 63 AND tempaltename = '上架清单报表打印'),'w_view_instockdetail','instockdetail','1');