/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.pdascan;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.alibaba.dubbo.common.utils.StringUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.customer.ICustomerService;
import com.chenlai.cloud.tms.backbill.IBackBillService;
import com.chenlai.cloud.tms.sign.ISignService;
import com.chenlai.cloud.tms.sign.Sign;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.waybill.ITroublePackageService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.TroublePackage;
import com.chenlai.cloud.tms.waybill.WayBill;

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

	@Autowired
	private IBackBillService backBillService;

	@Autowired
	private ICustomerService customerService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private ITtPdaBillScanService pdaBillScanService;

	@Autowired
	private ITtPdaSignScanService pdaSignScanService;

	@Autowired
	private IPdaCollectScanService pdaCollectScanService;

	private static Logger log = LoggerFactory.getLogger(PdaScanServiceImpl.class);

	@Override
	public boolean syncPdaCollectData2Tbms(List<PdaCollectScan> collectBills) {
		boolean success = false;
		try {
			pdaCollectScanService.saveCollectBill(collectBills);
			success = true;
		} catch (Exception e) {
			log.error(e.toString());
			success = false;
		}
		return success;
	}

	/**
	 * 保存pdaBillscan
	 *
	 * @param List pdabillscanlist
	 * @return boolean
	 */
	@Override
	public boolean savePdaBillScan(List<TtPdaBillScan> pdabillscanlist) {
		// 保存结果
		boolean saveOk = false;
		int listSize = pdabillscanlist.size();
		int saveNum = 0;
		if (pdabillscanlist != null && pdabillscanlist.size() > 0) {
			for (TtPdaBillScan pdabillscan : pdabillscanlist) {
				String scanType = pdabillscan.getScanType();// 类型

				// 保存问题件 类型为:08
				if ("08".equalsIgnoreCase(scanType)) {
					try {
						// 验证问题件是否已被签收
						Map<String, Object> paramsMap = new HashMap<String, Object>();// 查询参数
						paramsMap.put("tenantId", pdabillscan.getTenantId());
						paramsMap.put("wayBillNo", pdabillscan.getOrderNo());
						List<IDynamicEntity> signs = dynamicEntityService.find(pdabillscan.getTenantId(), "st_signfor", paramsMap);
						if (signs != null && signs.size() > 0) {
							saveNum++;
							continue;// 已被签收则不在登记问题件；
						}
						paramsMap.clear();

						// 查询问题件类型的ID
						paramsMap.put("troubleTypeName", pdabillscan.getTruckNo());
						List<IDynamicEntity> troubleTypeList = dynamicEntityService.find(pdabillscan.getTenantId(), "pub_troubletype", paramsMap);
						TroublePackage troublePackage = new TroublePackage();
						troublePackage.setTroubleTypeId(Integer.parseInt(troubleTypeList.get(0).get("troubleTypeId").toString()));
						paramsMap.clear();

						// 查出运单的寄件网点
						paramsMap.put("waybillNo", pdabillscan.getOrderNo());
						paramsMap.put("tenantId", pdabillscan.getTenantId());
						List<IDynamicEntity> wayBillList = dynamicEntityService.find(pdabillscan.getTenantId(), "wb_waybill", paramsMap);
						troublePackage.setReceiveBranchCode(wayBillList.get(0).get("receiverBranch").toString());
						paramsMap.clear();

						// 保存问题件
						SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
						troublePackage.setBookTime(format.parse(pdabillscan.getOperateTime()));
						troublePackage.setBookBranchCode(pdabillscan.getBranchCode());
						troublePackage.setState(0);
						troublePackage.setBooker(pdabillscan.getUserId());// 登记人保存为userId;
						troublePackage.setTenantId(pdabillscan.getTenantId());
						troublePackage.setWayBillNo(pdabillscan.getOrderNo());
						troublePackageService.insert(troublePackage);
						saveNum++;// 添加成功则保存的数目+1
					} catch (Exception e) {
						e.printStackTrace();
					}
				} else {
					saveNum++;// 不是运单数目+1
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
	 * 保存PdaSignScan
	 *
	 * @param List
	 * @return
	 */
	@Override
	public boolean savePdaSignScan(List<TtPdaSignScan> pdasignscanlist) {
		try {
			SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
			if (pdasignscanlist.size() > 0) {
				for (TtPdaSignScan pdasignscan : pdasignscanlist) {

					System.out.println("========================   13");
					String branchCode = pdasignscan.getBranchCode();
					String wayBillNo = pdasignscan.getOrderNo();
					Integer tenantId = pdasignscan.getTenantId();

					// 如果该运单被签收过了，就不用保存签收数据了
					Sign findSign = signService.findSignByWaybillNo(tenantId, wayBillNo);
					if (findSign != null) {
						System.out.println("========================   14");
						continue;
					}
					System.out.println("========================   15");

					// 如果该运单在该网点没有库存，就不保存签收数据
					List<Stock> stocks = stockService.findStockByWayBillNoOnly(tenantId, wayBillNo, branchCode);
					System.out.println("========================   16");
					if (CollectionUtils.isEmpty(stocks)) {// 没有库存
						System.out.println("========================   17");
						continue;
					} else {
						boolean noStock = true;// 标记是否有库存
						for (Stock stock : stocks) {
							if (stock.getCurrStock() > 0) {// 有库存
								noStock = false;
								break;
							}
						}
						if (noStock) {// 没有库存
							continue;
						}
					}

					// 保存到签收业务表 start------------------------------
					Sign sign = new Sign();
					sign.setTenantId(tenantId);
					sign.setWayBillNo(wayBillNo);
					sign.setSignedPeople(pdasignscan.getSignedPeople());

					Double realCollectAmount = pdasignscan.getRealCollectAmount();
					Double realGoodsPayment = pdasignscan.getRealGoodsPayment();

					List<WayBill> waybills = wayBillService.findWayBill(tenantId, wayBillNo);
					if (waybills != null && waybills.size() > 0) {
						WayBill waybill = waybills.get(0);
						Double collectAmount = waybill.getCollectAmount();
						Double goodsPayment = waybill.getGoodsPayment();

						if (realCollectAmount != null && collectAmount != null && realCollectAmount.doubleValue() != collectAmount.doubleValue()) {
							sign.setCollectDifference(pdasignscan.getTroubleTypeName());
						}

						if (realGoodsPayment != null && goodsPayment != null && realGoodsPayment.doubleValue() != goodsPayment.doubleValue()) {
							sign.setPaymentDifference(pdasignscan.getTroubleTypeName());
						}
					}
					if (pdasignscan.getRealCollectAmount() != null) {// add by Summer 2015.12.26
						sign.setRealCollectAmount(pdasignscan.getRealCollectAmount());
					}
					if (pdasignscan.getRealGoodsPayment() != null) {// add by Summer 2015.12.26
						sign.setRealGoodsPayment(pdasignscan.getRealGoodsPayment());
					}
					sign.setBranchCode(branchCode);
					sign.setCreateTime(format.parse(pdasignscan.getOperateTime()));
					sign.setShippingDate(format.parse(pdasignscan.getOperateTime()));// 扫描时间就是出货时间--add by Summer
					sign.setSignDate(format.parse(pdasignscan.getOperateTime()));// 扫描时间就是签收时间--add by Summer

					sign.setOperator(pdasignscan.getStaffCode());

					System.out.println("========================   21");
					sign.setGoods(stockService.findStockByWayBillNoOnly(sign.getTenantId(), sign.getWayBillNo(), pdasignscan.getBranchCode())); // 添加签收运单的所有库存信息
					System.out.println("========================   22");
					sign.setSignType("self"); // 签收方式，自提

					// 保存签收表数据
					signService.saveSign(sign);
					System.out.println("========================   23");
					// 保存到签收业务表 end------------------------------
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;

	}

	@Override
	public boolean syncPdaData2Tbms(List<TtPdaBillScan> pdaScanList) {

		if (log.isInfoEnabled()) {
			log.info("Sync PDA scan data ...");
		}

		try {
			if (pdaScanList != null && pdaScanList.size() > 0) {

				if (log.isInfoEnabled()) {
					log.info(" sysc data size: " + pdaScanList.size());
				}

				TtPdaBillScan data = null;

				// 生成相关业务数据
				for (int i = 0, len = pdaScanList.size(); i < len; i++) {
					data = pdaScanList.get(i);
					if (data == null) {
						continue;
					}

					String scanType = data.getScanType();

					if (log.isInfoEnabled()) {
						log.info("scanType: " + scanType);
					}

					String backBillNo = data.getOrderNo();
					Integer tenantId = data.getTenantId();
					String branchCode = data.getBranchCode();
					Integer userId = data.getUserId();

					switch (scanType) {

					case "08": // 问题件扫描
						System.out.println("========================   0");
						if (!this.saveTroublePackage(data)) {
							System.out.println("========================   12");
							continue;
						}
						System.out.println("========================   11");
						break;

					case "13": // 回单收件扫描

						List<String> nos = backBillService.validateBackBillNo(backBillNo, tenantId, scanType);
						System.out.println("============================nos size============" + nos.size());
						if (nos == null || nos.size() == 0) {
							List<IDynamicEntity> pickupResult = backBillService.findScanInfo(backBillNo, tenantId, null, null);
							if (pickupResult != null && pickupResult.size() > 0) {
								System.out.println("================================== 19");
								this.savePDAData(pickupResult, userId, tenantId, scanType, backBillNo, branchCode, "", "收");
								System.out.println("================================== 21");
							}
						}
						System.out.println("================================== 24");
						break;

					case "11": // 回单发件扫描
						List<IDynamicEntity> arrivalResult = backBillService.findScanInfo(backBillNo, tenantId, null, null);
						if (arrivalResult != null && arrivalResult.size() > 0) {
							this.savePDAData(arrivalResult, userId, tenantId, scanType, backBillNo, branchCode, data.getSiteCode(), "发");
						}
						break;

					case "10": // 回单到件扫描
						List<IDynamicEntity> receiverResult = backBillService.findScanInfo(backBillNo, tenantId, null, null);
						if (receiverResult != null && receiverResult.size() > 0) {
							this.savePDAData(receiverResult, userId, tenantId, scanType, backBillNo, branchCode, data.getSiteCode(), "到");
						}

						break;

					case "12": // 回单返件扫描
						List<String> returnNos = backBillService.validateBackBillNo(backBillNo, tenantId, scanType);
						System.out.println("============================nos size============" + returnNos.size());
						if (returnNos == null || returnNos.size() == 0) {
							List<IDynamicEntity> senderResult = backBillService.findScanInfo(backBillNo, tenantId, null, null);
							if (senderResult != null && senderResult.size() > 0) {
								System.out.println("================================== 22");
								this.savePDAData(senderResult, userId, tenantId, scanType, backBillNo, branchCode, "", "返");
								System.out.println("================================== 26");
							}
						}
						System.out.println("================================== 30");
						break;

					default:
						break;
					}
				}

				// 同步写入TBMS数据库中
				pdaBillScanService.saveTransitBills(pdaScanList);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.toString());
			return false;
		}

		return true;
	}

	@Override
	public boolean syncPdaSignData2Tbms(List<TtPdaSignScan> pdaSignList) {
		boolean success = false;
		try {
			pdaSignScanService.saveSignBills(pdaSignList);
			System.out.println("========================   12");
			savePdaSignScan(pdaSignList);
			System.out.println("========================   39");
			success = true;
		} catch (Exception e) {
			log.error(e.toString());
			success = false;
		}
		return success;
	}

	/**
	 * 保存扫描记录
	 *
	 * @param result - 运单信息
	 * @param tenantId - 租户ID
	 * @param scanType - 扫描类型
	 * @param backBillNo - 回单号
	 * @param branchCode - 网点编号
	 * @param preOrNextBranch - 下一站或上一站
	 * @param status - 扫描状态
	 */
	private void savePDAData(List<IDynamicEntity> result, Integer userId, Integer tenantId, String scanType, String backBillNo, String branchCode,
			String preOrNextBranch, String status) {

		Map<String, Object> scanInfo = result.get(0);
		DynamicExchangeEntity exchangeEntity = new DynamicExchangeEntity();
		DynamicEntity entity = new DynamicEntity();

		entity.put("tenantId", tenantId);
		entity.put("backBillNo", backBillNo);
		entity.put("waybillNo", scanInfo.get("waybillNo"));
		entity.put("branchCode", branchCode);
		entity.put("scanType", scanType);
		entity.put("status", this.getBranchName(tenantId, branchCode) + "已 " + status + "件");
		entity.put("remark", "");
		if (StringUtils.isNotEmpty(preOrNextBranch)) {
			entity.put("preOrNextBranch", preOrNextBranch);
		}
		List<IDynamicEntity> mainList = new ArrayList<IDynamicEntity>();
		mainList.add(entity);
		exchangeEntity.setMain(mainList);

		UserSession user = new UserSession();
		user.setTenantId(tenantId);
		user.setUserId(userId);

		boolean success = backBillService.saveScanInfo(exchangeEntity, user);

		if (success && log.isInfoEnabled()) {
			log.info("backBillNo: " + backBillNo + "already sync success.");
		}
	}

	/**
	 * 获取网点名称
	 *
	 * @param tenantId - 租户ID
	 * @param branchCode - 网点编号
	 * @return branchName
	 */
	private String getBranchName(Integer tenantId, String branchCode) {
		Branch branch = branchService.findByCode(tenantId, branchCode);
		return branch == null ? "" : branch.getBranchName();
	}

	/**
	 * 保存问题件
	 *
	 * @param TtPdaBillScan pdabillscan
	 * @return true or false
	 */
	@Override
	public boolean saveTroublePackage(TtPdaBillScan pdabillscan) {

		boolean result = false;

		if (log.isInfoEnabled()) {
			log.info("保存PDA扫描过来的问题件");
		}

		try {
			// 验证问题件是否已被签收
			System.out.println("========================   1");
			Integer counts = pdaBillScanService.comfirmWaybillSign(pdabillscan.getTenantId(), pdabillscan.getOrderNo());
			System.out.println("========================   2");
			if (counts != null && counts > 0) {
				System.out.println("========================   3");
				result = false;
				return result;
			}
			System.out.println("========================  4");

			// 查询问题件类型的ID
			TroublePackage troublePackage = new TroublePackage();
			Integer troubleTypeId = pdaBillScanService.findTroubleType(pdabillscan.getTenantId(), pdabillscan.getTruckNo());
			System.out.println("========================  5");
			troublePackage.setTroubleTypeId(troubleTypeId);

			// 查出运单的接收网点
			String receiverBranch = pdaBillScanService.findWaybillReceiverBranch(pdabillscan.getTenantId(), pdabillscan.getOrderNo());
			System.out.println("========================  6");
			troublePackage.setReceiveBranchCode(receiverBranch);

			// 保存问题件
			SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
			troublePackage.setBookTime(format.parse(pdabillscan.getOperateTime()));
			troublePackage.setBookBranchCode(pdabillscan.getBranchCode());
			troublePackage.setState(0);
			troublePackage.setBooker(pdabillscan.getUserId());// 登记人保存为userId;
			troublePackage.setTenantId(pdabillscan.getTenantId());
			troublePackage.setWayBillNo(pdabillscan.getOrderNo());
			troublePackage.setAttachName(pdabillscan.getPhotoGraph());
			troublePackage.setAttachUrl(pdabillscan.getPhotoGraph());
			System.out.println("========================   9");
			troublePackageService.insert(troublePackage);
			System.out.println("========================   10");
			result = true;
		} catch (SQLException e) {
			e.printStackTrace();
			result = false;
			return result;
		} catch (Exception e1) {
			e1.printStackTrace();
			result = false;
			return result;
		}
		return result;
	}

}
