/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.packagetype;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.goods.packagetype.entity.PackageType;
import com.chenlai.cloud.wms.goods.packagetype.service.IPackageTypeService;

/**
 * 包装类型控制层
 *
 * @author infi.wang
 */
@RestController
@RequestMapping("/packagetype")
public class PackageTypeController {
	@Autowired
	private IPackageTypeService packageTypeService;

	/**
	 *
	 * 获取货物类型属性列表
	 *
	 * @param entities
	 * @return
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/tree/find", method = RequestMethod.POST)
	public StaticExchangeEntity findGoodsType(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<PackageType> goodsTypeList = packageTypeService.findTree(tenantId, entity.getSimpleCriteria());
		entity.setMain(goodsTypeList);
		return entity;
	}
}
