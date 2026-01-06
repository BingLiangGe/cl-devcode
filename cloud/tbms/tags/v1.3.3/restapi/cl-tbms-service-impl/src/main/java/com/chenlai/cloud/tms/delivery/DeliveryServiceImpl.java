/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.delivery.detail.DeliveryDetail;
import com.chenlai.cloud.tms.delivery.detail.IDeliveryDetailDao;
import com.chenlai.cloud.tms.delivery.fee.DeliveryFee;
import com.chenlai.cloud.tms.delivery.fee.IDeliveryFeeDao;
import com.chenlai.cloud.tms.stock.IStockChangeService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockChange;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 送货登记业务类
 *
 * @author jerry.chen
 */
@Service("deliveryService")
public class DeliveryServiceImpl implements IDeliveryService {

	// 送货信息
	@Autowired
	private IDeliveryDao deliveryDao;

	// 送货明细
	@Autowired
	private IDeliveryDetailDao deliveryDetailDao;

	// 送货费用明细
	@Autowired
	private IDeliveryFeeDao deliveryFeeDao;

	@Autowired
	private IStockService stockService;

	// 送货编号规则
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IStockChangeService stockChangeService;

	@Autowired
	private IBizLogService bizLogService;

	private static final String BO_CODE = "st_delivery";

	private static final String FIELD_CODE = "deliveryno";

	private static final String IGNORE_CURSTOCK = "Y";

	private static final String DATA_OF_STOCK_DELIVERY = "2";

	private static Logger log = LoggerFactory.getLogger(DeliveryServiceImpl.class);

	@Override
	public void restoreStock(String deliveryNo, String wayBillNo, Integer tenantId, String branchCode) {

		// 查询已送货登记明细表中的数据
		DeliveryDetail deliveryDetail = new DeliveryDetail();
		deliveryDetail.setTenantId(tenantId);
		deliveryDetail.setDeliveryNo(deliveryNo);
		deliveryDetail.setWayBillNo(wayBillNo);
		List<DeliveryDetail> deliveryDetails = deliveryDetailDao.find(deliveryDetail);

		// 还原库存
		Stock revertStock = null;
		StockChange stockChange = null;
		for (DeliveryDetail oldDelivery : deliveryDetails) {
			revertStock = new Stock();
			revertStock.setTenantId(tenantId);
			revertStock.setBranchCode(branchCode);
			revertStock.setWayBillNo(wayBillNo);
			revertStock.setBillDetailId(oldDelivery.getBillDetailId());
			// 用已记录在送货明细的库存乘以-1，得到相反的库存，同样调用改变库存同时增加配载数量的方法，以便还原库存
			revertStock.setQuantity(oldDelivery.getQuantity() * (-1));
			// 还原库存
			stockService.updateStockAddStowageCount(revertStock);

			// 登记库存异动信息
			stockChange = new StockChange();
			stockChange.setBillDetailId(revertStock.getBillDetailId());
			stockChange.setTenantId(revertStock.getTenantId());
			stockChange.setChangeType(IStockChangeService.DELIVERY_ADD);
			stockChange.setBranchCode(revertStock.getBranchCode());
			stockChange.setOrderNo(deliveryNo);
			stockChange.setUpdateTime(new Date());
			stockChange.setQuantity(oldDelivery.getQuantity());
			stockChange.setWaybillNo(revertStock.getWayBillNo());
			stockChangeService.save(stockChange);
		}

		// 更新运单状态为入库
		wayBillService.updateWayBillState(tenantId, branchCode, wayBillNo, IWayBillService.WAYBILL_STATE_ON_STOCKIN);
	}

