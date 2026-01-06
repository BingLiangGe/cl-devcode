/*

 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.bizobject.service.IViewBizFieldMetaService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.StringUtil;
import com.chenlai.cloud.paas.customer.Customer;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleItemService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.accountsheet.AccountSheet;
import com.chenlai.cloud.tms.accountsheet.IAccountSheetService;
import com.chenlai.cloud.tms.advancepay.IAdvanceRecordService;
import com.chenlai.cloud.tms.collectionfee.IGoodsPayMentAccountService;
import com.chenlai.cloud.tms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.tms.pettycashbook.IPettyCashBookService;
import com.chenlai.cloud.tms.stock.IStockChangeService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockChange;
import com.chenlai.cloud.tms.tenantsetting.ITenantSettingService;
import com.chenlai.cloud.tms.tenantsetting.TenantSetting;
import com.chenlai.cloud.tms.util.Generator;

/**
 * 运单信息实现类
 * 
 * @author Lance.Lin
 */
@Service("wayBillService")
public class WayBillServiceImpl implements IWayBillService {
	private static Logger logger = LoggerFactory.getLogger(WayBillServiceImpl.class);

	@Autowired
	private IWayBillDao wayBillDao;

	@Autowired
	private IWayBillChildBillsService wayBillChildBillsService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IViewBizFieldMetaService viewBizFieldMetaService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillGoodsService wayBillGoodsService;

	@Autowired
	private IStockChangeService stockChangeService;

	@Autowired
	private IBizLogService bizLogService;

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IPettyCashBookService pettyCashBookService;

	@Autowired
	private IAdvanceRecordService advanceRecordService;

	private static final String ACCOUNTSHEET_DATAFROM = "运单录入";

	@Autowired
	private ISequenceRuleItemService sequenceRuleItemService;

	// 租户参数配置
	@Autowired
	private ITenantSettingService tenantSettingService;

	// 单号生成服务
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IGoodsPayMentAccountService goodsPayMentAccountService;

	@Autowired
	private IBranchService branchService;

	private static final String WAYBILLNOMQMN = "waybillNoMQMN";

