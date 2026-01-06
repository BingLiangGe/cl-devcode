/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pettycashbook;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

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
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> save(@RequestBody StaticExchangeEntity<PettyCashBook> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("保存备用金");
		}

		if (entity == null || entity.getMain() == null || entity.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser user = RedisCacheUtils.getUser(request);
		PettyCashBook pettyCashBook = entity.getMain().get(0);

		if (log.isInfoEnabled()) {
			log.info("保存备用金参数: quoteType :" + pettyCashBook);
		}

		pettyCashBook.setTenantId(user.getTenantId());
		pettyCashBook.setBooker(user.getUserId());
		pettyCashBook.setBookBranch(user.getBranchCode());
		pettyCashBook.setBookTime(new Date());
		pettyCashBook.setCostItem(COST_ITEM);
		pettyCashBook.setInOutType(INOUTTYPE_IN);

		pettyCashBookService.savePettyCashBook(pettyCashBook);
		entity.setExtraInfo(getSuccess());
		return entity;
	}

	/**
	 * 查询统计直营网点备用金
	 */
	@RequestMapping(value = "/findstatistics", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> findStatistics(@RequestBody StaticExchangeEntity<PettyCashBook> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询统计直营网点备用金");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser user = RedisCacheUtils.getUser(request);
		String branchCode = (String) entity.getSimpleCriteria().get("branchCode");

		if (log.isInfoEnabled()) {
			log.info("查询统计直营网点备用金参数: branchCode = " + branchCode);
		}

		PettyCashBook pettyCashBook = new PettyCashBook();
		pettyCashBook.setTenantId(user.getTenantId());
		pettyCashBook.setBranchCode(branchCode);
		pettyCashBook.setCenter(user.getBranchCode());

		List<PettyCashBook> pettyCashBooks = pettyCashBookService.findStatistics(pettyCashBook);
		entity.setMain(pettyCashBooks);
		return entity;
	}

	/**
	 * 查询直营网点备用金流水账
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> find(@RequestBody StaticExchangeEntity<PettyCashBook> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金流水账");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser user = RedisCacheUtils.getUser(request);
		String branchCode = (String) entity.getSimpleCriteria().get("branchCode");
		String center = (String) entity.getSimpleCriteria().get("center");
		String inoutType = (String) entity.getSimpleCriteria().get("inoutType");
		String costItem = (String) entity.getSimpleCriteria().get("costItem");
		@SuppressWarnings("unchecked")
		List<String> bookTime = (List<String>) entity.getSimpleCriteria().get("bookTime");

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金流水账参数: branchCode = " + branchCode + " inoutType = " + inoutType + " costItem = " + costItem + " bookTime = "
					+ bookTime);
		}

		PettyCashBook pettyCashBook = new PettyCashBook();
		pettyCashBook.setTenantId(user.getTenantId());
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
	 */
	@RequestMapping(value = "/findbalance", method = RequestMethod.POST)
	public StaticExchangeEntity<PettyCashBook> findBalance(@RequestBody StaticExchangeEntity<PettyCashBook> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金统计余额");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser user = RedisCacheUtils.getUser(request);
		String center = entity.getSimpleCriteria().get("center").toString();
		String branchCode = entity.getSimpleCriteria().get("branchCode").toString();

		if (log.isInfoEnabled()) {
			log.info("查询直营网点备用金统计余额参数: center :" + center + "branchCode: " + branchCode);
		}

		PettyCashBook pettyCashBook = new PettyCashBook();
		pettyCashBook.setTenantId(user.getTenantId());
		pettyCashBook.setCenter(center);
		pettyCashBook.setBranchCode(branchCode);

		Integer balance = pettyCashBookService.findBalance(pettyCashBook);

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
