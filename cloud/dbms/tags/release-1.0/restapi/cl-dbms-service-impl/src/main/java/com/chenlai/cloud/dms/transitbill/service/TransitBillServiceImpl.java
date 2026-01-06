/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.transitbill.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.advancepay.AdvanceRecord;
import com.chenlai.cloud.advancepay.IAdvanceRecordService;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet.confirmState;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet.sheetSate;
import com.chenlai.cloud.dms.accountsheet.service.IAccountSheetService;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.transitbill.dao.ITransitBillDao;
import com.chenlai.cloud.dms.transitbill.entity.TransitBill;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackage;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackage.troubleState;
import com.chenlai.cloud.dms.troublebill.service.ITroublePackageService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

/**
 * 扫描件
 * 
 * @author lance.lin
 */
@Service("transitBillService")
public class TransitBillServiceImpl implements ITransitBillService {

	@Autowired
	private ITransitBillDao transitBillDao;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IAdvanceRecordService advanceRecordService;

	@Autowired
	private IGoodsPayMentCollectService goodspaymentcollectService;

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IUserService userService;

	@Autowired
	private ITroublePackageService troublePackageService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public List<TransitBill> findBillScan(TransitBill bill) {

		List<TransitBill> transitBills = transitBillDao.findBillScan(bill);

		if (transitBills != null && transitBills.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
			// 只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (bill.getWaybillNos() != null && bill.getWaybillNos().size() > 0) {

				IdentityHashMap<String, TransitBill> transitScanMap = new IdentityHashMap<String, TransitBill>();
				for (TransitBill tbill : transitBills) {
					transitScanMap.put(new String(tbill.getOrderNo()), tbill);
				}

				// 清空库存List，重新排序后再依次放入
				transitBills.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : bill.getWaybillNos()) {
					iterator = transitScanMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							transitBills.add(transitScanMap.get(key));
						}
					}
				}
			}
		}
		return transitBills;
	}

	@Override
	public void insertTransitBills(TransitBill transitBills) {
		transitBillDao.insertTransitBills(transitBills);
	}

	@Override
	public boolean insertTransitBillForList(List<TransitBill> transitBills) {
		boolean operationResult = true;
		List<AdvanceRecord> advanceRecordList = null;
		try {
			// 将dtms传过来的数据同步到san_transitbill表中
			if (transitBills != null && !transitBills.isEmpty()) {
				// 定义扣费集合
				advanceRecordList = new ArrayList<AdvanceRecord>();

				Map<String, List<TransitBill>> map = new HashMap<String, List<TransitBill>>();
				map.put("transitBills", transitBills);
				transitBillDao.insertTransitBillForList(map);
				// 更新订单的状态等处理
				for (TransitBill transitBill : transitBills) {
					String scanType = transitBill.getScanType();
					String orderNo = transitBill.getOrderNo();
					Integer tenantId = transitBill.getTenantId();
					String branchCode = transitBill.getSiteCode();
					Order order = orderService.findOrderByOrderNo(tenantId, orderNo);
					// 收件扫描：1、更新订单状态为已收货 （订单表） 2、收件扫描（对账单）产生账单记录
					if (DMSConstant.TRANSITBILL_SCANTYPE_ONE.equals(scanType)) {
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_THREE);
						addAccountSheet(transitBill, order);
						continue;
					}
					// 发件扫描：1、更新订单状态为配送中（订单表）; 2、中心发网点发件扫描 （订单表） 3、用下一站更新货款表的派件网点（货款表） 4、中心发网点到件扫描（对账单）
					if (DMSConstant.TRANSITBILL_SCANTYPE_TWO.equals(scanType)) {
						// 1、更新订单状态为配送中
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_FIVE);
						Branch branch = branchService.findByCode(tenantId, branchCode);
						String nextStation = transitBill.getPreOrNextStation();// 下一站或上一站网点
						String desCode = transitBill.getDestinationCode();
						AccountSheet accountSheet = accountSheetService.findAccountSheetByOrderNo(tenantId, orderNo);
						if (accountSheet == null) {
							addAccountSheet(transitBill, order);
						} else {
							if (branch != null && 2 == branch.getBranchType()) {// 2为中心网点类型
								orderService.updateByBranch(tenantId, orderNo, nextStation, desCode);
								// 更新账单表
								String acc_nextSiteCode = accountSheet.getNextSiteCode();
								String acc_receiverBranch = accountSheet.getReceiverBranch(); // 目的网点/派件网点
								if (!nextStation.equals(acc_nextSiteCode) || !nextStation.equals(acc_receiverBranch)) {
									accountSheet.setReceiverBranch(nextStation);
									accountSheet.setNextSiteCode(nextStation);
									accountSheetService.update(accountSheet);
								}
							}
						}
						Double paymentGoods = order.getPaymentGoods();
						if (branch != null && 2 == branch.getBranchType() && (paymentGoods != null && paymentGoods > 0)) {// 2为中心网点类型
							// 在下一站网点的预付款账户中扣减相应代收货款额
							AdvanceRecord advanceRecord = new AdvanceRecord();
							advanceRecord.setTenantId(tenantId);
							advanceRecord.setBookDate(new Date()); // 产生日期
							advanceRecord.setSendDate(null); // 寄件日期
							advanceRecord.setWayBillNo(null); // 运单号
							advanceRecord.setCenter(branch.getBranchCode()); // 财务中心
							advanceRecord.setBranchCode(nextStation); // 网点(下一站)
							advanceRecord.setAccountType(1); // 账户类型 '0:常用费用,1:代收货款'
							advanceRecord.setAmount(order.getPaymentGoods()); // 发生金额
							User user = null;
							String enterUser = transitBill.getEnterUser();
							if (StringUtils.isNotBlank(enterUser)) {
								user = userService.findByUserCode(transitBill.getTenantId(), enterUser);
							}
							if (user != null) {
								advanceRecord.setOperator(user.getUserId()); // 操作人
							}
							advanceRecord.setPayDate(new Date()); // 交款日期#充值、提现的实际日期
							advanceRecord.setAdvancepayType(1); // 预付款类型：1:货款预付款；2：结算预付款
							advanceRecord.setDataFrom(DMSConstant.DATA_FROM_SYSTEM); // 来源#可选值：1-系统；2-用户
							advanceRecord.setFeeCode(DMSConstant.ADVANCE_FEE_CODE);// Jerry提出这个值默认为100
							log.debug("order.getPaymentGoods()==" + order.getPaymentGoods());
							advanceRecordList.add(advanceRecord);
						}
						// 3、用下一站更新货款表的派件网点
						if (nextStation != null) {
							goodspaymentcollectService.updateGoodspaymentcollect(tenantId, orderNo, nextStation);
						}
						// 更新派件员
						goodspaymentcollectService.updateDispatcher(tenantId, orderNo, transitBill.getSiteOperator());
						continue;
					}
					// 到件扫描：更新订单状态为配送中 ， 2、判断对账单中下一站和派件网点与扫描网点是否一致 如果不一致则用当前操作网点更新
					if (DMSConstant.TRANSITBILL_SCANTYPE_THREE.equals(scanType)) {
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_FIVE);
						goodspaymentcollectService.updateGoodspaymentcollect(tenantId, orderNo, branchCode);
						// 判断对账单中下一站和派件网点与扫描网点是否一致 如果不一致则用当前操作网点更新
						AccountSheet accountSheet = accountSheetService.findAccountSheetByOrderNo(tenantId, orderNo);
						if (accountSheet != null) {
							String nextSiteCode = accountSheet.getNextSiteCode();
							String receiverBranch = accountSheet.getReceiverBranch(); // 目的网点/派件网点
							if (!StringUtils.isEmpty(branchCode)) {
								if (!branchCode.equals(nextSiteCode) || !branchCode.equals(receiverBranch)) {
									accountSheet.setReceiverBranch(branchCode);
									accountSheet.setNextSiteCode(branchCode);
									accountSheetService.update(accountSheet);
								}
							}
						} else {
							addAccountSheet(transitBill, order);
						}
						continue;
					}
					// 派件扫描：更新订单状态为派送中 ， 更新对账表中的派件员、派件网点
					if (DMSConstant.TRANSITBILL_SCANTYPE_FOUR.equals(scanType)) {
						AccountSheet accountSheet = accountSheetService.findAccountSheetByOrderNo(tenantId, orderNo);
						if (accountSheet != null) {
							accountSheet.setSenderCode(transitBill.getPreOrNextStation());
							accountSheetService.update(accountSheet);
						} else {
							addAccountSheet(transitBill, order);
						}
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_SIX);
						// 更新网点
						goodspaymentcollectService.updateGoodspaymentcollect(tenantId, orderNo, branchCode);
						// 更新派件员
						goodspaymentcollectService.updateDispatcher(tenantId, orderNo, transitBill.getPreOrNextStation());
						continue;
					}
					// 问题件扫描：更新订单状态为问题件
					if (DMSConstant.TRANSITBILL_SCANTYPE_SEVEN.equals(scanType)) {
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_SEVEN);
						// 问题件登记
						TroublePackage troublePackage = getTroublePackage(transitBill);
						troublePackageService.insert(troublePackage);
						continue;
					}
					// 留仓件扫描：更新订单状态为留仓
					if (DMSConstant.TRANSITBILL_SCANTYPE_EIGHT.equals(scanType)) {
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_EIGHT);
						continue;
					}
					// 退件
					if (DMSConstant.TRANSITBILL_SCANTYPE_THIRTEEN.equals(scanType) || DMSConstant.TRANSITBILL_SCANTYPE_FOURTEEN.equals(scanType)
							|| DMSConstant.TRANSITBILL_SCANTYPE_TWENTY.equals(scanType)
							|| DMSConstant.TRANSITBILL_SCANTYPE_TWENTYONE.equals(scanType)) {
						orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_ELEVEN);
						continue;
					}
				}
				// 扣减货款操作
				if (!advanceRecordList.isEmpty()) {
					advanceRecordService.saveAdvanceRecords(advanceRecordList);
				}
			}
		} catch (Exception e) {
			operationResult = false;
			log.error("同步san_transitbill数据异常", e);
		}
		return operationResult;
	}

	private TroublePackage getTroublePackage(TransitBill transitBill) {
		TroublePackage troublePackage = new TroublePackage();
		if (transitBill != null) {
			troublePackage.setTenantId(transitBill.getTenantId());
			troublePackage.setReceiveBranchCode(transitBill.getSiteCode());
			troublePackage.setBookBranchCode(transitBill.getSiteCode());
			troublePackage.setTroubleTypeId(Integer.parseInt(transitBill.getPreOrNextStation()));
			if (!StringUtils.isEmpty(transitBill.getPhotoGraph())) {
				troublePackage.setAttachName(transitBill.getOrderNo());
			}
			troublePackage.setAttachUrl(transitBill.getPhotoGraph());
			troublePackage.setBooker(transitBill.getSiteOperator());
			troublePackage.setBookTime(new Date());
			troublePackage.setState(troubleState.UNTREATED.getValue());
			troublePackage.setOrderNo(transitBill.getOrderNo());
		}
		return troublePackage;
	}

	@Override
	public List<TransitBill> findTransitBillDetail(Integer tenantId, String customerCode, Date scanStartDate, Date scanEndDate) {
		return transitBillDao.findTransitBillDetail(tenantId, customerCode, scanStartDate, scanEndDate);
	}

	@Override
	public List<TransitBill> findOnlyTransitBillDetail(Integer tenantId, Integer senderCustomerId, String customerCode, Date scanStartDate,
			Date scanEndDate, Date orderStartTime, Date orderEndTime) {
		return transitBillDao.findOnlyTransitBillDetail(tenantId, senderCustomerId, customerCode, scanStartDate, scanEndDate, orderStartTime,
				orderEndTime);
	}

	private void addAccountSheet(TransitBill transitBill, Order order) {
		AccountSheet accountSheet = new AccountSheet();
		accountSheet.setWeight(order.getTotalWeight() == null ? 0 : order.getTotalWeight());
		accountSheet.setWaybillNo(order.getWaybillNo());
		accountSheet.setBranchCode(transitBill.getSiteCode());
		accountSheet.setTransportTypeId(order.getTransportTypeId());
		accountSheet.setTenantId(transitBill.getTenantId());
		accountSheet.setSignDate(order.getSignTime());
		accountSheet.setSheetState(sheetSate.NOTTOTAKE.getValue());
		accountSheet.setSheetNo(StringUtils.isEmpty(order.getOrderNo()) ? transitBill.getOrderNo() : order.getOrderNo());
		Integer senderCustomerId = transitBill.getSenderCustomerId();
		accountSheet.setSenderBranch(senderCustomerId != null ? String.valueOf(senderCustomerId) : "");
		accountSheet.setQuantity(order.getTotalQuantity());
		accountSheet.setOrderNo(StringUtils.isEmpty(order.getOrderNo()) ? transitBill.getOrderNo() : order.getOrderNo());
		accountSheet.setScanner(transitBill.getSiteOperator());
		accountSheet.setReceiverBranch(order.getDispatchBranch());
		if (DMSConstant.TRANSITBILL_SCANTYPE_TWO.equals(transitBill.getScanType())) {
			accountSheet.setNextSiteCode(transitBill.getPreOrNextStation());
		}
		accountSheet.setCreateTime(new Date());
		accountSheet.setOrderTime(order.getCreateTime());
		accountSheet.setPayGoodsMethod(order.getPayMethod());
		accountSheet.setGoodsPayment(order.getPaymentGoods() == null ? 0 : order.getPaymentGoods());
		accountSheet.setSenderBranch(order.getSenderCustomerId() + "");
		accountSheet.setConfirmState(confirmState.UNCONFIRMED.getValue());
		if (order.getCreateBranchCode() != null) {
			accountSheet.setCenter(order.getCreateBranchCode());
		} else {
			accountSheet.setCenter("");
		}
		accountSheetService.add(accountSheet);
	}
}
