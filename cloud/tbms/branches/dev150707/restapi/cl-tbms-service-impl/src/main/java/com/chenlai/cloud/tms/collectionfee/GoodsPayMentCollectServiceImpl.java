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
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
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
	private IGoodsPayMentAccountDao goodsPayMentAccountDao;

	@Autowired
	IBackBillDao backBillDao;

	@Autowired
	private IBizLogService bizLogService;

	@Autowired
	private IBranchService branchService;

	private static final String WEIFU = ": 未付";// 贷款状态：未付

	private static final String PAIJIANYISHOU = ": 未收";// 贷款状态：未收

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

			// 当货款表存在记录时，更新记录
			if (params.get("collectId") != null) {
				result = goodsPayMentCollectDao.updateSendPiecesFee(params);
			} else {
				// 当货款表不存在记录时，插入记录
				result = goodsPayMentCollectDao.saveSendPiecesFee(params);
			}
			results += result;

			Object tenantId = params.get("tenantId");
			Object branchCodeCollect = params.get("branchCodeCollect");
			Object waybillNo = params.get("waybillNo");
			Object paymentstate = params.get("paymentState");
			int paymentState = Integer.valueOf(paymentstate.toString());
			String state = "";// 记录运单货款状态
			if (paymentState == 2) {
				Map<String, Object> goodspaymentaccount = new HashMap<String, Object>();
				goodspaymentaccount.put("tenantId", tenantId);
				goodspaymentaccount.put("branchCode", branchCodeCollect);
				goodspaymentaccount.put("waybillNo", waybillNo);
				goodspaymentaccount.put("payAmount", params.get("collectAmount"));
				goodspaymentaccount.put("payMethod", params.get("payMethod"));
				goodspaymentaccount.put("targetCollectState", 0);
				goodspaymentaccount.put("payTarget", params.get("payTarget"));
				goodspaymentaccount.put("collectDifference", params.get("collectDifference"));

				goodsPayMentCollectDao.saveGoodsPayMentAccount(goodspaymentaccount);
				state = WEIFU;// 登记网点未付
			} else {
				state = PAIJIANYISHOU;// 登记网点 未收
			}
			this.updateWaybillPaymentState(waybillNo.toString(), (Integer) tenantId, branchCodeCollect.toString(), state);// 更新运单贷款状态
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

			Object tenantId = params.get("tenantId");
			Object branchCode = params.get("branchCode");
			Object waybillNo = params.get("waybillNo");
			Map<String, Object> goodspaymentaccount = new HashMap<String, Object>();
			goodspaymentaccount.put("tenantId", tenantId);
			goodspaymentaccount.put("branchCode", branchCode);
			goodspaymentaccount.put("waybillNo", waybillNo);
			goodspaymentaccount.put("payAmount", params.get("payAmount"));
			goodspaymentaccount.put("payMethod", params.get("payMethod"));
			goodspaymentaccount.put("targetCollectState", 0);
			goodspaymentaccount.put("payTarget", params.get("payTarget"));
			goodspaymentaccount.put("collectDifference", params.get("collectDifference"));

			goodsPayMentCollectDao.saveGoodsPayMentAccount(goodspaymentaccount);
			String state = WEIFU;// 登记网点未付
			this.updateWaybillPaymentState(waybillNo.toString(), (Integer) tenantId, branchCode.toString(), state);// 更新运单贷款状态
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

			String waybillNo = (String) params.get("waybillNo");
			Object tenantid = params.get("tenantId");
			int tenantId = (int) tenantid;
			// 查找旧值 比较 确认是否 修改了 货款支付方式
			Map<String, Object> goodsPayMentCollect = goodsPayMentCollectDao.findgoodsPayMentCollect(waybillNo, tenantId);
			int oldpayMethod = (int) goodsPayMentCollect.get("payMethod");

			// 获取新值 支付方式
			Object paymethod = params.get("payMethod");
			int payMethod = Integer.valueOf(paymethod.toString());

			result = goodsPayMentCollectDao.modifygoodspaymentcollect(params);
			results += result;

			Object branchCodeCollect = params.get("branchCodeCollect");
			String state = "";// 运单贷款状态

			Object paymentstate = params.get("paymentState");
			int paymentState = Integer.valueOf(paymentstate.toString());

			// 更新路由状态
			if (payMethod != oldpayMethod && payMethod == 3) {
				goodsPayMentAccountDao.updateRoute(tenantId, waybillNo, (String) params.get("routeBranchStr"));
			}

			List<IDynamicEntity> entityList = goodsPayMentCollectDao.findCount(waybillNo, tenantId);

			int count = 0;
			for (Map<String, Object> entity : entityList) {
				long num = (long) entity.get("num");
				count = (int) num;
			}
			if (count == 0) {
				goodsPayMentCollectDao.deleteGoodsPaymentaCcount(waybillNo, tenantId);
				if (paymentState == 2) {// 已返 （插入最新数据）
					Map<String, Object> goodspaymentaccount = new HashMap<String, Object>();
					goodspaymentaccount.put("tenantId", params.get("tenantId"));

					goodspaymentaccount.put("waybillNo", params.get("waybillNo"));
					goodspaymentaccount.put("payAmount", params.get("collectAmount"));
					goodspaymentaccount.put("payMethod", params.get("payMethod"));
					goodspaymentaccount.put("targetCollectState", 0);
					goodspaymentaccount.put("payTarget", params.get("payTarget"));
					goodspaymentaccount.put("collectDifference", params.get("collectDifference"));

					//
					if (payMethod != oldpayMethod && payMethod == 3) {
						goodspaymentaccount.put("branchCode", branchCodeCollect);
					} else {
						goodspaymentaccount.put("branchCode", params.get("branchCode"));
					}
					goodsPayMentCollectDao.saveGoodsPayMentAccount(goodspaymentaccount);
					state = WEIFU;// 登记网点未付
				} else {
					state = PAIJIANYISHOU;// 登记网点派件已收
				}
				this.updateWaybillPaymentState(waybillNo, tenantId, branchCodeCollect.toString(), state);// 更新运单贷款状态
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
			// 删除后更新运单贷款状态
			goodsPayMentCollectDao.updateWaybillPaymentstate(waybillNo, tenantId, null);// 状态为null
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

				// 根据货款状态判断
				Integer collectState = (Integer) wayBill.get("collectState");

				// 当在货款表 货款状态==2 为应返时
				if (collectState == 2) {
					Map<String, Object> goodsPayMentCollect = goodsPayMentCollectDao.findPaymentMonitor(waybillNo, tenantId);

					if (goodsPayMentCollect == null) {
						continue;
					}

					wayBill.put("nowbranchcode", goodsPayMentCollect.get("locationBranch"));
					wayBill.put("paymentState", goodsPayMentCollect.get("status"));
					wayBill.put("collectAmount", goodsPayMentCollect.get("realAmount"));
					wayBill.put("paytime", goodsPayMentCollect.get("paytime"));
					wayBill.put("collectDifference", goodsPayMentCollect.get("collectDifference"));
					wayBill.put("businessMan", goodsPayMentCollect.get("businessMan"));
					wayBill.put("route", goodsPayMentCollect.get("route"));

				} else { // 当在货款表 货款状态 == 0 || == 1 为未收或者 派件已收 时

					Map<String, Object> notpayCollect = goodsPayMentCollectDao.findNotpayCollectList(waybillNo, tenantId);

					if (notpayCollect == null) {
						continue;
					}
					wayBill.put("nowbranchcode", notpayCollect.get("locationBranch"));
					wayBill.put("paymentState", notpayCollect.get("status"));
					wayBill.put("collectAmount", notpayCollect.get("realAmount"));
					wayBill.put("paytime", notpayCollect.get("paytime"));
					wayBill.put("collectDifference", notpayCollect.get("collectDifference"));
					wayBill.put("businessMan", notpayCollect.get("businessMan"));
					wayBill.put("route", notpayCollect.get("route"));

				}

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
			List<Branch> branchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
			if (branchs != null && branchs.size() > 0) {
				for (Branch branch : branchs) {
					branchCodeList.add(branch.getBranchCode());
				}
			}
			// backBillDao.findbranchCode(tenantId, branchCode);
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
			// 1-- 查找 已登记，但状态是派件已收
			List<IDynamicEntity> uncollectedwayBillNosEntity = goodsPayMentCollectDao.findUncollectedBillNo(params);
			// 2-- 查找 未登记，货款状态为 未收
			List<IDynamicEntity> uncollectedEntity = goodsPayMentCollectDao.findUncollectedBillNotwo(params);

			// 3-- 其他网点做了付款，付款对象为本网点，但本网点未做收款的
			List<IDynamicEntity> givenUncollectedEntity = goodsPayMentCollectDao.findUncollectedBillNoThree(params);
			List<String> uncollectedwayBillNos = new ArrayList<String>();
			BigDecimal uncollectedGoodspay = new BigDecimal(Double.toString(0.00));
			if (uncollectedwayBillNosEntity.size() > 0) {
				for (Map<String, Object> uncollectedwayBill : uncollectedwayBillNosEntity) {
					String waybillNo = (String) uncollectedwayBill.get("waybillNo");
					uncollectedwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数

					Object paymount = uncollectedwayBill.get("payAmount");
					if (paymount != null) {
						BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
						uncollectedGoodspay = uncollectedGoodspay.add(bigDecimalpay);
						allGoodspay = allGoodspay.add(bigDecimalpay);// 总数
					}
				}
			}
			if (uncollectedEntity.size() > 0) {
				for (Map<String, Object> unentity : uncollectedEntity) {
					String waybillNo = (String) unentity.get("waybillNo");
					uncollectedwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数

					Object paymount = unentity.get("payAmount");
					if (paymount != null) {
						BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
						uncollectedGoodspay = uncollectedGoodspay.add(bigDecimalpay);
						allGoodspay = allGoodspay.add(bigDecimalpay);
					}
				}
			}
			if (givenUncollectedEntity.size() > 0) {
				for (Map<String, Object> givenUncollectedwayBill : givenUncollectedEntity) {
					String waybillNo = (String) givenUncollectedwayBill.get("waybillNo");
					uncollectedwayBillNos.add(waybillNo);
					allwayBillNos.add(waybillNo);// 总数

					Object paymount = givenUncollectedwayBill.get("payAmount");
					if (paymount != null) {
						BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
						uncollectedGoodspay = uncollectedGoodspay.add(bigDecimalpay);
						allGoodspay = allGoodspay.add(bigDecimalpay);// 总数
					}
				}
			}

			entity.setValue("uncollectedBillNo", uncollectedwayBillNos.size());// 网点未收 票数
			entity.setValue("uncollectedgoodsPay", uncollectedGoodspay.doubleValue());// 网点未收 货款
			entity.setValue("uncollectedwaybillNos", uncollectedwayBillNos);// 网点 未收票数运单号

			if (uncollectedwayBillNosEntity.size() == 0 && uncollectedEntity.size() == 0 && givenUncollectedEntity.size() == 0) {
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
					if (paymount != null) {
						BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
						collectedUnGivenGoodspay = collectedUnGivenGoodspay.add(bigDecimalpay);
						allGoodspay = allGoodspay.add(bigDecimalpay);
					}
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
					if (paymount != null) {
						BigDecimal bigDecimalpay = new BigDecimal(paymount.toString());
						collectedGivenGoodspay = collectedGivenGoodspay.add(bigDecimalpay);
						allGoodspay = allGoodspay.add(bigDecimalpay);
					}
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

				// 根据货款状态判断
				Integer collectState = (Integer) wayBill.get("collectState");

				// 当在货款表 货款状态==2 为应返时
				if (collectState == 2) {
					Map<String, Object> goodsPayMentCollect = goodsPayMentCollectDao.findPaymentMonitor(waybillNo, tenantId);

					if (goodsPayMentCollect == null) {
						continue;
					}

					wayBill.put("nowbranchcode", goodsPayMentCollect.get("locationBranch"));
					wayBill.put("paymentState", goodsPayMentCollect.get("status"));
					wayBill.put("collectAmount", goodsPayMentCollect.get("realAmount"));
					wayBill.put("paytime", goodsPayMentCollect.get("paytime"));
					wayBill.put("collectDifference", goodsPayMentCollect.get("collectDifference"));
					wayBill.put("businessMan", goodsPayMentCollect.get("businessMan"));
					wayBill.put("route", goodsPayMentCollect.get("route"));

				} else { // 当在货款表 货款状态 == 0 || == 1 为未收或者 派件已收 时

					Map<String, Object> notpayCollect = goodsPayMentCollectDao.findNotpayCollectList(waybillNo, tenantId);

					if (notpayCollect == null) {
						continue;
					}
					wayBill.put("nowbranchcode", notpayCollect.get("locationBranch"));
					wayBill.put("paymentState", notpayCollect.get("status"));
					wayBill.put("collectAmount", notpayCollect.get("realAmount"));
					wayBill.put("paytime", notpayCollect.get("paytime"));
					wayBill.put("collectDifference", notpayCollect.get("collectDifference"));
					wayBill.put("businessMan", notpayCollect.get("businessMan"));
					wayBill.put("route", notpayCollect.get("route"));

				}
			}
		}
		return wayBillList;
	}

	/**
	 * 更新运单货款状态
	 *
	 * @param waybillNo ：运单编号
	 * @param tenantId ：租户id
	 * @param branchCode ：网点编码
	 * @param state ：运单状态
	 */
	private void updateWaybillPaymentState(String waybillNo, Integer tenantId, String branchCode, String state) {
		String branchName = (branchService.findByCode(tenantId, branchCode.toString())).getBranchName();
		String paymentStateStr = branchName + state;
		// 更新运单货款状态
		goodsPayMentCollectDao.updateWaybillPaymentstate(waybillNo.toString(), tenantId, paymentStateStr);
	}

	@Override
	public void insertGoodsPaymentCollect(Map<String, Object> params) {
		goodsPayMentCollectDao.saveSendPiecesFee(params);
	}

	@Override
	public List<IDynamicEntity> findGoodsPaymentCollect(String waybillNo, Integer tenantId) {
		return goodsPayMentCollectDao.findGoodsPaymentCollect(waybillNo, tenantId);
	}

	@Override
	public void OnlyDeleteGoodsPaymentCollect(String waybillNo, Integer tenantId) {
		goodsPayMentCollectDao.deleteGoodPaymentCollect(waybillNo, tenantId);
	}

	@Override
	public void updateGoodsPaymentCollect(String waybillNo, Integer tenantId, Double payment) {
		goodsPayMentCollectDao.updateGoodsPaymentCollect(waybillNo, tenantId, payment);
	}
}
