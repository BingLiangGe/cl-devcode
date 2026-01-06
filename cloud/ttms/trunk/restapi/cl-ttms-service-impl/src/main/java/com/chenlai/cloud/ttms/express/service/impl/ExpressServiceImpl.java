/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.service.impl;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.tms.pdascan.IPdaScanService;
import com.chenlai.cloud.tms.pdascan.PdaCollectScan;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.tms.pdascan.TtPdaSignScan;
import com.chenlai.cloud.tms.tenantsetting.ITenantSettingService;
import com.chenlai.cloud.tms.tenantsetting.TenantSetting;
import com.chenlai.cloud.ttms.express.dao.ICollectBillDao;
import com.chenlai.cloud.ttms.express.entity.CollectBill;
import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.entity.TransitBill;
import com.chenlai.cloud.ttms.express.service.IExpressService;
import com.chenlai.cloud.ttms.express.service.ISignBillService;
import com.chenlai.cloud.ttms.express.service.ITransitBillService;
import com.chenlai.cloud.ttms.utils.TtmsConstants;

/**
 * 快件扫描
 * 
 * @author swing.luo
 */
@Service("expressService")
public class ExpressServiceImpl implements IExpressService {

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private ISignBillService signBillService;

	private SimpleDateFormat dataFormat = new SimpleDateFormat("yyyyMMddHHmmss");

	@Autowired
	private IPdaScanService pdaScanService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private ICollectBillDao collectBillDao;

	// 租户参数配置
	@Autowired
	private ITenantSettingService tenantSettingService;