	@Override
	public List<WayBill> findWayBill(WayBill waybill, Stock stock) {
		// 查询运单信息
		List<WayBill> wayBills = wayBillDao.findWayBill(waybill);

		if (wayBills != null && wayBills.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (waybill.getWayBillNos() != null && waybill.getWayBillNos().size() > 0) {
				IdentityHashMap<String, WayBill> waybillMap = new IdentityHashMap<String, WayBill>();
				for (WayBill wb : wayBills) {
					waybillMap.put(new String(wb.getWayBillNo()), wb);
				}

				// 清空库存List，重新排序后再依次放入
				wayBills.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : waybill.getWayBillNos()) {
					iterator = waybillMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							wayBills.add(waybillMap.get(key));
						}
					}
				}
			}
		}

		return wayBills;
	}

	@Override
	public List<WayBill> findWayBill(Integer tenantId, String dispatchNo, String branchCode) throws SQLException {
		return wayBillDao.findWayBillByDispatchNo(tenantId, dispatchNo, branchCode);
	}

	@Override
	public List<WayBill> findWayBillNo(Integer tenantId, String wayBillNo) throws SQLException {
		return wayBillDao.findWayBillByWayBillNo(tenantId, wayBillNo);
	}

	@Override
	public DynamicExchangeEntity findWayBill(Integer tenantId, String waybillNo, String wayBillCode, String goodsCode, String feeCode)
			throws SQLException {
		// 返回的结果
		DynamicExchangeEntity entity = new DynamicExchangeEntity();

		// 暂存各个结果数据
		Map<String, List<? extends IDynamicEntity>> entities = new HashMap<String, List<? extends IDynamicEntity>>();

		// 查询运单信息
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("waybillNo", waybillNo);
		List<IDynamicEntity> waybills = dynamicEntityService.find(tenantId, wayBillCode, params);
		if (waybills != null && waybills.size() > 0) {
			// 查询运单货物明细信息
			List<IDynamicEntity> goods = dynamicEntityService.find(tenantId, goodsCode, params);
			if (goods != null && goods.size() > 0) {
				for (IDynamicEntity dynamicEntity : goods) {
					dynamicEntity.put("childBillBackup", dynamicEntity.get("childBill"));
					// 件数数据同子单号相同保存到另一个变量中 add by Hardy.cui 2015-12-21
					dynamicEntity.put("quantityBackup", dynamicEntity.get("quantity"));
				}
			}

			// 查询运单费用信息
			List<IDynamicEntity> fees = dynamicEntityService.find(tenantId, feeCode, params);

			// 动态添加子数据集
			for (IDynamicEntity dynamicEntity : waybills) {
				dynamicEntity.put("waybillGoods", goods);
				dynamicEntity.put("waybillFee", fees);
				break;
			}
		}

		entities.put("waybill", waybills);
		entity.setExtraEntities(entities);

		return entity;
	}

	@SuppressWarnings({ "unchecked" })
	@Override
	public boolean saveWayBill(Integer tenantId, String userCode, Integer userId, String branchCode, String wayBillCode, String goodsCode,
			String feeCode, String childBillCode, String customerCode, String sendSms, DynamicExchangeEntity entity, Integer warnstatus,
			String branchName) throws CLException, SQLException {
		// 获取前台传入的动态参数
		List<? extends IDynamicEntity> entities = entity.getMain();
		if (entities == null || entities.size() == 0) {
			return false;
		}

		Date date = new Date();

		// 获取运单动态实体类
		IDynamicEntity dynamicEntity = entities.get(0);

		// 运单号
		String waybillNo = dynamicEntity.getValue("waybillNo");

		// 寄件网点编号
		String senderBranchCode = dynamicEntity.getValue("senderBranch");

		// 当运单存在 代收货款时，保存货款状态
		for (IDynamicEntity dynamic : entities) {
			if (dynamic.inserted() && dynamic.get("goodsPayment") != null && !" ".equals(dynamic.get("goodsPayment"))
					&& !dynamic.get("goodsPayment").equals(0)) {
				String paymentState = null;
				String receiverBranchCode = dynamicEntity.getValue("receiverBranch").toString();
				Branch branch = branchService.findByCode(tenantId, receiverBranchCode);
				if (branch != null) {
					paymentState = branch.getBranchName() + ": 未收";
				}
				dynamic.setValue("paymentState", paymentState);
			}
		}

		// 新增时需要动态添加以下字段
		if (dynamicEntity.inserted()) {
			// 检测运单编号是否包含其他非法字符
			boolean result = this.checkWayBillNo(tenantId, waybillNo);
			if (!result) {
				throw new CLException("t1023", MessageHelper.getMessage("t1023", new String[] { waybillNo }));
			}

			// 检测运单编号是否重复
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);
			paramsMap.put("waybillNo", waybillNo);
			List<IDynamicEntity> list = dynamicEntityService.find(tenantId, wayBillCode, paramsMap);
			if (list != null && list.size() > 0) {
				throw new CLException("t1005", MessageHelper.getMessage("t1005", new String[] { waybillNo }));
			}

			// 检查回单号是否重复
			String backBillNo = dynamicEntity.getValue("backBillNo");
			if (backBillNo != null && backBillNo.length() > 0) {
				paramsMap.clear();
				paramsMap.put("tenantId", tenantId);
				paramsMap.put("backBillNo", backBillNo);
				list = dynamicEntityService.find(tenantId, wayBillCode, paramsMap);
				if (list != null && list.size() > 0) {
					throw new CLException("t1016", MessageHelper.getMessage("t1016", new String[] { backBillNo }));
				}
			}
		}

		// 是否生成提货密码
		if ("1".equals(sendSms)) {
			// 客户手机号码
			String telephone = dynamicEntity.getValue("smsMobileNo");
			String deliverypwd = this.sendWayBillDeliveryCode(waybillNo, telephone);
			dynamicEntity.setValue("deliveryPwd", deliverypwd);// 提货密码
		}

		// 取得当前交易金额
		String totalAmountStr = String.valueOf(dynamicEntity.get("totalAmount"));
		Double totalamount = Double.parseDouble(StringUtils.isEmpty(totalAmountStr) || "null".equals(totalAmountStr) ? "0" : totalAmountStr);

		// 寄件客户ID
		Integer customerId = dynamicEntity.getValue("senderCustomerId");

		// 取得当前寄付金额
		Double prepaidAmount = NumberUtils.toDouble(dynamicEntity.get("prepaidAmount") == null ? "0" : dynamicEntity.get("prepaidAmount").toString());
		// 取得当前支付方式
		Object prepaidPayMethodValue = dynamicEntity.get("prepaidPayMethod");

		// 支付方式，初始化为一个真实数据中不可能存在的值
		Integer prepaidPayMethod = -1;
		// 寄付金额大于0时,支付方式不能为空
		if (prepaidPayMethodValue == null) {
			if (prepaidAmount > 0.0) {
				throw new CLException("t1022", MessageHelper.getMessage("t1022"));
			}
		} else {
			prepaidPayMethod = Integer.parseInt(String.valueOf(prepaidPayMethodValue));
		}

		// 判断警戒额 如果警戒状态是0 则需要警戒验证，如果为非0则不需要警戒验证，直接让之保存
		if (warnstatus == 0 && 2 == prepaidPayMethod) {
			this.checkCustomerQuota(tenantId, customerCode, customerId, totalamount);
		}
		// 新增时需要动态添加以下字段
		if (dynamicEntity.inserted()) {
			// 动态添加字段
			dynamicEntity.setValue("tenantId", tenantId);
			dynamicEntity.setValue("branchCode", senderBranchCode);
			dynamicEntity.setValue("createBranch", branchCode);
			dynamicEntity.setValue("creator", userId);
			dynamicEntity.setValue("createTime", date);
			dynamicEntity.setValue("state", "10");
			dynamicEntity.setValue("auditState", "0");
		}

		// 各种费用汇总
		BigDecimal totalQuantity = new BigDecimal("0.00");// 运单明细表的货物件数总和
		BigDecimal totalWeight = new BigDecimal("0.00");// 运单明细表的货物重量总和
		BigDecimal totalVolume = new BigDecimal("0.00");// 运单明细表的货物体积总和
		BigDecimal totalGoodsValue = new BigDecimal("0.00");// 运单明细表的货物价值总和
		BigDecimal totalFreight = new BigDecimal("0.00");// 运单明细表的运费总和
		BigDecimal otherFee = new BigDecimal("0.00");// 运单其他费用明细总和
		BigDecimal totalInsurance = new BigDecimal("0.00");// 运单明细表的保费总和

		// 根据收货方式确定运单的接货状态 0—未接货； 1—已接货； 9—无需接货
		dynamicEntity.setValue("pickupState", "0");
		Integer pickupMethodId = Integer.parseInt(String.valueOf(dynamicEntity.getValue("pickupMethodId")));
		String pickupMethodCode = "pub_pickupmethod";

		// 1-需接货； 0-无需接货
		String state = this.findPickupMethodState(tenantId, pickupMethodCode, pickupMethodId);
		if ("0".equals(state)) {
			dynamicEntity.setValue("pickupState", "9");
		}

		// 费用列表
		List<? extends IDynamicEntity> waybillFees = (List<? extends IDynamicEntity>) dynamicEntity.get("waybillFee");
		Map<String, Object> map = this.saveWayBillFee(tenantId, waybillNo, senderBranchCode, feeCode, waybillFees);
		otherFee = otherFee.add((BigDecimal) map.get("otherFee"));

		// 货物明细列表
		List<? extends IDynamicEntity> waybillGoods = (List<? extends IDynamicEntity>) dynamicEntity.get("waybillGoods");
		map = this.saveWayBillGoods(tenantId, senderBranchCode, waybillNo, goodsCode, waybillGoods);
		totalQuantity = totalQuantity.add((BigDecimal) map.get("totalQuantity"));
		totalWeight = totalWeight.add((BigDecimal) map.get("totalWeight"));
		totalVolume = totalVolume.add((BigDecimal) map.get("totalVolume"));
		totalGoodsValue = totalGoodsValue.add((BigDecimal) map.get("totalGoodsValue"));
		totalFreight = totalFreight.add((BigDecimal) map.get("totalFreight"));
		totalInsurance = totalInsurance.add((BigDecimal) map.get("totalInsurance"));

		// 生成子单号
		this.saveChildBill(tenantId, senderBranchCode, waybillNo, childBillCode, waybillGoods);

		// 新增库存
		this.saveStock(tenantId, senderBranchCode, waybillNo, waybillGoods);

		// 保留2位小数
		DecimalFormat decimalFormat = new DecimalFormat("#.00");

		// 运单的汇总信息
		dynamicEntity.setValue("totalQuantity", decimalFormat.format(totalQuantity));// 运单明细表的货物件数总和
		dynamicEntity.setValue("totalWeight", decimalFormat.format(totalWeight));// 运单明细表的货物重量总和
		dynamicEntity.setValue("totalVolume", decimalFormat.format(totalVolume));// 运单明细表的货物体积总和
		dynamicEntity.setValue("totalGoodsValue", decimalFormat.format(totalGoodsValue));// 运单明细表的货物价值总和
		dynamicEntity.setValue("totalFreight", decimalFormat.format(totalFreight));// 运单明细表的运费总和
		dynamicEntity.setValue("totalInsurance", decimalFormat.format(totalInsurance));// 运单明细表的保费总和
		dynamicEntity.setValue("otherFee", decimalFormat.format(otherFee));// 运单明细表中除运费、中转费、派件费之外的费用总和

		// ============================================================================================

		/*********************** 对账单操作：产生中心对账单 add by jerry.chen ********************************/
		createSheet(tenantId, senderBranchCode, waybillNo, date, totalQuantity, totalWeight, totalVolume, dynamicEntity, waybillGoods, userId);
		/*********************** 结束对账单操作 ********************************/
		IDynamicEntity oldWaybill = null;
		// 如果是更新操作，需要获取运单的一些历史信息，并且根据这些信息来决定寄付金额的保存策略。
		if (dynamicEntity.updated()) {
			// 只有寄件网点为当前登录网点(或其中心网点)的运单才能进行修改操作
			String centerCode = branchService.findSettlementCenterByCode(tenantId, senderBranchCode);
			if (!branchCode.equals(senderBranchCode) && !branchCode.equals(centerCode)) {
				throw new CLException("t1026", MessageHelper.getMessage("t1026"));
			}

			// 记录操作日志前方法---查找旧值
			List<Map<String, Object>> oldValues = bizLogService.bizLogBefore(dynamicEntity, tenantId, "wb_waybill");

			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);
			paramsMap.put("waybillNo", waybillNo);
			List<IDynamicEntity> list = dynamicEntityService.find(tenantId, wayBillCode, paramsMap);
			if (list != null && list.size() > 0) {
				oldWaybill = list.get(0);
			}
			Float oldPrepaidAmount = 0F;
			Integer oldPrepaidPayMethod = -1;
			if (oldWaybill != null) {
				if (oldWaybill.getValue("prepaidAmount") != null) {
					oldPrepaidAmount = NumberUtils.toFloat(oldWaybill.getValue("prepaidAmount").toString());// 取得历史寄付金额
				}
				Object oldPrepaidPayMethodValue = oldWaybill.get("prepaidPayMethod");
				if (oldPrepaidPayMethodValue != null) {
					oldPrepaidPayMethod = Integer.parseInt(String.valueOf(oldPrepaidPayMethodValue));// 获取历史支付方式
				}

				// 如果运单添加时是月结，当前修改也是月结，那么需要给用户的欠款加上添加与修改的寄金额的差值。
				if (oldPrepaidPayMethod == 2 && prepaidPayMethod == 2) {
					IDynamicEntity customerEntity = null;
					// 当支付方式为2（月结），那么将寄付金额累加到客户的欠款当中
					if (customerId != null && prepaidPayMethod == 2) {
						customerEntity = dynamicEntityService.findById(tenantId, "pub_customer", customerId);
						if (customerEntity != null) {
							Object arreasAmountObj = customerEntity.getValue("arreasAmount");
							Double arreasamount = 0.0;
							if (arreasAmountObj != null) {
								arreasamount = NumberUtils.toDouble(arreasAmountObj.toString());
							}
							customerEntity.setValue("arreasAmount", arreasamount + (prepaidAmount - oldPrepaidAmount));
							List<IDynamicEntity> customerEntitys = new ArrayList<IDynamicEntity>();
							customerEntitys.add(customerEntity);
							dynamicEntityService.update(tenantId, "pub_customer", customerEntitys);
						}
					}
				}
				// 如果运单添加时是月结，当前修改时非月结，那么需要将用户的欠款减去添加时的寄付金额。
				if (oldPrepaidPayMethod == 2 && prepaidPayMethod != 2) {
					IDynamicEntity customerEntity = null;
					// 当支付方式为2（月结），那么将寄付金额累加到客户的欠款当中
					if (customerId != null && prepaidPayMethod == 2) {
						customerEntity = dynamicEntityService.findById(tenantId, "pub_customer", customerId);
						if (customerEntity != null) {
							Object arreasAmountObj = customerEntity.getValue("arreasAmount");
							Double arreasamount = 0.0;
							if (arreasAmountObj != null) {
								arreasamount = NumberUtils.toDouble(arreasAmountObj.toString());
							}
							customerEntity.setValue("arreasAmount", arreasamount - oldPrepaidAmount);
							List<IDynamicEntity> customerEntitys = new ArrayList<IDynamicEntity>();
							customerEntitys.add(customerEntity);
							dynamicEntityService.update(tenantId, "pub_customer", customerEntitys);
						}
					}
				}
				// 如果运单添加时时非月结，当前修改时月结，那么直接将修改时的寄付金额累加到用户欠款上。
				if (oldPrepaidPayMethod != 2 && prepaidPayMethod == 2) {
					IDynamicEntity customerEntity = null;
					// 当支付方式为2（月结），那么将寄付金额累加到客户的欠款当中
					if (customerId != null && prepaidPayMethod == 2) {
						customerEntity = dynamicEntityService.findById(tenantId, "pub_customer", customerId);
						if (customerEntity != null) {
							Object arreasAmountObj = customerEntity.getValue("arreasAmount");
							Double arreasamount = 0.0;
							if (arreasAmountObj != null) {
								arreasamount = NumberUtils.toDouble(arreasAmountObj.toString());
							}
							customerEntity.setValue("arreasAmount", arreasamount + prepaidAmount);
							List<IDynamicEntity> customerEntitys = new ArrayList<IDynamicEntity>();
							customerEntitys.add(customerEntity);
							dynamicEntityService.update(tenantId, "pub_customer", customerEntitys);
						}
					}
				}
			}

			// 调用Service层接口更新数据
			List<IDynamicEntity> updateList = new ArrayList<IDynamicEntity>();
			updateList.add(dynamicEntity);
			List<Integer> results = dynamicEntityService.update(tenantId, wayBillCode, updateList);
			if (results == null || results.size() == 0) {
				throw new CLException("t1020", MessageHelper.getMessage("t1020"));
			}

			if (results.get(0) == 0) {
				throw new CLException("t1020", MessageHelper.getMessage("t1020"));
			}

			// 版本号加1
			Integer version = dynamicEntity.getValue("version");
			dynamicEntity.put("version", version + 1);

			// 记录操作日志 后方法 ---保存操作日志
			List<String> excludeFileNames = new ArrayList<String>();// 过滤不展示字段
			excludeFileNames.add("pickupState");
			excludeFileNames.add("version");
			bizLogService.bizLogAfter(oldValues, dynamicEntity, tenantId, "wb_waybill", userId, userCode, BizLogAction.UPDATE, excludeFileNames);

			// return true;
		} else if (dynamicEntity.inserted()) {
			IDynamicEntity customerEntity = null;
			// 当支付方式为2（月结），那么将寄付金额累加到客户的欠款当中
			if (customerId != null && prepaidPayMethod == 2) {
				customerEntity = dynamicEntityService.findById(tenantId, "pub_customer", customerId);
				if (customerEntity != null) {
					Object arreasAmountObj = customerEntity.getValue("arreasAmount");
					Double arreasamount = 0.0;
					if (arreasAmountObj != null) {
						arreasamount = NumberUtils.toDouble(arreasAmountObj.toString());
					}
					customerEntity.setValue("arreasAmount", arreasamount + prepaidAmount);
					List<IDynamicEntity> customerEntitys = new ArrayList<IDynamicEntity>();
					customerEntitys.add(customerEntity);
					dynamicEntityService.update(tenantId, "pub_customer", customerEntitys);
				}
			}
		}

		/*********************** 代收货款记录操作 ********************************/
		if (dynamicEntity.inserted() && dynamicEntity.get("goodsPayment") != null && !" ".equals(dynamicEntity.get("goodsPayment"))
				&& !dynamicEntity.get("goodsPayment").equals(0)) {
			// 新增代收货款记录---记录：租户ID 操作网点 运单编号 货款状态
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("tenantId", tenantId);
			params.put("branchCode", dynamicEntity.get("receiverBranch"));
			params.put("waybillNo", waybillNo);
			params.put("paymentState", 0);
			goodsPayMentCollectService.insertGoodsPaymentCollect(params);
		}
		if (dynamicEntity.updated()) {
			Object oldGoodsPayment = oldWaybill.get("goodsPayment");
			Object goodsPayment = dynamicEntity.get("goodsPayment");
			BigDecimal oldGoodsPaymentBD = oldGoodsPayment == null ? new BigDecimal(0) : ((BigDecimal) oldGoodsPayment).setScale(2);
			BigDecimal goodsPaymentBD = goodsPayment == null ? new BigDecimal(0) : new BigDecimal(goodsPayment.toString()).setScale(2);
			if (!oldGoodsPaymentBD.equals(goodsPaymentBD)) {
				// 更改
				Boolean GoodsPaymentCollectRegister = false;
				// 判断代收货款记录是否已登记
				GoodsPaymentCollectRegister = verifyGoodsPaymentCollectsState(waybillNo, tenantId);
				if (GoodsPaymentCollectRegister) {// 已登记
					// 运单表里改金额
					wayBillDao.updateGoodsPayment(tenantId, waybillNo, goodsPaymentBD.doubleValue());
					// 代收货款台账表和登记表里改金额
					goodsPayMentAccountService.updatePayAmount(tenantId, waybillNo, goodsPaymentBD.doubleValue());// 修改台账表
					goodsPayMentCollectService.updateGoodsPaymentCollect(waybillNo, tenantId, goodsPaymentBD.doubleValue());// 修改登记表
				}
				if (!GoodsPaymentCollectRegister) {// 未登记
					// 无代收货款 ：删除原有记录;有代收货款：1--新增代收货款记录,2--更新代收货款记录;
					if (goodsPayment == null || goodsPayment.equals(0) || " ".equals(goodsPayment)) {
						goodsPayMentCollectService.OnlyDeleteGoodsPaymentCollect(waybillNo, tenantId);
					} else {
						List<IDynamicEntity> goodsPaymentCollects = goodsPayMentCollectService.findGoodsPaymentCollect(waybillNo, tenantId);
						if (goodsPaymentCollects != null && goodsPaymentCollects.size() > 0) {// 已存在
							goodsPayMentCollectService.updateGoodsPaymentCollect(waybillNo, tenantId, goodsPaymentBD.doubleValue());
						} else {// 之前不存在
							Map<String, Object> params = new HashMap<String, Object>();
							params.put("tenantId", tenantId);
							params.put("branchCode", branchCode);
							params.put("waybillNo", waybillNo);
							params.put("paymentState", 0);
							goodsPayMentCollectService.insertGoodsPaymentCollect(params);
						}
					}
				}
			}
		}
		if (dynamicEntity.deleted()) {
			// 判断代收货款记录是否已登记
			if (verifyGoodsPaymentCollectsState(waybillNo, tenantId)) {
				throw new CLException("t1027");
			}

			// 删除代收货款记录
			goodsPayMentCollectService.OnlyDeleteGoodsPaymentCollect(waybillNo, tenantId);
		}
		/*********************** 代收货款记录操作 ********************************/

		return dynamicEntityService.save(tenantId, wayBillCode, entities);
	}

	private Boolean verifyGoodsPaymentCollectsState(String waybillNo, Integer tenantId) {
		// 代收货款是否已登记
		List<IDynamicEntity> goodsPaymentCollects = goodsPayMentCollectService.findGoodsPaymentCollect(waybillNo, tenantId);
		if (goodsPaymentCollects != null && goodsPaymentCollects.size() > 0) {
			for (Map<String, Object> goodsPaymentCollect : goodsPaymentCollects) {
				Integer collectState = Integer.parseInt(String.valueOf(goodsPaymentCollect.get("paymentState")));
				if (collectState == 1 || collectState == 2) {
					return true;
				}
			}
		}
		return false;
	}

	private String getSheetNo(Integer tenantId) {
		String sheetNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("systemDate", new Date());
			sheetNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "fin_accountsheet", "sheetNo", dynamicEntity);
		} catch (CLException e) {
			throw new CLException("t0006");
		}
		return sheetNo;
	}

	@Override
	public String findPickupMethodState(Integer tenantId, String bocode, Integer pickupMethodId) throws SQLException {
		if (pickupMethodId != null) {
			IDynamicEntity pickupMethod = dynamicEntityService.findById(tenantId, bocode, pickupMethodId);
			if (pickupMethod != null) {
				// 1-需接货； 0-无需接货
				return String.valueOf(pickupMethod.get("needPickup"));
			}
		}

		return "1";
	}

	@Override
	public void checkCustomerQuota(Integer tenantId, String bocode, Integer customerId, Double amount) throws CLException, SQLException {
		// 当前交易额 +（客户信息表中的）已欠款额的和与客户表中的最大欠款额度进行比较
		if (customerId != null) {
			IDynamicEntity customer = dynamicEntityService.findById(tenantId, bocode, customerId);
			if (customer != null) {
				// 取得客户已欠款额
				Object object = customer.getValue("arreasAmount");
				Double arreasAmount = 0.0d;
				if (object != null) {
					arreasAmount = Double.parseDouble(String.valueOf(object));
				}

				// 取得客户警戒额度
				object = customer.getValue("maxArreasAmount");
				if (object == null) {
					return;
				}
				Double maxArreasAmount = Double.parseDouble(String.valueOf(object));

				// 取得当前交易金额
				if (arreasAmount + amount > maxArreasAmount) {
					logger.error(String.format("用户编号为 %d 的客户交易额度已经超过警戒额度.", customerId));
					String format = MessageHelper.getMessage("t1006");
					throw new CLException("t1006", String.format(format, arreasAmount, maxArreasAmount));
				}
			}
		}
	}

	@Override
	public boolean saveStock(Integer tenantId, String branchCode, String waybillNo, List<? extends IDynamicEntity> entities) throws SQLException {
		// 货物明细的数据
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 库存实体
		Stock stock = new Stock();
		stock.setTenantId(tenantId);
		stock.setBranchCode(branchCode);
		stock.setWayBillNo(waybillNo);

		// 库存异动的实体
		StockChange stockChange = null;
		for (IDynamicEntity waybillGood : entities) {
			stock.setBillDetailId(Integer.parseInt(String.valueOf(waybillGood.get("billDetailId"))));
			stock.setCurrStock(Integer.parseInt(String.valueOf(waybillGood.get("quantity"))));
			if (waybillGood.inserted()) {
				// 保存库存
				stockService.insertStock(stock);

				// 登记库存异动信息
				stockChange = new StockChange();
				stockChange.setBillDetailId(stock.getBillDetailId());
				stockChange.setTenantId(stock.getTenantId());
				stockChange.setChangeType(IStockChangeService.WAYBILL_ADD);
				stockChange.setBranchCode(branchCode);
				stockChange.setOrderNo(waybillNo);
				stockChange.setUpdateTime(new Date());
				stockChange.setQuantity(stock.getCurrStock());
				stockChange.setWaybillNo(stock.getWayBillNo());

				// 添加库存异动记录
				stockChangeService.save(stockChange);
			} else if (waybillGood.updated()) {
				// 查询原先的库存记录
				Stock queryStock = new Stock();
				queryStock.setTenantId(tenantId);
				queryStock.setWayBillNo(waybillNo);
				queryStock.setBillDetailId(stock.getBillDetailId());
				queryStock.setBranchCode(branchCode);
				Stock oldStock = stockService.findStockByBillDetailId(queryStock);
				if (oldStock != null) {
					Integer quantity = stock.getCurrStock() - oldStock.getCurrStock();

					// 登记库存异动信息
					stockChange = new StockChange();
					stockChange.setBillDetailId(stock.getBillDetailId());
					stockChange.setTenantId(stock.getTenantId());
					stockChange.setChangeType(IStockChangeService.WAYBILL_MIN);
					if (quantity > 0) {
						stockChange.setChangeType(IStockChangeService.WAYBILL_ADD);
					}
					stockChange.setBranchCode(branchCode);
					stockChange.setOrderNo(waybillNo);
					stockChange.setUpdateTime(new Date());
					stockChange.setQuantity(quantity);
					stockChange.setWaybillNo(stock.getWayBillNo());

					if (quantity != 0) {
						// 添加库存异动记录
						stockChangeService.save(stockChange);

						// 更新库存
						stockService.updateStock(stock);
					}
				}
			} else if (waybillGood.deleted()) {
				// 删除库存
				stockService.deleteStock(stock);

				// 登记库存异动信息
				stockChange = new StockChange();
				stockChange.setBillDetailId(stock.getBillDetailId());
				stockChange.setTenantId(stock.getTenantId());
				stockChange.setChangeType(IStockChangeService.WAYBILL_MIN);
				stockChange.setBranchCode(branchCode);
				stockChange.setOrderNo(waybillNo);
				stockChange.setUpdateTime(new Date());
				stockChange.setQuantity(-stock.getCurrStock());
				stockChange.setWaybillNo(stock.getWayBillNo());

				// 添加库存异动记录
				stockChangeService.save(stockChange);
			}
		}

		return true;
	}

	@Override
	public boolean saveChildBill(Integer tenantId, String branchCode, String waybillNo, String childBillCode, List<? extends IDynamicEntity> entities)
			throws CLException, SQLException {
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 存储子单号的数组
		List<WayBillChildBills> childBills = new ArrayList<WayBillChildBills>();
		WayBillChildBills billEntity = null;

		// 所有子单号
		List<String> values = new ArrayList<String>();

		// 记录件数总数累加(多条货物明细时，子单号从总件数中开始生成)
		Integer totalQuantity = 0;
		// 每次货物循环件数加入
		Integer sumQuantity = 0;
		for (IDynamicEntity goods : entities) {
			// 货物总件数
			totalQuantity += (Integer) goods.get("quantity");
		}

		// 遍历货物明细
		for (IDynamicEntity goods : entities) {
			// 数据未修改时不更新子单号信息
			if (goods.sourced()) {
				continue;
			}

			// 取出货物明细的ID
			Integer billdetailid = goods.getValue("billDetailId");

			// 取出该条货物的子单号
			String childbill = goods.getValue("childBill");

			// 货物总件数
			Integer quantity = goods.getValue("quantity");

			// 货物被删除，直接删除相应的子单号即可
			if (goods.deleted()) {
				// 删除原先的子单号
				wayBillChildBillsService.deleteWayBillChildBills(tenantId, billdetailid);

				continue;
			}
			/*
			 * 1.子单号存在 1)有变化则删除原有的子单数据,然后继续下面步骤 2)没变化则contiune; 2.子单号不存在 1)总件数变化删除原有的子单数据,然后继续下面步骤 2)总件数不变则continue
			 */
			// 更新时如果子单号没有变化，不用需要新增子单号
			if (goods.updated()) {
				// 原子单号
				Object childBillBackup = goods.get("childBillBackup");
				// 原件数
				Object quantityBackup = goods.get("quantityBackup");
				if (StringUtils.isNotBlank(childbill)) {
					// 子单号存在且无变化
					if (childbill.equals(childBillBackup)) {
						continue;
					} else {
						wayBillChildBillsService.deleteWayBillChildBills(tenantId, billdetailid);
					}
				} else {
					// 子单号不存在 件数不改变
					if (quantity != null && quantity.equals(quantityBackup)) {
						continue;
					} else {
						wayBillChildBillsService.deleteWayBillChildBills(tenantId, billdetailid);
					}
				}
			}

			// 主单作为子单 默认否
			boolean asChildBillFlag = false;
			// 子单号的录入规则：是范围的则用【-】链接，如10件：001-010，若是逐一的列出则用【,】分隔。
			if (childbill == null || "".equals(childbill)) {
				// 子单号为空，查找单号规则
				String childNoRule = sequenceRuleItemService.findWaybillChildNoRule(tenantId);
				// 子单号规则字符串和件数不是空时自动生成 按照字符串waybillNoMQMN生成 waybillNo为运单号 M为- Q为件数 N为第N件
				if (StringUtils.isNotBlank(childNoRule) && quantity != null) {
					// 单号规则字符串
					if (WAYBILLNOMQMN.equals(childNoRule)) {
						// 查询租户参数设置主单是否作为子单 1-是 0-否
						List<TenantSetting> tenantSettingList = tenantSettingService.find(tenantId);
						if (tenantSettingList != null && tenantSettingList.size() > 0) {
							// 取其中一条
							TenantSetting tenantSetting = tenantSettingList.get(0);
							// 1-是 0-否
							Integer asChildBill = tenantSetting.getAsChildBill();
							if (asChildBill != null && asChildBill == 1) {
								asChildBillFlag = true;
							} else {
								asChildBillFlag = false;
							}
						} else {
							asChildBillFlag = false;
						}
						// 生成子单号
						for (int i = 0; i < quantity; i++) {
							// 子单号
							String billNo = "";
							billNo = waybillNo + "-" + totalQuantity + "-";
							if (asChildBillFlag && i == 0) {
								// 如果主单作为子单则第一条子单不生成
								continue;
							} else {
								// 删除最后一个 - 号后所有字符
								billNo += (sumQuantity + i + 1);
							}
							if (billNo.length() > 30) {
								throw new CLException("t1025", MessageHelper.getMessage("t1025"));
							}
							if (values.contains(billNo)) {
								throw new CLException("t1024", MessageHelper.getMessage("t1024"));
							}
							billEntity = new WayBillChildBills();
							billEntity.setValue("tenantId", tenantId);
							billEntity.setValue("waybillNo", waybillNo);
							billEntity.setValue("branchCode", branchCode);
							billEntity.setValue("childBillNo", billNo);
							billEntity.setValue("billDetailId", billdetailid);
							childBills.add(billEntity);

							// 用于验证子单号是否重复
							values.add(billNo);
						}
						// 每次循环件数增加
						sumQuantity += quantity;
					}
				}
			}
			// else if (childbill.contains("-")) {
			// // 将子单号进行拆分
			// String[] arrays = childbill.split("-");// 拆分规则
			//
			// // 起始单号
			// Integer startIndex = Integer.parseInt(arrays[0]);
			//
			// // 结束单号
			// Integer endIndex = Integer.parseInt(arrays[1]) + 1;
			//
			// // 子单号长度
			// int length = arrays[1].length();
			// for (int i = startIndex; i < endIndex; i++) {
			// String billNo = String.format("%0" + length + "d", i);
			// if (billNo.length() > 30) {
			// throw new CLException("t1025", MessageHelper.getMessage("t1025"));
			// }
			// if (values.contains(billNo)) {
			// throw new CLException("t1024", MessageHelper.getMessage("t1024"));
			// }
			//
			// billEntity = new WayBillChildBills();
			// billEntity.setValue("tenantId", tenantId);
			// billEntity.setValue("waybillNo", waybillNo);
			// billEntity.setValue("branchCode", branchCode);
			// billEntity.setValue("childBillNo", billNo);
			// billEntity.setValue("billDetailId", billdetailid);
			// childBills.add(billEntity);
			//
			// // 用于验证子单号是否重复
			// values.add(billNo);
			// }
			// }
			else if (childbill.contains(",")) {
				// 将子单号进行拆分
				String[] arrays = childbill.split(",");// 拆分规则
				for (String string : arrays) {
					if (string.length() > 30) {
						throw new CLException("t1025", MessageHelper.getMessage("t1025"));
					}

					if (values.contains(string)) {
						throw new CLException("t1024", MessageHelper.getMessage("t1024"));
					}

					billEntity = new WayBillChildBills();
					billEntity.setValue("tenantId", tenantId);
					billEntity.setValue("waybillNo", waybillNo);
					billEntity.setValue("branchCode", branchCode);
					billEntity.setValue("childBillNo", string);
					billEntity.setValue("billDetailId", billdetailid);
					childBills.add(billEntity);

					// 用于验证子单号是否重复
					values.add(string);
				}
			} else {
				if (childbill.length() > 30) {
					throw new CLException("t1025", MessageHelper.getMessage("t1025"));
				}
				if (values.contains(childbill)) {
					throw new CLException("t1024", MessageHelper.getMessage("t1024"));
				}

				billEntity = new WayBillChildBills();
				billEntity.setValue("tenantId", tenantId);
				billEntity.setValue("waybillNo", waybillNo);
				billEntity.setValue("branchCode", branchCode);
				billEntity.setValue("childBillNo", childbill);
				billEntity.setValue("billDetailId", billdetailid);
				childBills.add(billEntity);

				// 用于验证子单号是否重复
				values.add(childbill);
			}
		}

		// 检验子单号是否重复
		boolean flag = wayBillChildBillsService.findWayBillChildBillsCount(tenantId, -1, values);
		if (flag) {
			throw new CLException("t1024", MessageHelper.getMessage("t1024"));
		}

		// 将子单号保存到数据库中
		if (childBills.size() > 0) {
			int len = childBills.size();
			List<WayBillChildBills> childBillList = new ArrayList<WayBillChildBills>();
			for (int i = 0; i < len; i++) {
				childBillList.add(childBills.get(i));
				// 每500条执行一次批量插入
				if ((i + 1) % 500 == 0) {
					wayBillChildBillsService.addWayBillChildBills(childBillList);
					childBillList.clear();
				}
			}
			// 集合余下数据保存
			if (childBillList.size() > 0) {
				wayBillChildBillsService.addWayBillChildBills(childBillList);
			}
		}

		return true;
	}

	@Override
	public Map<String, Object> saveWayBillFee(Integer tenantId, String waybillNo, String branchCode, String feeCode,
			List<? extends IDynamicEntity> entities) throws SQLException {
		// 返回结果
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("result", false);

		// 运单费用金额总和
		BigDecimal otherFee = new BigDecimal(0);
		map.put("otherFee", otherFee);

		// 费用明细数据
		if (entities == null || entities.size() == 0) {
			return map;
		}

		// 遍历费用明细
		for (IDynamicEntity fee : entities) {
			// 明细金额
			Object amount = fee.getValue("amount");
			if (amount != null) {
				// 汇总费用信息
				otherFee = otherFee.add(new BigDecimal(String.valueOf(amount)));// 除运费、保费、中转费、派件费之外的费用
			}

			if (fee.inserted()) {
				// 添加其他字段值
				fee.setValue("tenantId", tenantId);
				fee.setValue("branchCode", branchCode);
				fee.setValue("waybillNo", waybillNo);
			}
		}

		// 保存费用明细到数据库
		boolean result = dynamicEntityService.save(tenantId, feeCode, entities);
		map.put("result", result);
		map.put("otherFee", otherFee);

		return map;
	}

	@Override
	public boolean saveCustom(Integer tenantId, String branchCode, String boCode, Integer confirm, Customer customer) throws CLException,
			SQLException {
		// 获取前台传入的动态参数
		if (customer == null) {
			return false;
		}

		// 将需要添加的客户加入到数组中
		List<IDynamicEntity> customers = new ArrayList<IDynamicEntity>();

		// 客户名称
		Integer customerId = null;
		String customerName = customer.getCustomerName();

		// 新增或者更新的标识位
		String rsState = "i0";
		if (confirm == 1) {
			// 查找同名的客户的ID
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);
			paramsMap.put("branchCode", branchCode);
			paramsMap.put("customerName", customerName);

			List<IDynamicEntity> list = dynamicEntityService.find(tenantId, boCode, paramsMap);
			if (list != null && list.size() > 0) {
				customerId = list.get(0).getValue("customerId");
				rsState = "u0";
			}
		}

		// 构造寄件客户的实体
		IDynamicEntity sendCustom = new DynamicEntity();
		// 客户为必填项，故不能为空
		if (customerName != null && !"".equals(customerName)) {
			sendCustom.setValue("tenantId", tenantId);
			sendCustom.setValue("branchCode", branchCode);
			sendCustom.setValue("customerId", customerId);
			sendCustom.setValue("customerName", customerName);
			sendCustom.setRs(rsState);

			if (sendCustom.inserted()) {

				// 判断单号规则生成的customerCode 是否在pub_customer表中有记录
				List<IDynamicEntity> list = null;
				String customerCode = null;
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				do {
					customerCode = sequenceRuleService.generateSeqRuleNumber(tenantId, "pub_customer", "customercode", null);
					paramsMap.put("tenantId", tenantId);
					paramsMap.put("branchCode", branchCode);
					paramsMap.put("customerCode", customerCode);

					list = dynamicEntityService.find(tenantId, boCode, paramsMap);
				} while (CollectionUtils.isNotEmpty(list));

				sendCustom.setValue("customerCode", customerCode);
			}

			String object = customer.getContactor();
			if (object != null && !"".equals(object)) {
				sendCustom.setValue("contactor", object);
			}

			object = customer.getContactTel();
			if (object != null && !"".equals(object)) {
				sendCustom.setValue("contactTel", object);
			}

			object = customer.getReceiptProvince();
			if (object != null && !"".equals(object)) {
				sendCustom.setValue("receiptProvince", object);
			}

			object = customer.getReceiptCity();
			if (object != null && !"".equals(object)) {
				sendCustom.setValue("receiptCity", object);
			}

			object = customer.getReceiptPlace();
			if (object != null && !"".equals(object)) {
				sendCustom.setValue("receiptPlace", object);
			}

			customers.add(sendCustom);
		}

		// 未确认时需要检测客户名称是否重复
		if (confirm == 0) {
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);
			paramsMap.put("branchCode", branchCode);
			paramsMap.put("customerName", customerName);

			List<IDynamicEntity> list = dynamicEntityService.find(tenantId, boCode, paramsMap);
			if (list != null && list.size() > 0) {
				throw new CLException("t1017", MessageHelper.getMessage("t1017", new String[] { customerName }));
			}
		}

		return dynamicEntityService.save(tenantId, boCode, customers);
	}

	@Override
	public Map<String, Object> saveWayBillGoods(Integer tenantId, String branchCode, String waybillNo, String goodsCode,
			List<? extends IDynamicEntity> entities) throws SQLException {
		// 返回结果
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("result", false);

		// 运单明细表的货物件数总和
		BigDecimal totalQuantity = new BigDecimal(0);
		map.put("totalQuantity", totalQuantity);

		// 运单明细表的货物重量总和
		BigDecimal totalWeight = new BigDecimal(0);
		map.put("totalWeight", totalWeight);

		// 运单明细表的货物体积总和
		BigDecimal totalVolume = new BigDecimal(0);
		map.put("totalVolume", totalVolume);

		// 运单明细表的货物价值总和
		BigDecimal totalGoodsValue = new BigDecimal(0);
		map.put("totalGoodsValue", totalGoodsValue);

		// 运单明细表的运费总和
		BigDecimal totalFreight = new BigDecimal(0);
		map.put("totalFreight", totalFreight);

		// 运单明细表的保费总和
		BigDecimal totalInsurance = new BigDecimal(0);
		map.put("totalInsurance", totalInsurance);

		// 货物明细数据
		if (entities == null || entities.size() == 0) {
			return map;
		}

		// 遍历货物明细
		for (IDynamicEntity goods : entities) {
			// 取出货物明细ID并修正货物数据的状态
			Integer billdetailid = goods.getValue("billDetailId");
			if (billdetailid == null) {
				goods.setRs("i0");
			}

			// 新增时增加以下参数
			if (goods.inserted()) {
				goods.setValue("tenantId", tenantId);
				goods.setValue("branchCode", branchCode);
				goods.setValue("waybillNo", waybillNo);
			}

			// 删除时不需要汇总
			if (goods.deleted()) {
				continue;
			}

			// 汇总货物信息
			Object quantity = goods.getValue("quantity");
			if (quantity != null && StringUtils.isNotEmpty(quantity.toString())) {
				totalQuantity = totalQuantity.add(new BigDecimal(quantity.toString()));// 货物件数
			}

			Object weight = goods.getValue("weight");
			if (weight != null && StringUtils.isNotEmpty(weight.toString())) {
				totalWeight = totalWeight.add(new BigDecimal(weight.toString()));// 货物重量
			}

			Object volume = goods.getValue("volume");
			if (volume != null && StringUtils.isNotEmpty(volume.toString())) {
				totalVolume = totalVolume.add(new BigDecimal(volume.toString()));// 货物体积
			}

			Object goodsvalue = goods.getValue("goodsValue");
			if (goodsvalue != null && StringUtils.isNotEmpty(goodsvalue.toString())) {
				totalGoodsValue = totalGoodsValue.add(new BigDecimal(goodsvalue.toString()));// 货物价值
			}

			Object freight = goods.getValue("freight");
			if (freight != null && StringUtils.isNotEmpty(freight.toString())) {
				totalFreight = totalFreight.add(new BigDecimal(freight.toString()));// 运费
			}

			Object insurance = goods.getValue("insurance");
			if (insurance != null && StringUtils.isNotEmpty(insurance.toString())) {
				totalInsurance = totalInsurance.add(new BigDecimal(insurance.toString()));// 保费
			}
		}

		// 保存货物明细到数据库
		boolean result = dynamicEntityService.save(tenantId, goodsCode, entities);
		map.put("result", result);
		map.put("totalQuantity", totalQuantity);
		map.put("totalWeight", totalWeight);
		map.put("totalVolume", totalVolume);
		map.put("totalGoodsValue", totalGoodsValue);
		map.put("totalFreight", totalFreight);
		map.put("totalInsurance", totalInsurance);

		return map;
	}

	@Override
	public String sendWayBillDeliveryCode(String waybillNo, String telephone) throws SQLException {
		// 生成提货密码
		String password = Generator.generateTextCode(Generator.TYPE_NUM_ONLY, 6, null);

		// 短信模板
		// String message = MessageHelper.getMessage("t1007", new String[] { waybillNo, password });

		// 调用短信接口进行发送

		return password;
	}

	@Override
	public boolean checkWayBillNo(Integer tenantId, String wayBillNo) throws SQLException {
		if (StringUtil.isNullOrEmpty(wayBillNo)) {
			return true;
		}

		return StringUtil.isLetterAndNumber(wayBillNo);
	}

	@Override
	public List<WayBill> findWayBill(int tenantId, String wayBillNo) {
		WayBill wayBill = new WayBill();
		wayBill.setTenantId(tenantId);
		wayBill.setWayBillNo(wayBillNo);
		return wayBillDao.findWayBill(wayBill);
	}

	@Override
	public boolean saveImportWayBill(Integer tenantId, Integer userId, String branchCode, String wayBillCode, String goodsCode, String feeCode,
			String childBillCode, String sendSms, DynamicExchangeEntity entity) throws SQLException {
		// 获取前台传入的动态参数
		List<? extends IDynamicEntity> entities = entity.getMain();
		if (entities == null || entities.size() == 0) {
			return false;
		}

		replaceId(entities); // 将id中文替换为对应的id
		Map<String, List<IDynamicEntity>> groupWaybill = mergeWaybillInfo(entities);
		Iterator<String> it = groupWaybill.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next();
			List<IDynamicEntity> entities1 = groupWaybill.get(key);

			// 获取运单动态实体类
			IDynamicEntity dynamicEntity = entities1.get(0);

			// 运单号
			String waybillNo = dynamicEntity.getValue("waybillNo").toString();
			// 客户手机号码
			String telephone = dynamicEntity.getValue("smsMobileNo");

			// 提货密码
			String deliverypwd = "";
			if (sendSms != null && "1".equals(sendSms)) {
				deliverypwd = this.sendWayBillDeliveryCode(waybillNo, telephone);
			}

			// 寄件网点
			String senderBranchCode = (String) dynamicEntity.get("senderBranch");

			// 动态添加字段
			dynamicEntity.setValue("tenantId", tenantId);
			dynamicEntity.setValue("branchCode", senderBranchCode);
			dynamicEntity.setValue("createBranch", branchCode);
			dynamicEntity.setValue("creator", userId);
			dynamicEntity.setValue("createTime", new Date());
			dynamicEntity.setValue("state", "10");
			dynamicEntity.setValue("pickupState", "0");// 未接货
			dynamicEntity.setValue("auditState", "0");
			dynamicEntity.setValue("deliveryPwd", deliverypwd);// 提货密码
			dynamicEntity.setRs("i0");

			// 各种费用汇总
			BigDecimal totalQuantity = new BigDecimal("0.00");// 运单明细表的货物件数总和
			BigDecimal totalWeight = new BigDecimal("0.00");// 运单明细表的货物重量总和
			BigDecimal totalVolume = new BigDecimal("0.00");// 运单明细表的货物体积总和
			BigDecimal totalGoodsValue = new BigDecimal("0.00");// 运单明细表的货物价值总和
			BigDecimal totalFreight = new BigDecimal("0.00");// 运单明细表的运费总和
			BigDecimal otherFee = new BigDecimal("0.00");// 运单其他费用明细总和
			BigDecimal totalInsurance = new BigDecimal("0.00");// 运单明细表的保费总和

			// 获得所有goods的key的list
			List<ViewBizFieldMeta> goodsRows = viewBizFieldMetaService.find(tenantId, "wb_waybillgoods");
			Set<String> goodsKeys = new HashSet<String>();
			for (int i = 0, len = goodsRows.size(); i < len; i++) {
				goodsKeys.add(goodsRows.get(i).getName());
			}

			// 货物明细列表 waybillgoods
			List<IDynamicEntity> waybillGoods = new ArrayList<IDynamicEntity>();
			// 货物实体
			IDynamicEntity goodsEntity = null;
			Map<String, Object> customerParams = new HashMap<String, Object>();
			for (int i = 0, len = entities1.size(); i < len; i++) {
				// 循环得出一个waybillno下的所有的 entity（主干信息理论上都是相同的，所以运单表的信息以第一条记录为基准。这里是针对附表的信息进行处理）
				IDynamicEntity sourceEntity = entities1.get(i);
				Set<String> keySet = sourceEntity.keySet();
				goodsEntity = new DynamicEntity();
				for (String key1 : keySet) {
					if (goodsKeys.contains(key1)) {
						// 如果key在货物的基础表中，就加入goodsEntity
						goodsEntity.setValue(key1, sourceEntity.getValue(key1));
						goodsEntity.setRs("i0");
					}
				}
				waybillGoods.add(goodsEntity);
			}

			// 费用列表
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("isEnabled", 1);
			params.put("stage", 3);
			List<? extends IDynamicEntity> waybillFees = dynamicEntityService.find(tenantId, "pub_fee", params);
			for (IDynamicEntity iDynamicEntity : waybillFees) {
				iDynamicEntity.setValue("rs", "i0");
			}
			Map<String, Object> map1 = this.saveWayBillFee(tenantId, waybillNo, senderBranchCode, feeCode, waybillFees);
			otherFee = otherFee.add((BigDecimal) map1.get("otherFee"));

			// 保存货物
			Map<String, Object> map = this.saveWayBillGoods(tenantId, branchCode, waybillNo, goodsCode, waybillGoods);
			totalQuantity = totalQuantity.add((BigDecimal) map.get("totalQuantity"));
			totalWeight = totalWeight.add((BigDecimal) map.get("totalWeight"));
			totalVolume = totalVolume.add((BigDecimal) map.get("totalVolume"));
			totalGoodsValue = totalGoodsValue.add((BigDecimal) map.get("totalGoodsValue"));
			totalFreight = totalFreight.add((BigDecimal) map.get("totalFreight"));
			totalInsurance = totalInsurance.add((BigDecimal) map.get("totalInsurance"));
			// 生成各个子单号信息
			this.saveChildBill(tenantId, senderBranchCode, waybillNo, childBillCode, waybillGoods);

			// 新增库存
			this.saveStock(tenantId, senderBranchCode, waybillNo, waybillGoods);

			// 保留2位小数
			DecimalFormat decimalFormat = new DecimalFormat("0.00");

			// 运单的汇总信息
			dynamicEntity.setValue("totalQuantity", decimalFormat.format(totalQuantity));// 运单明细表的货物件数总和
			dynamicEntity.setValue("totalWeight", decimalFormat.format(totalWeight));// 运单明细表的货物重量总和
			dynamicEntity.setValue("totalVolume", decimalFormat.format(totalVolume));// 运单明细表的货物体积总和
			dynamicEntity.setValue("totalGoodsValue", decimalFormat.format(totalGoodsValue));// 运单明细表的货物价值总和
			dynamicEntity.setValue("totalFreight", decimalFormat.format(totalFreight));// 运单明细表的运费总和
			dynamicEntity.setValue("otherFee", decimalFormat.format(otherFee));// 运单其他费用明细总和
			dynamicEntity.setValue("totalInsurance", decimalFormat.format(totalInsurance));// 运单明细表的保费总和

			Object prepaidamount = dynamicEntity.getValue("prepaidAmount");
			if (prepaidamount != null && StringUtils.isNotEmpty(prepaidamount.toString())) {
				dynamicEntity.setValue("prepaidAmount", decimalFormat.format(new BigDecimal(prepaidamount.toString())));
			} else {
				dynamicEntity.setValue("prepaidAmount", new BigDecimal(0.00));
			}

			Object collectamount = dynamicEntity.getValue("collectAmount");
			if (collectamount != null && StringUtils.isNotEmpty(collectamount.toString())) {
				dynamicEntity.setValue("collectAmount", decimalFormat.format(new BigDecimal(collectamount.toString())));
			} else {
				dynamicEntity.setValue("collectAmount", new BigDecimal(0.00));
			}

			Object backpaidamount = dynamicEntity.getValue("backPaidAmount");
			if (backpaidamount != null && StringUtils.isNotEmpty(backpaidamount.toString())) {
				dynamicEntity.setValue("backPaidAmount", decimalFormat.format(new BigDecimal(backpaidamount.toString())));
			} else {
				dynamicEntity.setValue("backPaidAmount", new BigDecimal(0.00));
			}

			// 判断是否有代收货款
			boolean isExistGoodsPayment = false;

			Object goodspayment = dynamicEntity.getValue("goodsPayment");
			if (goodspayment != null && StringUtils.isNotEmpty(goodspayment.toString())) {
				if (goodspayment instanceof Integer) {
					Integer payment = (Integer) goodspayment;
					if (payment > 0) {
						isExistGoodsPayment = true;
					}
				} else if (goodspayment instanceof BigDecimal) {
					BigDecimal payment = (BigDecimal) goodspayment;
					int i = payment.compareTo(BigDecimal.ZERO);
					if (i == 1) {
						isExistGoodsPayment = true;
					}
				}
				dynamicEntity.setValue("goodsPayment", decimalFormat.format(new BigDecimal(goodspayment.toString())));
				String receiverBranchCode = dynamicEntity.getValue("receiverBranch").toString();
				Branch branch = branchService.findByCode(tenantId, receiverBranchCode);
				if (branch != null) {
					dynamicEntity.setValue("paymentState", branch.getBranchName() + ": 未收");
				}
			} else {
				dynamicEntity.setValue("goodsPayment", new BigDecimal(0.00));
			}

			// 查询寄件客户相关信息
			customerParams.put("customerName", dynamicEntity.getValue("senderCustomer"));
			customerParams.put("branchCode", dynamicEntity.getValue("senderBranch"));
			customerParams.put("contactTel", dynamicEntity.getValue("senderTel"));
			List<IDynamicEntity> customers = dynamicEntityService.find(tenantId, "pub_customer", customerParams);
			Integer customerId = null;
			IDynamicEntity customerEntity = null;
			Integer prepaidPayMethod = dynamicEntity.getValue("prepaidPayMethod");
			if (customers != null && customers.size() == 1) {
				customerEntity = customers.get(0);
				customerId = customerEntity.getValue("customerId");

				dynamicEntity.setValue("senderCustomerId", customerId);
				dynamicEntity.setValue("senderCustomer", customerEntity.getValue("customerName"));
			}

			List<IDynamicEntity> waybill = new ArrayList<IDynamicEntity>();
			waybill.add(dynamicEntity);

			dynamicEntityService.save(tenantId, wayBillCode, waybill); // 保存运单

			/*********************** 对账单操作：产生中心对账单 add by jerry.chen ********************************/
			createSheet(tenantId, senderBranchCode, waybillNo, new Date(), totalQuantity, totalWeight, totalVolume, dynamicEntity, waybillGoods,
					userId);
			/*********************** 结束对账单操作 ********************************/

			// 当支付方式为2（月结），那么将寄付金额累加到客户的欠款当中
			if (customerId != null && prepaidPayMethod == 2) {
				// customerEntity = dynamicEntityService.findById(tenantId, "pub_customer", customerId);
				if (customerEntity != null) {
					Object arreasAmountObj = customerEntity.getValue("arreasAmount");
					Double arreasamount = 0.0;
					if (arreasAmountObj != null) {
						arreasamount = NumberUtils.toDouble(arreasAmountObj.toString());
					}
					customerEntity.setValue("arreasAmount", arreasamount + NumberUtils.toDouble(prepaidamount.toString()));
					List<IDynamicEntity> customerEntitys = new ArrayList<IDynamicEntity>();
					customerEntitys.add(customerEntity);
					dynamicEntityService.update(tenantId, "pub_customer", customerEntitys);
				}
			}

			/*********************** 添加货款记录：产生中心对账单 add by vincent.deng ********************************/

			// 新增代收货款记录---记录：租户ID 操作网点 运单编号 货款状态
			if (isExistGoodsPayment) {

				Map<String, Object> param = new HashMap<String, Object>();
				param.put("tenantId", tenantId);
				param.put("branchCode", dynamicEntity.get("receiverBranch"));
				param.put("waybillNo", waybillNo);
				param.put("paymentState", 0);
				goodsPayMentCollectService.insertGoodsPaymentCollect(param);
			}
			/*********************** 结束添加货款记录操作 ********************************/
		}
		return true;
	}

	/**
	 * 用于导入的时候，将id从中文替换为英文
	 *
	 * @param entities
	 */
	@SuppressWarnings("unchecked")
	private void replaceId(List<? extends IDynamicEntity> entities) {
		for (int i = 0, len = entities.size(); i < len; i++) {
			IDynamicEntity entity = entities.get(i);
			Map<String, Object> idMap = (Map<String, Object>) entity.get("idMap");
			Set<String> keySet = idMap.keySet();
			Iterator<String> it = keySet.iterator();
			while (it.hasNext()) {
				String key = it.next();
				entity.setValue(key, idMap.get(key));
			}
		}
	}

	/**
	 * 合并一个运单号下面的其他信息
	 *
	 * @param entities
	 * @return
	 */
	private Map<String, List<IDynamicEntity>> mergeWaybillInfo(List<? extends IDynamicEntity> entities) {
		Map<String, List<IDynamicEntity>> groupWaybill = new HashMap<String, List<IDynamicEntity>>();

		for (int i = 0, len = entities.size(); i < len; i++) { // 将得到的数据集，按照 waybillno分组放入Map中
			IDynamicEntity entity = entities.get(i);
			String waybillno = entity.get("waybillNo").toString();
			if (groupWaybill.containsKey(waybillno)) { // 有这个运单的记录，就加入到map中的list中去
				groupWaybill.get(waybillno).add(entity);
			} else { // 没有就新建记录
				ArrayList<IDynamicEntity> temp = new ArrayList<IDynamicEntity>();
				temp.add(entity);
				groupWaybill.put(waybillno, temp);
			}
		}
		return groupWaybill;
	}

	@Override
	public void updateWayBillState(Integer tenantId, String branchCode, String wayBillNo, Integer state) {
		wayBillDao.updateWayBillState(tenantId, branchCode, wayBillNo, state);
	}

	@Override
	public void updateWayBillPickupState(Integer tenantId, String wayBillNo, Integer pickupState) {
		wayBillDao.updateWayBillPickupState(tenantId, wayBillNo, pickupState);
	}

	@Override
	public void savewayBillSet(int tenantId, String userId, List<Map<String, Object>> setlist) {
		for (Map<String, Object> set : setlist) {
			int success = 0;
			// 更新语句
			success = wayBillDao.updateWayBillSet(set);
			// 更新语句success ==0表示更新不成功
			if (success == 0) {
				wayBillDao.saveWayBillSet(set);
			}
		}
	}

	@Override
	public List<IDynamicEntity> findWayBillSet(int tenantId, String userId) {
		return wayBillDao.findWayBillSet(tenantId, userId);
	}

	@Override
	public List<IDynamicEntity> findBizConfig(Integer tenantId, int businessType, String boCode) {
		List<IDynamicEntity> list = wayBillDao.findBizConfig(tenantId, businessType, boCode);
		if (list == null || list.isEmpty()) {
			return list;
		}

		// 查询业务属性列表
		List<BizFieldMeta> bizFieldMetas = bizFieldMetaService.find(tenantId, boCode, 0);
		if (bizFieldMetas == null || bizFieldMetas.isEmpty()) {
			return list;
		}

		// 填充fieldName属性
		String fieldCode = null;
		for (Map<String, Object> entity : list) {
			fieldCode = (String) entity.get("fieldCode");
			for (BizFieldMeta meta : bizFieldMetas) {
				if (fieldCode.equals(meta.getFieldCode())) {
					entity.put("fieldName", meta.getFieldName());
					break;
				}
			}
		}

		return list;
	}

	@Override
	public List<IDynamicEntity> findWayBills(Integer tenantId, List<String> waybillNos) {
		return wayBillDao.findWayBills(tenantId, waybillNos);
	}

	@Override
	public List<WayBill> findWayBillWithBranchCode(WayBill wayBill) {
		return wayBillDao.findWayBillWithBranchCode(wayBill);
	}

	@Override
	public List<WayBill> findWayBills(WayBill wayBill) {
		return wayBillDao.findWayBill(wayBill);
	}

	@Override
	public void updateWayBillCashState(Integer tenantId, String wayBillNo, Integer prepaidAuditState, Integer collectAuditState) throws SQLException {
		System.out.println(prepaidAuditState + ":" + collectAuditState);
		wayBillDao.updateWayBillCashState(tenantId, wayBillNo, prepaidAuditState, collectAuditState);
	}

	@Override
	public void updateTroubleCountReduce(Integer tenantId, String wayBillNo) throws Exception {
		wayBillDao.updateTroubleCountReduce(tenantId, wayBillNo);
	}

	@Override
	public void updateTroubleCountAdd(Integer tenantId, String wayBillNo) throws Exception {
		wayBillDao.updateTroubleCountAdd(tenantId, wayBillNo);
	}

	@Override
	public void updateTroubleCountZero(Integer tenantId, String wayBillNo, Integer troubleCount) {
		wayBillDao.updateTroubleCountZero(tenantId, wayBillNo, troubleCount);
	}

	private void createSheet(Integer tenantId, String senderBranchCode, String waybillNo, Date date, BigDecimal totalQuantity,
			BigDecimal totalWeight, BigDecimal totalVolume, IDynamicEntity dynamicEntity, List<? extends IDynamicEntity> waybillGoods, Integer userId)
			throws SQLException {
		// 租户ID、账单编号、操作网点、财务中心、运单编号、账单时间、来源 - ?、
		// 件数、重量、体积、寄件网点、目的地、运输方式、收货方式、送货方式、代收货款、到付款、回单备注、上一站、上一站财务中心、下一站、下一站财务中心
		// 中转费、派件费、到付/货款手续费
		AccountSheet sheet = new AccountSheet();
		sheet.setTenantId(tenantId);
		sheet.setBranchCode(senderBranchCode);

		String center = pettyCashBookService.findCenter(tenantId, senderBranchCode);
		sheet.setCenter(StringUtils.isNotBlank(center) ? center : senderBranchCode);
		sheet.setWaybillNo(waybillNo);
		sheet.setCreateTime(date);
		sheet.setSheetNo(getSheetNo(tenantId));

		if (totalQuantity != null) {
			sheet.setQuantity(totalQuantity.intValue());
		}
		if (totalWeight != null) {
			sheet.setWeight(totalWeight.doubleValue());
		}
		if (totalVolume != null) {
			sheet.setVolume(totalVolume.doubleValue());
		}
		sheet.setDataFrom(ACCOUNTSHEET_DATAFROM);
		sheet.setSenderBranch(senderBranchCode);
		sheet.setReceiverDestination(dynamicEntity.get("receiverDestination").toString());
		sheet.setReceiverBranch(dynamicEntity.get("receiverBranch").toString());
		sheet.setTransportTypeId(Integer.valueOf(dynamicEntity.get("transportTypeId").toString()));
		sheet.setPickupMethodId(Integer.valueOf(dynamicEntity.get("pickupMethodId").toString()));
		sheet.setShippingMethodId(Integer.valueOf(dynamicEntity.get("shippingMethodId").toString()));

		// 当前网点设置成上一站与上一站财务中心
		sheet.setPreSiteCode(senderBranchCode);
		sheet.setPreSiteCenter(StringUtils.isNotBlank(center) ? center : senderBranchCode);
		// 目的网点设置为下一站与下一站财务中心
		String nextSite = dynamicEntity.get("receiverBranch").toString();
		sheet.setNextSiteCode(nextSite);
		String nextCenter = pettyCashBookService.findCenter(tenantId, nextSite);
		sheet.setNextSiteCenter(StringUtils.isNotBlank(nextCenter) ? nextCenter : nextSite);

		if (dynamicEntity.get("goodsPayment") != null && !"".equals(dynamicEntity.get("goodsPayment"))) {
			sheet.setGoodsPayment(Double.valueOf(dynamicEntity.get("goodsPayment").toString()));
		}
		if (dynamicEntity.get("collectAmount") != null && !"".equals(dynamicEntity.get("collectAmount"))) {
			sheet.setCollectAmount(Double.valueOf(dynamicEntity.get("collectAmount").toString()));
		}
		if (dynamicEntity.get("backBillNo") != null) {
			sheet.setBackBillRemark("1");
		} else {
			sheet.setBackBillRemark("0");
		}

		String calFeeMode = null;
		String goodsTypeId = null;

		// 计算中转费和派件费总和
		double transferFee = 0;
		double deliveryFee = 0;
		for (IDynamicEntity waybillGood : waybillGoods) {
			Object transferFeeObj = waybillGood.get("transferFee");
			Object deliveryFeeObj = waybillGood.get("deliveryFee");
			Object calFeeModeObj = waybillGood.get("calFeeMode");
			Object goodsTypeIdObj = waybillGood.get("goodsTypeId");

			if (calFeeModeObj != null && !"".equals(calFeeModeObj)) {
				calFeeMode = waybillGood.get("calFeeMode").toString();
			}
			if (goodsTypeIdObj != null && !"".equals(goodsTypeIdObj)) {
				goodsTypeId = waybillGood.get("goodsTypeId").toString();
			}
			if (transferFeeObj != null && !"".equals(transferFeeObj)) {
				transferFee += Double.valueOf(transferFeeObj.toString());
			}
			if (deliveryFeeObj != null && !"".equals(deliveryFeeObj)) {
				deliveryFee += Double.valueOf(deliveryFeeObj.toString());
			}
		}
		sheet.setArTransferFee(transferFee);
		sheet.setApDeliveryFee(deliveryFee);

		if (StringUtils.isNotBlank(calFeeMode)) {
			sheet.setCalFeeMode(Integer.valueOf(calFeeMode));
		}
		if (StringUtils.isNotBlank(goodsTypeId)) {
			sheet.setGoodsTypeId(Integer.valueOf(goodsTypeId));
		}
		// 计算到付、货款手续费
		Map<String, Object> serviceFeeParamsMap = new HashMap<String, Object>();
		serviceFeeParamsMap.put("branchCode", sheet.getCenter());
		List<IDynamicEntity> serviceFees = dynamicEntityService.find(tenantId, "pub_servicefee", serviceFeeParamsMap);
		for (IDynamicEntity fee : serviceFees) {
			String serviceFeeCode = fee.get("feeCode").toString();
			double rate = Double.valueOf(fee.get("rate").toString());
			if ("CL5".equals(serviceFeeCode)) {
				sheet.setArCollectFee(sheet.getCollectAmount() * rate);
			} else if ("CL6".equals(serviceFeeCode)) {
				sheet.setArGoodsPaymentFee(sheet.getGoodsPayment() * rate);
			}
		}

		sheet.setLastModifier(userId);
		sheet.setLastModifyBranch(senderBranchCode);
		sheet.setLastModifyTime(date);
		if (dynamicEntity.inserted()) {
			sheet.setSheetState(0);
			sheet.setConfirmState(0);
		}

		// 生成预付款记录
		if (dynamicEntity.inserted()) {
			advanceRecordService.saveAdvanceRecord(sheet, false);
		} else if (dynamicEntity.updated()) {
			accountSheetService.updateFees(sheet);
		}

		if (sheet.getSheetState() == null) {
			sheet.setSheetState(0);
		}
		if (sheet.getConfirmState() == null) {
			sheet.setConfirmState(0);
		}
		// 生成对账单
		accountSheetService.add(sheet);
	}
}