	@Override
	public void save(Delivery delivery) {

		Integer tenantId = delivery.getTenantId();
		List<DeliveryFee> deliveryFees = delivery.getDeliveryFees();
		List<Stock> stocks = delivery.getDeliveryDetails();

		// 依据单号规则，产生送货编号
		String deliveryNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", delivery.getBranchCode());
			dynamicEntity.setValue("systemDate", new Date());
			deliveryNo = sequenceRuleService.generateSeqRuleNumber(tenantId, BO_CODE, FIELD_CODE, dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}

		if (StringUtils.isBlank(deliveryNo)) {
			throw new CLException("t3003");// 依据单号规则产生送货编号错误！
		}

		if (deliveryExist(tenantId, deliveryNo)) {
			throw new CLException("t3004");// 送货登记信息已存在！
		}

		delivery.setDeliveryNo(deliveryNo);
		delivery.setState(1);
		// 新增送货主要信息
		addDelivery(delivery);

		// 新增送货明细信息
		DeliveryDetail deliveryDetail = null;
		StockChange stockChange = null;

		// 将重复的货物明细合并
		Map<String, Stock> filterMap = new HashMap<String, Stock>();
		for (Stock stock : stocks) {
			String key = stock.getWayBillNo() + "-" + stock.getBillDetailId();
			if (filterMap.containsKey(key)) {
				Stock src = filterMap.get(key);
				int total = src.getCurrStock() + stock.getCurrStock();
				stock.setCurrStock(total);
			}
			filterMap.put(key, stock);
		}

		Iterator<String> it = filterMap.keySet().iterator();
		while (it.hasNext()) {

			String key = it.next();
			Stock stock = filterMap.get(key);

			// 检测运单有没有被签收
			List<WayBill> wayBills;
			try {
				wayBills = wayBillService.findWayBillNo(tenantId, stock.getWayBillNo());
				if (wayBills != null && wayBills.size() > 0) {
					WayBill bill = wayBills.get(0);
					if (bill.getState() == IWayBillService.WAYBILL_STATE_ON_SIGNED) {
						throw new CLException("t3020", MessageHelper.getMessage("t3020", new String[] { " [" + bill.getWayBillNo() + "] " }));
					}
				}
			} catch (SQLException e) {
				log.error(e.toString());
			}

			deliveryDetail = new DeliveryDetail();
			deliveryDetail.setTenantId(tenantId);
			deliveryDetail.setDeliveryNo(deliveryNo);
			deliveryDetail.setBillDetailId(stock.getBillDetailId());
			deliveryDetail.setWayBillNo(stock.getWayBillNo());
			deliveryDetail.setQuantity(stock.getCurrStock());
			deliveryDetail.setWeight(stock.getWeight());
			deliveryDetail.setVolume(stock.getVolume());
			addDeliveryDetail(deliveryDetail);

			// 更新库存操作(以货物明细)，减少库存同时增加配载数量
			stock.setQuantity(stock.getCurrStock());
			stockService.updateStockAddStowageCount(stock);

			// 登记库存异动信息
			stockChange = new StockChange();
			stockChange.setBillDetailId(stock.getBillDetailId());
			stockChange.setTenantId(stock.getTenantId());
			stockChange.setChangeType(IStockChangeService.DELIVERY_ADD);
			stockChange.setBranchCode(delivery.getBranchCode());
			stockChange.setOrderNo(deliveryNo);
			stockChange.setUpdateTime(new Date());
			stockChange.setQuantity(stock.getCurrStock());
			stockChange.setWaybillNo(stock.getWayBillNo());
			stockChangeService.save(stockChange);

			// 将运单状态更改为已配送
			wayBillService.updateWayBillState(tenantId, delivery.getBranchCode(), stock.getWayBillNo(), IWayBillService.WAYBILL_STATE_ON_DELIVERY);
		}

		// 新增送货费用明细
		if (deliveryFees != null && deliveryFees.size() > 0) {
			DeliveryFee deliveryFee = null;
			for (DeliveryFee fee : deliveryFees) {
				deliveryFee = new DeliveryFee();
				deliveryFee.setTenantId(tenantId);
				deliveryFee.setDeliveryno(deliveryNo);
				deliveryFee.setFeeId(fee.getFeeId());
				deliveryFee.setAmount(fee.getAmount());
				addDeliveryFee(deliveryFee);
			}
		}
	}

