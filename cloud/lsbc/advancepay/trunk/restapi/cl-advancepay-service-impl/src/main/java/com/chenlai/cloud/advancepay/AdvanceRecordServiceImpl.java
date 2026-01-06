/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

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

	@Override
	public void save(AdvanceRecord advanceRecord) {
		advanceRecordDao.save(advanceRecord);
	}

	@Override
	public boolean saveAdvanceRecord(AdvanceRecord advanceRecord) {
		try {
			// 验证数据
			Boolean verifyResult = this.verifySaveData(advanceRecord);
			if (!verifyResult) {
				return false;
			}
			// 保存数据
			this.saveData(advanceRecord);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	private void saveData(AdvanceRecord advanceRecord) {
		// 获取流水号
		advanceRecord.setRecordNo(this.getRecordNo(advanceRecord.getTenantId(), advanceRecord.getBranchCode()));

		// 保存台账
		this.save(advanceRecord);

		// 更新账户余额
		advanceAccountDao.updateCurrentBalance(advanceRecord);
	}

	private Boolean verifySaveData(AdvanceRecord advanceRecord) {
		// 验证预付款账户类型
		if (advanceRecord.getAccountType() == null) {
			return false;
		}
		// 查询网点是否开通了预付款服务
		if (!branchIsOpenAccount(advanceRecord)) {
			return false;
		}

		// 检测账单日期必须要大于账户启用时间
		Date sheetTime = advanceRecord.getAccountSheetDate();
		Date startTime = null;
		startTime = getAdvanceAccount(advanceRecord.getTenantId(), advanceRecord.getCenter(), advanceRecord.getBranchCode());

		if (sheetTime != null && startTime != null) {
			if (sheetTime.getTime() < startTime.getTime()) {
				return false;
			}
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
		} else {
			Date result = null;
			try {
				String maxDate = "3000-01-01 00:00:00";// 本代码有效期到3000年；过期不维护，不谢！
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				result = sdf.parse(maxDate);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			return result;
		}
	}

	/**
	 * 查询网点该预付款账户是否正常
	 *
	 * @param advanceRecord
	 * @return
	 */
	private boolean branchIsOpenAccount(AdvanceRecord advanceRecord) {
		AdvanceAccount advanceAccount = new AdvanceAccount();
		advanceAccount.setTenantId(advanceRecord.getTenantId());
		advanceAccount.setBranchCode(advanceRecord.getBranchCode());
		advanceAccount.setAccountType(advanceRecord.getAccountType());
		advanceAccount.setAccountType(advanceRecord.getAccountType());
		String accountId = advanceRecord.getAccountId();
		if (accountId != null && !"".equals(accountId)) {
			advanceAccount.setAccountId(Integer.valueOf(accountId));
		}
		List<AdvanceAccount> advanceAccouts = advanceAccountDao.findAdvanceAccount(advanceAccount);
		if (CollectionUtils.isEmpty(advanceAccouts)) {
			return false;
		}
		if (advanceAccouts.size() == 1) {// 匹配到了唯一对应的预付款账户，返回true
			advanceRecord.setAccountId(advanceAccouts.get(0).getAccountId().toString());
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
			if (StringUtils.isEmpty(advanceRecord.getAccountType().toString())) {
				throw new CLException("a001");
			}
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
	private String getRecordNo(Integer tenantId, String branchCode) {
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
	public void saveAdvanceRecords(List<AdvanceRecord> advanceRecords) {
		Iterator<AdvanceRecord> iterator = advanceRecords.iterator();
		while (iterator.hasNext()) {
			AdvanceRecord advanceRecord = iterator.next();
			Boolean verifyResult = this.verifySaveData(advanceRecord);
			if (verifyResult) {
				this.saveData(advanceRecord);// 验证成功就保存
			} else {
				throw new CLException("a005");// 验证不通过就抛异常回滚
			}
		}
	}
}
