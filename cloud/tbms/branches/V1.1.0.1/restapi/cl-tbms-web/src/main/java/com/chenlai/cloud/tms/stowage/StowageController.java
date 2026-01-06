/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.arrive.goodsarrive.IGoodsArriveService;
import com.chenlai.cloud.tms.arrive.vehiclearrive.IVehicleArriveService;
import com.chenlai.cloud.tms.stowage.prestowage.PreStowage;

/**
 * 事后配载控制器
 *
 * @author infi.wang
 */
/**
 * @author 2
 *
 */
@RestController
@RequestMapping("/stowage")
public class StowageController {
	private static Logger logger = LoggerFactory.getLogger(StowageController.class);

	// 上传路径定义
	public static final String FileDir = "/uploadfile/";

	// 单号生成服务
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	// 事后配载服务接口
	@Autowired
	private IStowageService stowageService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IVehicleArriveService vehicleArriveService;

	@Autowired
	private IGoodsArriveService goodsArriveService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	// 扫描类型为05，装车类型
	public static final String scanType = "05";

	@Autowired
	private IBizLogService bizLogService;

	/**
	 *
	 * 事后配载数据保存
	 *
	 * @param resultDynamicEntity 页面提交数据
	 * @param request HttpServletRequest对象
	 * @return 保存结果（包括保存成功或失败后的信息返回给前台）
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveStowageByAffirm(@RequestBody DynamicExchangeEntity entity) {
		// 1.给配载对象某些字段给定默认值
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		// 2.指定业务对象code
		String stowageCode = "sw_stowage";// 事后配载
		String stowageFeeCode = "sw_stowagefee";// 事后配载费用
		String stowageViaRoutesCode = "sw_stowageviaroutes";// 事后配载线路（费用）
		String stowageDetailCode = "sw_stowagedetail";// 事后配载明细
		String stowageSubDetailCode = "sw_stowagesubdetail";// 事后配载货物子明细表
		String stockCode = "st_stock";// 库存表
		String veicleArrivalBoCode = "st_vehiclearrival";// 车辆到达表业务对象名称
		String wayBillBoCode = "wb_waybill"; // 运单业务对象名称
		String stowageLoadingMapBoCode = "sw_stowageloadingmap";// 装车图案业务编码

		// 为每个记录生产配载编号
		String stowageNo = getStowageNo();
		List<? extends IDynamicEntity> main = entity.getMain();
		for (IDynamicEntity iDynamicEntity : main) {
			iDynamicEntity.setValue("stowageNo", stowageNo);
		}

		// 3.调用事后配载服务接口，保存配载数据异常捕获
		try {
			stowageService.saveStowage(tenantId, branchCode, userId, stowageCode, stowageFeeCode, stowageViaRoutesCode, stowageDetailCode,
					stowageSubDetailCode, stockCode, veicleArrivalBoCode, wayBillBoCode, stowageLoadingMapBoCode, entity);
		} catch (CLException e) {
			// 4.如果是版本不同，就再次提交配载数据
			if ("2000".equals(e.getCode())) {
				stowageService.saveStowage(tenantId, branchCode, userId, stowageCode, stowageFeeCode, stowageViaRoutesCode, stowageDetailCode,
						stowageSubDetailCode, stockCode, veicleArrivalBoCode, wayBillBoCode, stowageLoadingMapBoCode, entity);
			} else {
				throw e;
			}
		}
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("stowageNo", stowageNo);
		entity.setExtraInfo(result);
		entity.setMain(null);
		return entity;
	}

	/**
	 *
	 * 修改事后配载数据
	 *
	 * @param entity 页面提交数据
	 * @param request HttpServletRequest对象
	 * @return 修改结果
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public DynamicExchangeEntity updateStowage(@RequestBody DynamicExchangeEntity entity) {
		// 1.检查参数是否为空，如果为空就返回错误信息
		List<? extends IDynamicEntity> dynamicData = entity.getMain();
		if (dynamicData == null) {
			throw new CLException("2999", MessageHelper.getMessage("t2013"));
		}

		// 5.给配载对象某些字段给定默认值
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String userCode = userSession.getUserCode();
		Integer userId = userSession.getUserId();

		// 6.指定业务对象code
		String stowageCode = "sw_stowage";// 事后配载
		String stowageFeeCode = "sw_stowagefee";// 事后配载费用
		String stowageViaRoutesCode = "sw_stowageviaroutes";// 事后配载线路（费用）
		String stowageLoadingMapBoCode = "sw_stowageloadingmap";// 装车图案业务编码

		// IStowageService proxyService = (IStowageService) new BizLogServiceProxy().getInstance(entity.getMain(), stowageService, bizLogService,
		// null,
		// tenantId, stowageCode, userId, userSession.getUserName(), BizLogAction.ALL);
		Map<String, Object> map = stowageService.updateStowage(tenantId, userCode, userId, branchCode, stowageCode, stowageFeeCode,
				stowageViaRoutesCode, stowageLoadingMapBoCode, entity);
		if (map != null) {
			entity.setErrorMessage((String) map.get("errorMsg"));
		}
		return entity;
	}

	/**
	 *
	 * 修改事后配载数据
	 *
	 * @param entity 页面提交数据
	 * @param request HttpServletRequest对象
	 * @return 修改结果
	 */
	@RequestMapping(value = "/detail/update", method = RequestMethod.POST)
	public DynamicExchangeEntity updateStowageDetail(@RequestBody DynamicExchangeEntity entity) {
		List<? extends IDynamicEntity> dynamicData = entity.getMain();
		if (dynamicData == null) {
			throw new CLException("2999", MessageHelper.getMessage("t2013"));
		}

		// 5.给配载对象某些字段给定默认值
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		// 6.指定业务对象code
		String stowageDetailCode = "sw_stowagedetail";// 事后配载明细
		String stowageSubDetailCode = "sw_stowagesubdetail";// 事后配载货物子明细表
		String stockCode = "st_stock";// 库存表
		Map<String, Object> map = stowageService.updateStowageDetail(tenantId, userId, branchCode, stowageDetailCode, stowageSubDetailCode,
				stockCode, entity);
		if (map != null) {
			entity.setErrorMessage((String) map.get("errorMsg"));
		}
		return entity;
	}

