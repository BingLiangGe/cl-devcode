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

import com.chenlai.cloud.tms.pdascan.IPdaScanService;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.tms.pdascan.TtPdaSignScan;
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

	@Autowired
	private IPdaScanService pdaScanService;

	@Override
	public void saves(int batchSize, int userId, List<TransitBill> transitBills, List<SignBill> signBills) {
		// 保存扫描件
		if (transitBills != null && !transitBills.isEmpty()) {
			List<List<TransitBill>> subLists = getSubList(batchSize, transitBills);
			for (List<TransitBill> trans : subLists) {
				for (TransitBill bill : trans) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperateTime()));
					bill.setUserId(userId);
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

	@Override
	public void save2Tbms(int batchSize, int userId, List<TransitBill> transitBills, List<SignBill> signBills) {

		// 保存扫描件
		if (transitBills != null && !transitBills.isEmpty()) {
			List<List<TransitBill>> subLists = getSubList(batchSize, transitBills);
			for (List<TransitBill> trans : subLists) {
				for (TransitBill bill : trans) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperateTime()));
					bill.setUserId(userId);
				}
				// 将扫描数据同步到Tbms业务中 add by Jerry.chen 2015/07/10
				pdaScanService.syncPdaData2Tbms(this.conventBeas(trans));
			}
		}
		// 保存签收件
		if (signBills != null && !signBills.isEmpty()) {
			List<List<SignBill>> subLists = getSubList(batchSize, signBills);
			for (List<SignBill> signs : subLists) {
				for (SignBill bill : signs) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperateTime()));
				}
				// 将签收扫描数据同步到Tbms业务中 add by Jerry.chen 2015/07/21
				pdaScanService.syncPdaSignData2Tbms(this.conventSignBeans(signs));
			}
		}
	}

	/**
	 * 将TTMS中的签收扫描实体类重新封装给TBMS实体类
	 *
	 * @param srcList - TTMS签收扫描实体类集合
	 * @return TBMS签收扫描实体类集合
	 */
	private List<TtPdaSignScan> conventSignBeans(List<SignBill> srcList) {
		List<TtPdaSignScan> desList = new ArrayList<TtPdaSignScan>();
		if (srcList != null && srcList.size() > 0) {
			TtPdaSignScan tbmsBean = null;
			for (SignBill ttmsBean : srcList) {
				tbmsBean = new TtPdaSignScan();
				tbmsBean.setBranchCode(ttmsBean.getBranchCode());
				tbmsBean.setCollectDifference(ttmsBean.getCollectDifference());
				tbmsBean.setComments(ttmsBean.getComments());
				tbmsBean.setDeviceNo(ttmsBean.getDeviceNo());
				tbmsBean.setOperateTime(ttmsBean.getOperateTime());
				tbmsBean.setOrderNo(ttmsBean.getOrderNo());
				tbmsBean.setPaymentDifference(ttmsBean.getPaymentDifference());
				tbmsBean.setPhotoGraph(ttmsBean.getPhotoGraph());
				tbmsBean.setRealCollectAmount(ttmsBean.getRealCollectAmount());
				tbmsBean.setRealGoodsPayment(ttmsBean.getRealGoodsPayment());
				tbmsBean.setSignBillId(ttmsBean.getSignBillId());
				tbmsBean.setSignedPeople(ttmsBean.getSignedPeople());
				tbmsBean.setStaffCode(ttmsBean.getStaffCode());
				tbmsBean.setStatus(ttmsBean.getStatus());
				tbmsBean.setTenantId(ttmsBean.getTenantId());
				tbmsBean.setTroubleTypeName(ttmsBean.getTroubleTypeName());
				tbmsBean.setUploadTime(ttmsBean.getUploadTime());
				desList.add(tbmsBean);
			}
		}
		return desList;
	}

	/**
	 * 将TTMS中的扫描实体类重新封装给TBMS实体类
	 *
	 * @param srcList - TTMS扫描实体类集合
	 * @return TBMS扫描实体类集合
	 */
	private List<TtPdaBillScan> conventBeas(List<TransitBill> srcList) {
		List<TtPdaBillScan> desList = new ArrayList<TtPdaBillScan>();
		if (srcList != null && srcList.size() > 0) {
			TtPdaBillScan tbmsBean = null;
			for (TransitBill ttmsBean : srcList) {
				tbmsBean = new TtPdaBillScan();
				tbmsBean.setUserId(ttmsBean.getUserId());
				tbmsBean.setBranchCode(ttmsBean.getBranchCode());
				tbmsBean.setComments(ttmsBean.getComments());
				tbmsBean.setCustomerId(ttmsBean.getCustomerId());
				tbmsBean.setDeviceNo(ttmsBean.getDeviceNo());
				tbmsBean.setOperateTime(ttmsBean.getOperateTime());
				tbmsBean.setOrderNo(ttmsBean.getOrderNo());
				tbmsBean.setQuantity(ttmsBean.getQuantity());
				tbmsBean.setPhotoGraph(ttmsBean.getPhotoGraph());
				tbmsBean.setScanType(ttmsBean.getScanType());
				tbmsBean.setSiteCode(ttmsBean.getSiteCode());
				tbmsBean.setStaffCode(ttmsBean.getStaffCode());
				tbmsBean.setStatus(ttmsBean.getStatus());
				tbmsBean.setTenantId(ttmsBean.getTenantId());
				tbmsBean.setTransitBillId(ttmsBean.getTransitBillId());
				tbmsBean.setTruckNo(ttmsBean.getTruckNo());
				tbmsBean.setUploadTime(ttmsBean.getUploadTime());
				tbmsBean.setVolume(ttmsBean.getVolume());
				tbmsBean.setWeight(ttmsBean.getWeight());
				tbmsBean.setCustomerName(ttmsBean.getCustomerName());
				desList.add(tbmsBean);
			}
		}
		return desList;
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
