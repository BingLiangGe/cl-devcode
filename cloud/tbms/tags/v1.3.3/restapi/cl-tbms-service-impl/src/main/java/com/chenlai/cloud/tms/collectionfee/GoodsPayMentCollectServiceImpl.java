/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.backbill.IBackBillDao;

/**
 * 代收货款的实现类
 * 
 * @author Vincent.deng
 */
@Service("goodsPayMentCollectService")
public class GoodsPayMentCollectServiceImpl implements IGoodsPayMentCollectService {

	@Autowired
	private IGoodsPayMentCollectDao goodsPayMentCollectDao;

	@Autowired
	IBackBillDao backBillDao;

	@Autowired
	private IBizLogService bizLogService;

	@Override
	public List<IDynamicEntity> findWayBillDetail(String wayBillNo, Integer tenantId) {
		List<IDynamicEntity> wayBillDetail = goodsPayMentCollectDao.findWayBillDetail(wayBillNo, tenantId);
		List<IDynamicEntity> wayBillGoods = goodsPayMentCollectDao.findWayBillGoods(wayBillNo, tenantId);

		String goodsName = "";
		int quantity = 0;
		for (Map<String, Object> good : wayBillGoods) {
			if ((String) good.get("goodsName") != null) {
				goodsName += (String) good.get("goodsName") + "*";
				quantity += (int) good.get("quantity");
			}
		}
		if (goodsName != null && goodsName.contains("*")) {
			goodsName = goodsName.substring(0, goodsName.length() - 1);
		}

		for (Map<String, Object> wayBill : wayBillDetail) {
			wayBill.put("goodsName", goodsName);
			wayBill.put("quantity", quantity);
		}

		return wayBillDetail;
	}

	@Override
	public List<IDynamicEntity> findWayBill(String wayBillNo, Integer tenantId) {
		List<IDynamicEntity> wayBill = null;
		wayBill = goodsPayMentCollectDao.findWayBill(wayBillNo, tenantId);

		// 派件登记---查询 未做送货登记时的运单信息
		if (wayBill.size() == 0) {
			wayBill = goodsPayMentCollectDao.findWayBillbyNo(wayBillNo, tenantId);
		}
		return wayBill;
	}

	@Override
	public List<IDynamicEntity> findWayBillGoods(String wayBillNo, Integer tenantId) {
		List<IDynamicEntity> wayBillGoods = goodsPayMentCollectDao.findWayBillGoods(wayBillNo, tenantId);
		return wayBillGoods;
	}

	@Override
	public boolean saveSendPiecesFee(List<Map<String, Object>> paramslist) {

		boolean saveOk = false;
		int result = 0;
		int results = 0;
		for (Map<String, Object> params : paramslist) {

			result = goodsPayMentCollectDao.saveSendPiecesFee(params);
			results += result;

			Object paymentstate = params.get("paymentState");
			int paymentState = Integer.valueOf(paymentstate.toString());

			if (paymentState == 2) {
				Map<String, Object> goodspaymentaccount = new HashMap<String, Object>();
				goodspaymentaccount.put("tenantId", params.get("tenantId"));
				goodspaymentaccount.put("branchCode", params.get("branchCodeCollect"));
				goodspaymentaccount.put("waybillNo", params.get("waybillNo"));
				goodspaymentaccount.put("payAmount", params.get("collectAmount"));
				goodspaymentaccount.put("payMethod", params.get("payMethod"));
				goodspaymentaccount.put("targetCollectState", 0);
				goodspaymentaccount.put("payTarget", params.get("payTarget"));
				goodspaymentaccount.put("collectDifference", params.get("collectDifference"));

				goodsPayMentCollectDao.saveGoodsPayMentAccount(goodspaymentaccount);
			}
		}
		if (results > 0) {
			saveOk = true;
		}
		return saveOk;
	}

	@Override
	public List<IDynamicEntity> findSendGoodsPay(Map<String, Object> params) {
		return goodsPayMentCollectDao.findSendGoodsPay(params);
	}

