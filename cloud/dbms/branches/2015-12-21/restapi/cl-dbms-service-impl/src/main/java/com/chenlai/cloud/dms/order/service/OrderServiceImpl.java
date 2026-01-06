/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;
import com.chenlai.cloud.dms.analyzer.service.IAnalyzerService;
import com.chenlai.cloud.dms.collectionfee.GoodsPaymentCollect;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.collectionfee.dao.IGoodsPayMentCollectDao;
import com.chenlai.cloud.dms.order.dao.IOrderDao;
import com.chenlai.cloud.dms.order.dao.IOrderFeeDao;
import com.chenlai.cloud.dms.order.entity.CustomerPaymentStatistics;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderCondition;
import com.chenlai.cloud.dms.order.entity.OrderStatistics;
import com.chenlai.cloud.dms.order.entity.SignRateStatistics;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.dms.waybill.service.IWaybillService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 订单实现类
 * 
 * @author lance.lin
 */
@Service("orderService")
public class OrderServiceImpl implements IOrderService {

	@Autowired
	private IOrderDao orderDao;

	@Autowired
	private IOrderFeeDao orderFeeDao;

	@Autowired
	private IGoodsPayMentCollectDao goodsPayMentCollectDao;

	@Autowired
	private IAnalyzerService analyzerService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IWaybillService wayBillService;

	@Override
	public List<String> findOrderNos(Integer tenantId, List<String> orderNos, String unsigned) {
		return orderDao.findOrderNos(tenantId, orderNos, unsigned);
	}

	@Override
	public List<String> findBackBillNos(Integer tenantId, List<String> backBillNos) {
		return orderDao.findBackBillNos(tenantId, backBillNos);
	}

	@Override
	public List<Order> findUnsortOrder(Integer tenantId) {
		return orderDao.findUnsortOrder(tenantId, Order.SortStatus.UNSORT.getValue());
	}

	@Override
	public void updateSortStatus(Order order) {
		orderDao.updateSortStatus(order);
	}

	@Override
	public boolean orderSave(List<? extends IDynamicEntity> list) {

		for (IDynamicEntity entity : list) {
			if (entity.inserted()) {
				Integer tenantId = (Integer) entity.get("tenantId");
				String branchCode = (String) entity.get("branchCode");
				String creatorCode = (String) entity.get("creatorCode");
				String belongCenter = (String) entity.get("belongCenter");
				Double totalFee = Double.valueOf((String) entity.get("belongCenter")).doubleValue();

				orderDao.orderSave(entity);
				// 当货款为不为0时
				if (entity.get("paymentGoods") != null) {
					goodsPayMentCollectDao.insertPayMentCollect(entity);
				}
				// 将订单对象转换成运单对象，并存进运单表中
				List<Waybill> waybillEntityList = transformOrderEntityToWayBillEntity(tenantId, branchCode, creatorCode, belongCenter, list);
				// 如何其他费用不小于0就添加费用明细
				if (totalFee > 0) {
					wayBillService.saveWaybills(tenantId, waybillEntityList);
				}
			}
			if (entity.updated()) {
				orderDao.orderUpdate(entity);
				// 当货款为不为0时
				if (entity.get("paymentGoods") != null) {
					goodsPayMentCollectDao.updatePayMentCollect(entity);
				}

			}

		}
		return true;
	}

	@Override
	public boolean saveOrderFee(List<Map<String, Object>> mapList) {

		Map<String, Object> paramMap = new HashMap<String, Object>();

		for (Map<String, Object> map : mapList) {

			paramMap.put("orderNo", map.get("orderNo"));
			paramMap.put("tenantId", map.get("tenantId"));
		}
		List<IDynamicEntity> orderFee = orderFeeDao.findOrderFeeByNo(paramMap);
		if (orderFee.size() > 0) {
			orderFeeDao.deleteorderFee(paramMap);
			for (Map<String, Object> map : mapList) {
				orderFeeDao.saveOrderFee(map);
			}
		} else {
			for (Map<String, Object> map : mapList) {
				orderFeeDao.saveOrderFee(map);
			}
		}
		return true;
	}

	@Override
	public List<IDynamicEntity> findOrder(Map<String, Object> param) {
		List<String> branchCodeList = new ArrayList<String>();
		if ((String) param.get("dispatchBranch") == null) {

			// branchCodeList.add((String) param.get("dispatchBranch"));
			String branchCode = (String) param.get("branchCode");
			Integer tenantId = (Integer) param.get("tenantId");

			List<Branch> Tbranch = branchService.findBranchAndSubBranch(branchCode, tenantId);
			for (Branch branch : Tbranch) {
				branchCodeList.add(branch.getBranchCode());
			}
			param.put("branchCodes", branchCodeList);
			param.put("createbranchBode", branchCode);
		}

		return orderDao.findOrders(param);
	}

