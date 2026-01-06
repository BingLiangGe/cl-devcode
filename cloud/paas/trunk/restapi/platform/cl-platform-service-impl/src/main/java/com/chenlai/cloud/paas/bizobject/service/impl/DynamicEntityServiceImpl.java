/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizcache.dao.IChangeVersionDao;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.service.ICacheConfigService;
import com.chenlai.cloud.paas.bizobject.dao.IBizFieldMetaDao;
import com.chenlai.cloud.paas.bizobject.dao.IBizObjectMetaDao;
import com.chenlai.cloud.paas.bizobject.dao.IDynamicEntityDao;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.cache.RedisCacheLoaderWrapper;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 动态实体的业务操作接口实现类
 *
 * @auther Terry.Zhong
 */
@Service("dynamicEntityService")
public class DynamicEntityServiceImpl implements IDynamicEntityService {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(DynamicEntityServiceImpl.class);

	/**
	 * SQL语句的键
	 */
	private static final String KEY_SQL = "sql";

	/**
	 * 产品名称的键值
	 */
	private static final String KEY_PRODUCT = "product";

	/**
	 * 参数列表的键
	 */
	private static final String KEY_PARAMS = "params";

	/**
	 * 租户ID数据库中的字段名称
	 */
	private static final String TENANT_ID = "tenantid";

	@Autowired
	private IBizObjectMetaDao bizObjectMetaDao;

	@Autowired
	private IBizFieldMetaDao bizFieldMetaDao;

	@Autowired
	private IDynamicEntityDao dynamicEntityDao;

	@Autowired
	private IChangeVersionDao changeVersionDao;

	@Autowired
	private ICacheConfigService cacheConfigService;

	@Override
	public boolean save(Integer tenantId, String boCode, List<? extends IDynamicEntity> entities) throws SQLException {
		// 入库的数据
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 拆分需要新增、更新及删除的数据
		List<IDynamicEntity> insertList = new ArrayList<IDynamicEntity>();
		List<IDynamicEntity> updateList = new ArrayList<IDynamicEntity>();
		List<IDynamicEntity> deleteList = new ArrayList<IDynamicEntity>();
		for (IDynamicEntity dynamicEntity : entities) {
			// 替换动态实体类中可能存在的租户ID值
			dynamicEntity.put("tenantId", tenantId);

			if (dynamicEntity.inserted()) {
				insertList.add(dynamicEntity);
			} else if (dynamicEntity.updated()) {
				updateList.add(dynamicEntity);
			} else if (dynamicEntity.deleted()) {
				deleteList.add(dynamicEntity);
			}
		}

		// 调用新增方法
		if (insertList.size() > 0) {
			insert(tenantId, boCode, insertList);
		}

		// 调用更新方法
		if (updateList.size() > 0) {
			update(tenantId, boCode, updateList);
		}

		// 调用删除方法
		if (deleteList.size() > 0) {
			delete(tenantId, boCode, deleteList);
		}
		changeBOVersion(tenantId, boCode);
		return true;
	}

	@Override
	public void changeBOVersion(Integer tenantId, String boCode) {
		// 查询版本变更记录
		Integer version = null;
		if (!cacheConfigService.exists(boCode)) {
			return;
		}

		// 更新版本变更记录
		ChangeVersion changeVersion = changeVersionDao.findChangeVersionByKey(tenantId, boCode);
		if (logger.isDebugEnabled()) {
			logger.debug(String.format("增加业务对象变更版本：租户ID为 %d, 业务对象编码为 %s ", tenantId, boCode));
		}

		if (changeVersion != null) {
			version = changeVersion.getVersion() + 1;
			changeVersion.setVersion(version);
			changeVersionDao.updateChangeVersion(changeVersion);
		} else {
			// 根据租户ID、业务对象ID查询表对象
			BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);

			changeVersion = new ChangeVersion();
			changeVersion.setBoCode(boCode);
			changeVersion.setTenantId(tenantId);
			changeVersion.setVersion(1);
			if (bizObjectMeta != null) {
				changeVersion.setProductCode(bizObjectMeta.getProductCode());
			}

			changeVersionDao.insertChangeVersion(changeVersion);
		}

		// 发送消息通知相应组件更新缓存
		RedisCacheLoaderWrapper.send(changeVersion.getProductCode(), tenantId, boCode);
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean insert(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException {
		// 入库的数据
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return false;
		}

		// 根据表对象查询相关的列属性
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return false;
		}

		// 构造动态的SQL
		for (IDynamicEntity entity : entities) {
			Map<String, Object> params = dynamicEntityDao.createInsertSQL(bizObjectMeta, bizFieldMetaList, entity);

			// 执行SQL语句并返回主键ID
			int id = dynamicEntityDao.insertBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
					(List<Object>) params.get(KEY_PARAMS));

