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
import com.chenlai.cloud.tms.pdascan.TtPdaSignScan;
import com.chenlai.cloud.ttms.express.dao.ISignBillDao;
import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.service.ISignBillService;

/**
 * 签收件实现类
 * 
 * @author swing.luo
 */
@Service("signBillService")
public class SignBillServiceImpl implements ISignBillService {
	
	private static Logger log = LoggerFactory.getLogger(SignBillServiceImpl.class);

	@Autowired
	private ISignBillDao signBillDao;
	
	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public void saveSignBills(List<SignBill> bills) {
		signBillDao.saveSignBills(bills);
	}

	@Override
	public List<SignBill> getSignBillByStatus(int tenantId, int status) {
		return signBillDao.getSignBillByStatus(tenantId, status);
	}

	/**
	 * 查询重复签收记录
	 *
	 * @return List<SignBill>
	 */
	@Override
	public List<SignBill> getRepeatSignBill(int tenantId, int status) {
		return signBillDao.getRepeatSignBill(tenantId, status);
	}

	@Override
	public List<SignBill> getSignBillNotByStatus(int tenantId, int status) {
		return signBillDao.getSignBillNotByStatus(tenantId, status);
	}

	@Override
	public void updateSignBillStatus(int tenantId, String orderNo, int status) {
		signBillDao.updateSignBillStatus(tenantId, orderNo, status);
	}

	@Override
	public List<TtPdaSignScan> findByIds(int tenantId, List<Integer> ids) {
		List<TtPdaSignScan> signBills = new ArrayList<TtPdaSignScan>();
		if (null != ids && !ids.isEmpty()) {
			Map<String, Object> params = new HashMap<String, Object>(2);
			params.put("tenantId", tenantId);
			params.put("ids", ids);
			signBills = signBillDao.getSignBillListByIds(params);
		}
		return signBills;
	}

	@Override
	public void updateSignBillStatusByIds(int tenantId, int status, List<Integer> ids) {
		if (null != ids && !ids.isEmpty()) {
			Map<String, Object> params = new HashMap<String, Object>(3);
			params.put("tenantId", tenantId);
			params.put("ids", ids);
			params.put("status", status);
			signBillDao.updateSignBillStatusByIds(params);
		}
	}

	@Override
	public List<SignBill> findSignBillScan(SignBill signBill) {
		String innerCode = signBill.getInnerCode();
		Integer tenantId = signBill.getTenantId();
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
		signBill.setBranchCodes(branchCodes);

		List<SignBill> signBills = signBillDao.findSignBillScan(signBill);

		if (signBills != null && signBills.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
			// 只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (signBill.getWaybillNos() != null && signBill.getWaybillNos().size() > 0) {

				IdentityHashMap<String, SignBill> signScanMap = new IdentityHashMap<String, SignBill>();
				for (SignBill bill : signBills) {
					signScanMap.put(new String(bill.getOrderNo()), bill);
				}

				// 清空库存List，重新排序后再依次放入
				signBills.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : signBill.getWaybillNos()) {
					iterator = signScanMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							signBills.add(signScanMap.get(key));
						}
					}
				}
			}
		}

		for (SignBill bill : signBills) {
			bill.setScanType("20");// 类型为签收扫描
		}

		return signBills;
	}
}
