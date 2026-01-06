/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.customer.entity.Customer;
import com.chenlai.cloud.tms.customer.service.ICustomerService;

/**
 * 库存查询业务
 * 
 * @author jerry.chen
 */
@RestController
@RequestMapping("/stock")
public class StockController {

	@Autowired
	private IStockService stockService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private ICustomerService customerService;

	// 到货库存查询
	private static final String RECEIVER_BRANCH = "R";

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 依据条件查询库存, 分为寄货库存查询和到货库存查询
	 * 
	 * @param entity - 动态库存实体
	 * @return StaticExchangeEntity<Stock>
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Stock> query(@RequestBody StaticExchangeEntity<Stock> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("库存查询");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("t0002");
		}

		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		// 如果entity为空就初始化
		String queryType = (String) entity.getSimpleCriteria().get("queryType");
		String senderBranch = (String) entity.getSimpleCriteria().get("senderBranch");
		String receiverBranch = (String) entity.getSimpleCriteria().get("receiverBranch");
		String senderCustomer = (String) entity.getSimpleCriteria().get("senderCustomer");
		String shippingMethod = (String) entity.getSimpleCriteria().get("shippingMethod");
		String receiverDestination = (String) entity.getSimpleCriteria().get("receiverDestination");
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) entity.getSimpleCriteria().get("etd");

		if (log.isInfoEnabled()) {
			log.info("库存查询参数: senderBranch = " + senderBranch + " receiverBranch = " + receiverBranch + " senderCustomer = " + senderCustomer
					+ " shippingMethod = " + shippingMethod + " etd = " + etds);
		}

		Stock stock = new Stock();
		stock.setTenantId(sessionUser.getTenantId());
		stock.setBranchCode(sessionUser.getBranchCode());
		stock.setReceiverBranch(receiverBranch);
		stock.setSenderCustomer(senderCustomer);
		stock.setShippingMethod(shippingMethod);
		stock.setReceiverDestination(receiverDestination);
		stock.setSenderBranch(senderBranch);

		// 处理日期查询参数
		if (etds != null && etds.size() > 1) {
			stock.setEtdStart(DateUtil.parseISODate(etds.get(0)));
			stock.setEtdEnd(DateUtil.parseISODate(etds.get(1)));
		}

		// 到货库存查询
		if (RECEIVER_BRANCH.equals(queryType)) {
			stock.setGoodsArrivalBranch(sessionUser.getBranchCode());
			stock.setQueryType("2");
		} else {
			stock.setQueryType("1");
			if (StringUtils.isNotBlank(senderBranch)) {
				stock.setSenderBranch(senderBranch);
			} else {
				List<Branch> branches = new ArrayList<Branch>();
				Branch branch = new Branch();
				branch.setTenantId(sessionUser.getTenantId());
				branch.setBranchCode(sessionUser.getBranchCode());
				branches = branchService.findBranchByEntity(branch);
				stock.setSenderBranch(branches.get(0).getInnerCode());
				// 依据网点编码规则，模糊查询所有网点编号，即当前所在网点和所有子网点
				stock.setIsLike("yes");
			}
		}

		List<Stock> stocks = stockService.findStock(stock);
		entity.setMain(stocks);
		return entity;
	}

	/**
	 * 查询该租户下所有网点
	 *
	 * @param entity - 网点实体
	 * @return StaticExchangeEntity<Branch>
	 */
	@RequestMapping(value = "/getbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getBranch(@RequestBody StaticExchangeEntity<Branch> entity, HttpServletRequest request) {
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Branch branch = new Branch();
		branch.setTenantId(sessionUser.getTenantId());
		entity.setMain(branchService.findBranchByEntity(branch));
		return entity;
	}

	/**
	 * 查询该租户下所有客户资料
	 *
	 * @param entity - 客户实体类
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/getcustomer", method = RequestMethod.POST)
	public DynamicExchangeEntity getCustomer(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		Customer customer = new Customer();
		customer.setTenantId(sessionUser.getTenantId());
		entity.setMain(customerService.find(customer));
		return entity;
	}

}
