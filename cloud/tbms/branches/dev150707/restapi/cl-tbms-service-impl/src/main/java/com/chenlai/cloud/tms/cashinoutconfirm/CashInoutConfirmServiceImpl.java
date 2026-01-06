/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.cashinoutconfirm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.PropertyUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.pettycashbook.IPettyCashBookService;
import com.chenlai.cloud.tms.pettycashbook.PettyCashBook;
import com.chenlai.cloud.tms.sign.ISignService;
import com.chenlai.cloud.tms.sign.Sign;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 网点现金收支确认表的实现类
 * 
 * @author Lance.Lin
 */
@Service("cashInoutConfirmService")
public class CashInoutConfirmServiceImpl implements ICashInoutConfirmService {

	@Autowired
	private ICashInoutConfirmDao cashInoutConfirmDao;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IPettyCashBookService pettyCashBookService;

	@Autowired
	private ISignService signService;

	private static WayBillNoComparator<WayBill> wayBillComparator = new WayBillNoComparator<>();

	private static WayBillNoComparator<Sign> signComparator = new WayBillNoComparator<>();

	private static WayBillNoComparator<CashInoutConfirm> cashInoutConfirmComparator = new WayBillNoComparator<>();

	@Override
	public List<CashInoutConfirm> queryCash(CashInoutConfirm cashInoutConfirm) throws Exception {
		return cashInoutConfirmDao.findCashInOutConfirm(cashInoutConfirm);
	}

	@Override
	public boolean saveCash(List<CashInoutConfirm> cashInoutConfirmList) throws Exception {

		if (cashInoutConfirmList == null || cashInoutConfirmList.size() == 0) {
			return false;
		}

		// 操作结果
		Integer result = 0;

		// 遍历参数集
		for (CashInoutConfirm cashInoutConfirm : cashInoutConfirmList) {
			if (cashInoutConfirm.inserted()) {
				result = cashInoutConfirmDao.insertCashInOutConfirm(cashInoutConfirm);

				// 调用备用金接口
				if (result > 0) {
					PettyCashBook pettyCashBook = new PettyCashBook();
					pettyCashBook.setTenantId(cashInoutConfirm.getTenantId());
					pettyCashBook.setBranchCode(cashInoutConfirm.getBranchCode());
					pettyCashBook.setInOutType(2);
					pettyCashBook.setCostItem(cashInoutConfirm.getCostItem());

					pettyCashBook.setBeforeAmount(0D);
					pettyCashBook.setTradeAmount(cashInoutConfirm.getAmount());
					pettyCashBook.setAfterAmount(0D);
					pettyCashBook.setRemark(cashInoutConfirm.getRemark());
					pettyCashBook.setBookBranch(cashInoutConfirm.getBranchCode());

					pettyCashBook.setBooker(cashInoutConfirm.getCreator());
					pettyCashBook.setBookTime(new Date());
					pettyCashBookService.savePettyCashBook(pettyCashBook);
				}
			} else if (cashInoutConfirm.updated()) {
				// 查询原先的记录
				CashInoutConfirm info = this.findCashInOutConfirmById(cashInoutConfirm.getConfirmId());
				if (info == null) {
					continue;
				}

				// 更新费用登记记录
				result = cashInoutConfirmDao.updateCashInOutConfirm(cashInoutConfirm);

				// 更新前后的差额
				double money = cashInoutConfirm.getAmount() - info.getAmount();
				// 调用备用金接口
				if (result > 0) {
					PettyCashBook pettyCashBook = new PettyCashBook();
					pettyCashBook.setTenantId(cashInoutConfirm.getTenantId());
					pettyCashBook.setBranchCode(cashInoutConfirm.getBranchCode());
					pettyCashBook.setInOutType(2);
					pettyCashBook.setCostItem(cashInoutConfirm.getCostItem());

					pettyCashBook.setBeforeAmount(0D);
					pettyCashBook.setTradeAmount(money);
					pettyCashBook.setAfterAmount(0D);
					pettyCashBook.setRemark(cashInoutConfirm.getRemark());
					pettyCashBook.setBookBranch(cashInoutConfirm.getBranchCode());

					pettyCashBook.setBooker(cashInoutConfirm.getCreator());
					pettyCashBook.setBookTime(new Date());
					pettyCashBookService.savePettyCashBook(pettyCashBook);
				}
			}
		}

		return true;
	}