	@Override
	public boolean confirmsendgoodspay(List<Map<String, Object>> paramslist) {

		boolean saveOk = false;
		int result = 0;
		int results = 0;
		int size = 0;
		for (Map<String, Object> params : paramslist) {
			result = goodsPayMentCollectDao.confirmsendgoodspay(params);
			results += result;
			size++;

			Map<String, Object> goodspaymentaccount = new HashMap<String, Object>();
			goodspaymentaccount.put("tenantId", params.get("tenantId"));
			goodspaymentaccount.put("branchCode", params.get("branchCode"));
			goodspaymentaccount.put("waybillNo", params.get("waybillNo"));
			goodspaymentaccount.put("payAmount", params.get("payAmount"));
			goodspaymentaccount.put("payMethod", params.get("payMethod"));
			goodspaymentaccount.put("targetCollectState", 0);
			goodspaymentaccount.put("payTarget", params.get("payTarget"));
			goodspaymentaccount.put("collectDifference", params.get("collectDifference"));

			goodsPayMentCollectDao.saveGoodsPayMentAccount(goodspaymentaccount);
		}
		if (results == size) {
			saveOk = true;
		}
		return saveOk;
	}

	@Override
	public List<IDynamicEntity> findSendGoodsPayId(String wayBillNo, Integer tenantId) {

		return goodsPayMentCollectDao.findSendGoodsPayid(wayBillNo, tenantId);
	}

	@Override
	public List<IDynamicEntity> findSendGoodsPayInfo(Map<String, Object> params) {

		return goodsPayMentCollectDao.findsendGoodsPayInfo(params);
	}

	@Override
	public boolean modiflySendGoodsPay(List<Map<String, Object>> paramslist) {
		boolean saveOk = false;
		int result = 0;
		int results = 0;

		// // 记录操作日志 前方法 ---查找日志
		// List<Map<String, Object>> oldValues = bizLogService.bizLogBefore(paramslist, ctenantId, "fin_goodspaymentcollect_sendgoodspayfeemodify");

		for (Map<String, Object> params : paramslist) {
			result = goodsPayMentCollectDao.modifygoodspaymentcollect(params);
			results += result;
			String waybillNo = (String) params.get("waybillNo");
			Object tenantid = params.get("tenantId");
			int tenantId = (int) tenantid;

			Object paymentstate = params.get("paymentState");
			int paymentState = Integer.valueOf(paymentstate.toString());

			if (paymentState == 1) {
				List<IDynamicEntity> entityList = goodsPayMentCollectDao.findCount(waybillNo, tenantId);

				int count = 0;
				for (Map<String, Object> entity : entityList) {
					long num = (long) entity.get("num");
					count = (int) num;
				}
				if (count == 0) {
					goodsPayMentCollectDao.deleteGoodsPaymentaCcount(waybillNo, tenantId);

					Map<String, Object> goodspaymentaccount = new HashMap<String, Object>();
					goodspaymentaccount.put("tenantId", params.get("tenantId"));
					goodspaymentaccount.put("branchCode", params.get("branchCode"));
					goodspaymentaccount.put("waybillNo", params.get("waybillNo"));
					goodspaymentaccount.put("payAmount", params.get("collectAmount"));
					goodspaymentaccount.put("payMethod", params.get("payMethod"));
					goodspaymentaccount.put("targetCollectState", 0);
					goodspaymentaccount.put("payTarget", params.get("payTarget"));
					goodspaymentaccount.put("collectDifference", params.get("collectDifference"));

					goodsPayMentCollectDao.saveGoodsPayMentAccount(goodspaymentaccount);
				}
			}
		}
		if (results > 0) {
			saveOk = true;
			// 记录操作日志 后方法--保存操作日志
			// bizLogService.bizLogAfter(oldValues, paramslist, ctenantId, "fin_goodspaymentcollect_sendgoodspayfeemodify", userId, userCode,
			// BizLogAction.UPDATE);
		}
		return saveOk;
	}

	@Override
	public List<IDynamicEntity> findCount(String wayBillNo, Integer tenantId) {
		return goodsPayMentCollectDao.findCount(wayBillNo, tenantId);
	}

	@Override
	public boolean deleteGoodsPaymentCollect(String waybillNo, Integer tenantId) {

		List<IDynamicEntity> entityList = goodsPayMentCollectDao.findCount(waybillNo, tenantId);
		int count = 0;
		boolean deleteIsOk = false;

		for (Map<String, Object> entity : entityList) {
			long num = (long) entity.get("num");
			count = (int) num;
		}
		if (count == 0) {
			goodsPayMentCollectDao.deleteGoodPaymentCollect(waybillNo, tenantId);
			goodsPayMentCollectDao.deleteGoodsPaymentaCcount(waybillNo, tenantId);
			deleteIsOk = true;
		}
		return deleteIsOk;
	}