	@Override
	public List<List<?>> saves(Integer batchSize, Integer userId, List<TransitBill> transitBills, List<SignBill> signBills,
			List<CollectBill> collectBills) {
		List<List<?>> pubList = new ArrayList<List<?>>();
		// 保存扫描件
		if (transitBills != null && !transitBills.isEmpty()) {
			List<List<TransitBill>> subLists = getSubList(batchSize, transitBills);
			for (List<TransitBill> trans : subLists) {
				for (TransitBill bill : trans) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperationTime()));
					bill.setUserId(userId);
					// 问题件类型传过来的是code，需要转换成名称
					if ("08".equals(bill.getScanType())) {
						String troubleTypeName = this.getTroubleTypeName(bill.getTenantId(), bill.getTruckNo());
						bill.setTruckNo(troubleTypeName);
					}
				}
				transitBillService.saveTransitBills(trans);
			}
		}

		// 保存签收件
		if (signBills != null && !signBills.isEmpty()) {
			List<List<SignBill>> subLists = getSubList(batchSize, signBills);
			for (List<SignBill> signs : subLists) {
				for (SignBill bill : signs) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperationTime()));
				}
				signBillService.saveSignBills(signs);
			}
		}

		// 保存揽件扫描
		if (collectBills != null && !collectBills.isEmpty()) {
			List<List<CollectBill>> subLists = getSubList(batchSize, collectBills);
			Date curDate = new Date();
			for (List<CollectBill> collects : subLists) {
				for (CollectBill bill : collects) {
					Integer tenantId = bill.getTenantId();
					String packageTypeCode = bill.getPackageTypeCode();
					String pickupMethodCode = bill.getPickupMethodCode(); // 未用到
					String payMethodCode = bill.getPayMethodCode();
					String transportTypeCode = bill.getTransportTypeCode();
					String currencyCode = bill.getCurrencyCode(); // 未用到
					String settlementTypeCode = bill.getSettlementTypeCode();
					String shippingMethodCode = bill.getShippingMethodCode();
					String receiverDestination = bill.getReceiverDestination();

					if (tenantId == null || StringUtils.isBlank(packageTypeCode) || StringUtils.isBlank(payMethodCode)
							|| StringUtils.isBlank(transportTypeCode) || StringUtils.isBlank(settlementTypeCode)
							|| StringUtils.isBlank(shippingMethodCode)) {
						throw new CLException(TtmsConstants.CODE_20001);
					}

					// 根据目的地查找所属网点 add by jerry.chen
					bill.setReceiverBranch(this.getDestinationBranchCode(tenantId, receiverDestination));
					// end 根据目的地查找所属网点

					bill.setPackageTypeId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_PACKAGETYPE, packageTypeCode,
							TtmsConstants.PACKAGETYPECODE, TtmsConstants.PACKAGETYPEID));
					if (!StringUtils.isBlank(pickupMethodCode)) {
						bill.setPickupMethodId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_PICKUPMETHOD, pickupMethodCode,
								TtmsConstants.PICKUPMETHODCODE, TtmsConstants.PICKUPMETHODID));
					}
					bill.setPayMethodId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_PAYMETHOD, payMethodCode, TtmsConstants.PAYMETHODCODE,
							TtmsConstants.PAYMETHODID));
					bill.setTransportTypeId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_TRANSPORTTYPE, transportTypeCode,
							TtmsConstants.TRANSPORTTYPECODE, TtmsConstants.TRANSPORTTYPEID));
					if (!StringUtils.isBlank(currencyCode)) {
						bill.setCurrencyId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_CURRENCY, currencyCode, TtmsConstants.CURRENCYCODE,
								TtmsConstants.CURRENCYID));
					}
					bill.setSettlementTypeId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_SETTLEMENTTYPE, settlementTypeCode,
							TtmsConstants.SETTLEMENTTYPECODE, TtmsConstants.SETTLEMENTTYPEID));
					bill.setShippingMethodId(this.getPubIdByCode(tenantId, TtmsConstants.PUB_SHIPPINGMETHOD, shippingMethodCode,
							TtmsConstants.SHIPPINGMETHODCODE, TtmsConstants.SHIPPINGMETHODID));
					bill.setUpdateTime(curDate);
					bill.setSenderBranch(bill.getBranchCode() == null ? null : bill.getBranchCode());
					bill.setChildBillCode(getChildBill(tenantId, bill.getBillCode(), bill.getQuantity()));
				}
				collectBillDao.saveCollectBill(collects);
			}
		}
		pubList.add(collectBills);
		return pubList;
	}

	@Override
	public void save2Tbms(Integer batchSize, Integer userId, List<TransitBill> transitBills, List<SignBill> signBills, List<CollectBill> collectBills) {

		// 保存扫描件
		if (transitBills != null && !transitBills.isEmpty()) {
			List<List<TransitBill>> subLists = getSubList(batchSize, transitBills);
			for (List<TransitBill> trans : subLists) {
				for (TransitBill bill : trans) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperationTime()));
					bill.setUserId(userId);
				}
				// 将扫描数据同步到Tbms业务中 add by Jerry.chen 2015/07/10
				pdaScanService.syncPdaData2Tbms(this.conventBeas(trans));
			}
		}
		// 保存签收件
		if (signBills != null && !signBills.isEmpty()) {
			List<List<SignBill>> subLists = getSubList(batchSize, signBills);
			for (List<SignBill> signs : subLists) {
				for (SignBill bill : signs) {
					bill.setOperateTimeConvert(convert2Date(bill.getOperationTime()));
				}
				// 将签收扫描数据同步到Tbms业务中 add by Jerry.chen 2015/07/21
				pdaScanService.syncPdaSignData2Tbms(this.conventSignBeans(signs));
			}
		}

		// 保存揽件扫描
		if (collectBills != null && !collectBills.isEmpty()) {
			List<List<CollectBill>> subLists = getSubList(batchSize, collectBills);
			for (List<CollectBill> collects : subLists) {
				// 将揽件扫描数据同步到TBMS扫描中 add by Jerry.chen 2015/12/07
				pdaScanService.syncPdaCollectData2Tbms(this.conventCollectBeans(collects));
			}
		}
	}

	/**
	 * 
	 * 生成子单号
	 *
	 * @param tenantId 租户Id
	 * @param billCode 运单号
	 * @param quantity 件数
	 * @return
	 */
	private String getChildBill(Integer tenantId, String billCode, Integer quantity) {
		// 是否主单作为子单
		boolean asChildBillFlag = false;
		List<TenantSetting> tenantSettingList = tenantSettingService.find(tenantId);
		if (tenantSettingList != null && tenantSettingList.size() > 0) {
			// 取其中一条
			TenantSetting tenantSetting = tenantSettingList.get(0);
			// 1-是 0-否
			Integer asChildBill = tenantSetting.getAsChildBill();
			if (asChildBill != null && asChildBill == 1) {
				asChildBillFlag = true;
			} else {
				asChildBillFlag = false;
			}
		} else {
			asChildBillFlag = false;
		}
		StringBuffer childBillBuf = new StringBuffer();
		if (quantity != null && quantity != 0) {
			for (int i = 0; i < quantity; i++) {
				if (asChildBillFlag && i == 0) {
					// 主单作为子单且第一条
					continue;
				} else {
					childBillBuf.append(billCode + "-" + quantity + "-" + (i + 1)).append(",");
				}
			}
			if (childBillBuf != null && childBillBuf.length() > 0) {
				childBillBuf.delete(childBillBuf.length() - 1, childBillBuf.length());
			}
		}
		return childBillBuf.toString();
	}

	/**
	 * 通用编号转ID
	 *
	 * @param tenantId - 租户ID
	 * @param bocode 业务对象编号
	 * @param pdaCode - pda传入编号
	 * @param fieldCode - bo_bizfieldmeta表中fieldcode字段对应编号值
	 * @param fieldId - bo_bizfieldmeta表中fieldcode字段对应ID值
	 * @return ID值
	 */
	private Integer getPubIdByCode(int tenantId, String bocode, String pdaCode, String fieldCode, String fieldId) {
		Map<String, Object> params = new HashMap<String, Object>();
		// key需对应bo_bizfieldmeta表中的fieldcode列中编号
		params.put(fieldCode, pdaCode);
		try {
			List<IDynamicEntity> result = dynamicEntityService.find(tenantId, bocode, params);
			if (result != null && result.size() > 0) {
				return Integer.valueOf(result.get(0).get(fieldId).toString());
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 依据目的地获取所属网点
	 *
	 * @param tenantId - 租户ID
	 * @param destinationCode - 目的地编号
	 * @return branchCode
	 */
	private String getDestinationBranchCode(Integer tenantId, String destinationCode) {
		if (StringUtils.isBlank(destinationCode) || tenantId == null) {
			return null;
		}

		String branchCode = null;
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("destinationCode", destinationCode);
		try {
			List<IDynamicEntity> result = dynamicEntityService.find(tenantId, "pub_destination", params);
			if (result != null && result.size() > 0) {
				branchCode = result.get(0).get("branchCode").toString();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return branchCode;
	}

	/**
	 * 根据问题件编号获取问题件名称
	 *
	 * @param tenantId - 租户ID
	 * @param troubleTypeCode - 问题件编码
	 * @return troubleTypeName
	 */
	private String getTroubleTypeName(Integer tenantId, String troubleTypeCode) {
		if (StringUtils.isBlank(troubleTypeCode) || tenantId == null) {
			return null;
		}

		String troubleTypeName = null;
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("troubleTypeCode", troubleTypeCode);
		try {
			List<IDynamicEntity> result = dynamicEntityService.find(tenantId, "pub_troubletype", params);
			if (result != null && result.size() > 0) {
				troubleTypeName = result.get(0).get("troubleTypeName").toString();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return troubleTypeName;
	}

	private List<PdaCollectScan> conventCollectBeans(List<CollectBill> srcList) {
		List<PdaCollectScan> desList = new ArrayList<PdaCollectScan>();
		if (srcList != null && srcList.size() > 0) {
			PdaCollectScan tb = null;
			for (CollectBill tt : srcList) {
				tb = new PdaCollectScan();
				tb.setBackBillNo(tt.getBackBillNo());
				tb.setBillCode(tt.getBillCode());
				tb.setBranchCode(tt.getBranchCode());
				tb.setCurrencyCode(tt.getCurrencyCode());
				tb.setCurrencyId(tt.getCurrencyId());
				tb.setDeviceNo(tt.getDeviceNo());
				tb.setGoodsName(tt.getGoodsName());
				tb.setGoodsPayment(tt.getGoodsPayment());
				tb.setInsurance(tt.getInsurance());
				tb.setGoodsValue(tt.getGoodsValue());
				tb.setOperationTime(tt.getOperationTime());
				tb.setPackageTypeId(tt.getPackageTypeId());
				tb.setPackageTypeCode(tt.getPackageTypeCode());
				tb.setPayMethodId(tt.getPayMethodId());
				tb.setPayMethodCode(tt.getPayMethodCode());
				tb.setPickupMethodId(tt.getPickupMethodId());
				tb.setPickupMethodCode(tt.getPickupMethodCode());
				tb.setQuantity(tt.getQuantity());
				tb.setReceiver(tt.getReceiver());
				tb.setReceiverAddress(tt.getReceiverAddress());
				tb.setReceiverBranch(tt.getReceiverBranch());
				tb.setReceiverCustomer(tt.getReceiverCustomer());
				tb.setReceiverCustomerName(tt.getReceiverCustomerName());
				tb.setReceiverDestination(tt.getReceiverDestination());
				tb.setReceiverTel(tt.getReceiverTel());
				tb.setRemarks(tt.getRemarks());
				tb.setSender(tt.getSender());
				tb.setSenderAddress(tt.getSenderAddress());
				tb.setSenderBranch(tt.getSenderBranch());
				tb.setSenderCustomer(tt.getSenderCustomer());
				tb.setSenderCustomerName(tt.getSenderCustomerName());
				tb.setSenderTel(tt.getSenderTel());
				tb.setStaffCode(tt.getStaffCode());
				tb.setTenantId(tt.getTenantId());
				tb.setTotalFreight(tt.getTotalFreight());
				tb.setTotalVolume(tt.getTotalVolume());
				tb.setTotalWeight(tt.getTotalWeight());
				tb.setTransportTypeId(tt.getTransportTypeId());
				tb.setTransportTypeCode(tt.getTransportTypeCode());
				tb.setWaitforNotion(tt.getWaitforNotion());
				tb.setUpdateTime(tt.getUpdateTime());
				tb.setChildBillCode(tt.getChildBillCode());
				tb.setSettlementTypeId(tt.getSettlementTypeId());
				tb.setSettlementTypeCode(tt.getSettlementTypeCode());
				tb.setShippingMethodId(tt.getShippingMethodId());
				tb.setShippingMethodCode(tt.getShippingMethodCode());
				desList.add(tb);
			}
		}
		return desList;
	}

	/**
	 * 将TTMS中的签收扫描实体类重新封装给TBMS实体类
	 *
	 * @param srcList - TTMS签收扫描实体类集合
	 * @return TBMS签收扫描实体类集合
	 */
	private List<TtPdaSignScan> conventSignBeans(List<SignBill> srcList) {
		List<TtPdaSignScan> desList = new ArrayList<TtPdaSignScan>();
		if (srcList != null && srcList.size() > 0) {
			TtPdaSignScan tbmsBean = null;
			for (SignBill ttmsBean : srcList) {
				tbmsBean = new TtPdaSignScan();
				tbmsBean.setBranchCode(ttmsBean.getBranchCode());
				tbmsBean.setCollectDifference(ttmsBean.getCollectDifference());
				tbmsBean.setComments(ttmsBean.getComments());
				tbmsBean.setDeviceNo(ttmsBean.getDeviceNo());
				tbmsBean.setOperateTime(ttmsBean.getOperationTime());
				tbmsBean.setOrderNo(ttmsBean.getOrderNo());
				tbmsBean.setPaymentDifference(ttmsBean.getPaymentDifference());
				tbmsBean.setPhotoGraph(ttmsBean.getPhotoGraph());
				tbmsBean.setRealCollectAmount(ttmsBean.getRealCollectAmount());
				tbmsBean.setRealGoodsPayment(ttmsBean.getRealGoodsPayment());
				tbmsBean.setSignBillId(ttmsBean.getSignBillId());
				tbmsBean.setSignedPeople(ttmsBean.getSignedPeople());
				tbmsBean.setStaffCode(ttmsBean.getStaffCode());
				tbmsBean.setStatus(ttmsBean.getStatus());
				tbmsBean.setTenantId(ttmsBean.getTenantId());
				tbmsBean.setTroubleTypeName(ttmsBean.getTroubleTypeName());
				tbmsBean.setUploadTime(ttmsBean.getUploadTime());
				tbmsBean.setOperateTimeConvert(ttmsBean.getOperateTimeConvert());
				desList.add(tbmsBean);
			}
		}
		return desList;
	}

	/**
	 * 将TTMS中的扫描实体类重新封装给TBMS实体类
	 *
	 * @param srcList - TTMS扫描实体类集合
	 * @return TBMS扫描实体类集合
	 */
	private List<TtPdaBillScan> conventBeas(List<TransitBill> srcList) {
		List<TtPdaBillScan> desList = new ArrayList<TtPdaBillScan>();
		if (srcList != null && srcList.size() > 0) {
			TtPdaBillScan tbmsBean = null;
			for (TransitBill ttmsBean : srcList) {
				tbmsBean = new TtPdaBillScan();
				tbmsBean.setUserId(ttmsBean.getUserId());
				tbmsBean.setBranchCode(ttmsBean.getBranchCode());
				tbmsBean.setComments(ttmsBean.getComments());
				tbmsBean.setCustomerCode(ttmsBean.getCustomerCode());
				tbmsBean.setDeviceNo(ttmsBean.getDeviceNo());
				tbmsBean.setOperateTime(ttmsBean.getOperationTime());
				tbmsBean.setOrderNo(ttmsBean.getOrderNo());
				tbmsBean.setQuantity(ttmsBean.getQuantity());
				tbmsBean.setPhotoGraph(ttmsBean.getPhotoGraph());
				tbmsBean.setScanType(ttmsBean.getScanType());
				tbmsBean.setSiteCode(ttmsBean.getSiteCode());
				tbmsBean.setStaffCode(ttmsBean.getStaffCode());
				tbmsBean.setStatus(ttmsBean.getStatus());
				tbmsBean.setTenantId(ttmsBean.getTenantId());
				tbmsBean.setTransitBillId(ttmsBean.getTransitBillId());
				tbmsBean.setTruckNo(ttmsBean.getTruckNo());
				tbmsBean.setUploadTime(ttmsBean.getUploadTime());
				tbmsBean.setVolume(ttmsBean.getVolume());
				tbmsBean.setWeight(ttmsBean.getWeight());
				tbmsBean.setCustomerName(ttmsBean.getCustomerName());
				tbmsBean.setOperateTimeConvert(ttmsBean.getOperateTimeConvert());
				desList.add(tbmsBean);
			}
		}
		return desList;
	}

	private Date convert2Date(String dateStr) {
		try {
			return dataFormat.parse(dateStr);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}

	private static <T> List<List<T>> getSubList(int batchSize, List<T> list) {
		List<List<T>> subLists = new ArrayList<List<T>>();
		int page = list.size() / batchSize;
		int left = list.size() % batchSize;
		if (left > 0) {
			page++;
		}

		for (int i = 0; i < page; i++) {

			if (i == page - 1) {
				subLists.add(list.subList(i * batchSize, list.size()));
			} else {
				subLists.add(list.subList(i * batchSize, batchSize * (i + 1) - 1));
			}
		}
		return subLists;
	}

}
