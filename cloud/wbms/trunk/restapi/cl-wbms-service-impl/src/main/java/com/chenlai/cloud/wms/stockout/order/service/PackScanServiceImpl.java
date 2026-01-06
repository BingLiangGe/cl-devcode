/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockout.order.dao.IPackScanDao;
import com.chenlai.cloud.wms.stockout.order.entity.PackScan;

/**
 * 装箱单打印Service实现类
 * 
 * @author Lance.lin
 */
@Service("packScanService")
public class PackScanServiceImpl implements IPackScanService {

	@Autowired
	private IPackScanDao packScanDao;

	@Override
	public List<PackScan> findPackScan(PackScan packScan) {
		return packScanDao.findPackScan(packScan);
	}

	@Override
	public List<Scan> findPackScanDetailed(Scan scan) {
		// 查询装箱信息
		List<Scan> packScans = packScanDao.findPackScanDetailed(scan);

		if (packScans != null && packScans.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(goodsNo)作为key
			if (scan.getGoodsNos() != null && scan.getGoodsNos().size() > 0) {
				Map<String, Scan> ngScansMap = new HashMap<String, Scan>();
				for (Scan ns : packScans) {
					ngScansMap.put(ns.getGoodsNo().trim(), ns);
				}
				// 清空库存List，重新排序后再依次放入
				packScans.clear();
				Scan scanEntity = null;
				for (String goodsNo : scan.getGoodsNos()) {
					scanEntity = ngScansMap.get(goodsNo.trim());
					if (scanEntity != null) {
						packScans.add(scanEntity);
					}
				}
			}
		}
		return packScans;
	}

	@Override
	public boolean delete(Integer tenantId, String goodsNo, String branchCode) {
		packScanDao.delete(tenantId, goodsNo, branchCode);
		return true;
	}

	@Override
	public void commitOutPack(List<PackScan> outPackScans) {
		packScanDao.commitOutPackScan(outPackScans);

	}

	@Override
	public Integer findOutPackCountByOrderId(Integer tenantId, Integer orderId) {
		return packScanDao.findOutPackCountByOrderId(tenantId, orderId);
	}

	@Override
	public void deleteInList(Integer tenantId, List<String> goodsNos) {
		if (tenantId != null && !goodsNos.isEmpty()) {
			packScanDao.deleteInList(tenantId, goodsNos);
		}
	}
}
