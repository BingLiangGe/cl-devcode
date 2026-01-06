/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.arrive.goodsarrive.IGoodsArriveService;
import com.chenlai.cloud.tms.arrive.vehiclearrive.IVehicleArriveService;
import com.chenlai.cloud.tms.arrive.vehiclearrive.VehicleArrivalDynamic;
import com.chenlai.cloud.tms.pdascan.ITtPdaBillScanService;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockDynamic;
import com.chenlai.cloud.tms.stowage.prestowage.PreStowage;
import com.chenlai.cloud.tms.tenantsetting.ITenantSettingService;
import com.chenlai.cloud.tms.tenantsetting.TenantSetting;

/**
 * 事后配载实现类
 *
 * @author infi.wang
 */
@Service("StowageService")
public class StowageServiceImpl implements IStowageService {

	private static final String String = null;

	private static Logger logger = LoggerFactory.getLogger(StowageServiceImpl.class);

	@Autowired
	private IStowageDao stowageDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IGoodsArriveService goodsArriveService;

	@Autowired
	private IVehicleArriveService vehicleArriveService;

	@Autowired
	private ITtPdaBillScanService ttPdaBillScanService;

	@Autowired
	private ITenantSettingService tenantSettingService;

	@Autowired
	private IBizLogService bizLogService;

	@SuppressWarnings("unchecked")
	@Override
	public void saveStowage(Integer tenantId, String branchCode, Integer userId, String stowageCode, String stowageFeeCode,
			String stowageViaRoutesCode, String stowageDetailCode, String stowageSubDetailCode, String stockCode, String veicleArrivalBoCode,
			String wayBillBoCode, String stowageLoadingMapBoCode, DynamicExchangeEntity entity) {

		try {

			// 1.检查参数是否为空，如果为空就返回错误信息
			List<? extends IDynamicEntity> dynamicData = entity.getMain();
			if (dynamicData == null) {
				throw new CLException("9999", MessageHelper.getMessage("t-stowage-errorall"));
			}

			// 2.接受参数转化成配载对象
			Stowage stowage = modifyStowage(new Stowage(dynamicData.get(0)), tenantId, branchCode, userId);

			// 配载单号 作业类型
			String stowageNo = stowage.getValue("stowageNo");
			Integer jobType = Integer.parseInt(stowage.getValue("jobType").toString());

			// 1. 保存配载主表信息
			List<Stowage> stowages = new ArrayList<Stowage>();
			stowages.add(stowage);
			dynamicEntityService.save(tenantId, stowageCode, stowages);

			// 2. 保存配载费用信息
			List<? extends IDynamicEntity> stowageFees = (List<? extends IDynamicEntity>) stowage.get("feeDetails");
			this.saveStowageFees(tenantId, stowageNo, stowageFeeCode, stowageFees, "i");

			// 3. 配载线路表信息
			if (jobType == 2) {// 如果为短驳则不需要新增配载线路信息
			} else {
				List<? extends IDynamicEntity> routes = (List<? extends IDynamicEntity>) stowage.get("routeDetails");
				this.saveRoutes(tenantId, stowageNo, stowageViaRoutesCode, routes, "i");
			}

			// 4. 配载明细表信息
			List<? extends IDynamicEntity> stowageDetails = (List<? extends IDynamicEntity>) stowage.get("stowageDetails");
			this.saveStowageDetails(tenantId, stowageNo, stowageDetailCode, stowageDetails, "i");

			// 5. 配载货物明细表信息
			List<? extends IDynamicEntity> stowageSubDetails = (List<? extends IDynamicEntity>) stowage.get("stowageSubDetails");
			this.saveStowageSubDetails(tenantId, stowageNo, stowageSubDetailCode, stowageSubDetails, "i");

			// 6. 更新库存货物数量
			this.updateStockBySubDetail(tenantId, stowageNo, branchCode, stockCode, stowageSubDetails);

			// 7. 更新车辆到达表
			this.addVehicleArrivalByStowage(tenantId, userId, veicleArrivalBoCode, stowage);

			// 8. 更新运单状态
			this.updateWayBillState(tenantId, wayBillBoCode, stowageDetails, stowage, branchCode);

			// 9. 装车图案数据
			String loadingMapAttach = (String) stowage.getValue("loadingMapAttach");
			String loadingMapName = (String) stowage.getValue("loadingMapName");
			this.saveStowageLoadingMap(tenantId, stowageNo, null, null, stowageLoadingMapBoCode, "d");
			if (!StringUtils.isEmpty(loadingMapAttach)) {
				this.saveStowageLoadingMap(tenantId, stowageNo, loadingMapAttach, loadingMapName, stowageLoadingMapBoCode, "i");
			}

		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t-stowage-save-failure"), e);
			throw new CLException("2099", MessageHelper.getMessage("t-stowage-save-failure"));
		}
	}

	/**
	 *
	 * 保存装车图案数据
	 *
	 * @param tenantId 租户id
	 * @param stowageNo 配载编号
	 * @param loadingMapAttach 装车图片地址 * @param loadingMapName 装车图片名称
	 * @param StowageLoadingMapBoCode 装车图案业务编码
	 * @param dataType 数据保存类型（i：新增，u：修改）
	 */
	private void saveStowageLoadingMap(Integer tenantId, String stowageNo, String loadingMapAttach, String loadingMapName,
			String stowageLoadingMapBoCode, String dataType) {
		List<StowageLoadingMapDynamic> mapList = new ArrayList<StowageLoadingMapDynamic>();
		StowageLoadingMapDynamic map = new StowageLoadingMapDynamic();
		map.setValue("tenantId", tenantId);
		map.setValue("stowageNo", stowageNo);
		if (loadingMapAttach != null) {
			map.setValue("loadingMapAttach", loadingMapAttach);
		}
		if (loadingMapName != null) {
			map.setValue("loadingMapName", loadingMapName);
		}
		map.setRs(dataType + 0);
		mapList.add(map);
		try {
			dynamicEntityService.save(tenantId, stowageLoadingMapBoCode, mapList);
		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t-stowage-map-save-error"), e);
			throw new CLException("2002", MessageHelper.getMessage("t-stowage-map-save-error"));
		}
	}

