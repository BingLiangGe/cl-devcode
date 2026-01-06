/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.orderimport;

import java.io.InputStream;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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

import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.collectionfee.entity.CustomerGoodsPaymentCollect;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.orderimport.IImportCacheService;
import com.chenlai.cloud.paas.orderimport.IOrderImportDataService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 订单导入controller
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("/order/importdata")
public class OrderImportDataController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IOrderImportDataService orderImportDataService;

	// 产生账单记录表
	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IImportCacheService importCacheService;

	/**
	 * 
	 * 导入excel数据
	 *
	 * @param plupload 导入的文件
	 * @param importId 模板id
	 * @param bocode 业务编码
	 * @param keybocode 主键业务编码
	 * @param addfield0 查询条件一
	 * @param payMethodId 货款支付方式
	 * @param request HttpServletRequest 对象
	 * @return 导入结果
	 * @throws Exception 异常抛出
	 */
	@SuppressWarnings({ "unused", "unchecked", "rawtypes" })
	@RequestMapping(value = "/uploadfile", method = RequestMethod.POST)
	public List<DynamicEntity> importExcelData(@RequestBody Map<String, Object> condition) {
		Object importIdObj = condition.get("importId");
		Integer importId = null;
		if (importIdObj != null) {
			importId = NumberUtils.toInt(importIdObj.toString());
		}
		String bocode = (String) condition.get("bocode");
		String addfield0 = (String) condition.get("addfield0");
		List<String> excelHeader = (List<String>) condition.get("excelHeader");
		List<Map<String, Object>> exceldata = (List<Map<String, Object>>) condition.get("excelData");

		// 1. 记录时间
		SimpleDateFormat dataFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS");
		Date startDate = new Date();
		log.info("订单导入开始解析时间：" + dataFormat.format(startDate));

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 如果模板id为空，就要用bocode来查询到模板id
		if (importId == null || importId.equals(-1)) {
			// 1. 查询模板id
			importId = orderImportDataService.findImportId(tenantId, bocode, addfield0, null, null);

			// 2. 如果没有查询到importId，就表示配置有错误，终止导入程序
			if (importId == null) {
				log.error("没有查询到该客户对应模板，就表示配置有错误，终止导入程序");
				throw new CLException("d1055");
			}
		}
		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		try {
			result = orderImportDataService.importStockOutOrder(excelHeader, exceldata, tenantId, importId, bocode);
		} catch (Exception e) {
			throw new CLException(e.getMessage());
		}
		// 校验上传的数据

		for (int i = 0, len = result.size(); i < len; i++) { // 标记是否存在错误信息，校验保存的时候需要用到
			DynamicEntity dynamicEntity = result.get(i);
			Object errMsg = dynamicEntity.getValue("errMsg");
			Object colErrMsg = dynamicEntity.getValue("colErrMsg");
			if (colErrMsg != null) {
				throw new CLException("d5000", new String[] { (String) colErrMsg });
			}
			if (errMsg != null && StringUtils.isNotEmpty(errMsg.toString())) {
				// d5001：订单导入失败！
				throw new CLException("d5001");
			}
		}
		// 1. 记录结束时间
		Date endDate = new Date();
		log.info("订单导入解析完成时间：" + dataFormat.format(endDate));
		long differenceSecond = (endDate.getTime() - startDate.getTime()) / 1000;
		log.info("订单导入数据解析用时：" + differenceSecond + "秒");
		return result;
	}

	/**
	 * 
	 * 查询导入必要基础数据，缓存在redis中
	 *
	 * @param bocode 业务对象
	 * @param request HttpServletRequest对象
	 * @return 缓存结果
	 * @throws Exception 异常抛出
	 */
	@RequestMapping(value = "/cache", method = RequestMethod.POST)
	public DynamicExchangeEntity importExcelData(String bocode, HttpServletRequest request) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		importCacheService.findAllLookupData(tenantId, bocode);
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();
		dynamicExchangeEntity.setInfo(MessageHelper.getMessage("d1008"));
		return dynamicExchangeEntity;
	}

	/**
	 * 订单导入(保存订单用)
	 *
	 * @param entity
	 * @return
	 * @throws SQLException
	 */
	@SuppressWarnings({ "unchecked", "null" })
	@RequestMapping(value = "/import", method = RequestMethod.POST)
	public DynamicExchangeEntity imports(@RequestBody DynamicExchangeEntity condition, HttpServletRequest request) throws SQLException {
		// 1. 记录时间
		SimpleDateFormat dataFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS");
		Date startDate = new Date();
		log.info("订单保存开始时间：" + dataFormat.format(startDate));

		List<IDynamicEntity> data = null;
		Order order = null;
		List<Order> orders = null;
		CustomerGoodsPaymentCollect goodspaymentcollect = null;
		List<CustomerGoodsPaymentCollect> goodspayments = null;
		// 货款登记实体类
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String belongCenter = userSession.getSettlementCenter();
		Integer userId = userSession.getUserId();
		Date orderTime = new Date();

		// 货款支付方式默认值
		Integer payMethodIdDefault = (Integer) condition.getExtraInfo().get("payMethodId");
		try {
			data = (List<IDynamicEntity>) condition.getMain();
			orders = new ArrayList<Order>();
			goodspayments = new ArrayList<CustomerGoodsPaymentCollect>();
			List<String> orderNos = new ArrayList<String>();
			List<String> backBillNos = new ArrayList<String>();// 回单
			for (int i = 0, len = data.size(); i < len; i++) {
				IDynamicEntity entity = data.get(i);
				// 1. 订单数据
				order = new Order();
				goodspaymentcollect = new CustomerGoodsPaymentCollect();
				order.setCreateBranchCode(branchCode);
				// 设置订单时间跟创建时间
				order.setCreateTime(orderTime);
				order.setOrderTime(orderTime);
				// 将订单状态设置成"下单"状态
				order.setState(Order.OrderState.DOWN_BILL.getValue());
				// 保存客户名称
				Object customerIdObject = entity.getValue("customerId");
				String customerId = null;
				if (customerIdObject != null) {
					customerId = String.valueOf(customerIdObject);
				}
				order.setSenderCustomer(customerId);
				// 从entity当中获取idMap
				Map<String, Object> idMap = (Map<String, Object>) entity.get("idMap");
				// 客户ID
				order.setSenderCustomerId((Integer) idMap.get("customerId"));
				// 运输类型
				order.setTransportTypeId((Integer) idMap.get("transportTypeId"));
				// 运费币别
				order.setFreightCurrencyId((Integer) idMap.get("freightCurrencyId"));
				// 付款方式
				order.setSettlementType((Integer) idMap.get("settlementType"));
				// 货款币别
				order.setPaymentCurrencyId((Integer) idMap.get("paymentCurrencyId"));
				// 货物类型
				order.setGoodsTypeId((Integer) idMap.get("goodsTypeId"));
				// 货款支付方式
				Integer payMethodId = (Integer) idMap.get("payMethod");
				if (payMethodId == null) {
					payMethodId = payMethodIdDefault;
				}
				order.setPayMethod(payMethodId);

				// 派件网点
				String dispatchBranch = (String) idMap.get("dispatchBranch");
				order.setDispatchBranch(dispatchBranch);
				// 目的地
				order.setReceiverDestination((String) idMap.get("receiverDestination"));
				// 省份
				order.setReceiverProvince((String) idMap.get("receiverProvince"));
				// 城市
				order.setReceiverCity((String) idMap.get("receiverCity"));
				// 区县
				order.setReceiverDistrict((String) idMap.get("receiverDistrict"));

				// 保存客户子单号
				Object customerOrderNoObject = entity.getValue("customerOrderNo");
				String customerOrderNo = null;
				if (customerOrderNoObject != null) {
					customerOrderNo = String.valueOf(customerOrderNoObject);
				}
				order.setCustomerOrderNo(customerOrderNo);

				String orderNo = String.valueOf(entity.getValue("orderNo"));
				order.setOrderNo(orderNo);
				if (!orderNos.contains(orderNo)) {
					orderNos.add(orderNo);
				} else {
					throw new CLException("d1007");
				}
				order.setTenantId(tenantId);
				Object senderTelObject = entity.getValue("senderTel");
				String senderTel = null;
				if (senderTelObject != null) {
					senderTel = String.valueOf(senderTelObject);
				}
				order.setSenderTel(senderTel);

				Object receiverTelObject = entity.getValue("receiverTel");
				String receiverTel = null;
				if (receiverTelObject != null) {
					receiverTel = String.valueOf(receiverTelObject);
				}
				order.setReceiverTel(receiverTel);

				Object senderAddressObject = entity.getValue("senderAddress");
				String senderAddress = null;
				if (senderAddressObject != null) {
					senderAddress = String.valueOf(senderAddressObject);
				}
				order.setSenderAddress(senderAddress);

				Object receiverCustomerObject = entity.getValue("receiverCustomer");
				String receiverCustomer = null;
				if (receiverCustomerObject != null) {
					receiverCustomer = String.valueOf(receiverCustomerObject);
				}
				order.setReceiverCustomer(receiverCustomer);

				Object receiverStreetObject = entity.getValue("receiverStreet");
				String receiverStreet = null;
				if (receiverStreetObject != null) {
					receiverStreet = String.valueOf(receiverStreetObject);
				}
				order.setReceiverStreet(receiverStreet);

				Object receiverAddressObject = entity.getValue("receiverAddress");
				String receiverAddress = null;
				if (receiverAddressObject != null) {
					receiverAddress = String.valueOf(receiverAddressObject);
				}
				order.setReceiverAddress(receiverAddress);

				Object goodsNameObject = entity.getValue("goodsName");
				String goodsName = null;
				if (goodsNameObject != null) {
					goodsName = String.valueOf(goodsNameObject);
				}
				order.setGoodsName(goodsName);

				order.setTotalWeight(NumberUtils.toDouble(String.valueOf(entity.getValue("totalWeight"))));
				order.setTotalQuantity(NumberUtils.toInt(String.valueOf(entity.getValue("totalQuantity"))));
				order.setTotalFreight(NumberUtils.toDouble(String.valueOf(entity.getValue("totalFreight"))));

				Object orderDetailNoObject = entity.getValue("orderDetailNo");
				String orderDetailNo = null;
				if (orderDetailNoObject != null) {
					orderDetailNo = String.valueOf(orderDetailNoObject);
				}
				order.setOrderDetailNo(orderDetailNo);

				Object backBillNoObject = entity.getValue("backBillNo");
				String backBillNo = null;
				if (backBillNoObject != null) {
					backBillNo = StringUtils.trim(String.valueOf(backBillNoObject));
					// 回单处理，判断是否重复
					if (!backBillNos.contains(backBillNo)) {
						backBillNos.add(backBillNo);
					} else {
						throw new CLException("d1009");
					}
				}
				order.setBackBillNo(backBillNo);

				Object backBillRemarkObject = entity.getValue("backBillRemark");
				String backBillRemark = null;
				if (backBillRemarkObject != null) {
					backBillRemark = String.valueOf(backBillRemarkObject);
				}
				order.setBackBillRemark(backBillRemark);

				order.setPaymentGoods(NumberUtils.toDouble(String.valueOf(entity.getValue("paymentGoods"))));
				order.setTotalPremium(NumberUtils.toDouble(String.valueOf(entity.getValue("totalPremium"))));
				order.setTotalGoodsValue(NumberUtils.toDouble(String.valueOf(entity.getValue("totalGoodsValue"))));

				Object commentsObject = entity.getValue("comments");
				String comments = null;
				if (commentsObject != null) {
					comments = String.valueOf(commentsObject);
				}
				order.setComments(comments);
				order.setCreator(userId);

				// 2. 货款数据

				// 租户ID
				goodspaymentcollect.setTenantId(tenantId);
				// 仓库
				goodspaymentcollect.setBranchCode(branchCode);
				// 实收货款
				goodspaymentcollect.setCollectAmount(NumberUtils.toDouble(String.valueOf(entity.getValue("paymentGoods"))));
				// 货款支付方式
				goodspaymentcollect.setPayMethod(payMethodId);
				// 付款日期
				goodspaymentcollect.setCollectDate(orderTime);
				// 操作者
				goodspaymentcollect.setCollector(userId);
				// 货款状态(0)
				goodspaymentcollect.setCollectState(0);
				// 更新时间
				goodspaymentcollect.setUpdateTime(orderTime);
				// 操作者
				goodspaymentcollect.setUpdateUser(userId);
				// 签收状态
				goodspaymentcollect.setSignstatus(0);
				// 客户名称
				goodspaymentcollect.setCustomerId((Integer) idMap.get("customerId"));
				// 中心
				goodspaymentcollect.setBelongCenter(belongCenter);
				// 派件网点
				goodspaymentcollect.setDispatchBranch(dispatchBranch);
				// 订单号
				goodspaymentcollect.setOrderNo(orderNo);
				orders.add(order);
				goodspayments.add(goodspaymentcollect);

				// 五千条数据执行一次保存
				if (i > 0 && i % 5000 == 0 || i == len - 1) {
					// 1. 检查是否有重复数据
					List<String> findedOrderNos = orderService.findOrderNos(tenantId, orderNos, null);
					if (CollectionUtils.isNotEmpty(findedOrderNos)) {
						throw new CLException("d1006", "订单编号：" + findedOrderNos.toString() + "已经录入系统，不能重复录入");
					}
					List<String> findbackBillNos = orderService.findBackBillNos(tenantId, backBillNos);
					if (CollectionUtils.isNotEmpty(findbackBillNos)) {
						throw new CLException("d1005", "回单编号：" + findbackBillNos.toString() + "已经录入系统，不能重复录入");
					}
					orderNos = new ArrayList<String>();
					backBillNos = new ArrayList<String>();
					// 保存订单数据
					orderService.saveOrders(orders);
					// 批量插入账单记录表
					goodsPayMentCollectService.insertPayMentCollectByOrders(goodspayments);
					orders = new ArrayList<Order>();
					goodspayments = new ArrayList<CustomerGoodsPaymentCollect>();
				}
			}
		} finally {
			tenantId = null;
			data = null;
			orders = null;
			goodspayments = null;
		}
		// 2. 记录结束时间
		Date endDate = new Date();
		log.info("订单保存完成时间：" + dataFormat.format(endDate));
		long differenceSecond = (endDate.getTime() - startDate.getTime()) / 1000;
		log.info("订单数据保存用时：" + differenceSecond + "秒");
		return condition;

	}

	/**
	 *
	 * 导入Excel数据
	 *
	 * @param plupload 导入的文件
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/signbill/uploadfile", method = RequestMethod.POST)
	public List<DynamicEntity> importSignBillData(Plupload plupload, String bocode, HttpServletRequest request) throws Exception {

		// 1. 文件信息
		plupload.setRequest(request);
		String fileName = plupload.getName();
		InputStream inputStream = PluploadUtil.uploadStream(plupload);

		// 2. 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 3. 校验上传的数据
		List<DynamicEntity> result = orderImportDataService.importSignBill(inputStream, fileName, tenantId, null, null, null);

		// 4. 如果导入文件有问题就抛出异常
		if (result != null && result.size() == 1 && !StringUtils.isEmpty((String) result.get(0).getValue("errorMessage"))) {
			throw new CLException("d5000", (String) result.get(0).getValue("errorMessage"));
		}
		return result;
	}
}
