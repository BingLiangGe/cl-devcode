/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.entity.TransitBill;
import com.chenlai.cloud.ttms.express.service.IExpressService;
import com.chenlai.cloud.ttms.express.service.ISignBillService;
import com.chenlai.cloud.ttms.express.service.ITransitBillService;

/**
 * 快件扫描
 * 
 * @author swing.luo
 */
@Service("expressService")
public class ExpressServiceImpl implements IExpressService {

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private ISignBillService signBillService;

	private SimpleDateFormat dataFormat = new SimpleDateFormat("yyyyMMddHHmmss");

	@Override
	public void saves(int batchSize, List<TransitBill> transitBills, List<SignBill> signBills) {
		// 保存扫描件
		if (transitBills != null && !transitBills.isEmpty()) {
			List<List<TransitBill>> subLists = getSubList(batchSize, transitBills);
			for (List<TransitBill> trans : subLists) {
				for (TransitBill bill : trans) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperateTime()));
				}
				transitBillService.saveTransitBills(trans);
			}
		}
		// 保存签收件
		if (signBills != null && !signBills.isEmpty()) {
			List<List<SignBill>> subLists = getSubList(batchSize, signBills);
			for (List<SignBill> signs : subLists) {
				for (SignBill bill : signs) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperateTime()));
				}
				signBillService.saveSignBills(signs);
			}
		}
	}

	private Date convert2Date(String dateStr) {
		try {
			return dataFormat.parse(dateStr);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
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
