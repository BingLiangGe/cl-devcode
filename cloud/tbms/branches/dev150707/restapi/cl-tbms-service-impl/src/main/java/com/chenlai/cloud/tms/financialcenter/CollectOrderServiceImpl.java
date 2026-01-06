/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.backpaid.IBackPaidService;
import com.chenlai.cloud.tms.monthlybillmanage.IMonthlyBillManageService;
import com.chenlai.cloud.tms.monthlybillmanage.MonthlyBill;

/**
 * 中心收款单管理实现层
 * 
 * @author infi.wang
 */
@Service("CollectOrderService")
public class CollectOrderServiceImpl implements ICollectOrderService {
	private static Logger logger = LoggerFactory.getLogger(CollectOrderServiceImpl.class);

	@Autowired
	private ICollectOrderDao collectOrderDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	// 单号生成服务
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IMonthlyBillManageService monthlyBillManageService;

	@Autowired
	private IBackPaidService backpaidService;

	@SuppressWarnings("unused")
	@Override
	public String save(Integer tenantId, String branchCode, Integer userId, String collectOrderBoCode, DynamicExchangeEntity entity) {

		// 1. 检查参数是否为空，如果为空就返回错误信息
		List<? extends IDynamicEntity> dynamicData = entity.getMain();
		DynamicEntity acceptEntity = (DynamicEntity) dynamicData.get(0);
		if (dynamicData == null) {
			throw new CLException("t8301");
		}
		DynamicEntity saveEntity = new DynamicEntity();
		saveEntity.setValue("tenantId", tenantId);

		// 2. 如果收款单号为空就表示新增数据，否则表示修改数据
		String collectOrderNo = "";
		String rs = "";
		// 修改前的金额
		Double oldCollectAmount = 0.0;
		Double newCollectAmount = NumberUtils.toDouble(acceptEntity.get("collectAmount").toString());
		if (!StringUtils.isEmpty(acceptEntity.get("collectOrderNo"))) {
			CollectOrderStaticEntity collectOrder = findByOrderNo(tenantId, acceptEntity.get("collectOrderNo").toString());
			oldCollectAmount = collectOrder.getCollectAmount();
		}
		Integer collectType = (Integer) acceptEntity.get("collectType");
		// 检查是否可以新增/修改
		if (collectType == 2) {// 月结单
			MonthlyBill monthlyBillParams = new MonthlyBill();
			// 租户
			monthlyBillParams.setTenantId(tenantId);
			monthlyBillParams.setMonthlyBillNo((String) acceptEntity.get("monthlyBillNo"));
			// 未核销
			monthlyBillParams.setVerifyState(MonthlyBill.VERIFY_STATE_UNVERIFY);
			MonthlyBill monthlyBill = monthlyBillManageService.findMonthlyBillInfo(monthlyBillParams);
			// 已核销，不可新增或修改
			if (monthlyBill == null) {
				throw new CLException("t8201", MessageHelper.getMessage("t8201"));
			}
		} else if (collectType == 3) { // 回付单
			DynamicEntity entityParams = new DynamicEntity();
			// 租户
			entityParams.setValue("tenantId", tenantId);
			// 只能查当前网点
			entityParams.setValue("backPaidListNo", (String) acceptEntity.get("backPaidNo"));
			// 未核销
			entityParams.setValue("verifyState", 0);
			Map<String, Object> backpaid = backpaidService.findBackPaid(entityParams);
			// 已核销，不可新增或修改
			if (backpaid == null) {
				throw new CLException("t8201", MessageHelper.getMessage("t8201"));
			}
		}

		if (StringUtils.isEmpty(acceptEntity.get("collectOrderNo"))) {
			// 依据单号规则，产生收款单号
			/** modify by jerry.chen date:2015/5/13 **/
			try {
				DynamicEntity dynamicEntity = new DynamicEntity();
				dynamicEntity.setValue("branchCode", branchCode);
				dynamicEntity.setValue("systemDate", new Date());
				collectOrderNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "fin_collectorder", "collectorderno", dynamicEntity);
			} catch (CLException e) {
				throw new CLException(e.getCode());
			}
			rs = "i0";
		} else {
			collectOrderNo = (String) acceptEntity.get("collectOrderNo");
			rs = "u0";
		}
		saveEntity.setValue("collectOrderNo", collectOrderNo);
		saveEntity.setValue("center", acceptEntity.get("center"));
		saveEntity.setValue("branchCode", acceptEntity.get("branchCode"));
		saveEntity.setValue("collectType", collectType);
		saveEntity.setValue("customerName", acceptEntity.get("customerName"));
		// 3. 获取单号：billNo#单号#collectType为1 时，此处为凭证编号；collectType为2、4时，此处为月结单号；collectType为3、5时，此处为回付清单号。
		String billNo = "";
		switch (collectType) {
		case 1:
			billNo = (String) acceptEntity.get("certificateNo");
			break;
		case 2:
			billNo = (String) acceptEntity.get("monthlyBillNo");
			break;
		case 3:
			billNo = (String) acceptEntity.get("backPaidNo");
			break;
		}
		saveEntity.setValue("billNo", billNo);
		saveEntity.setValue("collectAmount", acceptEntity.get("collectAmount"));
		saveEntity.setValue("payMethod", acceptEntity.get("payMethod"));
		saveEntity.setValue("collectBranch", branchCode);
		saveEntity.setValue("collector", acceptEntity.get("collector"));
		saveEntity.setValue("collectTime", acceptEntity.get("collectTime"));
		saveEntity.setValue("remark", acceptEntity.get("remark"));
		saveEntity.setRs(rs);

