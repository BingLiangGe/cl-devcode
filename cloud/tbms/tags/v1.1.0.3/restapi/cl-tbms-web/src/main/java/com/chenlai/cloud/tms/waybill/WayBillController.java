/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.customer.entity.Customer;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 运单信息控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping(value = "/waybill")
public class WayBillController {

	private static Logger logger = LoggerFactory.getLogger(WayBillController.class);

	@Autowired
	private IOrderImportSetService orderImportSetService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 运单信息查询
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> query(@RequestBody StaticExchangeEntity<WayBill> condition, HttpServletRequest request)
			throws ParseException {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 用于填充运单的查询参数
		WayBill queryWayBill = new WayBill();
		queryWayBill.setTenantId(sessionUser.getTenantId());

		// 用于填充库存的查询参数
		Stock stock = new Stock();
		stock.setTenantId(sessionUser.getTenantId());

		// 验证数据
		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			if (map.get("wayBillNo") != null) {
				// 运单编号
				String wayBillNos = (String) map.get("wayBillNo");

				String arrays[] = wayBillNos.split("\n");
				List<String> conditionWaybillNo = new ArrayList<String>();
				for (String waybillno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionWaybillNo.contains(waybillno)) {
						continue;
					}
					if (StringUtils.isNotEmpty(waybillno)) {
						conditionWaybillNo.add(waybillno.trim());
					}
				}
				queryWayBill.setWayBillNos(conditionWaybillNo);
				queryWayBill.setBranchCode(sessionUser.getBranchCode());
			} else {
				if (map.get("createTime") != null) {
					List<String> createTimes = (List<String>) map.get("createTime");
					String startTime = createTimes.get(0);
					queryWayBill.setStartTime(DateUtil.parseISODate(startTime));
					if (createTimes.size() > 1) {
						String endTime = createTimes.get(1);
						queryWayBill.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
				queryWayBill.setReceiverDestination((String) map.get("receiverDestination"));
				if (map.get("senderBranch") == null) {
					queryWayBill.setBranchCode(sessionUser.getBranchCode());
				} else {
					queryWayBill.setBranchCode((String) map.get("senderBranch"));
				}
				queryWayBill.setSenderBranch((String) map.get("senderBranch"));
				queryWayBill.setReceiverBranch((String) map.get("receiverBranch"));
				queryWayBill.setSenderCustomer((String) map.get("senderCustomer"));
				queryWayBill.setSenderTel((String) map.get("senderTel"));
				queryWayBill.setReceiverCustomer((String) map.get("receiverCustomer"));
				queryWayBill.setReceiverTel((String) map.get("receiverTel"));
				if (map.get("state") != null) {
					queryWayBill.setState((Integer) map.get("state"));
				}
				if (map.get("auditState") != null) {
					queryWayBill.setAuditState((Integer) map.get("auditState"));
				}
				if (map.get("prepaidAuditState") != null) {
					queryWayBill.setPrepaidAuditState((Integer) map.get("prepaidAuditState"));
				}
				if (map.get("collectAuditState") != null) {
					queryWayBill.setCollectAuditState((Integer) map.get("collectAuditState"));
				}
				if (map.get("prepaidPaymethod") != null) {
					queryWayBill.setPrepaidPaymethod((Integer) map.get("prepaidPaymethod"));
				}
			}
		}

		List<WayBill> rows = wayBillService.findWayBill(queryWayBill, stock);
		StaticExchangeEntity<WayBill> datas = new StaticExchangeEntity<WayBill>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 保存运单信息及客户信息
	 *
	 * @param request
	 * @param entity 运单的动态实体类信息
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) {
		try {
			// 错误码
			entity.setErrorCode("t1001");
			entity.setErrorMessage(MessageHelper.getMessage("t1001"));

			// 得到登录用户的信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			Integer tenantId = sessionUser.getTenantId();
			Integer userId = sessionUser.getUserId();
			String branchCode = sessionUser.getBranchCode();

			// sendSms 0:不发送提货密码 1:发送提货密码
			String sendSms = "0";
			Integer warnstatus = 0;
			if (entity.getExtraInfo() != null) {
				sendSms = String.valueOf(entity.getExtraInfo().get("sendsms"));
				warnstatus = (Integer) (entity.getExtraInfo().get("warnstatus"));
			}

			// 业务对象编码
			String wayBillCode = "wb_waybill";
			String goodsCode = "wb_waybillgoods";
			String feeCode = "wb_waybillfee";
			String childBillCode = "wb_waybillchildbills";
			String customerCode = "pub_customer";

			// 保存运单信息
			boolean result = wayBillService.saveWayBill(tenantId, userId, branchCode, wayBillCode, goodsCode, feeCode, childBillCode, customerCode,
					sendSms, entity, warnstatus);
			if (result) {
				entity.setErrorCode(null);
				entity.setErrorMessage(MessageHelper.getMessage("t1000"));
			}
		} catch (CLException e) {
			e.printStackTrace();
			logger.error("保存运单信息出错:", e);

			entity.setErrorCode(e.getCode());
			entity.setErrorMessage(e.getMessage());
		} catch (SQLException e) {
			e.printStackTrace();
			logger.error("保存运单信息出错:", e);
		}

		return entity;
	}

