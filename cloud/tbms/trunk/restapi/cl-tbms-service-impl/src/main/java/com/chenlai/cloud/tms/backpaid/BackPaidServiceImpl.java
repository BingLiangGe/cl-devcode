/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.backpaid;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.BigDecimalUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.cashinoutconfirm.CashInoutConfirm;
import com.chenlai.cloud.tms.cashinoutconfirm.ICashInoutConfirmService;
import com.chenlai.cloud.tms.financialcenter.CollectOrderStaticEntity;
import com.chenlai.cloud.tms.financialcenter.ICollectOrderService;
import com.chenlai.cloud.tms.monthlybillmanage.IMonthlyBillManageService;
import com.chenlai.cloud.tms.monthlybillmanage.MonthlyBill;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 回付管理实现类
 * 
 * @author wolf.lang
 */
@Service("backPaidService")
public class BackPaidServiceImpl implements IBackPaidService {

	@Autowired
	private IBackPaidDao backPaidDao;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private ICashInoutConfirmService cashInoutConfirmService;

	@Autowired
	private ICollectOrderService collectOrderService;

	@Autowired
	private IMonthlyBillManageService monthlyBillManageService;

	/**
	 * 是否有差异 1 有 0没有
	 */
	private static final String HAS_DEFFERENT = "1";

	@Override
	public List<IDynamicEntity> findBackPaidList(Integer tenantId, String branchCode, String customerName, String verifyState, Date cancelTimeStart,
			Date cancelTimeEnd, Date createTimeStart, Date createTimeEnd) {

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		params.put("customerName", customerName);
		params.put("verifyState", verifyState);
		params.put("cancelTimeStart", cancelTimeStart);
		params.put("cancelTimeEnd", cancelTimeEnd);
		params.put("createTimeStart", createTimeStart);
		params.put("createTimeEnd", createTimeEnd);

		List<IDynamicEntity> result = backPaidDao.findBackPaidList(params);

		for (int i = 0, len = result.size(); i < len; i++) {
			Map<String, Object> entity = result.get(i);
			List<String> waybillNos = backPaidDao.findBackPaidDetailById(tenantId, entity.get("backPaidListNo"));
			entity.put("waybillNos", waybillNos);
		}
		return result;
	}

	@Override
	public void verifySubmit(List<? extends IDynamicEntity> main, Integer userId, String branchCode, Object hasDiff) {
		for (int i = 0, len = main.size(); i < len; i++) {
			IDynamicEntity entity = main.get(i);
			if (HAS_DEFFERENT.equals(hasDiff.toString())) { // 金额有差异，更新后还需要插入一条新的待核消记录
				// 获得回付金额，实收金额两个值
				Object backPaidAmountObj = entity.getValue("backPaidAmount");
				Double backPaidAmount = 0.00;
				if (backPaidAmountObj != null) {
					backPaidAmount = NumberUtils.toDouble(backPaidAmountObj.toString());
				}

				Object paidAmountObj = entity.getValue("paidAmount");
				Double paidAmount = 0.00;
				if (paidAmountObj != null) {
					paidAmount = NumberUtils.toDouble(paidAmountObj.toString());
				}

				if (backPaidAmount > paidAmount) {
					entity.setValue("backPaidAmount", paidAmount);
					entity.setValue("paidAmount", paidAmount);
				} else {
					entity.setValue("backPaidAmount", backPaidAmount);
					entity.setValue("paidAmount", backPaidAmount);
				}
				entity.setValue("verifier", userId);// 核销人
				entity.setValue("verifyState", 1);// 核销状态
				entity.setValue("verifyTime", new Date());// 核销时间
				entity.setValue("differenceStatus", 0);// 设置差异记录为0
				backPaidDao.update(entity);

				if (backPaidAmount > paidAmount) {
					entity.setValue("backPaidAmount", (BigDecimalUtil.subtract(backPaidAmount, paidAmount)));
					entity.setValue("paidAmount", null);
				} else {
					entity.setValue("backPaidAmount", 0.00);
					entity.setValue("paidAmount", (BigDecimalUtil.subtract(paidAmount, backPaidAmount)));
				}
				entity.setValue("verifyState", 0); // 状态为，未核销
				entity.setValue("verifyTime", null);// 核销时间
				entity.setValue("verifier", null);// 核销人
				entity.setValue("differenceStatus", 1); // 差异记录
				entity.setValue("creator", userId);// 创建人
				entity.setValue("createTime", new Date());// 创建时间
				entity.setValue("branchCode", branchCode);// 操作网点
				entity.setValue("remark", null);// 备注
				backPaidDao.insert(entity);
			} else {
				entity.setValue("verifier", userId);// 核销人
				entity.setValue("verifyState", 1);// 核销状态
				entity.setValue("verifyTime", new Date());// 核销时间
				backPaidDao.update(entity);
			}
		}
	}