		List<IDynamicEntity> saveList = new ArrayList<IDynamicEntity>();
		saveList.add(saveEntity);
		try {
			dynamicEntityService.save(tenantId, collectOrderBoCode, saveList);
		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t8302"), e);
			throw new CLException("t8302");
		}
		// 修改金额
		if (collectType == 2) {// 月结单
			MonthlyBill monthlyBill = new MonthlyBill();
			monthlyBill.setTenantId(tenantId);
			monthlyBill.setMonthlyBillNo((String) acceptEntity.get("monthlyBillNo"));
			monthlyBill.setPaidAmount(newCollectAmount - oldCollectAmount);
			monthlyBillManageService.calculateUnVerifyPaidAmount(monthlyBill);
		} else if (collectType == 3) { // 回付单
			Map<String, Object> params = new HashMap<>();
			params.put("tenantId", tenantId);
			params.put("backPaidListNo", acceptEntity.get("backPaidNo").toString());
			params.put("paidAmount", newCollectAmount - oldCollectAmount);
			backpaidService.calculateUnVerifyPaidAmount(params);
		}
		return collectOrderNo;
	}

	@Override
	public List<CollectOrderStaticEntity> findCollectOrderByCriteria(Integer tenantId, String branchCode, Integer includeChildBranch,
			List<String> collectOrderNos, Integer collectType, Integer payMethod, Date collectTimeStart, Date collectTimeEnd, String collectBranch) {
		// 调用DAO接口查询数据
		List<CollectOrderStaticEntity> clist = collectOrderDao.findCollectOrderByCriteria(tenantId, branchCode, includeChildBranch, collectOrderNos,
				collectType, payMethod, collectTimeStart, collectTimeEnd, collectBranch);

		if (clist != null && clist.size() > 0) {
			// 按收款编号进行查询时需要按编号排序
			if (collectOrderNos != null && collectOrderNos.size() > 0) {
				Map<String, CollectOrderStaticEntity> map = new HashMap<String, CollectOrderStaticEntity>();
				for (CollectOrderStaticEntity entity : clist) {
					map.put(entity.getCollectOrderNo(), entity);
				}

				// 清空库存List，重新排序后再依次放入
				clist.clear();
				CollectOrderStaticEntity entity = null;
				for (String string : collectOrderNos) {
					entity = map.get(string);
					if (entity != null) {
						clist.add(entity);
					}
				}
			}

			// 给数据添加序号列
			int i = 1;
			for (CollectOrderStaticEntity collectOrderStaticEntity : clist) {
				collectOrderStaticEntity.setRowIndex(i++);
			}
		}

		return clist;
	}

	@Override
	public List<IDynamicEntity> findCustomerByMonthlyBillAndBackpaid(Integer tenantId) {
		List<IDynamicEntity> list = collectOrderDao.findCustomerByMonthlyBillAndBackpaid(tenantId);
		List<IDynamicEntity> resultList = new ArrayList<IDynamicEntity>();
		// 1. 给查询结果添加序列
		if (list != null && list.size() > 0) {
			Integer i = 1;
			for (Map<String, Object> entity : list) {
				IDynamicEntity item = new DynamicEntity();
				item.setValue("rowNum", i);
				item.setValue("branchCode", entity.get("branchCode"));
				item.setValue("customerName", entity.get("customerName"));
				item.setValue("billType", entity.get("billType"));
				resultList.add(item);
				i++;
			}
		}
		return resultList;
	}

	@Override
	public List<IDynamicEntity> findMonthlyBill(Integer tenantId) {
		return collectOrderDao.findMonthlyBill(tenantId);
	}

	@Override
	public List<IDynamicEntity> findLastMonthlyBill(String monthlyBillNo, Integer tenantId) {
		return collectOrderDao.findLastMonthlyBill(monthlyBillNo, tenantId);
	}

	@Override
	public List<IDynamicEntity> findLastBackPaid(String backPaidNo, Integer tenantId) {
		return collectOrderDao.findLastBackPaid(backPaidNo, tenantId);
	}

	@Override
	public List<IDynamicEntity> findBackPaid(Integer tenantId) {
		return collectOrderDao.findBackPaid(tenantId);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> findOrderCount(Integer tenantId, String branchCode, DynamicExchangeEntity entity) {
		// 1. 初始化查询条件
		Integer collectType = null;
		Integer payMethod = null;
		Date collectTimeStart = null;
		Date collectTimeEnd = null;

		// 2. 如果查询条件不为空就赋值
		if (entity != null) {
			Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();
			if (simpleCriteriaMap != null) {
				// 前台传入的网点参数
				String branchCodeParams = (String) simpleCriteriaMap.get("branchCode");
				if (!StringUtils.isEmpty(branchCodeParams)) {
					branchCode = branchCodeParams;
				}

				if (simpleCriteriaMap.get("collectType") != null
						&& org.apache.commons.lang.StringUtils.isNotEmpty(simpleCriteriaMap.get("collectType").toString())) {
					collectType = new Integer(simpleCriteriaMap.get("collectType").toString());
				}
				if (simpleCriteriaMap.get("payMethod") != null
						&& org.apache.commons.lang.StringUtils.isNotEmpty(simpleCriteriaMap.get("payMethod").toString())) {
					payMethod = new Integer(simpleCriteriaMap.get("payMethod").toString());
				}

				// 3. 获取查询时间
				if (simpleCriteriaMap.get("collectTime") != null) {
					List<String> collectTimes = (List<String>) simpleCriteriaMap.get("collectTime");
					if (collectTimes != null && collectTimes.size() > 0) {
						collectTimeStart = DateUtil.parseISODate(collectTimes.get(0));
						if (collectTimes.size() > 1) {
							collectTimeEnd = DateUtil.parseISODate(collectTimes.get(1));
						}
					}
				}
			}
		}
		List<IDynamicEntity> list = collectOrderDao.findOrderCount(tenantId, branchCode, collectType, payMethod, collectTimeStart, collectTimeEnd);

		// 4. 给查询结果添加序列
		List<IDynamicEntity> resultList = new ArrayList<IDynamicEntity>();
		if (list != null && list.size() > 0) {
			Integer i = 1;
			for (Map<String, Object> cMap : list) {
				IDynamicEntity item = new DynamicEntity();
				item.setValue("rowIndex", i++);
				item.setValue("tenantId", cMap.get("tenantId"));
				item.setValue("branchCode", cMap.get("branchCode"));
				item.setValue("collectAmount", cMap.get("collectAmount"));

				// 5. 如果查询条件中有“收入种类”，查询结果就要把收入种类的显示内容修改，修改成查询条件传递的收入种类
				Integer collectype = collectType != null ? collectType : null;
				item.setValue("collectType", collectype);
				resultList.add(item);
			}
		}

		return resultList;
	}

	@Override
	public CollectOrderStaticEntity findByOrderNo(Integer tenantId, String collectOrderNo) {
		return collectOrderDao.findByOrderNo(tenantId, collectOrderNo);
	}

	@Override
	public void updateByOrderNo(Object entity) {
		collectOrderDao.updateByOrderNo(entity);
	}

	@Override
	public int deleteCollectOrder(Integer tenantId, String collectOrderNo) {
		return collectOrderDao.deleteCollectOrder(tenantId, collectOrderNo);
	}
}
