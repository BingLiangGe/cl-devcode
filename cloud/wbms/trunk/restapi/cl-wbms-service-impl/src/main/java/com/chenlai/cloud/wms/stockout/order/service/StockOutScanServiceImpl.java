/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stockout.order.dao.IStockOutScanDao;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutScan;

/**
 * 出货扫描数据上传接口实现
 * 
 * @author Bill XU
 */
@Service("stockOutScanService")
public class StockOutScanServiceImpl implements IStockOutScanService {

	@Autowired
	private IStockOutScanDao stockOutScanDao;

	/**
	 * 每次上传记录数比较少，直接批量上传
	 */
	@Override
	public void stockOutDataCommit(List<StockOutScan> stockOutScanDatas) {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("list", stockOutScanDatas);
		stockOutScanDao.stockOutDataCommit(param);
	}

}
