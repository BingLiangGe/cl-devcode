/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 运单信息审核实现类
 * 
 * @author Lance.Lin
 */
@Service("wayBillChildBillsService")
public class WayBillChildBillsServiceImpl implements IWayBillChildBillsService {

	@Autowired
	private IWayBillAuditDao wayBillAuditDao;

	@Autowired
	private IWayBillChildBillsDao wayBillChildBillsDao;

	@Override
	public List<WayBill> findChildBills(WayBill waybill) throws SQLException {
		// 查询子单打印运单信息
		List<WayBill> wayBills = wayBillAuditDao.findChildBills(waybill);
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
	public boolean findWayBillChildBillsCount(Integer tenantId, Integer billDetailId, List<String> childBillNos) {
		if (childBillNos == null || childBillNos.size() == 0) {
			return false;
		}

		int count = wayBillChildBillsDao.findWayBillChildBillsCount(tenantId, billDetailId, childBillNos);
		return count == 0 ? false : true;
	}

	@Override
	public boolean deleteWayBillChildBills(Integer tenantId, Integer billDetailId) {
		int count = wayBillChildBillsDao.deleteWayBillChildBills(tenantId, billDetailId);
		return count == 0 ? false : true;
	}

	@Override
	public Integer addWayBillChildBills(List<WayBillChildBills> childBillList) {
		return wayBillChildBillsDao.addWayBillChildBills(childBillList);
	}
}