	@Override
	public List<Order> findOrderList(OrderCondition condition) {
		// 查询本网点与下属网点
		List<String> branchCodes = new ArrayList<String>();
		List<Branch> Tbranch = branchService.findBranchAndSubBranch(condition.getBranchCode(), condition.getTenantId());
		for (Branch branch : Tbranch) {
			branchCodes.add(branch.getBranchCode());
		}
		condition.setBranchCodes(branchCodes);
		return orderDao.findOrderList(condition);
	}

	@Override
	public void resortBranch(List<Order> orderList, Integer sortOperator) {
		for (Order order : orderList) {
			// 清空原分拣网点编号
			order.setSortingBranch(null);
			// 系统分拣
			systemSortOrder(order);
		}
	}

	@Override
	public void systemSortOrder(Order order) {
		String receiverAddress = StringUtils.defaultIfEmpty(order.getReceiverStreet(), "") + order.getReceiverAddress();
		// 分解地址关键字，匹配出网点
		AddKeyword Keyword = analyzerService.find(order.getTenantId(), order.getReceiverProvince(), order.getReceiverCity(),
				order.getReceiverDistrict(), receiverAddress);
		// 设置需要订单更新参数
		order.setSortType(Order.SortType.SYSTEM.getValue());// 系统分拣
		order.setSortedTime(DateUtil.getNow());
		if (Keyword != null) {
			// 分拣成功
			order.setSortStatus(Order.SortStatus.SORTSUCCESS.getValue());
			order.setSortingBranch(Keyword.getBranchCode());
			// 如果下单状态则修改状态为已分拣
			if (isDownBill(order)) {
				order.setState(Order.OrderState.SORTED.getValue()); // 状态修改为已分拣
			}
		} else {
			// 分拣失败
			order.setSortStatus(Order.SortStatus.SORTFAIL.getValue());
		}
		orderDao.updateSortStatus(order);
	}

	@Override
	public OrderStatistics findSortStatistics(OrderCondition condition) {
		return orderDao.findSortStatistics(condition);
	}

	@Override
	public void updateSortBranch(List<Order> orderList, Integer sortOperator) {
		for (Order order : orderList) {
			order.setSortOperator(sortOperator);
			order.setSortedTime(DateUtil.getNow());
			order.setSortStatus(Order.SortStatus.SORTSUCCESS.getValue());
			order.setSortType(Order.SortType.MANUAL.getValue());
			// 如果下单状态则修改状态为已分拣
			if (isDownBill(order)) {
				order.setState(Order.OrderState.SORTED.getValue()); // 状态修改为已分拣
			}
			updateSortStatus(order);
		}
	}

	/**
	 * 
	 * 是否下单状态
	 *
	 * @param order
	 * @return
	 */
	private boolean isDownBill(Order order) {
		Integer state = order.getState();
		if (state == null) {
			return true;
		}
		if (state != null && state.equals(Order.OrderState.DOWN_BILL.getValue())) {
			return true;
		}
		return false;
	}

	@Override
	public List<Order> findOrder(Order order) {
		return orderDao.findOrder(order);
	}

	@Override
	public void updateByOrderNo(Integer tenantId, String orderNo, Integer state) {
		orderDao.updateByOrderNo(tenantId, orderNo, state);
	}

	@Override
	public void saveOrders(List<Order> orders) {
		orderDao.saveOrders(orders);
	}

	@Override
	public boolean findOrderCount(Integer tenantId, String orderNo) {
		int count = orderDao.findOrderCount(tenantId, orderNo);
		return count == 0 ? false : true;
	}

	@Override
	public List<IDynamicEntity> findOrderDetailById(Map<String, Object> param) {

		return orderDao.findOrderDetailById(param);
	}

	@Override
	public List<Order> findOrderDetailInfo(Integer tenantId, List<String> orderNos, Integer receiverCustomerId, Date orderStartTime,
			Date orderEndTime, Integer senderCustomerId, Integer state, List<Integer> states, String createBranchCode, Integer payMethod,
			String signState, String dispatchBranch, Boolean notPaymentGoods) {
		return orderDao.findOrderDetailInfo(tenantId, orderNos, receiverCustomerId, orderStartTime, orderEndTime, senderCustomerId, state, states,
				createBranchCode, payMethod, signState, dispatchBranch, notPaymentGoods);
	}

	@Override
	public void updateOrderSettlementList(List<Order> orders) {
		for (Order order : orders) {
			orderDao.updateOrderInfo(order);
		}
	}

