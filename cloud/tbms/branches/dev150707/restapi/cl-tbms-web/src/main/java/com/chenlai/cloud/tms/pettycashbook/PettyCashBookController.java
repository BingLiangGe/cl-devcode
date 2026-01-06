/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pettycashbook;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 备用金控制层
 *
 * @author jerry.chen
 */
@RestController
@RequestMapping("/pettycashbook")
public class PettyCashBookController {

	@Autowired
	private IPettyCashBookService pettyCashBookService;

	// 备用金项目
	private static final String COST_ITEM = "备用金转入";

	// 备用金类型：收入
	private static final int INOUTTYPE_IN = 1;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 保存备用金
	 *
	 * @param entity - PettyCashBook静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return PettyCashBook静态实体对象
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> save(@RequestBody StaticExchangeEntity<PettyCashBook> entity) {

		if (log.isInfoEnabled()) {
			log.info("保存备用金");
		}

		if (entity == null || entity.getMain() == null || entity.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		PettyCashBook pettyCashBook = entity.getMain().get(0);

		if (log.isInfoEnabled()) {
			log.info("保存备用金参数: quoteType :" + pettyCashBook);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		pettyCashBook.setTenantId(tenantId);
		pettyCashBook.setBooker(userId);
		pettyCashBook.setBookBranch(branchCode);
		pettyCashBook.setBookTime(new Date());
		pettyCashBook.setCostItem(COST_ITEM);
		pettyCashBook.setInOutType(INOUTTYPE_IN);

		pettyCashBookService.savePettyCashBook(pettyCashBook);
		entity.setExtraInfo(getSuccess());
		return entity;
	}

	/**
	 * 查询统计直营网点备用金
	 *
	 * @param entity - PettyCashBook静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return PettyCashBook静态实体对象
	 */
	@RequestMapping(value = "/findstatistics", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> findStatistics(@RequestBody StaticExchangeEntity<PettyCashBook> entity) {

		if (log.isInfoEnabled()) {
			log.info("查询统计直营网点备用金");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String branchCode = (String) entity.getSimpleCriteria().get("branchCode");

		if (log.isInfoEnabled()) {
			log.info("查询统计直营网点备用金参数: branchCode = " + branchCode);
		}
		UserSession userSession = UserSessionContext.getSessionContext();

		PettyCashBook pettyCashBook = new PettyCashBook();
		pettyCashBook.setTenantId(userSession.getTenantId());
		pettyCashBook.setBranchCode(branchCode);
		pettyCashBook.setCenter(userSession.getBranchCode());

		List<PettyCashBook> pettyCashBooks = pettyCashBookService.findStatistics(pettyCashBook);
		entity.setMain(pettyCashBooks);
		return entity;
	}

	/**
	 * 查询直营网点备用金流水账
	 *
	 * @param entity - PettyCashBook静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return PettyCashBook静态实体对象
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> find(@RequestBody StaticExchangeEntity<PettyCashBook> entity) {

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金流水账");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}
		Map<String, Object> criteria = entity.getSimpleCriteria();

		String branchCode = (String) criteria.get("branchCode");
		String center = (String) criteria.get("center");
		String inoutType = (String) criteria.get("inoutType");
		String costItem = (String) criteria.get("costItem");
		@SuppressWarnings("unchecked")
		List<String> bookTime = (List<String>) criteria.get("bookTime");

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金流水账参数: branchCode = " + branchCode + " inoutType = " + inoutType + " costItem = " + costItem + " bookTime = "
					+ bookTime);
		}
		UserSession userSession = UserSessionContext.getSessionContext();

		PettyCashBook pettyCashBook = new PettyCashBook();
		pettyCashBook.setTenantId(userSession.getTenantId());
		pettyCashBook.setBranchCode(branchCode);
		pettyCashBook.setCenter(center);
		pettyCashBook.setCostItem(costItem);
		if (StringUtils.isNotBlank(inoutType)) {
			pettyCashBook.setInOutType(Integer.valueOf(inoutType));
		}
		if (bookTime != null && bookTime.size() > 1) {
			pettyCashBook.setBookStartTime(DateUtil.parseISODate(bookTime.get(0)));
			pettyCashBook.setBookEndTime(DateUtil.parseISODate(bookTime.get(1)));
		}

		List<PettyCashBook> pettyCashBooks = pettyCashBookService.find(pettyCashBook);
		entity.setMain(pettyCashBooks);
		return entity;
	}

	/**
	 * 查询直营网点备用金统计余额
	 *
	 * @param entity - PettyCashBook静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return PettyCashBook静态实体对象
	 */
	@RequestMapping(value = "/findbalance", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> findBalance(@RequestBody StaticExchangeEntity<PettyCashBook> entity) {

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金统计余额");
		}
		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}
		Map<String, Object> criteria = entity.getSimpleCriteria();

		String center = criteria.get("center").toString();
		String branchCode = criteria.get("branchCode").toString();

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金统计余额参数: center :" + center + "branchCode: " + branchCode);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		PettyCashBook pettyCashBook = new PettyCashBook();
		pettyCashBook.setTenantId(userSession.getTenantId());
		pettyCashBook.setCenter(center);
		pettyCashBook.setBranchCode(branchCode);

		Double balance = pettyCashBookService.findBalance(pettyCashBook);

		Map<String, Object> balanceMap = new HashMap<String, Object>();
		balanceMap.put("balance", balance != null ? balance : 0);
		entity.setExtraInfo(balanceMap);
		return entity;
	}

	/**
	 * 封装成功信息
	 */
	private static Map<String, Object> getSuccess() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}

}
