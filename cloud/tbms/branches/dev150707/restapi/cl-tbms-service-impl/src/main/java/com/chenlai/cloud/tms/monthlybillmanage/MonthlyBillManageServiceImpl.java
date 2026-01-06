/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.BigDecimalUtil;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.backpaid.IBackPaidService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 月结单实现类
 * 
 * @author Summer.Wu
 */
@Service("monthlyBillManageService")
public class MonthlyBillManageServiceImpl implements IMonthlyBillManageService {
	@Autowired
	private IMonthlyBillDetailDao monthlyBillDetailDao;

	@Autowired
	private IMonthlyBillDao monthlyBillDao;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IBackPaidService backPaidService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	private static final String HASDEFFERENT = "1";

	@Override
	@SuppressWarnings("unchecked")
	public List<WayBill> findWayBills(WayBill wayBill, StaticExchangeEntity<WayBill> condition) {
		// 验证参数
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			if (map.get("sendDate") != null) {
				List<String> ct = (List<String>) map.get("sendDate");
				wayBill.setStartTime(DateUtil.parseISODate(ct.get(0)));
				if (ct.size() > 1) {
					wayBill.setEndTime(DateUtil.parseISODate(ct.get(1)));
				}
			}
			Object customer = map.get("customer");
			if (customer != null) {
				wayBill.setSenderCustomer((String) customer);
			}
		}
		// 查询出运单信息
		wayBill.setPrepaidPayMethod(2);
		List<WayBill> wayBills = monthlyBillDao.findWaybills(wayBill);
		return wayBills;
	}

	@Override
	public Map<String, Object> save(Integer tenantId, String branchCode, String innerCode, Integer userId, StaticExchangeEntity<WayBill> condition) {
		Map<String, Object> result = new HashMap<String, Object>();
		List<WayBill> wayBills = condition.getMain();
		// 先验证此运单的月结单是否已经生成过
		for (int i = 0; i < wayBills.size(); i++) {
			MonthlyBillDetail monthlyBillDetailComfirm = monthlyBillDetailDao.findByWayBillNo(tenantId, wayBills.get(i).getWayBillNo());
			if (monthlyBillDetailComfirm != null) {
				throw new CLException("t8101");
			}
		}

		// 用于将list中的数据按客户名称分组
		Map<String, Double> groupMap = new HashMap<String, Double>();
		for (int i = 0, len = wayBills.size(); i < len; i++) {
			WayBill wayBill = wayBills.get(i);
			String senderCustomer = wayBill.getSenderCustomer();
			String senderTel = wayBill.getSenderTel();
			String mapIndex = senderCustomer + "_" + senderTel;
			Double prepaidAmount = wayBill.getPrepaidAmount();
			if (groupMap.containsKey(mapIndex)) {
				Double temp = groupMap.get(mapIndex);
				groupMap.put(mapIndex, BigDecimalUtil.add(temp, prepaidAmount));
			} else {
				groupMap.put(mapIndex, prepaidAmount);
			}
		}
		// 保存
		List<MonthlyBill> insertEntityList = new ArrayList<MonthlyBill>();
		Set<String> keySet = groupMap.keySet();
		for (String senderCustomer : keySet) {
			// 截取寄件客户名称
			String[] senderCus = senderCustomer.split("_");
			String customerStr = senderCus[0];
			// 生成月结单号
			String monthlyBillNo = null;
			monthlyBillNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "fin_monthlybill", "monthlybillno", new DynamicEntity());
			// 插入月结单
			MonthlyBill monthlyBill = new MonthlyBill();
			monthlyBill.setBranchCode(branchCode);
			monthlyBill.setCreator(userId);
			monthlyBill.setCreateTime(new Date());
			monthlyBill.setMonthlyAmount(groupMap.get(senderCustomer));
			monthlyBill.setTenantId(tenantId);
			monthlyBill.setCustomerName(customerStr);
			monthlyBill.setMonthlyBillNo(monthlyBillNo);
			monthlyBill.setDifferenceStatus(0);
			monthlyBill.setVerifyState(0);
			monthlyBillDao.insert(monthlyBill);
			// 用于返回显示
			insertEntityList.add(monthlyBill);
			result.put(senderCustomer, monthlyBillNo);
			// 插入月结单明细
			for (int i = 0; i < wayBills.size(); i++) {
				String senderCustomerTemp = wayBills.get(i).getSenderCustomer() + "_" + wayBills.get(i).getSenderTel();
				if (senderCustomer.equals(senderCustomerTemp)) {
					MonthlyBillDetail monthlyBillDetail = new MonthlyBillDetail();
					monthlyBillDetail.setMonthlyBillNo(monthlyBillNo);
					monthlyBillDetail.setTenantId(tenantId);
					monthlyBillDetail.setWayBillNo(wayBills.get(i).getWayBillNo());
					monthlyBillDetailDao.insert(monthlyBillDetail);
				}
			}
		}
		result.put("insertEntityList", insertEntityList);
		return result;
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<MonthlyBill> findMonthlyBillForUpdate(Integer tenantId, String branchCode, StaticExchangeEntity<MonthlyBill> condition) {
		MonthlyBill monthlyBill = new MonthlyBill();
		monthlyBill.setTenantId(tenantId);
		monthlyBill.setBranchCode(branchCode);
		// 验证参数
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			monthlyBill.setMonthlyBillNo((String) map.get("monthlyBillNo"));
			if (map.get("createTime") != null) {
				List<String> ct = (List<String>) map.get("createTime");
				monthlyBill.setStartTime(DateUtil.parseISODate(ct.get(0)));
				if (ct.size() > 1) {
					monthlyBill.setEndTime(DateUtil.parseISODate(ct.get(1)));
				}
			}
			monthlyBill.setCustomerName((String) map.get("customer"));
		}
		// 查询月结单
		List<MonthlyBill> monthlyBills = monthlyBillDao.findMonthlyBill(monthlyBill);

		for (int i = 0; i < monthlyBills.size(); i++) {
			// 把月结单对应的运单编号集合加入到月结单里,
			List<String> wayBillNos = monthlyBillDetailDao.findWayBillNoByMonthlyBillNo(tenantId, monthlyBills.get(i).getMonthlyBillNo());
			monthlyBills.get(i).setWayBillNos(wayBillNos);
		}

		return monthlyBills;
	}

	@Override
	public List<WayBill> findMonthlyBillWayBills(WayBill wayBill) {
		return wayBillService.findWayBills(wayBill);
	}

	@Override
	public Map<String, Object> updateMonthlyBill(Integer tenantId, String branchCode, String monthlyBillNo, StaticExchangeEntity<WayBill> condition) {
		List<WayBill> wayBills = condition.getMain();
		Map<String, Object> result = new HashMap<String, Object>();
		String info = null;
		if (wayBills.size() > 0) {
			List<WayBill> deleteRows = ChangedEntitySplitter.getDeletedEntity(wayBills);
			List<WayBill> insertRows = wayBills.get(0).getRs().startsWith("s") ? wayBills : null;

			// 新增操作
			if (insertRows != null && insertRows.size() > 0) {
				for (int i = 0; i < insertRows.size(); i++) {
					// 先验证此运单的月结单是否已经生成过
					MonthlyBillDetail monthlyBillDetailComfirm = monthlyBillDetailDao.findByWayBillNo(tenantId, insertRows.get(i).getWayBillNo());
					if (monthlyBillDetailComfirm != null) {
						throw new CLException("t8101");
					}
					// 新增月结单明细
					MonthlyBillDetail monthlyBillDetail = new MonthlyBillDetail();
					monthlyBillDetail.setMonthlyBillNo(monthlyBillNo);
					monthlyBillDetail.setTenantId(tenantId);
					monthlyBillDetail.setWayBillNo(insertRows.get(i).getWayBillNo());
					monthlyBillDetailDao.insert(monthlyBillDetail);

					// 查询月结单主表信息
					Double monthlyAmount = insertRows.get(i).getPrepaidAmount();
					MonthlyBill monthlyBill = new MonthlyBill();
					monthlyBill.setBranchCode(branchCode);
					monthlyBill.setTenantId(tenantId);
					monthlyBill.setMonthlyBillNo(monthlyBillNo);
					List<MonthlyBill> monthlyBills = monthlyBillDao.findMonthlyBill(monthlyBill);

					// 修改月结单主表信息
					MonthlyBill monthlyBillObj = new MonthlyBill();
					monthlyBillObj.setBranchCode(branchCode);
					monthlyBillObj.setTenantId(tenantId);
					monthlyBillObj.setMonthlyBillNo(monthlyBillNo);
					monthlyBillObj.setMonthlyAmount(BigDecimalUtil.add(monthlyAmount, monthlyBills.get(0).getMonthlyAmount()));
					monthlyBillDao.updateMonthlyAmount(monthlyBillObj);
				}
				List<String> wayBillNos = monthlyBillDetailDao.findWayBillNoByMonthlyBillNo(tenantId, monthlyBillNo);
				result.put("info", "添加成功！");
				result.put("wayBillNos", wayBillNos);
			}
			// 删除操作
			if (deleteRows != null && deleteRows.size() > 0) {
				for (int i = 0; i < deleteRows.size(); i++) {
					// 删除月结单单明细
					MonthlyBillDetail monthlyBillDetail = new MonthlyBillDetail();
					monthlyBillDetail.setMonthlyBillNo(monthlyBillNo);
					monthlyBillDetail.setTenantId(tenantId);
					monthlyBillDetail.setWayBillNo(deleteRows.get(i).getWayBillNo());
					monthlyBillDetailDao.deleteByEntity(monthlyBillDetail);

					// 查询月结单主表信息
					Double monthlyAmount = deleteRows.get(i).getPrepaidAmount();
					MonthlyBill monthlyBill = new MonthlyBill();
					monthlyBill.setBranchCode(branchCode);
					monthlyBill.setTenantId(tenantId);
					monthlyBill.setMonthlyBillNo(monthlyBillNo);
					List<MonthlyBill> monthlyBills = monthlyBillDao.findMonthlyBill(monthlyBill);
					// 修改月结单主表信息
					MonthlyBill monthlyBillObj = new MonthlyBill();
					monthlyBillObj.setBranchCode(branchCode);
					monthlyBillObj.setTenantId(tenantId);
					monthlyBillObj.setMonthlyBillNo(monthlyBillNo);
					monthlyBillObj.setMonthlyAmount(BigDecimalUtil.subtract(monthlyBills.get(0).getMonthlyAmount(), monthlyAmount));
					monthlyBillDao.updateMonthlyAmount(monthlyBillObj);
				}
				info = "删除成功！";

				// 判断此月结单里面的月结单明细是否已删除完毕，如是则删除此月结单;
				List<String> wayBillNos = monthlyBillDetailDao.findWayBillNoByMonthlyBillNo(tenantId, monthlyBillNo);
				result.put("info", info);
				result.put("wayBillNos", wayBillNos);
			}
		}
		return result;
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<MonthlyBill> findMonthlyBillForVerifyCancel(Integer tenantId, String branchCode, StaticExchangeEntity<MonthlyBill> condition) {
		MonthlyBill monthlyBill = new MonthlyBill();
		monthlyBill.setTenantId(tenantId);
		monthlyBill.setBranchCode(branchCode);

		// 验证参数
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			monthlyBill.setMonthlyBillNo((String) map.get("monthlyBillNo"));
			Integer timeQueryType = Integer.parseInt(map.get("timeQueryType").toString());
			if (map.get("timeQuery") != null) {
				if (timeQueryType == 1) {
					List<String> ct = (List<String>) map.get("timeQuery");
					String startTime = ct.get(0);
					monthlyBill.setCancelStartTime(DateUtil.parseISODate(startTime));
					if (ct.size() > 1) {
						String endTime = ct.get(1);
						monthlyBill.setCancelEndTime(DateUtil.parseISODate(endTime));
					}
				}
				if (timeQueryType == 2) {
					List<String> ct = (List<String>) map.get("timeQuery");
					String startTime = ct.get(0);
					monthlyBill.setStartTime(DateUtil.parseISODate(startTime));
					if (ct.size() > 1) {
						String endTime = ct.get(1);
						monthlyBill.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
			}
			monthlyBill.setCustomerName((String) map.get("customerName"));
			monthlyBill.setVerifyState((Integer) map.get("verifyState"));
		}
		// 查询月结单
		List<MonthlyBill> monthlyBills = monthlyBillDao.findVerifyCancelMonthlyBill(monthlyBill);

		for (int i = 0; i < monthlyBills.size(); i++) {
			// 把月结单对应的运单编号集合加入到月结单里,
			List<String> wayBillNos = monthlyBillDetailDao.findWayBillNoByMonthlyBillNo(tenantId, monthlyBills.get(i).getMonthlyBillNo());
			monthlyBills.get(i).setWayBillNos(wayBillNos);
		}

		return monthlyBills;
	}

	@Override
	public List<DynamicEntity> findCollectorOrderByMonthlyBillNo(Integer tenantId, String monthlyBillNo, Integer monthlyBillId) {
		return monthlyBillDao.findCollectorOrderByMonthlyBillNo(tenantId, monthlyBillNo, monthlyBillId);
	}

	@Override
	public void verifyCancelMonthlyBill(Integer tenantId, String branchCode, Integer userId, List<MonthlyBill> monthlyBills, String hasDiff) {
		for (int i = 0; i < monthlyBills.size(); i++) {
			MonthlyBill monthlyBill = monthlyBills.get(i);

			// 更改客户欠款数目
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("customerName", monthlyBill.getCustomerName());
			try {
				List<IDynamicEntity> customers = dynamicEntityService.find(tenantId, "pub_customer", paramsMap);
				if (customers.size() > 0) {
					Double oldArreasAmout = 0.00;
					Double paidAmount = 0.00;
					if (customers.get(0).get("arreasAmount") != null) {
						oldArreasAmout = NumberUtils.toDouble(customers.get(0).get("arreasAmount").toString());
					}
					if (monthlyBill.getPaidAmount() != null) {
						paidAmount = monthlyBill.getPaidAmount();
					}
					// 所欠款数目减去核销实收金额数
					Double arreasAmount = BigDecimalUtil.subtract(oldArreasAmout, oldArreasAmout);
					customers.get(0).setValue("arreasAmount", arreasAmount);
					// 保存
					dynamicEntityService.save(tenantId, "pub_customer", customers);
				}
			} catch (SQLException e) {
				throw new CLException("t8004");
			}

			// 核销
			if (hasDiff.equals(HASDEFFERENT)) {// 金额有差异，更新后还需要插入一条新的待核消记录
				Double paidAmount = 0.00;
				Double monthlyAmount = 0.00;
				if (monthlyBill.getPaidAmount() != null) {
					paidAmount = monthlyBill.getPaidAmount();
				}
				if (monthlyBill.getMonthlyAmount() != null) {
					monthlyAmount = monthlyBill.getMonthlyAmount();
				}
				if (paidAmount > monthlyAmount) {
					monthlyBill.setPaidAmount(monthlyAmount);
					monthlyBill.setMonthlyAmount(monthlyAmount);
				} else {
					monthlyBill.setPaidAmount(paidAmount);
					monthlyBill.setMonthlyAmount(paidAmount);
				}
				monthlyBill.setVerifier(userId);// 核销人
				monthlyBill.setVerifyState(1);// 已核销
				monthlyBill.setVerifyTime(new Date());// 核销时间
				monthlyBill.setTenantId(tenantId);// 加上租户ID
				monthlyBill.setDifferenceStatus(0);// 设置差异记录为0
				monthlyBillDao.update(monthlyBill);// 修改原月结单

				if (paidAmount > monthlyAmount) {
					monthlyBill.setPaidAmount(BigDecimalUtil.subtract(paidAmount, monthlyAmount));// 差异记录里面实收金额为多出的金额
					monthlyBill.setMonthlyAmount(0.00);// 差异记录里面月结金额为null
				} else {
					monthlyBill.setMonthlyAmount(BigDecimalUtil.subtract(monthlyAmount, paidAmount));// 差异记录里面月结金额为少给的钱
					monthlyBill.setPaidAmount(null);// 差异记录里面实收金额为null
				}
				monthlyBill.setCreator(userId);// 创建人
				monthlyBill.setBranchCode(branchCode);// 创建网点
				monthlyBill.setCreateTime(new Date());// 创建时间
				monthlyBill.setVerifyState(0);// 未核销
				monthlyBill.setVerifier(null);// 核销人
				monthlyBill.setVerifyTime(null);// 核销时间
				monthlyBill.setDifferenceStatus(1);// 新增差异记录
				monthlyBill.setRemark(null);// 备注
				monthlyBillDao.insert(monthlyBill);
			} else {
				monthlyBill.setVerifyState(1);// 已核销
				monthlyBill.setVerifier(userId);
				monthlyBill.setVerifyTime(new Date());
				monthlyBill.setTenantId(tenantId);// 加上租户ID
				monthlyBillDao.update(monthlyBill);// 修改月结单
			}
		}
	}

	@Override
	public void forceVerifyCancelMonthlyBill(Integer tenantId, String branchCode, Integer userId, List<MonthlyBill> monthlyBills) {
		for (int i = 0; i < monthlyBills.size(); i++) {
			MonthlyBill monthlyBill = monthlyBills.get(i);
			// 更改客户欠款数目
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("customerName", monthlyBill.getCustomerName());
			try {
				List<IDynamicEntity> customers = dynamicEntityService.find(tenantId, "pub_customer", paramsMap);
				if (customers.size() > 0) {
					Double oldArreasAmout = 0.00;
					Double monthlyAmount = 0.00;
					if (customers.get(0).get("arreasAmount") != null) {
						oldArreasAmout = NumberUtils.toDouble(customers.get(0).get("arreasAmount").toString());
					}
					if (monthlyBill.getMonthlyAmount() != null) {
						monthlyAmount = monthlyBill.getMonthlyAmount();
					}
					// 所欠款数目减去月结金额数
					Double arreasAmount = BigDecimalUtil.subtract(oldArreasAmout, monthlyAmount);
					customers.get(0).setValue("arreasAmount", arreasAmount);
					// 保存
					dynamicEntityService.save(tenantId, "pub_customer", customers);
				}
			} catch (SQLException e) {
				throw new CLException("t8004");
			}

			monthlyBill.setVerifyState(1);// 已核销
			monthlyBill.setVerifier(userId);// 核销人
			monthlyBill.setVerifyTime(new Date());// 核销时间
			monthlyBill.setTenantId(tenantId);// 加上租户ID
			monthlyBill.setDifferenceStatus(0);// 设置差异记录为0
			monthlyBillDao.update(monthlyBill);// 修改月结单
		}
	}

	@Override
	public List<IDynamicEntity> findMonthlyBillCash(Integer tenantId, String branchCode, String customerName, String monthlyBillNo,
			String verifyState, Date startTime, Date endTime) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		params.put("customerName", customerName);
		params.put("monthlyBillNo", monthlyBillNo);
		params.put("verifyState", verifyState);
		params.put("startTime", startTime);
		params.put("endTime", endTime);

		List<IDynamicEntity> monthlyBillCashs = monthlyBillDao.findMonthlyBillCash(params);
		return monthlyBillCashs;
	}

	@Override
	public List<WayBill> findMonthlyBillByNo(Integer tenantId, String monthlyBillNo) throws SQLException {

		List<String> waybillNos = monthlyBillDetailDao.findMonthlyBillDetailByNo(tenantId, monthlyBillNo);
		List<WayBill> wayBill = new ArrayList<WayBill>();
		for (int i = 0, len = waybillNos.size(); i < len; i++) {
			wayBill.addAll(wayBillService.findWayBillNo(tenantId, waybillNos.get(i)));
		}
		return wayBill;
	}

	@Override
	public List<IDynamicEntity> findMonthlyBillTheName(Integer tenantId, String branchCode) {

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		List<IDynamicEntity> entity = monthlyBillDao.findMonthlyBillCash(params);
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
	public List<IDynamicEntity> findMonthlyBillTheNo(Integer tenantId, String branchCode) {

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);
		List<IDynamicEntity> entity = monthlyBillDao.findMonthlyBillCash(params);
		List<String> cache = new ArrayList<String>();
		for (int i = 0, len = entity.size(); i < len; i++) {
			Map<String, Object> dynamicEntity = entity.get(i);
			if (!cache.contains(dynamicEntity.get("monthlyBillNo").toString())) {
				cache.add(dynamicEntity.get("monthlyBillNo").toString());
			}
		}
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		for (int i = 0; i < cache.size(); i++) {
			DynamicEntity monthlyBillNo = new DynamicEntity();
			monthlyBillNo.setValue("monthlyBillNo", cache.get(i));
			result.add(monthlyBillNo);
		}
		return result;
	}

	@Override
	public void updatePaidAmount(Integer tenantId, Integer monthlyBillId, Double paidAmount) {
		monthlyBillDao.updatePaidAmount(tenantId, monthlyBillId, paidAmount);
	}

	@Override
	public MonthlyBill findMonthlyBillInfo(MonthlyBill monthlyBill) {
		return monthlyBillDao.findMonthlyBillInfo(monthlyBill);
	}

	@Override
	public void calculateUnVerifyPaidAmount(MonthlyBill monthlyBill) {
		monthlyBillDao.calculateUnVerifyPaidAmount(monthlyBill);
	}
}
