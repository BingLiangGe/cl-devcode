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
import com.chenlai.cloud.ttms.express.dao.ICollectBillDao;
import com.chenlai.cloud.ttms.express.entity.CollectBill;
import com.chenlai.cloud.ttms.express.service.ICollectScanService;

/**
 * pda揽件实现类
 * 
 * @author jerry.chen
 */
@Service("collectScanService")
public class CollectScanServiceImpl implements ICollectScanService {
	
	private static Logger log = LoggerFactory.getLogger(CollectScanServiceImpl.class);

	@Autowired
	private ICollectBillDao collectScanDao;
	
	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public void saveCollectBill(List<CollectBill> collectBills) {
		collectScanDao.saveCollectBill(collectBills);
	}

	@Override
	public List<CollectBill> findPdaCollectScan(CollectBill collectScan) {
		String innerCode = collectScan.getInnerCode();
		Integer tenantId = collectScan.getTenantId();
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
		collectScan.setBranchCodes(branchCodes);

		List<CollectBill> collectList = collectScanDao.findPdaCollectScanByEntity(collectScan);

		if (collectList != null && collectList.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
			// 只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (collectScan.getWaybillNos() != null && collectScan.getWaybillNos().size() > 0) {

				IdentityHashMap<String, CollectBill> collectMap = new IdentityHashMap<String, CollectBill>();
				for (CollectBill bill : collectList) {
					collectMap.put(new String(bill.getBillCode()), bill);
				}

				// 清空库存List，重新排序后再依次放入
				collectList.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : collectScan.getWaybillNos()) {
					iterator = collectMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							collectList.add(collectMap.get(key));
						}
					}
				}
			}
		}
		return collectList;
	}

	@Override
	public List<CollectBill> findPdaCollectScan(Integer tenantId, String billCode) {
		return null;
	}
}
