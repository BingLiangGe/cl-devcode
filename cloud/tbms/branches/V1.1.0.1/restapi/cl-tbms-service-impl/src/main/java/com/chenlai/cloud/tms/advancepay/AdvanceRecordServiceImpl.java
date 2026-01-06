/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.accountsheet.AccountSheet;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 预付款台账实现类
 * 
 * @author Summer.Wu
 */
@Service("advanceRecordService")
public class AdvanceRecordServiceImpl implements IAdvanceRecordService {

	@Autowired
	private IAdvanceRecordDao advanceRecordDao;

	@Autowired
	private IAdvanceAccountDao advanceAccountDao;

	// 单号生成服务
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	private static final Integer ADCANCERECORD_DATAFROM_SYSTEM = 1;

	@Autowired
	private IWayBillService wayBillService;

	@Override
	public void save(AdvanceRecord advanceRecord) {
		advanceRecordDao.save(advanceRecord);
	}

	@Override
	public boolean saveAdvanceRecord(AdvanceRecord advanceRecord) {
		try {
			// 查询网点是否开通了预付款服务
			if (!branchIsOpenAccount(advanceRecord)) {
				return false;
			}

			// 检测账单日期必须要大于账户启用时间
			Date sheetTime = advanceRecord.getAccountSheetDate();
			Date startTime = getAdvanceAccount(advanceRecord.getTenantId(), advanceRecord.getCenter(), advanceRecord.getBranchCode());
			if (sheetTime != null && startTime != null) {
				if (sheetTime.getTime() < startTime.getTime()) {
					return false;
				}
			}

			String feeCode = advanceRecord.getFeeCode();
			// 派件费需要签收之后才能转预付款
			if ("CL3".equals(feeCode) || "CL12".equals(feeCode)) {
				List<WayBill> wayBills = wayBillService.findWayBillNo(advanceRecord.getTenantId(), advanceRecord.getWayBillNo());

				if (wayBills == null || wayBills.size() == 0) {
					return false;
				}

				if (wayBills != null && wayBills.size() > 0) {
					WayBill bill = wayBills.get(0);
					if (bill.getState() != IWayBillService.WAYBILL_STATE_ON_SIGNED) {
						return false;
					}
				}
			}

			// 获取流水号
			advanceRecord.setRecordNo(getRecordNo());

			// 保存台账
			this.save(advanceRecord);

			// 更新账户余额
			advanceAccountDao.updateCurrentBalance(advanceRecord);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	private Date getAdvanceAccount(int tenantId, String center, String branchCode) {
		AdvanceAccount advanceAccount = new AdvanceAccount();
		advanceAccount.setTenantId(tenantId);
		advanceAccount.setCenter(center);
		advanceAccount.setBranchCode(branchCode);
		List<AdvanceAccount> advanceAccouts = advanceAccountDao.findAdvanceAccount(advanceAccount);
		if (advanceAccouts != null && advanceAccouts.size() > 0) {
			return advanceAccouts.get(0).getStartTime();
		}
		return null;
	}

	/**
	 * 查询网点是否开通了预付款服务
	 *
	 * @param advanceRecord
	 * @return
	 */
	private boolean branchIsOpenAccount(AdvanceRecord advanceRecord) {
		AdvanceAccount advanceAccount = new AdvanceAccount();
		advanceAccount.setTenantId(advanceRecord.getTenantId());
		advanceAccount.setBranchCode(advanceRecord.getBranchCode());
		advanceAccount.setAccountState("1");
		List<AdvanceAccount> advanceAccouts = advanceAccountDao.findAdvanceAccount(advanceAccount);
		if (CollectionUtils.isEmpty(advanceAccouts)) {
			return false;
		}
		if (advanceAccouts.size() > 0) {
			return true;
		}
		return false;
	}

	@Override
	public List<AdvanceRecord> findByEntity(AdvanceRecord advanceRecord) {
		return advanceRecordDao.findByEntity(advanceRecord);
	}

	@Override
	public void saveRedState(List<AdvanceRecord> advanceRecords, Integer userId) {
		for (AdvanceRecord advanceRecord : advanceRecords) {
			if (advanceRecord.getCenterRedState() == 2) {// 由未读改已读
				advanceRecord.setCenterRedState(1);// 已读
				advanceRecord.setCenterRedTime(new Date());
				advanceRecord.setCenterRedUser(userId);
			}
			if (advanceRecord.getCenterRedState() == 3) {// 由已读改未读
				advanceRecord.setCenterRedState(0);// 未读
				advanceRecord.setCenterRedTime(null);
				advanceRecord.setCenterRedUser(null);
			}
			if (advanceRecord.getBranchRedState() == 2) {// 由未读改已读
				advanceRecord.setBranchRedState(1);// 已读
				advanceRecord.setBranchRedTime(new Date());
				advanceRecord.setBranchRedUser(userId);
			}
			if (advanceRecord.getBranchRedState() == 3) {// 由已读改未读
				advanceRecord.setBranchRedState(0);// 未读
				advanceRecord.setBranchRedTime(null);
				advanceRecord.setBranchRedUser(null);
			}
			advanceRecordDao.saveRedState(advanceRecord);
		}
	}

	/**
	 *
	 * 获取预付款流水号
	 *
	 * @return 预付款流水号
	 */
	private String getRecordNo() {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 依据单号规则，产生预付款流水号
		String recordNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", branchCode);
			dynamicEntity.setValue("systemDate", new Date());
			recordNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "fin_advancerecord", "recordno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}

		return recordNo;
	}

	@Override
	public void saveAdvanceRecord(AccountSheet sheet, boolean ignoreFeeType) {
		Map<String, Double> feeMap = new HashMap<String, Double>();
		if (sheet.getArTransferFee() != 0) {
			feeMap.put("arTransferFee", sheet.getArTransferFee());
		}
		if (sheet.getArCollectFee() != 0) {
			feeMap.put("arCollectFee", sheet.getArCollectFee());
		}
		if (sheet.getArGoodsPaymentFee() != 0) {
			feeMap.put("arGoodsPaymentFee", sheet.getArGoodsPaymentFee());
		}
		if (sheet.getApDeliveryFee() != 0) {
			feeMap.put("apDeliveryFee", sheet.getApDeliveryFee());
		}
		if (sheet.getArOtherFee() != 0) {
			feeMap.put("arOtherFee", sheet.getArOtherFee());
		}
		if (sheet.getApOtherFee() != 0) {
			feeMap.put("apOtherFee", sheet.getApOtherFee());
		}

		Iterator<String> it = feeMap.keySet().iterator();
		AdvanceRecord advanceRecord = null;
		while (it.hasNext()) {
			String key = it.next();
			double fee = feeMap.get(key);
			if (StringUtils.isNotBlank(sheet.getPreSiteCode())) {
				advanceRecord = new AdvanceRecord();
				advanceRecord.setTenantId(sheet.getTenantId());
				advanceRecord.setWayBillNo(sheet.getWaybillNo());
				advanceRecord.setDataFrom(ADCANCERECORD_DATAFROM_SYSTEM);
				advanceRecord.setOperator(sheet.getLastModifier());
				advanceRecord.setAccountSheetDate(sheet.getCreateTime());
				advanceRecord.setSendDate(sheet.getCreateTime());
				if ("apDeliveryFee".equals(key) || "apOtherFee".equals(key)) {
					// 应付款：中心对网点付款，相对网点来说是收钱所以是正数
					advanceRecord.setAmount(fee);
					advanceRecord.setBranchCode(sheet.getNextSiteCode());
					advanceRecord.setCenter(sheet.getNextSiteCenter());
					advanceRecord.setFeeCode("apDeliveryFee".equals(key) ? "CL3" : "CL12");
				} else {
					// 应收款：中心对网点收款，相对网点来说是扣钱所以为负数
					advanceRecord.setAmount(ignoreFeeType ? fee : (fee * (-1)));
					advanceRecord.setBranchCode(sheet.getPreSiteCode());
					advanceRecord.setCenter(sheet.getPreSiteCenter());
					if ("arTransferFee".equals(key)) {
						advanceRecord.setFeeCode("CL2");
					} else if ("arCollectFee".equals(key)) {
						advanceRecord.setFeeCode("CL5");
					} else if ("arGoodsPaymentFee".equals(key)) {
						advanceRecord.setFeeCode("CL6");
					} else if ("arOtherFee".equals(key)) {
						advanceRecord.setFeeCode("CL11");
					}
				}
				this.saveAdvanceRecord(advanceRecord);
			}
		}

	}

	@Override
	public void saveCollectAmountAdvanceRecord(AccountSheet sheet, boolean isNextToCenter) {

		AdvanceRecord advanceRecord = new AdvanceRecord();
		advanceRecord.setTenantId(sheet.getTenantId());
		advanceRecord.setWayBillNo(sheet.getWaybillNo());
		advanceRecord.setDataFrom(ADCANCERECORD_DATAFROM_SYSTEM);
		advanceRecord.setOperator(sheet.getLastModifier());
		advanceRecord.setAccountSheetDate(new Date());
		advanceRecord.setSendDate(sheet.getCreateTime());
		advanceRecord.setFeeCode("CL7");

		// 如果是下一站给下一站财务中心返回到付款
		if (isNextToCenter) {
			advanceRecord.setBranchCode(sheet.getNextSiteCode());
			advanceRecord.setCenter(sheet.getNextSiteCenter());
			advanceRecord.setAmount(sheet.getCollectAmount() * -1);
			if (advanceRecord.getAmount() != null && advanceRecord.getAmount() != 0) {
				this.saveAdvanceRecord(advanceRecord);
			}
		} else {
			advanceRecord.setBranchCode(sheet.getPreSiteCode());
			advanceRecord.setCenter(sheet.getPreSiteCenter());
			advanceRecord.setAmount(sheet.getCollectAmount());
			if (advanceRecord.getAmount() != null && advanceRecord.getAmount() != 0) {
				this.saveAdvanceRecord(advanceRecord);
			}
		}
	}

	@Override
	public void saveDeliveryFeeAdvanceRecord(AccountSheet sheet, double amount, String feeCode) {
		AdvanceRecord advanceRecord = new AdvanceRecord();
		advanceRecord.setTenantId(sheet.getTenantId());
		advanceRecord.setWayBillNo(sheet.getWaybillNo());
		advanceRecord.setDataFrom(ADCANCERECORD_DATAFROM_SYSTEM);
		advanceRecord.setOperator(sheet.getLastModifier());
		advanceRecord.setAccountSheetDate(new Date());
		advanceRecord.setSendDate(sheet.getCreateTime());
		advanceRecord.setFeeCode(feeCode);
		advanceRecord.setBranchCode(sheet.getNextSiteCode());
		advanceRecord.setCenter(sheet.getNextSiteCenter());
		advanceRecord.setAmount(amount);
		if (advanceRecord.getAmount() != null && advanceRecord.getAmount() != 0) {
			this.saveAdvanceRecord(advanceRecord);
		}
	}
}
