/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.backbill;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.customer.Customer;
import com.chenlai.cloud.paas.customer.ICustomerService;

/**
 * 回单管理实现类
 *
 * @author wolf.lang vincent.deng
 */
@Service("backBillService")
public class BackBillServiceImpl implements IBackBillService {

	@Autowired
	private IBackBillDao backBillDao;

	@Autowired
	private ICustomerService customerService;

	@Override
	public List<IDynamicEntity> findScanInfo(String backBillNo, UserSession user, String scanType, String receiverName, String senderCustomer,
			String preOrNextBranch) {

		List<IDynamicEntity> result = this.findScanInfo(backBillNo, user.getTenantId(), receiverName, senderCustomer);

		if (CollectionUtils.isNotEmpty(result)) {
			Map<String, Object> scanInfo = result.get(0); // 因为一个回单号只能找到一条运单信息
			scanInfo.put("operateTime", new Date());
			scanInfo.put("operator", user.getUserName());
			scanInfo.put("scanType", scanType);
			scanInfo.put("preOrNextBranch", preOrNextBranch);
			scanInfo.put("branchCode", user.getBranchCode());
		} else {
			IDynamicEntity entity = new DynamicEntity();
			entity.put("error", "1");
			result = new ArrayList<IDynamicEntity>();
			result.add(entity);
		}
		return result;
	}

	@Override
	public List<IDynamicEntity> findScanInfo(String backBillNo, Integer tenantId, String receiverName, String senderCustomer) {
		return backBillDao.findScanInfo(backBillNo, tenantId, receiverName, senderCustomer);
	}

	@Override
	public String findReceiver(String backBillNo, Integer tenantId) {
		return backBillDao.findReceiver(backBillNo, tenantId);
	}

	@Override
	public String findSender(String backBillNo, Integer tenantId) {
		return backBillDao.findSender(backBillNo, tenantId);
	}

	@Override
	public boolean saveScanInfo(DynamicExchangeEntity paramEntity, UserSession user) {
		@SuppressWarnings("unchecked")
		List<IDynamicEntity> data = (List<IDynamicEntity>) paramEntity.getMain();
		for (int i = 0, len = data.size(); i < len; i++) {
			IDynamicEntity entity = data.get(i);

			entity.setValue("tenantId", user.getTenantId());
			entity.setValue("operator", user.getUserId());
			entity.setValue("operateTime", new Date());
			if (entity.getValue("attachUrl") == null) {
				entity.setValue("attachUrl", "");
			}
			if (entity.getValue("preOrNextBranch") == null) {
				entity.setValue("preOrNextBranch", "");
			}
			if (entity.getValue("attachName") == null) {
				entity.setValue("attachName", "");
			}
		}
		backBillDao.saveScanInfo(data);
		return true;
	}

