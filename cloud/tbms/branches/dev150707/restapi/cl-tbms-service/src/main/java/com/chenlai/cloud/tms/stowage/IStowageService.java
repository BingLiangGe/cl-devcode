/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.tms.stowage.prestowage.PreStowage;

/**
 * 配载接口
 *
 * @author Summer.Wu
 */
public interface IStowageService {
	/**
	 *
	 * 保存事后配载数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 用户网点
	 * @param userId 用户id
	 * @param stowageCode 事后配载业务对象编号
	 * @param stowageFeeCode 事后配载费用业务对象编号
	 * @param stowageViaRoutesCode 事后配载线路业务对象编号
	 * @param stowageDetailCode 事后配载明细业务对象编号
	 * @param stowageSubDetailCode 事后配载货物明细业务对象
	 * @param stockCode 库存
	 * @param veicleArrivalBoCode 车辆到达表业务对象名称
	 * @param wayBillBoCode 运单业务对象名称
	 * @param stowageLoadingMapBoCode 装车图案业务对象
	 * @param entity 动态实体对象
	 */
	public void saveStowage(Integer tenantId, String branchCode, Integer userId, String stowageCode, String stowageFeeCode,
			String stowageViaRoutesCode, String stowageDetailCode, String stowageSubDetailCode, String stockCode, String veicleArrivalBoCode,
			String wayBillBoCode, String stowageLoadingMapBoCode, DynamicExchangeEntity entity);

	/**
	 *
	 * 查询可配载的运单信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 用户网点
	 * @param innerCode 用户的区域内部编码
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @param receiverDestinations 目的地列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findStowageDetails(Integer tenantId, String branchCode, String innerCode, List<String> senderBranch,
			List<String> receiverBranchs, List<String> receiverDestinations);

	/**
	 *
	 * 查询运单。用在预配载确认页面，预配载明细窗口添加运单。
	 *
	 * @param tenantId 租户id
	 * @param branchCode 用户网点
	 * @param innerCode 用户所属网点内部编码
	 * @param preStowageNo 预配载编号
	 * @param stockIds 库存id
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findWayBillsByPreStowage(Integer tenantId, String branchCode, String innerCode, String preStowageNo,
			List<String> senderBranch, List<String> receiverBranchs, List<String> stockIds);

	/**
	 *
	 * 查询可预配载的运单信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 用户网点
	 * @param innerCode 用户的区域内部编码
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @param receiverDestinations 目的地列表
	 * @param wayBillNos 需要排除的运单编号列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findStowageDetailsAllowPre(Integer tenantId, String branchCode, String innerCode, List<String> senderBranch,
			List<String> receiverBranchs, List<String> receiverDestinations, List<String> wayBillNos);

	/**
	 *
	 * 运输作业单修改，添加运单功能，查询运单数据。
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 用户所在网点（限制库存）
	 * @param stowageNo 配载单号
	 * @param senderBranch 寄件网点
	 * @param receiverBranchs 目的地网点
	 * @param stockIds 需要排除库存编号（库存编号是唯一的）
	 * @return 库存数据
	 */
	public List<StowageDetail> findStockByBranchForStowageDit(Integer tenantId, String branchCode, String stowageNo, List<String> senderBranch,
			List<String> receiverBranchs, List<String> stockIds);

	/**
	 *
	 * 查询可预配载的运单信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param innerCode 用户的内部区域编码
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @param destinations 目的地列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findPreStowageDetails(Integer tenantId, String branchCode, String innerCode, List<String> senderBranch,
			List<String> receiverBranchs, List<String> destinations);

	/**
	 *
	 * 查询预配载数据（还没有进行预配载确认的数据）
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属网点
	 * @return 预配载列表数据
	 */
	public List<PreStowage> findPreStowages(Integer tenantId, String branchCode);

	/**
	 *
	 * 查询预配载货物数据
	 *
	 * @param preStowageNo 预配载单号
	 * @param branchCode 用户所在网点编号
	 * @param tenantId
	 * @return 查询到的结果集
	 */
	public StaticExchangeEntity<StowageDetail> findPreStowageSubDetails(String preStowageNo, String branchCode, Integer tenantId);

