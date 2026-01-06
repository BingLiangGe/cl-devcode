/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.quote.quoteregion.IQuoteRegionService;
import com.chenlai.cloud.tms.quote.quoteregion.QuoteRegion;

/**
 * 区域组控制类
 * 
 * @author Summer.Wu
 */
@RestController
public class QuoteRegionControll {

	@Autowired
	private IQuoteRegionService quoteRegionService;

	private static Logger logger = LoggerFactory.getLogger(QuoteRegionControll.class);

	/**
	 * 查询目的区域
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/quoteregion/findtargetregion", method = RequestMethod.POST)
	public StaticExchangeEntity<QuoteRegion> findTargetRegion(@RequestBody StaticExchangeEntity<QuoteRegion> condition, HttpServletRequest request) {
		if (logger.isInfoEnabled()) {
			logger.info("查询区域组目的区域");
		}
		Integer regionType = 2;// 目的区域
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		return this.findRegion(condition, tenantId, regionType, branchCode);
	}

	/**
	 * 保存目的区域信息
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/quoteregion/savetargetregion", method = RequestMethod.POST)
	public StaticExchangeEntity<QuoteRegion> saveTargetRegion(@RequestBody StaticExchangeEntity<QuoteRegion> condition, HttpServletRequest request) {
		if (logger.isInfoEnabled()) {
			logger.info("保存区域组目的区域信息");
		}
		Integer regionType = 2;// 目的区域

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		return this.saveRegion(condition, tenantId, regionType, branchCode);
	}

	/**
	 * 验证目的区域名称的唯一性
	 *
	 * @param regionName
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/quoteregion/verifytargetregionname", method = RequestMethod.POST)
	public Boolean verifyRegionName(String regionName, HttpServletRequest request) {
		if (logger.isInfoEnabled()) {
			logger.info("验证区域组目的区域名称");
		}

		Integer regionType = 2;// 目的区域
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		Boolean result = quoteRegionService.verifyRegionName(regionName, tenantId, regionType, branchCode);
		return result;
	}

	/**
	 * 查询寄件区域
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/quoteregion/findsendregion", method = RequestMethod.POST)
	public StaticExchangeEntity<QuoteRegion> findSendRegion(@RequestBody StaticExchangeEntity<QuoteRegion> condition, HttpServletRequest request) {
		if (logger.isInfoEnabled()) {
			logger.info("查询区域组寄件区域");
		}
		Integer regionType = 1;// 寄件区域
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		return this.findRegion(condition, tenantId, regionType, branchCode);
	}

	/**
	 * 保存寄件区域信息
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/quoteregion/savesendregion", method = RequestMethod.POST)
	public StaticExchangeEntity<QuoteRegion> saveSendRegion(@RequestBody StaticExchangeEntity<QuoteRegion> condition, HttpServletRequest request) {
		if (logger.isInfoEnabled()) {
			logger.info("保存区域组寄件区域信息");
		}
		Integer regionType = 1;// 寄件区域
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		return this.saveRegion(condition, tenantId, regionType, branchCode);
	}

	/**
	 * 验证寄件区域名称的唯一性
	 *
	 * @param regionName
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/quoteregion/verifysendregionname", method = RequestMethod.POST)
	public Boolean verifySendRegionName(String regionName, HttpServletRequest request) {
		if (logger.isInfoEnabled()) {
			logger.info("验证区域组寄件区域名称");
		}
		Integer regionType = 1;// 寄件区域
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		Boolean result = quoteRegionService.verifyRegionName(regionName, tenantId, regionType, branchCode);
		return result;
	}

	/**
	 * 查询区域组信息
	 *
	 * @param condition
	 * @param tenantId
	 * @param regionType
	 * @param branchCode
	 * @return
	 */
	public StaticExchangeEntity<QuoteRegion> findRegion(StaticExchangeEntity<QuoteRegion> condition, Integer tenantId, Integer regionType,
			String branchCode) {
		Map<String, Object> simpleCriteriaMap = null;
		if (condition != null) {
			simpleCriteriaMap = condition.getSimpleCriteria();
		}

		// 验证参数
		String destination = null;
		if (simpleCriteriaMap != null) {
			if (simpleCriteriaMap.get("destination") != null && simpleCriteriaMap.get("destination") != "") {
				destination = simpleCriteriaMap.get("destination").toString();
			}
		}

		List<QuoteRegion> quoteRegions = new ArrayList<QuoteRegion>();
		quoteRegions = quoteRegionService.findQuoteRegionByDestination(tenantId, regionType, destination, branchCode);
		StaticExchangeEntity<QuoteRegion> result = new StaticExchangeEntity<QuoteRegion>();
		result.setMain(quoteRegions);
		return result;
	}

	/**
	 * 保存区域组信息
	 *
	 * @param condition
	 * @param tenantId
	 * @param regionType
	 * @param branchCode
	 * @return
	 */
	public StaticExchangeEntity<QuoteRegion> saveRegion(StaticExchangeEntity<QuoteRegion> condition, Integer tenantId, Integer regionType,
			String branchCode) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (condition == null || condition.getMain() == null || condition.getMain().size() == 0) {
			throw new CLException("区域组信息保存无数据！");
		}

		List<QuoteRegion> quoteRegions = condition.getMain();

		Boolean result = null;
		try {
			result = quoteRegionService.save(tenantId, regionType, quoteRegions, branchCode);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("保存区域组信息出错:", e);
			condition.setErrorCode("保存失败");
			condition.setErrorMessage("区域组信息更新失败！");
			condition.setMain(null);
			return condition;
		}
		if (!result) {
			resultMap.put("info", "区域组信息更新失败！");
			condition.setExtraInfo(resultMap);
		} else {
			resultMap.put("info", "区域组信息更新成功！");
			condition.setExtraInfo(resultMap);
		}
		return condition;
	}
}