	@Override
	public boolean save(List<CashInoutConfirm> cashInoutConfirmList) throws Exception {
		if (cashInoutConfirmList == null || cashInoutConfirmList.size() == 0) {
			return false;
		}
		List<CashInoutConfirm> insertList = new ArrayList<CashInoutConfirm>();
		for (CashInoutConfirm cashInoutConfirm : cashInoutConfirmList) {
			insertList.add(cashInoutConfirm);
		}
		// 新增现金收支列表
		for (CashInoutConfirm cic : insertList) {
			if (!exists(cic.getTenantId(), cic.getConfirmType(), cic.getBillNo())) {
				insert(cic);
				Integer prepaidAuditState = 0;
				Integer collectAuditState = 0;
				if (cic.getConfirmType() == 1) {
					prepaidAuditState = 1;
				} else if (cic.getConfirmType() == 2) {
					collectAuditState = 1;
				}
				wayBillService.updateWayBillCashState(cic.getTenantId(), cic.getBillNo(), prepaidAuditState, collectAuditState);
			} else {
				return false;
			}
		}
		return true;
	}

	@Override
	public void insert(CashInoutConfirm cashInoutConfirm) throws Exception {
		cashInoutConfirmDao.insertCashInOutConfirm(cashInoutConfirm);
	}

	@Override
	public boolean exists(Integer tenantId, Integer confirmType, String billNo) throws Exception {
		int count = cashInoutConfirmDao.findCashInoutCount(tenantId, confirmType, billNo);
		return count == 0 ? false : true;
	}

	@Override
	public CashInoutConfirm findCashInOutConfirmById(Integer confirmId) throws SQLException {
		return cashInoutConfirmDao.findCashInOutConfirmById(confirmId);
	}

