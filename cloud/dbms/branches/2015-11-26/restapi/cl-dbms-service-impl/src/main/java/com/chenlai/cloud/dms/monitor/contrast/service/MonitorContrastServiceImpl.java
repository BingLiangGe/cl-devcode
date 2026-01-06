/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.monitor.contrast.dao.IMonitorContrastDao;
import com.chenlai.cloud.dms.monitor.contrast.entity.ArriveOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.ArriveOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.DispatchOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.DispatchOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.ReceiverOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SenderOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SenderOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.SignOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SignOrderDetail;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 监控管理服务实现层（包括收件、发件、到件、派件、签收监控）
 * 
 * @author infi.wang
 */
@Service("monitorContrastService")
public class MonitorContrastServiceImpl implements IMonitorContrastService {
	@Autowired
	private IMonitorContrastDao montrastContrastDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@SuppressWarnings("rawtypes")
	@Override
	public List<ReceiverOrder> findReceiverCount(Integer tenantId, Integer senderCustomerId, String customerCode, Date orderStartTime, Date orderEndTime,
			Date scanStartDate, Date scanEndDate) throws SQLException {
		// 统计数据集
		List<ReceiverOrder> orders = new ArrayList<ReceiverOrder>();
		// 客户数据集
		List<IDynamicEntity> customers = new ArrayList<IDynamicEntity>();
		customers = dynamicEntityService.find(tenantId, "pub_customer");
		// 客户分组时所用保存客户id
		Map<Integer,String> customerMap = new HashMap<Integer,String>();
		// 迭代当前订单 客户id、客户编号
		Integer ctmId = null;
		String ctmCode ="";
		// 客户数据集迭代客户id、客户编号
		Integer ICtmId = null;
		String ICtmCode ="";
		// 1. 先查询出在条件下的所有符合订单数据---(订单号、客户id、客户编号)
		List<ReceiverOrder> orderLists = montrastContrastDao.findReceiverOrder(tenantId,senderCustomerId,orderStartTime,orderEndTime);
		// 迭代数据集删除客户编号为空数据并且填充对应的客户id
		Iterator orderIt = orderLists.iterator();
		while(orderIt.hasNext()){
			ReceiverOrder receiverOrder =(ReceiverOrder) orderIt.next();
			ctmId = receiverOrder.getSenderCustomerId();
			// 寄件客户id为空删除当前订单
			if (ctmId == null){
				orderIt.remove();
			} else{
				//遍历客户集合(填充订单数据集中客户编号)
				for(IDynamicEntity customer : customers){
					ICtmId = NumberUtils.toInt(customer.get("customerId").toString());
					// 发件客户id相同时填充客户编号
					if(ICtmId.equals(ctmId)){
						receiverOrder.setCustomerCode(customer.get("customerCode").toString());
						break;
					}
				}
				// 记录不重复发件客户id和编号
				if(!customerMap.containsKey(ctmId)){
					customerMap.put(ctmId,receiverOrder.getCustomerCode());
				}
			}
		}
		// 2. 然后查询出在条件下符合的所有扫描数据---(订单号、客户id、客户编号)
		List<ReceiverOrder> scanLists = montrastContrastDao.findReceiverScan(tenantId, customerCode, scanStartDate, scanEndDate);
		// 迭代数据集删除客户编号为空数据并且填充对应的客户id
		Iterator scanIt = scanLists.iterator();
		while(scanIt.hasNext()){
			ReceiverOrder receiverOrder =(ReceiverOrder) scanIt.next();
			ctmCode = receiverOrder.getCustomerCode();
			// 寄件客户编号为空删除当前订单
			if (!StringUtils.isNotBlank(ctmCode)){
				scanIt.remove();
			} else{
				//遍历客户集合(填充扫描数据集中客户id)
				for(IDynamicEntity customer : customers){
					ICtmCode = customer.get("customerCode").toString();
					// 发件客户编号相同时填充客户id
					if(ICtmCode.equals(ctmCode)){
						receiverOrder.setSenderCustomerId((Integer)customer.get("customerId"));
						break;
					}
				}
				// 记录不重复发件客户id和编号
				if(!customerMap.containsKey(receiverOrder.getSenderCustomerId())){
					customerMap.put(receiverOrder.getSenderCustomerId(),ctmCode);
				}
			}
		}
		//3. 数据匹配(订单数据和扫描数据已过滤处理...)
		// 1)订单数量
		// 2)扫描数量
		// 3)有订单无扫描
		// 3)有扫描无订单
		for(Object customer : customerMap.keySet()){
			ReceiverOrder receiverOrder = new ReceiverOrder();
			Integer orderQuantity = 0;
			Integer transitQuantity = 0;
			Integer onlyOrderQuantity = 0;
			Integer onlyTransitQuantity = 0;
			Integer customerId = (Integer)customer;
			String Code = customerMap.get(customerId);
			for(ReceiverOrder order : orderLists){
				if(order.getSenderCustomerId().equals(customerId)){
					orderQuantity=orderQuantity+1;
				}
			}
			for(ReceiverOrder scan : scanLists){
				if(scan.getSenderCustomerId().equals(customerId)){
					transitQuantity=transitQuantity+1;
				}
			}
			// 扫描与订单中的订单编号、客户id
			Integer orderCustomerId = null;
			String orderNo = "";
			Integer scanCustomerId = null;
			String scanOrderNo = "";
			// 有订单无扫描
			for(ReceiverOrder order : orderLists){
				if(customerId.equals(order.getSenderCustomerId())){
					boolean onlyOrder = true;
					orderCustomerId = order.getSenderCustomerId();
					orderNo =order.getOrderNo();		
					for(ReceiverOrder scan : scanLists){
						scanCustomerId = scan.getSenderCustomerId();
						scanOrderNo =scan.getOrderNo();	
						if(orderCustomerId.equals(scanCustomerId) && orderNo.equals(scanOrderNo)){
							//有订单有扫描
							onlyOrder = false;
							break;
						}
					}
					//有订单无扫描
					if(onlyOrder){
						onlyOrderQuantity=onlyOrderQuantity+1;
					}
				}
			}
			// 有扫描无订单
			for(ReceiverOrder scan : scanLists){
				if(customerId.equals(scan.getSenderCustomerId())){
					boolean onlyScan = true;
					scanCustomerId = scan.getSenderCustomerId();
					scanOrderNo =scan.getOrderNo();
					for(ReceiverOrder order : orderLists){
						orderCustomerId = order.getSenderCustomerId();
						orderNo =order.getOrderNo();		
						if(orderCustomerId.equals(scanCustomerId) && orderNo.equals(scanOrderNo)){
							//有订单有扫描
							onlyScan = false;
							break;
						}
					}
					//有扫描无订单
					if(onlyScan){
						onlyTransitQuantity=onlyTransitQuantity+1;
					}
				}
			}
			receiverOrder.setSenderCustomerId(customerId);
			receiverOrder.setCustomerCode(Code);
			receiverOrder.setOrderQuantity(orderQuantity);
			receiverOrder.setTransitQuantity(transitQuantity);
			receiverOrder.setOnlyOrderQuantity(onlyOrderQuantity);
			receiverOrder.setOnlyTransitQuantity(onlyTransitQuantity);
			// 统计对象放入数据集
			orders.add(receiverOrder);
		}
		return orders;
	}

