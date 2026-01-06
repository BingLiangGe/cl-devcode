UPDATE `cl_paas`.`pub_reporttemplate`
    SET templatexml = (
        SELECT templatexml FROM (
            SELECT * FROM `cl_paas`.`pub_reporttemplate` WHERE tenantid = 50 and tempaltename = '柜台到件扫描'
        ) xx
    )WHERE tenantid = 58 and  tempaltename = '柜台到件扫描';