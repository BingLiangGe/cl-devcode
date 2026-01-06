/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.accountsheet;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.tms.advancepay.IAdvanceRecordService;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 对账单业务实现类
 * 
 * @author jerry.chen
 */

@Service("accountSheetService")
public class AccountSheetServiceImpl implements IAccountSheetService {

	@Autowired
	private IAccountSheetDao accountSheetDao;

	@Autowired
	private IAdvanceRecordService advanceRecordService;

	@Autowired
	private IWayBillService wayBillService;

	@Override
	public void add(AccountSheet accountSheet) {
		Integer tenantId = accountSheet.getTenantId();
		String waybillNo = accountSheet.getWaybillNo();
		if (exist(tenantId, null, waybillNo)) {
			update(accountSheet);
		} else {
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
	public List<AccountSheet> find(AccountSheet accountSheet) {

		List<AccountSheet> sheets = accountSheetDao.find(accountSheet);

		// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
		// 只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
		if (accountSheet.getWaybillNos() != null && accountSheet.getWaybillNos().size() > 0) {

			IdentityHashMap<String, AccountSheet> sheetMap = new IdentityHashMap<String, AccountSheet>();
			for (AccountSheet acc : sheets) {
				sheetMap.put(new String(acc.getWaybillNo()), acc);
			}

			// 清空库存List，重新排序后再依次放入
			sheets.clear();

			Iterator<String> iterator = null;
			for (String wayBillNo : accountSheet.getWaybillNos()) {
				iterator = sheetMap.keySet().iterator();
				while (iterator.hasNext()) {
					String key = iterator.next();
					if (wayBillNo.equals(key)) {
						sheets.add(sheetMap.get(key));
					}
				}
			}
		}

		return sheets;
	}

	@Override
	public void updateFees(AccountSheet sheet) {

		// 修改之前的费用信息
		AccountSheet oldSheet = this.find(sheet.getTenantId(), sheet.getWaybillNo());
		if (oldSheet != null) {
			double oldArTransferFee = oldSheet.getArTransferFee();
			double oldArCollectFee = oldSheet.getArCollectFee();
			double oldArGoodsPaymentFee = oldSheet.getArGoodsPaymentFee();
			double oldApDeliveryFee = oldSheet.getApDeliveryFee();
			double oldArOtherFee = oldSheet.getArOtherFee();
			double oldApOtherFee = oldSheet.getApOtherFee();

			// 修改之后的费用
			double arTransferFee = sheet.getArTransferFee();
			double arCollectFee = sheet.getArCollectFee();
			double arGoodsPaymentFee = sheet.getArGoodsPaymentFee();
			double apDeliveryFee = sheet.getApDeliveryFee();
			double arOtherFee = sheet.getArOtherFee();
			double apOtherFee = sheet.getApOtherFee();

			// 没有改变的价格值赋为0，表示不需要新增预付款
			sheet.setArTransferFee(oldArTransferFee != arTransferFee ? (arTransferFee - oldArTransferFee) : 0);
			sheet.setArCollectFee(oldArCollectFee != arCollectFee ? (arCollectFee - oldArCollectFee) : 0);
			sheet.setArGoodsPaymentFee(oldArGoodsPaymentFee != arGoodsPaymentFee ? (arGoodsPaymentFee - oldArGoodsPaymentFee) : 0);
			sheet.setArOtherFee(oldArOtherFee != arOtherFee ? (arOtherFee - oldArOtherFee) : 0);
			sheet.setApDeliveryFee(oldApDeliveryFee != apDeliveryFee ? (apDeliveryFee - oldApDeliveryFee) : 0);
			sheet.setApOtherFee(oldApOtherFee != apOtherFee ? (apOtherFee - oldApOtherFee) : 0);

			sheet.setNextSiteCode(oldSheet.getNextSiteCode());
			sheet.setNextSiteCenter(oldSheet.getNextSiteCenter());

			sheet.setPreSiteCode(oldSheet.getPreSiteCode());
			sheet.setPreSiteCenter(sheet.getPreSiteCenter());

			advanceRecordService.saveAdvanceRecord(sheet, false);

			// 重新赋值，保证返回到页面的数据正确性
			sheet.setArTransferFee(arTransferFee);
			sheet.setArCollectFee(arCollectFee);
			sheet.setArGoodsPaymentFee(arGoodsPaymentFee);
			sheet.setApDeliveryFee(apDeliveryFee);
			sheet.setArOtherFee(arOtherFee);
			sheet.setApOtherFee(apOtherFee);
		}
	}

	@Override
	public void save(List<AccountSheet> main) {

		// 删除记录集合
		List<AccountSheet> deleteList = ChangedEntitySplitter.getDeletedEntity(main);
		// 修改记录集合
		List<AccountSheet> updateList = ChangedEntitySplitter.getUpdatedEntity(main);

		this.save(deleteList, updateList);
	}

	@Override
	public boolean exist(Integer tenantId, String branchCode, String waybillNo) {
		AccountSheet sheet = new AccountSheet();
		sheet.setTenantId(tenantId);
		sheet.setBranchCode(branchCode);
		sheet.setWaybillNo(waybillNo);
		List<AccountSheet> sheets = accountSheetDao.find(sheet);
		return sheets != null && sheets.size() > 0;
	}

	@Override
	public AccountSheet find(Integer tenantId, String waybillNo) {
		AccountSheet sheet = new AccountSheet();
		sheet.setTenantId(tenantId);
		sheet.setWaybillNo(waybillNo);
		List<AccountSheet> sheets = accountSheetDao.find(sheet);
		return sheets != null && sheets.size() > 0 ? sheets.get(0) : null;
	}

	@Override
	public AccountSheet findBySheetNo(Integer tenantId, String sheetNo) {
		return accountSheetDao.findBySheetNo(tenantId, sheetNo);
	}

	@Override
	public void confirm(List<AccountSheet> accountSheets) {
		if (accountSheets != null && accountSheets.size() > 0) {
			for (AccountSheet accountSheet : accountSheets) {
				accountSheetDao.confirm(accountSheet);
			}
		}
	}

	@Override
	public void save(List<AccountSheet> deleteList, List<AccountSheet> updateList) {
		// 用户登录信息
		UserSession user = UserSessionContext.getSessionContext();

		// 修改之前的记录
		AccountSheet oldSheet = null;
		AccountSheet reverseSheet = null;

		// 费用取反，用来消除或还原原来的费用
		double reverse = -1;

		// 删除账单，同时需要删除产生的对账单
		if (deleteList != null && deleteList.size() > 0) {
			// 还原费用
			for (AccountSheet sheet : deleteList) {
				if (sheet.getSheetId() == null && sheet.getSheetId() < 0) {
					throw new CLException("t70000");// 删除失败，对账单主键数据缺失
				}

				// 修改之前的费用信息
				oldSheet = this.findBySheetNo(sheet.getTenantId(), sheet.getSheetNo());
				if (oldSheet != null) {
					reverseSheet = new AccountSheet();
					reverseSheet.setTenantId(oldSheet.getTenantId());
					reverseSheet.setWaybillNo(oldSheet.getWaybillNo());
					reverseSheet.setPreSiteCode(oldSheet.getPreSiteCode());
					reverseSheet.setNextSiteCode(oldSheet.getNextSiteCode());
					reverseSheet.setLastModifier(user.getUserId());

					// 所有费用取反以消掉之前产生的预付款
					reverseSheet.setArTransferFee(oldSheet.getArTransferFee() * reverse);
					reverseSheet.setArCollectFee(oldSheet.getArCollectFee() * reverse);
					reverseSheet.setArGoodsPaymentFee(oldSheet.getArGoodsPaymentFee() * reverse);
					reverseSheet.setApDeliveryFee(oldSheet.getApDeliveryFee() * reverse);
					reverseSheet.setArOtherFee(oldSheet.getArOtherFee() * reverse);
					reverseSheet.setApOtherFee(oldSheet.getApOtherFee() * reverse);

					// 执行费用还原操作
					advanceRecordService.saveAdvanceRecord(sheet, true);
				}
				// 删除对账单
				this.delete(sheet.getTenantId(), sheet.getSheetId());
			}
		}

		// 修改账单信息，同时账单费用发生改变，预付款跟着也要改变
		if (updateList != null && updateList.size() > 0) {

			for (AccountSheet sheet : updateList) {
				oldSheet = this.find(sheet.getTenantId(), sheet.getWaybillNo());
				if (oldSheet != null) {

					// 修改之前的费用信息
					double oldArTransferFee = oldSheet.getArTransferFee();
					double oldArCollectFee = oldSheet.getArCollectFee();
					double oldArGoodsPaymentFee = oldSheet.getArGoodsPaymentFee();
					double oldApDeliveryFee = oldSheet.getApDeliveryFee();
					double oldArOtherFee = oldSheet.getArOtherFee();
					double oldApOtherFee = oldSheet.getApOtherFee();

					// 修改之后的费用
					double arTransferFee = sheet.getArTransferFee();
					double arCollectFee = sheet.getArCollectFee();
					double arGoodsPaymentFee = sheet.getArGoodsPaymentFee();
					double apDeliveryFee = sheet.getApDeliveryFee();
					double arOtherFee = sheet.getArOtherFee();
					double apOtherFee = sheet.getApOtherFee();

					reverseSheet = new AccountSheet();
					reverseSheet.setTenantId(sheet.getTenantId());
					reverseSheet.setWaybillNo(sheet.getWaybillNo());
					reverseSheet.setPreSiteCode(oldSheet.getPreSiteCode());
					reverseSheet.setNextSiteCode(oldSheet.getNextSiteCode());
					reverseSheet.setLastModifier(user.getUserId());

					boolean arChange = !oldSheet.getPreSiteCode().equals(sheet.getPreSiteCode());
					boolean apChange = !oldSheet.getNextSiteCode().equals(sheet.getNextSiteCode());

					// 判断上一站、下一站是否有改动,如有改动需将预付款还原，并且登记新修改上一站、下一站预付款
					if (!oldSheet.getPreSiteCode().equals(sheet.getPreSiteCode()) || !oldSheet.getNextSiteCode().equals(sheet.getNextSiteCode())) {

						// 上一站改动
						if (arChange) {
							// 还原之前登记的预付款
							reverseSheet.setArTransferFee(oldArTransferFee);
							reverseSheet.setArCollectFee(oldArCollectFee);
							reverseSheet.setArGoodsPaymentFee(oldArGoodsPaymentFee);
							reverseSheet.setArOtherFee(oldArOtherFee);
							reverseSheet.setApDeliveryFee(0);
							reverseSheet.setApOtherFee(0);
							reverseSheet.setCenter(oldSheet.getPreSiteCenter());
							reverseSheet.setPreSiteCenter(oldSheet.getPreSiteCenter());
							advanceRecordService.saveAdvanceRecord(reverseSheet, true);
						}

						// 下一站改动
						if (apChange) {
							reverseSheet.setArTransferFee(0);
							reverseSheet.setArCollectFee(0);
							reverseSheet.setArGoodsPaymentFee(0);
							reverseSheet.setArOtherFee(0);
							reverseSheet.setApDeliveryFee(oldApDeliveryFee * reverse);
							reverseSheet.setApOtherFee(oldApOtherFee * reverse);
							reverseSheet.setCenter(oldSheet.getNextSiteCenter());
							reverseSheet.setNextSiteCenter(oldSheet.getNextSiteCenter());
							advanceRecordService.saveAdvanceRecord(reverseSheet, true);
						}

						this.update(sheet);

						// 登记新修改上一站、下一站预付款
						if (arChange) {
							sheet.setArTransferFee(oldArTransferFee * reverse);
							sheet.setArCollectFee(oldArCollectFee * reverse);
							sheet.setArGoodsPaymentFee(oldArGoodsPaymentFee * reverse);
							sheet.setArOtherFee(oldArOtherFee * reverse);
							sheet.setApDeliveryFee(0);
							sheet.setApOtherFee(0);
							advanceRecordService.saveAdvanceRecord(sheet, true);
						}
						if (apChange) {
							sheet.setArTransferFee(0);
							sheet.setArCollectFee(0);
							sheet.setArGoodsPaymentFee(0);
							sheet.setArOtherFee(0);
							sheet.setApDeliveryFee(oldApDeliveryFee);
							sheet.setApOtherFee(oldApOtherFee);
							advanceRecordService.saveAdvanceRecord(sheet, true);
						}

					} else {

						this.update(sheet);

						// 没有改变的价格值赋为0，表示不需要新增预付款
						sheet.setArTransferFee(oldArTransferFee != arTransferFee ? (arTransferFee - oldArTransferFee) : 0);
						sheet.setArCollectFee(oldArCollectFee != arCollectFee ? (arCollectFee - oldArCollectFee) : 0);
						sheet.setArGoodsPaymentFee(oldArGoodsPaymentFee != arGoodsPaymentFee ? (arGoodsPaymentFee - oldArGoodsPaymentFee) : 0);
						sheet.setArOtherFee(oldArOtherFee != arOtherFee ? (arOtherFee - oldArOtherFee) : 0);
						sheet.setApDeliveryFee(oldApDeliveryFee != apDeliveryFee ? (apDeliveryFee - oldApDeliveryFee) : 0);
						sheet.setApOtherFee(oldApOtherFee != apOtherFee ? (apOtherFee - oldApOtherFee) : 0);
						advanceRecordService.saveAdvanceRecord(sheet, false);
					}

					// 重新赋值，保证返回到页面的数据正确性
					sheet.setArTransferFee(arTransferFee);
					sheet.setArCollectFee(arCollectFee);
					sheet.setArGoodsPaymentFee(arGoodsPaymentFee);
					sheet.setApDeliveryFee(apDeliveryFee);
					sheet.setArOtherFee(arOtherFee);
					sheet.setApOtherFee(apOtherFee);
				}
			}
		}
	}
}
