/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.bizcache.service.IBizCacheService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
public abstract class AbstractBizTemplate {

	@Autowired
	protected IDynamicEntityService dynamicEntityService;

	@Autowired
	private IBizCacheService bizCacheService;

	@Autowired
	private IBranchService branchService;

	private String branchsetting = "pub_branchsetting";

	/**
	 * 在保存数据之前对数据进行加工处理
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 * @productCode 产品编码
	 * @return
	 * @throws CLException 辰来自定义异常
	 * @throws SQLException 数据库访问异常
	 */
	public List<? extends IDynamicEntity> validate(Integer tenantId, String boCode, List<? extends IDynamicEntity> list, String productCode)
			throws CLException, SQLException {
		// 非空验证
		if (list == null || list.size() == 0) {
			return list;
		}
		if ("DBMS".equals(productCode)) {
			branchsetting = "d_pub_branchsetting";
		}
		list = this.process(tenantId, boCode, list);
		// 更新缓存
		bizCacheService.saveServerCacheDate(tenantId, productCode, boCode);
		return list;
	}

	/**
	 * 
	 * 进行具体业务的处理，主要针对网点表
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月16日-下午1:45:14
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 * @param branchsetting 业务对象编码
	 * @throws CLException
	 * @throws SQLException
	 * @return List<? extends IDynamicEntity>
	 * @exception
	 */
	protected List<? extends IDynamicEntity> processBranch(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 网点信息维护时需要动态产生内部编码
		branchService.saveBranch(tenantId, branchsetting, list);
		dynamicEntityService.save(tenantId, branchsetting, list);
		return list;
	}

	/**
	 * 进行具体业务的处理
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 * @return
	 * @throws CLException 辰来自定义异常
	 * @throws SQLException 数据库访问异常
	 */
	protected abstract List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list)
			throws CLException, SQLException;
}
