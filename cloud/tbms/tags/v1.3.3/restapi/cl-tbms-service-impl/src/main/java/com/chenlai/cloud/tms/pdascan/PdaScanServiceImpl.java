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
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.customer.Customer;
import com.chenlai.cloud.paas.customer.ICustomerService;
import com.chenlai.cloud.tms.backbill.IBackBillService;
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

	private static Logger log = LoggerFactory.getLogger(PdaScanServiceImpl.class);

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

					// 保存到签收业务表 start------------------------------
					Sign sign = new Sign();
					sign.setTenantId(tenantId);
					sign.setWayBillNo(wayBillNo);
					sign.setSignedPeople(pdasignscan.getSignedPeople());
					sign.setRealCollectAmount(pdasignscan.getRealCollectAmount());
					sign.setCollectDifference(pdasignscan.getCollectDifference());
					sign.setRealGoodsPayment(pdasignscan.getRealGoodsPayment());
					sign.setPaymentDifference(pdasignscan.getPaymentDifference());
					sign.setBranchCode(branchCode);
					sign.setCreateTime(format.parse(pdasignscan.getOperateTime()));
					sign.setShippingDate(format.parse(pdasignscan.getOperateTime()));// 扫描时间就是出货时间--add by Summer

					sign.setOperator(pdasignscan.getStaffCode());

					sign.setGoods(stockService.findStockByWayBillNoOnly(sign.getTenantId(), sign.getWayBillNo(), pdasignscan.getBranchCode())); // 添加签收运单的所有库存信息

					sign.setSignType("self"); // 签收方式，自提

					// 保存签收表数据
					signService.saveSign(sign);
				} catch (SQLException e) {
					e.printStackTrace();
				} catch (Exception e) {
					e.printStackTrace();
				}
				// 保存到签收业务表 end------------------------------
			}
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

						this.saveTroublePackage(data);

						break;
					case "13": // 回单收件扫描

						int receiver = data.getCustomerId();
						String receiverName = this.getCustomerName(tenantId, receiver);
						List<IDynamicEntity> pickupResult = backBillService.findScanInfo(backBillNo, tenantId, receiverName, null);
						if (pickupResult != null && pickupResult.size() > 0) {
							this.savePDAData(pickupResult, userId, tenantId, scanType, backBillNo, branchCode, "", "收");
						}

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

						int sender = data.getCustomerId();
						String senderName = this.getCustomerName(tenantId, sender);
						List<IDynamicEntity> senderResult = backBillService.findScanInfo(backBillNo, tenantId, null, senderName);
						if (senderResult != null && senderResult.size() > 0) {
							this.savePDAData(senderResult, userId, tenantId, scanType, backBillNo, branchCode, "", "返");
						}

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
			savePdaSignScan(pdaSignList);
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
	 * 获取客户名称
	 *
	 * @param tenantId - 租户ID
	 * @param customerId - 客户ID
	 * @return customerName
	 */
	private String getCustomerName(Integer tenantId, Integer customerId) {
		Customer customer = new Customer();
		customer.setTenantId(tenantId);
		customer.setCustomerId(customerId);
		List<Customer> receivers = customerService.find(customer);
		return receivers != null && receivers.size() > 0 ? receivers.get(0).getCustomerName() : null;
	}

	/**
	 * 保存问题件
	 *
	 * @param TtPdaBillScan pdabillscan
	 * @return
	 */
	@Override
	public void saveTroublePackage(TtPdaBillScan pdabillscan) {
		if (log.isInfoEnabled()) {
			log.info("保存PDA扫描过来的问题件");
		}
		try {
			// 验证问题件是否已被签收
			Map<String, Object> paramsMap = new HashMap<String, Object>();// 查询参数
			paramsMap.put("tenantId", pdabillscan.getTenantId());
			paramsMap.put("wayBillNo", pdabillscan.getOrderNo());
			List<IDynamicEntity> signs = dynamicEntityService.find(pdabillscan.getTenantId(), "st_signfor", paramsMap);
			if (signs != null && signs.size() > 0) {
				return;
			}
			paramsMap.clear();

			// 查询问题件类型的ID
			paramsMap.put("tenantId", pdabillscan.getTenantId());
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

			// 保存问题件
			SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
			troublePackage.setBookTime(format.parse(pdabillscan.getOperateTime()));
			troublePackage.setBookBranchCode(pdabillscan.getBranchCode());
			troublePackage.setState(0);
			troublePackage.setBooker(pdabillscan.getUserId());// 登记人保存为userId;
			troublePackage.setTenantId(pdabillscan.getTenantId());
			troublePackage.setWayBillNo(pdabillscan.getOrderNo());
			troublePackage.setBooker(pdabillscan.getUserId());
			troublePackageService.insert(troublePackage);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new CLException(e);
		} catch (Exception e1) {
			e1.printStackTrace();
			throw new CLException("t5003");
		}
	}
}
