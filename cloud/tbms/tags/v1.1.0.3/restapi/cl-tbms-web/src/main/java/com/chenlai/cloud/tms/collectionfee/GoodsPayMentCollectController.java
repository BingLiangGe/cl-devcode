/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.collectionfee;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 代收货款控制器
 *
 * @author Vincent.deng
 */
@RestController
@RequestMapping(value = "/collectionfee")
public class GoodsPayMentCollectController {

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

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
	public DynamicExchangeEntity findWayBillDetails(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		List<IDynamicEntity> identity = goodsPayMentCollectService.findSendGoodsPayId(wayBillNo, sessionUser.getTenantId());

		if (identity.size() != 0) {
			throw new CLException("goodspay001");// 该运单已做过收款登记，请勿重复登记!
		}

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findWayBillDetail(wayBillNo, sessionUser.getTenantId());
		for (Map<String, Object> wayentity : wayBillDetailentity) {
			wayentity.put("collector", sessionUser.getUserId());
			wayentity.put("branchCode", sessionUser.getBranchCode());
			wayentity.put("payMethod", 1);

		}
		reEntity.setMain(wayBillDetailentity);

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
	public DynamicExchangeEntity findwaybill(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findWayBill(wayBillNo, sessionUser.getTenantId());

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
	public DynamicExchangeEntity findWayBillGoods(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findWayBillGoods(wayBillNo, sessionUser.getTenantId());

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
	public DynamicExchangeEntity saveSendPiecesFee(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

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

				Object collectamount = sendpiecesfee.get("collectAmount");
				if (collectamount != null) {
					int collectAmount = Integer.valueOf(collectamount.toString());
					params.put("collectAmount", collectAmount);
					Object goodspayment = sendpiecesfee.get("goodsPayment");
					if (goodspayment != null) {
						int goodsPayment = Integer.valueOf(goodspayment.toString());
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
				if (payMethod != null) {
					int userId = Integer.valueOf(collector.toString());
					params.put("collector", userId);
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

				params.put("tenantId", sessionUser.getTenantId());
				// params.put("branchCode", sessionUser.getBranchCode());
				params.put("updateTime", new Date());
				params.put("updateUser", sessionUser.getUserId());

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
	public DynamicExchangeEntity confirmsendgoodspay(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			@SuppressWarnings("unchecked")
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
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
					params.put("payAmount", Integer.valueOf(payAmount.toString()));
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

				params.put("tenantId", sessionUser.getTenantId());
				params.put("updateTime", new Date());
				params.put("updateUser", sessionUser.getUserId());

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
	public DynamicExchangeEntity findSendGoodsPay(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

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
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("senderBranch", sessionUser.getBranchCode());
		params.put("tenantId", sessionUser.getTenantId());
		params.put("updateTime", new Date());
		params.put("updateUser", sessionUser.getUserId());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findSendGoodsPay(params);

		for (Map<String, Object> sgentity : sendGoodsPayentity) {
			sgentity.put("branchCode", sessionUser.getBranchCode());
		}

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
	@RequestMapping(value = "/findsendGoodsPayInfo", method = RequestMethod.POST)
	public DynamicExchangeEntity findSendGoodsPayInfo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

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
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("tenantId", sessionUser.getTenantId());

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
	public DynamicExchangeEntity modiflySendGoodsPay(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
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
					params.put("collectAmount", Integer.valueOf(collectAmount.toString()));
				}

				Object payMethod = sendpiecesfee.get("payMethod");
				if (payMethod != null) {
					params.put("payMethod", Integer.valueOf(payMethod.toString()));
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

				if (sendpiecesfee.get("branchCode") != null) {
					String branchCode = (String) sendpiecesfee.get("branchCode");
					params.put("branchCode", branchCode);
				}

				params.put("tenantId", sessionUser.getTenantId());
				params.put("updateTime", new Date());
				params.put("updateUser", sessionUser.getUserId());

				paramslist.add(params);
			}
		}

		boolean save = goodsPayMentCollectService.modiflySendGoodsPay(paramslist);

		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");// 返回送货单号给页面
			entity.setExtraInfo(success);
		}
		return entity;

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
	public DynamicExchangeEntity findCount(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String wayBillNo = null;
		if (simpleCriteria != null) {
			wayBillNo = (String) simpleCriteria.get("waybillNo");
		}
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findCount(wayBillNo, sessionUser.getTenantId());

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
	public Map<String, String> deleteGoodsPaymentCollect(String waybillNo, HttpServletRequest request) {
		Map<String, String> result = new HashMap<String, String>();
		// 2. 如果用户信息为空就直接返回错误信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		boolean deleteok = goodsPayMentCollectService.deleteGoodsPaymentCollect(waybillNo, sessionUser.getTenantId());
		if (deleteok) {
			result.put("result", "success");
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
	public DynamicExchangeEntity findPaymentMonitorInfo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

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
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("tenantId", sessionUser.getTenantId());
		params.put("branchCode", sessionUser.getBranchCode());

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
	public DynamicExchangeEntity findPaymentSearch(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("tenantId", sessionUser.getTenantId());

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

		params.put("branchCode", sessionUser.getBranchCode());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findPaymentSearch(params);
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
	public DynamicExchangeEntity findPaymentMonitorInfobyNo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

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
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("tenantId", sessionUser.getTenantId());
		params.put("branchCode", sessionUser.getBranchCode());

		List<IDynamicEntity> sendGoodsPayentity = goodsPayMentCollectService.findPaymentMonitorbyNos(params, waybillNos);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(sendGoodsPayentity);
		return reEntity;
	}

}
