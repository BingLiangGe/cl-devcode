/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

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
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.customer.Customer;
import com.chenlai.cloud.paas.customer.ICustomerService;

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
	 * 库存查询，依据条件查询库存, 分为寄货库存查询和到货库存查询
	 *
	 * @param entity - 动态库存实体
	 * @param request - HttpServletRequest请求对象
	 * @return Stock静态实体对象
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Stock> query(@RequestBody StaticExchangeEntity<Stock> entity) {

		if (log.isInfoEnabled()) {
			log.info("库存查询");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("t0002");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();

		String queryType = (String) criteria.get("queryType");
		String senderBranch = (String) criteria.get("senderBranch");
		String receiverBranch = (String) criteria.get("receiverBranch");
		String senderCustomer = (String) criteria.get("senderCustomer");
		Integer shippingMethodId = (Integer) criteria.get("shippingMethodId");
		String receiverDestination = (String) criteria.get("receiverDestination");
		String branchCode = (String) criteria.get("branchCode");
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) criteria.get("etd");

		if (log.isInfoEnabled()) {
			log.info("库存查询参数: senderBranch = " + senderBranch + " receiverBranch = " + receiverBranch + " senderCustomer = " + senderCustomer
					+ " shippingMethodId = " + shippingMethodId + " etd = " + etds);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 当前用户内部网点编号
		String innerCode = userSession.getInnerCode();
		Stock stock = new Stock();
		stock.setTenantId(tenantId);
		stock.setBranchCode(branchCode);
		stock.setReceiverBranch(receiverBranch);
		stock.setSenderCustomer(senderCustomer);
		stock.setShippingMethodId(shippingMethodId);
		stock.setReceiverDestination(receiverDestination);
		stock.setSenderBranch(senderBranch);

		// 处理日期查询参数
		if (etds != null && etds.size() > 1) {
			stock.setEtdStart(DateUtil.parseISODate(etds.get(0)));
			stock.setEtdEnd(DateUtil.parseISODate(etds.get(1)));
		}
		List<Stock> stocks = null;
		// 到货库存查询
		if (RECEIVER_BRANCH.equals(queryType)) {
			stock.setGoodsArrivalBranch(branchCode);
			stock.setQueryType("2");
			// 到货库存数据集 update to 寄货网点名称未查--查出编号,送货方式名称未查--查出id add by hardy.cui 2015-12-30
			stocks = stockService.findStock(stock);
		} else {
			// 寄货库存查询
			stock.setQueryType("1");
			stocks = stockService.findStock(stock);
			// 寄货库存查询寄件网点为空时数据过滤
			if (StringUtils.isBlank(senderBranch)) {
				Iterator<Stock> it = stocks.iterator();
				// 获得寄货网点内部网点编号从而得到下属网点编号数据集
				List<String> branchCodeList = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
				while (it.hasNext()) {
					if (!branchCodeList.contains(it.next().getSenderBranch())) {
						it.remove();
					}
				}
			}
			// if (StringUtils.isNotBlank(senderBranch)) {
			// stock.setSenderBranch(senderBranch);
			// } else {
			// List<Branch> branches = new ArrayList<Branch>();
			// Branch branch = new Branch();
			// branch.setTenantId(tenantId);
			// branch.setBranchCode(branchCode);
			// branches = branchService.findBranchByEntity(branch);
			// stock.setSenderBranch(branches.get(0).getInnerCode());
			// // 依据网点编码规则，模糊查询所有网点编号，即当前所在网点和所有子网点
			// stock.setIsLike("yes");
			// }
		}
		entity.setMain(stocks);
		return entity;
	}

	/**
	 * 查询该租户下所有网点
	 *
	 * @param entity - 网点实体
	 * @param request - HttpServletRequest请求对象
	 * @return Branch静态实体对象
	 */
	@RequestMapping(value = "/getbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getBranch(@RequestBody StaticExchangeEntity<Branch> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Branch branch = new Branch();
		branch.setTenantId(userSession.getTenantId());
		entity.setMain(branchService.findBranchByEntity(branch));
		return entity;
	}

	/**
	 * 查询该租户下所有客户资料
	 *
	 * @param entity - 客户实体类
	 * @param request - HttpServletRequest请求对象
	 * @return DynamicExchangeEntity动态实体类
	 */
	@RequestMapping(value = "/getcustomer", method = RequestMethod.POST)
	public DynamicExchangeEntity getCustomer(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Customer customer = new Customer();
		customer.setTenantId(userSession.getTenantId());
		entity.setMain(customerService.find(customer));
		return entity;
	}

}
