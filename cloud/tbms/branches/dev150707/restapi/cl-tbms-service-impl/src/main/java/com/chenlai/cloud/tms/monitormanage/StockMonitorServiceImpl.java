/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.pdascan.ITtPdaBillScanService;
import com.chenlai.cloud.tms.tenantsetting.ITenantSettingService;
import com.chenlai.cloud.tms.tenantsetting.TenantSetting;

/**
 * 库存监控
 * 
 * @author Evlis.cai
 */
@Service("stockMonitorService")
public class StockMonitorServiceImpl implements IStockMonitorService {

	@Autowired
	private IStockMonitorDao stockMonitorDao;

	@Autowired
	private ITenantSettingService tenantSettingService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private ITtPdaBillScanService ttPdaBillScanService;

	@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
	@Override
	public List<IDynamicEntity> getPdaData(Integer tenantId, String branchCode, Integer asChildBill, String startTime, String endTime,
			String importType, String scanType) throws SQLException {
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		DynamicEntity data = new DynamicEntity();

		String scanChildBillType = null;// 根据租户判断要不要扫描子单
		// 短驳不需要扫描子单
		if ("1".equals(importType)) {
			scanChildBillType = "0";
		}
		// 事后配载需要根据租户设置判断要不要扫描子单
		if ("0".equals(importType)) {
			List<TenantSetting> tenantSets = tenantSettingService.find(tenantId);
			if (CollectionUtils.isNotEmpty(tenantSets)) {
				scanChildBillType = tenantSets.get(0).getScanChildBillType().toString();
			}
		}

		// 去扫描表里取扫描数据
		Map<String, Object> simpleMap = new HashMap();
		simpleMap.put("tenantId", tenantId);
		simpleMap.put("branchCode", branchCode);
		simpleMap.put("startTime", startTime);
		simpleMap.put("endTime", endTime);
		simpleMap.put("scanType", scanType);
		List<IDynamicEntity> transitBills = stockMonitorDao.findWayBillDetail(simpleMap);

		if (CollectionUtils.isEmpty(transitBills)) {
			return dataList;// 为空就返回
		}

		// 去除重复扫描的单号
		List<String> orderNos = new ArrayList<String>();
		Map<String, Object> temp = null;

		Iterator transitBillsIt = transitBills.iterator();
		while (transitBillsIt.hasNext()) {
			temp = (Map<String, Object>) transitBillsIt.next();
			temp.put("isPda", "isPda");// 是否为pda里的数据
			if (!orderNos.contains(temp.get("orderNo"))) {
				orderNos.add(temp.get("orderNo").toString());
			} else {
				transitBillsIt.remove();
			}
		}
		// 1, 不扫描子单
		if ("0".equalsIgnoreCase(scanChildBillType) || null == scanChildBillType) {
			List<IDynamicEntity> noTransitBills = new ArrayList<IDynamicEntity>();// 保存不扫描子单的数据
			noTransitBills.addAll(transitBills);
			Map<String, Object> noTransitMap = null;
			Iterator noTransitBillsIt = noTransitBills.iterator();
			// 去掉不存在的运单
			while (noTransitBillsIt.hasNext()) {
				noTransitMap = (Map<String, Object>) noTransitBillsIt.next();
				Object wayBillNoObject = noTransitMap.get("wayBillNo");
				if (wayBillNoObject == null) {
					noTransitBillsIt.remove();
				}

			}

			data.setValue("_type", 0);// 设置不扫描子单类型为0；
			data.setValue("_main", noTransitBills);
		}

		// 2， 扫描子单
		if ("1".equalsIgnoreCase(scanChildBillType)) {
			data.setValue("_type", 1);// 设置扫描子单类型为1；
			data = scanChildBillType(data, orderNos, asChildBill, tenantId);
			Map<String, Object> map = data.getRecord();
			Set set = map.keySet();
			Map<String, Object> detailChildMap = (HashMap) map.get("detailChild");
			Set detailChildSet = detailChildMap.keySet();

			// 根据扫描单号查询扫描时间和扫描人
			Map<String, Object> billDetailStaffCode = new HashMap<String, Object>();// 扫描人
			Map<String, Object> billDetailTime = new HashMap<String, Object>();// 扫描时间
			for (String key : detailChildMap.keySet()) {
				StowageMonitorDetail detailChildParam = new StowageMonitorDetail();
				detailChildParam.setOrderNo(detailChildMap.get(key).toString());
				detailChildParam.setTenantId(tenantId);
				List<IDynamicEntity> detailChildDs = stockMonitorDao.findPadTransitBill(detailChildParam);
				Map DsMap = detailChildDs.get(0);
				billDetailStaffCode.put(key, DsMap.get("staffCode"));
				billDetailTime.put(key, DsMap.get("operateTimeConvert"));
			}

			// 查找货物明细
			StowageMonitorDetail billDetailIds = new StowageMonitorDetail();
			List<String> templ = new ArrayList<String>(set);
			billDetailIds.setBillDetailIds(templ);
			billDetailIds.setTenantId(tenantId);
			billDetailIds.setBranchCode(branchCode);
			transitBills = stockMonitorDao.findWayBillDetailGoods(billDetailIds);

			// 给件数赋值
			Map<String, Object> remap = null;
			for (int i = 0; i < transitBills.size(); i++) {

				remap = transitBills.get(i);
				remap.put("isPda", "isPda");// 是否为pda里的数据
				// 件数
				String billDetailId = remap.get("billDetailId").toString();
				String wayBillNo = remap.get("wayBillNo").toString();
				for (String key : map.keySet()) {
					if (billDetailId.equals(key)) {
						remap.put("quantity", map.get(key));
					}
				}
				// 扫描人
				for (String key : billDetailStaffCode.keySet()) {
					if (billDetailId.equals(key)) {
						remap.put("staffCode", billDetailStaffCode.get(key));
					}
				}
				// 扫描时间
				for (String key : billDetailTime.keySet()) {
					if (billDetailId.equals(key)) {
						remap.put("operateTimeConvert", billDetailTime.get(key));
					}
				}

			}

			data.setValue("_main", transitBills);
		}

		dataList.add(data);
		return dataList;
	}

