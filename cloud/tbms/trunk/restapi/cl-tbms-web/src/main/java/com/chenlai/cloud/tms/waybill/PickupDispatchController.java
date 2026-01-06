/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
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

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.pdascan.ITtPdaBillScanService;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;

/**
 * 接货派车控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping("/pickupdispatch")
public class PickupDispatchController {

	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(PickupDispatchController.class);

	// 扫描类型为02，接货扫描类型
	public static final String scanType = "02";

	@Autowired
	private IPickupDispatchService pickupDispatchService;

	@Autowired
	private IPickupDispatchDetailService pickupDispatchDetailService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private ITtPdaBillScanService ttPdaBillScanService;

	/**
	 * 接货派车查询
	 *
	 * @param condition
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querydispatch", method = RequestMethod.POST)
	public StaticExchangeEntity<PickupDispatch> querydispatch(@RequestBody StaticExchangeEntity<PickupDispatch> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		PickupDispatch queryDispatch = new PickupDispatch();
		queryDispatch.setTenantId(userSession.getTenantId());// 设置租户ID

		// 验证数据
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			if (map.get("dispatchNo") != null) {
				String dispatchNos = (String) map.get("dispatchNo");
				// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
				if (StringUtils.isNotBlank(dispatchNos)) {
					String dispatchNosArr[] = dispatchNos.split("\n");
					List<String> conditionDispatchNo = new ArrayList<String>();
					for (String dispatchno : dispatchNosArr) {
						// 判断List集合中是否存再重复
						if (conditionDispatchNo.contains(dispatchno)) {
							continue;
						}
						conditionDispatchNo.add(dispatchno);
					}
					queryDispatch.setDispatchNos(conditionDispatchNo);
				}
			}

			// 填充网点编号
			queryDispatch.setBranchCode((String) map.get("branchCode"));

			if (map.get("departureTime") != null) {
				// 1:出车时间, 2:返回时间
				String queryTimeType = (String) map.get("queryTimeType");

				List<String> ct = (List<String>) map.get("departureTime");
				String startTime = ct.get(0);
				queryDispatch.setDepartureStartTime(DateUtil.parseISODate(startTime));

				if (queryTimeType != null && "2".equals(queryTimeType)) {
					queryDispatch.setReturntStartTime(queryDispatch.getDepartureStartTime());
					queryDispatch.setDepartureStartTime(null);
				}

				if (ct.size() > 1) {
					String endTime = ct.get(1);
					queryDispatch.setDepartureEndTime(DateUtil.parseISODate(endTime));
					if (queryTimeType != null && "2".equals(queryTimeType)) {
						queryDispatch.setReturntEndTime(queryDispatch.getDepartureEndTime());
						queryDispatch.setDepartureEndTime(null);
					}
				}
			}

			if (map.get("vehicleNo") != null) {
				queryDispatch.setVehicleNo((String) map.get("vehicleNo"));
			}

			if (map.get("bindOrderState") != null) {
				queryDispatch.setBindOrderState(Integer.parseInt((String) map.get("bindOrderState")));
			}
		}

		List<PickupDispatch> rows = pickupDispatchService.findPickupDispatch(queryDispatch);
		StaticExchangeEntity<PickupDispatch> datas = new StaticExchangeEntity<PickupDispatch>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 根据出车编号查询运单信息
	 *
	 * @param dispatchNo 出车编号
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/querydispatchno", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> querydispatchno(String dispatchNo) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		PickupDispatchDetail pickupDispatchDetail = new PickupDispatchDetail();
		pickupDispatchDetail.setTenantId(userSession.getTenantId());// 设置租户ID

		// 传入出车编号
		if (dispatchNo != null) {
			pickupDispatchDetail.setDispatchNo(dispatchNo);
		}

		List<WayBill> rows = pickupDispatchDetailService.findDispatchNo(pickupDispatchDetail);

		StaticExchangeEntity<WayBill> datas = new StaticExchangeEntity<WayBill>();
		datas.setMain(rows);

		return datas;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		try {
			// 调用业务层方法保存数据
			boolean result = pickupDispatchService.insert(tenantId, branchCode, userId, entity);
			if (result) {
				entity.setErrorMessage(MessageHelper.getMessage("t1008"));
			} else {
				entity.setErrorCode("t1009");
				entity.setErrorMessage(MessageHelper.getMessage("t1009"));
			}
		} catch (Exception e) {
			logger.error("保存派车信息出错：" + e);

			entity.setErrorCode("t1009");
			entity.setErrorMessage(MessageHelper.getMessage("t1009"));
		}

		return entity;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public DynamicExchangeEntity update(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		try {
			// 调用业务层方法保存数据
			boolean result = pickupDispatchService.update(tenantId, branchCode, userId, entity);
			if (result) {
				entity.setErrorMessage(MessageHelper.getMessage("t1008"));
			} else {
				entity.setErrorCode("t1009");
				entity.setErrorMessage(MessageHelper.getMessage("t1009"));
			}
		} catch (Exception e) {
			logger.error("保存派车信息出错：" + e);

			entity.setErrorCode("t1009");
			entity.setErrorMessage(MessageHelper.getMessage("t1009"));
		}

		return entity;
	}

	@RequestMapping(value = "/load", method = RequestMethod.POST)
	public DynamicExchangeEntity load(String dispatchno) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		try {
			return pickupDispatchService.query(tenantId, dispatchno, branchCode);
		} catch (Exception e) {
			logger.error("查询派车信息出错：" + e.getMessage());

			DynamicExchangeEntity entity = new DynamicExchangeEntity();
			entity.setErrorCode("t1011");
			entity.setErrorMessage(MessageHelper.getMessage("t1011"));
			return entity;
		}
	}

	/**
	 * 获取出车编号
	 *
	 * @return 出车编号
	 */
	@RequestMapping(value = "/get", method = RequestMethod.POST)
	public String getDispatchNo() {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 依据单号规则，产生派车编号
		/** modify by jerry.chen date:2015/5/13 **/
		String dispatchNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", branchCode);
			dynamicEntity.setValue("systemDate", new Date());
			dispatchNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "wb_pickupdispatch", "dispatchno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}

		return dispatchNo;
	}

	/**
	 * PDA数据导入
	 *
	 * @param request
	 * @param truckNo -车辆编号
	 * @return
	 */
	@RequestMapping(value = "/pdaimport", method = RequestMethod.POST)
	public DynamicExchangeEntity queryPdaData(HttpServletRequest request, @RequestBody Map<String, Object> condition) throws SQLException {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 验证数据
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		Object truckNoStr = condition.get("truckNo");
		if (truckNoStr == null) {
			result.setMain(null);
			return result;
		}
		String truckNo = truckNoStr.toString();
		// 去扫描表里取扫描数据
		List<TtPdaBillScan> transitBills = ttPdaBillScanService.findBillScanByCondition(tenantId, branchCode, truckNo, scanType);
		if (CollectionUtils.isEmpty(transitBills)) {
			return null;// 为空就返回
		}

		// 去除重复扫描的单号
		Map<String, Object> orderNos = new HashMap<String, Object>();
		for (int i = 0; i < transitBills.size(); i++) {
			String order = transitBills.get(i).getOrderNo();
			if (orderNos.containsKey(order)) {
				transitBills.remove(i);
				i = i - 1;
			} else {
				orderNos.put(order, "0");
			}
		}

		result.setExtraInfo(orderNos);
		return result;
	}
}
