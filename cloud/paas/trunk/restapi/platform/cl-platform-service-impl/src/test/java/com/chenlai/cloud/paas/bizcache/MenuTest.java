package com.chenlai.cloud.paas.bizcache;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.chenlai.cloud.paas.ui.menu.entity.Menu;
import com.chenlai.cloud.paas.ui.menu.service.IMenuService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForPAASTest.xml" })
public class MenuTest extends AbstractTransactionalJUnit4SpringContextTests {
	@Resource
	private IMenuService menuService;

	@Test
	public void testFindMenu() {
		List<String> productCodes = new ArrayList<String>();
		productCodes.add("PAAS");
		List<Menu> list = menuService.findMenu(productCodes);
		System.out.println("list size = " + list.size());
	}

	@Test
	public void testFindAll() {
		List<Menu> list = menuService.findAll();
		System.out.println("list size = " + list.size());
	}
}