	@Override
	public void updateDelivery(Delivery delivery, List<String> deleteWayBillNos, Integer tenantId, String userCode, Integer userId) {
		// 费用明细
		List<DeliveryFee> deliveryFees = delivery.getDeliveryFees();
		// 货物明细
		List<Stock> deliveryDetails = delivery.getDeliveryDetails();
		// 当前时间
		Date currTime = new Date();
		List<Map<String, Object>> oldValues = null;
		try {

			// 记录操作日志前方法---查找旧值
			oldValues = bizLogService.bizLogBefore(delivery, tenantId, BO_CODE);

			// 修改送货主信息
			deliveryDao.updateDelivery(delivery);

			// 对删除的运单，需要改变运单状态为入库
			if (deleteWayBillNos != null && deleteWayBillNos.size() > 0) {
				for (String wayBillNo : deleteWayBillNos) {
					wayBillService.updateWayBillState(delivery.getTenantId(), delivery.getBranchCode(), wayBillNo,
							IWayBillService.WAYBILL_STATE_ON_STOCKIN);
				}
			}

			// 1. 先还原库存，2. 删掉送货明细，3. 添加送货明细
			DeliveryDetail deliveryDetail = new DeliveryDetail();
			deliveryDetail.setTenantId(delivery.getTenantId());
			deliveryDetail.setDeliveryNo(delivery.getDeliveryNo());
			List<DeliveryDetail> oldDeliveryDetails = deliveryDetailDao.find(deliveryDetail);

			if (oldDeliveryDetails == null || oldDeliveryDetails.size() == 0) {
				throw new CLException("t3007");// 原送货明细信息已不存在!
			}

			Stock revertStock = null;
			StockChange stockChange = null;
			List<String> oldWayBillNos = new ArrayList<String>();

			for (DeliveryDetail oldDelivery : oldDeliveryDetails) {
				revertStock = new Stock();
				revertStock.setTenantId(oldDelivery.getTenantId());
				revertStock.setBranchCode(delivery.getBranchCode());
				revertStock.setWayBillNo(oldDelivery.getWayBillNo());
				revertStock.setBillDetailId(oldDelivery.getBillDetailId());
				// 用已记录在送货明细的库存乘以-1，得到相反的库存，同样调用改变库存同时增加配载数量的方法，以便还原库存
				revertStock.setQuantity(oldDelivery.getQuantity() * (-1));
				// 还原库存
				stockService.updateStockAddStowageCount(revertStock);

				if (!oldWayBillNos.contains(oldDelivery.getWayBillNo())) {
					oldWayBillNos.add(oldDelivery.getWayBillNo());
				}

				// 登记库存异动信息,只针对删除的运单
				if (deleteWayBillNos.contains(revertStock.getWayBillNo())) {
					stockChange = new StockChange();
					stockChange.setBillDetailId(revertStock.getBillDetailId());
					stockChange.setTenantId(revertStock.getTenantId());
					stockChange.setChangeType(IStockChangeService.DELIVERY_MIN);
					stockChange.setBranchCode(delivery.getBranchCode());
					stockChange.setOrderNo(delivery.getDeliveryNo());
					stockChange.setUpdateTime(currTime);
					stockChange.setQuantity(oldDelivery.getQuantity());
					stockChange.setWaybillNo(revertStock.getWayBillNo());
					stockChangeService.save(stockChange);
				}
			}

			// 删除送货费用明细
			this.deleteDeliveryFeeByDeliveryNo(delivery.getTenantId(), delivery.getDeliveryNo());

			// 删除送货明细
			this.deleteDeliveryDetail(deliveryDetail);

			// 新增送货费用明细
			for (DeliveryFee fee : deliveryFees) {
				fee.setTenantId(delivery.getTenantId());
				fee.setDeliveryno(delivery.getDeliveryNo());
				this.addDeliveryFee(fee);
			}

			// 新增送货明细信息
			Stock updateStock = null;
			DeliveryDetail newDeliveryDetail = null;
			if (deliveryDetails != null && deliveryDetails.size() > 0) {
				for (Stock detail : deliveryDetails) {
					newDeliveryDetail = new DeliveryDetail();
					newDeliveryDetail.setTenantId(delivery.getTenantId());
					newDeliveryDetail.setDeliveryNo(delivery.getDeliveryNo());
					newDeliveryDetail.setBillDetailId(detail.getBillDetailId());
					newDeliveryDetail.setWayBillNo(detail.getWayBillNo());
					newDeliveryDetail.setQuantity(detail.getQuantity());
					newDeliveryDetail.setWeight(detail.getWeight());
					newDeliveryDetail.setVolume(detail.getVolume());

					this.addDeliveryDetail(newDeliveryDetail);

					wayBillService.updateWayBillState(delivery.getTenantId(), delivery.getBranchCode(), detail.getWayBillNo(),
							IWayBillService.WAYBILL_STATE_ON_DELIVERY);

					// 更新库存操作(以货物明细)，减少库存同时增加配载数量
					updateStock = new Stock();
					updateStock.setTenantId(delivery.getTenantId());
					updateStock.setBranchCode(delivery.getBranchCode());
					updateStock.setWayBillNo(detail.getWayBillNo());
					updateStock.setBillDetailId(detail.getBillDetailId());
					updateStock.setQuantity(detail.getQuantity());
					stockService.updateStockAddStowageCount(updateStock);

					// 登记库存异动信息,只针对新增的运单
					if (!oldWayBillNos.contains(detail.getWayBillNo())) {
						stockChange = new StockChange();
						stockChange.setBillDetailId(updateStock.getBillDetailId());
						stockChange.setTenantId(updateStock.getTenantId());
						stockChange.setChangeType(IStockChangeService.DELIVERY_ADD);
						stockChange.setBranchCode(delivery.getBranchCode());
						stockChange.setOrderNo(delivery.getDeliveryNo());
						stockChange.setUpdateTime(currTime);
						stockChange.setQuantity(updateStock.getQuantity());
						stockChange.setWaybillNo(updateStock.getWayBillNo());
						stockChangeService.save(stockChange);
					}
				}
			}
		} catch (CLException e) {
			throw new CLException(e.getCode());
		} catch (Exception e) {
			throw new CLException("t3006");
		}

		// 记录操作日志 后方法 ---保存操作日志
		bizLogService.bizLogAfter(oldValues, delivery, tenantId, BO_CODE, userId, userCode, BizLogAction.ALL);
	}

