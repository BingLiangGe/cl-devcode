/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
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

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.stowage.IStowageService;
import com.chenlai.cloud.tms.stowage.StowageDetail;

/**
 * 预配载控制器
 *
 * @author Summer.Wu
 */

@RestController
@RequestMapping("/prestowage")
public class PreStowageController {

	@Autowired
	private IPreStowageService preStowageService;

	@Autowired
	private IStowageService stowageService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	private static Logger log = LoggerFactory.getLogger(PreStowageController.class);

	/**
	 * 获取可预配载的运单数据
	 *
	 * @param resultDynamicEntity 页面传递的参数
	 * @param request HttpServletRequest对象
	 * @return 返回查询结果的StaticExchangeEntity对象
	 */
	@SuppressWarnings({ "unchecked" })
	@RequestMapping(value = "/billdetail/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> findBillDetails(@RequestBody StaticExchangeEntity<StowageDetail> resultStaticEntity,
			HttpServletRequest request) {
		// 接收外部传递的参数
		Map<String, Object> simpleCriteriaMap = new HashMap<String, Object>();
		// 发送网点
		List<String> senderBranch = new ArrayList<String>();
		// 目的网点
		List<String> receiverBranchs = new ArrayList<String>();
		// 目的地
		List<String> destinations = new ArrayList<String>();
		resultStaticEntity = resultStaticEntity == null ? new StaticExchangeEntity<StowageDetail>() : resultStaticEntity;
		// 获取查询条件
		if (resultStaticEntity != null && resultStaticEntity.getSimpleCriteria() != null) {
			simpleCriteriaMap = resultStaticEntity.getSimpleCriteria() == null ? new HashMap<String, Object>() : resultStaticEntity
					.getSimpleCriteria();
			// 获取寄件网点列表，要判断参数是否为列表对象，如果是列表对象就转换成ArrayList
			if (simpleCriteriaMap != null && simpleCriteriaMap.get("senderBranch") != null) {
				Object object = simpleCriteriaMap.get("senderBranch");
				if (object instanceof List) {
					senderBranch = (List<String>) simpleCriteriaMap.get("senderBranch");
				} else {
					senderBranch.add((String) object);
				}
			}

			// 获取目的网点列表，要判断参数是否为列表对象，如果是列表对象就转换成ArrayList
			if (simpleCriteriaMap != null && simpleCriteriaMap.get("receiverBranch") != null) {
				Object object = simpleCriteriaMap.get("receiverBranch");
				if (object instanceof List) {
					receiverBranchs = (List<String>) simpleCriteriaMap.get("receiverBranch");
				} else {
					receiverBranchs.add((String) object);
				}
			}

			// 获取目的地列表，要判断参数是否为列表对象，如果是列表对象就转换成ArrayList
			if (simpleCriteriaMap != null && simpleCriteriaMap.get("destinationName") != null) {
				Object object = simpleCriteriaMap.get("destinationName");
				if (object instanceof List) {
					destinations = (List<String>) simpleCriteriaMap.get("destinationName");
				} else {
					destinations.add((String) object);
				}
			}
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();
		List<StowageDetail> billDetailList = stowageService.findPreStowageDetails(tenantId, branchCode, innerCode, senderBranch, receiverBranchs,
				destinations);

		resultStaticEntity.setMain(billDetailList);
		return resultStaticEntity;
	}

	/**
	 *
	 * 获取预配载单号
	 *
	 * @param request HttpServletRequest对象
	 * @return 保存结果（包括保存成功或失败后的信息返回给前台）
	 */
	@RequestMapping(value = "/getprestowageno", method = RequestMethod.POST)
	public Map<String, Object> getPreStowageNo(HttpServletRequest request) {

		Map<String, Object> resultMap = new HashMap<String, Object>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		/** modify by jerry.chen date:2015/5/13 **/
		// 得到预配载单号
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", userSession.getBranchCode());
			dynamicEntity.setValue("systemDate", new Date());
			String prestowageno = sequenceRuleService
					.generateSeqRuleNumber(userSession.getTenantId(), "sw_prestowage", "prestowageno", dynamicEntity);
			resultMap.put("prestowageno", prestowageno);
			resultMap.put("Message", 1);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
		return resultMap;
	}

	/**
	 * 预配载数据保存
	 *
	 * @param resultStaticEntity
	 * @param prestowageno
	 * @param quantityTotal
	 * @param volumeTotal
	 * @param weightTotal
	 * @param waybillTotal
	 * @param request
	 * @return 保存结果（包括保存成功或失败后的信息返回给前台）
	 */
	@RequestMapping(value = "/billdetail/save", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> savePreStowage(@RequestBody StaticExchangeEntity<StowageDetail> resultStaticEntity,
			HttpServletRequest request) {
		// 1.检查参数是否为空，如果为空就返回错误信息
		List<StowageDetail> staticData = resultStaticEntity.getMain();
		if (staticData == null || staticData.size() < 1) {
			resultStaticEntity.setErrorCode("9999");
			resultStaticEntity.setErrorMessage(MessageHelper.getMessage("t2013"));
			return resultStaticEntity;
		}

		Map<String, Object> extraInfoMap = resultStaticEntity.getExtraInfo();
		String prestowageno = null;
		Map<String, Object> map = getPreStowageNo(request);
		prestowageno = (String) map.get("prestowageno");

		UserSession userSession = UserSessionContext.getSessionContext();

		PreStowage preStowage = new PreStowage();
		if (extraInfoMap != null) {
			Integer quantitytotal = (Integer) extraInfoMap.get("quantitytotal");
			Double volumetotal = 0d;
			String volume = String.valueOf(extraInfoMap.get("volumetotal"));
			if (!"null".equals(volume) && !"".equals(volume)) {
				BigDecimal bigDecimal = new BigDecimal(volume);
				volumetotal = bigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
			} else {
				volumetotal = 0d;
			}
			Double weighttotal = 0d;
			String weight = String.valueOf(extraInfoMap.get("weighttotal"));
			if (!"null".equals(weight) && !"".equals(weight)) {
				BigDecimal bigDecimal = new BigDecimal(weight);
				weighttotal = bigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
			} else {
				volumetotal = 0d;
			}
			String remark = (String) extraInfoMap.get("remark");

			// 2.给配载对象某些字段给定值
			preStowage.setBranchCode(userSession.getBranchCode());
			preStowage.setCreator(userSession.getUserId());
			preStowage.setPreStowageNo(prestowageno);
			preStowage.setTenantId(userSession.getTenantId());
			preStowage.setTotalQuantity(quantitytotal);
			preStowage.setTotalVolume(volumetotal);
			preStowage.setTotalWeight(weighttotal);
			preStowage.setCreateTime(new Date());
			preStowage.setRemark(remark);
		}
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		if (prestowageno == null) {
			extraInfo.put("errMsg", MessageHelper.getMessage("t2008"));
			resultStaticEntity.setExtraInfo(extraInfo);
			return resultStaticEntity;
		}
		try {
			extraInfo = preStowageService.saveStowageDetails(staticData, preStowage, prestowageno, userSession);
			resultStaticEntity.setExtraInfo(extraInfo);
		} catch (CLException e) {
			log.error(MessageHelper.getMessage("t2007"), e);
			resultStaticEntity.setErrorMessage(MessageHelper.getMessage("t2007"));
		}

		extraInfo.put("preStowageNo", prestowageno);
		resultStaticEntity.setExtraInfo(extraInfo);
		return resultStaticEntity;
	}
}
