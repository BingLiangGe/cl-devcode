/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.financialcenter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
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
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 干线费用应付确认的控制层逻辑
 * 
 * @author arvin.yang
 */
@RestController
@RequestMapping(value = "/finroutepayableconfirm")
public class FinRoutePayableConfirmController {

	@Autowired
	private IFinRoutePayableConfirmService finRoutePayableConfirmService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 查询干线费应付确认的数据
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<FinRoutePayableConfirm> findFinRoutePayableConfirm(@RequestBody StaticExchangeEntity<FinRoutePayableConfirm> entity,
			HttpServletRequest request) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		if (simpleCriteria != null) {
			// String confirmState = simpleCriteria.get("confirmState");
			params.put("branchCode", simpleCriteria.get("branchCode")); // 发车网点
			params.put("confirmState", simpleCriteria.get("confirmState"));// 状态
			@SuppressWarnings("unchecked")
			List<String> queryTime = (List<String>) simpleCriteria.get("queryTime");// 查询时间
			if (queryTime != null && queryTime.size() > 0) {
				String start = queryTime.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startQueryTime", DateUtil.parseISODate(start));// 时间 下界
				}
				if (queryTime.size() > 1) {
					String end = queryTime.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endQueryTime", DateUtil.parseISODate(end));// 时间上界
					}
				}
			}
		}
		if (log.isInfoEnabled()) {
			log.info("查询干线费应付数据");
		}
		SessionUser user = RedisCacheUtils.getUser(request);
		StaticExchangeEntity<FinRoutePayableConfirm> result = new StaticExchangeEntity<FinRoutePayableConfirm>();
		List<FinRoutePayableConfirm> finRoutePayList = null;
		if (user != null) {
			params.put("tenantId", user.getTenantId());
			// if (params.get("branchCode") == null) {
			// params.put("branchCode", user.getBranchCode()); // 如果用户没有选择发车网点，那么将当前用户登录网点作为发车网点
			// }
			params.put("depatureBranch", user.getBranchCode());
			// finRoutePayList = finRoutePayableConfirmService.findFinRoutePayment("07550301", user.getTenantId());
			finRoutePayList = finRoutePayableConfirmService.findFinRoutePayment(params);
		}
		// 将费用和为0的数据清理掉，不让显示在页面
		Double zeio = new Double(0);
		for (Iterator<FinRoutePayableConfirm> it = finRoutePayList.iterator(); it.hasNext();) {
			FinRoutePayableConfirm finRoutePayableConfirm = it.next();
			if (finRoutePayableConfirm.getNeedPayTotal().compareTo(zeio) != 1) {
				it.remove();
			}
		}
		result.setMain(finRoutePayList);
		return result;
	}

	/**
	 * 干线费应付确认保存
	 *
	 * @param condition
	 * @param request
	 * @return StaticExchangeEntity<FinRoutePayableConfirm>
	 */
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public StaticExchangeEntity<FinRoutePayableConfirm> addFinRoutePayableConfirm(
			@RequestBody StaticExchangeEntity<FinRoutePayableConfirm> condition, HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<FinRoutePayableConfirm> insertRows = condition.getMain();
		Map<String, Object> extraInfo = condition.getExtraInfo();
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		if (extraInfo != null) {
			// String confirmState = simpleCriteria.get("confirmState");
			// params.put("sendBranch", extraInfo.get("sendBranch")); // 发车网点
			params.put("confirmState", extraInfo.get("confirmState"));// 状态
			@SuppressWarnings("unchecked")
			List<String> queryTime = (List<String>) extraInfo.get("queryTime");// 查询时间
			if (queryTime != null && queryTime.size() > 0) {
				String start = queryTime.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startQueryTime", DateUtil.parseISODate(start));// 时间 下界
				}
				if (queryTime.size() > 1) {
					String end = queryTime.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endQueryTime", DateUtil.parseISODate(end));// 时间上界
					}
				}
			}
		}

		if (insertRows != null && insertRows.size() > 0) {
			// 得到登录用户的信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);

			if (sessionUser != null) {
				params.put("tenantId", sessionUser.getTenantId());
				if (params.get("depatureBranch") == null) {
					params.put("depatureBranch", sessionUser.getBranchCode()); // 如果用户没有选择发车网点，那么将当前用户登录网点作为发车网点
				}
				params.put("userId", sessionUser.getUserId());
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				params.put("createTime", formatter.format(new Date()));
				try {
					// finRoutePayableConfirmService.insertFinRoutePayment(insertRows, userId, formatter.format(new Date()));
					finRoutePayableConfirmService.insertFinRoutePayment(insertRows, params);
				} catch (CLException e) {
					log.error("干线费确认出错:", e);
					resultMap.put("result", "干线费确认出错!");
					condition.setExtraInfo(resultMap);
				}
			}
		} else {
			log.error("干线费确认出错:");
			resultMap.put("result", "干线费确认出错!");
			condition.setExtraInfo(resultMap);
			return condition;
		}
		resultMap.put("result", "干线费确认成功!");
		condition.setExtraInfo(resultMap);
		return condition;
	}

	/**
	 * 查询干线费应付确认的明细数据
	 */
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public StaticExchangeEntity<FinRoutePayableDetail> findFinRoutePayableDetail(@RequestBody StaticExchangeEntity<FinRoutePayableDetail> entity,
			String receiveBranch, String confirmState, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		// 准备收费财务网点编号条件
		if (receiveBranch != null) {
			params.put("receiveBranch", receiveBranch);
		}
		params.put("confirmState", confirmState);// 对于已确认的和未确认的查询，需要一个状态值
		if (simpleCriteria != null) {
			@SuppressWarnings("unchecked")
			List<String> queryTime = (List<String>) simpleCriteria.get("queryTime");// 查询时间
			if (queryTime != null && queryTime.size() > 0) {
				String start = queryTime.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startQueryTime", DateUtil.parseISODate(start));// 时间 下界
				}
				if (queryTime.size() > 1) {
					String end = queryTime.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endQueryTime", DateUtil.parseISODate(end));// 时间上界
					}
				}
			}
		}
		SessionUser user = RedisCacheUtils.getUser(request);
		StaticExchangeEntity<FinRoutePayableDetail> result = new StaticExchangeEntity<FinRoutePayableDetail>();
		List<FinRoutePayableDetail> finRoutePayableDetailList = null;
		if (user != null) {
			params.put("tenantId", user.getTenantId());
			params.put("depatureBranch", user.getBranchCode()); // 准备发车网点，此处为登录的中心财务中心网点
			finRoutePayableDetailList = finRoutePayableConfirmService.findFinRoutePayableDetail(params);

			// 将费用和为0的数据清理掉，不让显示在页面
			Double zeio = new Double(0);
			for (Iterator<FinRoutePayableDetail> it = finRoutePayableDetailList.iterator(); it.hasNext();) {
				FinRoutePayableDetail detail = it.next();
				if (detail.getNeedPayAmount().compareTo(zeio) != 1) {
					it.remove();
				}
			}
		}
		result.setMain(finRoutePayableDetailList);
		return result;
	}
}
