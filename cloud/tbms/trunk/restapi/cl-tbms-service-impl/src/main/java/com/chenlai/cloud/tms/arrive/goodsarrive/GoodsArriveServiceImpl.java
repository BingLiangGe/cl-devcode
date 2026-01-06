/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.tms.pdascan.ITtPdaBillScanService;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.tms.stock.IStockChangeService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockChange;
import com.chenlai.cloud.tms.tenantsetting.ITenantSettingService;
import com.chenlai.cloud.tms.tenantsetting.TenantSetting;
import com.chenlai.cloud.tms.waybill.ITroublePackageService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.TroublePackage;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 货物到达service实现
 *
 * @author Henry.liu
 */
@Service("goodsArriveService")
public class GoodsArriveServiceImpl implements IGoodsArriveService {

	@Autowired
	private IGoodsArriveDao goodsArriveDao;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private ITroublePackageService troublePackageService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockChangeService stockChangeService;

	@Autowired
	private ITtPdaBillScanService ttPdaBillScanService;

	@Autowired
	private ITenantSettingService tenantSettingService;

	@Autowired
	private IBizLogService bizLogService;

	/**
	 * 货物到货确认状态 0 未确认 1 已确认
	 */
	public static final Integer CONFIRM_STATUS_NO = 0;

	/**
	 * 货物到货确认状态 0 未确认 1 已确认
	 */
	public static final Integer CONFIRM_STATUS_YES = 1;

	/**
	 * 数据库中int字段默认值
	 */
	public static final Integer INT_DEFAULT_VALUE = 0;

	@Override
	public void insertGoodsArrive(GoodsArriveDetail goodsArriveDetail) {
		goodsArriveDao.insertGoodsArrive(goodsArriveDetail);
	}

