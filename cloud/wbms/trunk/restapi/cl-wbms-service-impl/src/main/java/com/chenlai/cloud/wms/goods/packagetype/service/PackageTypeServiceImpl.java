/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.packagetype.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.goods.packagetype.dao.IPackageTypeDao;
import com.chenlai.cloud.wms.goods.packagetype.entity.PackageType;

/**
 * 包装类型服务接口实现
 *
 * @author gavinzhou
 */
@Service("packageTypeService")
public class PackageTypeServiceImpl implements IPackageTypeService {

	@Autowired
	private IPackageTypeDao packageTypeDao;

	@Override
	public PackageType getMinByPackageTypeId(PackageType packageType) {
		PackageType minPackageType = null;
		return minPackageType;
	}

	@Override
	public PackageType findByPackageTypeId(Integer tenantId, Integer packageTypeId) {
		PackageType packageType = null;
		if (tenantId != null && packageTypeId != null) {
			packageType = packageTypeDao.findByPackageTypeId(tenantId, packageTypeId);
		}
		return packageType;
	}

	@Override
	public List<PackageType> findAll(Integer tenantId) {
		return packageTypeDao.findAll(tenantId);
	}

	@Override
	public List<PackageType> findTree(Integer tenantId, Map<String, Object> simpleCriteria) {
		// 1. 设置虚拟根节点
		PackageType rootNode = new PackageType();
		rootNode.setPackageTypeId(0);
		rootNode.setPackageTypeCode("00");
		rootNode.setPackageTypeName("虚拟跟节点");

		// 2. 获取该租户的包装类型树
		List<PackageType> packageTypeAll = findAll(tenantId);
		List<PackageType> packageTree = new ArrayList<PackageType>();
		recursiveGetPackageTypeNode(rootNode, packageTypeAll, packageTree);

		// 3. 获取查询条件
		String packageTypeName = "";
		String packageTypeCode = "";
		Integer goodsTypeId = null;
		if (simpleCriteria != null) {
			packageTypeName = (String) simpleCriteria.get("packageTypeName");
			packageTypeCode = (String) simpleCriteria.get("packageTypeCode");
			if (simpleCriteria.get("goodsTypeId") != null) {
				goodsTypeId = NumberUtils.toInt(simpleCriteria.get("goodsTypeId").toString());
			}
		}

		// 4.根据筛选条件过滤查询条件对应的包装类型
		List<PackageType> resultTree = new ArrayList<PackageType>();
		if (packageTree != null && packageTree.size() > 0) {
			Integer count = packageTree.size();
			for (int i = 0; i < count; i++) {
				PackageType packageType = packageTree.get(i);
				boolean isEffectiveByName = false;
				if (StringUtils.isEmpty(packageTypeName)) {
					isEffectiveByName = true;
				} else if (packageType.getPackageTypeName().contains(packageTypeName)) {
					isEffectiveByName = true;
				}
				boolean isEffectiveByCode = false;
				if (StringUtils.isEmpty(packageTypeCode)) {
					isEffectiveByCode = true;
				} else if (packageType.getPackageTypeCode().contains(packageTypeCode)) {
					isEffectiveByCode = true;
				}
				boolean isEffectiveByGoodsTypeId = false;
				if (goodsTypeId == null) {
					isEffectiveByGoodsTypeId = true;
				} else if (goodsTypeId.equals(packageType.getGoodsTypeId())) {
					isEffectiveByGoodsTypeId = true;
				}
				if (isEffectiveByName && isEffectiveByCode && isEffectiveByGoodsTypeId) {
					resultTree.add(packageType);
				}
			}
		}
		return resultTree;
	}

	private void recursiveGetPackageTypeNode(PackageType parentPackageType, List<PackageType> packageTypeAll, List<PackageType> resultPackageTypeTree) {
		if (parentPackageType != null) {
			List<PackageType> childNodes = getPackageTypeByParentId(packageTypeAll, parentPackageType.getPackageTypeId());
			if (childNodes != null) {
				Integer count = childNodes.size();
				for (int i = 0; i < count; i++) {
					PackageType packageType = childNodes.get(i);
					resultPackageTypeTree.add(packageType);
					recursiveGetPackageTypeNode(packageType, packageTypeAll, resultPackageTypeTree);
				}
			}
		}
	}

	/**
	 *
	 * 获取包装类型子节点
	 *
	 * @param packageTypeAll 包装类型所有节点的集合
	 * @param parentId 父级ID
	 * @return 包装类型子节点
	 */
	private List<PackageType> getPackageTypeByParentId(List<PackageType> packageTypeAll, Integer parentId) {
		List<PackageType> resultList = new ArrayList<PackageType>();
		if (packageTypeAll != null && packageTypeAll.size() > 0) {
			Integer count = packageTypeAll.size();
			for (int i = 0; i < count; i++) {
				PackageType packateType = packageTypeAll.get(i);
				if (parentId != null && parentId.equals(packateType.getParentId())) {
					resultList.add(packateType);
				}
			}
		}
		return resultList;
	}
}
