/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.express;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.collectbill.CollectBill;
import com.chenlai.cloud.ems.collectbill.ICollectBillService;
import com.chenlai.cloud.ems.signbill.ISignBillService;
import com.chenlai.cloud.ems.signbill.SignBill;
import com.chenlai.cloud.ems.transitbill.ITransitBillService;
import com.chenlai.cloud.ems.transitbill.TransitBill;

/**
 * 快件跟踪Service实现类
 * 
 * @author swing.luo
 */
@Service("expressService")
public class ExpressServiceImpl implements IExpressService {

	@Autowired
	private ICollectBillService collectBillService;

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private ISignBillService signBillService;

	public void saves(int batchSize, List<CollectBill> collectBills, List<TransitBill> transitBills, List<SignBill> signBills) {
		// 保存揽收件
		if (collectBills != null && !collectBills.isEmpty()) {
			List<List<CollectBill>> subLists = getSubList(batchSize, collectBills);
			for (List<CollectBill> colls : subLists) {
				collectBillService.colInsertBatch(colls);
			}
		}
		// 保存扫描件
		if (transitBills != null && !transitBills.isEmpty()) {
			List<List<TransitBill>> subLists = getSubList(batchSize, transitBills);
			for (List<TransitBill> trans : subLists) {
				transitBillService.saveTransitBill(trans);
			}
		}
		// 保存签收件
		if (signBills != null && !signBills.isEmpty()) {
			List<List<SignBill>> subLists = getSubList(batchSize, signBills);
			for (List<SignBill> signs : subLists) {
				signBillService.signBillInsertBatch(signs);
			}
		}
	}

	private static <T> List<List<T>> getSubList(int batchSize, List<T> list) {
		List<List<T>> subLists = new ArrayList<List<T>>();
		int page = list.size() / batchSize;
		int left = list.size() % batchSize;
		if (left > 0) {
			page++;
		}

		for (int i = 0; i < page; i++) {

			if (i == page - 1) {
				subLists.add(list.subList(i * batchSize, list.size()));
			} else {
				subLists.add(list.subList(i * batchSize, batchSize * (i + 1) - 1));
			}
		}
		return subLists;
	}

}
