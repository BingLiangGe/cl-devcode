/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.topeerorder;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stowage.topeerorderdetail.IToPeerOrderDetailService;
import com.chenlai.cloud.tms.stowage.topeerorderdetail.ToPeerOrderDetail;
import com.chenlai.cloud.tms.waybill.IWayBillGoodsService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBillGoods;

/**
 * 转同行运单实现类
 * 
 * @author Summer.Wu
 */
@Service("toPeerOrderService")
public class ToPeerOrderServiceImpl implements IToPeerOrderService {

	@Autowired
	private IToPeerOrderDao toPeerOrderDao;

	@Autowired
	private IToPeerOrderDetailService toPeerOrderDetailService;

	@Autowired
	ISequenceRuleService sequenceRuleService;

	@Autowired
	private IWayBillGoodsService wayBillGoodsService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IBranchService branchService;

	private static Logger log = LoggerFactory.getLogger(ToPeerOrderServiceImpl.class);

	@Override
	public void insertToPeerOrder(ToPeerOrder toPeerOrder) {
		toPeerOrderDao.insertToPeerOrder(toPeerOrder);
	}

	@Override
	public List<ToPeerOrder> findToPeerOrder(Map<String, Object> simpleCriteriaMap, String branchCode, int tenantId) {
		ToPeerOrder toPeerOrder = new ToPeerOrder();
		// toPeerOrder.setBranchCode(innerCode);
		toPeerOrder.setTenantId(tenantId);

		// 验证参数
		if (simpleCriteriaMap != null && simpleCriteriaMap.size() > 0) {
			String peerBranchCode = (String) simpleCriteriaMap.get("peerBranchCode");
			if (StringUtils.isNotBlank(peerBranchCode)) {
				toPeerOrder.setPeerBranchCode(peerBranchCode);
			}
			String supplierName = (String) simpleCriteriaMap.get("supplierName");
			if (StringUtils.isNotBlank(supplierName)) {
				toPeerOrder.setVehicleSupplier(supplierName);
			}
			String vehicleno = (String) simpleCriteriaMap.get("vehicleNo");
			if (StringUtils.isNotBlank(vehicleno)) {
				toPeerOrder.setVehicleNo(vehicleno);
			}
			if (simpleCriteriaMap.get("etd") != null) {
				@SuppressWarnings("unchecked")
				List<String> createTimes = (List<String>) simpleCriteriaMap.get("etd");
				String etd = createTimes.get(0);
				if (StringUtils.isNotBlank(etd)) {
					toPeerOrder.setEtd(DateUtil.parseISODate(etd));
				}
				if (createTimes.size() > 1) {
					String eta = createTimes.get(1);
					if (StringUtils.isNotBlank(eta)) {
						toPeerOrder.setEta(DateUtil.parseISODate(eta));
					}
				}
			}
			String billNos = (String) simpleCriteriaMap.get("billNo");
			List<String> allBillNos = new ArrayList<String>();
			if (StringUtils.isNotBlank(billNos)) {
				String billNosArr[] = billNos.split("\n");
				for (String billno : billNosArr) {
					if (!billno.equals("")) {
						allBillNos.add(billno);
					}
				}
			}
			if (CollectionUtils.isEmpty(allBillNos)) {
				allBillNos = null;
			}
			String queryType = (String) simpleCriteriaMap.get("queryType");
			toPeerOrder.setAllBillNos(allBillNos);
			toPeerOrder.setQueryType(queryType);
		}
		List<ToPeerOrder> toPeerOrders = toPeerOrderDao.findToPeerOrder(toPeerOrder);

		// 过滤网点 本网点及其子网点
		List<Branch> branchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
		List<String> branchCodes = new ArrayList<String>();
		for (int i = 0; i < branchs.size(); i++) {
			branchCodes.add(branchs.get(i).getBranchCode());
		}
		for (Iterator<ToPeerOrder> toPeerOrderIterator = toPeerOrders.iterator(); toPeerOrderIterator.hasNext();) {
			ToPeerOrder toPeerOrderObj = toPeerOrderIterator.next();
			if (!branchCodes.contains(toPeerOrderObj.getBranchCode())) {
				toPeerOrderIterator.remove();
			}
		}
		return toPeerOrders;
	}

	@Override
	public void saveToPeerOrder(ToPeerOrder toPeerOrder, String toPeerOrderNo, Integer tenantId, String branchCode, Integer userId) {
		// 验证参数
		if (toPeerOrder.getPeerBranchCode() != null) {
			toPeerOrder.setCreator(userId);
			toPeerOrder.setBranchCode(branchCode);
			toPeerOrder.setTenantId(tenantId);
			toPeerOrder.setToPeerOrderNo(toPeerOrderNo);
			this.insertToPeerOrder(toPeerOrder);
		}
	}

