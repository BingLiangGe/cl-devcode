/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.dao.IBizFieldMetaDao;
import com.chenlai.cloud.paas.bizobject.dao.IDynamicEntityDao;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.StringUtil;

/**
 * JDBC数据库操作类
 *
 * @auther terry.zhong
 */
@Service("dynamicEntityDao")
public class DynamicEntityDaoImpl implements IDynamicEntityDao, ApplicationContextAware {

	@Autowired
	private IBizFieldMetaDao bizFieldMetaDao;

	/**
	 * 应用上下文
	 */
	private ApplicationContext applicationContext;

	/**
	 * 产品名称前缀
	 */
	private static final String JDBC_TEMPLATE = "jdbcTemplate-";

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
	 * 物理表中租户ID的字段名称
	 */
	private static final String FIELD_TENANT_ID = "tenantid";

	/**
	 * 物理表中租户ID的属性名称
	 */
	private static final String PROPERTY_TENANT_ID = "tenantId";

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}

	/**
	 * 根据产品名称获取相应的数据库连接对象
	 *
	 * @param productCode 产品名称
	 * @return
	 */
	private JdbcTemplate getJdbcTemplate(String productCode) {
		return (JdbcTemplate) applicationContext.getBean(JDBC_TEMPLATE + productCode);
	}

	@Override
	public List<Map<String, Object>> findBySQL(String productCode, String sql, List<Object> list) throws SQLException {

		return this.getJdbcTemplate(productCode).query(sql, list.toArray(), new ResultSetExtractor<List<Map<String, Object>>>() {

			@Override
			public List<Map<String, Object>> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Map<String, Object>> reList = new ArrayList<Map<String, Object>>();

				// 保存最终结果的列表
				while (rs.next()) {
					// 每条数据对应一个map对象
					Map<String, Object> map = new HashMap<String, Object>();

					// 取得元数据即字段列表
					ResultSetMetaData rsmt = rs.getMetaData();
					int j = 1;
					while (j < rsmt.getColumnCount() + 1) {
						Object o = rs.getObject(j);

						// 键为字段名称，但SQL中使用了as属性名，故键最终为属性名称
						// 值为字段值
						map.put(rsmt.getColumnLabel(j), o);
						j++;
					}
					reList.add(map);
				}
				return reList;
			}
		});
	}

	@Override
	public Integer updateBySQL(String productCode, String sql, final List<Object> list) throws SQLException {

		return this.getJdbcTemplate(productCode).update(sql, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				if (list != null && list.size() > 0) {
					int i = 1;
					for (Object object : list) {
						ps.setObject(i++, object);
					}
				}
			}
		});
	}

	@Override
	public Integer insertBySQL(String productCode, final String sql, final List<Object> list) throws SQLException {
		KeyHolder keyHolder = new GeneratedKeyHolder();
		this.getJdbcTemplate(productCode).update(new PreparedStatementCreator() {

			@Override
			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
				PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
				if (list != null && list.size() > 0) {
					int i = 1;
					for (Object object : list) {
						ps.setObject(i++, object);
					}
				}

				return ps;
			}

		}, keyHolder);

		// 如果不是自增长主键，此值为空
		if (keyHolder.getKey() == null) {
			return 0;
		}

		return keyHolder.getKey().intValue();
	}

	@Override
	public Integer deleteBySQL(String productCode, String sql, final List<Object> list) throws SQLException {

		return this.getJdbcTemplate(productCode).update(sql, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				if (list != null && list.size() > 0) {
					int i = 1;
					for (Object object : list) {
						ps.setObject(i++, object);
					}
				}
			}
		});
	}

	@Override
	public Integer countBySQL(String productCode, String sql, final List<Object> list) throws SQLException {

		return this.getJdbcTemplate(productCode).query(sql.toString(), new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				if (list != null && list.size() > 0) {
					int i = 1;
					for (Object object : list) {
						ps.setObject(i++, object);
					}
				}
			}
		}, new ResultSetExtractor<Integer>() {
			@Override
			public Integer extractData(ResultSet rs) throws SQLException, DataAccessException {
				int result = 0;
				if (rs.next()) {
					result = rs.getInt(1);
				}
				return result;
			}
		});
	}

	@Override
	public Map<String, Object> createCountSQL(Map<String, Object> params, Object value) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = (String) params.get("dataSource");

		// 保存SQL语句中占位符的参数值
		List<Object> queryList = new ArrayList<Object>();

		// SQL语句
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT COUNT(1) FROM ");

		// 拼接数据库名称
		String dbSchema = (String) params.get("dbSchema");
		if (dbSchema != null && !"".equals(dbSchema)) {
			sql.append(dbSchema).append(".");
		}

		// dbTable 存储物理表名称
		sql.append((String) params.get("dbTable"));

		// 拼接剩余条件
		sql.append(" WHERE ").append(params.get("dbColumn")).append(" = ? ");
		queryList.add(value);

		// 判断是否需要拼接租户ID
		Integer tenantId = (Integer) params.get("tenantId");
		String boCode = (String) params.get("boCode");
		List<BizFieldMeta> list = this.findBizFieldMeta(tenantId, boCode);
		if (list != null && list.size() > 0) {
			for (BizFieldMeta bizFieldMeta : list) {
				if (FIELD_TENANT_ID.equalsIgnoreCase(bizFieldMeta.getDbColumn())) {
					sql.append(" AND ").append(FIELD_TENANT_ID).append(" = ? ");
					queryList.add(tenantId);
					break;
				}
			}
		}

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);

		return map;
	}

	/**
	 * 根据租户ID、业务对象编码查询业务属性列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return
	 */
	private List<BizFieldMeta> findBizFieldMeta(Integer tenantId, String boCode) {
		// 优先查询本租户的配置信息
		List<BizFieldMeta> list = bizFieldMetaDao.findBizFieldMeta(tenantId, boCode, 0);
		if ((list != null && list.size() > 0) || tenantId == 0) {
			return list;
		}

		// 查询租户为0的配置信息
		return bizFieldMetaDao.findBizFieldMeta(0, boCode, 0);
	}

	@Override
	public Map<String, Object> createCountSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存SQL语句中占位符的参数值
		List<Object> queryList = new ArrayList<Object>();

		// SQL语句
		StringBuffer sql = new StringBuffer();

		// 拼接SQL语句
		sql.append("SELECT COUNT(1) FROM ");

		// 拼接数据库名称
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}

		// 拼接表名称
		sql.append(bizObjectMeta.getDbtable());

		// 保存产品名称
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}

		// 拼接剩余条件
		sql.append(" WHERE ");

		// 是否包括租户ID
		boolean hasTenantId = false;

		// 子查询语句
		StringBuffer clauseWhere = new StringBuffer("(");

		// 当前业务对象bocode
		String bocode = bizObjectMeta.getBoCode();
		// 根据唯一性字段构造SQL语句
		for (BizFieldMeta bizFieldMeta : bizFieldMetaList) {
			if (FIELD_TENANT_ID.equalsIgnoreCase(bizFieldMeta.getDbColumn())) {
				hasTenantId = true;
				continue;
			}

			if (bizFieldMeta.getUniqued() != null && bizFieldMeta.getUniqued() == 1) {
				clauseWhere.append(" ").append(bizFieldMeta.getDbColumn()).append(" = ? OR");
				queryList.add(entity.get(bizFieldMeta.getFieldCode()));
			}
		}

		if (clauseWhere.length() > 1) {
			// 删除最后一个OR
			clauseWhere.replace(clauseWhere.length() - 2, clauseWhere.length(), " ) ");

			// 拼接其它的条件语句
			sql.append(clauseWhere.toString());

			// 拼接租户ID
			if (hasTenantId) {
				sql.append(" AND ").append(FIELD_TENANT_ID).append(" = ? ");
				queryList.add(entity.get(PROPERTY_TENANT_ID));
			}

		} else {
			sql.append(" 1 > 1");
		}

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);

		return map;
	}

	@Override
	public Map<String, Object> createInsertSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存生成的SQL语句
		StringBuffer sql = new StringBuffer();

		// 保存SQL语句中占位符的参数值
		List<Object> queryList = new ArrayList<Object>();

		// 物理表的主键列对应的属性名称
		String keyFieldName = "";

		// 拼接SQL语句
		sql.append("INSERT INTO ");
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}
		sql.append(bizObjectMeta.getDbtable()).append("(");

		// 表列的数量
		int count = bizFieldMetaList.size();

		// 当前表是否属于自增长的主键
		boolean isNotAutoIncrement = (bizObjectMeta.getAutoincField() == null || "".equals(bizObjectMeta.getAutoincField()));
		for (int i = 0; i < count; i++) {
			BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);

			// 判断是否有db字段
			if (bizFieldMeta.getDbColumn() == null || "".equals(bizFieldMeta.getDbColumn())) {
				continue;
			}

			// 当前表没有自增长主键或者当前字段不是自增长字段，不需要拼接SQL
			if (isNotAutoIncrement || !bizFieldMeta.getDbColumn().equalsIgnoreCase(bizObjectMeta.getAutoincField())) {
				// 参数对象中有此字段
				if (entity.containsKey(bizFieldMeta.getFieldCode())) {
					sql.append(bizFieldMeta.getDbColumn()).append(",");

					// 取得entity对象中对应属性的值
					Object object = entity.getValue(bizFieldMeta.getFieldCode());

					// 非字符串类型的空串，需要转换为null值
					if ("".equals(object) && !"S".equals(bizFieldMeta.getDataType())) {
						queryList.add(null);
					} else {
						queryList.add(object);
					}
				}
			} else {
				keyFieldName = bizFieldMeta.getFieldCode();
			}
		}

		// 删除最后一个逗号
		sql.deleteCharAt(sql.length() - 1);

		sql.append(")");
		sql.append(" VALUES(");

		// 拼接占位符
		count = queryList.size();
		for (int i = 0; i < count; i++) {
			sql.append("?").append(",");
		}

		// 删除最后一个逗号
		sql.deleteCharAt(sql.length() - 1);
		sql.append(")");

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);
		map.put(bizObjectMeta.getKeyField(), keyFieldName);

		return map;
	}

	@Override
	public Map<String, Object> createUpdateSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存生成的SQL语句
		StringBuffer sql = new StringBuffer();

		// 保存SQL语句中占位符的参数
		List<Object> queryList = new ArrayList<Object>();

		// 拼接SQL语句
		sql.append("UPDATE ");
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}
		sql.append(bizObjectMeta.getDbtable());
		sql.append(" SET ");

		// 表列的数量
		int count = bizFieldMetaList.size();

		// 版本字段名称
		String dbVersion = null;

		// 遍历所有的更新字段
		for (int i = 0; i < count; i++) {
			BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);

			// 判断是否有db字段
			if (bizFieldMeta.getDbColumn() == null || "".equals(bizFieldMeta.getDbColumn())) {
				continue;
			}

			// 主键字段不进行更新
			if (("," + bizObjectMeta.getDbpk() + ",").contains(("," + bizFieldMeta.getDbColumn() + ","))) {
				continue;
			}

			// 参数对象中无此字段
			if (!entity.containsKey(bizFieldMeta.getFieldCode())) {
				continue;
			}

			// 如此当前字段是版本字段
			if (bizFieldMeta.getFieldCode().equals(bizObjectMeta.getVersionField())) {
				Object versionValue = entity.getValue(bizFieldMeta.getFieldCode());
				if (versionValue != null) {
					dbVersion = bizFieldMeta.getDbColumn();
					sql.append(dbVersion).append(" = ").append(dbVersion).append(" + 1").append(",");
				}
			} else {
				sql.append(bizFieldMeta.getDbColumn()).append(" = ?").append(",");

				// 取得entity对象中对应属性的值
				Object object = entity.getValue(bizFieldMeta.getFieldCode());

				// 非字符串类型的空串，需要转换为null值
				if ("".equals(object) && !"S".equals(bizFieldMeta.getDataType())) {
					queryList.add(null);
				} else {
					queryList.add(object);
				}
			}
		}

		// 删除最后一个逗号
		sql.deleteCharAt(sql.length() - 1);
		sql.append(" WHERE 1=1 ");

		// 判断是否有版本字段
		if (dbVersion != null) {
			sql.append(" AND ").append(dbVersion).append(" = ?");
			queryList.add(entity.getValue(bizObjectMeta.getVersionField()));
		}

		// 构造where条件
		String dbpk = bizObjectMeta.getDbpk();

		// 将组合主键进行拆分
		String[] arrays = dbpk.split(",");
		// 拼接每个主键的条件
		for (String dbColumn : arrays) {
			for (int i = 0; i < count; i++) {
				BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);
				if (dbColumn.equalsIgnoreCase(bizFieldMeta.getDbColumn())) {
					sql.append(" AND ").append(bizFieldMeta.getDbColumn()).append(" = ?");
					queryList.add(entity.getValue(bizFieldMeta.getFieldCode()));

					break;
				}
			}
		}

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);
		return map;
	}

	@Override
	public Map<String, Object> createUpdateSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity,
			Map<String, Object> paramsMap) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存生成的SQL语句
		StringBuffer sql = new StringBuffer();

		// 保存SQL语句中占位符的参数
		List<Object> queryList = new ArrayList<Object>();

		// 拼接SQL语句
		sql.append("UPDATE ");
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}
		sql.append(bizObjectMeta.getDbtable());
		sql.append(" SET ");

		// 表列的数量
		int count = bizFieldMetaList.size();

		// 版本字段名称
		String dbVersion = null;

		// 遍历所有的更新字段
		for (int i = 0; i < count; i++) {
			BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);

			// 判断是否有db字段
			if (bizFieldMeta.getDbColumn() == null || "".equals(bizFieldMeta.getDbColumn())) {
				continue;
			}

			// 主键字段不进行更新
			if (bizObjectMeta.getDbpk().contains(bizFieldMeta.getDbColumn())) {
				continue;
			}

			// 参数对象中无此字段
			if (!entity.containsKey(bizFieldMeta.getFieldCode())) {
				continue;
			}

			// 如此当前字段是版本字段
			if (bizFieldMeta.getFieldCode().equals(bizObjectMeta.getVersionField())) {
				Object versionValue = entity.getValue(bizFieldMeta.getFieldCode());
				if (versionValue != null) {
					dbVersion = bizFieldMeta.getDbColumn();
					sql.append(dbVersion).append(" = ").append(dbVersion).append(" + 1").append(",");
				}
			} else {
				sql.append(bizFieldMeta.getDbColumn()).append(" = ?").append(",");

				// 取得entity对象中对应属性的值
				Object object = entity.getValue(bizFieldMeta.getFieldCode());

				// 非字符串类型的空串，需要转换为null值
				if ("".equals(object) && !"S".equals(bizFieldMeta.getDataType())) {
					queryList.add(null);
				} else {
					queryList.add(object);
				}
			}
		}

		// 删除最后一个逗号
		sql.deleteCharAt(sql.length() - 1);
		sql.append(" WHERE 1=1 ");

		// 判断是否有版本字段
		if (dbVersion != null) {
			sql.append(" AND ").append(dbVersion).append(" = ?");
			queryList.add(entity.getValue(bizObjectMeta.getVersionField()));
		}

		// 构造where条件
		Object object = null;
		for (int i = 0; i < count; i++) {
			BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);
			object = paramsMap.get(bizFieldMeta.getFieldCode());
			if (object != null) {
				sql.append(" AND ").append(bizFieldMeta.getDbColumn()).append(" = ?");
				queryList.add(object);

				break;
			}
		}

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);
		return map;
	}

	@Override
	public Map<String, Object> createDeleteSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity condition) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存生成的SQL语句
		StringBuffer sql = new StringBuffer();

		// 保存SQL语句中占位符的参数
		List<Object> queryList = new ArrayList<Object>();

		// 拼接SQL语句
		sql.append("DELETE FROM ");
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}
		sql.append(bizObjectMeta.getDbtable());

		// 构造带参数删除的SQL语句
		if (condition != null) {
			sql.append(" WHERE 1=1 ");

			// 如果是基础资料删除，优先使用自增长主键进行删除
			if (bizObjectMeta.getAutoincField() != null && !"".equals(bizObjectMeta.getAutoincField())
					&& condition.containsKey(bizObjectMeta.getKeyField())) {
				sql.append(" AND ").append(bizObjectMeta.getAutoincField()).append(" = ? ");
				queryList.add(condition.getValue(bizObjectMeta.getKeyField()));
			} else {
				int count = bizFieldMetaList.size();
				for (int i = 0; i < count; i++) {
					BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);

					// 判断是否有db字段
					if (bizFieldMeta.getDbColumn() == null || "".equals(bizFieldMeta.getDbColumn())) {
						continue;
					}

					// 是否需要作为条件
					if (condition.containsKey(bizFieldMeta.getFieldCode())) {
						sql.append(" AND ").append(bizFieldMeta.getDbColumn()).append(" = ? ");
						queryList.add(condition.getValue(bizFieldMeta.getFieldCode()));
					}
				}
			}
		}

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);
		return map;
	}

	@Override
	public Map<String, Object> createSelectSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity condition) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存生成的SQL语句
		StringBuffer sql = new StringBuffer();

		// 保存SQL语句中占位符的参数
		List<Object> queryList = new ArrayList<Object>();

		// 构造SQL语句
		sql.append("SELECT ");

		// 构造查询列
		int count = bizFieldMetaList.size();
		for (int i = 0; i < count; i++) {
			BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);

			// 判断是否有db字段
			if (bizFieldMeta.getDbColumn() == null || "".equals(bizFieldMeta.getDbColumn())) {
				continue;
			}

			sql.append(bizFieldMeta.getDbColumn()).append(" as ").append(bizFieldMeta.getFieldCode()).append(",");
		}

		// 删除最后一个逗号
		sql.deleteCharAt(sql.length() - 1);

		sql.append(" FROM ");
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}
		sql.append(bizObjectMeta.getDbtable());

		// 拼接查询条件
		if (condition != null) {
			sql.append(" WHERE 1=1 ");

			for (int i = 0; i < count; i++) {
				BizFieldMeta bizFieldMeta = bizFieldMetaList.get(i);

				// 判断是否有db字段
				if (StringUtil.isNullOrEmpty(bizFieldMeta.getDbColumn())) {
					continue;
				}

				// 是否需要作为条件
				if (condition.containsKey(bizFieldMeta.getFieldCode())) {
					sql.append(" AND ").append(bizFieldMeta.getDbColumn()).append(" = ? ");
					queryList.add(condition.getValue(bizFieldMeta.getFieldCode()));
				}
			}
		}

		// 是否有固定排序字段
		boolean fixedOrderBy = bizObjectMeta.getFixedIndexFields() != null && !"".equals(bizObjectMeta.getFixedIndexFields());
		// 是否有动态排序字段
		boolean unfixedOrderBy = bizObjectMeta.getIndexFields() != null && !"".equals(bizObjectMeta.getIndexFields());
		// 新增排序的字段
		if (fixedOrderBy || unfixedOrderBy) {

			sql.append(" ORDER BY ");
			if (fixedOrderBy) {
				sql.append(bizObjectMeta.getFixedIndexFields());
			}
			if (unfixedOrderBy) {
				if (fixedOrderBy) {
					sql.append(",");
				}
				sql.append(bizObjectMeta.getIndexFields());
			}
		}
		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);
		return map;
	}

	@Override
	public Map<String, Object> createSelectSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList,
			List<BizFieldMeta> queryFieldMetaList, IDynamicEntity condition) {
		// 保存返回的结果
		Map<String, Object> map = new HashMap<String, Object>();

		// 产品名称
		String product = "";

		// 保存生成的SQL语句
		StringBuffer sql = new StringBuffer();

		// 保存SQL语句中占位符的参数
		List<Object> queryList = new ArrayList<Object>();

		// 构造SQL语句
		sql.append("SELECT ");

		// 构造查询列
		int count = bizFieldMetaList.size();
		BizFieldMeta bizFieldMeta = null;
		for (int i = 0; i < count; i++) {
			bizFieldMeta = bizFieldMetaList.get(i);

			// 判断是否有db字段
			if (bizFieldMeta.getDbColumn() == null || "".equals(bizFieldMeta.getDbColumn())) {
				continue;
			}

			sql.append(bizFieldMeta.getDbColumn()).append(" as ").append(bizFieldMeta.getFieldCode()).append(",");
		}

		// 删除最后一个逗号
		sql.deleteCharAt(sql.length() - 1);

		sql.append(" FROM ");
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			sql.append(bizObjectMeta.getDbschema()).append(".");
		}
		if (bizObjectMeta.getDataSource() != null && !"".equals(bizObjectMeta.getDataSource())) {
			product = bizObjectMeta.getDataSource();
		}
		sql.append(bizObjectMeta.getDbtable());

		// 拼接查询条件
		if (condition != null) {
			sql.append(" WHERE 1=1 ");

			// 查询操作符
			String queryOperator = null;
			// 参数值
			Object value = null;
			// 数据库列字段
			String dbColumn = null;
			count = queryFieldMetaList.size();
			for (int i = 0; i < count; i++) {
				bizFieldMeta = queryFieldMetaList.get(i);

				// 数据库字段名称
				dbColumn = bizFieldMeta.getDbColumn();

				// 判断是否有db字段
				if (dbColumn == null || "".equals(dbColumn)) {
					continue;
				}

				// 是否需要作为条件
				if (!condition.containsKey(bizFieldMeta.getFieldCode())) {
					continue;
				}

				// 查询操作符
				queryOperator = bizFieldMeta.getQueryOperator();

				// 参数值
				value = condition.getValue(bizFieldMeta.getFieldCode());

				if (queryOperator == null || "".equals(queryOperator)) {
					sql.append(" AND ").append(dbColumn).append(" = ? ");
					queryList.add(value);
				} else if ("like".equalsIgnoreCase(queryOperator)) {
					sql.append(" AND ").append(dbColumn).append(" LIKE ").append("'%").append(StringUtil.escapeSql(value.toString())).append("%' ");
				} else if ("likefirst".equalsIgnoreCase(queryOperator)) {
					sql.append(" AND ").append(dbColumn).append(" LIKE ").append("'").append(StringUtil.escapeSql(value.toString())).append("%' ");
				} else if ("likelast".equalsIgnoreCase(queryOperator)) {
					sql.append(" AND ").append(dbColumn).append(" LIKE ").append("'%").append(StringUtil.escapeSql(value.toString())).append("'");
				} else if ("likecode".equalsIgnoreCase(queryOperator)) {
					if (condition.get("single") != null) {
						// 按网点编码进行精确查询
						sql.append(" AND ").append(dbColumn).append(" = ? ");
						queryList.add(value);
					} else {
						// 进行模糊匹配
						sql.append(" AND ").append(dbColumn).append(" in(");
						sql.append("SELECT branchcode FROM cl_paas.pub_branch WHERE tenantid = ? AND innercode LIKE CONCAT((");
						sql.append("SELECT b.innercode FROM cl_paas.pub_branch b WHERE b.tenantid = ? ");
						sql.append(" AND b.branchcode = ");
						sql.append("'").append(value).append("'),'%')");
						sql.append(") ");
						queryList.add(condition.getValue(PROPERTY_TENANT_ID));
						queryList.add(condition.getValue(PROPERTY_TENANT_ID));
					}
				} else {
					sql.append(" AND ").append(dbColumn).append(queryOperator).append(" ? ");
					queryList.add(value);
				}
			}
		}

		// 是否有固定排序字段
		boolean fixedOrderBy = bizObjectMeta.getFixedIndexFields() != null && !"".equals(bizObjectMeta.getFixedIndexFields());
		// 是否有动态排序字段
		boolean unfixedOrderBy = bizObjectMeta.getIndexFields() != null && !"".equals(bizObjectMeta.getIndexFields());
		// 新增排序的字段
		if (fixedOrderBy || unfixedOrderBy) {
			sql.append(" ORDER BY ");
			if (fixedOrderBy) {
				sql.append(bizObjectMeta.getFixedIndexFields());
			}
			if (unfixedOrderBy) {
				if (fixedOrderBy) {
					sql.append(",");
				}
				sql.append(bizObjectMeta.getIndexFields());
			}
		}

		// 保存参数
		map.put(KEY_SQL, sql);
		map.put(KEY_PRODUCT, product);
		map.put(KEY_PARAMS, queryList);
		return map;
	}
}