	@Override
	public List<IDynamicEntity> findPaymentMonitor(Map<String, Object> params) {

		List<IDynamicEntity> wayBillList = goodsPayMentCollectDao.findWaybillNo(params);

		Object tenantid = params.get("tenantId");
		int tenantId = (int) tenantid;
		List<String> waybills = new ArrayList<String>();

		for (Map<String, Object> wayBill : wayBillList) {
			if (wayBill.get("waybillNo") != null) {
				String waybillNo = (String) wayBill.get("waybillNo");
				waybills.add(waybillNo);

				List<IDynamicEntity> wayBillGoods = goodsPayMentCollectDao.findWayBillGoods(waybillNo, tenantId);

				String goodsName = "";
				for (Map<String, Object> good : wayBillGoods) {
					if ((String) good.get("goodsName") != null) {
						goodsName += (String) good.get("goodsName") + "*";
					}
				}
				if (goodsName != null && goodsName.contains("*")) {
					goodsName = goodsName.substring(0, goodsName.length() - 1);
				}

				wayBill.put("goodsName", goodsName);

				List<IDynamicEntity> goodsPayMentCollectList = goodsPayMentCollectDao.findPaymentMonitor(waybillNo, tenantId);

				for (Map<String, Object> goodsPayMentCollect : goodsPayMentCollectList) {
					if (wayBill.get("waybillNo").equals(goodsPayMentCollect.get("waybillNo"))) {
						wayBill.put("nowbranchcode", goodsPayMentCollect.get("locationBranch"));
						wayBill.put("paymentState", goodsPayMentCollect.get("status"));
						wayBill.put("collectAmount", goodsPayMentCollect.get("realAmount"));
						wayBill.put("paytime", goodsPayMentCollect.get("paytime"));
						wayBill.put("collectDifference", goodsPayMentCollect.get("collectDifference"));
						wayBill.put("businessMan", goodsPayMentCollect.get("businessMan"));
						wayBill.put("route", goodsPayMentCollect.get("route"));
					}
				}
			}
		}

		List<IDynamicEntity> wayBillListNotpayList = goodsPayMentCollectDao.findWaybillNotpay(params);

		for (Map<String, Object> wayBillListNotpay : wayBillListNotpayList) {
			DynamicEntity entitys = new DynamicEntity();
			String waybillNo = (String) wayBillListNotpay.get("waybillNo");
			if (waybillNo != null) {
				List<IDynamicEntity> settlementcenterList = goodsPayMentCollectDao.findWaybillNotpaysettlementcenter(waybillNo, tenantId);
				for (Map<String, Object> settlementcenter : settlementcenterList) {
					wayBillListNotpay.put("sendsettlementcenter", settlementcenter.get("sendsettlementcenter"));
					wayBillListNotpay.put("receiversettlementcenter", settlementcenter.get("receiversettlementcenter"));
				}

				List<IDynamicEntity> wayBillGoods = goodsPayMentCollectDao.findWayBillGoods(waybillNo, tenantId);

				String goodsname = "";
				for (Map<String, Object> wgood : wayBillGoods) {
					if ((String) wgood.get("goodsName") != null) {
						goodsname += (String) wgood.get("goodsName") + "*";
					}
				}
				if (goodsname != null && goodsname.contains("*")) {
					goodsname = goodsname.substring(0, goodsname.length() - 1);
				}
				wayBillListNotpay.put("goodsName", goodsname);

				entitys.put("waybillNo", wayBillListNotpay.get("waybillNo"));
				entitys.put("goodsPayment", wayBillListNotpay.get("goodsPayment"));
				entitys.put("nowbranchcode", wayBillListNotpay.get("receiverBranch"));
				entitys.put("paymentState", "未收");
				entitys.put("createTime", wayBillListNotpay.get("createTime"));
				entitys.put("senderCustomer", wayBillListNotpay.get("senderCustomer"));
				entitys.put("receiverCustomer", wayBillListNotpay.get("receiverCustomer"));

				entitys.put("senderBranch", wayBillListNotpay.get("senderBranch"));
				entitys.put("sendsettlementcenter", wayBillListNotpay.get("sendsettlementcenter"));
				entitys.put("receiverBranch", wayBillListNotpay.get("receiverBranch"));

				entitys.put("receiversettlementcenter", wayBillListNotpay.get("receiversettlementcenter"));
				entitys.put("sendsettlementcenter", wayBillListNotpay.get("sendsettlementcenter"));
				entitys.put("goodsName", wayBillListNotpay.get("goodsName"));

				wayBillList.add(entitys);

			}
		}

		return wayBillList;
	}