	@Override
	public void updatePaymentGoodsList(List<Order> orders) {
		// 货款登记表
		GoodsPaymentCollect model = null;
		String orderNo = null;
		Integer tenantId = null;
		Integer cancelPayment = null;

		for (Order order : orders) {
			cancelPayment = order.getCancelPayment();
			orderNo = order.getOrderNo();
			tenantId = order.getTenantId();
			// 判断 是否取消货款 或者 价格是否进行了修改
			boolean isCancel = NumberUtils.INTEGER_ONE.equals(cancelPayment);
			if (isCancel || isUpdateGoodsPayment(order)) {
				// 去货款登记表查询
				model = goodsPayMentCollectService.queryByOrderNo(orderNo, tenantId);
				if (model == null) {
					continue;
				}
				// 判断订单状态是否为未登记，未登记以外的状态是不允许修改的
				if (model.getCollectState() != null && !GoodsPaymentCollect.CollectState.NOT_REGIST.getValue().equals(model.getCollectState())) {
					throw new CLException("d3001", new String[] { orderNo });
				}

				model = new GoodsPaymentCollect();
				model.setTenantId(tenantId);
				model.setOrderNo(orderNo);
				// 判断如果是取消货款的订单，将货款登记的金额设置null
				if (isCancel) {
					order.setPaymentGoods(null);
					goodsPayMentCollectService.deleteCollectAmount(model);
				} else {
					model.setCollectAmount(order.getPaymentGoods());
					goodsPayMentCollectService.updateCollectAmount(model);
				}
			}
		}

		for (Order order : orders) {
			orderDao.updateOrderInfo(order);
		}
	}

	@Override
	public List<Order> findSortList(OrderCondition condition) {
		return orderDao.findSortList(condition);
	}

	@Override
	public List<CustomerPaymentStatistics> findCustomerPaymentStatistics(CustomerPaymentStatistics customerPaymentStatistics) {
		return orderDao.findCustomerPaymentStatistics(customerPaymentStatistics);
	}

	@Override
	public Order findOrderByOrderNo(Integer tenantId, String orderNo) {
		List<Order> orderlist = orderDao.findOrderByOrderNo(tenantId, orderNo);
		Order resultObject = new Order();
		if (orderlist != null && orderlist.size() > 0) {
			resultObject = orderlist.get(0);
		}
		return resultObject;
	}

	@Override
	public List<SignRateStatistics> findSignRateStatistics(SignRateStatistics signRateStatistics) {
		return orderDao.findSignRateStatistics(signRateStatistics);
	}

	/**
	 * 更新派件网点和目的编码
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @param branchCode 派件网点
	 * @param desCode 目的地编码
	 */
	@Override
	public void updateByBranch(Integer tenantId, String orderNo, String branchCode, String desCode) {
		orderDao.updataByBranch(tenantId, orderNo, branchCode, desCode);
	}

	/**
	 * 
	 * 是否修改了货款字段
	 *
	 * @param order
	 * @return
	 */
	private static boolean isUpdateGoodsPayment(Order order) {
		Double paymentGoods = order.getPaymentGoods();
		Double oldPaymentGoods = order.getOldPaymentGoods();
		if (paymentGoods != null) {
			if (oldPaymentGoods == null) {
				return true;
			} else if (paymentGoods.equals(oldPaymentGoods)) { // 判断价格是否变化
				return false;
			}
		}
		return true;
	}

	@Override
	public void batchUpdateState(Integer tenantId, Integer state, List<SignBill> signBillList) {
		orderDao.batchUpdateState(tenantId, state, signBillList);
	}

	@Override
	public List<IDynamicEntity> queryFee(Integer tenantId, String settlementCenter, String feeCode) {

		return orderDao.queryFee(tenantId, settlementCenter, feeCode);
	}

	@Override
	public void updateTroubleCountReduce(Integer tenantId, String orderNo) throws Exception {
		orderDao.updateTroubleCountReduce(tenantId, orderNo);
	}

	@Override
	public void updateTroubleCountAdd(Integer tenantId, String orderNo) throws Exception {
		orderDao.updateTroubleCountAdd(tenantId, orderNo);
	}

	@Override
	public void updateTroubleCountZero(Integer tenantId, String orderNo, Integer troubleCount) {
		orderDao.updateTroubleCountZero(tenantId, orderNo, troubleCount);
	}

	@Override
	public List<IDynamicEntity> findOrderNo(Map<String, Object> param) {

		return orderDao.findOrderNo(param);
	}

	@Override
	public List<IDynamicEntity> findOrderBackBillNo(Map<String, Object> param) {

		return orderDao.findOrderBackBillNo(param);
	}

	@Override
	public boolean updateOrder(IDynamicEntity map) {

		orderDao.updateOrderstauts(map);
		return true;
	}