	/**
	 *
	 * 把stowage对象的某些值修改成数据库中对应格式的值
	 *
	 * @param stowage 配载对象
	 * @param tenantId 用户租户编号
	 * @param branchCode 用户所在网点
	 * @param userId 用户ID
	 * @return 修改后的配载对象
	 */
	private Stowage modifyStowage(Stowage stowage, Integer tenantId, String branchCode, Integer userId) {
		if (stowage == null) {
			throw new CLException("9999", "t-stowage-errorall");
		}
		// 1.把途径网点list转化成string
		List<String> viaBranchs = new ArrayList<String>();
		if (!StringUtils.isEmpty(stowage.getValue("viaBranch"))) {
			viaBranchs = stowage.getValue("viaBranch");
			String viaBranch = "";
			if (viaBranchs != null && viaBranchs.size() > 0) {
				for (String viastring : viaBranchs) {
					viaBranch += viastring + ",";
				}
				viaBranch = StringUtils.trimTrailingCharacter(viaBranch, ',');
			}
			stowage.setValue("viaBranch", viaBranch);
		}

		// 2.判断网点逻辑是否正确,发车网点和目的网点不能相同，途径网点不能包含发车网点和目的网点
		String depatureBranch = stowage.getValue("depatureBranch");// 发车网点
		String targetBranch = stowage.getValue("targetBranch");// 目的网点
		if ((depatureBranch != null && depatureBranch.equals(targetBranch))
				|| (viaBranchs != null && !viaBranchs.isEmpty() && (viaBranchs.contains(depatureBranch) || viaBranchs.contains(targetBranch)))) {
			throw new CLException("9999", MessageHelper.getMessage("t-stowage-branch-repetition"));
		}

		// 3.判断预到时间是否大于发车时间
		if (!StringUtils.isEmpty(stowage.getValue("ETD")) && !StringUtils.isEmpty(stowage.getValue("ETA"))) {
			Date etdDate = DateUtil.parseISODate((String) stowage.getValue("ETD"));
			Date etaDate = DateUtil.parseISODate((String) stowage.getValue("ETA"));
			if (etdDate != null && etaDate != null && etaDate.getTime() < etdDate.getTime()) {
				throw new CLException("9999", MessageHelper.getMessage("t-stowage-eta-lt-etd"));
			}
		}
		// 4.给配载对象某些字段给定默认值
		stowage.setValue("tenantId", tenantId);// 租户ID赋值
		stowage.setValue("stowageType", 2);// 2表示事后配载
		stowage.setValue("creator", userId);// 操作用户ID赋值
		stowage.setValue("branchCode", branchCode);// 操作网点赋值
		stowage.setValue("createTime", new Date());// 操作时间赋值

		// 3. 判断是否为预配载单。1，表示预配载，2，表示事后配载
		Integer stowageType = stowage.getValue("preStowageNo") != null ? 1 : 2;
		stowage.setValue("stowageType", stowageType);
		return stowage;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Map<String, Object> updateStowage(Integer tenantId, String userCode, Integer userId, String branchCode, String stowageCode,
			String stowageFeeCode, String stowageViaRoutesCode, String stowageLoadingMapBoCode, DynamicExchangeEntity entity) {
		List<? extends IDynamicEntity> dynamicData = entity.getMain();

		// 1.接受参数转化成配载对象
		Stowage stowage = new Stowage(dynamicData.get(0));
		// 2.把途径网点list转化成string
		List<String> viaBranchs = new ArrayList<String>();
		String viaBranch = "";
		Object object = stowage.getValue("viaBranch");
		if (object instanceof List) {
			viaBranchs = (List<String>) object;
			if (viaBranchs != null && viaBranchs.size() > 0) {
				for (String viastring : viaBranchs) {
					viaBranch += viastring + ",";
				}
				viaBranch = StringUtils.trimTrailingCharacter(viaBranch, ',');
			}
		} else {
			viaBranch = (String) object;
		}
		stowage.setValue("viaBranch", viaBranch);

		stowage.setValue("tenantId", tenantId);// 租户ID赋值
		stowage.setValue("stowageType", 2);// 2表示事后配载
		stowage.setValue("creator", userId);// 操作用户ID赋值
		stowage.setValue("branchCode", branchCode);// 操作网点赋值
		stowage.setValue("createTime", new Date());// 操作时间赋值
		List<IDynamicEntity> stowages = new ArrayList<IDynamicEntity>();
		stowages.add(stowage);

		String stowageNo = stowage.getValue("stowageNo");

		Map<String, Object> result = new HashMap<String, Object>();
		// 验证是否做过车辆到达
		if (vehicleArriveService.validateArriveByStowageNo(tenantId, stowageNo)) {
			result.put("errorMsg", MessageHelper.getMessage("t2009"));
			return result;
		}
		// 验证是否做过到货确认
		if (goodsArriveService.validateArriveByStowageNo(tenantId, stowageNo)) {
			result.put("errorMsg", MessageHelper.getMessage("t2011"));
			return result;
		}

		List<IDynamicEntity> dellist = new ArrayList<IDynamicEntity>();
		DynamicEntity model = new DynamicEntity();
		model.setValue("stowageNo", stowageNo);
		dellist.add(model);

		// 记录操作日志前方法---查找旧值
		List<Map<String, Object>> oldValues = bizLogService.bizLogBefore(stowage, tenantId, stowageCode);

		try {
			dynamicEntityService.update(tenantId, stowageCode, stowages);

			dynamicEntityService.delete(tenantId, stowageFeeCode, dellist);
			dynamicEntityService.delete(tenantId, stowageViaRoutesCode, dellist);

			// 3. 保存配载费用信息
			List<? extends IDynamicEntity> stowageFees = (List<? extends IDynamicEntity>) stowage.get("feeDetails");
			this.saveStowageFees(tenantId, stowageNo, stowageFeeCode, stowageFees, "i");

			// 6. 配载线路表信息
			// List<? extends IDynamicEntity> routes = (List<? extends
			// IDynamicEntity>) ;
			List<? extends IDynamicEntity> routes = JSONObject.parseArray(stowage.getValue("routeDetails").toString(), DynamicEntity.class);
			this.saveRoutesNeedPay(tenantId, stowageNo, stowageViaRoutesCode, routes, "i");

			// 7. 更新车辆到达表
			vehicleArriveService.deleteByStowageNo(tenantId, stowageNo);
			this.addVehicleArrivalByStowage(tenantId, userId, "st_vehiclearrival", stowage);

			// 9. 删除原有装车图案数据
			String loadingMapAttach = (String) stowage.getValue("loadingMapAttach");
			String loadingMapName = (String) stowage.getValue("loadingMapName");
			this.saveStowageLoadingMap(tenantId, stowageNo, null, null, stowageLoadingMapBoCode, "d");
			// 10.新增当前装车图案
			if (!StringUtils.isEmpty(loadingMapAttach)) {
				this.saveStowageLoadingMap(tenantId, stowageNo, loadingMapAttach, loadingMapName, stowageLoadingMapBoCode, "i");
			}
		} catch (SQLException e) {
			String message = MessageHelper.getMessage("t-stowage-update-error");
			logger.error(message, e);
			throw new CLException("2002", message);
		}

		// 记录操作日志 后方法 ---保存操作日志
		List<String> excludeFileNames = new ArrayList<String>();// 过滤不展示字段
		excludeFileNames.add("createTime");
		bizLogService.bizLogAfter(oldValues, stowage, tenantId, stowageCode, userId, userCode, BizLogAction.ALL, excludeFileNames);

		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Map<String, Object> updateStowageDetail(Integer tenantId, Integer userId, String branchCode, String stowageDetailCode,
			String stowageSubDetailCode, String stockCode, DynamicExchangeEntity entity) {
		List<? extends IDynamicEntity> dynamicData = entity.getMain();

		// 1.接受参数转化成配载对象
		Stowage stowage = new Stowage(dynamicData.get(0));
		String stowageNo = stowage.getValue("stowageNo");

		// 2.删除条件
		List<IDynamicEntity> dellist = new ArrayList<IDynamicEntity>();
		DynamicEntity model = new DynamicEntity();
		model.setValue("stowageNo", stowageNo);
		dellist.add(model);

		try {
			// TODO.不需要回复库存，只需要更新一次库存 3. 恢复库存
			// updateStockOnDeleteSubDetail(tenantId, branchCode, stowageNo,
			// stowageSubDetailCode, stockCode);

			// 货物明细
			List<IDynamicEntity> stowageSubDetails = (List<IDynamicEntity>) stowage.get("stowageSubDetails");
			// 配载明细
			List<? extends IDynamicEntity> stowageDetails = (List<? extends IDynamicEntity>) stowage.get("stowageDetails");

			// 3. 更新库存货物数量
			this.updateStockBySubDetailForStowagedit(tenantId, stowageNo, branchCode, stockCode, stowageSubDetails, stowageSubDetailCode);

			// 4. 删除配载明细数据
			dynamicEntityService.delete(tenantId, stowageDetailCode, dellist);
			dynamicEntityService.delete(tenantId, stowageSubDetailCode, dellist);

			// 5. 配载明细表信息
			this.saveStowageDetails(tenantId, stowageNo, stowageDetailCode, stowageDetails, "i");

			// 6. 配载货物明细表信息
			this.saveStowageSubDetails(tenantId, stowageNo, stowageSubDetailCode, stowageSubDetails, "i");

			// 8. 判断预配载单里货物是否全部被删除，如是，则恢复预配载单；如否，无操作；
			String preStowageNo = "";
			Boolean key = false;
			if (stowage.get("preStowageNo") != null) {
				preStowageNo = stowage.get("preStowageNo").toString();
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				paramsMap.put("preStowageNo", preStowageNo);
				List<? extends IDynamicEntity> preStowageSubDetail = dynamicEntityService.find(tenantId, "sw_prestowagesubdetail", paramsMap);
				for (int i = 0; i < preStowageSubDetail.size(); i++) {
					String billDetailId1 = preStowageSubDetail.get(i).get("billDetailId").toString();
					if (!CollectionUtils.isEmpty(stowageSubDetails)) {
						for (int j = 0; j < stowageSubDetails.size(); j++) {
							String billDetailId2 = stowageSubDetails.get(j).get("billdetailid").toString();
							if (billDetailId1.equals(billDetailId2)) {
								key = true;
								break;
							}
						}
					}
				}
				// 预配载单里的货物全部被删除了，那么恢复预配载单；
				if (!key) {
					stowage.setPreStowageNo(null);
					List<IDynamicEntity> stowages = new ArrayList<IDynamicEntity>();
					stowages.add(stowage);
					dynamicEntityService.update(tenantId, "sw_stowage", stowages);
				}
			}
		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t-stowage-update-error"), e);
			throw new CLException("2002", MessageHelper.getMessage("t-stowage-update-error"));
		}
		return null;
	}

	@Override
	public List<StowageDetail> findStowageDetails(Integer tenantId, String branchCode, String innerCode, List<String> senderBranch,
			List<String> receiverBranchs, List<String> receiverDestinations) {
		return stowageDao.findStowageDetails(tenantId, branchCode, innerCode, senderBranch, receiverBranchs, receiverDestinations);
	}

	/**
	 * TODO.这个方法修改了，以后用不到了
	 */
	@Override
	public List<StowageDetail> findStowageDetailsAllowPre(Integer tenantId, String branchCode, String innerCode, List<String> senderBranch,
			List<String> receiverBranchs, List<String> receiverDestinations, List<String> wayBillNos) {
		// 1. 获取运单货物明细数据
		List<StowageDetail> stowageList = stowageDao.findStowageDetails(tenantId, branchCode, innerCode, senderBranch, receiverBranchs,
				receiverDestinations);

		// 返回的运单货物明细列表
		List<StowageDetail> resultList = new ArrayList<StowageDetail>();

		// 2. 把指定运单编号的数据删除（得到出wayBillNos以外的其他运单货物明细数据）
		if (wayBillNos != null && wayBillNos.size() > 0) {
			for (StowageDetail stowageDetail : stowageList) {
				String billDetailIdstr = stowageDetail.getBillDetailId() == null ? "" : stowageDetail.getBillDetailId().toString();
				String comKeyString = stowageDetail.getWaybillNo() + "-" + billDetailIdstr;
				if (!wayBillNos.contains(comKeyString)) {
					resultList.add(stowageDetail);
				}
			}
		} else {
			resultList = stowageList;
		}
		return resultList;
	}

	@Override
	public List<StowageDetail> findStockByBranchForStowageDit(Integer tenantId, String branchCode, String stowageNo, List<String> senderBranch,
			List<String> receiverBranchs, List<String> stockIds) {
		// 1. 获取运单货物明细数据
		List<StowageDetail> stowageList = stowageDao.findStockByBranchForStowageDit(tenantId, branchCode, stowageNo, senderBranch, receiverBranchs);

		// 返回的运单货物明细列表
		List<StowageDetail> resultList = new ArrayList<StowageDetail>();

		// 2. 把指定运单编号的数据删除（得到出wayBillNos以外的其他运单货物明细数据）
		if (stockIds != null && stockIds.size() > 0) {
			for (StowageDetail stowageDetail : stowageList) {
				if (!stockIds.contains(stowageDetail.getKeyStr())) {
					resultList.add(stowageDetail);
				}
			}
		} else {
			resultList = stowageList;
		}
		return resultList;
	}

	@Override
	public List<StowageDetail> findWayBillsByPreStowage(Integer tenantId, String branchCode, String innerCode, String preStowageNo,
			List<String> senderBranch, List<String> receiverBranchs, List<String> stockIds) {
		// 1. 获取运单货物明细数据
		List<StowageDetail> stowageList = stowageDao.findWayBillsByPreStowage(tenantId, branchCode, innerCode, preStowageNo, senderBranch,
				receiverBranchs);

		// 返回的运单货物明细列表
		List<StowageDetail> resultList = new ArrayList<StowageDetail>();

		// 2. 把指定运单编号的数据删除（得到出wayBillNos以外的其他运单货物明细数据）
		if (stockIds != null && stockIds.size() > 0) {
			for (StowageDetail stowageDetail : stowageList) {
				if (!stockIds.contains(stowageDetail.getKeyStr())) {
					resultList.add(stowageDetail);
				}
			}
		} else {
			resultList = stowageList;
		}
		return resultList;
	}

	@Override
	public List<StowageDetail> findPreStowageDetails(Integer tenantId, String branchCode, String innerCode, List<String> senderBranch,
			List<String> receiverBranchs) {
		return stowageDao.findPreStowageDetails(tenantId, branchCode, innerCode, senderBranch, receiverBranchs);
	}

	@Override
	public List<PreStowage> findPreStowages(Integer tenantId, String branchCode) {
		// 预配载集合
		List<PreStowage> preStowages = new ArrayList<PreStowage>();
		// 预配载编号Map
		Map<String, String> contrastpreMap = new HashMap<String, String>();
		// 预配载集合结果集
		List<PreStowage> resultPreStowages = new ArrayList<PreStowage>();

		// 1. 查询到预配载数据
		preStowages = stowageDao.findPreStowages(tenantId, branchCode);
		PreStowage preStowage = null;
		for (PreStowage item : preStowages) {
			preStowage = new PreStowage();
			preStowage.setTenantId(item.getTenantId());
			preStowage.setStatus(item.getStatus());
			preStowage.setPreStowageNo(item.getPreStowageNo());
			preStowage.setTotalQuantity(item.getTotalQuantity());
			preStowage.setTotalVolume(item.getTotalVolume());
			preStowage.setTotalWeight(item.getTotalWeight());
			preStowage.setBillCount(1);
			preStowage.setViaOrDestinationBranch(item.getBranchCode());
			Set<String> branchCodes = new HashSet<String>();
			branchCodes.add(item.getBranchCode());
			preStowage.setBranchCodes(branchCodes);
			preStowage.setCurrStock(item.getCurrStock());
			preStowage.setStockFlag(item.getStockFlag());

			// 2. 如果contrastpreMap中没有这个预配载单，就新增在返回结果中
			if (!contrastpreMap.containsKey(preStowage.getPreStowageNo())) {
				contrastpreMap.put(preStowage.getPreStowageNo(), preStowage.getPreStowageNo());
				resultPreStowages.add(preStowage);
			} else {
				// 3. 如果已经存在预配载单，就把运单个数+1
				for (PreStowage rtitem : resultPreStowages) {
					if (rtitem.getPreStowageNo() != null && rtitem.getPreStowageNo().equals(item.getPreStowageNo())) {
						rtitem.setBillCount(rtitem.getBillCount() + 1);

						// 为预配载单计算当前库存总数-------start
						Integer temp1 = rtitem.getCurrStock(); // 之前list中的总数
						if (temp1 == null) {
							temp1 = 0;
						}

						Integer temp2 = item.getCurrStock(); // 本次需要添加的个数
						if (temp2 == null) {
							temp2 = 0;
						}
						rtitem.setCurrStock(temp1 + temp2);
						// 为预配载单计算当前库存总数--------end

						// 4. 拿到同一个预配载单下面所有运单对应的网点集合，网点集合保存在BranchCode字段，网点不能重复
						if (!rtitem.getBranchCodes().contains(item.getBranchCode())) {
							Set<String> bcodes = rtitem.getBranchCodes();
							bcodes.add(item.getBranchCode());
							rtitem.setViaOrDestinationBranch(StringUtils.collectionToCommaDelimitedString(bcodes));
						}
					}
				}
			}
		}
		return resultPreStowages;
	}

	@Override
	public StaticExchangeEntity<StowageDetail> findPreStowageSubDetails(String preStowageNo, String branchCode, Integer tenantId) {
		// 返回结果
		StaticExchangeEntity<StowageDetail> result = new StaticExchangeEntity<StowageDetail>();

		// 暂存各个结果数据
		Map<String, List<StowageDetail>> entities = new HashMap<String, List<StowageDetail>>();

		List<StowageDetail> rows = stowageDao.findPreStowageSubDetails(preStowageNo, branchCode, tenantId);
		entities.put("preSubDetails", rows);
		result.setExtraEntities(entities);
		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<StowageStatic> findStowages(Integer tenantId, String branchCode, String innerCode, StaticExchangeEntity<StowageStatic> entity) {
		// 给查询参数赋值
		StowageStatic stowage = new StowageStatic();
		stowage.setTenantId(tenantId);
		stowage.setBranchCode(branchCode);

		Map<String, Object> map = entity.getSimpleCriteria();
		List<String> stowageNoList = new ArrayList<String>();
		if (map != null) {
			stowage.setContactor((String) map.get("contactor"));
			stowage.setViaBranch((String) map.get("viaBranch"));
			stowage.setTargetBranch((String) map.get("targetBranch"));
			stowage.setJobType((Integer) map.get("jobType"));
			Object telObj = map.get("tel");
			if (telObj != null) {
				stowage.setTel(telObj.toString());
			}
			if (map.get("vehicleSupplierId") != null) {
				stowage.setVehicleSupplierId(NumberUtils.toInt(map.get("vehicleSupplierId").toString()));
			}
			stowage.setVehicleSupplier((String) map.get("vehicleSupplier"));

			stowage.setDriver((String) map.get("driver"));
			// 1. 如果发车网点条件选择了，就按选择的条件查询，否则就查询本网点及其子网点的数据
			if (!StringUtils.isEmpty(map.get("depatureBranch"))) {
				stowage.setDepatureBranch((String) map.get("depatureBranch"));
			} else {
				stowage.setInnerCode(innerCode);
			}
			// stowage.setStowageNo((String) map.get("stowageNo"));
			stowage.setVehicleNo((String) map.get("vehicleNo"));
			if (map.get("etd") != null) {
				List<String> etds = (List<String>) map.get("etd");
				if (etds.size() > 0) {
					String etdStart = etds.get(0);
					stowage.setEtdStart(DateUtil.parseISODate(etdStart));
					if (etds.size() > 1) {
						String endEnd = etds.get(1);
						stowage.setEtdEnd(DateUtil.parseISODate(endEnd));
					}
				}
			}
			String stowageNo = (String) map.get("stowageNo");
			if (org.apache.commons.lang.StringUtils.isNotEmpty(stowageNo)) {
				String[] stowageNos = stowageNo.split("\n");
				for (String temp : stowageNos) {
					if (org.apache.commons.lang.StringUtils.isNotEmpty(temp)) {
						stowageNoList.add(temp);
					}
				}
			}
			if (map.get("arrivalState") != null) {
				stowage.setArrivalState((String) map.get("arrivalState"));
			}
			stowage.setStowageNos(stowageNoList);
			if (CollectionUtils.isNotEmpty(stowageNoList)) {
				stowage.setInnerCode(innerCode);
			}
		}
		return stowageDao.findStowages(stowage);
	}

	@SuppressWarnings("static-access")
	@Override
	public Stowage findStowageAndDetailBySNo(Integer tenantId, String stowageNo, String stowageBoCode, String feeBoCode, String routeBoCode,
			String stowageSubDetailBoCode) {
		try {
			// 1. 查询参数
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("stowageNo", stowageNo);
			List<IDynamicEntity> stowages = dynamicEntityService.find(tenantId, stowageBoCode, paramsMap);

			// 2. 给配载对象赋值
			Stowage stowage = new Stowage(stowages.get(0));
			// 3. 查询费用
			List<IDynamicEntity> feeDetails = dynamicEntityService.find(tenantId, feeBoCode, paramsMap);
			// 4. 查询线路
			List<IDynamicEntity> routeDetails = dynamicEntityService.find(tenantId, routeBoCode, paramsMap);
			// 5. 查询货物明细
			List<IDynamicEntity> stowageSubDetails = dynamicEntityService.find(tenantId, stowageSubDetailBoCode, paramsMap);
			// 6. 查询配载图案
			List<IDynamicEntity> lodingMaps = dynamicEntityService.find(tenantId, "sw_stowageloadingmap", paramsMap);

			if (stowage != null) {
				stowage.setFeeDetails(feeDetails);
				stowage.setRouteDetails(routeDetails);
				stowage.setStowageSubDetails(stowageSubDetails);
				if (lodingMaps != null && lodingMaps.size() > 0) {
					stowage.setLoadingMapAttach(String.valueOf(lodingMaps.get(0).get("loadingMapAttach")));
				}
				if (lodingMaps != null && lodingMaps.size() > 0) {
					stowage.setLoadingMapName(String.valueOf(lodingMaps.get(0).get("loadingMapName")));
				}
			}
			return stowage;
		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t-stowage-find-error"), e);
			throw new CLException("2002", MessageHelper.getMessage("t-stowage-find-error"));
		}
	}

	@Override
	public List<StowageDetail> findStowageSubDetailsByNo(String stowageNo, List<Branch> branchAndSubBranch, Integer tenantId) {
		return stowageDao.findStowageSubDetailsByNo(stowageNo, branchAndSubBranch, tenantId);
	}

	/**
	 *
	 * 修改运单状态，配载以后做修改
	 *
	 * @param tenantId 租户编号
	 * @param wayBillBoCode 运单表业务代码
	 * @param stowageDetails 配载明细数据
	 * @param stowage 配载数据
	 * @param branchCode 操作网点
	 * @throws SQLException sql操作异常
	 */
	private void updateWayBillState(Integer tenantId, String wayBillBoCode, List<? extends IDynamicEntity> stowageDetails, Stowage stowage,
			String branchCode) {
		try {
			List<IDynamicEntity> wayBills = new ArrayList<IDynamicEntity>();
			if (stowageDetails != null && stowageDetails.size() > 0) {
				// 作业类型，1：干线，2：短驳
				Integer stowageType = Integer.parseInt(stowage.getValue("jobType").toString());
				Integer i = 0;
				for (IDynamicEntity entity : stowageDetails) {
					String wayBillNo = entity.getValue("waybillno");

					// 2.如果运单没有做过到达，库存中只存在于一个网点，就更新运单状态
					Map<String, Object> paramsMap = new HashMap<String, Object>();
					paramsMap.put("tenantId", tenantId);
					paramsMap.put("waybillNo", wayBillNo);
					List<IDynamicEntity> wayBillsQuery = dynamicEntityService.find(tenantId, wayBillBoCode, paramsMap);

					String receiverBranch = wayBillsQuery.get(0).getValue("receiverBranch");
					// 3.查询运单目的网点的库存
					Map<String, Object> paramsMapByStock = new HashMap<String, Object>();
					paramsMapByStock.put("tenantId", tenantId);
					paramsMapByStock.put("waybillNo", wayBillNo);
					paramsMapByStock.put("branchCode", receiverBranch);
					List<IDynamicEntity> stockByReceiverBranch = dynamicEntityService.find(tenantId, "st_stock", paramsMapByStock);

					if (stockByReceiverBranch == null || stockByReceiverBranch.size() == 0) {
						DynamicEntity dynamicEntity = new DynamicEntity();
						dynamicEntity.setValue("tenantId", tenantId);
						dynamicEntity.setValue("waybillNo", wayBillNo);
						dynamicEntity.setValue("branchCode", branchCode);
						dynamicEntity.setValue("state", stowageType == 1 ? 20 : 30);// 20-运输中（干线），30-短驳中
						dynamicEntity.setRs("u" + i.toString());
						wayBills.add(dynamicEntity);
						i++;
					}
				}
				if (wayBills != null && wayBills.size() > 0) {
					dynamicEntityService.update(tenantId, wayBillBoCode, wayBills);
				}
			}
		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t-waybill-update-error"), e);
			throw new CLException("1002", MessageHelper.getMessage("t-waybill-update-error"));
		}
	}

	/**
	 *
	 * 保存配载数据之后新增车辆到达数据
	 *
	 * @param tenantId 租户编号
	 * @param userId 用户编号
	 * @param veicleArrivalBoCode 车辆到达表bocode
	 * @param stowage 配载数据
	 */
	@SuppressWarnings("unchecked")
	private void addVehicleArrivalByStowage(Integer tenantId, Integer userId, String veicleArrivalBoCode, Stowage stowage) {

		// 1. 获取途径网点和目的网点列表
		Object viaBranchObj = stowage.getValue("viaBranch");
		String targetBranch = stowage.getValue("targetBranch");
		List<String> branchs = new ArrayList<String>();
		if (!StringUtils.isEmpty(viaBranchObj) && viaBranchObj instanceof List) {
			List<String> viaBranchList = (List<String>) viaBranchObj;
			for (String viaBranch : viaBranchList) {
				branchs.add(viaBranch);
			}
		} else if (!StringUtils.isEmpty(viaBranchObj) && !(viaBranchObj instanceof List)) {
			String[] viaStrings = ((String) viaBranchObj).split(",");
			List<String> viaBranchList = Arrays.asList(viaStrings);
			for (String viaString : viaBranchList) {
				branchs.add(viaString);
			}
		}
		if (!StringUtils.isEmpty(targetBranch)) {
			branchs.add(targetBranch);
		}

		String stowageNo = stowage.getStowageNo();
		List<VehicleArrivalDynamic> vehicleArrivals = new ArrayList<VehicleArrivalDynamic>();

		// 判断是否设置需要先做到车确认才能做到货确认 0：不需要 1：需要
		Integer isVehicleArrivalNeed = 0;
		List<TenantSetting> tenantSets = tenantSettingService.find(tenantId);
		if (CollectionUtils.isNotEmpty(tenantSets)) {
			isVehicleArrivalNeed = tenantSets.get(0).getGoodsArrivalType();
		}

		// 2. 创建车辆到达数据列表
		if (branchs != null && branchs.size() > 0) {
			Integer i = 0;
			VehicleArrivalDynamic vehicleArrival = null;
			for (String branch : branchs) {
				vehicleArrival = new VehicleArrivalDynamic();
				vehicleArrival.setTenantId(tenantId);
				vehicleArrival.setBranchCode(branch);
				vehicleArrival.setStowageNo(stowageNo);

				// 判断是否需要先做到车确认才能做到货确认 0：未确认，1：已确认 2：忽略确认状态 modify by jerry.chen
				// 2015/07/01
				vehicleArrival.setArrivalState(0);
				vehicleArrival.setIgnoreArrivalState(Integer.valueOf(isVehicleArrivalNeed) == 0 ? 1 : 0);
				vehicleArrival.setCreator(userId);
				vehicleArrival.setCreateTime(new Date());
				vehicleArrival.setRs("i" + i);
				vehicleArrivals.add(vehicleArrival);
				i++;
			}
			try {
				dynamicEntityService.save(tenantId, veicleArrivalBoCode, vehicleArrivals);
			} catch (SQLException e) {
				throw new CLException("1002");
			}
		}
	}

	/**
	 *
	 * 保存配载运单费用明细数据
	 *
	 * @param tenantId 租户ID
	 * @param stowageNo 配载单号
	 * @param boCode 数据表名称
	 * @param stowageDetails 配载运单明细数据
	 * @param type 数据类型：i表示新增，u表示修改，d表示删除
	 * @throws SQLException 数据库操作异常
	 */
	private void saveStowageFees(Integer tenantId, String stowageNo, String boCode, List<? extends IDynamicEntity> stowageFees, String type)
			throws SQLException {
		// 1. 如果费用为空就跳出
		if (stowageFees == null || stowageFees.size() == 0) {
			return;
		}
		List<StowageFee> stowageFeeList = new ArrayList<StowageFee>();
		Integer i = 0;
		// 2. 构建费用更新列表
		for (IDynamicEntity entity : stowageFees) {
			StowageFee fee = new StowageFee();
			fee.setValue("tenantId", tenantId);
			fee.setValue("stowageNo", stowageNo);
			fee.setValue("feeId", entity.get("feeId"));
			fee.setValue("amount", entity.get("amount") == null ? 0 : entity.get("amount"));
			fee.setRs(type + i.toString());
			stowageFeeList.add(fee);
			i++;
		}
		dynamicEntityService.save(tenantId, boCode, stowageFeeList);
	}

	/**
	 *
	 * 配载线路数据保存
	 *
	 * @param tenantId 租户ID
	 * @param stowageNo 配载单号
	 * @param boCode 数据表名称
	 * @param routes 配载线路数据
	 * @param type 数据类型：i表示新增，u表示修改，d表示删除
	 * @throws SQLException 数据库操作异常
	 */
	private void saveRoutes(Integer tenantId, String stowageNo, String boCode, List<? extends IDynamicEntity> routes, String type)
			throws SQLException {
		List<StowagEviaRoutesDynamic> routeList = new ArrayList<StowagEviaRoutesDynamic>();
		Integer i = 0;
		for (IDynamicEntity entity : routes) {
			StowagEviaRoutesDynamic route = new StowagEviaRoutesDynamic();
			route.setValue("tenantId", tenantId);
			route.setValue("stowageNo", stowageNo);
			route.setValue("branchCode", entity.get("routeBranch"));
			route.setValue("needPay", StringUtils.isEmpty(entity.get("amount")) ? 0 : entity.get("amount"));
			route.setRs(type + i.toString());
			routeList.add(route);
			i++;
		}
		dynamicEntityService.save(tenantId, boCode, routeList);
	}

	/**
	 *
	 * 配载线路数据保存
	 *
	 * @param tenantId 租户ID
	 * @param stowageNo 配载单号
	 * @param boCode 数据表名称
	 * @param routes 配载线路数据
	 * @param type 数据类型：i表示新增，u表示修改，d表示删除
	 * @throws SQLException 数据库操作异常
	 */
	private void saveRoutesNeedPay(Integer tenantId, String stowageNo, String boCode, List<? extends IDynamicEntity> routes, String type)
			throws SQLException {
		List<StowagEviaRoutesDynamic> routeList = new ArrayList<StowagEviaRoutesDynamic>();
		Integer i = 0;
		for (IDynamicEntity entity : routes) {
			StowagEviaRoutesDynamic route = new StowagEviaRoutesDynamic();
			route.setValue("tenantId", tenantId);
			route.setValue("stowageNo", stowageNo);
			route.setValue("branchCode", entity.get("branchCode"));
			route.setValue("needPay", entity.get("needPay") == null ? 0 : entity.get("needPay"));
			route.setRs(type + i.toString());
			routeList.add(route);
			i++;
		}
		dynamicEntityService.save(tenantId, boCode, routeList);
	}

	/**
	 *
	 * 保存配载运单明细数据
	 *
	 * @param tenantId 租户ID
	 * @param stowageNo 配载单号
	 * @param boCode 数据表名称
	 * @param stowageDetails 配载运单明细数据
	 * @param type 数据类型：i表示新增，u表示修改，d表示删除
	 * @throws SQLException 数据库操作异常
	 */
	private void saveStowageDetails(Integer tenantId, String stowageNo, String boCode, List<? extends IDynamicEntity> stowageDetails, String type)
			throws SQLException {
		if (stowageDetails == null || stowageDetails.size() == 0) {
			return;
		}
		List<StowageDetailDynamic> stowageDetailList = new ArrayList<StowageDetailDynamic>();
		Integer i = 0;
		for (IDynamicEntity entity : stowageDetails) {
			StowageDetailDynamic sdetail = new StowageDetailDynamic();
			sdetail.setValue("tenantId", tenantId);
			sdetail.setValue("stowageNo", stowageNo);
			sdetail.setValue("waybillNo", entity.get("waybillno"));
			sdetail.setValue("subQuantity", entity.get("subquantity"));
			sdetail.setValue("subVolume", entity.get("subvolume"));
			sdetail.setValue("subWeight", entity.get("subweight"));
			sdetail.setRs(type + i.toString());
			stowageDetailList.add(sdetail);
			i++;
		}
		dynamicEntityService.save(tenantId, boCode, stowageDetailList);
	}

	/**
	 *
	 * 保存配载货物明细数据
	 *
	 * @param tenantId 租户ID
	 * @param stowageNo 配载单号
	 * @param boCode 数据表名称
	 * @param stowageSubDetails 配载运单明细数据
	 * @param type 数据类型：i表示新增，u表示修改，d表示删除
	 * @throws SQLException 数据库操作异常
	 */
	private void saveStowageSubDetails(Integer tenantId, String stowageNo, String boCode, List<? extends IDynamicEntity> stowageSubDetails,
			String type) throws SQLException {
		if (stowageSubDetails == null || stowageSubDetails.size() == 0) {
			return;
		}
		List<StowageSubDetailDynamic> stowageSubDetailList = new ArrayList<StowageSubDetailDynamic>();
		Integer i = 0;
		for (IDynamicEntity entity : stowageSubDetails) {
			StowageSubDetailDynamic sdetail = new StowageSubDetailDynamic();
			sdetail.setValue("tenantId", tenantId);
			sdetail.setValue("stowageNo", stowageNo);
			sdetail.setValue("waybillNo", entity.get("waybillno"));
			sdetail.setValue("billDetailId", entity.get("billdetailid"));
			sdetail.setValue("quantity", entity.get("quantity"));
			sdetail.setValue("volume", entity.get("volume"));
			sdetail.setValue("weight", entity.get("weight"));
			sdetail.setRs(type + i.toString());
			stowageSubDetailList.add(sdetail);
			i++;
		}
		dynamicEntityService.save(tenantId, boCode, stowageSubDetailList);
	}

	/**
	 *
	 * 运输作业单修改页面。根据配载货物明细数据更新库存
	 *
	 * @param tenantId 租户编号
	 * @param stowageNo 配载编号
	 * @param branchCode 用户所属网点编号
	 * @param boCode 库存表名bocode
	 * @param stowageSubDetails 配载明细数据
	 * @param stowageSubDetailBoCode 配载货物明细表业务编码
	 * @throws SQLException 数据库操作异常
	 */
	private void updateStockBySubDetailForStowagedit(Integer tenantId, String stowageNo, String branchCode, String boCode,
			List<IDynamicEntity> stowageSubDetails, String stowageSubDetailCode) throws SQLException {

		// 首先深度复制货物明细
		List<IDynamicEntity> updateStowageSubDetails = new ArrayList<IDynamicEntity>();

		if (CollectionUtils.isNotEmpty(stowageSubDetails)) {
			for (IDynamicEntity entity : stowageSubDetails) {
				updateStowageSubDetails.add(entity);
			}
		}

		// 一、获得被删除的配载单
		// 1.查询条件
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("stowageNo", stowageNo);
		// 2. 查询配载明细数据
		List<? extends IDynamicEntity> subDetailsForStowageNo = dynamicEntityService.find(tenantId, stowageSubDetailCode, paramsMap);
		// 被删除的货物明细
		List<IDynamicEntity> subDetailsForDeleted = new ArrayList<IDynamicEntity>();
		// 是否被删除
		boolean isDeteled = true;
		for (IDynamicEntity entityForStowageNo : subDetailsForStowageNo) {
			isDeteled = true;
			for (IDynamicEntity entity : updateStowageSubDetails) {
				if (CollectionUtils.isNotEmpty(updateStowageSubDetails) && StringUtils.isEmpty(entityForStowageNo.get("billdetailid"))
						&& entityForStowageNo.get("billDetailId").equals(entity.get("billdetailid"))) {
					isDeteled = false;
					continue;
				}
			}
			if (isDeteled) {
				subDetailsForDeleted.add(entityForStowageNo);
			}
		}
		for (IDynamicEntity entity : subDetailsForDeleted) {
			DynamicEntity item = new DynamicEntity();
			item.setValue("tenantid", tenantId);
			item.setValue("stowageno", stowageNo);
			item.setValue("waybillno", entity.get("waybillNo"));
			item.setValue("billdetailid", entity.get("billDetailId"));
			item.setValue("quantity", 0);
			item.setValue("volume", 0);

			item.setValue("weight", 0);
			item.setValue("stockBranchCode", branchCode);
			item.setValue("permissionQuantity", 0);
			item.setValue("subsidiaryQuantity", entity.get("quantity"));
			item.setValue("isStowed", 1);
			updateStowageSubDetails.add(item);
		}

		// 二、更新库存(现在的配载单数据)
		Stock queryStock = new Stock();
		Stock stock = new Stock();
		List<IDynamicEntity> stockEntities = new ArrayList<IDynamicEntity>();
		Integer rsNumber = 0;
		for (IDynamicEntity entity : updateStowageSubDetails) {
			DynamicEntity stockEntity = new StockDynamic();
			// 1. 查询到这个货物对应的库存数据
			queryStock.setTenantId(tenantId);
			// queryStock.setBranchCode((String)entity.get("stockBranchCode"));
			queryStock.setBranchCode(branchCode);// 预配载确认、事后配载、以及运输作业单修改，最终配载的是本网点的库存，如果本网点的库存不够就不进行配载
			queryStock.setWayBillNo((String) entity.get("waybillno"));
			queryStock.setBillDetailId((Integer) entity.get("billdetailid"));
			stock = stockService.findStockByWayBillNo(queryStock);
			// 2. 库存中不存在这个货物，抛出异常，回滚事务
			if (stock == null) {
				throw new CLException("2001", MessageHelper.getMessage("t-stock-nonentity-by-billdetailid"));
			}
			// 配载数
			Integer quantity = (Integer) entity.get("quantity");
			// 原来的配载数，如果是新增的运单，原来的配载数就为0
			Integer subsidiaryQuantity = (Integer) entity.get("subsidiaryQuantity");

			// 3. 可用数
			Integer permissionQuantity = 0;
			// 这个货物是否在这个配载单中做过配载，
			Integer isStowed = (Integer) entity.get("isStowed");
			// 如果做过配载，库存可用数 = 已配载数 + 库存数，否则：库存可用数 = 库存数
			if (isStowed == 1) {
				permissionQuantity = stock.getCurrStock() + subsidiaryQuantity;
			} else {
				permissionQuantity = stock.getCurrStock();
			}

			// 4. 拆件数大于可用数就抛出异常
			if (quantity > permissionQuantity) {
				throw new CLException("5063", MessageHelper.getMessage("t-understock"));
			}
			// 5. 计算库存更新数、配载更新数
			Integer updateStowageCount = 0;
			Integer updateCurrStock = 0;
			Integer stockChangeNum = (subsidiaryQuantity - quantity);// 库存改变数（这个配载单原来配载数
																		// -
																		// 这个配载单现在配载数）
			updateStowageCount = stock.getStowageCount() - stockChangeNum;// 更新配载数
																			// =
																			// 当前配载数
																			// -
																			// 库存改变数
			updateCurrStock = stock.getCurrStock() + stockChangeNum;// 更新库存数 =
																	// 当前库存 +
																	// 库存改变数

			stockEntity.setValue("tenantId", tenantId);
			stockEntity.setValue("stockId", stock.getStockId());
			stockEntity.setValue("stowageCount", updateStowageCount);
			stockEntity.setValue("currStock", updateCurrStock);
			stockEntity.setValue("version", stock.getVersion());

			// 添加库存异动需要的字段
			stockEntity.setValue("stockChangeNum", stockChangeNum);
			stockEntity.setValue("stockChangeStowageNo", stowageNo);
			stockEntity.setValue("stockChangeBranchCode", stock.getBranchCode());
			stockEntity.setValue("stockChangeBillDetailId", stock.getBillDetailId());
			stockEntity.setValue("stockChangeWayBillNo", stock.getWayBillNo());
			// 添加库存异动需要的字段

			stockEntity.setRs("u" + rsNumber.toString());
			stockEntities.add(stockEntity);
			rsNumber++;

		}
		stockService.updateStockVersionByIdAndVersionRollBack(tenantId, boCode, stockEntities);
	}

	/**
	 *
	 * 根据配载货物明细数据更新库存
	 *
	 * @param tenantId 租户编号
	 * @param stowageNo 配载编号
	 * @param branchCode 用户所属网点编号
	 * @param boCode 库存表名bocode
	 * @param stowageSubDetails 配载明细数据
	 * @throws SQLException 数据库操作异常
	 */
	private void updateStockBySubDetail(Integer tenantId, String stowageNo, String branchCode, String boCode,
			List<? extends IDynamicEntity> stowageSubDetails) throws SQLException {
		Stock queryStock = new Stock();
		Stock stock = new Stock();
		List<IDynamicEntity> stockEntities = new ArrayList<IDynamicEntity>();
		Integer rsNumber = 0;
		for (IDynamicEntity entity : stowageSubDetails) {
			DynamicEntity stockEntity = new StockDynamic();
			// 1. 查询到这个货物对应的库存数据
			queryStock.setTenantId(tenantId);
			// queryStock.setBranchCode((String) entity.get("stockBranchCode"));
			queryStock.setBranchCode(branchCode);// 预配载确认、事后配载、以及运输作业单修改，最终配载的是本网点的库存，如果本网点的库存不够就不进行配载
			queryStock.setWayBillNo((String) entity.get("waybillno"));
			queryStock.setBillDetailId((Integer) entity.get("billdetailid"));
			stock = stockService.findStockByWayBillNo(queryStock);
			// 2. 库存中不存在这个货物，抛出异常，回滚事务
			if (stock == null) {
				throw new CLException("2001", MessageHelper.getMessage("t-stock-nonentity-by-billdetailid"));
			} else {
				Integer quantity = (Integer) entity.get("quantity");
				// 3. 如果拆件数大于库存数，就抛出异常不能更新
				if (stock.getCurrStock() < quantity) {
					throw new CLException("5063", MessageHelper.getMessage("t-understock"));
				}
				stockEntity.setValue("tenantId", tenantId);
				stockEntity.setValue("stockId", stock.getStockId());
				stockEntity.setValue("stowageCount", stock.getStowageCount() + quantity);
				stockEntity.setValue("currStock", stock.getCurrStock() - quantity);
				stockEntity.setValue("version", stock.getVersion());

				// 添加库存异动需要的字段
				stockEntity.setValue("stockChangeNum", quantity);
				stockEntity.setValue("stockChangeStowageNo", stowageNo);
				stockEntity.setValue("stockChangeBranchCode", stock.getBranchCode());
				stockEntity.setValue("stockChangeBillDetailId", stock.getBillDetailId());
				stockEntity.setValue("stockChangeWayBillNo", stock.getWayBillNo());
				// 添加库存异动需要的字段

				stockEntity.setRs("u" + rsNumber.toString());
				stockEntities.add(stockEntity);
				rsNumber++;
			}
		}
		stockService.updateStockVersionByIdAndVersionRollBack(tenantId, boCode, stockEntities);
	}

	/**
	 * 不需要回复库存 更新库存数据,在删除配载明细以后执行
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 用户所在区域编号
	 * @param stowageNo 配载单号
	 * @param stowageSubDetailBoCode 配载单明细表bocode
	 * @param stockBoCode 库存表bocode
	 */
	@SuppressWarnings("unused")
	private void updateStockOnDeleteSubDetail(Integer tenantId, String branchCode, String stowageNo, String stowageSubDetailBoCode, String stockBoCode)
			throws SQLException {
		// 1.查询条件
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("stowageNo", stowageNo);
		// 2. 查询配载明细数据
		List<? extends IDynamicEntity> stowageSubDetails = dynamicEntityService.find(tenantId, stowageSubDetailBoCode, paramsMap);

		List<StockDynamic> stockList = new ArrayList<StockDynamic>();
		Integer upnumber = 0;
		Stock queryStock = new Stock();
		Stock stock = new Stock();
		// 3. 根据配载明细数据修改库存（删除明细，增加库存）
		for (IDynamicEntity entity : stowageSubDetails) {

			// 1. 查询到这个货物对应的库存数据
			queryStock.setTenantId(tenantId);
			queryStock.setBranchCode(branchCode);
			queryStock.setWayBillNo((String) entity.get("waybillNo"));
			queryStock.setBillDetailId((Integer) entity.get("billDetailId"));
			stock = stockService.findStockByWayBillNo(queryStock);

			if (stock == null) {
				throw new CLException("t2010", MessageHelper.getMessage("t2010"));
			} else {
				// 2. 创建要更新的库存数据集合
				StockDynamic stockDynamic = new StockDynamic();
				stockDynamic.setValue("stockId", stock.getStockId());
				stockDynamic.setValue("stowageCount", stock.getStowageCount() - (Integer) entity.get("quantity"));
				stockDynamic.setValue("currStock", stock.getCurrStock() + (Integer) entity.get("quantity"));
				stockDynamic.setRs("u" + upnumber.toString());
				upnumber++;
				stockList.add(stockDynamic);
			}
		}
		// 3. 更新库存
		Boolean resultInfo = dynamicEntityService.save(tenantId, stockBoCode, stockList);
		if (logger.isInfoEnabled() && resultInfo) {
			logger.info(MessageHelper.getMessage("t-stock-save-success"));
		}
	}

	@Override
	public void deleteStowageAll(String stowageNo, UserSession user) {
		try {
			// 动态删除： 1.配载表2.配载明细，3.配载货物明细，4.回复库存（增加库存数、减少配载数）5.删除配载费用，6.删除配载路线
			Integer tenantId = user.getTenantId();
			// String branchCode = user.getBranchCode();
			List<IDynamicEntity> dellist = new ArrayList<IDynamicEntity>();
			DynamicEntity model = new DynamicEntity();
			model.setValue("stowageNo", stowageNo);
			dellist.add(model);

			// 记录操作日志前方法---查找旧值
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("stowageNo", stowageNo);
			map.put("tenantId", tenantId);
			List<Map<String, Object>> oldValues = bizLogService.bizLogBefore(map, tenantId, "sw_stowage");

			Boolean resultInfo = dynamicEntityService.delete(tenantId, "sw_stowage", dellist);
			if (logger.isInfoEnabled() && resultInfo) {
				logger.info("删除配载单号为： 【" + stowageNo + "】 成功！");
			}

			// 记录操作日志 后方法 ---保存操作日志
			bizLogService.bizLogAfter(oldValues, map, tenantId, "sw_stowage", user.getUserId(), user.getUserCode(), BizLogAction.DELETE);

		} catch (SQLException e) {
			logger.error(MessageHelper.getMessage("t-stowage-delete-error"), e);
			throw new CLException("2999", MessageHelper.getMessage("t-stowage-delete-error"));
		}
	}

	@Override
	public void deleteStowageInfo(String preStowageNo, UserSession sessionUser) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("preStowageNo", preStowageNo);
		params.put("tenantId", sessionUser.getTenantId());
		stowageDao.deletePrestowage(params);
		stowageDao.deletePrestowagedetail(params);
		stowageDao.deletePrestowagesubdetail(params);

	}

	@Override
	public List<IDynamicEntity> getPdaData(Integer tenantId, String branchCode, Integer asChildBill, String truckNo, String importType,
			String scanType) throws SQLException {
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		DynamicEntity data = new DynamicEntity();

		String scanChildBillType = null;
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
}