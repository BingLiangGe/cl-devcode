/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 运单信息审核实现类
 * 
 * @author Lance.Lin
 */
@Service("WayBillAuditService")
public class WayBillAuditServiceImpl implements IWayBillAuditService {

	@Autowired
	private IWayBillAuditDao wayBillAuditDao;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IBizLogService bizLogService;

	@Override
	public List<WayBill> findWayBill(WayBill waybill, Stock stock) throws SQLException {
		// 查询运单信息
		List<WayBill> wayBills = wayBillAuditDao.findWayBill(waybill);

		if (wayBills != null && wayBills.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (waybill.getWayBillNos() != null && waybill.getWayBillNos().size() > 0) {
				IdentityHashMap<String, WayBill> waybillMap = new IdentityHashMap<String, WayBill>();
				for (WayBill wb : wayBills) {
					waybillMap.put(new String(wb.getWayBillNo()), wb);
				}

				// 清空库存List，重新排序后再依次放入
				wayBills.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : waybill.getWayBillNos()) {
					iterator = waybillMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							wayBills.add(waybillMap.get(key));
						}
					}
				}
			}
		}
		return wayBills;
	}

	@Override
	public void delete(String userCode, Integer userId, Integer tenantId, String waybillNo) throws SQLException {
		// 删除运单前，如果该单的支付方式是月结，那么需要将客户的欠款还原
		IDynamicEntity oldWaybill = null;
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		paramsMap.put("waybillNo", waybillNo);
		List<IDynamicEntity> list = dynamicEntityService.find(tenantId, "wb_waybill", paramsMap);
		if (list != null && list.size() > 0) {
			oldWaybill = list.get(0);
			Float oldPrepaidAmount = 0F;
			Integer oldPrepaidPayMethod = 0;
			Integer customerId = 0;
			if (oldWaybill != null) {
				oldPrepaidAmount = Float.parseFloat(String.valueOf(oldWaybill.getValue("prepaidAmount")));// 取得历史寄付金额
				oldPrepaidPayMethod = Integer.parseInt(String.valueOf(oldWaybill.get("prepaidPayMethod")));// 获取历史支付方式
				customerId = Integer.parseInt(String.valueOf(oldWaybill.get("senderCustomerId")));
				// 如果运单添加时是月结，则需要还原客户的欠款。
				if (customerId != null && oldPrepaidPayMethod == 2) {
					IDynamicEntity customerEntity = null;
					// 当支付方式为2（月结），那么将寄付金额累加到客户的欠款当中
					customerEntity = dynamicEntityService.findById(tenantId, "pub_customer", customerId);
					if (customerEntity != null) {
						Float arreasamount = (Float) customerEntity.getValue("arreasAmount");
						if (arreasamount == null) {
							arreasamount = 0F;
						}
						customerEntity.setValue("arreasAmount", arreasamount - oldPrepaidAmount);
						List<IDynamicEntity> customerEntitys = new ArrayList<IDynamicEntity>();
						customerEntitys.add(customerEntity);
						dynamicEntityService.update(tenantId, "pub_customer", customerEntitys);
					}
				}
			}
		}
		// 记录操作日志前方法---查找旧值
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("waybillNo", waybillNo);
		map.put("tenantId", tenantId);

		List<Map<String, Object>> oldValues = bizLogService.bizLogBefore(map, tenantId, "wb_waybill");

		// 删除运单信息
		wayBillAuditDao.delete(tenantId, waybillNo);

		// 删除货物明细
		List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
		IDynamicEntity dynamicEntity = new DynamicEntity();
		dynamicEntity.put("tenantId", tenantId);
		dynamicEntity.put("waybillNo", waybillNo);
		entities.add(dynamicEntity);
		dynamicEntityService.delete(tenantId, "wb_waybillgoods", entities);

		// 删除费用明细
		dynamicEntityService.delete(tenantId, "wb_waybillfee", entities);

		// 删除子单号
		dynamicEntityService.delete(tenantId, "wb_waybillchildbills", entities);

		// 删除库存信息
		stockService.deleteStockByTenantIdAndWaybillNo(tenantId, waybillNo);

		// 记录操作日志 后方法 ---保存操作日志
		bizLogService.bizLogAfter(oldValues, map, tenantId, "wb_waybill", userId, userCode, BizLogAction.DELETE);
	}

	@Override
	public List<WayBill> audit(List<WayBill> wayBills) throws SQLException {
		for (WayBill wayBill : wayBills) {
			if (wayBill.getAuditState() == 0) {
				wayBill.setAuditState(1);
				wayBillAuditDao.update(wayBill);
			}
		}
		return null;
	}
}
