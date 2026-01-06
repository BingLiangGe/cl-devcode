/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.collectionfee;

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
@SuppressWarnings("unchecked")
@RestController
@RequestMapping(value = "/goodspaymentaccount")
public class GoodsPayMentAccountController {

	@Autowired
	private IGoodsPayMentAccountService goodsPayMentAccountService;

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 网点返款---返款记录查询
	 *
	 * @param entity
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/findpayment", method = RequestMethod.POST)
	public DynamicExchangeEntity findWayBillDetails(@RequestBody DynamicExchangeEntity entity) {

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
		// 存储各个子单号
		List<String> allBillNos = new ArrayList<String>();

		if (StringUtils.isNotBlank(billNos)) {
			String billNosArr[] = billNos.split("\n");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					allBillNos.add(billno);
				}
			}
			param.put("orderNos", allBillNos);
		} else {
			param.put("orderNos", allBillNos);

			if (simpleCriteria.get("innerCode") != null) {
				String innerCode = (String) simpleCriteria.get("innerCode");
				param.put("innerCode", innerCode);
			}
			if (simpleCriteria.get("dispatchBranch") != null) {
				String dispatchBranch = (String) simpleCriteria.get("dispatchBranch");
				param.put("dispatchBranch", dispatchBranch);
			}
			if (simpleCriteria.get("collectState") != null) {
				Integer collectState = (Integer) simpleCriteria.get("collectState");
				param.put("collectState", collectState);
			}
			if (simpleCriteria.get("payMethod") != null) {
				Integer payMethod = (Integer) simpleCriteria.get("payMethod");
				param.put("payMethod", payMethod);
			}
			if (simpleCriteria.get("etdType") != null) {
				Integer etdType = (Integer) simpleCriteria.get("etdType");
				param.put("etdType", etdType);
			}
			List<String> etds = (List<String>) simpleCriteria.get("etd");
			if (etds != null && etds.size() > 1) {
				param.put("startTime", DateUtil.parseISODate(etds.get(0)));
				param.put("endTime", DateUtil.parseISODate(etds.get(1)));
			}

		}

		List<IDynamicEntity> orderList = goodsPayMentAccountService.findPayment(param);
		reEntity.setMain(orderList);
		return reEntity;
	}

	/**
	 * 网点返款---返款保存
	 *
	 * @param entity - Delivery实体对象
	 * @return DynamicExchangeEntity
	 * @throws Exception
	 */
	@RequestMapping(value = "/savepayment", method = RequestMethod.POST)
	public DynamicExchangeEntity savePayment(@RequestBody DynamicExchangeEntity entity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();

		Date currTime = new Date();
		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> sendpiecesfee : sendPiecesFeeList) {
				Map<String, Object> params = new HashMap<String, Object>();

				if (sendpiecesfee.get("orderNo") != null) {
					String orderNo = (String) sendpiecesfee.get("orderNo");
					params.put("orderNo", orderNo);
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

				Object paymentGoods = sendpiecesfee.get("paymentGoods");
				if (paymentGoods != null) {
					Double payamount = NumberUtils.toDouble(paymentGoods.toString());
					params.put("paymentGoods", payamount);
				}
				// 当用户进行收款登记时 收款状态改为已收 collectstate: 0-未登记；1-派件已收；2-网点已返；3-中心已收；
				params.put("collectState", 2);

				// 得到登录用户的信息
				params.put("tenantId", tenantId);
				params.put("payTarget", userSession.getSettlementCenter());// 获取当前网点的财务中心
				params.put("branchCode", userSession.getBranchCode());
				params.put("updateTime", currTime);
				params.put("updateUser", userId);

				paramslist.add(params);
			}
		}

		boolean save = goodsPayMentAccountService.savepayment(paramslist);
		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}

	/**
	 * 中心收款---查询
	 *
	 * @param entity
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/findcenterpayment", method = RequestMethod.POST)
	public DynamicExchangeEntity findCenterPayment(@RequestBody DynamicExchangeEntity entity) {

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

		String billNos = (String) simpleCriteria.get("orderNos");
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
		} else {

			if (simpleCriteria.get("innerCode") != null) {
				String innerCode = (String) simpleCriteria.get("innerCode");
				param.put("innerCode", innerCode);
			}
			if (simpleCriteria.get("dispatchBranch") != null) {
				String dispatchBranch = (String) simpleCriteria.get("dispatchBranch");
				param.put("dispatchBranch", dispatchBranch);
			}

			if (simpleCriteria.get("senderCustomer") != null) {
				String senderCustomer = (String) simpleCriteria.get("senderCustomer");
				param.put("senderCustomer", senderCustomer);
			}

			if (simpleCriteria.get("collectState") != null) {
				Integer collectState = (Integer) simpleCriteria.get("collectState");
				param.put("collectState", collectState);
			}
			if (simpleCriteria.get("payMethod") != null) {
				Integer payMethod = (Integer) simpleCriteria.get("payMethod");
				param.put("payMethod", payMethod);
			}
			if (simpleCriteria.get("etdType") != null) {
				Integer etdType = (Integer) simpleCriteria.get("etdType");
				param.put("etdType", etdType);
			}
			List<String> etds = (List<String>) simpleCriteria.get("etd");
			if (etds != null && etds.size() > 1) {
				param.put("startTime", DateUtil.parseISODate(etds.get(0)));
				param.put("endTime", DateUtil.parseISODate(etds.get(1)));
			}

			allBillNos = new ArrayList<String>();
			param.put("orderNos", allBillNos);

		}
		List<IDynamicEntity> orderList = goodsPayMentCollectService.getGoodsPaymentStatistics(param);// goodsPayMentAccountService.findCenterPayment(param);
		reEntity.setMain(orderList);
		return reEntity;
	}

	/**
	 * 中心收款---明细查询
	 *
	 * @param entity
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/findpaymentbyno", method = RequestMethod.POST)
	public DynamicExchangeEntity findPaymentByNo(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		String billNos = (String) simpleCriteria.get("orderNos");

		List<String> orderNos = new ArrayList<String>();
		if (StringUtils.isNotBlank(billNos)) {
			String billNosArr[] = billNos.split(",");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					orderNos.add(billno);
				}
			}
		}
		params.put("orderNos", orderNos);
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId());
		params.put("branchCode", userSession.getBranchCode());

		List<IDynamicEntity> goodsPayentity = goodsPayMentAccountService.findPaymentByNo(params);
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(goodsPayentity);
		return reEntity;
	}

	/**
	 * 中心收款---收款保存
	 *
	 * @param entity - Delivery实体对象
	 * @return DynamicExchangeEntity
	 * @throws Exception
	 */
	@RequestMapping(value = "/updatereceive", method = RequestMethod.POST)
	public DynamicExchangeEntity updateCenterReceive(@RequestBody DynamicExchangeEntity entity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();

		Date currTime = new Date();
		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> sendpiecesfee : sendPiecesFeeList) {
				Map<String, Object> params = new HashMap<String, Object>();
				// modify by gavinzhou 修复bug：2617
				// 中心收款对选择网点保存时,对全部货款批量修改货款状态和中心收款修改 hardy.cui 2015-10-14 bug3093
				Object cashBillNosObj = sendpiecesfee.get("cashbillNos");
				Object posBillNosObj = sendpiecesfee.get("posbillNos");
				List<String> orderNos = new ArrayList<String>();
				if (cashBillNosObj != null) {
					List<String> caseBillNos = (List<String>) cashBillNosObj;
					orderNos.addAll(caseBillNos);
				}
				if (posBillNosObj != null) {
					List<String> posBillNos = (List<String>) posBillNosObj;
					orderNos.addAll(posBillNos);
				}
				// 当前勾选网点中心收款的订单编号集合
				params.put("orderNos", orderNos);
				if (sendpiecesfee.get("collectDate") != null) {
					params.put("collectDate", DateUtil.parseISODate((String) sendpiecesfee.get("collectDate")));
				}
				Object collector = sendpiecesfee.get("collector");
				if (collector != null) {
					int collectorId = Integer.valueOf(collector.toString());
					params.put("collector", collectorId);
				}
				// 当用户进行收款登记时 收款状态改为已收 collectstate: 0-未登记；1-派件已收；2-网点已返；3-中心已收；
				params.put("collectState", 3);

				// 得到登录用户的信息
				params.put("tenantId", tenantId);
				params.put("branchCode", userSession.getBranchCode());
				params.put("updateTime", currTime);
				params.put("updateUser", userId);
				params.put("dispatchBranch", sendpiecesfee.get("dispatchBranch"));
				params.put("center", userSession.getSettlementCenter());
				// 代收货款
				Object allAmountObj = sendpiecesfee.get("allAmount");
				if (allAmountObj != null) {
					params.put("paymentGoods", allAmountObj);
				}
				paramslist.add(params);
			}
		}

		boolean save = goodsPayMentAccountService.updateCenterReceive(paramslist);
		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}

	/**
	 * 货款查询---查询
	 *
	 * @param entity
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/findallpayment", method = RequestMethod.POST)
	public DynamicExchangeEntity findAllPayment(@RequestBody DynamicExchangeEntity entity) {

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

		String billNos = (String) simpleCriteria.get("orderNos");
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
		} else {

			if (simpleCriteria.get("innerCode") != null) {
				String innerCode = (String) simpleCriteria.get("innerCode");
				param.put("innerCode", innerCode);
			}
			if (simpleCriteria.get("dispatchBranch") != null) {
				String dispatchBranch = (String) simpleCriteria.get("dispatchBranch");
				param.put("dispatchBranch", dispatchBranch);
			}

			if (simpleCriteria.get("senderCustomer") != null) {
				String senderCustomer = (String) simpleCriteria.get("senderCustomer");
				param.put("senderCustomer", senderCustomer);
			}

			if (simpleCriteria.get("etdType") != null) {
				Integer etdType = (Integer) simpleCriteria.get("etdType");
				param.put("etdType", etdType);
			}
			List<String> etds = (List<String>) simpleCriteria.get("etd");
			if (etds != null && etds.size() > 1) {
				param.put("startTime", DateUtil.parseISODate(etds.get(0)));
				param.put("endTime", DateUtil.parseISODate(etds.get(1)));
			}

			allBillNos = new ArrayList<String>();
			param.put("orderNos", allBillNos);

		}

		List<IDynamicEntity> orderList = goodsPayMentAccountService.findAllPayment(param);
		reEntity.setMain(orderList);
		return reEntity;
	}

	/**
	 * 返回成功后的提示信息
	 *
	 * @return java.util.Map
	 */
	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("d0000"), MessageHelper.getMessage("d0001"));
		return success;
	}
}
