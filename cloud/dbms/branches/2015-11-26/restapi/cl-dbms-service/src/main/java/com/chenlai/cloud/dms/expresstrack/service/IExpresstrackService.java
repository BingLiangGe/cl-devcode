package com.chenlai.cloud.dms.expresstrack.service;

import java.util.List;

import com.chenlai.cloud.dms.expresstrack.entity.ExpressModel;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.order.entity.Order;

/**
 * 快件跟踪业务接口
 * 
 * @author arvin.yang
 *
 */
public interface IExpresstrackService {

	/**
	 * 查询订单的跟踪信息
	 * 
	 * @param tenantId
	 * @param orderNo
	 * @return
	 */
	public List<ExpressModel> findByOrderNo(String tenantId, String orderNo) throws Exception;

	/**
	 * 根据多个订单编号查询订单信息
	 * @param tenantId
	 * @param orderNos
	 * @return
	 */
	public List<Order> findByOrderNos(Integer tenantId,List<String> orderNos);
	
	/**
	 * 根据多个订单编号查询订单状态
	 * @param tenantId
	 * @param orderNos
	 * @return
	 */
	public List<OrderState> findStateByOrderNos(Integer tenantId,List<String> orderNos);

	/**
	 * 通过订单编号查询订单状态详情
	 * @param tenantId
	 * @param orderNo
	 * @return
	 */
	public List<OrderState> findStateDetail(Integer tenantId, String orderNo);
}