	@Override
	public void forceVerifySubmit(List<? extends IDynamicEntity> main, Integer userId, String branchCode) {
		for (int i = 0, len = main.size(); i < len; i++) {
			IDynamicEntity entity = main.get(i);
			entity.setValue("verifier", userId);// 核销人
			entity.setValue("verifyState", 1);// 核销状态
			entity.setValue("verifyTime", new Date());// 核销时间
			entity.setValue("differenceStatus", 0);// 设置差异记录为0
			backPaidDao.update(entity);
		}
	}

	@Override
	public List<? extends IDynamicEntity> findWaybills(Integer tenantId, String innerCode, String billNo, String queryType, String customerName,
			Date sendTimeStart, Date sendTimeEnd) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("innerCode", innerCode);
		params.put("tenantId", tenantId);
		if (StringUtils.isNotEmpty(billNo)) {
			params.put("billNo", billNo.split("\n"));
		}
		params.put("queryType", queryType);
		params.put("customerName", customerName);
		params.put("sendTimeStart", sendTimeStart);
		params.put("sendTimeEnd", sendTimeEnd);

		return backPaidDao.findWaybills(params);
	}

	@Override
	public Map<String, Object> createBackPaidList(List<? extends IDynamicEntity> main, Integer tenantId, Integer userId, String branchCode) {
		Map<String, Object> result = new HashMap<String, Object>();
		if (CollectionUtils.isNotEmpty(main)) {
			// 验证运单还没有做过回付单生成操作
			for (int i = 0; i < main.size(); i++) {
				IDynamicEntity entity = main.get(i);
				String backPaidListNo = backPaidDao.findBywayBillNo(tenantId, entity.get("wayBillNo").toString());
				if (StringUtils.isNotEmpty(backPaidListNo)) {
					throw new CLException("t8102");
				}
			}

			Map<String, Double> groupMap = new HashMap<String, Double>();// 用于将list中的数据按客户名称分组
			for (int i = 0, len = main.size(); i < len; i++) {
				IDynamicEntity entity = main.get(i);
				Object senderCustomerObj = entity.get("senderCustomer");
				String senderCustomer = "";
				if (senderCustomerObj != null) {
					senderCustomer = senderCustomerObj.toString();
				}
				Object senderTelObj = entity.get("senderTel");
				String senderTel = senderTelObj.toString();
				String mapIndex = senderCustomer + "_" + senderTel;
				Double backpaidAmount = 0.0;
				Object backpaidAmountObj = entity.get("backpaidAmount");
				if (backpaidAmountObj != null) {
					backpaidAmount = NumberUtils.toDouble(backpaidAmountObj.toString());
				}

				if (groupMap.containsKey(mapIndex)) {
					Double temp = groupMap.get(mapIndex);
					groupMap.put(mapIndex, BigDecimalUtil.add(temp, backpaidAmount));

				} else {
					groupMap.put(mapIndex, backpaidAmount);
				}
			}

			List<IDynamicEntity> insertEntityList = new ArrayList<IDynamicEntity>();

			Set<String> keySet = groupMap.keySet();
			for (String senderCustomer : keySet) {
				String[] sendercus = senderCustomer.split("_");
				String backPaidListNo = sequenceRuleService
						.generateSeqRuleNumber(tenantId, "fin_backpaidlist", "backpaidlistno", new DynamicEntity());
				// 插入主表
				DynamicEntity inserEntity = new DynamicEntity();
				inserEntity.setValue("tenantId", tenantId);
				inserEntity.setValue("backPaidListNo", backPaidListNo);
				inserEntity.setValue("customerName", sendercus[0]);
				inserEntity.setValue("backPaidAmount", groupMap.get(senderCustomer));
				inserEntity.setValue("branchCode", branchCode);
				inserEntity.setValue("creator", userId);
				inserEntity.setValue("createTime", new Date());
				inserEntity.setValue("verifyState", 0);
				inserEntity.setValue("differenceStatus", 0);
				backPaidDao.insert(inserEntity);
				insertEntityList.add(inserEntity);
				// 用于返回显示
				result.put(senderCustomer, backPaidListNo);
				// 插入detail表
				for (int i = 0, len = main.size(); i < len; i++) {
					IDynamicEntity entity = main.get(i);
					String sendercusTemp = entity.get("senderCustomer").toString() + "_" + entity.get("senderTel").toString();
					if (senderCustomer.equals(sendercusTemp)) {
						Map<String, Object> params = new HashMap<String, Object>();
						params.put("backPaidListNo", backPaidListNo);
						params.put("tenantId", tenantId);
						params.put("wayBillNo", entity.get("wayBillNo"));
						backPaidDao.insertDetail(params);
					}
				}
			}
			result.put("insertEntityList", insertEntityList);
		}
		return result;
	}

	@Override
	public List<? extends IDynamicEntity> findBackPaidModifyList(Integer tenantId, String branchCode, String customerName, String backPaidListNo,
			Date createTimeStart, Date createTimeEnd) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		params.put("customerName", customerName);
		params.put("backPaidListNo", backPaidListNo);
		params.put("createTimeStart", createTimeStart);
		params.put("createTimeEnd", createTimeEnd);

		List<IDynamicEntity> result = backPaidDao.findBackPaidModifyList(params);
		for (int i = 0, len = result.size(); i < len; i++) {
			Map<String, Object> entity = result.get(i);
			List<String> waybillNos = backPaidDao.findBackPaidDetailById(tenantId, entity.get("backPaidListNo"));
			entity.put("waybillNos", waybillNos);
		}
		return result;
	}

	@Override
	public Map<String, Object> deleteWayBill(Integer tenantId, String branchCode, String backPaidListNo, String wayBillNo, Double backPaidMount) {
		Double backPaidAddMount = 0.00;
		Map<String, Object> result = new HashMap<String, Object>();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("backPaidListNo", backPaidListNo);
		params.put("wayBillNo", wayBillNo);

		backPaidDao.deleteDetail(params);

		List<String> waybillNos = backPaidDao.findBackPaidDetailById(tenantId, backPaidListNo);
		// 修改回付单主表信息 （修改回付金额数量）
		Map<String, Object> paramsObj = new HashMap<String, Object>();
		paramsObj.put("branchCode", branchCode);
		paramsObj.put("tenantId", tenantId);
		paramsObj.put("backPaidListNo", backPaidListNo);
		HashMap<String, Object> backPaidList = backPaidDao.findBybackPaidListNo(paramsObj);
		backPaidAddMount = BigDecimalUtil.subtract(NumberUtils.toDouble(backPaidList.get("backPaidAmount").toString()), backPaidMount);
		backPaidList.put("backPaidAmount", backPaidAddMount);
		backPaidDao.update(backPaidList);

		result.put("waybillNos", waybillNos);
		return result;
	}

	@Override
	public Map<String, Object> addWayBill(Integer tenantId, String branchCode, String backPaidListNo, List<WayBill> waybillData) {
		Double backPaidAddMount = 0.00;
		for (int i = 0, len = waybillData.size(); i < len; i++) {
			Map<String, Object> params = new HashMap<String, Object>();
			WayBill wayBill = waybillData.get(i);
			Object wayBillNo = wayBill.getWayBillNo();
			// 验证运单还没有做过回付单生成操作
			String backPaidListNoObj = backPaidDao.findBywayBillNo(tenantId, wayBillNo.toString());
			if (StringUtils.isNotEmpty(backPaidListNoObj)) {
				throw new CLException("t8102");
			}
			// 新增回付单明细
			backPaidAddMount = BigDecimalUtil.add(backPaidAddMount, wayBill.getBackpaidAmount());// 回付金额累加上去
			params.put("tenantId", tenantId);
			params.put("backPaidListNo", backPaidListNo);
			params.put("wayBillNo", wayBillNo);
			backPaidDao.insertDetail(params);
		}
		// 修改回付单主表信息 （修改回付金额数量）
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("branchCode", branchCode);
		params.put("tenantId", tenantId);
		params.put("backPaidListNo", backPaidListNo);
		HashMap<String, Object> backPaidList = backPaidDao.findBybackPaidListNo(params);
		backPaidAddMount = BigDecimalUtil.add(backPaidAddMount, NumberUtils.toDouble(backPaidList.get("backPaidAmount").toString()));
		backPaidList.put("backPaidAmount", backPaidAddMount);
		backPaidDao.update(backPaidList);

		List<String> waybillNos = backPaidDao.findBackPaidDetailById(tenantId, backPaidListNo);
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("waybillNos", waybillNos);
		return result;
	}

	@Override
	public List<IDynamicEntity> findBackPaidCash(Integer tenantId, String branchCode, String customerName, String backPaidListNo, String verifyState,
			Date createTimeStart, Date createTimeEnd) {

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		params.put("customerName", customerName);
		params.put("backPaidListNo", backPaidListNo);
		params.put("verifyState", verifyState);
		params.put("createTimeStart", createTimeStart);
		params.put("createTimeEnd", createTimeEnd);

		List<IDynamicEntity> backPaidCashs = backPaidDao.findBackPaidList(params);
		return backPaidCashs;
	}

	@Override
	public List<IDynamicEntity> findCollectOrder(Integer tenantId, String branchCode, Integer collectType) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		params.put("collectType", collectType);
		return backPaidDao.findCollectOrder(params);
	}

	@Override
	public List<IDynamicEntity> findBackPaidListTheName(Integer tenantId, String branchCode) {

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		List<IDynamicEntity> entity = backPaidDao.findBackPaidCash(params);
		List<String> cache = new ArrayList<String>();
		for (int i = 0, len = entity.size(); i < len; i++) {
			Map<String, Object> dynamicEntity = entity.get(i);
			if (!cache.contains(dynamicEntity.get("customerName").toString())) {
				cache.add(dynamicEntity.get("customerName").toString());
			}
		}
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		for (int i = 0; i < cache.size(); i++) {
			DynamicEntity customerName = new DynamicEntity();
			customerName.setValue("customerName", cache.get(i));
			result.add(customerName);
		}
		return result;
	}

	@Override
	public List<IDynamicEntity> findBackPaidListTheNo(Integer tenantId, String branchCode) {

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		List<IDynamicEntity> entity = backPaidDao.findBackPaidCash(params);
		List<String> cache = new ArrayList<String>();
		for (int i = 0, len = entity.size(); i < len; i++) {
			Map<String, Object> dynamicEntity = entity.get(i);
			if (!cache.contains(dynamicEntity.get("backPaidListNo").toString())) {
				cache.add(dynamicEntity.get("backPaidListNo").toString());
			}
		}
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		for (int i = 0; i < cache.size(); i++) {
			DynamicEntity backPaidListNo = new DynamicEntity();
			backPaidListNo.setValue("backPaidListNo", cache.get(i));
			result.add(backPaidListNo);
		}
		return result;
	}

	@Override
	public List<WayBill> findBackPaidDetailByNo(Integer tenantId, String backPaidListNo) throws SQLException {

		List<String> waybillNos = backPaidDao.findBackPaidDetailById(tenantId, backPaidListNo);
		List<WayBill> wayBill = new ArrayList<WayBill>();
		for (int i = 0, len = waybillNos.size(); i < len; i++) {
			wayBill = wayBillService.findWayBillNo(tenantId, waybillNos.get(i));
		}
		return wayBill;
	}

	@Override
	public List<IDynamicEntity> findCollectOrderByBillNO(Integer tenantId, String branchCode, Integer collectType, String billNo) throws SQLException {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		params.put("collectType", collectType);
		params.put("billNo", billNo);
		return backPaidDao.findCollectOrder(params);
	}

	@Override
	public void collectOrderSubmit(List<? extends IDynamicEntity> main, Integer tenantId, String branchCode, Integer userId, Integer collectType,
			Integer confirmType) throws Exception {
		// 用户生成订单号准备
		DynamicEntity dynamicEntity = new DynamicEntity();
		dynamicEntity.setValue("branchCode", branchCode);
		dynamicEntity.setValue("systemDate", new Date());
		for (int i = 0; i < main.size(); i++) {
			IDynamicEntity entity = main.get(i);

			// 删除中心收款单
			if (entity.deleted()) {
				collectOrderService.deleteCollectOrder(tenantId, entity.get("collectOrderNo").toString());

				// 修改月结单金额
				if (collectType == 4) {
					MonthlyBill monthlyBill = new MonthlyBill();
					monthlyBill.setTenantId(tenantId);
					monthlyBill.setBranchCode(branchCode);
					monthlyBill.setMonthlyBillNo(entity.get("billNo").toString());
					monthlyBill.setPaidAmount(-NumberUtils.toDouble(entity.get("collectAmount").toString()));
					monthlyBillManageService.calculateUnVerifyPaidAmount(monthlyBill);
				} else {
					// 修改回付金额
					Map<String, Object> params = new HashMap<>();
					params.put("tenantId", tenantId);
					params.put("branchCode", branchCode);
					params.put("backPaidListNo", entity.get("billNo").toString());
					params.put("paidAmount", -NumberUtils.toDouble(entity.get("collectAmount").toString()));
					calculateUnVerifyPaidAmount(params);
				}

				continue;
			}

			// 判断是新增还是修改
			Object collectOrderNoValue = entity.get("collectOrderNo");
			String collectOrderNo = null;
			if (collectOrderNoValue != null) {
				collectOrderNo = entity.get("collectOrderNo").toString();
			} else {
				// 新增，生成订单号
				collectOrderNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "fin_collectorder", "collectorderno", dynamicEntity);
			}

			entity.setValue("tenantId", tenantId);
			entity.setValue("collectOrderNo", collectOrderNo);
			entity.setValue("center", branchCode);
			entity.setValue("branchCode", branchCode);
			entity.setValue("collectType", collectType);
			entity.setValue("customerName", entity.get("customerName"));
			entity.setValue("billNo", entity.get("billNo"));
			entity.setValue("collectAmount", entity.get("collectAmount"));
			entity.setValue("payMethod", 1);
			entity.setValue("collectBranch", branchCode);
			entity.setValue("collector", entity.get("collector"));
			entity.setValue("collectTime", new Date());

			CollectOrderStaticEntity collectOrder = null;
			// 如果是修改，则获取原先的数据
			if (collectOrderNoValue != null) {
				collectOrder = collectOrderService.findByOrderNo(tenantId, collectOrderNo);
			}
			// 修改前的金额
			Double oldCollectAmount = 0.0;
			Double newCollectAmount = NumberUtils.toDouble(entity.get("collectAmount").toString());
			// 修改
			if (collectOrder != null) {
				oldCollectAmount = collectOrder.getCollectAmount();
				collectOrderService.updateByOrderNo(entity);
			} else {
				backPaidDao.insertCollectOrder(entity);
			}

			// 新增网点现金收支确认信息
			CashInoutConfirm cashInoutConfirm = new CashInoutConfirm();
			cashInoutConfirm.setTenantId(tenantId);
			cashInoutConfirm.setBranchCode(branchCode);
			cashInoutConfirm.setConfirmType(confirmType);
			cashInoutConfirm.setAmount(BigDecimalUtil.subtract(newCollectAmount, oldCollectAmount));
			cashInoutConfirm.setCreator(userId);
			cashInoutConfirm.setCreateTime(new Date());
			cashInoutConfirm.setStaffId((Integer) entity.get("collector"));
			cashInoutConfirm.setBillNo((String) entity.get("billNo"));
			cashInoutConfirmService.insert(cashInoutConfirm);

			// 修改月结单金额
			if (collectType == 4) {
				MonthlyBill monthlyBill = new MonthlyBill();
				monthlyBill.setTenantId(tenantId);
				monthlyBill.setBranchCode(branchCode);
				monthlyBill.setMonthlyBillNo(entity.get("billNo").toString());
				monthlyBill.setPaidAmount(newCollectAmount - oldCollectAmount);
				monthlyBillManageService.calculateUnVerifyPaidAmount(monthlyBill);
			} else { // 修改回付金额
				Map<String, Object> params = new HashMap<>();
				params.put("tenantId", tenantId);
				params.put("branchCode", branchCode);
				params.put("backPaidListNo", entity.get("billNo").toString());
				params.put("paidAmount", BigDecimalUtil.subtract(newCollectAmount, oldCollectAmount));
				calculateUnVerifyPaidAmount(params);
			}
		}
	}

	@Override
	public List<IDynamicEntity> findCollector(Integer tenantId, String backPaidListNo, Integer backPaidListId) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("backPaidListNo", backPaidListNo);
		params.put("backPaidListId", backPaidListId);
		return backPaidDao.findCollector(params);
	}

	@Override
	public void updatePaidAmount(Integer tenantId, Integer backPaidListId, Double paidAmount) {
		backPaidDao.updatePaidAmount(tenantId, backPaidListId, paidAmount);
	}

	/**
	 * 获取
	 *
	 * @param entity
	 * @return
	 */
	@Override
	public Map<String, Object> findBackPaid(IDynamicEntity entity) {
		return backPaidDao.findBackPaid(entity);
	}

	/**
	 * 修改未核销月结单金额
	 *
	 * @param params
	 */
	@Override
	public void calculateUnVerifyPaidAmount(Map<String, Object> params) {
		backPaidDao.calculateUnVerifyPaidAmount(params);
	}
}
