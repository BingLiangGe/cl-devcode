/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.tms.accountsheet.AccountSheet;
import com.chenlai.cloud.tms.accountsheet.IAccountSheetService;
import com.chenlai.cloud.tms.advancepay.IAdvanceRecordService;
import com.chenlai.cloud.tms.pettycashbook.IPettyCashBookService;
import com.chenlai.cloud.tms.quote.quoteprice.IQuotePriceService;
import com.chenlai.cloud.tms.quote.quoteprice.QuotePrice;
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

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IPettyCashBookService pettyCashBookService;

	@Autowired
	private IAdvanceRecordService advanceRecordService;

	@Autowired
	private IQuotePriceService quotePriceService;

	// 签收类型：自提
	private static final String SIGN_SELF = "self";

	// 签收类型：派送
	private static final String SIGN_DELIVERY = "delivery";

	private static final String BRANCH_SETTING = "pub_branchsetting";

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	private static Logger log = LoggerFactory.getLogger(SignServiceImpl.class);

	@Override
	public List<Sign> findSign(Sign sign) {
		return signDao.findSign(sign);
	}

	@Override
	public void saveSign(Sign sign) {

		List<Stock> goods = sign.getGoods();

		Date curTime = new Date();
		Integer tenantId = sign.getTenantId();
		String branchCode = sign.getBranchCode();

		try {

			// 保存签收信息
			signDao.saveSign(sign);

			// 运单问题件数置0
			wayBillService.updateTroubleCountZero(sign.getTenantId(), sign.getWayBillNo(), 0);

			switch (sign.getSignType()) {

			case SIGN_SELF:
				// 更新库存数量，减当前库存数同时增加已派送数
				StockChange stockChange = null;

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
					if (stock.getCurrStock() != null && stock.getQuantity() != null) {
						if (stock.getCurrStock().intValue() != stock.getQuantity().intValue()) {
							stock.setQuantity(stock.getCurrStock());
							stockService.updateDispatchedCount(stock);
						}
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

				break;

			case SIGN_DELIVERY:
				// 更新库存数量，减配载数同时增加已派送数
				for (Stock stock : goods) {
					stock.setTenantId(tenantId);
					stock.setBranchCode(branchCode);
					stockService.updateStockAddDispatchedCount(stock);

					// 如果库存数量与运单数量不一致，则派送数量以运单数量为准,上面改变的是库存的数量，所以派送数量还要加上库存与运单数的差额
					if (stock.getCurrStock() != null && stock.getQuantity() != null) {
						if (stock.getCurrStock().intValue() != stock.getQuantity().intValue()) {
							stockService.updateDispatchedCount(stock);
						}
					}
				}
				break;
			default:
				break;
			}

			// 将运单状态更改为已签收
			wayBillService.updateWayBillState(tenantId, branchCode, sign.getWayBillNo(), IWayBillService.WAYBILL_STATE_ON_SIGNED);

			// 回写中心对账单
			handleAccountSheet(tenantId, sign.getWayBillNo(), branchCode, curTime);

		} catch (CLException e) {
			throw new CLException(e.getCode());
		} catch (SQLException e) {
			log.error(e.toString());
		}
	}

	private void handleAccountSheet(Integer tenantId, String waybillNo, String branchCode, Date curTime) {
		try {
			// 回写中心对账单签收信息
			AccountSheet sheet = new AccountSheet();
			sheet.setTenantId(tenantId);
			sheet.setWaybillNo(waybillNo);
			List<AccountSheet> sheets = accountSheetService.find(sheet);
			if (sheets != null && sheets.size() > 0) {
				sheet = sheets.get(0);
				sheet.setSignBranch(branchCode);
				sheet.setSignDate(curTime);
				sheet.setSignState(1);
				sheet.setNextSiteCode(branchCode);
				String center = pettyCashBookService.findCenter(tenantId, branchCode);
				sheet.setNextSiteCenter(center);

				// 签收站的默认发件地回写账单目的地
				Map<String, Object> branchSettingParams = new HashMap<String, Object>();
				branchSettingParams.put("branchCode", branchCode);
				String defaultDestination = null;// 默认发件目的地，网点维护的值，如果该值为空则不回写
				List<IDynamicEntity> branchSettings = dynamicEntityService.find(tenantId, BRANCH_SETTING, branchSettingParams);
				if (branchSettings != null && branchSettings.size() > 0) {
					defaultDestination = branchSettings.get(0).getValue("defaultDestination");
					if (StringUtils.isNotBlank(defaultDestination)) {
						sheet.setReceiverDestination(defaultDestination);
					}
				}

				// 到付款处理：下一站财务中心收取下一站（即签收站）到付款
				advanceRecordService.saveCollectAmountAdvanceRecord(sheet, true);

				// 上一站财务中心付给上一站到付款
				advanceRecordService.saveCollectAmountAdvanceRecord(sheet, false);

				// 中心给派件费给下一站
				if (sheet.getApDeliveryFee() != 0) {
					advanceRecordService.saveDeliveryFeeAdvanceRecord(sheet, sheet.getApDeliveryFee(), "CL3");
				}
				if (sheet.getApOtherFee() != 0) {
					advanceRecordService.saveDeliveryFeeAdvanceRecord(sheet, sheet.getApOtherFee(), "CL12");
				}

				int transFeeQuoteType = 2;
				int deliveryQuoteTYpe = 3;

				// 如果默认发件地不为空，则需要更新账单目的地，并且重新计算费用
				if (StringUtils.isNotBlank(defaultDestination)) {

					// 计算中转费
					Map<String, Object> transFeeMap = this.callFee(tenantId, center, transFeeQuoteType, sheet);
					if (MapUtils.isNotEmpty(transFeeMap) && transFeeMap.get("errorMsg") == null) {
						Object transFeeObj = transFeeMap.get("result");
						double transFee = Double.valueOf(transFeeObj.toString());

						// 如果算出来的中转费有改变，则需要更新并改变预付款
						if (transFee != sheet.getArTransferFee()) {
							sheet.setArTransferFee(transFee);
						}
					}

					// 计算派件费
					Map<String, Object> deliveryFeeMap = this.callFee(tenantId, center, deliveryQuoteTYpe, sheet);
					if (MapUtils.isNotEmpty(deliveryFeeMap) && deliveryFeeMap.get("errorMsg") == null) {
						Object deliveryFeeObj = deliveryFeeMap.get("result");
						double deliveryFee = Double.valueOf(deliveryFeeObj.toString());

						// 如果算出来的派件费有改变，则需要更新并改变预付款
						if (deliveryFee != sheet.getApDeliveryFee()) {
							sheet.setApDeliveryFee(deliveryFee);
						}
					}
				}
				// 回写签收目的网点为下一站、下一站财务中心，签收站的默认发件目的地回写账单目的地
				List<AccountSheet> updateList = new ArrayList<AccountSheet>();
				updateList.add(sheet);
				// 调用对账单的修改方法
				accountSheetService.save(null, updateList);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new CLException("t70002");
		}
	}

	private Map<String, Object> callFee(Integer tenantId, String branchCode, int quoteType, AccountSheet sheet) {
		QuotePrice quotePrice = new QuotePrice();
		quotePrice.setTenantId(tenantId);
		quotePrice.setBranchCode(branchCode);
		quotePrice.setCalFeeMode(sheet.getCalFeeMode());
		quotePrice.setQuoteType(quoteType);
		quotePrice.setShippingMethodId(sheet.getShippingMethodId());
		quotePrice.setTransportTypeId(sheet.getTransportTypeId());
		quotePrice.setGoodsTypeId(sheet.getGoodsTypeId());
		quotePrice.setPickupMethodId(sheet.getPickupMethodId());
		quotePrice.setIsPaymentCollect(sheet.getGoodsPayment() > 0 ? 1 : 0);
		quotePrice.setIsBackBill(StringUtils.isNotBlank(sheet.getBackBillRemark()) ? 1 : 0);
		quotePrice.setDestinationRegion(sheet.getReceiverDestination());
		quotePrice.setSenderRegion(sheet.getSenderBranch());

		Map<String, Object> otherParams = new HashMap<String, Object>();
		otherParams.put("weight", sheet.getWeight());
		otherParams.put("volume", sheet.getVolume());
		otherParams.put("counts", sheet.getQuantity().doubleValue());

		Map<String, Object> result = null;
		try {
			result = quotePriceService.calcFee(quotePrice, otherParams);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public Sign findSignByWaybillNo(Integer tenantId, String wayBillNo) {
		return signDao.findSignByWaybillNo(tenantId, wayBillNo);
	}

}
