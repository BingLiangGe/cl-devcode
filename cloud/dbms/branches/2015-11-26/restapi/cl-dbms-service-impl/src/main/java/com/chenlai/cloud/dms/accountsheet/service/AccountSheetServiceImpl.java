/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.accountsheet.dao.IAccountSheetDao;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetDetail;
import com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 对账单业务实现类
 * 
 * @author jerry.chen
 */

@Service("accountSheetService")
public class AccountSheetServiceImpl implements IAccountSheetService {

	@Autowired
	private IAccountSheetDao accountSheetDao;

	@Override
	public void add(AccountSheet accountSheet) {
		Integer tenantId = accountSheet.getTenantId();
		String orderNo = accountSheet.getOrderNo();
		if (!exist(tenantId, orderNo)) {
			accountSheetDao.add(accountSheet);
		}
	}

	@Override
	public void update(AccountSheet accountSheet) {
		accountSheetDao.update(accountSheet);
	}

	@Override
	public void delete(Integer tenantId, Integer sheetId) {
		accountSheetDao.delete(tenantId, sheetId);
	}

	@Override
	public List<AccountSheet> find(List<AccountSheet> accountSheets) {
		// 1. 如果查询条件为空，就返回空
		if (accountSheets == null || accountSheets.size() == 0) {
			return null;
		}
		// 2. 查询每个财务中心的数据，然后把查询结果合集
		List<AccountSheet> sheets = new ArrayList<AccountSheet>();
		for (int i = 0, count = accountSheets.size(); i < count; i++) {
			AccountSheet criteria = accountSheets.get(i);
			List<AccountSheet> signSheets = accountSheetDao.find(criteria);
			sheets.addAll(signSheets);
		}

		// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
		// 只有当key的内存地址相等时才认为是重复,所以这里用new String(orderNo)作为key
		List<String> orderNos = accountSheets.get(0).getOrderNos();
		if (orderNos != null && orderNos.size() > 0) {

			IdentityHashMap<String, AccountSheet> sheetMap = new IdentityHashMap<String, AccountSheet>();
			for (AccountSheet acc : sheets) {
				sheetMap.put(new String(acc.getOrderNo()), acc);
			}

			// 清空库存List，重新排序后再依次放入
			sheets.clear();

			Iterator<String> iterator = null;
			for (String orderNo : orderNos) {
				iterator = sheetMap.keySet().iterator();
				while (iterator.hasNext()) {
					String key = iterator.next();
					if (orderNo.equals(key)) {
						sheets.add(sheetMap.get(key));
					}
				}
			}
		}

		return sheets;
	}

	@Override
	public void save(List<AccountSheet> main) {

		List<AccountSheet> deleteList = ChangedEntitySplitter.getDeletedEntity(main);
		List<AccountSheet> updateList = ChangedEntitySplitter.getUpdatedEntity(main);

		if (deleteList != null && deleteList.size() > 0) {
			for (AccountSheet sheet : deleteList) {
				if (sheet.getSheetId() == null && sheet.getSheetId() < 0) {
					throw new CLException("d8002");// 删除失败，对账单主键数据缺失
				}
				this.delete(sheet.getTenantId(), sheet.getSheetId());
			}
		}

		if (updateList != null && updateList.size() > 0) {
			for (AccountSheet sheet : updateList) {
				this.update(sheet);
			}
		}
	}

	@Override
	public boolean exist(Integer tenantId, String orderNo) {
		AccountSheet sheets = accountSheetDao.findAccountSheetByOrderNo(tenantId, orderNo);
		return sheets != null;
	}

	@Override
	public List<BranchShipmentsStatics> findBranchShipmentsStatics(BranchShipmentsStatics branchShipmentsStatics) {
		return accountSheetDao.findBranchShipmentsStatics(branchShipmentsStatics);
	}

	@Override
	public List<AccountSheetDetail> findAccountSheetDetail(Integer tenantId, String branchCode, Date createStartTime, Date createEndTime,
			String statustr) {
		return accountSheetDao.findAccountSheetDetail(tenantId, branchCode, createStartTime, createEndTime, statustr);
	}

	@Override
	public List<AccountSheet> updateByorderNo(List<AccountSheet> accountSheets, Integer userId) {
		for (AccountSheet accountSheet : accountSheets) {
			if (accountSheet.getConfirmState() == AccountSheet.confirmState.UNCONFIRMED.getValue()) {
				accountSheet.setConfirmState(AccountSheet.confirmState.CONFIRMED.getValue());
				accountSheet.setConfirmer(userId);
				accountSheet.setConfirmTime(DateUtil.getNow());
				update(accountSheet);
			}
		}
		return null;
	}

	@Override
	public void updateSign(Integer tenantId, String orderNo, Integer signState, String signBranch, Date signDate) {
		accountSheetDao.updateSign(tenantId, orderNo, signState, signBranch, signDate);
	}

	@Override
	public List<BranchShipmentsStatics> findBranchShipmentsStaticsByBranch(BranchShipmentsStatics branchShipmentsStatics) {
		return accountSheetDao.findBranchShipmentsStaticsByBranch(branchShipmentsStatics);
	}

	@Override
	public List<BranchShipmentsStatics> findBranchShipmentsStaticsByDate(BranchShipmentsStatics branchShipmentsStatics) {
		return accountSheetDao.findBranchShipmentsStaticsByDate(branchShipmentsStatics);
	}

	@Override
	public AccountSheet findAccountSheetByOrderNo(Integer tenantId, String orderNo) {
		return accountSheetDao.findAccountSheetByOrderNo(tenantId, orderNo);
	}

	@Override
	public void batchUpdateSign(Integer tenantId, Integer signState, String signBranch, List<SignBill> signBillList) {
		accountSheetDao.batchUpdateSign(tenantId, signState, signBranch, signBillList);
	}
}