	/**
	 *
	 * 获取可配载的运单数据
	 *
	 * @param resultDynamicEntity 页面传递的参数
	 * @param request HttpServletRequest对象
	 * @return 返回查询结果的StaticExchangeEntity对象
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/billdetail/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> findBillDetails(@RequestBody StaticExchangeEntity<StowageDetail> resultDynamicEntity) {
		// 接收外部传递的参数
		Map<String, Object> simpleCriteriaMap = new HashMap<String, Object>();
		// 如果resultDynamicEntity为空就初始化
		resultDynamicEntity = resultDynamicEntity == null ? new StaticExchangeEntity<StowageDetail>() : resultDynamicEntity;

		// 1. 如果用户信息为空就终止方法
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();

		// 发送网点
		List<String> senderBranch = new ArrayList<String>();
		// 目的网点列表
		List<String> receiverBranchs = new ArrayList<String>();
		// 目的地列表
		List<String> receiverDestinations = new ArrayList<String>();
		// 运单货物明细列表
		List<StowageDetail> billDetailList = new ArrayList<StowageDetail>();

		// 2. 条件查询
		simpleCriteriaMap = resultDynamicEntity.getSimpleCriteria();
		// 获取寄件网点
		if (simpleCriteriaMap != null && simpleCriteriaMap.get("senderBranch") != null) {
			Object object = simpleCriteriaMap.get("senderBranch");
			if (object instanceof List) {
				senderBranch = (List<String>) simpleCriteriaMap.get("senderBranch");
			} else {
				senderBranch.add((String) object);
			}
		}
		// 获取目的网点列表，要判断参数是否为列表对象，如果是列表对象就转换成ArrayList
		if (simpleCriteriaMap != null && simpleCriteriaMap.get("receiverBranch") != null) {
			Object object = simpleCriteriaMap.get("receiverBranch");
			if (object instanceof List) {
				receiverBranchs = (List<String>) simpleCriteriaMap.get("receiverBranch");
			} else {
				receiverBranchs.add((String) object);
			}
		}

		// 3. 预配载确认页面，添加运单明细的时候用到。给定预配载单中的运单编号，查询其它运单的数据
		billDetailList = stowageService.findStowageDetails(tenantId, branchCode, innerCode, senderBranch, receiverBranchs, receiverDestinations);

		resultDynamicEntity.setMain(billDetailList);
		return resultDynamicEntity;
	}

	/**
	 *
	 * 运输作业单修改页面添加运单操作，查询运单数据
	 *
	 * @param resultDynamicEntity 页面传递的参数
	 * @param request HttpServletRequest对象
	 * @return 返回查询结果的StaticExchangeEntity对象
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/stowagedit/billdetail/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> findStockByBranchForStowageDit(@RequestBody StaticExchangeEntity<StowageDetail> resultDynamicEntity) {
		// 接收外部传递的参数
		Map<String, Object> simpleCriteriaMap = new HashMap<String, Object>();
		// 如果resultDynamicEntity为空就初始化
		resultDynamicEntity = resultDynamicEntity == null ? new StaticExchangeEntity<StowageDetail>() : resultDynamicEntity;

		// 1. 如果用户信息为空就终止方法
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 发送网点
		List<String> senderBranch = new ArrayList<String>();
		// 目的网点列表
		List<String> receiverBranchs = new ArrayList<String>();
		// 运单货物明细列表
		List<StowageDetail> billDetailList = new ArrayList<StowageDetail>();

		// 2. 查询条件
		simpleCriteriaMap = resultDynamicEntity.getSimpleCriteria();
		// 获取寄件网点
		if (simpleCriteriaMap.get("senderBranch") != null) {
			Object object = simpleCriteriaMap.get("senderBranch");
			if (object instanceof List) {
				senderBranch = (List<String>) simpleCriteriaMap.get("senderBranch");
			} else {
				senderBranch.add((String) object);
			}
		}
		// 获取目的网点列表，要判断参数是否为列表对象，如果是列表对象就转换成ArrayList
		if (simpleCriteriaMap.get("receiverBranch") != null) {
			Object object = simpleCriteriaMap.get("receiverBranch");
			if (object instanceof List) {
				receiverBranchs = (List<String>) simpleCriteriaMap.get("receiverBranch");
			} else {
				receiverBranchs.add((String) object);
			}
		}
		// 要排除的库存编号
		Object billobject = simpleCriteriaMap.get("stockIds");
		List<String> stockIds = new ArrayList<String>();
		if (billobject instanceof List) {
			stockIds = (List<String>) simpleCriteriaMap.get("stockIds");
		} else {
			// 8. 如果只有一个运单编号，就直接赋值给运单编号列表
			stockIds.add(billobject.toString());
		}
		// 配载单号
		String stowageNo = StringUtils.isEmpty(simpleCriteriaMap.get("stowageNo")) ? "" : (String) simpleCriteriaMap.get("stowageNo");

		billDetailList = stowageService.findStockByBranchForStowageDit(tenantId, branchCode, stowageNo, senderBranch, receiverBranchs, stockIds);

		resultDynamicEntity.setMain(billDetailList);
		return resultDynamicEntity;
	}

	/**
	 *
	 * 预配载确认页面添加运单操作，查询运单数据（预配载页面使用，业务独立，其他页面不能使用）
	 *
	 * @param resultDynamicEntity 页面传递的参数
	 * @param request HttpServletRequest对象
	 * @return 返回查询结果的StaticExchangeEntity对象
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/prestowage/billdetail/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> findWayBillsByPreStowage(@RequestBody StaticExchangeEntity<StowageDetail> resultDynamicEntity) {
		// 接收外部传递的参数
		Map<String, Object> simpleCriteriaMap = new HashMap<String, Object>();
		// 如果resultDynamicEntity为空就初始化
		resultDynamicEntity = resultDynamicEntity == null ? new StaticExchangeEntity<StowageDetail>() : resultDynamicEntity;

		// 1. 如果用户信息为空就终止方法
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();

		// 发送网点
		List<String> senderBranch = new ArrayList<String>();
		// 目的网点列表
		List<String> receiverBranchs = new ArrayList<String>();
		// 运单货物明细列表
		List<StowageDetail> billDetailList = new ArrayList<StowageDetail>();

		// 2. 查询条件
		simpleCriteriaMap = resultDynamicEntity.getSimpleCriteria();
		// 获取寄件网点
		if (simpleCriteriaMap.get("senderBranch") != null) {
			Object object = simpleCriteriaMap.get("senderBranch");
			if (object instanceof List) {
				senderBranch = (List<String>) simpleCriteriaMap.get("senderBranch");
			} else {
				senderBranch.add((String) object);
			}
		}
		// 获取目的网点列表，要判断参数是否为列表对象，如果是列表对象就转换成ArrayList
		if (simpleCriteriaMap.get("receiverBranch") != null) {
			Object object = simpleCriteriaMap.get("receiverBranch");
			if (object instanceof List) {
				receiverBranchs = (List<String>) simpleCriteriaMap.get("receiverBranch");
			} else {
				receiverBranchs.add((String) object);
			}
		}
		// 要排除的库存编号
		Object billobject = simpleCriteriaMap.get("stockIds");
		List<String> stockIds = new ArrayList<String>();
		if (billobject instanceof List) {
			stockIds = (List<String>) simpleCriteriaMap.get("stockIds");
		} else {
			// 8. 如果只有一个运单编号，就直接赋值给运单编号列表
			stockIds.add(billobject.toString());
		}
		// 配载单号
		String preStowageNo = StringUtils.isEmpty(simpleCriteriaMap.get("preStowageNo")) ? "" : (String) simpleCriteriaMap.get("preStowageNo");

		billDetailList = stowageService.findWayBillsByPreStowage(tenantId, branchCode, innerCode, preStowageNo, senderBranch, receiverBranchs,
				stockIds);

		resultDynamicEntity.setMain(billDetailList);
		return resultDynamicEntity;
	}

	/**
	 *
	 * 获取配载单编号
	 *
	 * @return 配载单编号
	 */
	@RequestMapping(value = "/stowageno/get", method = RequestMethod.POST)
	public String getStowageNo() {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 依据单号规则，产生配载单号
		/** modify by jerry.chen date:2015/5/13 **/
		String stowageNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", branchCode);
			dynamicEntity.setValue("systemDate", new Date());
			stowageNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "sw_stowage", "stowageno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}

		return stowageNo;
	}

