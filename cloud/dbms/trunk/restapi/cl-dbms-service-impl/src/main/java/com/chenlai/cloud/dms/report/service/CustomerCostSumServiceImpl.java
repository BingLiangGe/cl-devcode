/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report.service;

import java.text.DecimalFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.report.dao.ICustomerCostSumDao;
import com.chenlai.cloud.dms.report.entity.CustomerOtherFee;
import com.chenlai.cloud.dms.report.entity.Fee;

/**
 * 客户费用统计实现层
 * 
 * @author infi.wang
 */
@Service("customerCostSumService")
public class CustomerCostSumServiceImpl implements ICustomerCostSumService {

	@Autowired
	private ICustomerCostSumDao customerCostSumDao;

	@Override
	public List<HashMap<String, Object>> findCustomerFeeSum(Integer tenantId, Integer senderCustomerId, Date startTime, Date endTime,
			List<String> branchCodes) {
		// 1. 查询客户费用统计数据，不包含其他费用
		List<HashMap<String, Object>> customerFeeSumMaps = customerCostSumDao.findCustomerFeeSum(tenantId, senderCustomerId, startTime, endTime,
				branchCodes);

		DecimalFormat df = new DecimalFormat("#.00");
		if (customerFeeSumMaps != null && customerFeeSumMaps.size() > 0) {
			// 2. 查询客户其他费用
			List<CustomerOtherFee> customerOtherFees = customerCostSumDao.findCustomerOtherFee(tenantId, senderCustomerId, startTime, endTime,
					branchCodes);
			// 3. 查询费用类型
			List<Fee> fees = customerCostSumDao.findFee(tenantId);

			// 寄件客户id
			Integer sdCustomerId = null;
			// a1. 遍历费用统计数据集
			for (int i = 0, count = customerFeeSumMaps.size(); i < count; i++) {
				HashMap<String, Object> customeFeesSumItem = customerFeeSumMaps.get(i);

				Object sdCustomerIdObj = customeFeesSumItem.get("senderCustomerId");
				// 如果寄件客户为空，就跳出本次循环，继续下次循环
				if (sdCustomerIdObj == null) {
					continue;
				} else {
					sdCustomerId = NumberUtils.toInt(sdCustomerIdObj.toString());
				}
				// 全部费用
				double totalFee = 0;
				// 保价费
				Object totalGoodsValueObj = customeFeesSumItem.get("totalGoodsValue");
				if (totalGoodsValueObj != null) {
					totalFee += NumberUtils.toDouble(totalGoodsValueObj.toString());
				}
				// 运费
				Object totalFreightObj = customeFeesSumItem.get("totalFreight");
				if (totalFreightObj != null) {
					totalFee += NumberUtils.toDouble(totalFreightObj.toString());
				}
				// a2. 遍历费用类型
				for (int j = 0, jcount = fees.size(); j < jcount; j++) {
					// 费用类型id
					Integer feeId = fees.get(j).getFeeId();
					// 该项费用总额
					double amount = 0;
					// a3. 遍历客户其他费用，统计其他费用，添加到客户费用统计数据集
					for (int k = 0, kcount = customerOtherFees.size(); k < kcount; k++) {
						CustomerOtherFee customerOtherFee = customerOtherFees.get(k);
						Integer otherFeeCustomerId = customerOtherFee.getSenderCustomerId();
						Integer otherFeeId = customerOtherFee.getFeeId();
						double otherAmount = customerOtherFee.getAmount();
						if (sdCustomerId.equals(otherFeeCustomerId) && feeId.equals(otherFeeId)) {
							amount += otherAmount;
						}
					}
					// a4. 添加其他费用
					customeFeesSumItem.put(feeId.toString(), amount);
					totalFee += amount;
				}
				// 添加全部费用
				customeFeesSumItem.put("total", NumberUtils.toDouble(df.format(totalFee)));
			}
		}
		return customerFeeSumMaps;
	}

	@Override
	public List<Fee> findFee(Integer tenantId) {
		return customerCostSumDao.findFee(tenantId);
	}

	@Override
	public List<HashMap<String, Object>> findCustomerFeeSumByDate(Integer tenantId, Integer senderCustomerId, Date startTime, Date endTime,
			List<String> branchCodes) {
		// 1. 查询客户费用统计数据，不包含其他费用
		List<HashMap<String, Object>> customerFeeSumMaps = customerCostSumDao.findCustomerFeeSumByDate(tenantId, senderCustomerId, startTime,
				endTime, branchCodes);

		if (customerFeeSumMaps != null && customerFeeSumMaps.size() > 0) {
			// 2. 查询客户其他费用
			List<CustomerOtherFee> customerOtherFees = customerCostSumDao.findCustomerOtherFeeByDate(tenantId, senderCustomerId, startTime, endTime,
					branchCodes);
			// 3. 查询费用类型
			List<Fee> fees = customerCostSumDao.findFee(tenantId);

			DecimalFormat df = new DecimalFormat("#.00");
			// 订单时间
			String orderTime;
			// a1. 遍历费用统计数据集
			for (int i = 0, count = customerFeeSumMaps.size(); i < count; i++) {
				HashMap<String, Object> customeFeesSumItem = customerFeeSumMaps.get(i);

				orderTime = (String) customeFeesSumItem.get("orderTime");
				// 如果订单时间为空，就跳出本次循环，继续下次循环
				if (StringUtils.isEmpty(orderTime)) {
					continue;
				}
				// 全部费用
				double totalFee = 0;

				// 保价费
				Object totalGoodsValueObj = customeFeesSumItem.get("totalGoodsValue");
				if (totalGoodsValueObj != null) {
					totalFee += NumberUtils.toDouble(df.format(totalGoodsValueObj));
				}
				// 运费
				Object totalFreightObj = customeFeesSumItem.get("totalFreight");
				if (totalFreightObj != null) {
					totalFee += NumberUtils.toDouble(df.format(totalFreightObj));
				}
				// a2. 遍历费用类型
				for (int j = 0, jcount = fees.size(); j < jcount; j++) {
					// 费用类型id
					Integer feeId = fees.get(j).getFeeId();
					// 该项费用总额
					double amount = 0;
					// a3. 遍历客户其他费用，统计其他费用，添加到客户费用统计数据集
					for (int k = 0, kcount = customerOtherFees.size(); k < kcount; k++) {
						CustomerOtherFee customerOtherFee = customerOtherFees.get(k);
						String otherFeeOrderTime = customerOtherFee.getOrderTime();
						Integer otherFeeId = customerOtherFee.getFeeId();
						double otherAmount = customerOtherFee.getAmount();
						if (orderTime.equals(otherFeeOrderTime) && feeId.equals(otherFeeId)) {
							amount += otherAmount;
						}
					}
					// a4. 添加其他费用
					customeFeesSumItem.put(feeId.toString(), amount);
					totalFee += amount;
				}
				// 添加全部费用
				customeFeesSumItem.put("total", NumberUtils.toDouble(df.format(totalFee)));
			}
		}
		return customerFeeSumMaps;
	}
}