	/**
	 * 保存寄件客户及收件客户信息
	 *
	 * @param request
	 * @param confirm 0未确认 1已确认
	 * @return
	 */
	@RequestMapping(value = "/savecustomer", method = RequestMethod.POST)
	public DynamicExchangeEntity saveCustomer(HttpServletRequest request, Integer confirm, String customerName, String contactor, String contactTel,
			String receiptProvince, String receiptCity, String receiptPlace) {
		// 动态实体类对象
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		try {
			// 错误码
			entity.setErrorCode("t1019");
			entity.setErrorMessage(MessageHelper.getMessage("t1019"));

			// 得到登录用户的信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			Integer tenantId = sessionUser.getTenantId();
			String branchCode = sessionUser.getBranchCode();

			// 前台传入参数
			Customer customer = new Customer();
			customer.setCustomerName(customerName);
			customer.setContactor(contactor);
			customer.setContactTel(contactTel);
			customer.setReceiptProvince(receiptProvince);
			customer.setReceiptCity(receiptCity);
			customer.setReceiptPlace(receiptPlace);

			// 业务对象编码
			String customerCode = "pub_customer";
			boolean result = wayBillService.saveCustom(tenantId, branchCode, customerCode, confirm, customer);
			if (result) {
				entity.setErrorCode(null);
				entity.setErrorMessage(MessageHelper.getMessage("t1018"));
			}
		} catch (CLException e) {
			e.printStackTrace();
			logger.error("保存客户信息出错:", e);

			entity.setErrorCode(e.getCode());
			entity.setErrorMessage(e.getMessage());
		} catch (SQLException e) {
			e.printStackTrace();
			logger.error("保存客户信息出错:", e);
		}

		return entity;
	}

	@RequestMapping(value = "/load", method = RequestMethod.POST)
	public DynamicExchangeEntity load(HttpServletRequest request, String waybillbocode, String detailbocode, String feebocode, String waybillno) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();

		// 返回的结果集
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		try {
			entity = wayBillService.findWayBill(tenantId, waybillno, waybillbocode, detailbocode, feebocode);
			// 错误码
			entity.setErrorMessage(MessageHelper.getMessage("t1002"));
		} catch (SQLException e) {
			e.printStackTrace();
			// 错误码
			entity.setErrorCode("t1003");
			entity.setErrorMessage(MessageHelper.getMessage("t1003"));
		}

