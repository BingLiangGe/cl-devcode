/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote;

import java.util.ArrayList;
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

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.tms.quote.quoteprice.IQuotePriceService;
import com.chenlai.cloud.tms.quote.quoteprice.QuotePrice;
import com.chenlai.cloud.tms.quote.quoteprice.QuotePriceDetail;

/**
 * 货物签收业务
 *
 * @author jerry.chen
 */
@RestController
@RequestMapping("/quoteprice")
public class QuotePriceController {

	@Autowired
	private IQuotePriceService quotePriceService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 保存获修改报价信息
	 *
	 * @param entity - QuotePrice静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return QuotePrice静态实体对象
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePrice> save(@RequestBody StaticExchangeEntity<QuotePrice> entity) {

		if (log.isInfoEnabled()) {
			log.info("保存获修改报价信息");
		}

		if (entity == null || entity.getMain() == null || entity.getMain().size() == 0 || entity.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String quoteType = entity.getExtraInfo().get("quoteType").toString();

		if (log.isInfoEnabled()) {
			log.info("保存获修改报价信息参数: quoteType :" + quoteType);
		}

		if (StringUtils.isBlank(quoteType)) {
			throw new CLException("t0002");// 参数错误
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		for (QuotePrice quotePrice : entity.getMain()) {
			quotePrice.setTenantId(tenantId);
			quotePrice.setBranchCode(branchCode);
			quotePrice.setCreator(userId);
			quotePrice.setCreateTime(new Date());
			quotePrice.setQuoteType(Integer.valueOf(quoteType));
		}

		List<QuotePrice> insertRows = ChangedEntitySplitter.getInsertedEntity(entity.getMain());
		List<QuotePrice> updateRows = ChangedEntitySplitter.getUpdatedEntity(entity.getMain());

		quotePriceService.saveOrUpdate(insertRows, updateRows);
		entity.setExtraInfo(getSuccess());
		return entity;
	}

	/**
	 * 删除费用报价及公式明细
	 *
	 * @param entity - QuotePrice静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return QuotePrice静态实体对象
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePrice> delete(@RequestBody StaticExchangeEntity<QuotePrice> entity) {

		if (log.isInfoEnabled()) {
			log.info("删除费用报价");
		}

		if (entity == null || entity.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String quoteId = entity.getExtraInfo().get("quoteId").toString();

		if (log.isInfoEnabled()) {
			log.info("删除费用报价参数: quoteId :" + quoteId);
		}

		if (StringUtils.isNotBlank(quoteId)) {
			UserSession userSession = UserSessionContext.getSessionContext();
			quotePriceService.delete(userSession.getTenantId(), Integer.valueOf(quoteId));
			entity.setExtraInfo(getSuccess());
		}
		return entity;
	}

	/**
	 * 删除费用明细报价
	 *
	 * @param entity - QuotePriceDetail静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return QuotePriceDetail静态实体对象
	 */
	@RequestMapping(value = "/deletedetail", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePriceDetail> deleteDetail(@RequestBody StaticExchangeEntity<QuotePriceDetail> entity) {

		if (log.isInfoEnabled()) {
			log.info("删除费用报价明细");
		}

		if (entity == null || entity.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String detailId = entity.getExtraInfo().get("detailId").toString();

		if (log.isInfoEnabled()) {
			log.info("删除费用报价明细参数: detailId :" + detailId);
		}

		if (StringUtils.isNotBlank(detailId)) {
			// 得到登录用户的信息
			UserSession userSession = UserSessionContext.getSessionContext();
			quotePriceService.deleteQuoteDetail(userSession.getTenantId(), Integer.valueOf(detailId));
			entity.setExtraInfo(getSuccess());
		}
		return entity;
	}

	/**
	 * 查询报价基本信息
	 *
	 * @param entity - QuotePrice静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return QuotePrice静态实体对象
	 */
	@RequestMapping(value = "/findquoteprice", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePrice> findQuotePrice(@RequestBody StaticExchangeEntity<QuotePrice> entity) {

		if (log.isInfoEnabled()) {
			log.info("查询报价基本信息");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String quoteTypeStr = entity.getSimpleCriteria().get("quoteType").toString();
		Integer quoteType = null;

		if (log.isInfoEnabled()) {
			log.info("查询报价基本信息参数: quoteType :" + quoteTypeStr);
		}

		if (StringUtils.isNotBlank(quoteTypeStr)) {
			UserSession userSession = UserSessionContext.getSessionContext();
			quoteType = Integer.valueOf(quoteTypeStr);
			List<QuotePrice> quotePrices = quotePriceService.findQuotePriceByBranchCode(userSession.getTenantId(), userSession.getBranchCode(),
					quoteType);
			entity.setMain(quotePrices);
		}
		return entity;
	}

	/**
	 * 查询报价公式
	 *
	 * @param entity - QuotePrice静态实体对象
	 * @param request - request - HttpServletRequest请求对象
	 * @return findquotepricedetail静态实体对象
	 */
	@RequestMapping(value = "/findquotepricedetail", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePriceDetail> findQuotePriceDetail(@RequestBody StaticExchangeEntity<QuotePrice> entity) {

		if (log.isInfoEnabled()) {
			log.info("查询报价公式");
		}

		String quoteId = entity.getSimpleCriteria().get("quoteId").toString();
		StaticExchangeEntity<QuotePriceDetail> result = new StaticExchangeEntity<QuotePriceDetail>();

		if (log.isInfoEnabled()) {
			log.info("查询报价公式参数: quoteId :" + quoteId);
		}

		if (StringUtils.isNotBlank(quoteId)) {
			UserSession userSession = UserSessionContext.getSessionContext();
			List<QuotePriceDetail> quotePrices = quotePriceService.findQuotePriceDetailByQuoteId(userSession.getTenantId(), Integer.valueOf(quoteId));
			result.setMain(quotePrices);
		}
		return result;
	}

	/**
	 * 封装成功信息
	 */
	private static Map<String, Object> getSuccess() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}

	/**
	 * 费用报价查询
	 *
	 * @param entity - QuotePrice静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return - QuotePrice静态实体对象
	 */
	@RequestMapping(value = "/queryquoteprice", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePrice> queryQuotePrice(@RequestBody StaticExchangeEntity<QuotePrice> entity) {

		if (log.isInfoEnabled()) {
			log.info("费用报价查询");
		}

		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		List<QuotePrice> quotePrice = new ArrayList<QuotePrice>();

		// 获取客户名称
		Integer customerId = (Integer) criteria.get("customerId");
		// 获取网点名称
		String branchCode = (String) criteria.get("branchName");
		// 目的网点
		String distBranchName = (String) criteria.get("distBranchName");
		// 寄件网点
		String sendBranchName = (String) criteria.get("sendBranchName");
		// 获取费用报价类型
		String quoteType = (String) criteria.get("quoteType");

		UserSession userSession = UserSessionContext.getSessionContext();
		QuotePrice quotePriceEntity = new QuotePrice();
		quotePriceEntity.setTenantId(userSession.getTenantId());
		quotePriceEntity.setCustomerGroup(customerId != null ? String.valueOf(customerId) : null);
		quotePriceEntity.setSenderRegion(sendBranchName);
		quotePriceEntity.setDestinationRegion(distBranchName);
		quotePriceEntity.setBranchCode(branchCode);
		quotePriceEntity.setQuoteType(StringUtils.isNotBlank(quoteType) ? Integer.valueOf(quoteType) : null);
		quotePrice = quotePriceService.findQuotePriceQuery(quotePriceEntity);
		entity.setMain(quotePrice); // 返回查询数据
		return entity;
	}

	/**
	 * 费用报价查询详细信息
	 *
	 * @param entity - QuotePrice静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return QuotePrice静态实体对象
	 */
	@RequestMapping(value = "/findbyid", method = RequestMethod.POST)
	public StaticExchangeEntity<QuotePrice> findById(@RequestBody StaticExchangeEntity<QuotePrice> entity) {

		if (log.isInfoEnabled()) {
			log.info("查询报价明细");
		}
		Integer quoteId = (Integer) entity.getSimpleCriteria().get("quoteId");

		if (log.isInfoEnabled()) {
			log.info("查询报价明细参数: quoteId :" + quoteId);
		}

		if (quoteId != null && quoteId != 0) {
			UserSession userSession = UserSessionContext.getSessionContext();
			List<QuotePrice> quotePrices = quotePriceService.findById(userSession.getTenantId(), quoteId);
			entity.setMain(quotePrices);
		}
		return entity;
	}
}
