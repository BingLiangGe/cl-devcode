/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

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

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 问题件登记控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping("/troublepackage")
public class TroublePackageController {

	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(PickupDispatchController.class);

	@Autowired
	private ITroublePackageService troublePackageService;

	@Autowired
	private ITroublePackageReplyService troublePackageReplyService;

	@Autowired
	private IWayBillService wayBillService;

	/**
	 * 问题件登记查询
	 *
	 * @param request
	 * @param condition
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querytrouble", method = RequestMethod.POST)
	public StaticExchangeEntity<TroublePackage> querytrouble(@RequestBody StaticExchangeEntity<TroublePackage> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();

		TroublePackage queryTroublePackage = new TroublePackage();
		queryTroublePackage.setTenantId(tenantId);// 设置租户ID
		queryTroublePackage.setReceiveBranchCode(branchCode);

		// 验证数据
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			if (map.get("wayBillNo") != null) {
				String wayBillNos = (String) map.get("wayBillNo");
				// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
				if (StringUtils.isNotBlank(wayBillNos)) {
					String wayBillNosArr[] = wayBillNos.split("\n");
					List<String> conditionWaybillNo = new ArrayList<String>();
					for (String waybillno : wayBillNosArr) {
						// 判断List集合中是否存再重复
						if (conditionWaybillNo.contains(waybillno)) {
							continue;
						}
						conditionWaybillNo.add(waybillno);
					}
					queryTroublePackage.setWayBillNos(conditionWaybillNo);
					queryTroublePackage.setInnerCode(innerCode);
				}
			}

			String tid = (String) map.get("troublePackageId");
			if (StringUtils.isNotBlank(tid)) {
				queryTroublePackage.setTroublePackageId(Integer.valueOf(tid));
			}

			if (map.get("queryType") != null) {
				queryTroublePackage.setQueryType((Integer) map.get("queryType"));// queryType 为1，则为问题件处理页面过来的查询
			}

			if (map.get("state") != null) {
				queryTroublePackage.setState(Integer.parseInt((String) map.get("state")));
			}
			if (map.get("senderCustomer") != null) {
				queryTroublePackage.setSenderCustomer((String) map.get("senderCustomer"));
			}
			if (map.get("troubleTypeId") != null) {
				queryTroublePackage.setTroubleTypeId(Integer.parseInt((String) map.get("troubleTypeId")));
			}
			if (map.get("bookTime") != null) {
				List<String> ct = (List<String>) map.get("bookTime");
				String startTime = ct.get(0);
				queryTroublePackage.setStartTime(DateUtil.parseISODate(startTime));
				if (ct.size() > 1) {
					String endTime = ct.get(1);
					queryTroublePackage.setEndTime(DateUtil.parseISODate(endTime));
				}
			}
			if (map.get("bookBranchCode") != null) {
				queryTroublePackage.setBookBranchCode((String) map.get("bookBranchCode"));
			} else {
				queryTroublePackage.setInnerCode(innerCode);
			}
			if (map.get("booker") != null) {
				queryTroublePackage.setBooker((Integer) map.get("booker"));
			}
			if (map.get("replyBranchCode") != null) {
				queryTroublePackage.setReplyBranchCode((String) map.get("replyBranchCode"));
			}
			if (map.get("replyer") != null) {
				queryTroublePackage.setReplyer((Integer) map.get("replyer"));
			}
			if (map.get("receiveBranchCode") != null) {
				queryTroublePackage.setReceiveBranchCode((String) map.get("receiveBranchCode"));
			}
		}
		List<TroublePackage> rows = troublePackageService.findTroublePackage(queryTroublePackage);
		StaticExchangeEntity<TroublePackage> datas = new StaticExchangeEntity<TroublePackage>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 问题件登记的增、删、改
	 *
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<TroublePackage> save(@RequestBody StaticExchangeEntity<TroublePackage> entities) throws Exception {
		List<TroublePackage> troublePackage = entities.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		boolean wayBillIsExist = true;

		for (TroublePackage trouble : troublePackage) {
			if (!troublePackageService.existsWayBill(userSession.getTenantId(), trouble.getWayBillNo())) {
				entities.setErrorCode("t1004");
				entities.setErrorMessage(MessageHelper.getMessage("t1004"));
				wayBillIsExist = false;

			}
		}

		if (wayBillIsExist) {
			boolean result = troublePackageService.save(troublePackage, userSession);
			if (!result) {
				// t5001=问题件保存失败！
				entities.setErrorCode("t5001");
				entities.setErrorMessage(MessageHelper.getMessage("t5001"));
			} else {
				entities.setErrorMessage(MessageHelper.getMessage("t5002"));
			}
		}

		return entities;
	}

	/**
	 * 根据问题件ID查询问题件回复
	 *
	 * @param troublepackageid 问题件ID
	 * @throws Exception
	 */
	@RequestMapping(value = "/queryreply", method = RequestMethod.POST)
	public StaticExchangeEntity<TroublePackageReply> queryreply(Integer troublepackageid,
			@RequestBody StaticExchangeEntity<TroublePackageReply> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		TroublePackageReply queryTroublePackageReply = new TroublePackageReply();
		queryTroublePackageReply.setTenantId(tenantId);// 设置租户ID

		if (troublepackageid != null) {
			queryTroublePackageReply.setTroublePackageId(troublepackageid);
		}

		List<TroublePackageReply> rows = troublePackageReplyService.findByTroublePackageId(queryTroublePackageReply);
		StaticExchangeEntity<TroublePackageReply> datas = new StaticExchangeEntity<TroublePackageReply>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 回复内容查询
	 *
	 * @param troublepackageid 问题件ID
	 * @throws Exception
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<TroublePackageReply> query(Integer troublepackageid, @RequestBody StaticExchangeEntity<TroublePackageReply> condition)
			throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		TroublePackageReply queryTroublePackageReply = new TroublePackageReply();
		queryTroublePackageReply.setTenantId(tenantId);// 设置租户ID

		if (troublepackageid != null) {
			queryTroublePackageReply.setTroublePackageId(troublepackageid);
		}

		List<TroublePackageReply> rows = troublePackageReplyService.findTroublePackageReply(queryTroublePackageReply, tenantId, userId, branchCode);
		StaticExchangeEntity<TroublePackageReply> datas = new StaticExchangeEntity<TroublePackageReply>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 新增问题件回复信息
	 *
	 * @param entities
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/insertreply", method = RequestMethod.POST)
	public StaticExchangeEntity<TroublePackageReply> insertreply(@RequestBody StaticExchangeEntity<TroublePackageReply> entity) throws Exception {
		List<TroublePackageReply> troublePackageReply = entity.getMain();
		boolean result = troublePackageReplyService.save(troublePackageReply);
		if (!result) {
			// t5000=回复保存失败！
			entity.setErrorCode("t5000");
			entity.setErrorMessage(MessageHelper.getMessage("t5000"));
		}
		return entity;
	}

	@RequestMapping(value = "/querywaybill", method = RequestMethod.POST)
	public DynamicExchangeEntity querywaybill(String wayBillNo) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		WayBill queryWayBill = new WayBill();
		queryWayBill.setTenantId(tenantId);// 设置租户ID

		try {
			return wayBillService.findWayBill(tenantId, wayBillNo, "wb_waybill", "wb_waybillgoods", "wb_waybillfee");
		} catch (Exception e) {
			logger.error("查询运单信息出错：" + e.getMessage());

			DynamicExchangeEntity entity = new DynamicExchangeEntity();
			entity.setErrorCode("t1003");
			entity.setErrorMessage(MessageHelper.getMessage("t1003"));
			return entity;
		}
	}
}