	@Override
	public void saveToPeerOrderAndDetail(List<ToPeerOrder> insertRows, String branchCode, int tenantId, int userId) {
		if (insertRows != null && insertRows.size() > 0) {
			ToPeerOrder toPeerOrder = insertRows.get(0);
			List<ToPeerOrderDetail> topeerorderdetails = toPeerOrder.getTopeerorderdetail();
			if (topeerorderdetails != null && topeerorderdetails.size() > 0) {
				// 依据单号规则，产生转同行单号
				String topeerorderno = null;
				try {
					DynamicEntity dynamicEntity = new DynamicEntity();
					dynamicEntity.setValue("branchCode", branchCode);
					dynamicEntity.setValue("systemDate", new Date());
					topeerorderno = sequenceRuleService.generateSeqRuleNumber(tenantId, "sw_topeerorder", "topeerorderno", dynamicEntity);
				} catch (CLException e) {
					throw new CLException(e.getCode());
				}

				try {
					// 保存转同行运单
					this.saveToPeerOrder(toPeerOrder, topeerorderno, tenantId, branchCode, userId);
					if (log.isInfoEnabled()) {
						log.info("保存转同行运单，编号为【" + topeerorderno + "】--【成功】");
					}

					for (ToPeerOrderDetail topeerorderdetail : topeerorderdetails) {
						if (topeerorderdetail.getWayBillNo() != null && topeerorderdetail.getPeerBillNo() != null) {
							String wayBillNo = topeerorderdetail.getWayBillNo();
							String peerBranchCode = toPeerOrder.getPeerBranchCode();
							// 修改库存数量保存转同行运单明细
							this.changeStock(tenantId, peerBranchCode, wayBillNo);
							topeerorderdetail.setTenantId(tenantId);
							topeerorderdetail.setToPeerOrderNo(topeerorderno);
							// 保存转同行运单明细
							toPeerOrderDetailService.insertToPeerOrderDetail(topeerorderdetail);
							// 更改运单状态为运输中：20 和运单所在网点
							wayBillService.updateWayBillState(tenantId, peerBranchCode, wayBillNo, IWayBillService.WAYBILL_STATE_ON_TRANSIT);

							if (log.isInfoEnabled()) {
								log.info("保存转同行运单明细，转同行单号为【" + topeerorderno + "】，运单号为【" + topeerorderdetail.getWayBillNo() + "】 对方单号为【"
										+ topeerorderdetail.getPeerBillNo() + "】");
							}
						}
					}
				} catch (Exception e) {
					throw new CLException("t2000");
				}

			}
		}
	}

	/**
	 * 修改库存
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param peerBranchCode
	 * @param wayBillNo
	 */
	private void changeStock(int tenantId, String peerBranchCode, String wayBillNo) {
		// 查询运单明细
		WayBillGoods wayBillGoods = new WayBillGoods();
		wayBillGoods.setTenantId(tenantId);
		wayBillGoods.setWayBillNo(wayBillNo);
		List<WayBillGoods> wayBillGoodls = wayBillGoodsService.findByWaybillno(wayBillGoods);
		if (wayBillGoodls.size() > 0) {
			// 转移库存（修改网点编号为同行网点编号）
			for (int i = 0; i < wayBillGoodls.size(); i++) {
				Integer billDetailId = wayBillGoodls.get(i).getBillDetailId();
				Stock stock = new Stock();
				stock.setTenantId(tenantId);
				stock.setWayBillNo(wayBillNo);
				stock.setBillDetailId(billDetailId);
				Stock stockObj = stockService.findStockByBillDetailId(stock);
				stockObj.setBranchCode(peerBranchCode);// 修改为同行网点编号
				stockService.updateStock(stockObj);
			}
			if (log.isInfoEnabled()) {
				log.info("运单号为【" + wayBillNo + "】的运单库存网点编号修改为【" + peerBranchCode + "】");
			}
		}
	}

