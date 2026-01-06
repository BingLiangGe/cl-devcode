/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.service;

import java.util.List;

import com.chenlai.cloud.ttms.express.entity.CollectBill;
import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.entity.TransitBill;

/**
 * 快件扫描
 *
 * @author swing.luo
 */
public interface IExpressService {

	/**
	 *
	 * 批量保存揽件，扫描，签收件数据
	 *
	 * @param collectBills 揽收件
	 * @param transitBills 扫描件
	 * @param signBills 签收件
	 */
	public List<List<?>> saves(Integer batchSize, Integer userId, List<TransitBill> transitBills, List<SignBill> signBills,
			List<CollectBill> collectBills);

	public void save2Tbms(Integer batchSize, Integer userId, List<TransitBill> transitBills, List<SignBill> signBills, List<CollectBill> collectBills);
}
