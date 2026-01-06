package com.chenlai.cloud.paas.bizcache;

import static org.junit.Assert.assertEquals;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.chenlai.cloud.paas.bizcache.service.ICacheConfigService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForPAASTest.xml" })
public class CacheConfigTest extends AbstractTransactionalJUnit4SpringContextTests {
	@Resource
	private ICacheConfigService cacheConfigService;

	@Test
	public void testExists() {
		// 测试检查是否存在
		boolean result = cacheConfigService.exists("pub_fee");
		assertEquals(true, result);
	}
}