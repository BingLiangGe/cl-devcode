/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.order.dao.IOrderStatisticDao;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderFeeExtended;
import com.chenlai.cloud.dms.report.entity.Fee;
import com.chenlai.cloud.dms.report.service.ICustomerCostSumService;

/**
 * 订单实现类
 * 
 * @author lance.lin
 */
@Service("orderStatisticService")
public class OrderStatisticServiceImpl implements IOrderStatisticService {

	@Autowired
	private IOrderStatisticDao orderStatisticDao;

	@Autowired
	private IOrderFeeService orderFeeService;

	@Autowired
	private ICustomerCostSumService customerCostSumService;

	@Override
	public List<HashMap<String, Object>> findOrderDetail(Integer tenantId, List<String> orderNos, Date startOrderTime, Date endOrderTime,
			Integer senderCustomerId, List<String> branchCodes) {
		// 1. 查询订单明细数据
		List<HashMap<String, Object>> orderDetaiList = orderStatisticDao.findOrderDetail(tenantId, orderNos, startOrderTime, endOrderTime,
				senderCustomerId, branchCodes);
		if (!orderDetaiList.isEmpty()) {
			// 2. 查询其他费用类型数据
			List<Fee> fees = customerCostSumService.findFee(tenantId);
			// 3. 查询订单其他费用
			List<OrderFeeExtended> orderOtherFees = orderFeeService.findOrderFee(tenantId, senderCustomerId, startOrderTime, endOrderTime);

			// a1. 遍历订单数据
			for (int i = 0, count = orderDetaiList.size(); i < count; i++) {
				HashMap<String, Object> orderDetailItem = orderDetaiList.get(i);
				String orderNo = (String) orderDetailItem.get("orderNo");

				// a2. 如果订单编号为空，就跳出本次循环，执行下次循环
				if (StringUtils.isEmpty(orderNo)) {
					continue;
				}

				// 总金额
				double totalFee = 0;
				// 保价费
				Object totalGoodsValueObj = orderDetailItem.get("totalGoodsValue");
				if (totalGoodsValueObj != null) {
					totalFee += NumberUtils.toDouble(totalGoodsValueObj.toString());
				}
				// 运费
				Object totalFreightObj = orderDetailItem.get("totalFreight");
				if (totalFreightObj != null) {
					totalFee += NumberUtils.toDouble(totalFreightObj.toString());
				}

				// a3. 遍历费用类型
				for (int k = 0, kcount = fees.size(); k < kcount; k++) {
					Fee fee = fees.get(k);
					Integer feeId = fee.getFeeId();
					// 该项费用总额
					double amount = 0;
					// a4. 遍历其他费用列表
					for (int j = 0, jcount = orderOtherFees.size(); j < jcount; j++) {
						OrderFeeExtended orderOtherFee = orderOtherFees.get(j);
						String orderNoOther = orderOtherFee.getOrderNo();
						Integer feeIdOther = orderOtherFee.getFeeId();
						double amountOther = orderOtherFee.getAmount();
						if (orderNo.equals(orderNoOther) && feeId.equals(feeIdOther)) {
							amount += amountOther;
							totalFee += amountOther;
						}
					}
					// a5. 添加该项费用
					orderDetailItem.put(feeId.toString(), amount);
				}
				// 添加全部费用
				orderDetailItem.put("total", totalFee);
			}
		}
		return orderDetaiList;
	}

	// 网点订单统计明细实现类
	@Override
	public List<Order> findBranchOrderDetailInfo(Integer tenantId, Date orderStartTime, Date orderEndTime, String receiverBranch, Integer payMethod) {
		return orderStatisticDao.findBranchOrderDetailInfo(tenantId, orderStartTime, orderEndTime, receiverBranch, payMethod);
	}

	@Override
	public List<Map<String, Object>> findOrderDetailByDispatchBranch(Integer tenantId, Date orderStartTime, Date orderEndTime,
			List<String> dispatchBranchs, Integer payMethod) {
		return orderStatisticDao.findOrderDetailByDispatchBranch(tenantId, orderStartTime, orderEndTime, dispatchBranchs, payMethod);
	}

}
