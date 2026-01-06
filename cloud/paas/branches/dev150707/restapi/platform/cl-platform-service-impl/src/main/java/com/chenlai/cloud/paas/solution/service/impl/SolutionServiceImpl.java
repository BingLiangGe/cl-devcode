/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.solution.dao.ISolutionDao;
import com.chenlai.cloud.paas.solution.dao.ISolutionProductDao;
import com.chenlai.cloud.paas.solution.dao.ITenantSolutionDao;
import com.chenlai.cloud.paas.solution.entity.Solution;
import com.chenlai.cloud.paas.solution.entity.SolutionProduct;
import com.chenlai.cloud.paas.solution.entity.TenantSolution;
import com.chenlai.cloud.paas.solution.service.ISolutionService;

/**
 * 解决方案Service实现类
 * 
 * @author Terry.Zhong
 */
@Service("solutionService")
public class SolutionServiceImpl implements ISolutionService {

	@Autowired
	private ISolutionDao solutionDao;

	@Autowired
	private ITenantSolutionDao tenantSolutionDao;

	@Autowired
	private ISolutionProductDao solutionProductDao;

	@Override
	public List<Solution> find() {
		return solutionDao.findSolution();
	}

	@Override
	public List<Solution> find(List<String> solutionCodes) {
		if (solutionCodes == null || solutionCodes.isEmpty()) {
			return null;
		}

		// 遍历查询
		List<Solution> list = new ArrayList<Solution>();
		Solution solution = null;
		for (String solutionCode : solutionCodes) {
			solution = this.find(solutionCode);
			if (solution != null) {
				list.add(solution);
			}
		}

		return list;
	}

	@Override
	public Solution find(String solutionCode) {
		return solutionDao.findSolutionByCode(solutionCode);
	}

	@Override
	public List<Integer> findMenu(Integer tenantId) {
		// 查询租户下可使用的解决方案列表
		List<TenantSolution> tenantSolutions = tenantSolutionDao.findTenantSolution(tenantId);
		if (tenantSolutions == null || tenantSolutions.isEmpty()) {
			return null;
		}

		// 取得所有的解决编码集合
		List<String> solutionCodes = new ArrayList<String>();
		for (TenantSolution tenantSolution : tenantSolutions) {
			solutionCodes.add(tenantSolution.getSolutionCode());
		}

		// 根据解决方案编码查找解决方案列表
		List<Solution> solutions = this.find(solutionCodes);
		if (solutions == null || solutions.isEmpty()) {
			return null;
		}

		// 查询解决方案下可使用的产品编码列表
		List<String> productCodes = new ArrayList<String>();
		for (Solution solution : solutions) {
			// 取得产品编码
			String products = solution.getProducts();
			String[] temps = products.split(",");
			for (String string : temps) {
				if (!productCodes.contains(string)) {
					productCodes.add(string);
				}
			}
		}

		// 查询解决方案、产品下的菜单项
		List<SolutionProduct> solutionProducts = solutionProductDao.findSolutionProduct(solutionCodes, productCodes);
		if (solutionProducts == null || solutionProducts.isEmpty()) {
			return null;
		}

		// 菜单ID集合
		List<Integer> menus = new ArrayList<Integer>();
		for (SolutionProduct solutionProduct : solutionProducts) {
			menus.add(solutionProduct.getMenuId());
		}

		return menus;
	}

	@Override
	public List<String> findProduct(Integer tenantId) {
		// 查询租户下可使用的解决方案列表
		List<TenantSolution> tenantSolutions = tenantSolutionDao.findTenantSolution(tenantId);
		if (tenantSolutions == null || tenantSolutions.isEmpty()) {
			return null;
		}

		// 取得所有的解决编码集合
		List<String> solutionCodes = new ArrayList<String>();
		for (TenantSolution tenantSolution : tenantSolutions) {
			solutionCodes.add(tenantSolution.getSolutionCode());
		}

		// 根据解决方案编码查找解决方案列表
		List<Solution> solutions = this.find(solutionCodes);
		if (solutions == null || solutions.isEmpty()) {
			return null;
		}

		// 查询解决方案下可使用的产品编码列表
		List<String> productCodes = new ArrayList<String>();
		for (Solution solution : solutions) {
			// 取得产品编码
			String products = solution.getProducts();
			String[] temps = products.split(",");
			for (String string : temps) {
				if (!productCodes.contains(string)) {
					productCodes.add(string);
				}
			}
		}

		return productCodes;
	}
}