	@Override
	public List<IDynamicEntity> findPaymentSearch(Map<String, Object> params) {

		String monitorBranch = (String) params.get("monitorBranch");
		String monitorBranchcode = monitorBranch;
		List<String> branchCodeList = new ArrayList<String>();
		if (monitorBranchcode != null) {
			branchCodeList.add(monitorBranchcode);
		} else {
			String branchCode = (String) params.get("branchCode");
			Object tenantid = params.get("tenantId");
			int tenantId = (int) tenantid;
			branchCodeList = backBillDao.findbranchCode(tenantId, branchCode);
		}
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		// 循环查询每个网点的货款情况
		for (String branchCode : branchCodeList) {
			params.put("branchCode", branchCode);

			DynamicEntity entity = new DynamicEntity();
			entity.put("monitorBranch", branchCode);

			// 票数和货款总数
			List<String> allwayBillNos = new ArrayList<String>();
			BigDecimal allGoodspay = new BigDecimal(Double.toString(0.00));
			// 未收--- 统计票数和货款
			// 查找 已登记，但状态是派件已收
			List<IDynamicEntity> uncollectedwayBillNosEntity = goodsPayMentCollectDao.findUncollectedBillNo(params);
			// 查找 已签收，未付款的
			List<IDynamicEntity> uncollectedEntity = goodsPayMentCollectDao.findUncollectedBillNotwo(params);
			List<String> uncollectedwayBillNos = new ArrayList<String>();
			BigDecimal uncollectedGoodspay = new BigDecimal(Double.toString(0.00));
			if (uncollectedwayBillNosEntity.size() > 0) {

				for (Map<String, Object> uncollectedwayBill : uncollectedwayBillNosEntity) {
					String waybillNo = (String) uncollectedwayBill.get("waybillNo");
					uncollectedwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数
					Object paymount = uncollectedwayBill.get("payAmount");
					BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
					uncollectedGoodspay = uncollectedGoodspay.add(bigDecimalpay);
					allGoodspay = allGoodspay.add(bigDecimalpay);// 总数
				}
			}
			if (uncollectedEntity.size() > 0) {
				for (Map<String, Object> unentity : uncollectedEntity) {
					String waybillNo = (String) unentity.get("waybillNo");
					uncollectedwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数

					Object paymount = unentity.get("goodsPayment");
					// double payAmount = Double.parseDouble(paymount.toString());
					// uncollectedGoodspay += payAmount;
					// allGoodspay += payAmount;// 总数
					BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
					uncollectedGoodspay = uncollectedGoodspay.add(bigDecimalpay);
					allGoodspay = allGoodspay.add(bigDecimalpay);
				}
			}
			entity.setValue("uncollectedBillNo", uncollectedwayBillNos.size());// 网点未收 票数
			entity.setValue("uncollectedgoodsPay", uncollectedGoodspay.doubleValue());// 网点未收 货款
			entity.setValue("uncollectedwaybillNos", uncollectedwayBillNos);// 网点 未收票数运单号

			if (uncollectedwayBillNosEntity.size() == 0 && uncollectedEntity.size() == 0) {
				entity.setValue("uncollectedBillNo", 0);// 网点未收 票数
				entity.setValue("uncollectedgoodsPay", 0);// 网点未收 货款
				entity.setValue("uncollectedwaybillNos", null);// 网点 未收票数运单号
			}

			// 已收未付---统计票数和货款

			List<IDynamicEntity> collectedUnGivenwayBillNosEntity = goodsPayMentCollectDao.findcollectedUnGivenBillNo(params);
			List<String> collectedUnGivenwayBillNos = new ArrayList<String>();
			// double collectedUnGivenGoodspay = 0;
			BigDecimal collectedUnGivenGoodspay = new BigDecimal(Double.toString(0.00));
			if (collectedUnGivenwayBillNosEntity.size() > 0) {
				for (Map<String, Object> collectedUnGivenwayBill : collectedUnGivenwayBillNosEntity) {
					String waybillNo = (String) collectedUnGivenwayBill.get("waybillNo");
					collectedUnGivenwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数

					Object paymount = collectedUnGivenwayBill.get("payAmount");
					// double payAmount = Double.parseDouble(paymount.toString());
					// collectedUnGivenGoodspay += payAmount;
					// allGoodspay += payAmount;// 总数
					BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
					collectedUnGivenGoodspay = collectedUnGivenGoodspay.add(bigDecimalpay);
					allGoodspay = allGoodspay.add(bigDecimalpay);
				}
				entity.setValue("collectedUnGivenBillNo", collectedUnGivenwayBillNos.size());// 已收未付 网点票数
				entity.setValue("collectedUnGivengoodsPay", collectedUnGivenGoodspay.doubleValue());// 网点已收未付 货款
				entity.setValue("collectedUnGivenwaybillNos", collectedUnGivenwayBillNos);// 网点 已收未付票数运单号
			} else {
				entity.setValue("collectedUnGivenBillNo", 0);// 网点未收 票数
				entity.setValue("collectedUnGivengoodsPay", 0);// 网点未收 货款
				entity.setValue("collectedUnGivenwaybillNos", null);// 网点 未收票数运单号
			}

			// 已收已付---统计票数和货款

			List<IDynamicEntity> collectedGivenwayBillNosEntity = goodsPayMentCollectDao.findcollectedGivenBillNo(params);
			if (collectedGivenwayBillNosEntity.size() > 0) {
				List<String> collectedGivenwayBillNos = new ArrayList<String>();
				// double collectedGivenGoodspay = 0;
				BigDecimal collectedGivenGoodspay = new BigDecimal(Double.toString(0.00));

				for (Map<String, Object> collectedGivenwayBill : collectedGivenwayBillNosEntity) {
					String waybillNo = (String) collectedGivenwayBill.get("waybillNo");
					collectedGivenwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数

					Object paymount = collectedGivenwayBill.get("payAmount");
					// double payAmount = Double.parseDouble(paymount.toString());
					// collectedGivenGoodspay += payAmount;
					// allGoodspay += payAmount;// 总数
					BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
					collectedGivenGoodspay = collectedGivenGoodspay.add(bigDecimalpay);
					allGoodspay = allGoodspay.add(bigDecimalpay);
				}
				entity.setValue("collectedGivenBillNo", collectedGivenwayBillNos.size());// 已收已付 网点票数
				entity.setValue("collectedGivengoodsPay", collectedGivenGoodspay.doubleValue());// 网点已收已付 货款
				entity.setValue("collectedGivenwaybillNos", collectedGivenwayBillNos);// 网点 已收已付票数运单号
			} else {
				entity.setValue("collectedGivenBillNo", 0);// 网点未收 票数
				entity.setValue("collectedGivengoodsPay", 0);// 网点未收 货款
				entity.setValue("collectedGivenwaybillNos", null);// 网点 未收票数运单号
			}

			// 票数和货款总数
			if (allwayBillNos.size() > 0) {
				entity.setValue("TotalbillNos", allwayBillNos.size());// 总票数
				entity.setValue("goodsPay", allGoodspay.doubleValue());// 总货款
				entity.setValue("totalwaybillNos", allwayBillNos);// 运单号
			} else {
				entity.setValue("TotalbillNos", 0);// 总票数
				entity.setValue("goodsPay", 0);// 总货款
				entity.setValue("totalwaybillNos", null);// 运单号
			}

			result.add(entity);
		}

		return result;
	}