	@Override
	public Map<String, Object> confirmStockAndWayBillNo(List<ToPeerOrder> insertRows, String innerCode, int tenantId, String branchCode) {
		Map<String, Object> result = new HashMap<String, Object>();
		Boolean key = true;
		String message = "";
		if (insertRows != null && insertRows.size() > 0) {
			ToPeerOrder toPeerOrder = insertRows.get(0);
			List<ToPeerOrderDetail> topeerorderdetails = toPeerOrder.getTopeerorderdetail();
			if (topeerorderdetails != null && topeerorderdetails.size() > 0) {
				for (ToPeerOrderDetail topeerorderdetail : topeerorderdetails) {
					if (topeerorderdetail.getWayBillNo() != null && topeerorderdetail.getPeerBillNo() != null) {
						// 验证运单编号是否在转同行运单明细表里已经存在
						key = toPeerOrderDetailService.confirmWayBillNo(tenantId, topeerorderdetail.getWayBillNo());
						if (!key) {
							message = message + "  " + MessageHelper.getMessage("t2005", new String[] { topeerorderdetail.getWayBillNo() });
							continue;
						}
						// 验证库存数量
						String wayBillNo = topeerorderdetail.getWayBillNo();
						WayBillGoods wayBillGoods = new WayBillGoods();
						wayBillGoods.setTenantId(tenantId);
						wayBillGoods.setWayBillNo(wayBillNo);
						// wayBillGoods.setBranchCode(innerCode);
						List<WayBillGoods> wayBillGoodls = wayBillGoodsService.findByWaybillno(wayBillGoods);
						if (wayBillGoodls.size() > 0) {
							for (int i = 0; i < wayBillGoodls.size(); i++) {
								Integer billDetailId = wayBillGoodls.get(i).getBillDetailId();
								Stock stock = new Stock();
								stock.setTenantId(tenantId);
								stock.setWayBillNo(wayBillNo);
								stock.setBillDetailId(billDetailId);
								stock.setBranchCode(branchCode);
								// 找出库存做比较
								Stock stockObj = stockService.findStockByBillDetailId(stock);
								// 没有库存
								if (stockObj == null) {
									key = false;
									message = message + "  " + MessageHelper.getMessage("t2003", new String[] { wayBillNo });
									break;
								}
								int billGoodsDetailQuantity = wayBillGoodls.get(i).getQuantity();
								int stockQuantity = stockObj.getCurrStock();
								// 库存不够就返回结果
								if (stockQuantity < billGoodsDetailQuantity) {
									key = false;
									message = message + "  " + MessageHelper.getMessage("t2003", new String[] { wayBillNo });
									break;
								}
							}
						} else {// 没有该运单！
							key = false;
							message = message + "  " + MessageHelper.getMessage("t2002", new String[] { wayBillNo });
							continue;
						}
					}
				}
			} else {
				key = false;
				message = MessageHelper.getMessage("t2001");
			}
		}
		result.put("result", key);
		result.put("message", message);
		return result;
	}

