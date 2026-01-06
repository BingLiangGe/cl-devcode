/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.fee;

import java.math.BigDecimal;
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

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.fee.entity.FinFeeList;
import com.chenlai.cloud.wms.fee.service.IFinFeeListService;

/**
 * 财务查询控制器
 *
 * @author gavinzhou
 */
@RestController
@RequestMapping(value = "/finacial")
public class FinFeeListController {
	private Logger log = LoggerFactory.getLogger(FinFeeListController.class);

	@Autowired
	private IFinFeeListService finFeeListService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 *
	 * 财务查询
	 *
	 * @param request
	 * @param customerId 客户id
	 * @param branchCode 所属仓库
	 * @return
	 */
	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public StaticExchangeEntity<FinFeeList> queryFinFeeList(String branchCode) {
		StaticExchangeEntity<FinFeeList> res = new StaticExchangeEntity<FinFeeList>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<FinFeeList> result = new ArrayList<FinFeeList>();
		if (!StringUtils.isEmpty(branchCode)) {
			/**
			 * 通过当前登录用户查询customerId
			 */
			Integer customerId = userSession.getCustomerId();
			if (customerId != null) {
				result = finFeeListService.findFinFeeByCustomerId(tenantId, branchCode, customerId);
			}
		} else {
			log.error("财务查询异常");
			res.setErrorCode("w20001");
			res.setErrorMessage(MessageHelper.getMessage("w20001"));
		}
		res.setMain(result);
		return res;
	}

	/**
	 *
	 * 根据货主名称查询财务
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryfeelist", method = RequestMethod.POST)
	public DynamicExchangeEntity queryFeeList(DynamicExchangeEntity entity, String customerId) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		DynamicExchangeEntity res = new DynamicExchangeEntity();
		List<DynamicEntity> dynamicList = new ArrayList<DynamicEntity>();
		List<FinFeeList> feeList = null;
		Integer customerIds = null;
		if (!customerId.equals("null")) {
			customerIds = Integer.parseInt(customerId);
		}
		try {
			feeList = finFeeListService.findFinFeeByCustomerId(tenantId, branchCode, customerIds);
			dynamicList = builder(feeList);
			res.setMain(dynamicList);
			return res;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 *
	 * 财务查询拼接
	 *
	 * @param feetList
	 * @return
	 */
	private List<DynamicEntity> builder(List<FinFeeList> feetList) {
		// 存储客户费用，key：cutomerId
		Map<Integer, DynamicEntity> customerFeeMap = new HashMap<Integer, DynamicEntity>();
		List<DynamicEntity> customerFeeList = new ArrayList<DynamicEntity>();
		Integer customerId = null;
		DynamicEntity dynamicFee = null;
		try {
			for (FinFeeList fee : feetList) {
				customerId = fee.getCustomerId();
				dynamicFee = customerFeeMap.get(customerId);
				if (dynamicFee != null) {
					dynamicFee.setValue("feeId" + fee.getFeeId(), fee.getAmount());
				} else {
					dynamicFee = new DynamicEntity();
					dynamicFee.setValue("customerId", fee.getCustomerId());
					dynamicFee.setValue("remark", fee.getRemark());
					dynamicFee.setValue("operatorTime", fee.getOperatorTime());
					dynamicFee.setValue("operatorId", fee.getOperatorId());
					dynamicFee.setValue("feeId" + fee.getFeeId(), fee.getAmount());
					customerFeeMap.put(customerId, dynamicFee);
					customerFeeList.add(dynamicFee);
				}
			}
			return customerFeeList;
		} catch (Exception e) {
			throw e;
		} finally {
			customerFeeMap = null;
			customerFeeList = null;
			customerId = null;
			dynamicFee = null;
		}
	}

	/**
	 *
	 * 根据租户ID查询费用基础表用于动态生成列头
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryfee", method = RequestMethod.POST)
	public StaticExchangeEntity<FinFeeList> queryFee(StaticExchangeEntity<FinFeeList> entity) {
		StaticExchangeEntity<FinFeeList> res = new StaticExchangeEntity<FinFeeList>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<FinFeeList> result = new ArrayList<FinFeeList>();
		result = finFeeListService.findFeeByTenantId(tenantId);
		res.setMain(result);
		return res;
	}

	/**
	 *
	 * 财务的增、删、改
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		List<DynamicEntity> dynamicList = null;
		List<FinFeeList> feeList = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer operatorId = userSession.getStaffId();
		if (operatorId == null) {
			operatorId = userSession.getUserId();
		}

		try {
			dynamicList = (List<DynamicEntity>) entity.getMain();
			for (DynamicEntity dynamicFee : dynamicList) {
				feeList = parse(tenantId, operatorId, branchCode, dynamicFee);
			}
			if (feeList == null || feeList.size() < 1) {
				// w8002：请输入相关的费用！
				throw new CLException("w8002");
			}
			finFeeListService.save(feeList);
		} catch (Exception e) {
			throw e;
		} finally {
			dynamicList = null;
		}
		return entity;
	}

	private List<FinFeeList> parse(Integer tenantId, Integer operatorId, String branchCode, DynamicEntity dynamicFee) {
		List<FinFeeList> feeList = null;
		Integer customerId = null;
		String remark = null;
		String operatorTime = null;
		FinFeeList fee = null;
		String rs = null;
		try {
			feeList = new ArrayList<FinFeeList>();
			for (Object key : dynamicFee.keySet()) {
				String keyStr = key.toString();
				if (StringUtils.startsWith(key.toString(), "feeId") && dynamicFee.getValue(keyStr) != null) {
					fee = new FinFeeList();
					fee.setFeeId(Integer.valueOf(StringUtils.remove(keyStr, "feeId")));
					if (StringUtils.isNotBlank(keyStr)) {
						fee.setAmount(BigDecimal.valueOf(Double.valueOf(String.valueOf(dynamicFee.getValue(keyStr)))));
					}
					feeList.add(fee);
				} else if (StringUtils.equals("customerId", keyStr)) {
					customerId = (Integer) dynamicFee.getValue(keyStr);
				} else if (StringUtils.equals("remark", keyStr)) {
					remark = (String) dynamicFee.getValue(keyStr);
				} else if (StringUtils.equals("operatorTime", keyStr)) {
					operatorTime = (String) dynamicFee.getValue(keyStr);
				} else if (StringUtils.equals("rs", keyStr)) {
					rs = (String) dynamicFee.getValue(keyStr);
				}
			}
			Date operatorDate = DateUtil.parseISODate(operatorTime);
			for (FinFeeList feeEntity : feeList) {
				feeEntity.setCustomerId(customerId);
				feeEntity.setOperatorTime(operatorDate);
				feeEntity.setOperatorId(operatorId);
				feeEntity.setRemark(remark);
				feeEntity.setTenantId(tenantId);
				feeEntity.setBranchCode(branchCode);
				feeEntity.setRs(rs);
			}
			return feeList;
		} catch (Exception e) {
			throw e;
		}
	}
}
