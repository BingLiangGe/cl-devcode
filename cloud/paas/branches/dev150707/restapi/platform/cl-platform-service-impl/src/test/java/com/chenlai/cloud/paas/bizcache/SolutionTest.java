package com.chenlai.cloud.paas.bizcache;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.chenlai.cloud.paas.solution.entity.Solution;
import com.chenlai.cloud.paas.solution.service.ISolutionService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForPAASTest.xml" })
public class SolutionTest extends AbstractTransactionalJUnit4SpringContextTests {
	@Resource
	private ISolutionService solutionService;

	@Test
	public void testFindAll() {
		List<Solution> list = solutionService.find();
		System.out.println("list size = " + list.size());
	}

	@Test
	public void testFindSingle() {
		String solutionCode = "BOSS";
		Solution solution = solutionService.find(solutionCode);
		System.out.println("sulution name = " + solution.getSolutionName());
	}

	@Test
	public void testFindParts() {
		List<String> solutionCodes = new ArrayList<String>();
		solutionCodes.add("BOSS");
		solutionCodes.add("DMS");

		List<Solution> list = solutionService.find(solutionCodes);
		System.out.println("list size = " + list.size());
	}

	@Test
	public void testFindMenu() {
		Integer tenantId = 0;
		List<Integer> list = solutionService.findMenu(tenantId);
		System.out.println("list size = " + list.size());
	}

	@Test
	public void testFindProduct() {
		Integer tenantId = 0;
		List<String> list = solutionService.findProduct(tenantId);
		System.out.println("list size = " + list.size());
	}
}