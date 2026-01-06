/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.tms.pettycashbook.IPettyCashBookService;
import com.chenlai.cloud.tms.stock.IStockChangeService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockChange;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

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

	// @Autowired
	// private IAccountSheetService accountSheetService;

	@Autowired
	private IPettyCashBookService pettyCashBookService;

	// 签收类型：自提
	private static final String SIGN_SELF = "self";

	// 签收类型：派送
	private static final String SIGN_DELIVERY = "delivery";

	private static Logger log = LoggerFactory.getLogger(SignServiceImpl.class);

	@Override
	public List<Sign> findSign(Sign sign) {
		return signDao.findSign(sign);
	}

	@Override
	public void saveSign(Sign sign) {

		List<Stock> goods = sign.getGoods();

		if (goods == null || goods.size() == 0) {
			throw new CLException("t3001");
		}

		Date curTime = new Date();
		Integer tenantId = sign.getTenantId();
		String branchCode = sign.getBranchCode();

		// 保存签收信息
		signDao.saveSign(sign);

		// 运单问题件数置0
		wayBillService.updateTroubleCountZero(sign.getTenantId(), sign.getWayBillNo(), 0);

		switch (sign.getSignType()) {

		case SIGN_SELF:
			// 更新库存数量，减当前库存数同时增加已派送数
			StockChange stockChange = null;
			try {
				for (Stock stock : goods) {
					// 检测运单有没有被签收
					List<WayBill> wayBills = wayBillService.findWayBillNo(tenantId, stock.getWayBillNo());
					if (wayBills != null && wayBills.size() > 0) {
						WayBill bill = wayBills.get(0);
						if (bill.getState() == IWayBillService.WAYBILL_STATE_ON_DELIVERY
								|| bill.getState() == IWayBillService.WAYBILL_STATE_ON_SIGNED) {
							throw new CLException("t3021", MessageHelper.getMessage("t3021", new String[] { " [" + bill.getWayBillNo() + "] " }));
						}
					}

					stock.setTenantId(tenantId);
					stock.setBranchCode(branchCode);
					stockService.updateCurrStockAddDispatchedCount(stock);

					// 如果库存数量与运单数量不一致，则派送数量以运单数量为准,上面改变的是库存的数量，所以派送数量还要加上库存与运单数的差额
					if (stock.getCurrStock().intValue() != stock.getQuantity().intValue()) {
						stock.setQuantity(stock.getCurrStock());
						stockService.updateDispatchedCount(stock);
					}

					// 登记库存异动信息
					stockChange = new StockChange();
					stockChange.setBillDetailId(stock.getBillDetailId());
					stockChange.setTenantId(sign.getTenantId());
					stockChange.setChangeType(IStockChangeService.DELIVERY_MIN);
					stockChange.setBranchCode(branchCode);
					stockChange.setOrderNo(stock.getWayBillNo());
					stockChange.setUpdateTime(curTime);
					stockChange.setQuantity(stock.getCurrStock());
					stockChange.setWaybillNo(stock.getWayBillNo());
					stockChangeService.save(stockChange);
				}
			} catch (SQLException e) {
				e.printStackTrace();
				log.error(e.toString());
			}
			break;

		case SIGN_DELIVERY:
			// 更新库存数量，减配载数同时增加已派送数
			for (Stock stock : goods) {
				stock.setTenantId(tenantId);
				stock.setBranchCode(branchCode);
				stockService.updateStockAddDispatchedCount(stock);

				// 如果库存数量与运单数量不一致，则派送数量以运单数量为准,上面改变的是库存的数量，所以派送数量还要加上库存与运单数的差额
				if (stock.getCurrStock().intValue() != stock.getQuantity().intValue()) {
					stockService.updateDispatchedCount(stock);
				}
			}
			break;
		default:
			break;
		}

		// 将运单状态更改为已签收
		wayBillService.updateWayBillState(tenantId, branchCode, sign.getWayBillNo(), IWayBillService.WAYBILL_STATE_ON_SIGNED);

		// 回写中心对账单签收信息
		// AccountSheet sheet = new AccountSheet();
		// sheet.setTenantId(tenantId);
		// sheet.setWaybillNo(sign.getWayBillNo());
		// List<AccountSheet> sheets = accountSheetService.find(sheet);
		// if (sheets != null && sheets.size() > 0) {
		// sheet = sheets.get(0);
		// sheet.setSignBranch(branchCode);
		// sheet.setSignDate(curTime);
		// sheet.setSignState(IWayBillService.WAYBILL_STATE_ON_SIGNED);
		// sheet.setNextSiteCode(branchCode);
		// String center = pettyCashBookService.findCenter(tenantId, branchCode);
		// sheet.setNextSiteCenter(center);
		// accountSheetService.update(sheet);
		// }
	}

	@Override
	public Sign findSignByWaybillNo(Integer tenantId, String wayBillNo) {
		return signDao.findSignByWaybillNo(tenantId, wayBillNo);
	}

}
