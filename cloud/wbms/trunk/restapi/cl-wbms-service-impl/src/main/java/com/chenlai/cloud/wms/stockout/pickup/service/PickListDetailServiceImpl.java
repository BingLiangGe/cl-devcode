/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stockout.pickup.dao.IPickListDetailDao;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;

/**
 * 拣货清单详情实现类
 * 
 * @author swing.luo
 */
@Service("pickListDetailService")
public class PickListDetailServiceImpl implements IPickListDetailService {

	@Autowired
	private IPickListDetailDao pickListDetailDao;

	@Override
	public void insertList(List<PickListDetail> detailList) {
		pickListDetailDao.insertList(detailList);
	}

	@Autowired
	private IPickListDetailDao pickDetailDao;

	@Override
	public List<PickListDetail> getDetailsById(Integer tenantId, String pickUpListId) {
		return pickDetailDao.getDetailsById(tenantId, pickUpListId);
	}

	@Override
	public List<PickListDetail> getDetailsByOrderId(Integer tenantId, Integer orderId) {
		return pickDetailDao.getDetailsByOrderId(tenantId, orderId);
	}

	@Override
	public void deleteByOrderId(Integer tenantId, Integer orderId) {
		pickListDetailDao.deleteByOrderId(tenantId, orderId);
	}

}
