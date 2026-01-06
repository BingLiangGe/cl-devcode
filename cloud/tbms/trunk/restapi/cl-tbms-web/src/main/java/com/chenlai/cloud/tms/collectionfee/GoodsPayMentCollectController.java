/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.collectionfee;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 代收货款控制器
 *
 * @author Vincent.deng
 */
@RestController
@RequestMapping(value = "/collectionfee")
public class GoodsPayMentCollectController {

	private static Logger logger = LoggerFactory.getLogger(GoodsPayMentCollectController.class);

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IBizLogService bizLogService;

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}

	/**
	 * 派车收款登记---运单及货物信息查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 */
	@RequestMapping(value = "/findwaybilldetails", method = RequestMethod.POST)
	public DynamicExchangeEntity findWayBillDetails(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// List<IDynamicEntity> identity = goodsPayMentCollectService.findSendGoodsPayId(wayBillNo, tenantId);
		//
		// if (identity.size() != 0) {
		// throw new CLException("t2036");// 该运单已做过收款登记，请勿重复登记!
		// }

		String branchCode = userSession.getBranchCode();
		int userId = userSession.getUserId();
		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findWayBillDetail(wayBillNo, tenantId);
		for (Map<String, Object> wayentity : wayBillDetailentity) {
			wayentity.put("collectAmount", wayentity.get("goodsPayment"));
			wayentity.put("collector", userId);
			wayentity.put("branchCode", branchCode);
			wayentity.put("payMethod", 1);
		}
		reEntity.setMain(wayBillDetailentity);

		return reEntity;
	}

	/**
	 * 派车收款登记---查询是否做过派件登记
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 */
	@RequestMapping(value = "/findSendGoodsPayId", method = RequestMethod.POST)
	public DynamicExchangeEntity findSendGoodsPayId(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<IDynamicEntity> identity = goodsPayMentCollectService.findSendGoodsPayId(wayBillNo, tenantId);

		reEntity.setMain(identity);
		return reEntity;
	}

	/**
	 * 派车收款登记---运单及送货信息查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 */
	@RequestMapping(value = "/findwaybill", method = RequestMethod.POST)
	public DynamicExchangeEntity findwaybill(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findWayBill(wayBillNo, tenantId);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(wayBillDetailentity);
		return reEntity;
	}

	/**
	 * 派车收款登记---货物信息查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 */
	@RequestMapping(value = "/findwaybillgoods", method = RequestMethod.POST)
	public DynamicExchangeEntity findWayBillGoods(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findWayBillGoods(wayBillNo, tenantId);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(wayBillDetailentity);
		return reEntity;
	}

	/**
	 * 派车收款信息保存
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/sendpiecesfeesave", method = RequestMethod.POST)
	public DynamicExchangeEntity saveSendPiecesFee(@RequestBody DynamicExchangeEntity entity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();

		Date currTime = new Date();
		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			@SuppressWarnings("unchecked")
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> sendpiecesfee : sendPiecesFeeList) {
				Map<String, Object> params = new HashMap<String, Object>();

				if (sendpiecesfee.get("waybillNo") != null) {
					String waybillNo = (String) sendpiecesfee.get("waybillNo");
					params.put("waybillNo", waybillNo);
				}

				if (sendpiecesfee.get("collectId") != null) {
					Integer collectId = (Integer) sendpiecesfee.get("collectId");
					params.put("collectId", collectId);
				}

				Object collectamount = sendpiecesfee.get("collectAmount");
				if (collectamount != null) {
					Double collectAmount = NumberUtils.toDouble(collectamount.toString());
					params.put("collectAmount", collectAmount);
					Object goodspayment = sendpiecesfee.get("goodsPayment");
					if (goodspayment != null) {
						Double goodsPayment = NumberUtils.toDouble(goodspayment.toString());
						if (collectAmount >= goodsPayment) {
							params.put("paymentState", 2);
						} else {
							params.put("paymentState", 1);
						}
					}
				}
				Object payMethod = sendpiecesfee.get("payMethod");
				if (payMethod != null) {
					int paymethod = Integer.valueOf(payMethod.toString());
					params.put("payMethod", paymethod);
				}
				if (sendpiecesfee.get("collectDate") != null) {
					params.put("collectDate", DateUtil.parseISODate((String) sendpiecesfee.get("collectDate")));
				}
				Object collector = sendpiecesfee.get("collector");
				if (collector != null) {
					int collectorId = Integer.valueOf(collector.toString());
					params.put("collector", collectorId);
				}
				if (sendpiecesfee.get("collectDifference") != null) {
					String collectDifference = (String) sendpiecesfee.get("collectDifference");
					params.put("collectDifference", collectDifference);
				}

				if (sendpiecesfee.get("payTarget") != null) {
					String payTarget = (String) sendpiecesfee.get("payTarget");
					params.put("payTarget", payTarget);
				}

				if (sendpiecesfee.get("branchCode") != null) {
					String branchCode = (String) sendpiecesfee.get("branchCode");
					params.put("branchCode", branchCode);
				}

				String branchCodeCollect = null;
				if (sendpiecesfee.get("branchCodeCollect") != null) {
					branchCodeCollect = (String) sendpiecesfee.get("branchCodeCollect");
					params.put("branchCodeCollect", branchCodeCollect);
				}

				// 得到登录用户的信息

				params.put("tenantId", tenantId);
				// params.put("branchCode", sessionUser.getBranchCode());
				params.put("updateTime", currTime);
				params.put("updateUser", userId);
				params.put("route", "客户 ->" + branchCodeCollect + "-");// 设置起始路由

				paramslist.add(params);
			}
		}

		boolean save = goodsPayMentCollectService.saveSendPiecesFee(paramslist);
		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");// 返回送货单号给页面
			entity.setExtraInfo(success);
		}
		return entity;
	}

	/**
	 * 寄件收款确认 ---确认
	 *
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/confirmsendgoodspay", method = RequestMethod.POST)
	public DynamicExchangeEntity confirmsendgoodspay(@RequestBody DynamicExchangeEntity entity) throws Exception {

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();

		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			@SuppressWarnings("unchecked")
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
			Date currTime = new Date();
			for (Map<String, Object> sendpiecesfee : sendPiecesFeeList) {
				Map<String, Object> params = new HashMap<String, Object>();

				// 确认的收款状态 应该为 应还 ：2
				params.put("paymentState", 2);

				Object collectId = sendpiecesfee.get("collectId");
				if (collectId != null) {
					params.put("collectId", Integer.valueOf(collectId.toString()));
				}

				if (sendpiecesfee.get("senderConfirm") != null) {
					params.put("senderConfirm", sendpiecesfee.get("senderConfirm"));
				}

				if (sendpiecesfee.get("waybillNo") != null) {
					params.put("waybillNo", sendpiecesfee.get("waybillNo"));
				}

				Object payAmount = sendpiecesfee.get("collectAmount");
				if (payAmount != null) {
					params.put("payAmount", NumberUtils.toDouble(payAmount.toString()));
				}

				Object payMethod = sendpiecesfee.get("payMethod");
				if (payMethod != null) {
					params.put("payMethod", Integer.valueOf(payMethod.toString()));
				}

				if (sendpiecesfee.get("payTarget") != null) {
					String payTarget = (String) sendpiecesfee.get("payTarget");
					params.put("payTarget", payTarget);
				}

				if (sendpiecesfee.get("collectDifference") != null) {
					params.put("collectDifference", sendpiecesfee.get("collectDifference"));
				}

				if (sendpiecesfee.get("branchCode") != null) {
					String branchCode = (String) sendpiecesfee.get("branchCode");
					params.put("branchCode", branchCode);
				}
				if (sendpiecesfee.get("version") != null) {
					int version = (int) sendpiecesfee.get("version");
					params.put("newVersion", version + 1);
					params.put("version", version);
				}
				params.put("tenantId", tenantId);
				params.put("updateTime", currTime);
				params.put("updateUser", userId);
				paramslist.add(params);
			}
		}

		boolean save = goodsPayMentCollectService.confirmsendgoodspay(paramslist);
		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");// 返回送货单号给页面
			entity.setExtraInfo(success);
		}
		return entity;

	}

	/**
	 * 寄件收款确认查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/findsendgoodspay", method = RequestMethod.POST)
	public DynamicExchangeEntity findSendGoodsPay(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) simpleCriteria.get("createTime");
		if (etds != null && etds.size() > 1) {
			params.put("startTime", DateUtil.parseISODate(etds.get(0)));
			params.put("endTime", DateUtil.parseISODate(etds.get(1)));
		}
		// 查找收款状态为1(1-派件已收；2-应返；3-已付下一环节 )
		params.put("collectState", 1);

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		params.put("senderBranch", branchCode);
		params.put("tenantId", tenantId);
		params.put("updateTime", new Date());
		params.put("updateUser", userId);

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findSendGoodsPay(params);

		// for (Map<String, Object> sgentity : sendGoodsPayentity) {
		// sgentity.put("branchCode", branchCode);
		// }

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(sendGoodsPayentity);
		return reEntity;
	}

	/**
	 * 货款修改---查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/findsendgoodspayinfo", method = RequestMethod.POST)
	public DynamicExchangeEntity findSendGoodsPayInfo(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) simpleCriteria.get("createTime");
		if (etds != null && etds.size() > 1) {
			params.put("startTime", DateUtil.parseISODate(etds.get(0)));
			params.put("endTime", DateUtil.parseISODate(etds.get(1)));
		}

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		String billNos = (String) simpleCriteria.get("waybillNo");

		List<String> waybillNos = new ArrayList<String>();
		if (StringUtils.isNotBlank(billNos)) {
			String billNosArr[] = billNos.split("\n");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					waybillNos.add(billno);
				}
			}
		}
		params.put("waybillNos", waybillNos);

		if (simpleCriteria.get("senderBranch") != null) {
			params.put("senderBranch", simpleCriteria.get("senderBranch"));
		}

		if (simpleCriteria.get("receiverBranch") != null) {
			params.put("receiverBranch", simpleCriteria.get("receiverBranch"));
		}

		if (simpleCriteria.get("paymentState") != null) {
			params.put("paymentState", Integer.valueOf((String) simpleCriteria.get("paymentState")));
		}

		if (simpleCriteria.get("innerCode") != null) {
			params.put("innerCode", simpleCriteria.get("innerCode"));
		}

		if (simpleCriteria.get("state") != null) {
			params.put("state", 50);
			params.put("stateType", simpleCriteria.get("state"));
		}

		// 货款修改 只能修改状态为“待付款”的数据
		int targetCollectState = 0;
		params.put("targetCollectState", targetCollectState);

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId());
		params.put("curInnerCode", userSession.getInnerCode());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findSendGoodsPayInfo(params);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(sendGoodsPayentity);
		return reEntity;
	}

	/**
	 * 货款修改---修改保存
	 *
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/modiflysendgoodspay", method = RequestMethod.POST)
	public DynamicExchangeEntity modiflySendGoodsPay(@RequestBody DynamicExchangeEntity entity) throws Exception {

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		DynamicExchangeEntity newentity = new DynamicExchangeEntity();
		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			Date currTime = new Date();
			@SuppressWarnings("unchecked")
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> sendpiecesfee : sendPiecesFeeList) {
				Map<String, Object> params = new HashMap<String, Object>();

				Object collectId = sendpiecesfee.get("collectId");
				if (collectId != null) {
					params.put("collectId", Integer.valueOf(collectId.toString()));
				}

				if (sendpiecesfee.get("waybillNo") != null) {
					params.put("waybillNo", sendpiecesfee.get("waybillNo"));
				}

				Object collectAmount = sendpiecesfee.get("collectAmount");
				if (collectAmount != null) {
					params.put("collectAmount", NumberUtils.toDouble(collectAmount.toString()));
				}

				Integer payMethod = null;
				if (sendpiecesfee.get("payMethod") != null) {
					payMethod = Integer.valueOf(sendpiecesfee.get("payMethod").toString());
					params.put("payMethod", payMethod);
				}

				Object paymentState = sendpiecesfee.get("paymentState");
				if (paymentState != null) {
					params.put("paymentState", Integer.valueOf(paymentState.toString()));
				}

				if (sendpiecesfee.get("collectDifference") != null) {
					params.put("collectDifference", sendpiecesfee.get("collectDifference"));
				}

				if (sendpiecesfee.get("payTarget") != null) {
					params.put("payTarget", sendpiecesfee.get("payTarget"));
				}

				String branchCodeCollect = null;
				if (sendpiecesfee.get("branchCodeCollect") != null) {
					branchCodeCollect = (String) sendpiecesfee.get("branchCodeCollect");
					params.put("branchCodeCollect", branchCodeCollect);
				}

				if (sendpiecesfee.get("branchCode") != null) {
					String branchCode = (String) sendpiecesfee.get("branchCode");

					if (payMethod.equals(3)) {
						params.put("branchCode", branchCodeCollect);
					} else {
						params.put("branchCode", branchCode);
					}

				}

				if (sendpiecesfee.get("version") != null) {
					int version = (int) sendpiecesfee.get("version");
					params.put("version", version);
					params.put("newVersion", version + 1);
				}
				params.put("tenantId", tenantId);
				params.put("updateTime", currTime);
				params.put("updateUser", userId);
				params.put("routeBranchStr", ">" + branchCodeCollect + "-");// 设置起始路由
				paramslist.add(params);
			}
		}
		boolean save = goodsPayMentCollectService.modiflySendGoodsPay(paramslist);
		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");// 返回送货单号给页面
			newentity.setExtraInfo(success);
		}
		return newentity;

	}

	/**
	 * 货款修改---查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/findcount", method = RequestMethod.POST)
	public DynamicExchangeEntity findCount(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findCount(wayBillNo, tenantId);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(wayBillDetailentity);
		return reEntity;
	}

	/**
	 * 货款修改---删除
	 *
	 * @param stowageNo 配载单号
	 * @return result
	 */
	@RequestMapping(value = "/deletegoodspaymentcollect", method = RequestMethod.POST)
	public Map<String, String> deleteGoodsPaymentCollect(final String waybillNo, Integer collectId) {
		Map<String, String> result = new HashMap<String, String>();
		// 2. 如果用户信息为空就直接返回错误信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		//
		List<Integer> keyValues = new ArrayList<>();
		keyValues.add(collectId);

		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("waybillNo", waybillNo);
		params.put("collectId", collectId);
		paramslist.add(params);
		try {

			boolean deleteok = goodsPayMentCollectService.deleteGoodsPaymentCollect(waybillNo, tenantId);
			if (deleteok) {
				result.put("result", "success");
			}
		} catch (Exception e) {
			logger.error("删除操作日志错误!", e);
		}

		return result;
	}

	/**
	 * 货款监控---查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/findpaymentmonitorInfo", method = RequestMethod.POST)
	public DynamicExchangeEntity findPaymentMonitorInfo(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) simpleCriteria.get("createTime");
		if (etds != null && etds.size() > 1) {
			params.put("startTime", DateUtil.parseISODate(etds.get(0)));
			params.put("endTime", DateUtil.parseISODate(etds.get(1)));
		}

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		String billNos = (String) simpleCriteria.get("waybillNo");

		List<String> waybillNos = new ArrayList<String>();
		if (StringUtils.isNotBlank(billNos)) {
			String billNosArr[] = billNos.split("\n");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					waybillNos.add(billno);
				}
			}
		}
		params.put("waybillNos", waybillNos);

		if (simpleCriteria.get("senderBranch") != null) {
			params.put("senderBranch", simpleCriteria.get("senderBranch"));
		}

		if (simpleCriteria.get("receiverBranch") != null) {
			params.put("receiverBranch", simpleCriteria.get("receiverBranch"));
		}

		if (simpleCriteria.get("senderCustomer") != null) {
			params.put("senderCustomer", simpleCriteria.get("senderCustomer"));
		}

		if (simpleCriteria.get("receiverCustomer") != null) {
			params.put("receiverCustomer", simpleCriteria.get("receiverCustomer"));
		}

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId());
		params.put("branchCode", userSession.getBranchCode());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findPaymentMonitor(params);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(sendGoodsPayentity);
		return reEntity;
	}

	/**
	 * 货款查询---查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/findpaymentsearch", method = RequestMethod.POST)
	public DynamicExchangeEntity findPaymentSearch(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId());

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		String billNos = (String) simpleCriteria.get("waybillNo");
		List<String> waybillNos = new ArrayList<String>();
		if (StringUtils.isNotBlank(billNos)) {
			String billNosArr[] = billNos.split("\n");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					waybillNos.add(billno);
				}
			}
		}

		params.put("waybillNos", waybillNos);

		if (simpleCriteria.get("senderBranch") != null) {
			params.put("senderBranch", simpleCriteria.get("senderBranch"));
		}

		if (simpleCriteria.get("receiverBranch") != null) {
			params.put("receiverBranch", simpleCriteria.get("receiverBranch"));
		}

		if (simpleCriteria.get("monitorBranch") != null) {
			params.put("monitorBranch", simpleCriteria.get("monitorBranch"));
		}

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) simpleCriteria.get("createTime");
		if (etds != null && etds.size() > 1) {
			params.put("startTime", DateUtil.parseISODate(etds.get(0)));
			params.put("endTime", DateUtil.parseISODate(etds.get(1)));
		}

		params.put("branchCode", userSession.getBranchCode());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findPaymentSearch(params);
		String tempSendGoodsPayentity;
		for (int i = 0; i < sendGoodsPayentity.size(); i++) {
			tempSendGoodsPayentity = sendGoodsPayentity.get(i).getValue("uncollectedgoodsPay").toString();
			BigDecimal bd = new BigDecimal(tempSendGoodsPayentity);
			double newb = bd.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
			sendGoodsPayentity.get(i).setValue("uncollectedgoodsPay", newb);
		}
		reEntity.setMain(sendGoodsPayentity);

		return reEntity;
	}

	/**
	 * 货款监控---查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 *
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/findpaymentmonitorInfobyNo", method = RequestMethod.POST)
	public DynamicExchangeEntity findPaymentMonitorInfobyNo(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		String billNos = (String) simpleCriteria.get("waybillNo");

		List<String> waybillNos = new ArrayList<String>();
		if (StringUtils.isNotBlank(billNos)) {
			String billNosArr[] = billNos.split(",");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					waybillNos.add(billno);
				}
			}
		}
		params.put("waybillNos", waybillNos);
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId());
		params.put("branchCode", userSession.getBranchCode());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findPaymentMonitorbyNos(params, waybillNos);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(sendGoodsPayentity);
		return reEntity;
	}

}
