/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestBody;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料发放
 * 
 * @author elvis.cai
 */
public interface IMaterialReleaseService {
	/**
	 * 添加物料发放记录
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点
	 * @param userId 用户ID
	 * @param currentDate 当前时间
	 * @param main 数据对象
	 */
	String save(Integer tenantId, String branchCode, Integer userId, Date currentDate, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 查询库存数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点
	 * @param main 数据对象
	 * @return
	 */
	List<Map<String, Object>> findMaStockById(Integer tenantId, String branchCode, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 更新库存数据
	 *
	 * @param tenantId 租户ID
	 * @param quantity 库存数量
	 * @param branchCode 网点
	 * @param main 数据对象
	 * @return
	 */
	boolean updateMaStockById(Integer tenantId, Integer quantity, String branchCode, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 添加库存
	 *
	 * @param tenantId
	 * @param main
	 * @return
	 */
	boolean addMaterialStock(Integer tenantId, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 入库查询
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param main
	 * @return
	 */
	List<Map<String, Object>> findMaReceiptByBranch(Integer tenantId, String branchCode, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 新增物料发放时，更新数据方法
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param quantity 发放数量
	 * @param stockQuantity 库存数量
	 * @param userofBranch 使用网点
	 * @param branchCode 操作网点
	 * @param entity 数据对象
	 * @param info 返回前端数据
	 * @return
	 */
	String saveAllData(Integer tenantId, Integer userId, int quantity, int stockQuantity, String userofBranch, String branchCode,
			@RequestBody DynamicExchangeEntity entity, Map<String, Object> info);

	/**
	 * 
	 * 物料发放时，更新数据方法
	 *
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param quantity 发放数量
	 * @param oldQuantity 修改前数量
	 * @param stockQuantity 库存数量
	 * @param userofBranch 使用网点
	 * @param branchCode 操作网点
	 * @param entity 数据对象
	 * @param info 返回前端数据
	 * @return
	 */
	String updateAllData(Integer tenantId, Integer userId, int quantity, int oldQuantity, int stockQuantity, String userofBranch, String branchCode,
			@RequestBody DynamicExchangeEntity entity, Map<String, Object> info);

	/**
	 * 
	 * 更新物料发放数据
	 *
	 * @param main
	 * @return
	 */
	boolean updateMaterialRelease(List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 查找申购信息（物料发放）
	 *
	 * @param main
	 * @return
	 */
	List<MaterialApplication> findMaApplication(MaterialApplication materialApplication);

	/**
	 * 
	 * TODO.更新申购记录发放记录（物料发放）
	 *
	 * @param tenantid 租户Id
	 * @param releaseState 发放状态
	 * @param applicationNo 申购单号
	 * @return
	 */
	boolean updateMaApplicationState(Integer tenantid, Integer releaseState, String applicationNo);
}