			// 将主键回填到实体对象中
			entity.put(params.get(bizObjectMeta.getKeyField()).toString(), id);
		}

		return true;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Integer> update(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException {
		// 更新的数据
		if (entities == null || entities.size() == 0) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return null;
		}

		// 返回每条数据操作的操作
		List<Integer> arrays = new ArrayList<Integer>();

		// 构造动态的SQL
		for (IDynamicEntity entity : entities) {
			Map<String, Object> params = dynamicEntityDao.createUpdateSQL(bizObjectMeta, bizFieldMetaList, entity);

			// 执行SQL语句
			int resutl = dynamicEntityDao.updateBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
					(List<Object>) params.get(KEY_PARAMS));
			arrays.add(resutl);
		}

		return arrays;
	}

	/**
	 * 更新动态数据到数据库
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @param paramsMaps 参数列表，格式如<属性名称,字段值>
	 * @return false: 失败 true: 成功
	 * @throws SQLException
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<Integer> update(Integer tenantId, String boCode, List<IDynamicEntity> entities, List<Map<String, Object>> paramsMaps)
			throws SQLException {
		// 更新的数据
		if (entities == null || entities.size() == 0) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return null;
		}

		// 返回每条数据操作的操作
		List<Integer> arrays = new ArrayList<Integer>();

		// 构造动态的SQL
		int index = 0;
		for (IDynamicEntity entity : entities) {
			Map<String, Object> params = dynamicEntityDao.createUpdateSQL(bizObjectMeta, bizFieldMetaList, entity, paramsMaps.get(index));

			// 执行SQL语句
			int resutl = dynamicEntityDao.updateBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
					(List<Object>) params.get(KEY_PARAMS));
			arrays.add(resutl);
			index++;
		}

		return arrays;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean delete(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException {
		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return false;
		}

		// 根据条件构造删除的SQL语句
		if (entities != null && entities.size() > 0) {
			// 根据租户ID、业务对象ID查询表对象
			List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
			if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
				return false;
			}

			// 构造SQL语句
			for (IDynamicEntity entity : entities) {
				Map<String, Object> params = dynamicEntityDao.createDeleteSQL(bizObjectMeta, bizFieldMetaList, entity);

				// 执行SQL语句
				dynamicEntityDao.deleteBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
						(List<Object>) params.get(KEY_PARAMS));
			}
		} else {
			// 直接删除表所有数据
			Map<String, Object> params = dynamicEntityDao.createDeleteSQL(bizObjectMeta, null, null);

			dynamicEntityDao.deleteBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(), null);
		}

		return true;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean check(Integer tenantId, List<String> productCodes, String boCode, List<IDynamicEntity> entities) throws SQLException {
		// 删除的数据
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return false;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<Map<String, Object>> bizFieldMetaList = bizFieldMetaDao.findByLookupSource(0, boCode, productCodes);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return false;
		}

		for (IDynamicEntity entity : entities) {
			for (Map<String, Object> map : bizFieldMetaList) {
				map.put("tenantId", tenantId);
				Map<String, Object> params = dynamicEntityDao.createCountSQL(map, entity.getValue(bizObjectMeta.getKeyField()));
				// 执行SQL语句
				int resutl = dynamicEntityDao.countBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
						(List<Object>) params.get(KEY_PARAMS));
				if (resutl > 0) {
					return true;
				}
			}
		}

		return false;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean exists(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException {
		// 新增的数据
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return false;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return false;
		}

		for (IDynamicEntity entity : entities) {
			// 替换动态实体类中可能存在的租户ID值
			entity.put("tenantId", tenantId);

			Map<String, Object> params = dynamicEntityDao.createCountSQL(bizObjectMeta, bizFieldMetaList, entity);
			// 执行SQL语句
			int resutl = dynamicEntityDao.countBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
					(List<Object>) params.get(KEY_PARAMS));
			if (resutl > 0) {
				return true;
			}
		}

		return false;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> find(String boCode) throws SQLException {
		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(0, boCode);
		if (bizObjectMeta == null) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(0, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return null;
		}

		// 构造的SQL
		Map<String, Object> params = dynamicEntityDao.createSelectSQL(bizObjectMeta, bizFieldMetaList, null);

		// 最终的结果
		List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
		IDynamicEntity dynamicEntity = null;

		// 每个map的键为字段名称，值为数据库中的值
		List<Map<String, Object>> list = dynamicEntityDao.findBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
				(List<Object>) params.get(KEY_PARAMS));
		for (Map<String, Object> map : list) {
			dynamicEntity = new DynamicEntity();
			dynamicEntity.putAll(map);

			entities.add(dynamicEntity);
		}

		return entities;
	}

	@Override
	public List<IDynamicEntity> find(Integer tenantId, String boCode) throws SQLException {
		return find(tenantId, boCode, null, null);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> find(Integer tenantId, String boCode, List<String> includeFields, List<String> excludeFields) throws SQLException {
		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return null;
		}

		// 过滤字段
		bizFieldMetaList = this.filterBizFieldMeta(bizFieldMetaList, includeFields, excludeFields);

		// 构造的SQL
		IDynamicEntity queryEntity = new DynamicEntity();
		for (BizFieldMeta bizFieldMeta : bizFieldMetaList) {
			if (TENANT_ID.equalsIgnoreCase(bizFieldMeta.getFieldCode())) {
				// update by wolf 2015-07-06
				queryEntity.setValue(bizFieldMeta.getFieldCode(), tenantId);
				break;
			}
		}

		// 构造的SQL
		Map<String, Object> params = dynamicEntityDao.createSelectSQL(bizObjectMeta, bizFieldMetaList, queryEntity);

		// 最终的结果
		List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
		IDynamicEntity dynamicEntity = null;

		// 每个map的键为字段名称，值为数据库中的值
		List<Map<String, Object>> list = dynamicEntityDao.findBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
				(List<Object>) params.get(KEY_PARAMS));
		for (Map<String, Object> map : list) {
			dynamicEntity = new DynamicEntity();
			dynamicEntity.putAll(map);

			entities.add(dynamicEntity);
		}

		return entities;
	}

	@Override
	public List<IDynamicEntity> find(Integer tenantId, String boCode, Map<String, Object> paramsMap) throws SQLException {
		return find(tenantId, boCode, paramsMap, false, null, null);
	}

	@Override
	public List<IDynamicEntity> find(Integer tenantId, String boCode, Map<String, Object> paramsMap, boolean useQueryField) throws SQLException {
		return find(tenantId, boCode, paramsMap, useQueryField, null, null);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> find(Integer tenantId, String boCode, Map<String, Object> paramsMap, boolean useQueryField,
			List<String> includeFields, List<String> excludeFields) throws SQLException {
		// 参数中是否包含产品代码
		String productCode = (String) paramsMap.get("productCode");

		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return null;
		}

		// 产品代码不符合，不进行查询操作
		if (productCode != null) {
			boolean isEqual = productCode.equals(bizObjectMeta.getProductCode()) || "PAAS".equals(bizObjectMeta.getProductCode());
			if (!isEqual) {
				return null;
			}
		}

		// 根据租户ID、业务对象ID查询业务列对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return null;
		}

		// 过滤字段
		bizFieldMetaList = filterBizFieldMeta(bizFieldMetaList, includeFields, excludeFields);

		// 构造参数集合
		IDynamicEntity queryEntity = new DynamicEntity();
		queryEntity.putAll(paramsMap);
		queryEntity.put("tenantId", tenantId);

		// 构造的SQL
		Map<String, Object> params = null;

		// 如果没有配置查询条件，优先以业务字段为查询条件
		if (useQueryField) {
			// 根据租户ID、业务对象ID查询查询列对象
			List<BizFieldMeta> queryFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 1);

			params = dynamicEntityDao.createSelectSQL(bizObjectMeta, bizFieldMetaList, queryFieldMetaList, queryEntity);
		} else {
			params = dynamicEntityDao.createSelectSQL(bizObjectMeta, bizFieldMetaList, queryEntity);
		}

		// 最终的结果
		List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
		IDynamicEntity dynamicEntity = null;

		// 每个map的键为字段名称，值为数据库中的值
		List<Map<String, Object>> list = dynamicEntityDao.findBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
				(List<Object>) params.get(KEY_PARAMS));
		for (Map<String, Object> map : list) {
			dynamicEntity = new DynamicEntity();
			dynamicEntity.putAll(map);

			entities.add(dynamicEntity);
		}

		return entities;
	}

	@Override
	public IDynamicEntity findById(Integer tenantId, String boCode, Integer recordId) throws SQLException {
		return findById(tenantId, boCode, recordId, null, null);
	}

	@SuppressWarnings("unchecked")
	@Override
	public IDynamicEntity findById(Integer tenantId, String boCode, Integer recordId, List<String> includeFields, List<String> excludeFields)
			throws SQLException {
		// 根据租户ID、业务对象ID查询表对象
		BizObjectMeta bizObjectMeta = this.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta == null) {
			return null;
		}

		// 根据租户ID、业务对象ID查询表对象
		List<BizFieldMeta> bizFieldMetaList = this.findBizFieldMeta(tenantId, boCode, 0);
		if (bizFieldMetaList == null || bizFieldMetaList.size() == 0) {
			return null;
		}

		// 过滤字段
		bizFieldMetaList = filterBizFieldMeta(bizFieldMetaList, includeFields, excludeFields);

		// 构造的SQL
		IDynamicEntity queryEntity = new DynamicEntity();
		for (BizFieldMeta bizFieldMeta : bizFieldMetaList) {
			// 添加主键的属性名称
			if (bizObjectMeta.getAutoincField().equalsIgnoreCase(bizFieldMeta.getDbColumn())) {
				queryEntity.setValue(bizFieldMeta.getFieldCode(), recordId);
			}

			// 添加租户的属性名称
			if (bizFieldMeta.getDbColumn().equalsIgnoreCase(TENANT_ID)) {
				queryEntity.setValue(bizFieldMeta.getFieldCode(), tenantId);
			}
		}

		// 构造的SQL
		Map<String, Object> params = dynamicEntityDao.createSelectSQL(bizObjectMeta, bizFieldMetaList, queryEntity);

		// 最终的结果
		IDynamicEntity dynamicEntity = null;

		// 每个map的键为字段名称，值为数据库中的值
		List<Map<String, Object>> list = dynamicEntityDao.findBySQL(params.get(KEY_PRODUCT).toString(), params.get(KEY_SQL).toString(),
				(List<Object>) params.get(KEY_PARAMS));
		for (Map<String, Object> map : list) {
			dynamicEntity = new DynamicEntity();
			dynamicEntity.putAll(map);
			break;
		}

		return dynamicEntity;
	}

	/**
	 * 根据租户ID、业务对象编码查询业务属性列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return
	 */
	private List<BizFieldMeta> findBizFieldMeta(Integer tenantId, String boCode, Integer fieldType) {
		// 优先查询本租户的配置信息
		List<BizFieldMeta> list = bizFieldMetaDao.findBizFieldMeta(tenantId, boCode, fieldType);
		if ((list != null && list.size() > 0) || tenantId == 0) {
			return list;
		}

		// 查询租户为0的配置信息
		return bizFieldMetaDao.findBizFieldMeta(0, boCode, fieldType);
	}

	/**
	 * 根据租户ID、业务对象编码查询业务对象信息
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return
	 */
	private BizObjectMeta findBizObjectMetaByKey(Integer tenantId, String boCode) {
		// 优先查询本租户的配置信息
		BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByKey(tenantId, boCode);
		if (bizObjectMeta != null || tenantId == 0) {
			return bizObjectMeta;
		}

		// 查询租户为0的配置信息
		return bizObjectMetaDao.findBizObjectMetaByKey(0, boCode);
	}

	/**
	 * 根据包含字段及排除字段过滤字段列表
	 *
	 * @param allFields 所有字段的列表
	 * @param includeFields 查询包含的字段属性列表
	 * @param excludeFields 查询排除的字段属性列表
	 * @return
	 */
	private List<BizFieldMeta> filterBizFieldMeta(List<BizFieldMeta> allFields, List<String> includeFields, List<String> excludeFields) {
		// 优先按包含的字段属性列表进行过滤
		if (includeFields != null && includeFields.size() > 0) {
			// 保存最终的结果
			List<BizFieldMeta> results = new ArrayList<BizFieldMeta>();

			// 遍历所有的属性列表
			for (BizFieldMeta bizFieldMeta : allFields) {
				// 遍历包含的属性列表
				for (String fieldCode : includeFields) {
					if (fieldCode.equals(bizFieldMeta.getFieldCode())) {
						results.add(bizFieldMeta);
						break;
					}
				}
			}

			return results;
		}

		// 其次才按包含的字段属性列表进行过滤
		if (excludeFields != null && excludeFields.size() > 0) {
			// 保存最终的结果
			List<BizFieldMeta> results = new ArrayList<BizFieldMeta>();

			// 是否需要排除 true:排除 false:不排除
			boolean excluded = false;

			// 遍历所有的属性列表
			for (BizFieldMeta bizFieldMeta : allFields) {
				// 复位
				excluded = false;

				// 遍历排除的属性列表
				for (String fieldCode : excludeFields) {
					if (fieldCode.equals(bizFieldMeta.getFieldCode())) {
						excluded = true;
						break;
					}
				}

				// 不需要排除加入结果集中
				if (!excluded) {
					results.add(bizFieldMeta);
				}
			}

			return results;
		}

		return allFields;
	}
}
