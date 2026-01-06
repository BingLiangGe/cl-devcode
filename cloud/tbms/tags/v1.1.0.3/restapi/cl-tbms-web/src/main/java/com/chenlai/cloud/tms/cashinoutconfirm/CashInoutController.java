/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.cashinoutconfirm;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 网点现金收支确认控制器
 *
 * @author Terry.Zhong
 */
@RestController
@RequestMapping(value = "/cashinout")
public class CashInoutController {

	@Autowired
	private ICashInoutConfirmService cashInoutConfirmService;

	/**
	 * 保存现金收支列表数据
	 *
	 * @param request
	 * @param entities
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<CashInoutConfirm> save(HttpServletRequest request, @RequestBody StaticExchangeEntity<CashInoutConfirm> entities)
			throws Exception {
		List<CashInoutConfirm> cashInoutConfirmList = entities.getMain();

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 填充其它字段信息
		for (CashInoutConfirm cashInoutConfirm : cashInoutConfirmList) {
			cashInoutConfirm.setTenantId(sessionUser.getTenantId());
			cashInoutConfirm.setBranchCode(sessionUser.getBranchCode());
			cashInoutConfirm.setCreator(sessionUser.getUserId());
			cashInoutConfirm.setCreateTime(new Date());
			cashInoutConfirm.setConfirmType(8);
		}

		// 调用service接口保存数据
		boolean result = cashInoutConfirmService.saveCash(cashInoutConfirmList);
		if (result) {
			entities.setErrorMessage(MessageHelper.getMessage("t8002"));
		} else {
			entities.setErrorMessage(MessageHelper.getMessage("t8003"));
		}

		return entities;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<CashInoutConfirm> query(HttpServletRequest request, @RequestBody StaticExchangeEntity<CashInoutConfirm> entities)
			throws Exception {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 构造查询参数实体
		CashInoutConfirm cashInoutConfirm = null;
		List<CashInoutConfirm> cashInoutConfirmList = entities.getMain();
		if (cashInoutConfirmList == null || cashInoutConfirmList.size() == 0) {
			cashInoutConfirm = new CashInoutConfirm();
		} else {
			cashInoutConfirm = cashInoutConfirmList.get(0);
		}

		// 添加其他参数
		cashInoutConfirm.setConfirmType(8);
		if (entities.getSimpleCriteria() != null) {
			@SuppressWarnings("unchecked")
			List<String> createTimes = (List<String>) entities.getSimpleCriteria().get("createTime");
			Integer confirmType = Integer.parseInt(String.valueOf(entities.getSimpleCriteria().get("confirmType")));
			String costItem = (String) entities.getSimpleCriteria().get("costItem");
			Integer staffId = (Integer) entities.getSimpleCriteria().get("staffId");

			cashInoutConfirm.setCostItem(costItem);
			cashInoutConfirm.setStaffId(staffId);

			// 处理日期查询参数
			if (createTimes != null && createTimes.size() > 1) {
				cashInoutConfirm.setStartTime(DateUtil.formatISODate(DateUtil.parseISODate(createTimes.get(0))));
				cashInoutConfirm.setEndTime(DateUtil.formatISODate(DateUtil.parseISODate(createTimes.get(1))));
			}
			if (confirmType == 1) {
				cashInoutConfirm.setConfirmType(confirmType);
			} else if (confirmType == 2) {
				cashInoutConfirm.setConfirmType(confirmType);
			}

		}
		cashInoutConfirm.setTenantId(sessionUser.getTenantId());
		cashInoutConfirm.setBranchCode(sessionUser.getBranchCode());

		// 调用接口查询
		List<CashInoutConfirm> rows = cashInoutConfirmService.queryCash(cashInoutConfirm);
		entities.setMain(rows);

		return entities;
	}
}