	@Override
	public List<IDynamicEntity> findMonitorInfo(Integer tenantId, Date startSenderTime, Date endSenderTime, List<String> branchCodes) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("startSenderTime", startSenderTime);
		params.put("endSenderTime", endSenderTime);
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		for (String branchCode : branchCodes) { // 循环得出每一个网点的数据
			params.put("branchCode", branchCode);

			DynamicEntity entity = new DynamicEntity();

			// -------------------寄件网点统计start----------------------------
			List<String> senderTotalList = backBillDao.findSenderTotalCount(params);
			entity.setValue("senderTotal", senderTotalList.size());// 寄件 总件数
			entity.setValue("senderTotalBackBillNos", senderTotalList);// 寄件 总件数的回单list

			params.put("backBillNos", senderTotalList); // 加入总数的包含的回单号

			List<String> senderArrialList = backBillDao.findSenderArrialCount(params);
			entity.setValue("arrival", senderArrialList.size());// 已到未返
			entity.setValue("arrivalBackBillNos", senderArrialList);// 已到未返的回单list

			List<String> senderBackCount = backBillDao.findSenderBackCount(params);
			entity.setValue("back", senderBackCount.size());// 已返
			entity.setValue("backBillNos", senderBackCount);// 已返的回单list

			List<String> senderNotArrialList = new ArrayList<String>();
			for (int i = 0, len = senderTotalList.size(); i < len; i++) { // 添加空元素，否则copy报错
				senderNotArrialList.add("");
			}
			Collections.copy(senderNotArrialList, senderTotalList);
			senderNotArrialList.removeAll(senderArrialList);
			senderNotArrialList.removeAll(senderBackCount);
			entity.setValue("notArrival", senderNotArrialList.size());// 未到
			entity.setValue("notArrivalBackBillNos", senderNotArrialList);// 未到
			// -----------------------寄件网点统计end--------------------------------

			// ----------------------派件网点统计start--------------------------------
			List<String> receiverTotalList = backBillDao.findReceiverTotalCount(params);
			entity.setValue("deliveryTotal", receiverTotalList.size());// 派件的 总件数
			entity.setValue("deliveryTotalBillNos", receiverTotalList);// 派件的 总件数的回单list

			params.put("backBillNos", receiverTotalList); // 加入总数的包含的回单号

			List<String> receiverPickUpList = backBillDao.findReceiverPickUpCount(params);
			entity.setValue("pickUp", receiverPickUpList.size());// 已收未发
			entity.setValue("pickUpBillNos", receiverPickUpList);// 已收未发的回单list

			List<String> receiverSenderList = backBillDao.findReceiverSenderCount(params);
			entity.setValue("sender", receiverSenderList.size());// 已发
			entity.setValue("senderBillNos", receiverSenderList);// 已发的回单list

			List<String> receiverNotPickUpList = new ArrayList<String>();
			for (int i = 0, len = receiverTotalList.size(); i < len; i++) {// 添加空元素，否则copy报错
				receiverNotPickUpList.add("");
			}
			Collections.copy(receiverNotPickUpList, receiverTotalList);
			receiverNotPickUpList.removeAll(receiverPickUpList);
			receiverNotPickUpList.removeAll(receiverSenderList);
			entity.setValue("notPickUp", receiverNotPickUpList.size());// 未收
			entity.setValue("notPickUpBillNos", receiverNotPickUpList);// 已发的回单list

			// ----------------------派件网点统计end----------------------------------
			entity.setValue("branchCode", branchCode);
			result.add(entity);
		}
		return result;
	}

	// 回单查询
	@Override
	public List<IDynamicEntity> findBackBill(int tenantId, List<String> branchCodes, Map<String, Object> params) {

		List<IDynamicEntity> results = null;
		if (params.get("senderbranch") == null && params.get("sendercustomer") == null && params.get("receiverdestination") == null
				&& params.get("receiverbranch") == null && params.get("receivercustomer") == null) {
			params.put("tenantId", tenantId); // 租户id
			params.put("branchCodes", branchCodes);
			params.put("queryType", 1);
			results = backBillDao.findBackBill(params);

		} else {
			params.put("tenantId", tenantId); // 租户id
			params.put("queryType", 2);
			params.put("branchCodes", branchCodes); // 网点编号
			results = backBillDao.findBackBill(params);
		}
		return results;
	}

	@Override
	public List<IDynamicEntity> findBackBillbyNo(String queryType, List<String> allBillNos, Integer tenantId, List<String> branchCodes) {
		List<IDynamicEntity> resultsto = new ArrayList<IDynamicEntity>();
		List<IDynamicEntity> results = backBillDao.findBackBillbyNo(queryType, allBillNos, tenantId, branchCodes);
		// PDA收件扫描，写入收件客户中、PDA返件扫描，写入寄件客户中
		for (Map<String, Object> resultObj : results) {
			// 通过客户编号查询客户名称 hardy.cui
			String customerCode = (String) resultObj.get("customercode");
			Customer customer = new Customer();
			customer.setTenantId(tenantId);
			customer.setCustomerCode(customerCode);
			List<Customer> customers = customerService.find(customer);
			if (customerCode != null && "13".equals(resultObj.get("scantype").toString())) {
				resultObj.put("receiverCustomer", customers.get(0).getCustomerName());
			}
			if (customerCode != null && "12".equals(resultObj.get("scantype").toString())) {
				resultObj.put("senderCustomer", customers.get(0).getCustomerName());
			}
			// if (resultObj.get("customername") != null && "13".equals(resultObj.get("scantype").toString())) {
			// resultObj.put("receiverCustomer", resultObj.get("customername"));
			// }
			// if (resultObj.get("customername") != null && "12".equals(resultObj.get("scantype").toString())) {
			// resultObj.put("senderCustomer", resultObj.get("customername"));
			// }
		}
		for (String bill : allBillNos) {
			for (Map<String, Object> result : results) {
				DynamicEntity entity = new DynamicEntity();

				if (queryType.equals("1") && bill.equals(result.get("backbillNo"))) {
					entity.putAll(result);
					entity.setValue("attachName", result.get("attachName") == null ? "" : result.get("attachName"));
					resultsto.add(entity);
				}

				if (queryType.equals("2") && bill.equals(result.get("waybillNo"))) {
					entity.putAll(result);
					entity.setValue("attachName", result.get("attachName") == null ? "" : result.get("attachName"));
					resultsto.add(entity);
				}
			}
		}

		return resultsto;
	}

	@Override
	public List<IDynamicEntity> findMidMonitorInfo(Integer tenantId, Date startSenderTime, Date endSenderTime, List<String> branchCodes) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("startSenderTime", startSenderTime);
		params.put("endSenderTime", endSenderTime);

		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		for (String branchCode : branchCodes) {
			DynamicEntity entity = new DynamicEntity();
			params.put("branchCode", branchCode);
			entity.setValue("branchCode", branchCode);
			// 1.总数
			List<String> totalList = backBillDao.findMidBranchTotal(params);
			entity.setValue("senderTotal", totalList.size());
			entity.setValue("senderTotalBackBillNos", totalList);

			params.put("backBillNos", totalList); // 参数中加入总数查询出的回单号，避免下面的计算包括两头的网点
			// 2.已到未发
			List<String> arrivalList = backBillDao.findMidBranchArrival(params);
			entity.setValue("arrival", arrivalList.size());
			entity.setValue("arrivalBackBillNos", arrivalList);

			// 3.已发
			List<String> senderList = backBillDao.findMidBranchSender(params);
			entity.setValue("sender", senderList.size());
			entity.setValue("senderBillNos", senderList);

			// 4.未到
			List<String> noArrivalList = new ArrayList<String>();

			// 将总数的list复制给未到达的list
			for (int i = 0, len = totalList.size(); i < len; i++) {
				noArrivalList.add("");
			}
			Collections.copy(noArrivalList, totalList);

			// 删除已到未发的记录
			noArrivalList.removeAll(arrivalList);

			// 删除已发的记录
			noArrivalList.removeAll(senderList);

			entity.setValue("notArrival", noArrivalList.size());
			entity.setValue("notArrivalBackBillNos", noArrivalList);

			result.add(entity);
		}

		return result;
	}

	@Override
	public List<String> validateBackBillNo(List<? extends IDynamicEntity> main, Integer tenantId, String scanType) {
		List<String> backBillNos = new ArrayList<String>();
		for (int i = 0, len = main.size(); i < len; i++) {
			backBillNos.add(main.get(i).getValue("backBillNo").toString());
		}
		return backBillDao.validateBackBillNo(backBillNos, tenantId, scanType);
	}

	@Override
	public List<String> validateBackBillNo(String backBillNo, Integer tenantId, String scanType) {
		List<String> backBillNos = new ArrayList<String>();
		backBillNos.add(backBillNo);
		return backBillDao.validateBackBillNo(backBillNos, tenantId, scanType);
	}

	@Override
	public List<IDynamicEntity> findMidBranchBackBill(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		if (simpleCriteria != null) {
			// 获得发车时间
			@SuppressWarnings("unchecked")
			List<String> senderTime = (List<String>) simpleCriteria.get("senderTime");
			if (CollectionUtils.isNotEmpty(senderTime)) {
				String startSenderTimeStr = senderTime.get(0);
				if (StringUtils.isNotEmpty(startSenderTimeStr)) {
					simpleCriteria.put("startSenderTime", DateUtil.parseISODate(startSenderTimeStr));
				}
				if (senderTime.size() > 1) {
					String endSenderTimeStr = senderTime.get(1);
					if (StringUtils.isNotEmpty(endSenderTimeStr)) {
						simpleCriteria.put("endSenderTime", DateUtil.parseISODate(endSenderTimeStr));
					}
				}
			}

			simpleCriteria.put("tenantId", tenantId);
			String type = (String) simpleCriteria.get("type");
			if ("1".equals(type)) { // 总数
				return backBillDao.findMidBranchTotalDetail(simpleCriteria);
			} else if ("2".equals(type)) {// 到达未发
				return backBillDao.findMidBranchArrivalDetail(simpleCriteria);
			} else if ("3".equals(type)) {// 未到
				return backBillDao.findMidBranchNotArrivalDetail(simpleCriteria);
			} else if ("4".equals(type)) {// 已发
				return backBillDao.findMidBranchSenderDetail(simpleCriteria);
			} else if ("s1".equals(type)) {
				return backBillDao.findSenderTotalDetail(simpleCriteria);
			} else if ("s2".equals(type)) {
				return backBillDao.findSenderArrialDetail(simpleCriteria);
			} else if ("s3".equals(type)) {
				return backBillDao.findSenderNotArrialDetail(simpleCriteria);
			} else if ("s4".equals(type)) {
				return backBillDao.findSenderBackDetail(simpleCriteria);
			} else if ("d1".equals(type)) {
				return backBillDao.findReceiverTotalDetail(simpleCriteria);
			} else if ("d2".equals(type)) {
				return backBillDao.findReceiverPickUpDetail(simpleCriteria);
			} else if ("d3".equals(type)) {
				return backBillDao.findReceiverNotPickUpDetail(simpleCriteria);
			} else if ("d4".equals(type)) {
				return backBillDao.findReceiverSenderDetail(simpleCriteria);
			}
		}
		return result;
	}

}