	/**
	 *
	 * 查询配载数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @param innerCode 内部区域编码
	 * @param entity 页面传递的参数
	 * @return 返回配载数据列表
	 * @throws CLException 抛出chenlai自定义异常
	 */
	public List<StowageStatic> findStowages(Integer tenantId, String branchCode, String innerCode, StaticExchangeEntity<StowageStatic> entity);

	/**
	 *
	 * 根据配载编号查询配载、配载费用明细、线路明细、货物明细数据
	 *
	 * @param tenantId 租户编号
	 * @param stowageNo 配载编号
	 * @param stowageBoCode 配载表bocode
	 * @param feeBoCode 配载费用明细bocode
	 * @param routeBoCode 配载线路明细bocode
	 * @param stowageSubDetailBoCode 配载货物明细bocode
	 * @return 返回配载和明细数据
	 */
	public Stowage findStowageAndDetailBySNo(Integer tenantId, String stowageNo, String stowageBoCode, String feeBoCode, String routeBoCode,
			String stowageSubDetailBoCode);

	/**
	 *
	 * 根据配载单号查询配载货物明细数据
	 *
	 * @param stowageNo 配载单号
	 * @param branchAndSubBranch 库存所在网点（用户网点）
	 * @return 配载货物明细列表
	 */
	public List<StowageDetail> findStowageSubDetailsByNo(String stowageNo, List<Branch> branchAndSubBranch, Integer tenantId);

	/**
	 *
	 * 修改事后配载主数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 用户网点
	 * @param stowageCode 事后配载业务对象编号
	 * @param stowageFeeCode 事后配载费用业务对象编号
	 * @param stowageViaRoutesCode 事后配载线路业务对象编号
	 * @param stowageLoadingMapBoCode 装车图案业务编号
	 * @param dynamicEntity 需要保存的数据集合
	 * @return 返回是否修改成功
	 */
	public Map<String, Object> updateStowage(Integer tenantId, String userCode, Integer userId, String branchCode, String stowageCode,
			String stowageFeeCode, String stowageViaRoutesCode, String stowageLoadingMapBoCode, DynamicExchangeEntity entity);

	/**
	 *
	 * 修改事后配载明细数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 用户网点
	 * @param stowageDetailCode 事后配载明细业务对象编号
	 * @param stowageSubDetailCode 事后配载货物明细业务对象
	 * @param stockCode 库存
	 * @param stowage 配载对象
	 * @param dynamicEntity 需要保存的数据集合
	 * @return 返回是否修改成功
	 */
	public Map<String, Object> updateStowageDetail(Integer tenantId, Integer userId, String branchCode, String stowageDetailCode,
			String stowageSubDetailCode, String stockCode, DynamicExchangeEntity entity);

	/**
	 * 根据配载单号删除配载单号关联的所有记录
	 *
	 * @param stowageNo 配载单号
	 * @param user 用户信息
	 */
	public void deleteStowageAll(String stowageNo, UserSession user) throws CLException;

	/**
	 * 预配载确认根据预配载单删除配载信息（`sw_prestowage``sw_prestowagedetail``sw_prestowagesubdetail`）
	 *
	 * @param preStowageNo 预配载单号
	 * @return result
	 */
	public void deleteStowageInfo(String preStowageNo, UserSession sessionUser);

	// TODO. 不用在后台判断是否已到货
	// /**
	// * 根据货物是否已到达判断配载单的明细信息是否可以执行删除
	// *
	// * @param stowageNo 配载单号
	// * @param user 用户信息
	// * @return Map 结果集
	// */
	// public Boolean judgeBeforeDelete(String stowageNo, UserSession user);

	public List<IDynamicEntity> getPdaData(Integer tenantId, String branchCode, Integer asChildBill, String truckNo, String importType,
			String scanType) throws SQLException;

}