	/**
	 * 接货现金支出确认
	 * 
	 * @param outType --支出类型
	 * @param sureType --确认类型
	 * @param branchCode 网点
	 * @param tenantId 租户id
	 * @param startReceiveTime 开始时间
	 * @param startReceiveTime 结束时间
	 * @return
	 */
	@Override
	public List<IDynamicEntity> findExpendDelivery(int outType, String sureType, String branchCode, Integer tenantId, Date startReceiveTime,
			Date endReceiveerTime) {

		List<IDynamicEntity> allexpendDelivery = new ArrayList<IDynamicEntity>();
		List<IDynamicEntity> allexpendDeliveryCopy = new ArrayList<IDynamicEntity>();

		List<IDynamicEntity> sureexpendDelivery = new ArrayList<IDynamicEntity>();

		switch (outType) {
		case 5:
			allexpendDelivery = cashInoutConfirmDao.findExpendDelivery(branchCode, tenantId, startReceiveTime, endReceiveerTime);
			sureexpendDelivery = cashInoutConfirmDao.findExpendDeliverySure(outType, branchCode, tenantId);
			break;
		case 6:
			allexpendDelivery = cashInoutConfirmDao.findexpendstowage(branchCode, tenantId, startReceiveTime, endReceiveerTime);
			sureexpendDelivery = cashInoutConfirmDao.findExpendDeliverySure(outType, branchCode, tenantId);
			break;
		case 7:
			allexpendDelivery = cashInoutConfirmDao.finddelivery(branchCode, tenantId, startReceiveTime, endReceiveerTime);
			sureexpendDelivery = cashInoutConfirmDao.findExpendDeliverySure(outType, branchCode, tenantId);
			break;
		}
		// sureTyp为1时时全部为2时是已确认
		if (sureType.equals("0")) {
			if (allexpendDelivery != null) {
				if (sureexpendDelivery.size() == 0) {
					for (Map<String, Object> alledentity : allexpendDelivery) {
						alledentity.put("prepaidAuditState", "1");
					}
				} else {
					for (Map<String, Object> sureedentity : sureexpendDelivery) {
						String billNo = sureedentity.get("billNo").toString();
						for (Map<String, Object> alledentity : allexpendDelivery) {
							String dispatchNo = alledentity.get("outBillNo").toString();
							if (billNo.equals(dispatchNo)) {
								alledentity.put("prepaidAuditState", "2");
							}
						}
					}
					for (Map<String, Object> alledentity : allexpendDelivery) {
						if (alledentity.get("prepaidAuditState") == null) {
							alledentity.put("prepaidAuditState", "1");
						}
					}
				}
			}
		}
		// 为2时时 未确认
		if (sureType.equals("1")) {
			for (int i = 0, len = allexpendDelivery.size(); i < len; i++) {
				allexpendDeliveryCopy.add(null);
			}
			Collections.copy(allexpendDeliveryCopy, allexpendDelivery);
			if (allexpendDelivery != null) {
				if (sureexpendDelivery.size() == 0) {
					for (Map<String, Object> alledentity : allexpendDelivery) {
						alledentity.put("prepaidAuditState", "1");
					}
				} else {

					for (Map<String, Object> sureedentity : sureexpendDelivery) {
						String billNo = sureedentity.get("billNo").toString();
						for (Map<String, Object> alledentity : allexpendDeliveryCopy) {
							String dispatchNo = alledentity.get("outBillNo").toString();
							if (billNo.equals(dispatchNo)) {
								allexpendDelivery.remove(alledentity);
							}
							if (!billNo.equals(dispatchNo)) {
								alledentity.put("prepaidAuditState", "1");
							}
						}

					}
				}

			}
		}
		// 为3时，已确认
		if (sureType.equals("2")) {
			if (sureexpendDelivery.size() == 0) {
				return sureexpendDelivery;
			}

			for (Map<String, Object> sureedentity : sureexpendDelivery) {
				String billNo = sureedentity.get("billNo").toString();
				for (Map<String, Object> alledentity : allexpendDelivery) {

					String dispatchNo = alledentity.get("outBillNo").toString();
					if (billNo.equals(dispatchNo)) {
						alledentity.put("prepaidAuditState", "2");
					}
				}

			}

			for (int i = 0, len = allexpendDelivery.size(); i < len; i++) {
				allexpendDeliveryCopy.add(null);
			}
			Collections.copy(allexpendDeliveryCopy, allexpendDelivery);

			for (Map<String, Object> entity : allexpendDeliveryCopy) {
				if (entity.get("prepaidAuditState") == null) {
					allexpendDelivery.remove(entity);
				}
			}

		}

		return allexpendDelivery;
	}

	/**
	 * 现金支出确认保存
	 * 
	 * @param tenantId --租户id
	 * @param branchCode 网点
	 * @param ConfirmList
	 * @return
	 */
	@Override
	public boolean saveConfirmList(List<CashInoutConfirm> ConfirmList, String branchCode, Integer tenantId) throws Exception {

		String center = null;
		List<IDynamicEntity> entityList = cashInoutConfirmDao.findsettlementcenter(branchCode, tenantId);
		for (Map<String, Object> entity : entityList) {
			center = (String) entity.get("settlementCenter");
			break;
		}

		for (CashInoutConfirm Confirm : ConfirmList) {
			this.insert(Confirm);

			PettyCashBook pettyCashBook = new PettyCashBook();

			int confirmType = Confirm.getConfirmType();
			switch (confirmType) {
			case 5:
				pettyCashBook.setCostItem("接货支出");
				break;
			case 6:
				pettyCashBook.setCostItem("配载支出");
				break;
			case 7:
				pettyCashBook.setCostItem("送货支出");
				break;
			}
			pettyCashBook.setTenantId(Confirm.getTenantId());
			pettyCashBook.setBranchCode(Confirm.getBranchCode());
			pettyCashBook.setCenter(center);
			pettyCashBook.setInOutType(2);// 2 为支出
			pettyCashBook.setTradeAmount(Confirm.getAmount());
			pettyCashBook.setBookBranch(Confirm.getBranchCode());
			pettyCashBook.setBooker(Confirm.getCreator());
			pettyCashBook.setBookTime(Confirm.getCreateTime());
			pettyCashBookService.savePettyCashBook(pettyCashBook);
		}
		return true;
	}

