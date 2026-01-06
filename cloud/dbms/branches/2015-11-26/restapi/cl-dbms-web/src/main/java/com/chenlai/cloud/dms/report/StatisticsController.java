/*
ror * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 报表统计控制层
 * 
 * @author infi.wang 2015-09-25
 */

@RestController
@RequestMapping("/report/statistics")
public class StatisticsController {
	private Logger log = LoggerFactory.getLogger(StatisticsController.class);

}
