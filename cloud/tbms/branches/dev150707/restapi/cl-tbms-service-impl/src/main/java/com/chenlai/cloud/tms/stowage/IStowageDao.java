/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.tms.ITbmsMarker;
import com.chenlai.cloud.tms.stowage.prestowage.PreStowage;

/**
 * 配载dao接口
 *
 * @author Henry.liu
 */

public interface IStowageDao extends ITbmsMarker {
	/**
	 *
	 * 查询可配载的运单信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 用户网点
	 * @param innerCode 用户内部编码
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findStowageDetails(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("innerCode") String innerCode, @Param("senderBranch") List<String> senderBranch,
			@Param("receiverBranchs") List<String> receiverBranchs, @Param("receiverDestinations") List<String> receiverDestinations);

	/**
	 *
	 * 查询运单。用在预配载确认页面，预配载明细窗口添加运单。
	 *
	 * @param tenantId 租户id
	 * @param branchCode 用户网点
	 * @param innerCode 用户所属网点内部编码
	 * @param preStowageNo 预配载编号
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findWayBillsByPreStowage(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("innerCode") String innerCode, @Param("preStowageNo") String preStowageNo, @Param("senderBranch") List<String> senderBranch,
			@Param("receiverBranchs") List<String> receiverBranchs);

	/**
	 *
	 * 运输作业单修改，添加运单功能，查询运单数据。
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 用户所在网点（限制库存）
	 * @param stowageNo 配载单号
	 * @param senderBranch 寄件网点
	 * @param receiverBranchs 目的地网点
	 * @return 库存数据
	 */
	public List<StowageDetail> findStockByBranchForStowageDit(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("stowageNo") String stowageNo, @Param("senderBranch") List<String> senderBranch,
			@Param("receiverBranchs") List<String> receiverBranchs);

	/**
	 *
	 * 查询可预配载的运单信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param innerCode 用户的内部编码
	 * @param senderbranch 寄件网点列表
	 * @param receiverbranchs 目的网点列表
	 * @param destinations 目的地列表
	 * @return 可配载运单列表
	 */
	public List<StowageDetail> findPreStowageDetails(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("innerCode") String innerCode, @Param("senderBranch") List<String> senderBranch,
			@Param("receiverBranchs") List<String> receiverBranchs, @Param("destinations") List<String> destinations);

	/**
	 *
	 * 查询预配载数据（还没有进行预配载确认的数据）
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属网点
	 * @return 预配载列表数据
	 */
	public List<PreStowage> findPreStowages(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 *
	 * 查询预配载货物数据
	 *
	 * @param preStowageNo 预配载单号
	 * @param branchCode 用户所在网点编号
	 * @return 预配载明细数据
	 */
	public List<StowageDetail> findPreStowageSubDetails(@Param("preStowageNo") String preStowageNo, @Param("branchCode") String branchCode,
			@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询配载数据
	 *
	 * @param stowage 查询条件
	 * @return 返回配载数据列表
	 */
	public List<StowageStatic> findStowages(StowageStatic stowage);

	/**
	 *
	 * 根据配载单号查询配载货物明细数据
	 *
	 * @param stowageNo 配载单号
	 * @param branchCode 库存所在网点
	 * @return 配载货物明细列表
	 */
	public List<StowageDetail> findStowageSubDetailsByNo(@Param("stowageNo") String stowageNo,
			@Param("branchAndSubBranch") List<Branch> branchAndSubBranch, @Param("tenantId") Integer tenantId);

	/**
	 * 根据配载单号删除预配载表
	 *
	 * @param params
	 */
	public void deletePrestowage(Map<String, Object> params);

	/**
	 * 根据配载单号删除预配载表明细
	 *
	 * @param params
	 */
	public void deletePrestowagedetail(Map<String, Object> params);

	/**
	 * 根据配载单号删除预配载货物子明细
	 *
	 * @param params
	 */
	public void deletePrestowagesubdetail(Map<String, Object> params);
}
