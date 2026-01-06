/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.signbill;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.accountsheet.service.IAccountSheetService;
import com.chenlai.cloud.dms.collectionfee.GoodsPaymentCollect.SignStatus;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.order.entity.Order.OrderState;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.dms.signbill.service.ISignBillService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 订单货物控制层
 *
 * @author Infi.wang
 */
@RestController
@RequestMapping("/signbill")
public class SignBillController {
	private static Logger logger = LoggerFactory.getLogger(SignBillController.class);

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 
	 * 查询签收数据
	 *
	 * @param condition 查询条件
	 * @return 返回签收数据
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity querySignBill(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d1050");
			condition.setErrorMessage(MessageHelper.getMessage("d1050"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		List<String> orderNos = null;
		Integer senderCustomerId = null;
		String siteCode = null;
		Integer signExplanationId = null;
		Date signStartTime = null;
		Date signEndTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object orderNosObj = simpleCriteMap.get("orderNo");
		if (!StringUtils.isEmpty(orderNosObj)) {
			orderNos = new ArrayList<String>();
			String[] orderNosArray = ((String) orderNosObj).split("\n");
			for (int i = 0, count = orderNosArray.length; i < count; i++) {
				orderNos.add(orderNosArray[i].trim());
			}
		}
		Object senderCustomerIdObj = simpleCriteMap.get("customerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}
		siteCode = (String) simpleCriteMap.get("siteCode");

		Object signExplanationIdObj = simpleCriteMap.get("signExplanationId");
		if (signExplanationIdObj != null) {
			signExplanationId = NumberUtils.toInt(signExplanationIdObj.toString());
		}

		Object signTimeObj = simpleCriteMap.get("createDate");
		if (signTimeObj != null) {
			List<String> signTimes = (List<String>) signTimeObj;
			if (signTimes != null && signTimes.size() > 0) {
				signStartTime = DateUtil.parseISODate(signTimes.get(0));
				if (signTimes.size() > 1) {
					signEndTime = DateUtil.parseISODate(signTimes.get(1));
				}
			}
		}

		// 3. 查询用户网点及其子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);

		// 4. 查询签收数据
		List<SignBill> signBills = signBillService.findSignBills(tenantId, orderNos, senderCustomerId, siteCode, signExplanationId, signStartTime,
				signEndTime, branchCodes);
		condition.setMain(signBills);
		return condition;
	}

	/**
	 * 
	 * 新增签收数据
	 *
	 * @param entity 签收数据
	 * @return 保存结果
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveSignBill(@RequestBody DynamicExchangeEntity entity) {
		if (entity == null || entity.getMain() == null) {
			entity.setErrorCode("d1051");
			entity.setErrorMessage(MessageHelper.getMessage("d1051"));
			return entity;
		}
		UserSession user = UserSessionContext.getSessionContext();
		Integer tenantId = user.getTenantId();
		String branchCode = user.getBranchCode();

		List<SignBill> signBillList = new ArrayList<SignBill>();

		List<? extends IDynamicEntity> signBills = entity.getMain();
		Date operationDate = new Date();
		for (int i = 0, count = signBills.size(); i < count; i++) {
			// 1. 设置签收表数据
			Map<String, Object> signMap = signBills.get(i);
			String createDateStr = (String) signMap.get("createDate");
			Date createDate = DateUtil.parseISODate(createDateStr);
			Object orderNoObj = signMap.get("orderNo");
			String orderNo = "";
			if (orderNoObj != null) {
				orderNo = String.valueOf(orderNoObj);
			}
			Integer signExplanationId = null;
			Object signExplanationIdObj = signMap.get("signExplanationId");
			if (signExplanationIdObj != null) {
				signExplanationId = NumberUtils.toInt(signExplanationIdObj.toString());
			}

			// 2. 设置签收对象
			SignBill signBill = new SignBill();
			signBill.setTenantId(tenantId);
			signBill.setOrderNo(orderNo);

			Object signNameObj = signMap.get("signName");
			String signName = null;
			if (signNameObj != null) {
				signName = String.valueOf(signNameObj);
			}
			signBill.setSignName(signName);
			signBill.setSignExplanationId(signExplanationId);

			Object signExplanationObj = signMap.get("signExplanation");
			String signExplanation = null;
			if (signExplanationObj != null) {
				signExplanation = String.valueOf(signExplanationObj);
			}
			signBill.setSignExplanation(signExplanation);
			signBill.setSignDate(createDate);

			Object siteCodeObj = signMap.get("siteCode");
			String siteCode = null;
			if (siteCodeObj != null) {
				siteCode = String.valueOf(siteCodeObj);
			}
			signBill.setSiteCode(siteCode);

			Object staffCodeObj = signMap.get("staffCode");
			String staffCode = null;
			if (staffCodeObj != null) {
				staffCode = String.valueOf(staffCodeObj);
				signBill.setStaffCode(staffCode);
			}else {
				signBill.setStaffCode(user.getUserCode());
			}		

			Object commentsObj = signMap.get("comments");
			String comments = null;
			if (commentsObj != null) {
				comments = String.valueOf(commentsObj);
			}
			signBill.setComments(comments);

			Object photographObj = signMap.get("photograph");
			String photograph = null;
			if (photographObj != null) {
				photograph = String.valueOf(photographObj);
			}
			signBill.setPhotograph(photograph);

			signBill.setOperationDate(operationDate);
			// 3.设置订单更新数据
			signBillList.add(signBill);

		}
		signBillService.batchSaveSignbill(signBillList);

		entity.setInfo(MessageHelper.getMessage("d1052"));

		if (signBillList != null && !signBillList.isEmpty()) {
			Integer state = OrderState.PLACESIGN.getValue();
			// 签收时间状态批量更新 2015-10-10 hardy.cui
			// 1. 更新订单表签收时间签收人
			orderService.batchUpdateState(tenantId, state, signBillList);

			Integer signStatus = SignStatus.SIGNED.getValue();
			// 2. 更新货款登记表的签收状态
			goodsPayMentCollectService.batchUpdateSignStatus(tenantId, signBillList, signStatus);

			// 3. 更新对账表中的签收状态
			accountSheetService.batchUpdateSign(tenantId, signStatus, branchCode, signBillList);
		}
		return entity;
	}

	/**
	 * 
	 * 新增签收数据
	 *
	 * @param entity 签收数据
	 * @return 保存结果
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public StaticExchangeEntity deleteSignBill(@RequestBody Map<String, Object> condition) {
		StaticExchangeEntity entity = new StaticExchangeEntity();
		if (condition == null) {
			entity.setErrorCode("d1051");
			entity.setErrorMessage(MessageHelper.getMessage("d1051"));
			return entity;
		}
		UserSession user = UserSessionContext.getSessionContext();
		Integer tenantId = user.getTenantId();
		String branchCode = user.getBranchCode();
		String orderNo = (String) condition.get("orderNo");
		Integer signBillId = (Integer) condition.get("signBillId");
		try {
			// 1. 删除签收表中的数据
			signBillService.deleteSignBill(signBillId);

			// 2. 修改对账表中的签收状态
			Integer signStatus = SignStatus.UNSIGNED.getValue();
			goodsPayMentCollectService.updateSignStatus(tenantId, orderNo, signStatus);

			// 4. 更新对账表中的签收状态
			Date signTime = new Date();
			accountSheetService.updateSign(tenantId, orderNo, signStatus, branchCode, signTime);

			entity.setErrorCode("d1054");
			entity.setErrorMessage(MessageHelper.getMessage("d1054"));
		} catch (Exception e) {
			entity.setErrorCode("d1055");
			entity.setErrorMessage(MessageHelper.getMessage("d1055"));
			logger.error(MessageHelper.getMessage("d1055"), e);
		}
		return entity;
	}

	/**
	 * 
	 * 查询订单编号列表
	 *
	 * @param condition 查询条件
	 * @author infi.wang
	 * @return 订单编号列表
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/ordernos/find", method = RequestMethod.POST)
	public StaticExchangeEntity findOrderNos(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d0100");
			condition.setErrorMessage(MessageHelper.getMessage("d0100"));
			return condition;
		}
		// 1. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();

		// 2. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<String> criteOrderNos = (List<String>) simpleCriteMap.get("orderNos");

		// 3. 查询订单编号列表
		List<String> orderNos = signBillService.findOrderNos(tenantId, criteOrderNos);
		// 4. 查询已经取消的订单编号
		List<String> canceledOrderNos = signBillService.findOrderNosByCanceled(tenantId, criteOrderNos);
		// 5. 设置map，返回值给前台
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("orderNos", orderNos);
		resultMap.put("canceledOrderNos", canceledOrderNos);
		condition.setExtraInfo(resultMap);
		return condition;
	}
}
