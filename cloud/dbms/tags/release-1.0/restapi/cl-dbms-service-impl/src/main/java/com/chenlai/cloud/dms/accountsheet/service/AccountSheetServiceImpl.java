/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.accountsheet.dao.IAccountSheetDao;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetDetail;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetObj;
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
		String waybillNo = accountSheet.getWaybillNo();
		String center = accountSheet.getCenter();
		boolean isEBMS = accountSheet.isEBMS();
		if (!exist(tenantId, orderNo, waybillNo, center, isEBMS)) {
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
	public List<AccountSheet> find(List<AccountSheet> accountSheets, boolean isEBMS) {
		// 1. 如果查询条件为空，就返回空
		if (accountSheets == null || accountSheets.size() == 0) {
			return null;
		}
		// 2. 查询每个财务中心的数据，然后把查询结果合集
		List<AccountSheet> sheets = new ArrayList<AccountSheet>();
		HashSet<AccountSheet> sheetSet = new HashSet<AccountSheet>();
		for (int i = 0, count = accountSheets.size(); i < count; i++) {
			AccountSheet criteria = accountSheets.get(i);
			List<AccountSheet> signSheets = accountSheetDao.find(criteria);
			for (AccountSheet tempAccountSheet : signSheets) {
				sheetSet.add(tempAccountSheet);
			}
		}
		sheets.addAll(sheetSet);
		// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
		// 只有当key的内存地址相等时才认为是重复,所以这里用new String(orderNo)作为key
		List<String> orderNos = null;
		if (isEBMS) {
			orderNos = accountSheets.get(0).getWaybillNos();
		} else {
			orderNos = accountSheets.get(0).getOrderNos();
		}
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

	/**
	 * 账单统计查询
	 *
	 * @param tenantId 租户id
	 * @param accountSheetObj 账单统计实体类
	 */
	@Override
	public List<AccountSheetObj> accountSheetstatisticsQuery(Integer tenantId, String queryType, AccountSheetObj accountSheetObj) {
		List<AccountSheetObj> accountSheetJList = new ArrayList<AccountSheetObj>();
		List<AccountSheetObj> accountSheetPList = new ArrayList<AccountSheetObj>();
		if (queryType.equals("C")) {
			accountSheetJList = accountSheetDao.accountSheetStatisticsBranchJQuery(accountSheetObj);
			accountSheetPList = accountSheetDao.accountSheetStatisticsBranchPQuery(accountSheetObj);
		} else {
			accountSheetJList = accountSheetDao.accountSheetStatisticsTimeJQuery(accountSheetObj);
			accountSheetPList = accountSheetDao.accountSheetStatisticsTimePQuery(accountSheetObj);
		}
		TreeMap<String, List<AccountSheetObj>> accountSheetMap = new TreeMap<String, List<AccountSheetObj>>();
		if (queryType.equals("C")) {
			for (AccountSheetObj accountSheetTempObj : accountSheetJList) {
				List<AccountSheetObj> tempList = accountSheetMap.get(accountSheetTempObj.getPreSiteCode());
				if (tempList == null) {
					tempList = new ArrayList<AccountSheetObj>();
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getPreSiteCode(), tempList);
				} else {
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getPreSiteCode(), tempList);
				}
			}
			for (AccountSheetObj accountSheetTempObj : accountSheetPList) {
				List<AccountSheetObj> tempList = accountSheetMap.get(accountSheetTempObj.getNextSiteCode());
				if (tempList == null) {
					tempList = new ArrayList<AccountSheetObj>();
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getNextSiteCode(), tempList);
				} else {
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getNextSiteCode(), tempList);
				}
			}
		} else {
			for (AccountSheetObj accountSheetTempObj : accountSheetJList) {
				List<AccountSheetObj> tempList = accountSheetMap.get(accountSheetTempObj.getCreateTime());
				if (tempList == null) {
					tempList = new ArrayList<AccountSheetObj>();
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getCreateTime(), tempList);
				} else {
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getCreateTime(), tempList);
				}
			}
			for (AccountSheetObj accountSheetTempObj : accountSheetPList) {
				List<AccountSheetObj> tempList = accountSheetMap.get(accountSheetTempObj.getCreateTime2());
				if (tempList == null) {
					tempList = new ArrayList<AccountSheetObj>();
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getCreateTime2(), tempList);
				} else {
					tempList.add(accountSheetTempObj);
					accountSheetMap.put(accountSheetTempObj.getCreateTime2(), tempList);
				}
			}
		}

		return getAccountSheetList(accountSheetMap, accountSheetObj);

	}

	/**
	 * 合并寄件派件列表
	 *
	 * @param accountSheetMap
	 * @param accountSheetObj
	 * @return
	 */
	private List<AccountSheetObj> getAccountSheetList(TreeMap<String, List<AccountSheetObj>> accountSheetMap, AccountSheetObj accountSheetObj) {
		List<AccountSheetObj> accountSheetList = new ArrayList<AccountSheetObj>();
		for (String key : accountSheetMap.keySet()) {
			List<AccountSheetObj> tempList = accountSheetMap.get(key);
			if (tempList.size() > 1) {
				accountSheetList.add(getAccountSheetObj(tempList.get(0), tempList.get(1), accountSheetObj));
			} else {
				accountSheetList.add(getAccountSheetObj(tempList.get(0), null, accountSheetObj));
			}
		}
		return accountSheetList;
	}

	/**
	 * 合并寄件派件对象(注意派件寄件的位置)
	 *
	 * @param accountSheetMap
	 * @param accountSheetObj
	 * @return
	 */
	private AccountSheetObj getAccountSheetObj(AccountSheetObj accountSheetObj1, AccountSheetObj accountSheetObj2, AccountSheetObj critAccountSheetObj) {
		if (accountSheetObj2 == null) {
			if (accountSheetObj1.getNextSiteCode() != null) {// 从list中取出来不知道顺序
				accountSheetObj1.setBranchCode(accountSheetObj1.getNextSiteCode());
			} else {
				accountSheetObj1.setBranchCode(accountSheetObj1.getPreSiteCode());
			}
			if (accountSheetObj1.getCreateTime2() != null) {
				accountSheetObj1.setTime(accountSheetObj1.getCreateTime2());
			} else {
				accountSheetObj1.setTime(accountSheetObj1.getCreateTime());
			}
			accountSheetObj1.setTotal3(accountSheetObj1.getArTransferFee() - accountSheetObj1.getCollectAmount() + accountSheetObj1.getPremium());
			accountSheetObj1.setOrdertTmeStart(critAccountSheetObj.getOrdertTmeStart());
			accountSheetObj1.setOrdertTmeEnd(critAccountSheetObj.getOrdertTmeEnd());
			accountSheetObj1.setQueryType(critAccountSheetObj.getQueryType());
			return accountSheetObj1;
		} else {
			accountSheetObj1.setTotal2(accountSheetObj2.getTotal2());
			accountSheetObj1.setCollectAmount2(accountSheetObj2.getCollectAmount2());
			accountSheetObj1.setApDeliveryFee(accountSheetObj2.getApDeliveryFee());

			accountSheetObj1.setBranchCode(accountSheetObj1.getPreSiteCode());
			accountSheetObj1.setTime(accountSheetObj1.getCreateTime());
			accountSheetObj1.setTotal3(accountSheetObj1.getArTransferFee() - accountSheetObj1.getCollectAmount() + accountSheetObj1.getPremium()
					- accountSheetObj2.getApDeliveryFee() + accountSheetObj2.getCollectAmount2());

			accountSheetObj1.setOrdertTmeStart(critAccountSheetObj.getOrdertTmeStart());
			accountSheetObj1.setOrdertTmeEnd(critAccountSheetObj.getOrdertTmeEnd());
			accountSheetObj1.setQueryType(critAccountSheetObj.getQueryType());
			return accountSheetObj1;
		}

	}

	/**
	 * 账单详细查询
	 *
	 * @param tenantId 租户id
	 * @param accountSheetObj 账单统计实体类
	 */
	@Override
	public List<AccountSheet> accountSheetstatisticsDetailQuery(Integer tenantId, String queryType, AccountSheet accountSheet) {

		return accountSheetDao.findDetailSheet(accountSheet);

	}

	@Override
	public boolean exist(Integer tenantId, String orderNo, String waybillNo, String center, boolean isEBMS) {
		AccountSheet sheets = accountSheetDao.findAccountSheetByOrderNo(tenantId, orderNo, waybillNo, center, isEBMS);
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
		return accountSheetDao.findAccountSheetByOrderNo(tenantId, orderNo, null, null, false);
	}

	@Override
	public void batchUpdateSign(Integer tenantId, Integer signState, String signBranch, List<SignBill> signBillList) {
		accountSheetDao.batchUpdateSign(tenantId, signState, signBranch, signBillList);
	}
}