	/**
	 *
	 * 查询预配载数据
	 *
	 * @param resultDynamicEntity 前台传递的参数
	 * @param request HttpServletRequest对象
	 * @return 返回查询的结果集
	 */
	@RequestMapping(value = "/prestowage/find", method = RequestMethod.POST)
	public StaticExchangeEntity<PreStowage> findPreStowages(@RequestBody StaticExchangeEntity<PreStowage> resultDynamicEntity) {
		// 5.给配载对象某些字段给定默认值
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List<PreStowage> preStowages = stowageService.findPreStowages(tenantId, branchCode);
		resultDynamicEntity.setMain(preStowages);
		return resultDynamicEntity;
	}

	/**
	 *
	 * 获取预配载货物数据(预配载确认页面使用，业务独立，别的页面不能使用此查询)
	 *
	 * @param resultDynamicEntity 页面提交数据
	 * @param request HttpServletRequest对象
	 * @return
	 */
	@RequestMapping(value = "/presubdetail/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> findPreStowageSubDetails(@RequestBody StaticExchangeEntity<StowageDetail> dynamicEntity) {
		String preStowageNo = "";
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		if (dynamicEntity.getSimpleCriteria() != null && dynamicEntity.getSimpleCriteria().get("preStowageNo") != null) {
			preStowageNo = (String) dynamicEntity.getSimpleCriteria().get("preStowageNo");
		}
		StaticExchangeEntity<StowageDetail> entity = stowageService.findPreStowageSubDetails(preStowageNo, branchCode, tenantId);
		return entity;
	}