	@Override
	public List<String> findOrderNosNotTransitBill(Integer tenantId, Integer senderCustomerId,String customerCode, Date orderStartTime,
			Date orderEndTime,Date scanStartDate, Date scanEndDate) {
		return montrastContrastDao.findOrderNosNotTransitBill(tenantId, senderCustomerId,customerCode, orderStartTime, orderEndTime,
				scanStartDate,scanEndDate);
	}

	@Override
	public List<ArriveOrder> findArriveCount(Integer tenantId, String branchCode, Date receiverStartDate, Date receiverEndDate, Date arriveStartDate,
			Date arriveEndDate) throws SQLException {
		return montrastContrastDao.findArriveCount(tenantId, branchCode, receiverStartDate, receiverEndDate, arriveStartDate, arriveEndDate);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ArriveOrderDetail> findArriveDetail(Integer tenantId, Map<String, Object> simpleCriteria) throws SQLException {
		List<ArriveOrderDetail> arriveOrderDetails = null;
		if (simpleCriteria != null) {
			String branchCode = "";
			String scanType = "";
			Date receiverStartDate = null;
			Date receiverEndDate = null;
			Date arriveStartDate = null;
			Date arriveEndDate = null;
			// 1. 获得查询条件的内容
			Object branchCodeObj = simpleCriteria.get("branchCode");
			if (branchCodeObj != null) {
				branchCode = (String) branchCodeObj;
			}
			Object receiverDateObj = simpleCriteria.get("receiverDate");
			if (receiverDateObj != null) {
				List<String> receiverDate = (List<String>) receiverDateObj;
				if (receiverDate != null && receiverDate.size() > 0) {
					receiverStartDate = DateUtil.parseISODate(receiverDate.get(0));
					if (receiverDate.size() > 1) {
						receiverEndDate = DateUtil.parseISODate(receiverDate.get(1));
					}
				}
			}
			Object arriveDateObj = simpleCriteria.get("arriveDate");
			if (arriveDateObj != null) {
				List<String> arriveDate = (List<String>) arriveDateObj;
				if (arriveDate != null && arriveDate.size() > 0) {
					arriveStartDate = DateUtil.parseISODate(arriveDate.get(0));
					if (arriveDate.size() > 1) {
						arriveEndDate = DateUtil.parseISODate(arriveDate.get(1));
					}
				}
			}
			// 监控扫描类型 1.收件扫描数 2.到件扫描数 3.有收未到数 4.有到未收数
			Object scanTypeObj = simpleCriteria.get("scanType");
			if (scanTypeObj != null) {
				scanType = (String) scanTypeObj;
			}
			if (DMSConstant.ORDER_STATE_ONE == (Integer.parseInt(scanType))) {
				// 收件扫描数
				return montrastContrastDao.findArriveDetailOfReceiver(tenantId, branchCode, receiverStartDate, receiverEndDate, arriveStartDate,
						arriveEndDate);
			} else if (DMSConstant.ORDER_STATE_TWO == (Integer.parseInt(scanType))) {
				// 到件扫描数
				return montrastContrastDao.findArriveDetailOfArrive(tenantId, branchCode, receiverStartDate, receiverEndDate, arriveStartDate,
						arriveEndDate);
			} else if (DMSConstant.ORDER_STATE_THREE == (Integer.parseInt(scanType))) {
				// 有收未到数
				return montrastContrastDao.findArriveDetailOfOnlyReceiver(tenantId, branchCode, receiverStartDate, receiverEndDate, arriveStartDate,
						arriveEndDate);
			} else if (DMSConstant.ORDER_STATE_FOUR == (Integer.parseInt(scanType))) {
				// 有到未收数
				return montrastContrastDao.findArriveDetailOfOnlyArrive(tenantId, branchCode, receiverStartDate, receiverEndDate, arriveStartDate,
						arriveEndDate);
			}
		}
		return arriveOrderDetails;
	}

	@Override
	public List<DispatchOrder> findDispatchCount(Integer tenantId, String branchCode, Date arriveStartDate, Date arriveEndDate,
			Date dispatchStartDate, Date dispatchEndDate) throws SQLException {
		return montrastContrastDao.findDispatchCount(tenantId, branchCode, arriveStartDate, arriveEndDate, dispatchStartDate, dispatchEndDate);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<DispatchOrderDetail> findDispatchDetail(Integer tenantId, Map<String, Object> simpleCriteria) throws SQLException {
		List<DispatchOrderDetail> dispatchOrderDetails = null;
		if (simpleCriteria != null) {
			String branchCode = "";
			String scanType = "";
			Date arriveStartDate = null;
			Date arriveEndDate = null;
			Date dispatchStartDate = null;
			Date dispatchEndDate = null;
			// 1. 获得查询条件的内容
			Object branchCodeObj = simpleCriteria.get("branchCode");
			if (branchCodeObj != null) {
				branchCode = (String) branchCodeObj;
			}
			Object arriveDateObj = simpleCriteria.get("arriveDate");
			if (arriveDateObj != null) {
				List<String> arriveDate = (List<String>) arriveDateObj;
				if (arriveDate != null && arriveDate.size() > 0) {
					arriveStartDate = DateUtil.parseISODate(arriveDate.get(0));
					if (arriveDate.size() > 1) {
						arriveEndDate = DateUtil.parseISODate(arriveDate.get(1));
					}
				}
			}
			Object dispatchDateObj = simpleCriteria.get("dispatchDate");
			if (dispatchDateObj != null) {
				List<String> dispatchDate = (List<String>) dispatchDateObj;
				if (dispatchDate != null && dispatchDate.size() > 0) {
					dispatchStartDate = DateUtil.parseISODate(dispatchDate.get(0));
					if (dispatchDate.size() > 1) {
						dispatchEndDate = DateUtil.parseISODate(dispatchDate.get(1));
					}
				}
			}
			// 监控扫描类型 1.到件扫描数 2.派件扫描数 3.有到未派数 4.有派未到数
			Object scanTypeObj = simpleCriteria.get("scanType");
			if (scanTypeObj != null) {
				scanType = (String) scanTypeObj;
			}
			if (DMSConstant.ORDER_STATE_ONE == (Integer.parseInt(scanType))) {
				// 到件扫描数
				return montrastContrastDao.findDispatchDetailOfArrive(tenantId, branchCode, arriveStartDate, arriveEndDate, dispatchStartDate,
						dispatchEndDate);
			} else if (DMSConstant.ORDER_STATE_TWO == (Integer.parseInt(scanType))) {
				// 派件扫描数
				return montrastContrastDao.findDispatchDetailOfDispatch(tenantId, branchCode, arriveStartDate, arriveEndDate, dispatchStartDate,
						dispatchEndDate);
			} else if (DMSConstant.ORDER_STATE_THREE == (Integer.parseInt(scanType))) {
				// 有到未派数
				return montrastContrastDao.findDispatchDetailOfOnlyArrive(tenantId, branchCode, arriveStartDate, arriveEndDate, dispatchStartDate,
						dispatchEndDate);
			} else if (DMSConstant.ORDER_STATE_FOUR == (Integer.parseInt(scanType))) {
				// 有派未到数
				return montrastContrastDao.findDispatchDetailOfOnlyDispatch(tenantId, branchCode, arriveStartDate, arriveEndDate, dispatchStartDate,
						dispatchEndDate);
			}
		}
		return dispatchOrderDetails;
	}

	@Override
	public List<SenderOrder> findSenderCount(Integer tenantId, String centerBranch, Date senderStartDate, Date senderEndDate, String arriveBranch,
			Date arriveStartDate, Date arriveEndDate) throws SQLException {
		return montrastContrastDao.findSenderCount(tenantId, centerBranch, senderStartDate, senderEndDate, arriveBranch, arriveStartDate,
				arriveEndDate);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SenderOrderDetail> findSenderDetail(Integer tenantId, Map<String, Object> simpleCriteria) throws SQLException {
		List<SenderOrderDetail> senderOrderDetails = null;
		if (simpleCriteria != null) {
			String centerBranch = "";
			String arriveBranch = "";
			// 详情类型
			String scanType = "";
			Date senderStartDate = null;
			Date senderEndDate = null;
			Date arriveStartDate = null;
			Date arriveEndDate = null;
			// 1. 获得查询条件的内容
			Object centerBranchObj = simpleCriteria.get("centerBranch");
			if (centerBranchObj != null) {
				centerBranch = (String) centerBranchObj;
			}
			Object arriveBranchchObj = simpleCriteria.get("arriveBranch");
			if (arriveBranchchObj != null) {
				arriveBranch = (String) arriveBranchchObj;
			}
			Object senderDateObj = simpleCriteria.get("senderDate");
			if (senderDateObj != null) {
				List<String> senderDate = (List<String>) senderDateObj;
				if (senderDate != null && senderDate.size() > 0) {
					senderStartDate = DateUtil.parseISODate(senderDate.get(0));
					if (senderDate.size() > 1) {
						senderEndDate = DateUtil.parseISODate(senderDate.get(1));
					}
				}
			}
			Object arriveDateObj = simpleCriteria.get("arriveDate");
			if (arriveDateObj != null) {
				List<String> arriveDate = (List<String>) arriveDateObj;
				if (arriveDate != null && arriveDate.size() > 0) {
					arriveStartDate = DateUtil.parseISODate(arriveDate.get(0));
					if (arriveDate.size() > 1) {
						arriveEndDate = DateUtil.parseISODate(arriveDate.get(1));
					}
				}
			}
			// 监控扫描类型 1.中心发件扫描数 2.网点到件扫描数 3.有发未到数 4.有到未发数
			Object scanTypeObj = simpleCriteria.get("scanType");
			if (scanTypeObj != null) {
				scanType = (String) scanTypeObj;
			}
			if (DMSConstant.ORDER_STATE_ONE == (Integer.parseInt(scanType))) {
				// 中心发件扫描数
				return montrastContrastDao.findSenderDetailOfSender(tenantId, centerBranch, senderStartDate, senderEndDate, arriveBranch,
						arriveStartDate, arriveEndDate);
			} else if (DMSConstant.ORDER_STATE_TWO == (Integer.parseInt(scanType))) {
				// 网点到件扫描数
				return montrastContrastDao.findSenderDetailOfArrive(tenantId, centerBranch, senderStartDate, senderEndDate, arriveBranch,
						arriveStartDate, arriveEndDate);
			} else if (DMSConstant.ORDER_STATE_THREE == (Integer.parseInt(scanType))) {
				// 有发未到数
				return montrastContrastDao.findSenderDetailOfOnlySender(tenantId, centerBranch, senderStartDate, senderEndDate, arriveBranch,
						arriveStartDate, arriveEndDate);
			} else if (DMSConstant.ORDER_STATE_FOUR == (Integer.parseInt(scanType))) {
				// 有到未发数
				return montrastContrastDao.findSenderDetailOfOnlyArrive(tenantId, centerBranch, senderStartDate, senderEndDate, arriveBranch,
						arriveStartDate, arriveEndDate);
			}
		}
		return senderOrderDetails;
	}

	@Override
	public List<SignOrder> findSignAndTransitCount(Integer tenantId, String siteCode, Date scanStartDate, Date scanEndDate) {
		return montrastContrastDao.findSignAndTransitCount(tenantId, siteCode, scanStartDate, scanEndDate);
	}

	@Override
	public List<SignOrderDetail> findSignAndTransitDetail(Integer tenantId, String siteCode, String signStatus, Date scanStartDate, Date scanEndDate) {
		return montrastContrastDao.findSignAndTransitDetail(tenantId, siteCode, signStatus, scanStartDate, scanEndDate);
	}

	@Override
	public List<SignOrder> findSignAndAccountCount(Integer tenantId, String nextSiteCode, Date createStartTime, Date createEndTime) {
		return montrastContrastDao.findSignAndAccountCount(tenantId, nextSiteCode, createStartTime, createEndTime);
	}
}
