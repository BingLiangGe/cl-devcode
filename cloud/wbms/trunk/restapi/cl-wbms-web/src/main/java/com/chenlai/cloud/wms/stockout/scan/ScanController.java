/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.scan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.stockin.ngscan.entity.NgScan;
import com.chenlai.cloud.wms.stockin.ngscan.service.INgScanService;
import com.chenlai.cloud.wms.stockin.prestockin.entity.PreStockInScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockin.prestockin.service.IPreStockInService;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScan;
import com.chenlai.cloud.wms.stockin.stockin.service.IStockInScanService;
import com.chenlai.cloud.wms.stockout.order.entity.PackScan;
import com.chenlai.cloud.wms.stockout.order.service.IPackScanService;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpScan;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickUpScanService;

/**
 * 扫描查询Controller
 *
 * @author lance.lin
 */
@SuppressWarnings("unchecked")
@RestController
@RequestMapping("/scan")
public class ScanController {

	@Autowired
	private IPreStockInService preStockInService;

	@Autowired
	private INgScanService ngScanService;

	@Autowired
	private IStockInScanService stockInScanService;

	@Autowired
	private IPickUpScanService pickUpScanService;

	@Autowired
	private IPackScanService packScanService;

	/**
	 * 扫描查询
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Scan> query(@RequestBody StaticExchangeEntity<Scan> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 用于填充出库订单的查询参数
		Scan queryscan = new Scan();
		queryscan.setTenantId(tenantId);
		queryscan.setBranchCode(branchCode);

		// 验证数据
		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			// 出库订单编号
			String goodsNos = (String) map.get("goodsNo");
			String goodsno = null;
			if (goodsNos != null) {
				String arrays[] = goodsNos.split("\n");
				List<String> conditiongoodsNos = new ArrayList<String>();
				for (String goodsNo : arrays) {
					goodsno = goodsNo.trim();
					// 判断List集合中是否存再重复
					if (conditiongoodsNos.contains(goodsno)) {
						continue;
					}
					conditiongoodsNos.add(goodsno);
				}
				queryscan.setGoodsNos(conditiongoodsNos);
			} else {
				Object operateTime = map.get("operateTime");
				if (operateTime != null) {
					List<String> operateTimes = (List<String>) operateTime;
					String startTime = operateTimes.get(0);
					queryscan.setStartTime(DateUtil.parseISODate(startTime));
					if (operateTimes.size() > 1) {
						String endTime = operateTimes.get(1);
						queryscan.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
				Object customerId = map.get("customerId");
				if (customerId != null) {
					queryscan.setCustomerId((Integer) customerId);
				}
				queryscan.setOrderCode((String) map.get("orderCode"));
			}
		}

		StaticExchangeEntity<Scan> datas = new StaticExchangeEntity<Scan>();

		datas.setExtraInfo(new HashMap<String, Object>());
		datas.getExtraInfo().put("preStockInScan", preStockInService.findPreStockInScan(queryscan));
		datas.getExtraInfo().put("ngScan", ngScanService.findNgScan(queryscan));
		datas.getExtraInfo().put("stockInScan", stockInScanService.findStockInScan(queryscan));
		datas.getExtraInfo().put("pickUpScan", pickUpScanService.findPickUpScan(queryscan));
		datas.getExtraInfo().put("packScan", packScanService.findPackScanDetailed(queryscan));
		return datas;
	}

	/**
	 * 根据租户ID与条码删除收货扫描
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/deleteprestockin", method = RequestMethod.POST)
	public StaticExchangeEntity<PreStockInScan> deletePreStockIn(String goodsNo, Integer orderId) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 删除的过虑条件
		Scan queryscan = new Scan();
		queryscan.setTenantId(tenantId);
		queryscan.setBranchCode(branchCode);
		List<String> goodsNos = new ArrayList<String>();
		goodsNos.add(goodsNo);
		queryscan.setGoodsNos(goodsNos);
		List<Scan> ngScans = ngScanService.findNgScan(queryscan);
		if (ngScans != null && ngScans.size() > 0) {
			// w6001= 此货物条码存在不合格扫描，不允许删除！
			throw new CLException("w6001");
		}

		List<Scan> stockInScans = stockInScanService.findStockInScan(queryscan);
		if (stockInScans != null && stockInScans.size() > 0) {
			// w6002= 此货物条码存在上架扫描，不允许删除！
			throw new CLException("w6002");
		}

		List<Scan> pickUpScans = pickUpScanService.findPickUpScan(queryscan);
		if (pickUpScans != null && pickUpScans.size() > 0) {
			// w6003= 此货物条码存在拣货扫描，不允许删除！
			throw new CLException("w6003");
		}

		List<Scan> packScanDetaileds = packScanService.findPackScanDetailed(queryscan);
		if (packScanDetaileds != null && packScanDetaileds.size() > 0) {
			// w6004= 此货物条码存在装箱扫描，不允许删除
			throw new CLException("w6004");
		}

		boolean delete = preStockInService.delete(tenantId, goodsNo, branchCode, orderId);

		if (delete != true) {
			// w6000：删除失败！
			throw new CLException("w6000");
		}

		StaticExchangeEntity<PreStockInScan> datas = new StaticExchangeEntity<PreStockInScan>();

		datas.setExtraInfo(new HashMap<String, Object>());
		return datas;
	}

	/**
	 * 根据租户ID与条码删除不合格扫描
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/deleteng", method = RequestMethod.POST)
	public StaticExchangeEntity<NgScan> deleteNgScan(String goodsNo) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 删除的过虑条件
		Scan queryscan = new Scan();
		queryscan.setTenantId(tenantId);
		queryscan.setBranchCode(branchCode);
		List<String> goodsNos = new ArrayList<String>();
		goodsNos.add(goodsNo);
		queryscan.setGoodsNos(goodsNos);

		List<Scan> stockInScans = stockInScanService.findStockInScan(queryscan);
		if (stockInScans != null && stockInScans.size() > 0) {
			// w6002= 此货物条码存在上架扫描，不允许删除！
			throw new CLException("w6002");
		}

		List<Scan> pickUpScans = pickUpScanService.findPickUpScan(queryscan);
		if (pickUpScans != null && pickUpScans.size() > 0) {
			// w6003= 此货物条码存在拣货扫描，不允许删除！
			throw new CLException("w6003");
		}

		List<Scan> packScanDetaileds = packScanService.findPackScanDetailed(queryscan);
		if (packScanDetaileds != null && packScanDetaileds.size() > 0) {
			// w6004= 此货物条码存在装箱扫描，不允许删除
			throw new CLException("w6004");
		}

		boolean delete = ngScanService.delete(tenantId, goodsNo, branchCode);

		if (delete != true) {
			// w6000：删除失败！
			throw new CLException("w6000");
		}

		StaticExchangeEntity<NgScan> datas = new StaticExchangeEntity<NgScan>();

		datas.setExtraInfo(new HashMap<String, Object>());
		return datas;
	}

	/**
	 * 根据租户ID与条码删除上架扫描
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/deletestockin", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInScan> deleteStockInScan(String goodsNo, Integer orderId) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 删除的过虑条件
		Scan queryscan = new Scan();
		queryscan.setTenantId(tenantId);
		queryscan.setBranchCode(branchCode);
		List<String> goodsNos = new ArrayList<String>();
		goodsNos.add(goodsNo);
		queryscan.setGoodsNos(goodsNos);

		List<Scan> pickUpScans = pickUpScanService.findPickUpScan(queryscan);
		if (pickUpScans != null && pickUpScans.size() > 0) {
			// w6003= 此货物条码存在拣货扫描，不允许删除！
			throw new CLException("w6003");
		}

		List<Scan> packScanDetaileds = packScanService.findPackScanDetailed(queryscan);
		if (packScanDetaileds != null && packScanDetaileds.size() > 0) {
			// w6004= 此货物条码存在装箱扫描，不允许删除
			throw new CLException("w6004");
		}

		boolean delete = stockInScanService.delete(tenantId, goodsNo, branchCode, orderId);

		if (delete != true) {
			// w6000：删除失败！
			throw new CLException("w6000");
		}

		StaticExchangeEntity<StockInScan> datas = new StaticExchangeEntity<StockInScan>();

		datas.setExtraInfo(new HashMap<String, Object>());
		return datas;
	}

	/**
	 * 根据租户ID与条码删除拣货扫描
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/deletepickup", method = RequestMethod.POST)
	public StaticExchangeEntity<PickUpScan> deletePickUpScan(String goodsNo, Integer orderId) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 删除的过虑条件
		Scan queryscan = new Scan();
		queryscan.setTenantId(tenantId);
		queryscan.setBranchCode(branchCode);
		List<String> goodsNos = new ArrayList<String>();
		goodsNos.add(goodsNo);
		queryscan.setGoodsNos(goodsNos);

		List<Scan> packScanDetaileds = packScanService.findPackScanDetailed(queryscan);
		if (packScanDetaileds != null && packScanDetaileds.size() > 0) {
			// w6004= 此货物条码存在装箱扫描，不允许删除
			throw new CLException("w6004");
		}

		boolean delete = pickUpScanService.delete(tenantId, goodsNo, branchCode, orderId);

		if (delete != true) {
			// w6000：删除失败！
			throw new CLException("w6000");
		}

		StaticExchangeEntity<PickUpScan> datas = new StaticExchangeEntity<PickUpScan>();

		datas.setExtraInfo(new HashMap<String, Object>());
		return datas;
	}

	/**
	 * 根据租户ID与条码删除装箱扫描
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/deletepack", method = RequestMethod.POST)
	public StaticExchangeEntity<PackScan> deletePackScan(String goodsNo) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		boolean delete = packScanService.delete(tenantId, goodsNo, branchCode);

		if (delete != true) {
			// w6000：删除失败！
			throw new CLException("w6000");
		}

		StaticExchangeEntity<PackScan> datas = new StaticExchangeEntity<PackScan>();

		datas.setExtraInfo(new HashMap<String, Object>());
		return datas;
	}
}