	@Override
	public Map<String, Object> updateToPeerOrderDetail(List<ToPeerOrder> updateRows, String branchCode, String innerCode, int tenantId, int userId) {
		Map<String, Object> result = new HashMap<String, Object>();
		if (updateRows.size() > 0) {
			ToPeerOrder toPeerOrder = updateRows.get(0);
			String toPeerOrderNo = toPeerOrder.getToPeerOrderNo();
			// 先删除此转同行信息
			ToPeerOrder toPeerOrderObj = toPeerOrderDao.findByToPeerOrderNo(toPeerOrder);
			String toPeerOrderBranchCode = toPeerOrderObj.getBranchCode();// 找到此转同行信息的操作网点
			ToPeerOrderDetail toPeerOrderDetail = new ToPeerOrderDetail();
			toPeerOrderDetail.setToPeerOrderNo(toPeerOrderNo);
			toPeerOrderDetail.setTenantId(tenantId);
			List<ToPeerOrderDetail> toPeerOrderDetails = toPeerOrderDetailService.findToPeerOrderDetail(toPeerOrderDetail);// 找到明细
			for (ToPeerOrderDetail toPeerOrderDetailObj : toPeerOrderDetails) {
				String wayBillNo = toPeerOrderDetailObj.getWayBillNo();
				changeStock(tenantId, toPeerOrderBranchCode, wayBillNo);// 库存网点恢复为转同行信息的操作网点
				wayBillService.updateWayBillState(tenantId, branchCode, wayBillNo, IWayBillService.WAYBILL_STATE_ON_STOCKIN);// 更改运单状态为运输中：10-已入库
			}
			toPeerOrderDao.deleteEntityByToPeerOrderNo(toPeerOrderNo, tenantId);// 删除转同行运单
			toPeerOrderDetailService.deleteEntityByToPeerOrderNo(toPeerOrderNo, tenantId);// 删除转同行运单明细

			// 验证库存是否足够，运单是否存在，或者已经转出
			result = confirmStockAndWayBillNo(updateRows, innerCode, tenantId, branchCode);
			Boolean key = (Boolean) result.get("result");
			if (!key) {
				// 验证失败则恢复原始数据，给出错误提示
				this.insertToPeerOrder(toPeerOrderObj);
				for (ToPeerOrderDetail toPeerOrderDetailObjs : toPeerOrderDetails) {
					String wayBillNo = toPeerOrderDetailObjs.getWayBillNo();
					changeStock(tenantId, toPeerOrderObj.getPeerBranchCode(), wayBillNo);// 库存网点恢复为同行网点
					wayBillService.updateWayBillState(tenantId, toPeerOrderObj.getPeerBranchCode(), wayBillNo,
							IWayBillService.WAYBILL_STATE_ON_TRANSIT);// 更改运单状态为运输中：20
					toPeerOrderDetailService.insertToPeerOrderDetail(toPeerOrderDetailObjs);
				}
				return result;
			}
			// 验证成功则进行新增操作
			List<ToPeerOrderDetail> topeerorderdetails = toPeerOrder.getTopeerorderdetail();
			if (topeerorderdetails != null && topeerorderdetails.size() > 0) {
				try {
					// 保存转同行运单
					this.saveToPeerOrder(toPeerOrder, toPeerOrderNo, tenantId, branchCode, userId);
					if (log.isInfoEnabled()) {
						log.info("保存转同行运单，编号为【" + toPeerOrderNo + "】--【成功】");
					}
					for (ToPeerOrderDetail topeerorderdetail : topeerorderdetails) {
						if (topeerorderdetail.getWayBillNo() != null && topeerorderdetail.getPeerBillNo() != null) {
							String wayBillNo = topeerorderdetail.getWayBillNo();
							String peerBranchCode = toPeerOrder.getPeerBranchCode();
							// 修改库存数量保存转同行运单明细
							this.changeStock(tenantId, peerBranchCode, wayBillNo);
							topeerorderdetail.setTenantId(tenantId);
							topeerorderdetail.setToPeerOrderNo(toPeerOrderNo);
							// 保存转同行运单明细
							toPeerOrderDetailService.insertToPeerOrderDetail(topeerorderdetail);
							// 更改运单状态为运输中：20
							wayBillService.updateWayBillState(tenantId, peerBranchCode, wayBillNo, IWayBillService.WAYBILL_STATE_ON_TRANSIT);
							if (log.isInfoEnabled()) {
								log.info("保存转同行运单明细，转同行单号为【" + toPeerOrderNo + "】，运单号为【" + topeerorderdetail.getWayBillNo() + "】 对方单号为【"
										+ topeerorderdetail.getPeerBillNo() + "】");
							}
						}
					}
				} catch (Exception e) {
					throw new CLException("t2000");
				}
			}
		}
		return result;
	}

	@Override
	public void deleteToPeerOrderAndDetail(String toPeerOrderNo, Integer tenantId) {
		ToPeerOrder toPeerOrder = new ToPeerOrder();
		toPeerOrder.setTenantId(tenantId);
		toPeerOrder.setToPeerOrderNo(toPeerOrderNo);
		ToPeerOrder toPeerOrderObj = toPeerOrderDao.findByToPeerOrderNo(toPeerOrder);
		String branchCode = toPeerOrderObj.getBranchCode();// 找到此转同行信息的操作网点
		ToPeerOrderDetail toPeerOrderDetail = new ToPeerOrderDetail();
		toPeerOrderDetail.setToPeerOrderNo(toPeerOrderNo);
		toPeerOrderDetail.setTenantId(tenantId);
		List<ToPeerOrderDetail> toPeerOrderDetails = toPeerOrderDetailService.findToPeerOrderDetail(toPeerOrderDetail);// 找到明细
		for (ToPeerOrderDetail toPeerOrderDetailObj : toPeerOrderDetails) {
			String wayBillNo = toPeerOrderDetailObj.getWayBillNo();
			changeStock(tenantId, branchCode, wayBillNo);// 库存网点恢复为转同行信息的操作网点
			wayBillService.updateWayBillState(tenantId, branchCode, wayBillNo, IWayBillService.WAYBILL_STATE_ON_STOCKIN);// 更改运单状态为运输中：10-已入库
		}
		toPeerOrderDao.deleteEntityByToPeerOrderNo(toPeerOrderNo, tenantId);// 删除转同行运单
		toPeerOrderDetailService.deleteEntityByToPeerOrderNo(toPeerOrderNo, tenantId);// 删除转同行运单明细
	}

}
