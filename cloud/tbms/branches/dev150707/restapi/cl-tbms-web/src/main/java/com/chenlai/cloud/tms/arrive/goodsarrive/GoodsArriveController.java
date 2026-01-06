/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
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

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.arrive.vehiclearrive.IVehicleArriveService;
import com.chenlai.cloud.tms.arrive.vehiclearrive.VehicleArriveDetail;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 货物到达控制器
 *
 * @author Henry.liu
 */

@RestController
@RequestMapping("/goodsarrive")
public class GoodsArriveController {

	private static Logger log = LoggerFactory.getLogger(GoodsArriveController.class);

	// 扫描类型为04，卸车扫描类型
	public static final String scanType = "04";

	@Autowired
	private IGoodsArriveService goodsArriveService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IVehicleArriveService vehicleArriveService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 *
	 * 查询到货明细
	 *
	 * @param entities - GoodsArriveDetail静态实体类
	 * @return GoodsArriveDetail静态实体类
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsArriveDetail> query(@RequestBody StaticExchangeEntity<GoodsArriveDetail> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询到货明细信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		GoodsArriveDetail goodsArriveDetail = new GoodsArriveDetail();
		Map<String, Object> criteria = entities.getSimpleCriteria();

		String stowageNos = (String) criteria.get("stowageNo");
		String vehicleNo = (String) criteria.get("vehicleNo");
		String confirmState = (String) criteria.get("confirmState");
		String truckNo = (String) criteria.get("truckNo");
		@SuppressWarnings("unchecked")
		List<String> timeList = (List<String>) criteria.get("timeQuery");
		String timeQueryType = (String) criteria.get("timeQueryType");
		Integer defaultDestBranch = (Integer) criteria.get("defaultDestBranch");

		if (log.isInfoEnabled()) {
			log.info("查询到货明细信息参数: stowageNos = " + stowageNos + " vehicleNo = " + vehicleNo + " truckNo = " + truckNo + " confirmState = "
					+ confirmState + " timeList = " + timeList + " timeQueryType = " + timeQueryType);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		goodsArriveDetail.setTenantId(userSession.getTenantId());
		goodsArriveDetail.setBranchCode(userSession.getBranchCode());

		if (StringUtils.isNotBlank(stowageNos)) {
			String stowageNosArr[] = stowageNos.split("\n");
			List<String> conditionStowageNos = new ArrayList<String>();
			for (String stowageNo : stowageNosArr) {
				if (!conditionStowageNos.contains(stowageNo)) {
					conditionStowageNos.add(stowageNo);
				}
			}
			goodsArriveDetail.setStowageNos(conditionStowageNos);
		} else {
			goodsArriveDetail.setVehicleNo(vehicleNo);
			goodsArriveDetail.setTruckNo(truckNo);
			goodsArriveDetail.setTimeType(timeQueryType);
			goodsArriveDetail.setDefaultDestBranch(defaultDestBranch != null && defaultDestBranch == 1 ? "1" : "0");
			if (StringUtils.isNotBlank(confirmState)) {
				goodsArriveDetail.setConfirmState(Integer.valueOf(confirmState));
			}
			if (timeList != null && timeList.size() > 1) {
				goodsArriveDetail.setEtdStart(DateUtil.parseISODate(timeList.get(0)));
				goodsArriveDetail.setEtdEnd(DateUtil.parseISODate(timeList.get(1)));
			}
		}

		List<GoodsArriveDetail> goodsArriveDetails = goodsArriveService.findGoodsArriveDetail(goodsArriveDetail);
		entities.setMain(goodsArriveDetails);
		return entities;
	}

	/**
	 * 到货明细确认
	 *
	 * @param entities - GoodsArriveDetail静态实体类查询条件
	 * @param request - HttpServletRequest请求对象
	 * @return GoodsArriveDetail静态实体类
	 */
	@RequestMapping(value = "/confirm", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsArriveDetail> confirmGoodsDetail(@RequestBody StaticExchangeEntity<GoodsArriveDetail> entities) {

		if (log.isInfoEnabled()) {
			log.info("到货明细确认");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		goodsArriveService.confirmGoodsArrive(entities.getMain(), userSession);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 到货确认,查询追加明细
	 *
	 * @param entities - GoodsArriveDetail静态实体类查询条件
	 * @param request - HttpServletRequest请求对象
	 * @return 动态实体类
	 */
	@RequestMapping(value = "/findappend", method = RequestMethod.POST)
	public DynamicExchangeEntity findAppendWayBill(@RequestBody DynamicExchangeEntity condition) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("到货确认,查询追加明细");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String wayBillNo = (String) condition.getSimpleCriteria().get("wayBillNo");
		return wayBillService.findWayBill(tenantId, wayBillNo, "wb_waybill", "wb_waybillgoods", "wb_waybillfee");
	}

	/**
	 * 到货确认，追加明细，检验追加的配载信息是否满足条件
	 *
	 * @param entities - GoodsArriveDetail静态实体类查询条件
	 * @param request- HttpServletRequest请求对象
	 * @return VehicleArriveDetail静态实体类
	 */
	@RequestMapping(value = "/findstowage", method = RequestMethod.POST)
	public StaticExchangeEntity<VehicleArriveDetail> findStowage(@RequestBody StaticExchangeEntity<VehicleArriveDetail> entities) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("到货确认,查找配载信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = entities.getSimpleCriteria();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		String wayBillNo = (String) criteria.get("wayBillNo");
		String stowageNo = (String) criteria.get("stowageNo");

		VehicleArriveDetail vehicleArriveDetail = new VehicleArriveDetail();
		vehicleArriveDetail.setTenantId(tenantId);
		vehicleArriveDetail.setBranchCode(userSession.getBranchCode());
		vehicleArriveDetail.setStowageNo(stowageNo);
		vehicleArriveDetail.setArrivalState(1);

		List<VehicleArriveDetail> vehicleArriveDetails = vehicleArriveService.findVehicleArriveDetail(vehicleArriveDetail);
		if (vehicleArriveDetails == null || vehicleArriveDetails.size() == 0) {
			throw new CLException("t3009");// 该配载单未作到车确认或不存在!
		}

		// 判断该配载单的发车网点是否存在该单号
		String depatureBranch = vehicleArriveDetails.get(0).getDepatureBranch();
		List<Stock> stocks = stockService.findStockByWayBillNoBranchCode(tenantId, wayBillNo, depatureBranch);

		if (stocks == null || stocks.size() == 0) {
			throw new CLException("t3010");// 该运单在发车网点不存在!
		}

		entities.setMain(vehicleArriveDetails);
		return entities;
	}

	/**
	 * 到货确认，PDA数据导入匹配
	 *
	 * @param truckNo - 车辆编号
	 * @param request - HttpServletRequest请求对象
	 * @return DynamicExchangeEntity动态实体类
	 */
	@RequestMapping(value = "/pdaimport", method = RequestMethod.POST)
	public DynamicExchangeEntity queryPdaData(@RequestBody Map<String, Object> condition) throws SQLException {
		DynamicExchangeEntity result = new DynamicExchangeEntity();

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		Integer asChildBill = 0;

		// 验证数据
		Object truckNoStr = condition.get("truckNo");
		if (truckNoStr == null) {
			result.setMain(null);
			return result;
		}

		// 查询主单是否作为子单的配置
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, "pub_tenantsetting", paramsMap);
		if (entities != null && entities.size() > 0) {
			asChildBill = entities.get(0).getValue("asChildBill");
		}

		// 查询数据列表
		List<IDynamicEntity> dataList = goodsArriveService.getPdaData(tenantId, branchCode, asChildBill, String.valueOf(truckNoStr), scanType);
		result.setMain(dataList);

		return result;
	}

	/**
	 * 封装成功后返回信息
	 *
	 * @return Map<String, Object>
	 */
	private static Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}
