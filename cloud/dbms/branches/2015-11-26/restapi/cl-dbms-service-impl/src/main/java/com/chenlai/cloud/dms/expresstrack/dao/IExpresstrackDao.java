package com.chenlai.cloud.dms.expresstrack.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.expresstrack.entity.ExpressModel;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.order.entity.Order;


/**
 * 快件跟踪 数据操作接口
 * @author arvin.yang
 *
 */
public interface IExpresstrackDao extends  IDbmsMarker{
	
	public List<ExpressModel> findByOrderNo(@Param("tenantId")String tenantId, @Param("orderNo")String orderNo);
	
	public List<Order> findByOrderNos(@Param("tenantId") Integer tenantId,@Param("orderNos") List<String> orderNos);
	
	public List<OrderState> findStateByOrderNos(@Param("tenantId") Integer tenantId,@Param("orderNos") List<String> orderNos);
	
	public List<OrderState> findStateDetail(@Param("tenantId") Integer tenantId,@Param("orderNo") String orderNo);
}