	/**
	 *
	 * 获取配载列表
	 *
	 * @param resultDynamicEntity 页面提交数据
	 * @param request HttpServletRequest对象
	 * @return
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageStatic> findStowages(@RequestBody StaticExchangeEntity<StowageStatic> entity) {
		// 1. 如果前台传递的参数为空，就直接返回错误信息
		if (entity == null) {
			entity = new StaticExchangeEntity<StowageStatic>();
			throw new CLException("2999", MessageHelper.getMessage("t2030"));
		}
		// 2. 如果用户信息为空就直接返回错误信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();
		// String innerCode = user.getInnerCode();
		// 3. 查询配载数据
		List<StowageStatic> stowages = stowageService.findStowages(tenantId, branchCode, innerCode, entity);
		entity.setMain(stowages);
		return entity;
	}

	/**
	 *
	 * 根据配载单号查询配载和明细数据
	 *
	 * @param entity 前台传递的对象
	 * @param request HttpServletRequest
	 * @return 返回配载和明细数据对象
	 */
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findStowageAndDetailBySNo(@RequestBody DynamicExchangeEntity entity) {
		// 1. 如果前台传递的参数为空，就直接返回错误信息
		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("2999", MessageHelper.getMessage("t2030"));
		}
		// 2. 如果用户信息为空就直接返回错误信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 3. 指定bocode
		String stowageNo = (String) entity.getSimpleCriteria().get("stowageNo");
		String stowageBoCode = "sw_stowage";
		String feeBoCode = "sw_stowagefee";
		String routeBoCode = "sw_stowageviaroutes";
		String stowageSubDetailBoCode = "sw_stowagesubdetail";

