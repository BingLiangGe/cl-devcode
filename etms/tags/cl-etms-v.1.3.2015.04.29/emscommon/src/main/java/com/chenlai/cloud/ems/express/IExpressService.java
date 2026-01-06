/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.express;

import java.util.List;

import com.chenlai.cloud.ems.collectbill.CollectBill;
import com.chenlai.cloud.ems.signbill.SignBill;
import com.chenlai.cloud.ems.transitbill.TransitBill;



/**
 * 快件跟踪Service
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
	 * @param signBills    签收件
	 */
	public void saves(int batchSize,List<CollectBill> collectBills,List<TransitBill> transitBills,List<SignBill> signBills);
	
}