	@Override
	public List<GoodsArriveDetail> findGoodsArriveDetail(GoodsArriveDetail goodsArriveDetail) {

		// 判断是否设置需要先做到车确认才能做到货确认 0：不需要 1：需要 ----- 二期功能
		List<TenantSetting> tenantSets = tenantSettingService.find(goodsArriveDetail.getTenantId());
		if (CollectionUtils.isNotEmpty(tenantSets)) {
			goodsArriveDetail.setIsVehicleArrivalNeed(tenantSets.get(0).getGoodsArrivalType());
		}

		List<GoodsArriveDetail> goodsArriveDetails = goodsArriveDao.findGoodsArriveDetail(goodsArriveDetail);

		if (goodsArriveDetails != null && goodsArriveDetails.size() > 0) {
			for (GoodsArriveDetail detail : goodsArriveDetails) {
				Integer confirmState = detail.getConfirmState();
				if (confirmState == null || confirmState == 0) {
					detail.setConfirmState(CONFIRM_STATUS_NO);// 未确认
					detail.setArrivalCount(detail.getTotalQuantity());// 已到件数 = 配载件数
				}
			}
		}

		// 查询追加的到货明细信息,已追加的货物一定是已经到达确认了的，所以当状态为全部或者已到的时候才查询
		if (goodsArriveDetail.getConfirmState() == null || goodsArriveDetail.getConfirmState() == 1) {
			List<GoodsArriveDetail> additionalGoods = goodsArriveDao.findAdditionalGoodsDetail(goodsArriveDetail);
			for (GoodsArriveDetail detail : additionalGoods) {
				detail.setConfirmState(1);
			}
			goodsArriveDetails.addAll(additionalGoods);
		}

		// 根据输入的配载单号顺序排序
		if (goodsArriveDetails != null && goodsArriveDetails.size() > 0) {
			if (goodsArriveDetail.getStowageNos() != null && goodsArriveDetail.getStowageNos().size() > 0) {
				IdentityHashMap<String, GoodsArriveDetail> arriveDetailMap = new IdentityHashMap<String, GoodsArriveDetail>();
				for (GoodsArriveDetail detail : goodsArriveDetails) {
					arriveDetailMap.put(new String(detail.getStowageNo()), detail);
				}

				// 清空List，重新排序后再依次放入
				goodsArriveDetails.clear();

				Iterator<String> iterator = null;
				for (String stowageNo : goodsArriveDetail.getStowageNos()) {
					iterator = arriveDetailMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (stowageNo.equals(key)) {
							goodsArriveDetails.add(arriveDetailMap.get(key));
						}
					}
				}
			}
		}
		return goodsArriveDetails;
	}

	@Override
	public void confirmGoodsArrive(List<GoodsArriveDetail> goodsArriveDetails, UserSession sessionUser) {

		Date currentTime = new Date();
		List<GoodsArriveDetail> gads = null;
		Stock stock = null;
		List<String> wayBillNos = new ArrayList<String>();

		try {
			int tenantId = sessionUser.getTenantId();
			for (GoodsArriveDetail goodsDetail : goodsArriveDetails) {
				String wayBillNo = goodsDetail.getWayBillNo();

				// 前台验证，如果该运单已被签收，不再做到货确认动作，即不做入库
				Integer wayBillState = goodsDetail.getState();
				if (wayBillState == IWayBillService.WAYBILL_STATE_ON_SIGNED || wayBillState == IWayBillService.WAYBILL_STATE_ON_DELIVERY) {
					continue;
				}

				// 后台验证,如果该运单已被签收，不再做到货确认动作，即不做入库
				List<WayBill> wayBills = wayBillService.findWayBillNo(tenantId, wayBillNo);
				if (wayBills != null && wayBills.size() > 0) {
					if (wayBills.get(0).getState() == IWayBillService.WAYBILL_STATE_ON_SIGNED
							|| wayBills.get(0).getState() == IWayBillService.WAYBILL_STATE_ON_DELIVERY) {
						continue;
					}
				}

				goodsDetail.setOperator(sessionUser.getUserName());
				goodsDetail.setOperateTime(currentTime);
				goodsDetail.setCreator(sessionUser.getUserId());
				goodsDetail.setCreateTime(currentTime);
				goodsDetail.setBranchCode(sessionUser.getBranchCode());
				goodsDetail.setTenantId(tenantId);
				goodsDetail.setConfirmState(CONFIRM_STATUS_YES);// 已确认
				goodsDetail.setConfirmTime(currentTime);

				// 到货确认后，该货物库存增加相应件数，运单状态变为已入库
				stock = new Stock();
				stock.setWayBillNo(wayBillNo);
				stock.setTenantId(tenantId);
				stock.setCurrStock(goodsDetail.getArrivalCount());// 库存增加相应已到件数
				stock.setBranchCode(sessionUser.getBranchCode());
				stock.setBillDetailId(goodsDetail.getBillDetailId());

				// 判断是否做过到货确认，如没有，则已到件数与配载件数对比，如有差异，产生问题件，
				// 如有，则和最近一次已到件数作对比，如有差异，产生问题件，并修改已到件数
				gads = this.find(goodsDetail);

				if (gads == null || gads.size() == 0) {
					int arrivalCount = goodsDetail.getArrivalCount();
					int stowageCount = goodsDetail.getTotalQuantity();
					// 登记到货确认记录
					this.goodsArriveDao.insertGoodsArrive(goodsDetail);
					// 登记问题件
					if (arrivalCount != stowageCount) {
						insertTroublePackage(goodsDetail, arrivalCount, stowageCount, currentTime);
					}

					Stock existStock = stockService.findStockByWayBillNo(stock);
					if (existStock == null) {
						// 新增库存记录
						stockService.insertStock(stock);
					} else {
						// 修改增加库存记录
						stockService.updateCurrStock(stock);
					}
					// 登记库存异动信息
					this.addStockChange(stock, IStockChangeService.ARRIVE_ADD);
				} else {
					int arrivalCount = goodsDetail.getArrivalCount();
					int oldArrivalCount = gads.get(0).getArrivalCount();

					// 记录操作日志前方法---查找旧值
					goodsDetail.setGoodsarrivalId(goodsDetail.getGoodsArrivalId());
					List<Map<String, Object>> oldValues = bizLogService.bizLogBefore(goodsDetail, tenantId, "st_goodsarrival");

					// 修改到货确认已到件数
					goodsArriveDao.updateArrivalCount(goodsDetail);
					// 登记问题件
					if (arrivalCount != oldArrivalCount) {
						insertTroublePackage(goodsDetail, arrivalCount, oldArrivalCount, currentTime);
					}
					Stock existStock = stockService.findStockByWayBillNo(stock);
					if (existStock != null) {
						int updateCount = arrivalCount - oldArrivalCount;
						if (updateCount < 0 && existStock.getCurrStock() < Math.abs(updateCount)) {
							throw new CLException("t3019");// 库存不能为负数！
						}
						stock.setCurrStock(updateCount);
						stockService.updateCurrStock(stock);
						// 登记库存异动信息，如果到货件数大于原有件数则表示库存增加，反之则为减少库存
						if (updateCount > 0) {
							this.addStockChange(existStock, IStockChangeService.ARRIVE_ADD);
						} else {
							this.addStockChange(existStock, IStockChangeService.ARRIVE_MIN);
						}
					} else {
						stockService.insertStock(stock);
						this.addStockChange(stock, IStockChangeService.ARRIVE_ADD);
					}

					// 记录操作日志 后方法 ---保存操作日志
					bizLogService.bizLogAfter(oldValues, goodsDetail, tenantId, "st_goodsarrival", sessionUser.getUserId(),
							sessionUser.getUserCode(), BizLogAction.UPDATE);
				}

				if (!wayBillNos.contains(wayBillNo)) {
					wayBillNos.add(wayBillNo);
				}
			}

			// 更新运单状态为已入库
			if (wayBillNos.size() > 0) {
				for (String waybillNo : wayBillNos) {
					wayBillService.updateWayBillState(tenantId, sessionUser.getBranchCode(), waybillNo, IWayBillService.WAYBILL_STATE_ON_STOCKIN);
				}
			}
		} catch (CLException e) {
			throw new CLException(e.getCode());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	/**
	 * 登记库存异动信息
	 *
	 * @param stock - 库存实体
	 * @param changeType - 步骤增减类型
	 */
	private void addStockChange(Stock stock, Integer changeType) {

		StockChange stockChange = new StockChange();
		stockChange.setBillDetailId(stock.getBillDetailId());
		stockChange.setTenantId(stock.getTenantId());
		stockChange.setChangeType(changeType);
		stockChange.setBranchCode(stock.getBranchCode());
		stockChange.setOrderNo(stock.getWayBillNo());
		stockChange.setUpdateTime(new Date());
		stockChange.setQuantity(stock.getCurrStock());
		stockChange.setWaybillNo(stock.getWayBillNo());
		stockChangeService.save(stockChange);
	}

	/**
	 * 登记问题件
	 *
	 * @param goodsDetail - 货物详细实体
	 * @param arrivalCount - 货物到达的实际数量
	 * @param oldArrivalCount - 到达数量旧值
	 * @param currentTime - 当前系统时间
	 */
	private void insertTroublePackage(GoodsArriveDetail goodsDetail, int arrivalCount, int oldArrivalCount, Date currentTime) {
		TroublePackage troublePackage = new TroublePackage();
		troublePackage.setTenantId(goodsDetail.getTenantId());
		troublePackage.setWayBillNo(goodsDetail.getWayBillNo());
		troublePackage.setReceiveBranchCode(goodsDetail.getDepatureBranch());
		Integer troubleTypeId = this.getTroubleTypeId(goodsDetail.getTenantId(), arrivalCount < oldArrivalCount ? "02" : "01");
		troublePackage.setTroubleTypeId(troubleTypeId);// 少件或多件
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		troublePackage.setRemark("[" + goodsDetail.getGoodsName() + "]" + sdf.format(currentTime) + "到货" + arrivalCount + "件，配载件数为"
				+ goodsDetail.getTotalQuantity() + "件");
		troublePackage.setBooker(goodsDetail.getCreator());
		troublePackage.setBookBranchCode(goodsDetail.getBranchCode());
		troublePackage.setBookTime(currentTime);
		troublePackage.setState(0);
		try {
			troublePackageService.insert(troublePackage);
		} catch (Exception e) {
			throw new CLException("t3014");// 登记问题件出错！
		}
	}

	/**
	 *
	 * 获取问题件类型ID
	 *
	 * @param tenantId 租户ID
	 * @param troubleTypeCode 问题件类型编码
	 * @return java.lang.Integer
	 */
	private Integer getTroubleTypeId(int tenantId, String troubleTypeCode) {
		Integer troubleTypeId = null;
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		paramsMap.put("troubleTypeCode", troubleTypeCode);
		paramsMap.put("sysDefined", 1);// 系统字段
		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, "pub_troubletype", paramsMap);
			if (entities != null && entities.size() > 0) {
				troubleTypeId = (Integer) entities.get(0).get("troubleTypeId");
			}
		} catch (SQLException e) {
			throw new CLException("t3013");// 查询问题件类型出错！
		}
		return troubleTypeId;
	}

	@Override
	public List<GoodsArriveDetail> find(GoodsArriveDetail goodsArriveDetail) {
		return goodsArriveDao.find(goodsArriveDetail);
	}

	@Override
	public List<GoodsArriveDetail> findAdditionalGoods(Integer tenantId, String branchCode) {
		return goodsArriveDao.findAdditionalGoods(tenantId, branchCode);
	}

	@Override
	public List<IDynamicEntity> getPdaData(Integer tenantId, String branchCode, Integer asChildBill, String truckNo, String scanType)
			throws SQLException {
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		DynamicEntity data = new DynamicEntity();

		String scanChildBillType = null;
		List<TenantSetting> tenantSets = tenantSettingService.find(tenantId);
		if (CollectionUtils.isNotEmpty(tenantSets)) {
			scanChildBillType = String.valueOf(tenantSets.get(0).getScanChildBillType());
		}

		// 去扫描表里取扫描数据
		List<TtPdaBillScan> transitBills = ttPdaBillScanService.findBillScanByCondition(tenantId, branchCode, truckNo, scanType);
		if (CollectionUtils.isEmpty(transitBills)) {
			return null;// 为空就返回
		}

		// 去除重复扫描的单号
		List<String> orderNos = new ArrayList<String>();
		for (int i = 0; i < transitBills.size(); i++) {
			if (!orderNos.contains(transitBills.get(i).getOrderNo())) {
				orderNos.add(transitBills.get(i).getOrderNo());
			}
		}

		// 1, 不扫描子单
		if ("0".equalsIgnoreCase(scanChildBillType) || null == scanChildBillType) {
			data.setValue("^type^", 0);// 设置不扫描子单类型为0；
			for (int i = 0; i < orderNos.size(); i++) {
				String orderNo = orderNos.get(i);
				data.setValue(orderNo, 0);
			}
		}

		// 2， 扫描子单
		if ("1".equalsIgnoreCase(scanChildBillType)) {
			data.setValue("^type^", 1);// 设置扫描子单类型为1；
			data = scanChildBillType(data, orderNos, asChildBill, tenantId);
		}

		dataList.add(data);
		return dataList;
	}

	public DynamicEntity scanChildBillType(DynamicEntity data, List<String> orderNos, Integer asChildBill, Integer tenantId) throws SQLException {
		Set<Object> wayBillDetailIdSet = new HashSet<Object>();// 存放扫描到的运单编号
		Set<Object> wayBillNoSet = new HashSet<Object>();// 存放没有找到运单明细的无用子单号或主单号。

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
				String billDetailId = wayBillGoods.get(i).get("billDetailId").toString();
				Object quantityObj = wayBillGoods.get(i).get("quantity");
				int quantity = Integer.parseInt(quantityObj.toString());
				if (wayBillGoods.get(i).get("childeBill") == null) {// 没有子单号
					continue;
				}
				String childBill = wayBillGoods.get(i).get("childBill").toString();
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
	public boolean validateArriveByStowageNo(Integer tenantId, String stowageNo) {
		int count = goodsArriveDao.validateArriveByStowageNo(tenantId, stowageNo);
		if (count > 0) { // 说明做过到货确认
			return true;
		}
		return false;
	}
}