	/**
	 * 
	 * TODO.扫描子单
	 *
	 * @param data
	 * @param orderNos
	 * @param asChildBill
	 * @param tenantId
	 * @return
	 * @throws SQLException
	 */
	public DynamicEntity scanChildBillType(DynamicEntity data, List<String> orderNos, Integer asChildBill, Integer tenantId) throws SQLException {
		Set<Object> wayBillDetailIdSet = new HashSet<Object>();// 存放扫描到的运单编号
		Set<Object> wayBillNoSet = new HashSet<Object>();// 存放没有找到运单明细的无用子单号或主单号。
		Map<String, Object> billDetailIdChildBillNo = new HashMap<String, Object>();// 保存货物明细id和单号
		// 通过子单号找到运单明细编号
		for (int i = 0; i < orderNos.size(); i++) {
			Map<String, Object> paramsMap = new HashMap<String, Object>();// 放置查询参数的MAP
			String childBillNo = orderNos.get(i);
			paramsMap.put("childBillNo", childBillNo);
			paramsMap.put("tenantId", tenantId);
			List<IDynamicEntity> wayBillChildBills = dynamicEntityService.find(tenantId, "wb_waybillchildbills", paramsMap);
			if (CollectionUtils.isEmpty(wayBillChildBills)) {
				// 没找到运单明细的子单号保存起来，有可能是作为子单号的主单号
				wayBillNoSet.add(childBillNo);
				continue;
			}

			Object billDetailIdObj = wayBillChildBills.get(0).get("billDetailId");
			if (billDetailIdObj == null) {
				continue;
			}
			// 存入扫描到的运单明细ID
			wayBillDetailIdSet.add(billDetailIdObj);
			// 保存billDetailId和子单号
			billDetailIdChildBillNo.put(billDetailIdObj.toString(), childBillNo);

			// 统计件数，存入data
			String billDetailId = null;
			billDetailId = billDetailIdObj.toString();
			if (data.get(billDetailId) == null) {
				data.setValue(billDetailId, 1);
			} else {
				Integer num = Integer.parseInt(data.get(billDetailId).toString()) + 1;
				data.setValue(billDetailId, num);
			}
		}

		data.setValue("detailChild", billDetailIdChildBillNo);
		// 1. 主单不作为子单号
		if (asChildBill == 0) {
			wayBillDetailIdSet.clear();
			wayBillNoSet.clear();
		}

		// 2. 主单作为子单号
		if (asChildBill == 1) {
			data = wayBillNoAsChildBillNo(data, wayBillDetailIdSet, wayBillNoSet, tenantId);
		}
		return data;
	}

