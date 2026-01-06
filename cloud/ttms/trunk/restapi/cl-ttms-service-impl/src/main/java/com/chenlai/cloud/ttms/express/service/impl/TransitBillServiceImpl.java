/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.ttms.express.dao.ITransitBillDao;
import com.chenlai.cloud.ttms.express.entity.TransitBill;
import com.chenlai.cloud.ttms.express.service.ITransitBillService;

/**
 * 扫描件
 * 
 * @author swing.luo
 */
@Service("transitBillService")
public class TransitBillServiceImpl implements ITransitBillService {
	
	private static Logger log = LoggerFactory.getLogger(TransitBillServiceImpl.class);

	@Autowired
	private ITransitBillDao transitBillDao;
	
	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<TransitBill> findBillScan(TransitBill bill) {
		String innerCode = bill.getInnerCode();
		Integer tenantId = bill.getTenantId();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("innerCode", innerCode);
		List<IDynamicEntity> branchs = null;
		List<String> branchCodes = new ArrayList<String>();
		try {
			branchs = dynamicEntityService.find(tenantId, "pub_branch",paramsMap, true);
			if(null != branchs && branchs.size() > 0){
				for(int i=0; i<branchs.size(); i++){
					branchCodes.add((String) branchs.get(i).get("branchCode"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			log.error("查询网点名称失败", e);
		}
		bill.setBranchCodes(branchCodes);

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
	public void saveTransitBills(List<TransitBill> transitBills) {
		transitBillDao.saveTransitBills(transitBills);
	}

	@Override
	public List<TransitBill> getTransitBillByStatus(int tenantId, int status) {
		return transitBillDao.getTransitBillByStatus(tenantId, status);
	}

	@Override
	public List<TransitBill> getRepeatTransitBill(int tenantId, int status) {
		return transitBillDao.getRepeatTransitBill(tenantId, status);
	}

	@Override
	public List<TransitBill> getTransitBillNotByStatus(int tenantId, int status) {
		return transitBillDao.getTransitBillNotByStatus(tenantId, status);
	}

	@Override
	public void updateTransitBillStatus(int tenantId, String orderNo, int status) {
		transitBillDao.updateTransitBillStatus(tenantId, orderNo, status);
	}

	@Override
	public List<TtPdaBillScan> findByIds(int tenantId, List<Integer> ids) {
		List<TtPdaBillScan> transitBills = new ArrayList<TtPdaBillScan>();
		if (null != ids && !ids.isEmpty()) {
			Map<String, Object> params = new HashMap<String, Object>(2);
			params.put("tenantId", tenantId);
			params.put("ids", ids);
			transitBills = transitBillDao.getTransitBillListByIds(params);
		}
		return transitBills;
	}

	@Override
	public void updateTransitBillStatusByIds(int tenantId, int status, List<Integer> ids) {
		if (null != ids && !ids.isEmpty()) {
			Map<String, Object> params = new HashMap<String, Object>(3);
			params.put("tenantId", tenantId);
			params.put("ids", ids);
			params.put("status", status);
			transitBillDao.updateTransitBillStatusByIds(params);
		}

	}

}