	@Override
	public List<Sign> findSign(Sign sign) throws Exception {
		return signService.findSign(sign);
	}

	/**
	 * 查找支出费用明细
	 * 
	 * @param outfeeType --支出类型
	 * @param tenantId --租户id
	 * @param outBillNo 单号
	 * @return
	 */
	@Override
	public List<IDynamicEntity> findfee(int outfeeType, Integer tenantId, String outBillNo) throws Exception {

		List<IDynamicEntity> feeEntity = new ArrayList<IDynamicEntity>();
		switch (outfeeType) {
		case 5:
			feeEntity = cashInoutConfirmDao.finddispatchfee(tenantId, outBillNo);
			break;
		case 6:
			feeEntity = cashInoutConfirmDao.findstowagefee(tenantId, outBillNo);
			break;
		case 7:
			feeEntity = cashInoutConfirmDao.finddeliveryfee(tenantId, outBillNo);
			break;
		}
		return feeEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> findTopayCash(Integer confirmType, WayBill queryWayBill) throws Exception {
		// 获取运单列表
		List<WayBill> wayBills = wayBillService.findWayBillWithBranchCode(queryWayBill);
		// 获取签收列表
		Sign querySign = new Sign();
		querySign.setTenantId(queryWayBill.getTenantId());
		querySign.setBranchCode(queryWayBill.getBranchCode());
		querySign.setWayBillNos(queryWayBill.getWayBillNos());
		querySign.setStartTime(queryWayBill.getStartTime());
		querySign.setEndTime(queryWayBill.getEndTime());
		List<Sign> signs = signService.findSign(querySign);
		// 获取确认信息
		CashInoutConfirm querycashInoutConfirm = new CashInoutConfirm();
		querycashInoutConfirm.setTenantId(queryWayBill.getTenantId());
		querycashInoutConfirm.setBranchCode(queryWayBill.getReceiverBranch());
		querycashInoutConfirm.setWayBillNos(queryWayBill.getWayBillNos());
		if (queryWayBill.getStartTime() != null) {
			querycashInoutConfirm.setStartTime(DateUtil.formatISODate(queryWayBill.getStartTime()));
		}
		if (queryWayBill.getEndTime() != null) {
			querycashInoutConfirm.setEndTime(DateUtil.formatISODate(queryWayBill.getEndTime()));
		}
		if (confirmType != null) {
			querycashInoutConfirm.setConfirmType(confirmType);
		}
		List<CashInoutConfirm> cashInoutConfirms = cashInoutConfirmDao.findCashInOutConfirm(querycashInoutConfirm);
		List<IDynamicEntity> returnData = new ArrayList<>();
		DynamicEntity dynamicEntity = null;
		Map<String, Object> record = null;

		// 先统一按订单号排序，减少下面的循环比较次数
		Collections.sort(wayBills, wayBillComparator);
		Collections.sort(signs, signComparator);
		Collections.sort(cashInoutConfirms, cashInoutConfirmComparator);

		for (WayBill wayBill : wayBills) {
			dynamicEntity = new DynamicEntity();
			record = null;
			// 签收信息
			for (Sign sign : signs) {
				if (wayBill.getWayBillNo().equals(sign.getWayBillNo())) {
					// 金额大于0
					if (sign.getRealCollectAmount() > 0) {
						record = PropertyUtils.describe(wayBill);
						record.put("amount", sign.getRealCollectAmount());
						record.put("signDate", sign.getSignDate());
						record.put("signedPeople", sign.getSignedPeople());
					}
					break;
				}
			}
			// 签收人信息
			if (record != null) {
				for (CashInoutConfirm cashInoutConfirm : cashInoutConfirms) {
					if (wayBill.getWayBillNo().equals(cashInoutConfirm.getBillNo())) {
						record.put("staffId", cashInoutConfirm.getStaffId());
						break;
					}
				}
				dynamicEntity.putAll(record);
				returnData.add(dynamicEntity);
			}
		}
		return returnData;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> findCash(Integer confirmType, WayBill queryWayBill) throws Exception {
		// 获取运单列表
		List<WayBill> wayBills = wayBillService.findWayBillWithBranchCode(queryWayBill);
		// 获取确认信息
		CashInoutConfirm querycashInoutConfirm = new CashInoutConfirm();
		querycashInoutConfirm.setTenantId(queryWayBill.getTenantId());
		querycashInoutConfirm.setBranchCode(queryWayBill.getReceiverBranch());
		querycashInoutConfirm.setWayBillNos(queryWayBill.getWayBillNos());
		if (queryWayBill.getStartTime() != null) {
			querycashInoutConfirm.setStartTime(DateUtil.formatISODate(queryWayBill.getStartTime()));
		}
		if (queryWayBill.getEndTime() != null) {
			querycashInoutConfirm.setEndTime(DateUtil.formatISODate(queryWayBill.getEndTime()));
		}
		if (confirmType != null) {
			querycashInoutConfirm.setConfirmType(confirmType);
		}
		List<CashInoutConfirm> cashInoutConfirms = cashInoutConfirmDao.findCashInOutConfirm(querycashInoutConfirm);
		List<IDynamicEntity> returnData = new ArrayList<>();
		DynamicEntity dynamicEntity = null;
		Map<String, Object> record = null;

		// 先统一按订单号排序，减少下面的循环比较次数
		Collections.sort(wayBills, wayBillComparator);
		Collections.sort(cashInoutConfirms, cashInoutConfirmComparator);

		for (WayBill wayBill : wayBills) {
			// 是否需要的数据
			boolean isNeedData = true;
			if (confirmType == 1 && (wayBill.getPrepaidAmount() == null || wayBill.getPrepaidAmount() <= 0)) { // 寄件收入且寄件金额大于0
				isNeedData = false;
			}
			if (isNeedData) {
				dynamicEntity = new DynamicEntity();
				record = PropertyUtils.describe(wayBill);
				// 签收人信息
				if (record != null) {
					for (CashInoutConfirm cashInoutConfirm : cashInoutConfirms) {
						if (wayBill.getWayBillNo().equals(cashInoutConfirm.getBillNo())) {
							record.put("staffId", cashInoutConfirm.getStaffId());
							break;
						}
					}
					dynamicEntity.putAll(record);
					returnData.add(dynamicEntity);
				}
			}
		}
		return returnData;
	}

	/**
	 * 排序，按订单号排序
	 * 
	 * @author cl-java
	 */
	static class WayBillNoComparator<T extends AbstractStaticEntity> implements Comparator<T> {

		/**
		 * 
		 *
		 * @param o1
		 * @param o2
		 * @return
		 */
		@Override
		public int compare(T o1, T o2) {
			if (o1 instanceof WayBill) { // 订单
				WayBill w1 = (WayBill) o1;
				WayBill w2 = (WayBill) o2;
				return w1.getWayBillNo().compareTo(w2.getWayBillNo());
			} else if (o1 instanceof Sign) { // 签收
				Sign s1 = (Sign) o1;
				Sign s2 = (Sign) o2;
				return s1.getWayBillNo().compareTo(s2.getWayBillNo());
			} else if (o1 instanceof CashInoutConfirm) { // 确认
				CashInoutConfirm c1 = (CashInoutConfirm) o1;
				CashInoutConfirm c2 = (CashInoutConfirm) o2;
				return c1.getBillNo().compareTo(c2.getBillNo());
			} else {
				return o1.hashCode() - o1.hashCode();
			}
		}
	}

	@Override
	public List<IDynamicEntity> findDeliveryNo(String deliveryNo, Integer confirmType, String branchCode, Integer tenantId) {
		return cashInoutConfirmDao.findDeliveryNo(deliveryNo, confirmType, branchCode, tenantId);
	}
}
