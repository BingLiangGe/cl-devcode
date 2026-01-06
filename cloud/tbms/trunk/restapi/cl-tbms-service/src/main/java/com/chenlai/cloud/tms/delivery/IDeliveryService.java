/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery;

import java.util.List;

import com.chenlai.cloud.tms.delivery.detail.DeliveryDetail;
import com.chenlai.cloud.tms.delivery.fee.DeliveryFee;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 送货登记接口
 *
 * @author jerry.chen
 */
public interface IDeliveryService {

	/**
	 * 保存送货登记信息,产生送货编号
	 *
	 * @param delivery - 送货登记信息
	 * @param deliveryFees - 送货费用明细
	 * @param stocks - 送货登记明细(从库存中获取)
	 */
	public void save(Delivery delivery);

	/**
	 * 编辑修改送货信息
	 *
	 * @param delivery - 送货登记信息
	 */
	public void updateDelivery(Delivery delivery, List<String> deleteWayBillNos, Integer tenantId, String userCode, Integer userId);

	/**
	 * 新增送货登记信息
	 *
	 * @param delivery - 送货信息实体
	 */
	public void addDelivery(Delivery delivery);

	/**
	 * 新增送货明细信息
	 *
	 * @param deliveryDetail - 送货明细实体
	 */
	public void addDeliveryDetail(DeliveryDetail deliveryDetail);

	/**
	 * 新增送货费用明细
	 *
	 * @param deliveryFee - 送货费用明细实体
	 */
	public void addDeliveryFee(DeliveryFee deliveryFee);

	/**
	 * 依据主键判断送货信息是否存在
	 *
	 * @param tenantId - 租户ID
	 * @param deliveryNo - 送货编号
	 *
	 * @return true or false
	 */
	public boolean deliveryExist(Integer tenantId, String deliveryNo);

	/**
	 * 查找送货登记信息
	 *
	 * @param delivery - 送货信息实体
	 * @return List<Delivery>
	 */
	public List<Delivery> findDelivery(Delivery delivery);

	/**
	 * 查找送货明细
	 *
	 * @param deliveryDetail - 送货明细实体
	 * @return List<DeliveryDetail>
	 */
	public List<Stock> findDeliveryDetail(DeliveryDetail deliveryDetail);

	/**
	 * 查找送货费用明细
	 *
	 * @param deliveryFee - 费用明细实体
	 * @return List<DeliveryFee>
	 */
	public List<DeliveryFee> findDeliveryFee(DeliveryFee deliveryFee);

	/**
	 * 依据送货单号删除费用明细
	 *
	 * @param tenantId - 租户ID
	 * @param deliveryNo - 送货编号
	 */
	public void deleteDeliveryFeeByDeliveryNo(Integer tenantId, String deliveryNo);

	/**
	 * 依据组合主键删除送货明细
	 *
	 * @param deliveryDetail - 送货明细实体
	 */
	public void deleteDeliveryDetail(DeliveryDetail deliveryDetail);

	/**
	 * 查找送货明细货物信息
	 *
	 * @param deliveryDetail - 送货明细实体
	 * @return List<DeliveryDetail>
	 */
	public List<DeliveryDetail> findDeliveryGoods(DeliveryDetail deliveryDetail);

	/**
	 * 查找送货车辆费用总和
	 *
	 * @param tenantId - 租户ID
	 * @param deliveryNo - 送货编号
	 *
	 * @return Double
	 */
	public Double findDeliveryFeeByDeliveryNo(Integer tenantId, String deliveryNo);

	/**
	 * 问题件还原库存操作
	 *
	 * @param stocks
	 */
	public void restoreStock(String deliveryNo, String wayBillNo, Integer tenantId, String branchCode);
}