	/**
	 * 
	 * TODO.运单作为子单
	 *
	 * @param data
	 * @param wayBillDetailIdSet
	 * @param wayBillNoSet
	 * @param tenantId
	 * @return
	 * @throws SQLException
	 */
	public DynamicEntity wayBillNoAsChildBillNo(DynamicEntity data, Set<Object> wayBillDetailIdSet, Set<Object> wayBillNoSet, Integer tenantId)
			throws SQLException {
		// 通过已扫描到运单编号从库存里找到主单作为子单保存对应的物品
		Iterator<Object> it = wayBillNoSet.iterator();
		while (it.hasNext()) {
			// 通过运单编号查出运单明细
			Map<String, Object> paramsMap = new HashMap<String, Object>();// 放置查询参数的MAP
			String wayBillNo = it.next().toString();
			paramsMap.put("waybillNo", wayBillNo);
			paramsMap.put("tenantId", tenantId);
			List<IDynamicEntity> wayBillGoods = dynamicEntityService.find(tenantId, "wb_waybillgoods", paramsMap);
			if (CollectionUtils.isEmpty(wayBillGoods)) {
				continue;
			}

			// 遍历找出的运单明细，找出主单号作为子单号对应的那个运单明细ID
			for (int i = 0; i < wayBillGoods.size(); i++) {
				Object childBillObj = wayBillGoods.get(i).get("childBill");
				if (childBillObj == null) {
					break;
				}
				String billDetailId = wayBillGoods.get(i).get("billDetailId").toString();
				Object quantityObj = wayBillGoods.get(i).get("quantity");
				int quantity = Integer.parseInt(quantityObj.toString());
				String childBill = childBillObj.toString();
				int num1 = childBill.indexOf(",");
				int num2 = childBill.indexOf("-");

				// 2.1 多个子单号以逗号分隔保存
				if (num1 > 0) {
					String[] childBillNos = childBill.split(",");
					// 如果子单号比件数少一，则为主单号作为子单号对应的运单明细
					if (quantity == (childBillNos.length + 1)) {
						data = verifyScanData(wayBillDetailIdSet, data, billDetailId);// 验证主单号是否被扫描了,扫描过则把数据放入data,返回data
						break;// 找到了就结束循环
					}
				}

				// 2.2 多个子单号以-保存
				if (num2 > 0) {
					String[] childBillNos = childBill.split("-");
					int billNo1 = Integer.parseInt(childBillNos[0]);
					int billNo2 = Integer.parseInt(childBillNos[1]);
					Integer quantityNum = billNo2 - billNo1 + 1;

					// 如果子单号比件数少一，则为主单号作为子单号对应的运单明细
					if (quantity == (quantityNum + 1)) {
						data = verifyScanData(wayBillDetailIdSet, data, billDetailId); // 验证主单号是否被扫描了,扫描过则把数据放入data,返回data
						break;// 找到了就结束循环
					}
				}

				// 2.3 就一个子单号
				if (num1 < 0 && num2 < 0) {
					// 如果子单号比件数少一，则为主单号作为子单号对应的运单明细
					if (quantity == 2) {
						data = verifyScanData(wayBillDetailIdSet, data, billDetailId);// 验证主单号是否被扫描了,扫描过则把数据放入data,返回data
						break;// 找到了就结束循环
					}
				}
			}
		}
		return data;
	}

	public DynamicEntity verifyScanData(Set<Object> wayBillDetailIdSet, DynamicEntity data, String billDetailId) {
		// 验证子单号是否已被记录下来，是则物品+1，否则新增物品
		Boolean checked = false;
		Iterator<Object> iterator = wayBillDetailIdSet.iterator();
		while (iterator.hasNext()) {
			String wayBillDetailId = iterator.next().toString();
			// 扫描过--物品+1
			if (wayBillDetailId.equals(billDetailId)) {
				Integer quantityNum = Integer.parseInt(data.get(billDetailId).toString()) + 1;
				data.setValue(billDetailId, quantityNum);
				checked = true;// 改变扫描状态状态；
				break;// 结束循环
			}
		}
		// 如果没有被扫描过--新增
		if (!checked) {
			data.setValue(billDetailId, 1);
		} else {
			checked = false;
		}
		return data;
	}

	@Override
	public List<IDynamicEntity> getStockData(Integer tenantId, String branchCode) {
		// TODO Auto-generated method stub
		StowageMonitorDetail entity = new StowageMonitorDetail();
		entity.setTenantId(tenantId);
		entity.setBranchCode(branchCode);
		List<IDynamicEntity> stock = stockMonitorDao.findStockByTe(entity);
		return stock;
	}

	@Override
	public List<IDynamicEntity> getInStockData(Integer tenantId, String branchCode) {
		// TODO Auto-generated method stub
		// 去扫描表里取扫描数据
		@SuppressWarnings({ "rawtypes", "unchecked" })
		Map<String, Object> simpleMap = new HashMap();
		simpleMap.put("tenantId", tenantId);
		simpleMap.put("branchCode", branchCode);
		List<IDynamicEntity> stock = stockMonitorDao.findStockNotInPda(simpleMap);// 库存存在扫描库存不存在的数据
		return stock;
	}

}
