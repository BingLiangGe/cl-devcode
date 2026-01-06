/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery;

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

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.delivery.detail.DeliveryDetail;
import com.chenlai.cloud.tms.delivery.fee.DeliveryFee;
import com.chenlai.cloud.tms.pdascan.ITtPdaBillScanService;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 送货业务控制层
 *
 * @author jerry.chen
 */
@RestController
@RequestMapping("/delivery")
public class DeliveryController {

	@Autowired
	private IStockService stockService;

	@Autowired
	private IDeliveryService deliveryService;

	@Autowired
	private ITtPdaBillScanService ttPdaBillScanService;

	private static final String SCANTYPE_OF_DELIVERY = "06";

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 送货登记-问题件还原库存
	 *
	 * @param entities - Stock静态实体类
	 * @param request - HttpServletRequest请求对象
	 * @return Stock静态实体对象
	 */
	@RequestMapping(value = "/restorestock", method = RequestMethod.POST)
	public StaticExchangeEntity<Stock> restoreStock(@RequestBody StaticExchangeEntity<Stock> entities) {

		if (log.isInfoEnabled()) {
			log.info("送货登记，问题件还原库存");
		}

		if (entities == null || entities.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误！
		}

		Map<String, Object> extraInfo = entities.getExtraInfo();

		String deliveryNo = (String) extraInfo.get("deliveryNo");
		String wayBillNo = (String) extraInfo.get("wayBillNo");

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		deliveryService.restoreStock(deliveryNo, wayBillNo, tenantId, branchCode);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 送货查询 -修改送货信息
	 *
	 * @param entities - Delivery静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return Delivery静态实体对象
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<Delivery> update(@RequestBody StaticExchangeEntity<Delivery> entities) {

		if (log.isInfoEnabled()) {
			log.info("修改送货信息");
		}

		if (entities == null || entities.getMain() == null || entities.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String userCode = userSession.getUserCode();
		Integer userId = userSession.getUserId();

		Delivery delivery = entities.getMain().get(0);
		delivery.setTenantId(userSession.getTenantId());
		delivery.setBranchCode(userSession.getBranchCode());

		// 对删除的运单号要额外处理
		List<String> deleteWayBillNoList = new ArrayList<String>();
		String deleteWayBillNos = (String) entities.getExtraInfo().get("deleteWayBillNos");
		if (StringUtils.isNotBlank(deleteWayBillNos)) {
			if (deleteWayBillNos.contains(",")) {
				String deleteArray[] = deleteWayBillNos.split(",");
				for (String wayBillNo : deleteArray) {
					if (deleteWayBillNoList.contains(wayBillNo)) {
						continue;
					} else {
						deleteWayBillNoList.add(wayBillNo);
					}
				}
			} else {
				deleteWayBillNoList.add(deleteWayBillNos);
			}
		}
		// 修改业务操作
		deliveryService.updateDelivery(delivery, deleteWayBillNoList, tenantId, userCode, userId);

		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 送货登记 -保存送货信息(送货信息+送货明细+送货费用明细)
	 *
	 * @param entities - Delivery静态实体对象
	 * @param request - HttpServletRequeset请求对象
	 * @return Delivery静态实体对象
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Delivery> save(@RequestBody StaticExchangeEntity<Delivery> entities) {

		if (log.isInfoEnabled()) {
			log.info("保存送货信息");
		}

		if (entities == null || entities.getMain() == null) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession userSession = UserSessionContext.getSessionContext();

		Delivery delivery = entities.getMain().get(0);
		delivery.setTenantId(userSession.getTenantId());
		delivery.setBranchCode(userSession.getBranchCode());
		delivery.setCreateTime(new Date());
		delivery.setCreator(userSession.getUserId());

		// 保存送货登记信息业务操作
		deliveryService.save(delivery);

		StaticExchangeEntity<Delivery> result = new StaticExchangeEntity<Delivery>();
		Map<String, Object> success = getSuccessMap();
		success.put("deliveryNo", delivery.getDeliveryNo());// 返回送货单号给页面
		result.setExtraInfo(success);
		return result;
	}

	/**
	 * 查询库存信息
	 *
	 * @param entities - Stock静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return Stock静态实体对象
	 */
	@RequestMapping(value = "/getstock", method = RequestMethod.POST)
	public StaticExchangeEntity<Stock> getStock(@RequestBody StaticExchangeEntity<Stock> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询库存信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = entities.getSimpleCriteria();

		String senderCustomer = (String) criteria.get("senderCustomer");
		String receiverCustomer = (String) criteria.get("receiverCustomer");
		String wayBillNos = (String) criteria.get("wayBillNos");
		String timeType = (String) criteria.get("timeType");
		String receiverDestination = (String) criteria.get("receiverDestination");

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) entities.getSimpleCriteria().get("etd");

		if (log.isInfoEnabled()) {
			log.info("库存查询参数: timeType = " + timeType + " senderCustomer = " + senderCustomer + " receiverCustomer = " + receiverCustomer
					+ " etds = " + etds + " wayBillNos = " + wayBillNos + " receiverDestination = " + receiverDestination);
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		Stock stock = new Stock();
		stock.setTenantId(userSession.getTenantId());
		stock.setBranchCode(userSession.getBranchCode());
		if (etds != null && etds.size() > 1) {
			stock.setEtdStart(DateUtil.parseISODate(etds.get(0)));
			stock.setEtdEnd(DateUtil.parseISODate(etds.get(1)));
		}

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWaybillNos = new ArrayList<String>();
			for (String waybillno : wayBillNosArr) {
				conditionWaybillNos.add(waybillno);
			}
			stock.setWayBillNos(conditionWaybillNos);
		} else {
			stock.setTimeType(timeType);
			stock.setSenderCustomer(senderCustomer);
			stock.setReceiverCustomer(receiverCustomer);
			stock.setReceiverDestination(receiverDestination);
		}

		stock.setQueryType("2");// 表示查询送货登记库存数据
		List<Stock> stocks = stockService.findStockByEntity(stock);
		entities.setMain(stocks);
		return entities;
	}

	/**
	 * 送货登记-查询送货登记信息
	 *
	 * @param entities - Delivery静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return Delivery静态实体对象
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<Delivery> find(@RequestBody StaticExchangeEntity<Delivery> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询送货登记信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}
		Map<String, Object> criteria = entities.getSimpleCriteria();

		String deliveryNo = (String) criteria.get("deliveryNo");
		String vehicleNo = (String) criteria.get("vehicleNo");
		String vehicleSupplier = (String) criteria.get("vehicleSupplier");
		@SuppressWarnings("unchecked")
		List<String> deliveryTime = (List<String>) criteria.get("deliveryTime");

		if (log.isInfoEnabled()) {
			log.info("送货登记信息查询参数: deliveryNo = " + deliveryNo + " vehicleSupplier = " + vehicleSupplier + " deliveryTime = " + deliveryTime);
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		Delivery delivery = new Delivery();
		delivery.setTenantId(userSession.getTenantId());
		delivery.setBranchCode(userSession.getBranchCode());
		delivery.setDeliveryNo(deliveryNo);
		delivery.setVehicleSupplier(vehicleSupplier);
		delivery.setVehicleNo(vehicleNo);

		// 处理日期查询参数
		if (deliveryTime != null && deliveryTime.size() > 1) {
			delivery.setDeliveryTimeStart(DateUtil.parseISODate(deliveryTime.get(0)));
			delivery.setDeliveryTimeEnd(DateUtil.parseISODate(deliveryTime.get(1)));
		}

		List<Delivery> deliveries = deliveryService.findDelivery(delivery);
		entities.setMain(deliveries);
		return entities;
	}

	/**
	 * 送货确认-查询货物明细信息
	 *
	 * @param entities - DeliveryDetail静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return DeliveryDetail静态实体对象
	 */
	@RequestMapping(value = "/finddeliverystock", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryDetail> findDeliveryStock(@RequestBody StaticExchangeEntity<DeliveryDetail> entities) {

		if (log.isInfoEnabled()) {
			log.info("送货确认-查询主表格货物明细信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = entities.getSimpleCriteria();

		String wayBillNos = (String) criteria.get("wayBillNos");
		String deliveryNo = (String) criteria.get("deliveryNo");
		String vehicleNo = (String) criteria.get("vehicleNo");
		String wayBillState = (String) criteria.get("wayBillState");
		@SuppressWarnings("unchecked")
		List<String> deliveryTime = (List<String>) criteria.get("deliveryTime");

		if (log.isInfoEnabled()) {
			log.info("送货确认查询参数: deliveryNo = " + deliveryNo + " vehicleNo = " + vehicleNo + " deliveryTime = " + deliveryTime + " wayBillState = "
					+ wayBillState + " wayBillNos = " + wayBillNos);
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		DeliveryDetail deliveryDetail = new DeliveryDetail();
		deliveryDetail.setTenantId(userSession.getTenantId());
		deliveryDetail.setBranchCode(userSession.getBranchCode());

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWaybillNos = new ArrayList<String>();
			for (String waybillno : wayBillNosArr) {
				conditionWaybillNos.add(waybillno);
			}
			deliveryDetail.setWayBillNos(conditionWaybillNos);
		} else {
			deliveryDetail.setVehicleNo(vehicleNo);
			deliveryDetail.setDeliveryNo(deliveryNo);
			if (StringUtils.isNotBlank(wayBillState)) {
				deliveryDetail.setState(Integer.valueOf(wayBillState));
			}
			// 处理日期查询参数
			if (deliveryTime != null && deliveryTime.size() > 1) {
				deliveryDetail.setDeliveryTimeStart(DateUtil.parseISODate(deliveryTime.get(0)));
				deliveryDetail.setDeliveryTimeEnd(DateUtil.parseISODate(deliveryTime.get(1)));
			}
		}
		List<DeliveryDetail> deliveries = deliveryService.findDeliveryGoods(deliveryDetail);
		entities.setMain(deliveries);
		return entities;
	}

	/**
	 * 送货登记-查询送货费用明细
	 *
	 * @param entities - DeliveryFee静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return DeliveryFee静态实体对象
	 */

	@RequestMapping(value = "/findfee", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryFee> findDeliveryFee(@RequestBody StaticExchangeEntity<DeliveryFee> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询送货费用明细");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String deliveryNo = (String) entities.getSimpleCriteria().get("deliveryNo");

		if (log.isInfoEnabled()) {
			log.info("查询送货费用明细参数: deliveryNo = " + deliveryNo);
		}

		UserSession userSession = UserSessionContext.getSessionContext();

		DeliveryFee deliveryFee = new DeliveryFee();
		deliveryFee.setTenantId(userSession.getTenantId());
		deliveryFee.setDeliveryno(deliveryNo);

		List<DeliveryFee> fees = deliveryService.findDeliveryFee(deliveryFee);
		entities.setMain(fees);
		return entities;
	}

	/**
	 * 送货确认-查询送货总费用
	 *
	 * @param entities - DeliveryFee静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return DeliveryFee静态实体对象
	 */
	@RequestMapping(value = "/findtotalfee", method = RequestMethod.POST)
	public StaticExchangeEntity<DeliveryFee> findDeliveryTotalFee(@RequestBody StaticExchangeEntity<DeliveryFee> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询送货费用明细总和");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String deliveryNo = (String) entities.getSimpleCriteria().get("deliveryNo");
		if (log.isInfoEnabled()) {
			log.info("查询送货费用明细参数: deliveryNo = " + deliveryNo);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Double fees = deliveryService.findDeliveryFeeByDeliveryNo(userSession.getTenantId(), deliveryNo);
		Map<String, Object> success = getSuccessMap();
		success.put("totalFees", fees == null ? 0 : fees);
		entities.setExtraInfo(success);
		return entities;
	}

	/**
	 * 送货查询
	 *
	 * @param entities - Stock静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return Stock静态实体对象
	 */

	@RequestMapping(value = "/finddetail", method = RequestMethod.POST)
	public StaticExchangeEntity<Stock> findDeliveryDetail(@RequestBody StaticExchangeEntity<Stock> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询送货明细");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		// 得到登录用户的信息
		String deliveryNo = (String) entities.getSimpleCriteria().get("deliveryNo");

		if (log.isInfoEnabled()) {
			log.info("查询送货明细参数: deliveryNo = " + deliveryNo);
		}

		UserSession userSession = UserSessionContext.getSessionContext();

		DeliveryDetail deliveryDetail = new DeliveryDetail();
		deliveryDetail.setTenantId(userSession.getTenantId());
		deliveryDetail.setBranchCode(userSession.getBranchCode());
		deliveryDetail.setDeliveryNo(deliveryNo);

		List<Stock> deliveryDetails = deliveryService.findDeliveryDetail(deliveryDetail);
		entities.setMain(deliveryDetails);
		return entities;
	}

	/**
	 * 送货登记 - 导入PDA数据
	 *
	 * @param condition - TtPdaBillScan实体对象查询条件
	 * @param request - HttpServletRequest请求对象
	 * @return TtPdaBillScan实体对象查询条件
	 */
	@RequestMapping(value = "/importpdadata", method = RequestMethod.POST)
	public StaticExchangeEntity<TtPdaBillScan> importPdaData(@RequestBody StaticExchangeEntity<TtPdaBillScan> condition, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("送货登记 - 导入PDA数据");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		String truckNo = (String) condition.getSimpleCriteria().get("truckNo");

		if (log.isInfoEnabled()) {
			log.info("送货登记 - 导入PDA数据: truckNo = " + truckNo);
		}

		StaticExchangeEntity<TtPdaBillScan> entities = new StaticExchangeEntity<TtPdaBillScan>();
		List<TtPdaBillScan> transitBills = ttPdaBillScanService.findBillScanByCondition(userSession.getTenantId(), userSession.getBranchCode(),
				truckNo, SCANTYPE_OF_DELIVERY);
		entities.setMain(transitBills);
		return entities;
	}

	/**
	 * 返回成功后的信息
	 *
	 * @return java.util.Map
	 */
	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}
