/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.topeerorderdetail;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 转同行运单明细服务实现类
 * 
 * @author Summer.Wu
 */
@Service("toPeerOrderDetailService")
public class ToPeerOrderDetailServiceImpl implements IToPeerOrderDetailService {

	@Autowired
	private IToPeerOrderDetailDao toPeerOrderDetailDao;

	@Override
	public void insertToPeerOrderDetail(ToPeerOrderDetail topeerorderdetail) {
		toPeerOrderDetailDao.insertToPeerOrderDetail(topeerorderdetail);
	}

	@Override
	public List<ToPeerOrderDetail> findToPeerOrderDetail(ToPeerOrderDetail toPeerOrderDetail) {
		return toPeerOrderDetailDao.findToPeerOrderDetail(toPeerOrderDetail);
	}

	@Override
	public Boolean confirmWayBillNo(int tenantId, String waybillno) {
		Boolean result = true;
		ToPeerOrderDetail toPeerOrderDetail = new ToPeerOrderDetail();
		toPeerOrderDetail.setTenantId(tenantId);
		List<ToPeerOrderDetail> toPeerOrderDetails = this.findToPeerOrderDetail(toPeerOrderDetail);
		int length = toPeerOrderDetails.size();
		if (length > 0) {
			for (int i = 0; i < length; i++) {
				String waybillnoDB = toPeerOrderDetails.get(i).getWayBillNo();
				if (waybillno.equals(waybillnoDB)) {
					result = false;// 已经存在则返回false;
					break;
				}
			}
		}
		return result;
	}

	@Override
	public void deleteEntityByToPeerOrderNo(String toPeerOrderNo, Integer tenantId) {
		toPeerOrderDetailDao.deleteEntityByToPeerOrderNo(toPeerOrderNo, tenantId);
	}

}
