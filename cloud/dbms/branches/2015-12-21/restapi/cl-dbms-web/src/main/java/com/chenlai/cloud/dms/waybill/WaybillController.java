/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.dms.waybill.service.IWaybillFeeService;
import com.chenlai.cloud.dms.waybill.service.IWaybillService;
import com.chenlai.cloud.paas.common.cache.RedisCacheLoaderWrapper;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.BigDecimalUtil;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 运单控制类
 * 
 * @author swing.luo
 */

@RestController
@RequestMapping("/waybill")
public class WaybillController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(WaybillController.class);

	@Autowired
	private IWaybillService waybillService;

	@Autowired
	private IWaybillFeeService waybillFeeService;

	@Autowired
	private IWaybillFeeService wayBillFeeService;

	/**
	 * 运单保存
	 *
	 * @param jslet传递的数据
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/savelist", method = RequestMethod.POST)
	public StaticExchangeEntity<Waybill> saveList(@RequestBody StaticExchangeEntity<Waybill> requestEntity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		List<Waybill> waybillList = null;
		Integer tenantId = null;
		String creatorCode = null, branchCode = null;
		String settlementCenter = null;
		Integer userId = null;
		try {
			waybillList = requestEntity.getMain();
			if (waybillList != null && !waybillList.isEmpty()) {
				tenantId = userSession.getTenantId();
				creatorCode = userSession.getUserCode();
				branchCode = userSession.getBranchCode();
				settlementCenter = userSession.getSettlementCenter();
				userId = userSession.getUserId();
				for (Waybill waybill : waybillList) {
					waybill.setTenantId(tenantId);
					waybill.setCreatorCode(creatorCode);
					waybill.setPickupState(0); // 可选值：0-未接货；1-已接货；9-无需接货
					waybill.setAuditState(0); // auditState#审核状态#可选值：0-未审核； 1-已审核
					waybill.setBranchCode(branchCode);
					waybill.setSettlementCenter(settlementCenter);
					waybill.setUserId(userId);
				}
				waybillService.saveWaybills(tenantId, waybillList);
			} else {
				logger.debug("运单提交的数据为空.");
			}
			return requestEntity;
		} catch (Exception e) {
			throw e;
		} finally {
			userSession = null;
			tenantId = null;
			waybillList = null;
		}
	}

	/**
	 * 运单导入保存
	 *
	 * @return requestEntity 动态实体类
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/saveimport", method = RequestMethod.POST)
	public DynamicExchangeEntity saveImport(@RequestBody DynamicExchangeEntity requestEntity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		List<IDynamicEntity> dynamicEntitys = null;
		List<Waybill> waybillList = new ArrayList<Waybill>();
		Integer tenantId = null;
		String creatorCode = null, branchCode = null;
		String settlementCenter = null;
		Integer userId = null;
		Waybill waybill = null;
		String calWeight = null;
		String premium = null;
		String insureMoney = null;
		String collectAmount = null;
		String goodsPayment = null;
		String totalFreight = null;
		String totalWeight = null;
		String pickupMethodId = null;
		String routeNo = null;
		List<? extends IDynamicEntity> idynamicEntitys = null;

		try {
			dynamicEntitys = (List<IDynamicEntity>) requestEntity.getMain();
			if (dynamicEntitys != null && !dynamicEntitys.isEmpty()) {
				tenantId = userSession.getTenantId();
				creatorCode = userSession.getUserCode();
				branchCode = userSession.getBranchCode();
				settlementCenter = userSession.getSettlementCenter();
				userId = userSession.getUserId();
				for (IDynamicEntity dynamicEntity : dynamicEntitys) {
					waybill = new Waybill();
					calWeight = (String) dynamicEntity.get("calWeight");
					premium = (String) dynamicEntity.get("premium");
					insureMoney = (String) dynamicEntity.get("insureMoney");
					collectAmount = (String) dynamicEntity.get("collectAmount");
					goodsPayment = (String) dynamicEntity.get("goodsPayment");
					totalFreight = (String) dynamicEntity.get("totalFreight");
					totalWeight = (String) dynamicEntity.get("totalWeight");
					pickupMethodId = (String) dynamicEntity.get("pickupMethodId");
					routeNo = (String) dynamicEntity.get("routeNo");

					// 从entity当中获取idMap
					Map<String, Object> idMap = (Map<String, Object>) dynamicEntity.get("idMap");
					waybill.setSenderCustomerId((Integer) idMap.get("customerId"));
					waybill.setPrepaidPayMethod((Integer) idMap.get("prepaidPayMethod"));
					waybill.setReceiverCustomerId((Integer) idMap.get("receiverCustomerId"));
					waybill.setShippingMethodId((Integer) idMap.get("shippingMethodId"));
					waybill.setTotalQuantity((Integer) idMap.get("totalQuantity"));
					waybill.setTransportTypeId((Integer) idMap.get("transportTypeId"));
					waybill.setTenantId(tenantId);
					waybill.setCreatorCode(creatorCode);
					waybill.setPickupState(0); // 可选值：0-未接货；1-已接货；9-无需接货
					waybill.setAuditState(0); // auditState#审核状态#可选值：0-未审核； 1-已审核
					waybill.setBranchCode(branchCode);
					waybill.setSettlementCenter(settlementCenter);
					waybill.setUserId(userId);
					waybill.setWaybillNo((String) dynamicEntity.get("waybillNo"));
					waybill.setGoodsType((String) idMap.get("goodsType"));
					waybill.setGoodsName((String) dynamicEntity.get("goodsName"));
					waybill.setSendTime(DateUtil.parseISODate((String) dynamicEntity.get("sendTime")));
					if (calWeight != null) {
						waybill.setCalWeight(Double.valueOf(calWeight));
					}
					if (premium != null) {
						waybill.setPremium(Double.valueOf(premium));
					}
					if (insureMoney != null) {
						waybill.setInsureMoney(Double.valueOf(insureMoney));
					}
					if (collectAmount != null) {
						waybill.setCollectAmount(Double.valueOf(collectAmount));
					}
					waybill.setCreateTime(DateUtil.parseISODate((String) dynamicEntity.get("createTime")));
					waybill.setGoodsName((String) dynamicEntity.get("goodsName"));
					if (goodsPayment != null) {
						waybill.setGoodsPayment(Double.valueOf(goodsPayment));
					}
					waybill.setGoodsPaymethod(String.valueOf((Integer) idMap.get("goodsPaymethod")));
					waybill.setFreightPaymethod(String.valueOf((Integer) idMap.get("freightPaymethod")));
					waybill.setCreateBranch((String) idMap.get("createBranch"));
					waybill.setPickupAddress((String) dynamicEntity.get("pickupAddress"));
					waybill.setPickupUserCode((String) idMap.get("pickupUserCode"));
					waybill.setReceiver((String) idMap.get("receiver"));
					waybill.setReceiverAddress((String) dynamicEntity.get("receiverAddress"));
					waybill.setReceiverBranch((String) idMap.get("receiverBranch"));
					waybill.setReceiverDestination((String) idMap.get("receiverDestination"));
					waybill.setReceiverTel((String) dynamicEntity.get("receiverTel"));
					waybill.setRemark((String) dynamicEntity.get("remark"));
					waybill.setSender((String) idMap.get("sender"));
					waybill.setSenderBranch((String) idMap.get("senderBranch"));
					waybill.setSenderTel((String) dynamicEntity.get("senderTel"));
					waybill.setSubBackBillNo((String) dynamicEntity.get("subBackBillNo"));
					// 从缓存中获取班次
					if (routeNo != null) {
						idynamicEntitys = RedisCacheLoaderWrapper.get("DBMS", tenantId, "d_pub_route");
						if (idynamicEntitys == null) {
							throw new CLException("eb0004");// 缓存中没有班次，请添加！
						}
						for (IDynamicEntity idynamicEntity : idynamicEntitys) {
							if (routeNo.equals(idynamicEntity.get("routeName"))) {
								waybill.setRouteNo((String) idynamicEntity.get("routeNo"));
								break;
							} else {
								throw new CLException("eb0005");// 没有找到相对应的班次，请修改文件！
							}
						}
					}
					// 从缓存中获取取货方式
					idynamicEntitys = RedisCacheLoaderWrapper.get("DBMS", tenantId, "d_pub_pickupmethod");
					if (idynamicEntitys == null) {
						throw new CLException("eb0006");// 缓存中没有取货方式，请添加！
					}
					for (IDynamicEntity idynamicEntity : idynamicEntitys) {
						if (pickupMethodId.equals(idynamicEntity.get("pickupMethodName"))) {
							waybill.setPickupMethodId((Integer) idynamicEntity.get("pickupMethodId"));
							break;
						} else {
							throw new CLException("eb0007");// 没有找到相对应的取货方式，请修改文件！
						}
					}
					if (totalFreight != null) {
						waybill.setTotalFreight(Double.valueOf(totalFreight));
					}
					if (totalWeight != null) {
						waybill.setTotalWeight(Double.valueOf(totalWeight));
					}
					waybillList.add(waybill);
				}
				waybillService.saveWaybills(tenantId, waybillList);
			} else {
				logger.debug("运单提交的数据为空.");
			}
			return requestEntity;
		} catch (Exception e) {
			throw e;
		} finally {
			userSession = null;
			tenantId = null;
			waybillList = null;
			calWeight = null;
			premium = null;
			insureMoney = null;
			collectAmount = null;
			goodsPayment = null;
			totalFreight = null;
			totalWeight = null;
		}
	}

	/**
	 * 
	 * 运单查询
	 *
	 * @param entity
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/findwaybill", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrder(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		if (simpleCriteria == null) {
			return entity;
		}

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);
		param.put("branchCode", userSession.getBranchCode());

		String billNos = (String) simpleCriteria.get("orderNo");
		String queryType = (String) simpleCriteria.get("queryType");// 查询状态：1-运单查询，2-订单查询
		// 存储各个子单号
		List<String> allBillNos = null;
		if (StringUtils.isNotBlank(billNos)) {
			// 实例化数组
			allBillNos = new ArrayList<String>();

			String billNosArr[] = billNos.split("\n");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					allBillNos.add(billno);
				}
			}
			param.put("orderNos", allBillNos);
			param.put("queryType", queryType);
		} else {

			if (simpleCriteria.get("innerCode") != null) {
				String innerCode = (String) simpleCriteria.get("innerCode");
				param.put("innerCode", innerCode);
			}
			if (simpleCriteria.get("senderCustomerId") != null) {
				Integer senderCustomerId = (Integer) simpleCriteria.get("senderCustomerId");
				param.put("senderCustomerId", senderCustomerId);
			}
			if (simpleCriteria.get("dispatchBranch") != null) {
				String dispatchBranch = (String) simpleCriteria.get("dispatchBranch");
				param.put("dispatchBranch", dispatchBranch);
			}
			if (simpleCriteria.get("state") != null) {
				Integer state = (Integer) simpleCriteria.get("state");
				param.put("state", state);
			}
			if (simpleCriteria.get("receiverCustomer") != null) {
				String receiverCustomer = simpleCriteria.get("receiverCustomer").toString();
				param.put("receiverCustomer", receiverCustomer);
			}

			Object paymentObj = simpleCriteria.get("paymentGoods");
			if (paymentObj != null) {
				List<Double> paymentGoods = (List<Double>) paymentObj;
				if (paymentGoods != null && paymentGoods.size() > 0) {
					Object paymentGoodoneObj = paymentGoods.get(0);
					if (paymentGoodoneObj != null && !"".equals(paymentGoodoneObj)) {
						double paymentGoodone = NumberUtils.toDouble(paymentGoodoneObj.toString());
						param.put("paymentGoodone", paymentGoodone);
					}
					if (paymentGoods.size() > 1) {
						Object paymentGoodtwoObj = paymentGoods.get(1);
						if (paymentGoodtwoObj != null && !"".equals(paymentGoodoneObj)) {
							double paymentGoodtwo = NumberUtils.toDouble(paymentGoodtwoObj.toString());
							param.put("paymentGoodtwo", paymentGoodtwo);
						}
					}
				}
			}
			List<String> etds = (List<String>) simpleCriteria.get("createTime");
			if (etds != null && etds.size() > 1) {
				param.put("startTime", DateUtil.parseISODate(etds.get(0)));
				param.put("endTime", DateUtil.parseISODate(etds.get(1)));
			}

		}

		List<IDynamicEntity> orderList = waybillService.findWaybill(param);
		reEntity.setMain(orderList);
		return reEntity;

	}

	/**
	 * 
	 * 查询运单明细
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/load", method = RequestMethod.POST)
	public DynamicExchangeEntity findWaybillByNo(@RequestBody Map<String, Object> condition) {

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);
		String orderNo = (String) condition.get("orderNo");

		if (orderNo == null || "".equals(orderNo)) {
			return reEntity;
		}
		param.put("orderNo", orderNo);

		List<IDynamicEntity> orderDetail = waybillService.findWaybillDetailById(param);

		// 查找相关费用
		List<IDynamicEntity> orderFees = waybillFeeService.findWaybillFeeByNo(param);

		for (Map<String, Object> iDynamicEntity : orderDetail) {
			for (Map<String, Object> orderFee : orderFees) {
				Integer feeId = (Integer) orderFee.get("feeId");
				String feeIds = feeId.toString();
				String newfeeId = "feeId" + feeIds;
				BigDecimal amount = (BigDecimal) orderFee.get("amount");

				iDynamicEntity.put(newfeeId, amount);
			}
		}
		reEntity.setMain(orderDetail);
		return reEntity;
	}

	/**
	 * 
	 * 更新运单信息
	 *
	 * @param entity
	 * @return DynamicExchangeEntity
	 * 
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity waybillUpdate(@RequestBody DynamicExchangeEntity entity) {

		// 如果为空
		if (entity.getMain() == null) {
			return entity;
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<Map<String, Object>> feeMapList = new ArrayList<Map<String, Object>>();
		List<? extends IDynamicEntity> map = entity.getMain();
		for (IDynamicEntity iDynamicEntity : map) {
			String waybillNo = (String) iDynamicEntity.get("waybillNo");

			@SuppressWarnings("unchecked")
			List<String> otherFees = (List<String>) iDynamicEntity.get("otherFee");
			Double totalFee = 0d;
			if (CollectionUtils.isNotEmpty(otherFees)) {
				for (String string : otherFees) {
					String feeId = string.replace("feeId", "");
					Object feedvalue = iDynamicEntity.get(string);
					Map<String, Object> feeMap = new HashMap<String, Object>();
					if (feedvalue != null && !"".equals(feedvalue)) {
						feeMap.put("feeId", feeId);
						feeMap.put("amount", feedvalue);
						feeMap.put("waybillNo", waybillNo);
						feeMap.put("tenantId", tenantId);
						feeMap.put("branchCode", userSession.getBranchCode());
						feeMapList.add(feeMap);
						// 其他费用合计
						totalFee = BigDecimalUtil.add(totalFee, Double.valueOf(feedvalue.toString()));
					}
				}
				iDynamicEntity.put("otherFee", totalFee);
			} else {
				iDynamicEntity.put("otherFee", 0);
			}

		}
		boolean saveOk = false;
		saveOk = waybillService.waybillUpdate(map);

		if (feeMapList.size() > 0) {
			wayBillFeeService.saveWayBillFee(feeMapList);// 保存运单费用，orderNo当做wayBillNo使用
		}

		if (saveOk) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("d0000"), MessageHelper.getMessage("d0001"));
		return success;
	}
}
