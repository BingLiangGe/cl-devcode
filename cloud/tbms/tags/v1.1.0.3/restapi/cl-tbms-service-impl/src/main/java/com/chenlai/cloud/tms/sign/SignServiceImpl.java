/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.tms.stock.IStockChangeService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockChange;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 货物签收实现类
 * 
 * @author jerry.chen
 */
@Service("signService")
public class SignServiceImpl implements ISignService {

	@Autowired
	private ISignDao signDao;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IStockChangeService stockChangeService;

	// 运单状态 -已签收
	private static final int WAYBILL_STATE_SIGNED = 50;

	// 签收类型：自提
	private static final String SIGN_SELF = "self";

	// 签收类型：派送
	private static final String SIGN_DELIVERY = "delivery";

	@Override
	public List<Sign> findSign(Sign sign) {
		return signDao.findSign(sign);
	}

	@Override
	public void saveSign(Sign sign) {

		try {

			List<Stock> goods = sign.getGoods();

			if (goods == null || goods.size() == 0) {
				throw new CLException("t3001");
			}

			// 保存签收信息
			signDao.saveSign(sign);

			// 将运单状态更改为已签收
			wayBillService.updateWayBillState(sign.getTenantId(), sign.getWayBillNo(), WAYBILL_STATE_SIGNED);

			// 运单问题件数置0
			wayBillService.updateTroubleCountZero(sign.getTenantId(), sign.getWayBillNo(), 0);

			switch (sign.getSignType()) {

			case SIGN_SELF:
				// 更新库存数量，减当前库存数同时增加已派送数
				StockChange stockChange = null;
				for (Stock stock : goods) {
					stock.setTenantId(sign.getTenantId());
					stock.setBranchCode(sign.getBranchCode());
					stockService.updateCurrStockAddDispatchedCount(stock);

					// 如果库存数量与运单数量不一致，则派送数量以运单数量为准,上面改变的是库存的数量，所以派送数量还要加上库存与运单数的差额
					if (stock.getCurrStock() != stock.getQuantity()) {
						stockService.updateDispatchedCount(stock);
					}

					// 登记库存异动信息
					stockChange = new StockChange();
					stockChange.setBillDetailId(stock.getBillDetailId());
					stockChange.setTenantId(sign.getTenantId());
					stockChange.setChangeType(IStockChangeService.DELIVERY_MIN);
					stockChange.setBranchCode(sign.getBranchCode());
					stockChange.setOrderNo(stock.getWayBillNo());
					stockChange.setUpdateTime(new Date());
					stockChange.setQuantity(stock.getCurrStock());
					stockChange.setWaybillNo(stock.getWayBillNo());
					stockChangeService.save(stockChange);
				}
				break;

			case SIGN_DELIVERY:
				// 更新库存数量，减配载数同时增加已派送数
				for (Stock stock : goods) {
					stock.setTenantId(sign.getTenantId());
					stock.setBranchCode(sign.getBranchCode());
					stockService.updateStockAddDispatchedCount(stock);

					// 如果库存数量与运单数量不一致，则派送数量以运单数量为准,上面改变的是库存的数量，所以派送数量还要加上库存与运单数的差额
					if (stock.getCurrStock() != stock.getQuantity()) {
						stockService.updateDispatchedCount(stock);
					}
				}
				break;
			default:
				break;
			}

		} catch (Exception e) {
			throw new CLException("t3002");
		}
	}

	@Override
	public Sign findSignByWaybillNo(Integer tenantId, String wayBillNo) {
		return signDao.findSignByWaybillNo(tenantId, wayBillNo);
	}

}
