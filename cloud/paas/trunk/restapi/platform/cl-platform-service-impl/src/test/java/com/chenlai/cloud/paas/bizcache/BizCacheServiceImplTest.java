/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.chenlai.cloud.paas.bizcache.service.IBizCacheService;

/**
 * 业务数据缓存服务类单元测试
 * 
 * @author gavinzhou
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForPAASTest.xml" })
public class BizCacheServiceImplTest extends AbstractTransactionalJUnit4SpringContextTests {

	@Resource
	private IBizCacheService bizCacheService;

	public void testSaveServerCacheDate() {

	}

	@Test
	public void testGetServerCacheDate() {

	}
}