	@Override
	public void updateOrder(Order order) {
		if (order != null) {
			orderDao.updateOrder(order);
		}
	}

	@Override
	public boolean deleteGoodsPayMentCollect(Integer tenantId, String orderNo) {
		orderDao.deleteGoodsPayMentCollect(tenantId, orderNo);
		return true;
	}

	@Override
	public void updateDispatchBranch(Integer tenantId, String branchCode, List<String> orderNos) {
		orderDao.updateDispatchBranch(tenantId, branchCode, orderNos);
	}

	@Override
	public List<Waybill> transformOrderEntityToWayBillEntity(Integer tenantId, String creatorcode, String branchCode, String center,
			List<? extends IDynamicEntity> list) {
		List<Waybill> waybillEntityList = new ArrayList<Waybill>();
		for (IDynamicEntity entity : list) {
			Waybill wayBill = new Waybill();
			wayBill.setWaybillNo(entity.get("orderNo").toString());
			wayBill.setTenantId(tenantId);
			wayBill.setOrderNo(entity.get("orderNo").toString());
			wayBill.setSenderBranch(entity.get("senderBranch").toString());
			wayBill.setSenderCustomerId(Integer.valueOf(entity.get("senderCustomerId").toString()));
			wayBill.setSenderCustomer(entity.get("senderCustomer").toString());
			if (entity.get("senderTel") != null) {
				wayBill.setSenderTel(entity.get("senderTel").toString());
			}
			wayBill.setPickupMethodId(Integer.valueOf(entity.get("pickupMethodId").toString()));// 取货方式
			wayBill.setPickupState(0);// 设置运单接货状态为初始状态 0-未接货
			if (entity.get("dispatchBranch") != null) {
				wayBill.setReceiverBranch(entity.get("dispatchBranch").toString());
			}// 订单派件网点转为运单目的网点
			if (entity.get("receiverDestination") != null) {
				wayBill.setReceiverDestination(entity.get("receiverDestination").toString());
			}
			if (entity.get("receiverCustomerId") != null) {
				wayBill.setReceiverCustomerId(Integer.valueOf(entity.get("receiverCustomerId").toString()));
			}
			if (entity.get("receiverCustomer") != null) {
				wayBill.setReceiverCustomer(entity.get("receiverCustomer").toString());
			}
			if (entity.get("receiverTel") != null) {
				wayBill.setReceiverTel(entity.get("receiverTel").toString());
			}
			if (entity.get("receiverProvince") != null) {
				wayBill.setReceiverProvince(entity.get("receiverProvince").toString());
			}
			if (entity.get("receiverCity") != null) {
				wayBill.setReceiverCity(entity.get("receiverCity").toString());
			}
			if (entity.get("receiverAddress") != null) {
				wayBill.setReceiverAddress(entity.get("receiverAddress").toString());
			}
			wayBill.setTransportTypeId(Integer.valueOf(entity.get("transportTypeId").toString()));
			wayBill.setBranchCode(branchCode);
			wayBill.setCreatorCode(creatorcode);
			wayBill.setCreateTime(new DateUtil().strToDate(entity.get("createTime").toString().replace("T", " "), DateUtil.ISO_DATE_FORMAT));
			wayBill.setShippingMethodId(Integer.valueOf(entity.get("shippingMethodId").toString())); // 送货方式
			if (entity.get("backBillNo") != null) {
				wayBill.setBackBillNo(entity.get("backBillNo").toString());
			}
			if (entity.get("backBillRemark") != null) {
				wayBill.setBackBillRemark(entity.get("backBillRemark").toString());
			}
			wayBill.setTotalQuantity(Integer.valueOf(entity.get("totalQuantity").toString()));
			wayBill.setTotalWeight(Double.valueOf(entity.get("totalWeight").toString()));
			if (entity.get("totalGoodsValue") != null) {
				wayBill.setTotalGoodsValue(Double.valueOf(entity.get("totalGoodsValue").toString()));
			}
			if (entity.get("totalFreight") != null) {
				wayBill.setTotalFreight(Double.valueOf(entity.get("totalFreight").toString()));
			}
			if (entity.get("otherFee") != null) {
				wayBill.setOtherFee(Double.valueOf(entity.get("otherFee").toString()));
			}
			if (entity.get("goodsName") != null) {
				wayBill.setGoodsName(entity.get("goodsName").toString());
			}
			wayBill.setSettlementCenter(center);
			wayBill.setState(10); // 运单状态#10-已入库
			wayBill.setAuditState(0);// 设置审核状态#初始值：0-未审核；
			waybillEntityList.add(wayBill);
		}

		return waybillEntityList;
	}

}
