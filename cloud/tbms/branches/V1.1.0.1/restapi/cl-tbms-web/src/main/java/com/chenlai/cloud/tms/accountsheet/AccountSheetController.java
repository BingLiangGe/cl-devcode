/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.accountsheet;

import java.sql.SQLException;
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
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 中心对账单控制层
 *
 * @author jerry.chen
 */

@RestController
@RequestMapping(value = "/accountsheet")
public class AccountSheetController {

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IWayBillService waybillService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	private static Logger log = LoggerFactory.getLogger(AccountSheetController.class);

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> query(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 查询");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = entities.getSimpleCriteria();
		UserSession sessionUser = UserSessionContext.getSessionContext();
		AccountSheet accountSheet = new AccountSheet();

		String waybillNos = (String) criteria.get("waybillNos");
		String senderBranch = (String) criteria.get("senderBranch");
		String receiverDestination = (String) criteria.get("receiverDestination");
		String preSiteCode = (String) criteria.get("preSiteCode");
		String preSiteCenter = (String) criteria.get("preSiteCenter");
		String nextSiteCode = (String) criteria.get("nextSiteCode");
		String nextSiteCenter = (String) criteria.get("nextSiteCenter");
		String sheetState = (String) criteria.get("sheetState");
		String signState = (String) criteria.get("signState");
		String confirmState = (String) criteria.get("confirmState");

		String branchQuery = (String) criteria.get("branchQuery");

		Integer arTransferFeeIsNull = (Integer) criteria.get("arTransferFeeIsNull");
		Integer apDeliveryFeeIsNull = (Integer) criteria.get("apDeliveryFeeIsNull");

		@SuppressWarnings("unchecked")
		List<String> createTime = (List<String>) criteria.get("createTime");

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 查询参数: senderBranch = " + senderBranch + " receiverDestination = " + receiverDestination + " preSiteCode = "
					+ preSiteCode + " preSiteCenter = " + preSiteCenter + " nextSiteCode = " + nextSiteCode + " nextSiteCenter = " + nextSiteCenter
					+ " sheetState = " + sheetState + " signState = " + signState + " createTime = " + createTime);
		}

		accountSheet.setTenantId(sessionUser.getTenantId());
		if (StringUtils.isBlank(branchQuery)) {
			accountSheet.setBranchCode(sessionUser.getBranchCode());
		}

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		if (StringUtils.isNotBlank(waybillNos)) {
			String wayBillNosArr[] = waybillNos.split("\n");
			List<String> conditionWaybillNos = new ArrayList<String>();
			for (String waybillNo : wayBillNosArr) {
				if (!conditionWaybillNos.contains(waybillNo)) {
					conditionWaybillNos.add(waybillNo);
				}
			}
			accountSheet.setWaybillNos(conditionWaybillNos);
		} else {
			accountSheet.setSenderBranch(senderBranch);
			accountSheet.setReceiverDestination(receiverDestination);
			accountSheet.setPreSiteCode(preSiteCode);
			accountSheet.setPreSiteCenter(preSiteCenter);
			accountSheet.setNextSiteCode(nextSiteCode);
			accountSheet.setNextSiteCenter(nextSiteCenter);
			accountSheet.setArTransferFeeIsNull(arTransferFeeIsNull != null && arTransferFeeIsNull == 1 ? "1" : "0");
			accountSheet.setApDeliveryFeeIsNull(apDeliveryFeeIsNull != null && apDeliveryFeeIsNull == 1 ? "1" : "0");
			if (StringUtils.isNotBlank(sheetState)) {
				accountSheet.setSheetState(Integer.valueOf(sheetState));
			}
			if (StringUtils.isNotBlank(signState)) {
				accountSheet.setSignState(Integer.valueOf(signState));
			}
			if (StringUtils.isNotBlank(confirmState)) {
				accountSheet.setConfirmState(Integer.valueOf(confirmState));
			}
			if (createTime != null && createTime.size() > 1) {
				accountSheet.setCreateTimeStart(DateUtil.parseISODate(createTime.get(0)));
				accountSheet.setCreateTimeEnd(DateUtil.parseISODate(createTime.get(1)));
			}
		}

		List<AccountSheet> accousSheets = accountSheetService.find(accountSheet);
		entities.setMain(accousSheets);
		return entities;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> save(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 保存");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();

		List<AccountSheet> main = entities.getMain();
		Date updateTime = new Date();
		for (AccountSheet sheet : main) {
			sheet.setTenantId(tenantId);
			sheet.setBranchCode(branchCode);
			sheet.setLastModifyTime(updateTime);
			sheet.setLastModifier(sessionUser.getUserId());
			sheet.setLastModifyBranch(sessionUser.getBranchCode());
		}
		accountSheetService.save(main);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	@RequestMapping(value = "/confirm", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> confirm(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单查询 - 账单确认");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();

		List<AccountSheet> main = entities.getMain();
		Date updateTime = new Date();
		for (AccountSheet sheet : main) {
			sheet.setTenantId(tenantId);
			sheet.setConfirmer(sessionUser.getUserId());
			sheet.setConfirmState(1);// 已确认状态
			sheet.setConfirmTime(updateTime);
		}
		accountSheetService.confirm(main);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	@RequestMapping(value = "/resync", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> reSync(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 批带");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();

		WayBill waybill = null;
		List<WayBill> waybills = null;
		for (AccountSheet sheet : entities.getMain()) {

			// 包含件数、重量、体积、寄件网点、目的地、运输方式、收货方式、送货方式、代收货款、到付款、回单备注；
			try {
				waybills = waybillService.findWayBillNo(tenantId, sheet.getWaybillNo());
			} catch (SQLException e) {
				e.printStackTrace();
			}

			if (waybills != null && waybills.size() > 0) {
				waybill = waybills.get(0);
				if (sheet.getSheetState() != null) {
					sheet.setSheetState(1);
				}
				if (sheet.getQuantity() == null && waybill.getTotalQuantity() != null) {
					sheet.setQuantity(waybill.getTotalQuantity());
				}
				if (sheet.getWeight() <= 0 && waybill.getTotalWeight() != null) {
					sheet.setWeight(waybill.getTotalWeight());
				}
				if (sheet.getVolume() <= 0 && waybill.getTotalVolume() != null) {
					sheet.setVolume(waybill.getTotalVolume());
				}
				if (StringUtils.isBlank(sheet.getSenderBranch())) {
					sheet.setSenderBranch(waybill.getSenderBranch());
				}
				if (StringUtils.isBlank(sheet.getReceiverDestination())) {
					sheet.setReceiverDestination(waybill.getReceiverDestination());
				}
				if (sheet.getTransportTypeId() == null) {
					sheet.setTransportTypeId(waybill.getTransportTypeId());
				}
				if (sheet.getPickupMethodId() == null) {
					sheet.setPickupMethodId(waybill.getPickupMethodId());
				}
				if (sheet.getShippingMethodId() == null) {
					sheet.setShippingMethodId(waybill.getShippingMethodId());
				}
				if (sheet.getGoodsPayment() <= 0 && waybill.getGoodsPayment() != null) {
					sheet.setGoodsPayment(waybill.getGoodsPayment());
				}
				if (sheet.getCollectAmount() <= 0 && waybill.getCollectAmount() != null) {
					sheet.setCollectAmount(waybill.getCollectAmount());
				}
				if (StringUtils.isBlank(sheet.getBackBillRemark())) {
					sheet.setBackBillRemark(waybill.getBackBillRemark());
				}
			}
		}
		return entities;
	}

	/**
	 * 签收站刷新目的地
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/signbranchtoreceiverdest", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> signBranchToReceiverDest(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 批量刷新-签收站刷新目的地");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		Map<String, Object> branchSettingParamsMap = null;
		try {
			for (AccountSheet sheet : entities.getMain()) {
				branchSettingParamsMap = new HashMap<String, Object>();
				branchSettingParamsMap.put("branchCode", sheet.getSignBranch());
				List<IDynamicEntity> settings = dynamicEntityService.find(tenantId, "pub_branchsetting", branchSettingParamsMap);
				if (settings != null && settings.size() > 0) {
					IDynamicEntity setting = settings.get(0);
					Object settingObj = setting.get("defaultDestination");
					if (settingObj != null && !"".equals(settingObj)) {
						sheet.setReceiverDestination(settingObj.toString());
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return entities;
	}

	/**
	 * 运单目的地刷新目的地
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/waybilldesttodest", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> waybillDestToDest(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 批量刷新-运单目的地刷新目的地");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();

		WayBill waybill = null;
		List<WayBill> waybills = null;
		for (AccountSheet sheet : entities.getMain()) {
			try {
				waybills = waybillService.findWayBillNo(tenantId, sheet.getWaybillNo());
			} catch (SQLException e) {
				e.printStackTrace();
			}

			if (waybills != null && waybills.size() > 0) {
				waybill = waybills.get(0);
				if (StringUtils.isNotBlank(waybill.getReceiverDestination())) {
					sheet.setReceiverDestination(waybill.getReceiverDestination());
				}
			}
		}
		return entities;
	}

	/**
	 * 封装成功后返回信息
	 *
	 * @return Map<String, Object>
	 */
	private static Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}