		return entity;
	}

	/**
	 * 查找项目属性
	 *
	 * @param request
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/queryset", method = RequestMethod.POST)
	public DynamicExchangeEntity query(HttpServletRequest request) throws SQLException {

		int businessType = 3;
		String boCode = "wb_waybill";
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();
		String userId = String.valueOf(sessionUser.getUserId());

		List<IDynamicEntity> bizConfigEntity = wayBillService.findBizConfig(tenantId, businessType, boCode);
		List<IDynamicEntity> bizConfigEntityCopy = new ArrayList<IDynamicEntity>();
		for (int i = 0, len = bizConfigEntity.size(); i < len; i++) {
			bizConfigEntityCopy.add(null);
		}
		Collections.copy(bizConfigEntityCopy, bizConfigEntity);
		for (Map<String, Object> bizentity : bizConfigEntityCopy) {
			if (bizentity.get("fieldCode").equals("otherFee") || bizentity.get("fieldCode").equals("waybillFee")
					|| bizentity.get("fieldCode").equals("totalAmount") || bizentity.get("fieldCode").equals("totalFreight")
					|| bizentity.get("fieldCode").equals("totalGoodsValue") || bizentity.get("fieldCode").equals("totalQuantity")
					|| bizentity.get("fieldCode").equals("totalVolume") || bizentity.get("fieldCode").equals("totalWeight")
					|| bizentity.get("fieldCode").equals("prepaidAmount") || bizentity.get("fieldCode").equals("backPaidAmount")
					|| bizentity.get("fieldCode").equals("state")) {
				bizConfigEntity.remove(bizentity);
			}
		}
		List<IDynamicEntity> WayBillSetlist = wayBillService.findWayBillSet(tenantId, userId);
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		List<IDynamicEntity> bizConfig = new ArrayList<IDynamicEntity>();
		if (!WayBillSetlist.isEmpty()) {
			for (Map<String, Object> bizentity : bizConfigEntity) {
				DynamicEntity entity = new DynamicEntity();
				Integer configId = (Integer) bizentity.get("configId");
				for (Map<String, Object> entitySet : WayBillSetlist) {
					Integer id = (Integer) entitySet.get("configId");
					if (configId.equals(id)) {
						bizentity.put("trackable", entitySet.get("trackable"));
						bizentity.put("navigational", entitySet.get("navigational"));
					}
					entity.putAll(bizentity);
				}
				Object fieldName = bizentity.get("fieldName");
				if (fieldName != null) {
					bizConfig.add(entity);
				}
			}
			reEntity.setMain(bizConfig);

		} else {
			reEntity.setMain(bizConfigEntity);
		}
		return reEntity;
	}

	/**
	 * 保存项目属性
	 *
	 * @param request
	 * @param
	 * @return DynamicExchangeEntity
	 */

	@RequestMapping(value = "/saveset", method = RequestMethod.POST)
	public DynamicExchangeEntity saveSet(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		// 获得用户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();
		String userId = String.valueOf(sessionUser.getUserId());
		int ownerType = 1;// 目前把设置信息之关联到用户

		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		int change = 0;

		if (entity.getMain() != null) {
			@SuppressWarnings("unchecked")
			List<DynamicEntity> setentityList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> setentity : setentityList) {
				Map<String, Object> params = new HashMap<String, Object>();
				Object configId = setentity.get("configId");
				if (configId != null) {
					int configid = Integer.valueOf(configId.toString());
					params.put("configId", configid);
				}
				Object trackable = setentity.get("trackable");
				if (trackable != null) {
					int trackAble = Integer.valueOf(trackable.toString());
					params.put("trackable", trackAble);
					change++;
				} else {
					int trackAble = 0;
					params.put("trackable", trackAble);
				}
				Object navigational = setentity.get("navigational");
				if (navigational != null) {
					int navigaTional = Integer.valueOf(navigational.toString());
					params.put("navigational", navigaTional);
					change++;
				} else {
					int navigaTional = 0;
					params.put("navigaTional", navigaTional);
				}

				params.put("tenantId", tenantId);
				params.put("userId", userId);
				params.put("ownerType", ownerType);

				paramslist.add(params);
			}
			if (change > 0) {
				wayBillService.savewayBillSet(tenantId, userId, paramslist);
			}

		}
		return entity;
	}

	/**
	 * PDA签收扫描接口
	 *
	 * @param exchangeEntity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public DynamicExchangeEntity find(@RequestBody DynamicExchangeEntity exchangeEntity, HttpServletRequest request) {
		// 取得客户端类型 B:浏览器 M:其它终端
		String clientType = "B";
		String token = null;
		String waybillNo = null;
		if (exchangeEntity.getExtraInfo() != null) {
			clientType = (String) exchangeEntity.getExtraInfo().get("clientType");
			token = (String) exchangeEntity.getExtraInfo().get("token");
			waybillNo = (String) exchangeEntity.getExtraInfo().get("waybillNo");
		}

		// 读取会话信息
		SessionUser sessionUser = null;
		if ("B".equalsIgnoreCase(clientType)) {
			sessionUser = RedisCacheUtils.getUser(request);
		} else {
			sessionUser = RedisCacheUtils.getUser(token);
		}

		List<WayBill> rows = wayBillService.findWayBill(sessionUser.getTenantId(), waybillNo);
		if (rows != null && rows.size() > 0) {
			WayBill wayBill = rows.get(0);
			exchangeEntity.getExtraInfo().put("collectamount", wayBill.getCollectAmount());
			exchangeEntity.getExtraInfo().put("goodspayment", wayBill.getGoodsPayment());
			exchangeEntity.getExtraInfo().put("backbillno", wayBill.getBackBillNo());
			exchangeEntity.getExtraInfo().put("backbillremark", wayBill.getBackBillRemark());
			exchangeEntity.setErrorCode("t1002");
			exchangeEntity.setErrorMessage(MessageHelper.getMessage("t1002"));
		} else {
			exchangeEntity.setErrorCode("t1004");
			exchangeEntity.setErrorMessage(MessageHelper.getMessage("t1004"));
		}

		return exchangeEntity;
	}
}