		// 4. 查询配载和明细数据
		Stowage stowage = stowageService
				.findStowageAndDetailBySNo(tenantId, stowageNo, stowageBoCode, feeBoCode, routeBoCode, stowageSubDetailBoCode);
		List<Stowage> stowages = new ArrayList<Stowage>();
		stowages.add(stowage);

		Map<String, Object> extraInfo = new HashMap<String, Object>();
		// 5. 看这个配载单是否在途径网点或者目的网点做过车辆到达或者到货确认。如果做过，就不能进行修改操作。
		if (vehicleArriveService.validateArriveByStowageNo(tenantId, stowage.getStowageNo())
				|| goodsArriveService.validateArriveByStowageNo(tenantId, stowage.getStowageNo())) {
			// 说明做过车辆到达或者到货确认
			extraInfo.put("arrived", "1");
		} else {
			extraInfo.put("arrived", "0");
		}
		entity.setExtraInfo(extraInfo);
		entity.setMain(stowages);
		return entity;
	}

	/**
	 *
	 * 根据配载单号，查询配载货物明细数据
	 *
	 * @param entity 静态配载货物明细entity
	 * @param request HttpServletRequest
	 * @return 配载明细数据
	 */
	@RequestMapping(value = "/subdetail/findbyno", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageDetail> findStowageSubDetailsByNo(@RequestBody StaticExchangeEntity<StowageDetail> entity) {
		// 1. 如果前台传递的参数为空，就直接返回错误信息
		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("2999", MessageHelper.getMessage("t2030"));
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String stowageNo = (String) entity.getSimpleCriteria().get("stowageNo");

		List<Branch> branchAndSubBranch = branchService.findBranchAndSubBranch(branchCode, tenantId);

		// 跟踪信息查询不需要过滤本网点及下属网点
		Object stowageFlag = entity.getSimpleCriteria().get("stowageFlag");
		List<StowageDetail> stowageDetails = null;
		if (stowageFlag != null && "flowInfo".equals(stowageFlag.toString())) {
			stowageDetails = stowageService.findStowageSubDetailsByNo(stowageNo, null, tenantId);// 跟踪信息查询调用
		} else {
			stowageDetails = stowageService.findStowageSubDetailsByNo(stowageNo, branchAndSubBranch, tenantId);
		}

		entity.setMain(stowageDetails);
		return entity;
	}

	/**
	 *
	 * TODO. 文件上传工具（还没有完成）
	 *
	 * @param plupload 前台传递的文件对象
	 * @param request HttpServletRequest 对象
	 * @return 返回文件路径
	 * @throws IllegalStateException
	 * @throws IOException 文件异常
	 */
	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public String upload(Plupload plupload, HttpServletRequest request) throws IllegalStateException, IOException {
		plupload.setRequest(request);
		File dir = new File(plupload.getRequest().getSession().getServletContext().getRealPath("/") + FileDir);
		logger.debug(dir.getPath());
		PluploadUtil.upload(plupload, dir);
		if (PluploadUtil.isUploadFinish(plupload)) {
			logger.debug(plupload.getName() + "----");
		}
		return "";
	}

	/**
	 * 运输作业单里通过配载单号-删除配载所有信息
	 *
	 * @param stowageNo 配载单号
	 * @return result
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public Map<String, String> deleteStowageAll(String stowageNo) {
		Map<String, String> result = new HashMap<String, String>();
		// 2. 如果用户信息为空就直接返回错误信息
		UserSession userSession = UserSessionContext.getSessionContext();
		stowageService.deleteStowageAll(stowageNo, userSession);
		result.put("result", "success");
		return result;

	}

	/**
	 * 预配载确认根据预配载单删除配载信息（`sw_prestowage``sw_prestowagedetail``sw_prestowagesubdetail`）
	 *
	 * @param preStowageNo 预配载单号
	 * @return result
	 */
	@RequestMapping(value = "/delete-stowage", method = RequestMethod.POST)
	public Map<String, String> deleteStowageInfo(String preStowageNo) {
		Map<String, String> result = new HashMap<String, String>();
		// 2. 如果用户信息为空就直接返回错误信息
		UserSession userSession = UserSessionContext.getSessionContext();
		stowageService.deleteStowageInfo(preStowageNo, userSession);
		result.put("result", "success");
		return result;

	}

	/**
	 * 打印
	 *
	 * @param request
	 * @param condition
	 * @return
	 * @throws SQLException
	 */
	@RequestMapping(value = "/printdata", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody Map<String, Object> condition) throws SQLException {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("stowageNo", condition.get("stowageNo"));
		paramsMap.put("tenantId", tenantId);
		List<IDynamicEntity> stowageSubDetailList = dynamicEntityService.find(tenantId, "view_stowagesubdetaillist", paramsMap);
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(stowageSubDetailList);
		return reEntity;
	}

	/**
	 * PDA数据导入
	 *
	 * @param request
	 * @param truckNo -车辆编号
	 * @return
	 */
	@RequestMapping(value = "/pdaimport", method = RequestMethod.POST)
	public DynamicExchangeEntity queryPdaData(HttpServletRequest request, @RequestBody Map<String, Object> condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer asChildBill = 0;

		// 验证数据
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		Object truckNoStr = condition.get("truckNo");
		Object importTypeObj = condition.get("importType");
		if (truckNoStr == null || importTypeObj == null) {
			result.setMain(null);
			return result;
		}

		try {
			// 查询主单是否作为子单的配置
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, "pub_tenantsetting", paramsMap);
			if (entities != null && entities.size() > 0) {
				asChildBill = entities.get(0).getValue("asChildBill");
			}

			// 查询数据列表
			dataList = stowageService.getPdaData(tenantId, branchCode, asChildBill, String.valueOf(truckNoStr), String.valueOf(importTypeObj),
					scanType);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		result.setMain(dataList);
		return result;
	}
}
