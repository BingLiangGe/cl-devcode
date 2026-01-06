/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.chenlai.cloud.paas.bizcache.service.IBizCacheService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;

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
		try {
			bizCacheService.saveServerCacheDate(1005, "PAAS", "pub_branch");
		} catch (NullPointerException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testGetServerCacheDate() {
		try {
			List<DynamicEntity> list = bizCacheService.getServerCacheDate(3, "DBMS", "pub_branch", DynamicEntity.class);
			System.out.println("数据条数：" + list.size());
		} catch (NullPointerException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
