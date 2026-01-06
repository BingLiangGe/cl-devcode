/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 库存异动实现类
 * 
 * @author jerry.chen
 */
@Service("stockChangeService")
public class StockChangeServiceImpl implements IStockChangeService {

	@Autowired
	private IStockChangeDao stockChangeDao;

	@Override
	public void save(StockChange stockChange) {
		// 数量取绝对值
		stockChange.setQuantity(Math.abs(stockChange.getQuantity()));
		// 类型为2结尾的表示库存减少，存负数
		if (String.valueOf(stockChange.getChangeType()).endsWith("2")) {
			stockChange.setQuantity(stockChange.getQuantity() * (-1));
		}
		stockChangeDao.save(stockChange);
	}
}
