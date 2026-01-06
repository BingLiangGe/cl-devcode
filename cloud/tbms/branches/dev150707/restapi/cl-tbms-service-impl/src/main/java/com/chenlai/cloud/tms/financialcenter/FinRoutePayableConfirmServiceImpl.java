/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 干线费应付确认的业务逻辑接口的实现逻辑
 * 
 * @author arvin.yang
 */
@Service("finRoutePayableConfirmService")
public class FinRoutePayableConfirmServiceImpl implements IFinRoutePayableConfirmService {

	@Autowired
	private IFinRoutePayableConfirmDao finRoutePayableConfirmDao;

	@Autowired
	private IFinRoutePayableDetailDao finRoutePayableDetailDao;

	@Override
	public List<FinRoutePayableConfirm> findFinRoutePayment(Map<String, Object> params) {
		return finRoutePayableConfirmDao.findFinRoutePayment(params);
	}

	@Override
	public void insertFinRoutePayment(List<FinRoutePayableConfirm> insertRows, Map<String, Object> params) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		for (FinRoutePayableConfirm routePayable : insertRows) {

			if (routePayable != null) {
				Integer confirmState = routePayable.getConfirmState();
				routePayable.setCreator((Integer) params.get("userId"));
				try {
					routePayable.setCreateTime(sdf.parse((String) params.get("createTime")));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				routePayable.setConfirmState(1);
				finRoutePayableConfirmDao.insertFinRoutePayment(routePayable);
				Integer confirmId = routePayable.getConfirmId();

				// 获取明细数据

				params.put("receiveBranch", routePayable.getReceiveBranch());
				params.put("confirmState", confirmState);
				List<FinRoutePayableDetail> finRoutePayableDetailList = findFinRoutePayableDetail(params);
				for (FinRoutePayableDetail finRoutePayableDetail : finRoutePayableDetailList) {
					finRoutePayableDetail.setConfirmId(confirmId);
					insertFinRoutePaymentDetail(finRoutePayableDetail);
				}

			}
		}

	}

	@Override
	public List<FinRoutePayableDetail> findFinRoutePayableDetail(Map<String, Object> params) {
		return finRoutePayableDetailDao.findFinRoutePaymentDetail(params);
	}

	@Override
	public void insertFinRoutePaymentDetail(FinRoutePayableDetail finRoutePayableDetail) {
		finRoutePayableDetailDao.insertFinRoutePaymentDetail(finRoutePayableDetail);
	}
}