	@Override
	public List<IDynamicEntity> findPaymentMonitorbyNos(Map<String, Object> params, List<String> waybillNos) {
		List<IDynamicEntity> wayBillList = goodsPayMentCollectDao.findWaybillNo(params);

		Object tenantid = params.get("tenantId");
		int tenantId = (int) tenantid;
		List<String> waybills = new ArrayList<String>();

		for (Map<String, Object> wayBill : wayBillList) {
			if (wayBill.get("waybillNo") != null) {
				String waybillNo = (String) wayBill.get("waybillNo");
				waybills.add(waybillNo);

				List<IDynamicEntity> wayBillGoods = goodsPayMentCollectDao.findWayBillGoods(waybillNo, tenantId);

				String goodsName = "";
				for (Map<String, Object> good : wayBillGoods) {
					if ((String) good.get("goodsName") != null) {
						goodsName += (String) good.get("goodsName") + "*";
					}
				}
				if (goodsName != null && goodsName.contains("*")) {
					goodsName = goodsName.substring(0, goodsName.length() - 1);
				}

				wayBill.put("goodsName", goodsName);

				List<IDynamicEntity> goodsPayMentCollectList = goodsPayMentCollectDao.findPaymentMonitor(waybillNo, tenantId);

				for (Map<String, Object> goodsPayMentCollect : goodsPayMentCollectList) {
					if (wayBill.get("waybillNo").equals(goodsPayMentCollect.get("waybillNo"))) {
						wayBill.put("nowbranchcode", goodsPayMentCollect.get("locationBranch"));
						wayBill.put("paymentState", goodsPayMentCollect.get("status"));
						wayBill.put("collectAmount", goodsPayMentCollect.get("realAmount"));
						wayBill.put("paytime", goodsPayMentCollect.get("paytime"));
						wayBill.put("collectDifference", goodsPayMentCollect.get("collectDifference"));
						wayBill.put("businessMan", goodsPayMentCollect.get("businessMan"));
						wayBill.put("route", goodsPayMentCollect.get("route"));
					}
				}
			}
		}

		List<IDynamicEntity> wayBillListNotpayList = goodsPayMentCollectDao.findWaybillNotpay(params);

		for (Map<String, Object> wayBillListNotpay : wayBillListNotpayList) {
			DynamicEntity entitys = new DynamicEntity();
			String waybillNo = (String) wayBillListNotpay.get("waybillNo");
			if (waybillNo != null) {
				List<IDynamicEntity> settlementcenterList = goodsPayMentCollectDao.findWaybillNotpaysettlementcenter(waybillNo, tenantId);
				for (Map<String, Object> settlementcenter : settlementcenterList) {
					wayBillListNotpay.put("sendsettlementcenter", settlementcenter.get("sendsettlementcenter"));
					wayBillListNotpay.put("receiversettlementcenter", settlementcenter.get("receiversettlementcenter"));
				}

				List<IDynamicEntity> wayBillGoods = goodsPayMentCollectDao.findWayBillGoods(waybillNo, tenantId);

				String goodsname = "";
				for (Map<String, Object> wgood : wayBillGoods) {
					if ((String) wgood.get("goodsName") != null) {
						goodsname += (String) wgood.get("goodsName") + "*";
					}
				}
				if (goodsname != null && goodsname.contains("*")) {
					goodsname = goodsname.substring(0, goodsname.length() - 1);
				}
				wayBillListNotpay.put("goodsName", goodsname);

				entitys.put("waybillNo", wayBillListNotpay.get("waybillNo"));
				entitys.put("goodsPayment", wayBillListNotpay.get("goodsPayment"));
				entitys.put("nowbranchcode", wayBillListNotpay.get("receiverBranch"));
				entitys.put("paymentState", "未收");
				entitys.put("createTime", wayBillListNotpay.get("createTime"));
				entitys.put("senderCustomer", wayBillListNotpay.get("senderCustomer"));
				entitys.put("receiverCustomer", wayBillListNotpay.get("receiverCustomer"));

				entitys.put("senderBranch", wayBillListNotpay.get("senderBranch"));
				entitys.put("sendsettlementcenter", wayBillListNotpay.get("sendsettlementcenter"));
				entitys.put("receiverBranch", wayBillListNotpay.get("receiverBranch"));

				entitys.put("receiversettlementcenter", wayBillListNotpay.get("receiversettlementcenter"));
				entitys.put("sendsettlementcenter", wayBillListNotpay.get("sendsettlementcenter"));
				entitys.put("goodsName", wayBillListNotpay.get("goodsName"));

				wayBillList.add(entitys);

			}
		}

		return wayBillList;
	}
}
