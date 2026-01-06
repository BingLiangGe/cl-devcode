/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.ngscan.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.dao.IStockDetailDao;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.ngscan.dao.INgScanDao;
import com.chenlai.cloud.wms.stockin.ngscan.entity.NgScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;

/**
 * 问题件服务实现类
 * 
 * @author gavinzhou
 */
@Service("ngScanService")
public class NgScanServiceImpl implements INgScanService {

	@Autowired
	private INgScanDao ngScanDao;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockDetailDao stockDetailDao;

	@Override
	public void saveNgScan(List<NgScan> ngScans) {
		if (null != ngScans && ngScans.size() > 0) {
			ngScanDao.saveNgsacn(ngScans);
		}
	}

	@Override
	public List<Scan> findNgScan(Scan scan) {
		// 查询不合格信息
		List<Scan> ngScans = ngScanDao.findNgScan(scan);

		if (ngScans != null && ngScans.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(goodsNo)作为key
			if (scan.getGoodsNos() != null && scan.getGoodsNos().size() > 0) {
				Map<String, Scan> ngScansMap = new HashMap<String, Scan>();
				for (Scan ns : ngScans) {
					ngScansMap.put(ns.getGoodsNo().trim(), ns);
				}
				// 清空库存List，重新排序后再依次放入
				ngScans.clear();
				Scan scanEntity = null;
				for (String goodsNo : scan.getGoodsNos()) {
					scanEntity = ngScansMap.get(goodsNo.trim());
					if (scanEntity != null) {
						ngScans.add(scanEntity);
					}
				}
			}
		}
		return ngScans;
	}

	@Override
	public boolean delete(Integer tenantId, String goodsNo, String branchCode) {
		ngScanDao.delete(tenantId, goodsNo, branchCode);
		// 修改不合格标识 1-合格
		stockDetailService.updateByGoodsNo(tenantId, branchCode, goodsNo, 1);
		return true;
	}

	@Override
	public void updateByGoodsNos(Integer tenantId, String branchCode, List<String> goodsNos, Integer ngMark) {
		if (goodsNos != null && goodsNos.size() > 0) {
			stockDetailDao.updateByGoodsNos(tenantId, branchCode, goodsNos, ngMark);
		}

	}
}
