package com.chenlai.cloud.dms.expresstrack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.expresstrack.service.IExpresstrackService;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 快件跟踪 控制器
 * 
 * @author arvin.yang
 *
 */
@RestController
@RequestMapping(value = "/expresstrack")
public class ExpresstrackController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IExpresstrackService expresstrackService;

	/**
	 * 跟踪信息查询 (根据订单编号查询订单信息)
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/findbyordernos", method = RequestMethod.POST)
	public StaticExchangeEntity goodStrackQuery(@RequestBody StaticExchangeEntity condition) {
		// 获得用户信息
		UserSession session = UserSessionContext.getSessionContext();
		Integer tenantId = session.getTenantId();
		// 获得查询条件
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		// 订单号集合
		List<String> orderNos = null;
		if (simpleCriteria != null) {
			Object orderObj = simpleCriteria.get("orderNo");
			if (orderObj != null) {
				String orderNoStr = (String) orderObj;
				if (StringUtils.isNotBlank(orderNoStr)) {
					orderNos = new ArrayList<String>();
					String orderArr[] = orderNoStr.split("\n");
					for (String order : orderArr) {
						if (!"".equals(order)) {
							orderNos.add(order);
						}
					}
				}
			}
		}
		List<Order> orders = expresstrackService.findByOrderNos(tenantId, orderNos);
		condition.setMain(orders);
		return condition;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/findstatebyordernos", method = RequestMethod.POST)
	public StaticExchangeEntity findStateByOrderNos(@RequestBody StaticExchangeEntity condition) {
		// 获得用户信息
		UserSession session = UserSessionContext.getSessionContext();
		Integer tenantId = session.getTenantId();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		// 订单号集合
		List<String> orderNos = null;
		if (simpleCriteria != null) {
			// 有订单号
			Object orderObj = simpleCriteria.get("orderNo");
			if (orderObj != null) {
				String orderNoStr = (String) orderObj;
				if (StringUtils.isNotBlank(orderNoStr)) {
					orderNos = new ArrayList<String>();
					String orderArr[] = orderNoStr.split("\n");
					for (String order : orderArr) {
						if (!"".equals(order)) {
							orderNos.add(order);
						}
					}
				}
			}
		}
		List<OrderState> orderStetes = null;
		try {
			orderStetes = expresstrackService.findStateByOrderNos(tenantId, orderNos);
			condition.setMain(orderStetes);
		} catch (Exception e) {
			log.error("快件跟踪获取订单明细数据异常", e.getMessage());
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
		}
		return condition;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/findstatedetail", method = RequestMethod.POST)
	public StaticExchangeEntity findStateDetail(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 获得用户信息
		UserSession session = UserSessionContext.getSessionContext();
		Integer tenantId = session.getTenantId();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Object orderNoObj = simpleCriteria.get("orderNo");
		if (orderNoObj != null) {
			String orderNo = (String) orderNoObj;
			List<OrderState> orderStates = null;
			try {
				orderStates = expresstrackService.findStateDetail(tenantId, orderNo);
				condition.setMain(orderStates);
			} catch (Exception e) {
				log.error("快件跟踪获取订单状态数据异常", e.getMessage());
				condition.setErrorCode("d4001");
				condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			}
		}
		return condition;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/findstateanddetailstate", method = RequestMethod.POST)
	public StaticExchangeEntity findStateAndDetailState(@RequestBody StaticExchangeEntity condition) {
		// 获得用户信息
		UserSession session = UserSessionContext.getSessionContext();
		Integer tenantId = session.getTenantId();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		// 订单号集合
		List<String> orderNos = null;
		if (simpleCriteria != null) {
			// 有订单号
			Object orderObj = simpleCriteria.get("orderNo");
			if (orderObj != null) {
				String orderNoStr = (String) orderObj;
				if (StringUtils.isNotBlank(orderNoStr)) {
					orderNos = new ArrayList<String>();
					String orderArr[] = orderNoStr.split("\n");
					for (String order : orderArr) {
						if (!"".equals(order)) {
							orderNos.add(order);
						}
					}
				}
			}
		}
		List<OrderState> orderStetes = null;
		try {
			orderStetes = expresstrackService.findOrderStateAndDetail(tenantId, orderNos);
			condition.setMain(orderStetes);
		} catch (Exception e) {
			log.error("快件跟踪获取订单明细数据异常", e.getMessage());
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
		}
		return condition;
	}

}
