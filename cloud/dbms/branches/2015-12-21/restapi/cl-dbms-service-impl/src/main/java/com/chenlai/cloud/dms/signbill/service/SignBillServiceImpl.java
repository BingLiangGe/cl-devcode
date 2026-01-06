/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.signbill.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.service.IAccountSheetService;
import com.chenlai.cloud.dms.collectionfee.GoodsPaymentCollect.SignStatus;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.signbill.dao.ISignBillDao;
import com.chenlai.cloud.dms.signbill.entity.SignBill;

/**
 * 签收件service实现层
 * 
 * @author infi.wang
 */
@Service("signBillService")
public class SignBillServiceImpl implements ISignBillService {
	@Autowired
	private ISignBillDao signBillDao;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IGoodsPayMentCollectService goodspaymentcollectService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	@Override
	public List<SignBill> findSignBills(Integer tenantId, List<String> orderNos, Integer senderCustomerId, String siteCode,
			Integer signExplanationId, Date signStartTime, Date signEndTime, List<String> branchCodes) {
		return signBillDao.findSignBills(tenantId, orderNos, senderCustomerId, siteCode, signExplanationId, signStartTime, signEndTime, branchCodes);
	}

	/**
	 * 同步dtms库的数据到dms
	 */
	@Override
	public boolean addSignBills(List<SignBill> signBills) {
		// 将dtms传过来的数据同步到san_SignBill表中
		boolean operationResult = true;
		try {
			if (signBills != null && !signBills.isEmpty()) {
				Map<String, List<SignBill>> map = new HashMap<String, List<SignBill>>();
				map.put("signBills", signBills);
				signBillDao.addSignBills(map);
				// 签收扫描， 更新订单状态
				for (SignBill signBill : signBills) {
					Integer tenantId = signBill.getTenantId();
					String orderNo = signBill.getOrderNo();
					String siteCode = signBill.getSiteCode();
					// 更新订单状态、签收人、派件网点
					Order paramObject = new Order();
					paramObject.setTenantId(tenantId);
					paramObject.setOrderNo(orderNo);
					paramObject.setSigner(signBill.getSignName());
					paramObject.setState(DMSConstant.ORDER_STATE_NINE);
					paramObject.setDispatchBranch(siteCode);
					paramObject.setSignTime(formatter.parse(signBill.getCreateDate()));
					orderService.updateOrder(paramObject);
					// 签收网点写入fin_accountsheet表中signbranch字段
					accountSheetService.updateSign(tenantId, orderNo, AccountSheet.enumSignState.SIGNED.getValue(), siteCode,
							formatter.parse(signBill.getCreateDate()));
					// 更新货款表的签收状态和派件网点
					goodspaymentcollectService.updateSignStatus(tenantId, orderNo, SignStatus.SIGNED.getValue());
					goodspaymentcollectService.updateGoodspaymentcollect(tenantId, orderNo, siteCode);
				}
			}
		} catch (Exception e) {
			operationResult = false;
			log.error("同步san_SignBill数据异常", e);
		}
		return operationResult;
	}

	@Override
	public void updateSignBill(SignBill signBill) {
		signBillDao.updateSignBill(signBill);
	}

	@Override
	public void deleteSignBill(Integer signBillId) {
		signBillDao.deleteSignBill(signBillId);
	}

	@Override
	public List<SignBill> findSignBillByOrderNo(Integer tenantId, String orderNo) {
		return signBillDao.findSignBillByOrderNo(tenantId, orderNo);
	}

	@Override
	public List<String> findOrderNos(Integer tenantId, List<String> orderNos) {
		return signBillDao.findOrderNos(tenantId, orderNos);
	}

	@Override
	public void batchSaveSignbill(List<SignBill> signBills) {
		signBillDao.batchSaveSignbill(signBills);
	}

	@Override
	public List<String> findOrderNosByCanceled(Integer tenantId, List<String> orderNos) {
		return signBillDao.findOrderNosByCanceled(tenantId, orderNos);
	}

}
