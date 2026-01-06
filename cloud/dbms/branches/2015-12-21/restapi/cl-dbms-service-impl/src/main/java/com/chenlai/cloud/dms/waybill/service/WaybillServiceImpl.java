/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.service.IAccountSheetService;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.waybill.dao.IWaybillDao;
import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.dms.waybill.entity.WaybillChildbill;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * DMS运单实现类
 * 
 * @author swing.luo
 */
@Service("waybillService")
public class WaybillServiceImpl implements IWaybillService {

	@Autowired
	private IWaybillDao waybillDao;

	@Autowired
	private IWaybillChildbillService waybillChildbillService;

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IBranchService branchService;

	@Override
	public void saveWaybills(Integer tenantId, List<Waybill> waybills) {
		if (waybills == null || waybills.isEmpty()) {
			return;
		}
		// 判断单号数据库是否存在
		List<String> waybillNos = this.queryInCodes(tenantId, waybills);
		if (waybillNos != null && !waybillNos.isEmpty()) {
			throw new CLException("eb0001", new String[] { StringUtils.join(waybillNos, ",") });
		}
		// 保存存子单号
		saveChildbills(tenantId, waybills);
		waybillDao.saveWaybills(waybills);

		// 保存账单、货款
		saveAccountAndGoodsPayment(tenantId, waybills);
	}

	/**
	 * 
	 * 保存子弹信息
	 *
	 */
	private void saveChildbills(Integer tenantId, List<Waybill> waybills) {
		List<WaybillChildbill> childbills = paserChildbills(waybills);
		if (childbills == null || childbills.isEmpty()) {
			return;
		}
		// 判断子单号数据库是否存在
		List<String> childNos = waybillChildbillService.queryInCodes(tenantId, childbills);
		if (childNos != null && !childNos.isEmpty()) {
			throw new CLException("eb0003", new String[] { StringUtils.join(childNos, ",") });
		}
		waybillChildbillService.saveList(childbills);
	}

	/**
	 * 
	 * 解析子单号
	 *
	 * @param waybills
	 * @return
	 */
	public List<WaybillChildbill> paserChildbills(List<Waybill> waybills) {
		if (waybills == null || waybills.isEmpty()) {
			return null;
		}
		List<WaybillChildbill> childbills = new ArrayList<WaybillChildbill>();
		Set<String> billNoSet = new HashSet<String>();
		WaybillChildbill childBill = null;
		for (Waybill bill : waybills) {
			String subBackBillNo = bill.getSubBackBillNo();
			if (StringUtils.isNotBlank(subBackBillNo)) {
				String[] subNos = StringUtils.split(subBackBillNo, ",");
				for (String childBillNo : subNos) {
					childBillNo = StringUtils.trim(childBillNo);
					if (billNoSet.contains(childBillNo)) {
						// 判断子单号是否重复
						throw new CLException("eb0002", new String[] { childBillNo });
					}
					billNoSet.add(childBillNo);
					childBill = new WaybillChildbill();
					childBill.setWaybillNo(bill.getWaybillNo());
					childBill.setTenantId(bill.getTenantId());
					childBill.setChildBillNo(childBillNo);
					childbills.add(childBill);
				}
			}
		}
		return childbills;
	}

