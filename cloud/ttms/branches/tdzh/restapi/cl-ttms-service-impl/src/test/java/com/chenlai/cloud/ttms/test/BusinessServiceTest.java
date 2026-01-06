/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.test;

import javax.annotation.Resource;

import org.junit.Test;

import com.chenlai.cloud.ttms.business.service.IBusinessService;

/**
 * 业务逻辑测试类
 * 
 * @author summer.wu
 */
public class BusinessServiceTest extends BaseTTMSContextTests {
	@Resource
	private IBusinessService businessService;

	@Test
	public void testSniceRecordProblems() {
		String JSONstr = "{\"data\":[{\"p1\":\"2000000001\",\"p2\":\"GZHQ\",\"p3\":\"GZHQ\",\"p4\":\"Admin\",\"p5\":\"2015-11-01 15:21:31\",\"p6\":\"问题件补充描述\",\"p7\":\"备注2\"}]}";
		String result = businessService.sniceRecordProblems(JSONstr, "3B2E98B0DFCA192A339FD180D6A764D2198B5CA1A794E046");
		System.out.println(result);
	}

	@Test
	public void testSniceRecordSegmentSign() {
		String JSONstr = "{\"data\":[{\"p1\": \"2000000001\",\"p2\": \"10\",\"p3\": \"GZHQ\",\"p4\": \"Admin\",\"p5\": \"2015-11-01 15:21:31\",\"p6\": \"签收人\"}]}";
		String result = businessService.sniceRecordSegmentSign(JSONstr, "3B2E98B0DFCA192A339FD180D6A764D2198B5CA1A794E046");
		System.out.println(result);
	}

	@Test
	public void testSniceEstimateCost() {
		String result = businessService.sniceEstimateCost("020013", "020018", "1", "1", "100", "10",
				"3B2E98B0DFCA192A339FD180D6A764D2198B5CA1A794E046");
		System.out.println(result);
	}

	@Test
	public void testSniceReportList() {
		// String result = businessService.sniceReportList("1", "GZHQ", "admin", "G1-GZZXZB-15A170003", "",
		// "3B2E98B0DFCA192A5609C539AA1C8AC4134554ECB7D2B735");
		// String result = businessService.sniceReportList("2", "GZHQ", "admin", "", "", "3B2E98B0DFCA192A969736273DAADBBD300E720C4A6E9FB2");
		// String result = businessService.sniceReportList("3", "GZHQ", "admin", "G1-GZZXZB-15A170003", "0101",
		// "3B2E98B0DFCA192A977B39DF5E6458D55243E9876D97C6CC");
		// String result = businessService.sniceReportList("4", "GZHQ", "admin", "", "", "3B2E98B0DFCA192A5609C539AA1C8AC4134554ECB7D2B735");
		String result = businessService.sniceReportList("5", "010100", "admin", "", "", "3B2E98B0DFCA192AD870B2F4DC96E01E1242F276010BB3DF");
		System.out.println(result);
	}
}
