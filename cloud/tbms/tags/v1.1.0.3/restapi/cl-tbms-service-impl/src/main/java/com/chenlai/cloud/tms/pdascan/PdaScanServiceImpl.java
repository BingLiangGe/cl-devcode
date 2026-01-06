/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.pdascan;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.tms.sign.ISignService;
import com.chenlai.cloud.tms.sign.Sign;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.waybill.ITroublePackageService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.TroublePackage;

/**
 * pda扫描实现类
 * 
 * @author vincent.deng
 */
@Service("IPdaScanService")
public class PdaScanServiceImpl implements IPdaScanService {

	@Autowired
	private ISignService signService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private ITroublePackageService troublePackageService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 保存pdaBillscan
	 * 
	 * @param List
	 * @return
	 */
	@Override
	public boolean savePdaBillScan(List<TtPdaBillScan> pdabillscanlist) {
		// 保存结果
		boolean saveOk = false;
		int listSize = pdabillscanlist.size();
		int saveNum = 0;
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
		if (pdabillscanlist != null && pdabillscanlist.size() > 0) {
			for (TtPdaBillScan pdabillscan : pdabillscanlist) {
				String scanType = pdabillscan.getScanType();// 类型
				// 保存问题件 类型为:08
				if ("08".equalsIgnoreCase(scanType)) {
					TroublePackage troublePackage = new TroublePackage();
					Map<String, Object> paramsMap = new HashMap<String, Object>();
					try {
						paramsMap.put("troubleTypeName", pdabillscan.getTruckNo());
						List<IDynamicEntity> troubleTypeList = dynamicEntityService.find(pdabillscan.getTenantId(), "pub_troubletype", paramsMap);
						troublePackage.setTroubleTypeId(Integer.parseInt(troubleTypeList.get(0).get("troubleTypeId").toString()));
					} catch (SQLException e1) {
						e1.printStackTrace();
					}
					troublePackage.setBookBranchCode(pdabillscan.getBranchCode());
					troublePackage.setState(0);
					// troublePackage.setRemark(pdabillscan.getTruckNo());
					troublePackage.setRemark(pdabillscan.getStaffCode());// 暂时把员工CODE保存在备注里
					troublePackage.setTenantId(pdabillscan.getTenantId());
					troublePackage.setWayBillNo(pdabillscan.getOrderNo());
					try {
						troublePackage.setBookTime(format.parse(pdabillscan.getOperateTime()));
						// 查出运单的寄件网点
						paramsMap.clear();
						paramsMap.put("waybillNo", pdabillscan.getOrderNo());
						paramsMap.put("tenantId", pdabillscan.getTenantId());
						List<IDynamicEntity> wayBillList = dynamicEntityService.find(pdabillscan.getTenantId(), "wb_waybill", paramsMap);
						troublePackage.setReceiveBranchCode(wayBillList.get(0).get("receiverBranch").toString());
						// 保存问题件
						troublePackageService.insert(troublePackage);
						saveNum++;// 添加成功则保存的数目+1
					} catch (Exception e) {
						e.printStackTrace();
					}
				}

				// 保存运单 类型为:03
				if ("03".equals(scanType)) {
				}
			}
		}
		if (saveNum == listSize) {
			saveOk = true;
			return saveOk;
		} else {
			return saveOk;
		}
	}

	/**
	 * 保存运单信息
	 *
	 * @param pdasignscanlist 扫描实体对象
	 * @return true:保存成功 false:保存失败
	 * @throws Exception
	 */
	public boolean saveWayBill(List<TtPdaBillScan> pdasignscanlist) throws Exception {

		return true;
	}

	/**
	 * 保存PdaSignScan
	 * 
	 * @param List
	 * @return
	 */
	@Override
	public boolean savePdaSignScan(List<TtPdaSignScan> pdasignscanlist) {

		SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
		if (pdasignscanlist.size() > 0) {
			for (TtPdaSignScan pdasignscan : pdasignscanlist) {

				String branchCode = pdasignscan.getBranchCode();
				String wayBillNo = pdasignscan.getOrderNo();
				Integer tenantId = pdasignscan.getTenantId();

				// 如果该运单被签收过了，就不用保存签收数据了
				Sign findSign = signService.findSignByWaybillNo(tenantId, wayBillNo);
				if (findSign != null) {
					continue;
				}

				//
				try {
					Map<String, Object> paramsMap = new HashMap<String, Object>();
					paramsMap.put("waybillNo", wayBillNo);
					paramsMap.put("tenantId", tenantId);
					List<IDynamicEntity> wayBills = dynamicEntityService.find(tenantId, "wb_waybill", paramsMap);
					if (CollectionUtils.isNotEmpty(wayBills)) {
						String receiverBranch = wayBills.get(0).getValue("receiverBranch");
						if (branchCode != null && !branchCode.equals(receiverBranch)) { // pda操作的网点，和运单的目的网点不一样，就不保存签收数据
							continue;
						}
					}
				} catch (SQLException e) {
					throw new CLException(e);
				}

				// 保存到签收业务表 start------------------------------
				Sign sign = new Sign();
				sign.setTenantId(tenantId);
				sign.setWayBillNo(wayBillNo);
				// sign.setShippingDate(shippingDate); //出货日期
				sign.setSignedPeople(pdasignscan.getSignedPeople());
				// sign.setConfirmMode(confirmMode); //#验证方式#可选值：1-身份证 2-密码
				// sign.setIdNumber(idNumber); //idNumber#身份证号码
				// sign.setSignRemark(signRemark); //signRemark#签收说明
				sign.setRealCollectAmount(pdasignscan.getRealCollectAmount());
				// sign.setGetCollectDate(getCollectDate); //#到付收款日期
				// sign.setCollectPaymethod(collectPaymethod); //到付支付方式
				sign.setCollectDifference(pdasignscan.getCollectDifference());
				sign.setRealGoodsPayment(pdasignscan.getRealGoodsPayment());
				// sign.setGetPaymentDate(getPaymentDate); //代收货收款日期
				// sign.setPaymentPaymethod(paymentpaymethod); //代收支付方式
				sign.setPaymentDifference(pdasignscan.getPaymentDifference());
				// sign.setBackBillState(backbillstate); //#回单状态#可选值：1:已结清；0:未结清
				// sign.setSignDate(signdate); //签收时间
				sign.setBranchCode(branchCode);
				// sign.setCreator(creator); //创建人
				try {
					sign.setCreateTime(format.parse(pdasignscan.getOperateTime()));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				sign.setOperator(pdasignscan.getStaffCode());

				sign.setGoods(stockService.findStockByWayBillNoOnly(sign.getTenantId(), sign.getWayBillNo(), pdasignscan.getBranchCode())); // 添加签收运单的所有库存信息

				sign.setSignType("self"); // 签收方式，自提

				// 保存签收表数据
				signService.saveSign(sign);
				// 保存到签收业务表 end------------------------------
			}
		}
		return true;
	}

}