	@Override
	public List<Stock> findDeliveryDetail(DeliveryDetail deliveryDetail) {
		List<Stock> stocks = null;
		List<DeliveryDetail> deliveryDetails = deliveryDetailDao.find(deliveryDetail);

		if (deliveryDetails != null && deliveryDetails.size() > 0) {
			List<String> wayBillNos = new ArrayList<String>();
			for (DeliveryDetail detail : deliveryDetails) {
				if (!wayBillNos.contains(detail.getWayBillNo())) {
					wayBillNos.add(detail.getWayBillNo());
				}
			}

			Stock stock = new Stock();
			stock.setWayBillNos(wayBillNos);
			stock.setTenantId(deliveryDetail.getTenantId());
			stock.setBranchCode(deliveryDetail.getBranchCode());
			stock.setIgnoreCurStock(IGNORE_CURSTOCK);
			stock.setQueryType(DATA_OF_STOCK_DELIVERY);// 表示查询送货登记库存数据
			stocks = stockService.findStockByEntity(stock);
			// 送货明细对应的是运单等信息，需要将已登记的货物数量提货库存数量

			for (Stock newDeliveryDetail : stocks) {
				newDeliveryDetail.setQuantity(newDeliveryDetail.getCurrStock());
			}
		}
		return stocks;
	}

	@Override
	public boolean deliveryExist(Integer tenantId, String deliveryNo) {
		Delivery delivery = new Delivery();
		delivery.setTenantId(tenantId);
		delivery.setDeliveryNo(deliveryNo);
		List<Delivery> deliveries = deliveryDao.findDelivery(delivery);
		return deliveries == null || deliveries.size() == 0 ? false : true;
	}

	@Override
	public void deleteDeliveryFeeByDeliveryNo(Integer tenantId, String deliveryNo) {
		deliveryFeeDao.deleteDeliveryFeeByDeliveryNo(tenantId, deliveryNo);
	}

	@Override
	public void deleteDeliveryDetail(DeliveryDetail deliveryDetail) {
		deliveryDetailDao.deleteDeliveryDetail(deliveryDetail);
	}

	@Override
	public void addDelivery(Delivery delivery) {
		deliveryDao.addDelivery(delivery);
	}

	@Override
	public void addDeliveryDetail(DeliveryDetail deliveryDetail) {
		deliveryDetailDao.addDeliveryDetail(deliveryDetail);
	}

	@Override
	public void addDeliveryFee(DeliveryFee deliveryFee) {
		deliveryFeeDao.addDeliveryFee(deliveryFee);
	}

	@Override
	public List<Delivery> findDelivery(Delivery delivery) {
		return deliveryDao.findDelivery(delivery);
	}

	@Override
	public List<DeliveryFee> findDeliveryFee(DeliveryFee deliveryFee) {
		return deliveryFeeDao.find(deliveryFee);
	}

	@Override
	public List<DeliveryDetail> findDeliveryGoods(DeliveryDetail deliveryDetail) {
		List<DeliveryDetail> deliveryDetails = deliveryDetailDao.findDeliveryGoods(deliveryDetail);
		// 根据输入的运单号顺序排序
		if (deliveryDetails != null && deliveryDetails.size() > 0) {
			if (deliveryDetail.getWayBillNos() != null && deliveryDetail.getWayBillNos().size() > 0) {
				IdentityHashMap<String, DeliveryDetail> deliveryDetailMap = new IdentityHashMap<String, DeliveryDetail>();
				for (DeliveryDetail detail : deliveryDetails) {
					deliveryDetailMap.put(new String(detail.getWayBillNo()), detail);
				}

				// 清空List，重新排序后再依次放入
				deliveryDetails.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : deliveryDetail.getWayBillNos()) {
					iterator = deliveryDetailMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							deliveryDetails.add(deliveryDetailMap.get(key));
						}
					}
				}
			}
		}
		return deliveryDetails;
	}

	@Override
	public Double findDeliveryFeeByDeliveryNo(Integer tenantId, String deliveryNo) {
		return deliveryFeeDao.findDeliveryFeeByDeliveryNo(tenantId, deliveryNo);
	}

}