	/**
	 * 
	 * 保存账单、货款
	 *
	 */
	private void saveAccountAndGoodsPayment(Integer tenantId, List<Waybill> waybills) {
		AccountSheet sheet = new AccountSheet();
		Integer senderCustomerId;
		Double totalWeight = 0d;
		String waybillNo = null;
		// boolean isEBMS = tenantId == DMSConstant.EBMS_TENANTID;
		IDynamicEntity dynamicEntity = new DynamicEntity();
		Double goodsPayment = 0d;
		String branchCode = null;
		Double apDeliveryFee = null;
		Double arGoodsPaymentFee = null;
		Double arCollectFee = null;
		Double arTransferFee = null;
		Double premium = null;
		for (Waybill waybill : waybills) {
			// 对账单的产生
			senderCustomerId = waybill.getSenderCustomerId();
			totalWeight = waybill.getTotalWeight();
			waybillNo = waybill.getWaybillNo();
			branchCode = waybill.getBranchCode();
			apDeliveryFee = waybill.getApDeliveryFee();
			arGoodsPaymentFee = waybill.getArGoodsPaymentFee();
			arCollectFee = waybill.getArCollectFee();
			arTransferFee = waybill.getArTransferFee();
			premium = waybill.getPremium();
			if (senderCustomerId != null) {
				sheet.setClientCode(senderCustomerId.toString());
			}
			sheet.setCreateTime(DateUtil.getNow());
			if (totalWeight != null) {
				sheet.setWeight(totalWeight);
			}
			sheet.setTenantId(tenantId);
			sheet.setBranchCode(branchCode);
			sheet.setWaybillNo(waybillNo);
			sheet.setQuantity(waybill.getTotalQuantity());
			sheet.setScanner(waybill.getCreatorCode());
			sheet.setSheetNo(waybillNo);
			sheet.setOrderNo(waybillNo);
			sheet.setCenter(waybill.getSettlementCenter());
			sheet.setSheetState(AccountSheet.sheetSate.NOTTOTAKE.getValue());
			sheet.setConfirmState(AccountSheet.confirmState.UNCONFIRMED.getValue());
			if (apDeliveryFee != null) {
				sheet.setApDeliveryFee(apDeliveryFee);
			}
			if (arGoodsPaymentFee != null) {
				sheet.setArGoodsPaymentFee(arGoodsPaymentFee);
			}

			if (arCollectFee != null) {
				sheet.setArCollectFee(arCollectFee);
			}
			if (arTransferFee != null) {
				sheet.setArTransferFee(arTransferFee);
			}
			if (premium != null) {
				sheet.setPremium(premium);
			}
			accountSheetService.add(sheet);

			// 货款的产生
			goodsPayment = waybill.getGoodsPayment();
			// 当货款为不为null时
			if (goodsPayment != null) {
				dynamicEntity.put("tenantId", tenantId);
				dynamicEntity.put("waybillNo", waybillNo);
				dynamicEntity.put("branchCode", branchCode);
				dynamicEntity.put("paymentGoods", goodsPayment);
				dynamicEntity.put("collectState", 0);// 可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收；
				dynamicEntity.put("payMethod", waybill.getGoodsPaymethod());
				dynamicEntity.put("updateTime", DateUtil.getNow());
				dynamicEntity.put("creator", waybill.getUserId());
				dynamicEntity.put("signStatus", 0);// 0-未签收；1-签收
				dynamicEntity.put("senderCustomerId", waybill.getSenderCustomerId());
				dynamicEntity.put("dispatchBranch", waybill.getReceiverBranch());
				dynamicEntity.put("belongCenter", waybill.getSenderBranch());
				goodsPayMentCollectService.insertPayMentCollect(dynamicEntity);
			}
		}
	}

	@Override
	public Waybill findWaybillByWaybillNo(Integer tenantId, String waybillNo) {
		return waybillDao.findWaybillByWaybillNo(tenantId, waybillNo);
	}

	@Override
	public List<String> queryInCodes(Integer tenantId, List<Waybill> waybills) {
		return waybillDao.queryInCodes(tenantId, waybills);
	}

	@Override
	public List<IDynamicEntity> findWaybill(Map<String, Object> param) {
		List<String> branchCodeList = new ArrayList<String>();
		if ((String) param.get("dispatchBranch") == null) {

			// branchCodeList.add((String) param.get("dispatchBranch"));
			String branchCode = (String) param.get("branchCode");
			Integer tenantId = (Integer) param.get("tenantId");

			List<Branch> Tbranch = branchService.findBranchAndSubBranch(branchCode, tenantId);
			for (Branch branch : Tbranch) {
				branchCodeList.add(branch.getBranchCode());
			}
			param.put("branchCodes", branchCodeList);
			param.put("createbranchBode", branchCode);
		}

		return waybillDao.findWaybills(param);
	}

	@Override
	public List<IDynamicEntity> findWaybillDetailById(Map<String, Object> param) {
		return waybillDao.findWaybillDetailById(param);
	}

	@Override
	public boolean waybillUpdate(List<? extends IDynamicEntity> list) {
		for (IDynamicEntity entity : list) {
			waybillDao.waybillUpdate(entity);
		}
		return true;
	}
}
