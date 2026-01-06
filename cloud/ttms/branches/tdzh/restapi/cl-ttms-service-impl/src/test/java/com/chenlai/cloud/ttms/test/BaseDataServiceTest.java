/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.test;

import javax.annotation.Resource;

import org.junit.Test;

import com.chenlai.cloud.ttms.basedata.service.IBaseDataService;

/**
 * 基础资料测试类
 * 
 * @author summer.wu
 */
public class BaseDataServiceTest extends BaseTTMSContextTests {
	@Resource
	private IBaseDataService baseDataService;

	@Test
	public void testlogin() {
		String result = baseDataService.loginVerify("G1", "PDA001", "12345", "");
		System.out.println(result);
	}

	@Test
	public void testSniceProvincesBaseInfo() {
		String result = baseDataService.sniceProvincesBaseInfo("3B2E98B0DFCA192AD870B2F4DC96E01E1242F276010BB3DF");
		System.out.println(result);
	}

}
