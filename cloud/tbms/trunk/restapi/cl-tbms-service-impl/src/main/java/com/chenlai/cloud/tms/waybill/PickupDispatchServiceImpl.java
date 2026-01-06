/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 接货派车实现类
 * 
 * @author Lance.Lin
 */
@Service("pickupDispatchService")
public class PickupDispatchServiceImpl implements IPickupDispatchService {

	@Autowired
	private IPickupDispatchDao pickupDispatchDao;

	@Autowired
	private IPickupDispatchDetailService pickupDispatchDetailService;

	@Autowired
	private IPickupDispatchFeeService pickupDispatchFeeService;

	@Autowired
	private IWayBillService wayBillService;

	@Override
	public List<PickupDispatch> findPickupDispatch(PickupDispatch pickupDispatch) throws Exception {
		List<PickupDispatch> pickupDispatchs = pickupDispatchDao.findPickupDispatch(pickupDispatch);

		if (pickupDispatchs != null && pickupDispatchs.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(dispatchNo)作为key
			if (pickupDispatch.getDispatchNos() != null && pickupDispatch.getDispatchNos().size() > 0) {
				IdentityHashMap<String, PickupDispatch> pickupDispatchMap = new IdentityHashMap<String, PickupDispatch>();
				for (PickupDispatch pd : pickupDispatchs) {
					pickupDispatchMap.put(new String(pd.getDispatchNo()), pd);
				}

				// 清空库存List，重新排序后再依次放入
				pickupDispatchs.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : pickupDispatch.getDispatchNos()) {
					iterator = pickupDispatchMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							pickupDispatchs.add(pickupDispatchMap.get(key));
						}
					}
				}
			}
		}
		return pickupDispatchs;
	}

	@Override
	public DynamicExchangeEntity query(Integer tenantId, String dispatchNo, String branchCode) throws Exception {
		// 创建动态实体对象
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> extraInfo = new HashMap<String, Object>();

		// 查询派车信息
		PickupDispatch pickupDispatch = this.findPickupDispatchByKey(tenantId, dispatchNo);
		List<PickupDispatch> pickupDispatchs = new ArrayList<PickupDispatch>();
		pickupDispatchs.add(pickupDispatch);
		extraInfo.put("pickupDispatchs", pickupDispatchs);

		// 查询费用信息
		List<PickupDispatchFee> fees = pickupDispatchFeeService.findPickupDispatchFee(tenantId, dispatchNo);
		extraInfo.put("fees", fees);

		// 查询绑定关系
		List<PickupDispatchDetail> details = pickupDispatchDetailService.findPickupDispatchDetail(tenantId, dispatchNo);
		extraInfo.put("details", details);

		// 查询未绑定的运单列表
		List<WayBill> wayBills = wayBillService.findWayBill(tenantId, dispatchNo, branchCode);
		extraInfo.put("wayBills", wayBills);
		entity.setExtraInfo(extraInfo);

		return entity;
	}

	@Override
	public boolean insert(Integer tenantId, String branchCode, Integer userId, DynamicExchangeEntity entity) throws Exception {
		// 取出列表数据
		List<? extends IDynamicEntity> entities = entity.getMain();
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 取出第一条数据
		IDynamicEntity dynamicEntity = entities.get(0);

		// 构造派车的实体类
		PickupDispatch pickupDispatch = new PickupDispatch();
		// pickupDispatch.setDispatchId(0);
		pickupDispatch.setTenantId(tenantId);
		String dispatchNo = dynamicEntity.getValue("dispatchNo");
		pickupDispatch.setDispatchNo(dispatchNo);

		pickupDispatch.setBranchCode(branchCode);
		Integer vehicleSupplierId = dynamicEntity.getValue("vehicleSupplierId");
		pickupDispatch.setVehicleSupplierId(vehicleSupplierId);

		String vehicleSupplier = dynamicEntity.getValue("vehicleSupplier");
		pickupDispatch.setVehicleSupplier(vehicleSupplier);

		String vehicleNo = dynamicEntity.getValue("vehicleNo");
		pickupDispatch.setVehicleNo(vehicleNo);

		String driver = dynamicEntity.getValue("driver");
		pickupDispatch.setDriver(driver);

		String driverTel = dynamicEntity.getValue("driverTel");
		pickupDispatch.setDriverTel(driverTel);

		String departureTime = dynamicEntity.getValue("departureTime");
		pickupDispatch.setDepartureTime(DateUtil.parseISODate(departureTime));

		String returnTime = dynamicEntity.getValue("returnTime");
		pickupDispatch.setReturnTime(DateUtil.parseISODate(returnTime));

		String pickupAddress = dynamicEntity.getValue("pickupAddress");
		pickupDispatch.setPickupAddress(pickupAddress);

		Integer calFeeMode = Integer.parseInt(String.valueOf(dynamicEntity.getValue("calFeeMode")));
		pickupDispatch.setCalFeeMode(calFeeMode);
		pickupDispatch.setBindOrderState(0);

		String remark = dynamicEntity.getValue("remark");
		pickupDispatch.setRemark(remark);

		pickupDispatch.setCreator(userId);
		pickupDispatch.setCreateTime(new Date());
		pickupDispatchDao.insertPickupDispatch(pickupDispatch);

		// 取得派车的费用列表
		List<? extends IDynamicEntity> fees = dynamicEntity.getValue("dsPickupDispatchFee");
		if (fees != null && fees.size() > 0) {
			for (IDynamicEntity fee : fees) {
				// 构造费用实体类
				PickupDispatchFee pickupDispatchFee = new PickupDispatchFee();
				// pickupDispatchFee.setDispatchFeeId(0);
				pickupDispatchFee.setTenantId(tenantId);
				pickupDispatchFee.setDispatchNo(dispatchNo);
				pickupDispatchFee.setBranchCode(branchCode);

				Integer feeId = fee.getValue("feeId");
				pickupDispatchFee.setFeeId(feeId);

				// 保留2位小数
				String amount = String.valueOf(fee.getValue("amount"));
				if (!"null".equals(amount) && !"".equals(amount)) {
					BigDecimal bigDecimal = new BigDecimal(amount);
					pickupDispatchFee.setAmount(bigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				} else {
					pickupDispatchFee.setAmount(0d);
				}

				// 调用service层方法保存费用
				pickupDispatchFeeService.insertPickupDispatchFee(pickupDispatchFee);
			}
		}

		return true;
	}

	@Override
	public boolean update(Integer tenantId, String branchCode, Integer userId, DynamicExchangeEntity entity) throws Exception {
		// 取出列表数据
		List<? extends IDynamicEntity> entities = entity.getMain();
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 取出第一条数据
		IDynamicEntity dynamicEntity = entities.get(0);

		// 出车编号
		String dispatchNo = dynamicEntity.getValue("dispatchNo");
		// 0-未绑定； 1-已绑定
		Integer bindOrderState = 0;

		// 取得先前派车的绑定列表
		List<PickupDispatchDetail> details = pickupDispatchDetailService.findPickupDispatchDetail(tenantId, dispatchNo);

		// 取得界面勾选的运单编号
		String waybillno = (String) entity.getExtraInfo().get("waybillno");
		if (waybillno == null || "".equals(waybillno)) {
			// 没有勾选运单，需要把以前的绑定关系解除
			if (details != null && details.size() > 0) {
				// 删除以前的绑定关系
				pickupDispatchDetailService.deletePickupDispatchDetail(tenantId, dispatchNo);

				// 逐个更新运单的提货状态
				for (PickupDispatchDetail detail : details) {
					wayBillService.updateWayBillPickupState(tenantId, detail.getBindOrderNo(), 0);
				}
			}
		} else {
			// 已绑定运单
			bindOrderState = 1;

			// 先前存在绑定关系
			if (details != null && details.size() > 0) {
				// 删除以前的绑定关系
				pickupDispatchDetailService.deletePickupDispatchDetail(tenantId, dispatchNo);

				// 逐个更新运单的提货状态
				for (PickupDispatchDetail detail : details) {
					wayBillService.updateWayBillPickupState(tenantId, detail.getBindOrderNo(), 0);
				}
			}

			// 拆分当前勾选的运单编号
			String[] waybillnos = waybillno.split(",");

			// 保存新的绑定关系
			for (String string : waybillnos) {
				PickupDispatchDetail pickupDispatchDetail = new PickupDispatchDetail();
				// pickupDispatchDetail.setDispatchDetailId(0);
				pickupDispatchDetail.setTenantId(tenantId);
				pickupDispatchDetail.setDispatchNo(dispatchNo);
				pickupDispatchDetail.setBranchCode(branchCode);
				pickupDispatchDetail.setBindOrderType(1);
				pickupDispatchDetail.setBindOrderNo(string);

				// 保存绑定关系
				pickupDispatchDetailService.insertPickupDispatchDetail(pickupDispatchDetail);

				// 更新运单的提货状态
				wayBillService.updateWayBillPickupState(tenantId, string, 1);
			}
		}

		// 构造派车的实体类
		PickupDispatch pickupDispatch = new PickupDispatch();
		Integer dispatchId = dynamicEntity.getValue("dispatchId");
		pickupDispatch.setDispatchId(dispatchId);
		pickupDispatch.setTenantId(tenantId);
		pickupDispatch.setDispatchNo(dispatchNo);
		pickupDispatch.setBranchCode(branchCode);
		Integer vehicleSupplierId = dynamicEntity.getValue("vehicleSupplierId");
		pickupDispatch.setVehicleSupplierId(vehicleSupplierId);

		String vehicleSupplier = dynamicEntity.getValue("vehicleSupplier");
		pickupDispatch.setVehicleSupplier(vehicleSupplier);

		String vehicleNo = dynamicEntity.getValue("vehicleNo");
		pickupDispatch.setVehicleNo(vehicleNo);

		String driver = dynamicEntity.getValue("driver");
		pickupDispatch.setDriver(driver);

		String driverTel = dynamicEntity.getValue("driverTel");
		pickupDispatch.setDriverTel(driverTel);

		String departureTime = dynamicEntity.getValue("departureTime");
		pickupDispatch.setDepartureTime(DateUtil.parseISODate(departureTime));

		String returnTime = dynamicEntity.getValue("returnTime");
		pickupDispatch.setReturnTime(DateUtil.parseISODate(returnTime));

		String pickupAddress = dynamicEntity.getValue("pickupAddress");
		pickupDispatch.setPickupAddress(pickupAddress);

		Integer calFeeMode = Integer.parseInt(String.valueOf(dynamicEntity.getValue("calFeeMode")));
		pickupDispatch.setCalFeeMode(calFeeMode);
		pickupDispatch.setBindOrderState(bindOrderState);

		String remark = dynamicEntity.getValue("remark");
		pickupDispatch.setRemark(remark);

		// 调用DAO层方法保存数据
		pickupDispatchDao.updatePickupDispatch(pickupDispatch);

		// 取得派车的费用列表
		List<? extends IDynamicEntity> fees = dynamicEntity.getValue("dsPickupDispatchFee");
		if (fees != null && fees.size() > 0) {
			// 先删除原先的费用数据
			pickupDispatchFeeService.deletePickupDispatchFee(tenantId, dispatchNo);

			for (IDynamicEntity fee : fees) {
				// 构造费用实体类
				PickupDispatchFee pickupDispatchFee = new PickupDispatchFee();
				// pickupDispatchFee.setDispatchFeeId(0);
				pickupDispatchFee.setTenantId(tenantId);
				pickupDispatchFee.setDispatchNo(dispatchNo);
				pickupDispatchFee.setBranchCode(branchCode);

				Integer feeId = fee.getValue("feeId");
				pickupDispatchFee.setFeeId(feeId);

				// 保留2位小数
				String amount = String.valueOf(fee.getValue("amount"));
				if (!"null".equals(amount) && !"".equals(amount)) {
					BigDecimal bigDecimal = new BigDecimal(amount);
					pickupDispatchFee.setAmount(bigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				} else {
					pickupDispatchFee.setAmount(0d);
				}

				// 调用service层方法保存费用
				pickupDispatchFeeService.insertPickupDispatchFee(pickupDispatchFee);
			}
		}

		return true;
	}

	@Override
	public PickupDispatch findPickupDispatchByKey(Integer tenantId, String dispatchNo) throws Exception {
		return pickupDispatchDao.findPickupDispatchByKey(tenantId, dispatchNo);
	}
}
