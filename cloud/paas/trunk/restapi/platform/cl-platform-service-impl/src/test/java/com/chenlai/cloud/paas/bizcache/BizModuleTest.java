package com.chenlai.cloud.paas.bizcache;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.chenlai.cloud.paas.bizobject.entity.BizModule;
import com.chenlai.cloud.paas.bizobject.service.IBizModuleService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForPAASTest.xml" })
public class BizModuleTest extends AbstractTransactionalJUnit4SpringContextTests {
	@Resource
	private IBizModuleService bizModuleService;

	@Test
	public void testFind() {
		// 参数为NULL
		List<BizModule> list = bizModuleService.find(null);
		System.out.println("list size = " + list.size());

		// 参数为空
		List<String> productCodes = new ArrayList<>();
		list = bizModuleService.find(productCodes);
		System.out.println("list size = " + list.size());

		// 参数为TMS
		productCodes.add("TMS");
		list = bizModuleService.find(productCodes);
		System.out.println("list size = " + list.size());

		// 参数为TMS、BOSS
		productCodes.add("TMS");
		productCodes.add("BOSS");
		list = bizModuleService.find(productCodes);
		System.out.println("list size = " + list.size());
	}
}