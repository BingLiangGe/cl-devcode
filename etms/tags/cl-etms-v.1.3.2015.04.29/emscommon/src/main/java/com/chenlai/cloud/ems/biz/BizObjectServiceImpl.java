/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.util.CommonContains;

/**
 * Meta表单Service接口实现类
 * 
 * @auther piano.pi
 */
@Service
public class BizObjectServiceImpl implements IBizObjectService {

	@Autowired
	private IBizObjectMetaDao bizObjectMetaDao;

	@Autowired
	private IBizFieldMetaDao bizFieldMetaDao;

	@Autowired
	private SqlSessionFactory sqlSessionFactory;

	private BizDao bizDao;

	@Autowired
	private IBizCacheRecordVersionDao bizCacheRecordVersionDao;

	@Autowired
	private IBizCacheVersionDao bizCacheVersionDao;

	public List<BizRecord> findAll(Integer tenantId, int boId) throws SQLException {
		// 查询meta主表
		BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByTenantIdAndBoId(tenantId, boId, null);
		// 根据boId查询返回表字段及对应属性
		List<BizFieldMeta> bList = bizFieldMetaDao.findBizFieldMetaListByBoId(boId);
		List<BizRecord> bizRecords = new ArrayList<BizRecord>();
		if (bizObjectMeta != null && bList != null && bList.size() > 0) {
			StringBuffer sql = new StringBuffer();
			List<Object> queryList = new ArrayList<Object>();
			createSelectQuerySQL(bizObjectMeta, bList, sql, queryList);
			bizDao = new BizDao(sqlSessionFactory);
			List<Map<String, Object>> list = bizDao.findBySQL(sql.toString(), queryList);
			for (Map<String, Object> map : list) {
				BizRecord bizRecord = new BizRecord();
				bizRecord.setLocalMap(map);
				bizRecords.add(bizRecord);
			}
		}
		return bizRecords;
	}

	public BizRecord findById(Integer tenantId, int boId, String keyWord) {
		return null;
	}

	public List<BizRecord> insertBizObject(Integer tenantId, int boId, List<BizRecord> records) throws SQLException {
		// 查询meta主表
		BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByTenantIdAndBoId(tenantId, boId, null);
		// 根据boId查询返回表字段及对应属性
		List<BizFieldMeta> bList = bizFieldMetaDao.findBizFieldMetaListByBoId(boId);
		if (bizObjectMeta != null && bList != null && bList.size() > 0 && records != null && records.size() > 0) {
			// 更新租户对应增量版本
			BizCacheVersion bizCacheVersion = this.saveOrUpdateBizCacheVersion(tenantId, boId);
			StringBuffer keyFieldName = new StringBuffer();
			for (int i = 0; i < bList.size(); i++) {
				BizFieldMeta bizFieldMeta = bList.get(i);
				// 匹配是否是主键,插入的时候需要剔除掉
				if (bizObjectMeta.getKeyField().toLowerCase().equals(bizFieldMeta.getDbColumn().toLowerCase())) {
					bList.remove(i);
					keyFieldName.append(bizFieldMeta.getFieldName());
				}
			}
			for (BizRecord bizRecord : records) {
				List<Object> queryList = new ArrayList<Object>();
				StringBuffer sql = new StringBuffer();
				// 拼接SQL脚本和参数
				createInsertQuerySQL(bizObjectMeta, bList, bizRecord, sql, queryList);
				bizDao = new BizDao(sqlSessionFactory);
				// 执行
				Integer keyValue = bizDao.insertBySQL(sql.toString(), queryList);
				// 更新增量版本
				this.saveOrUpdateBizCacheRecordVersion(bizCacheVersion, bizObjectMeta.getKeyField(), keyValue, tenantId, boId,
						CommonContains.DELETE_FALSE);
			}
		}
		return records;
	}

	public List<BizRecord> updateBizObject(Integer tenantId, int boId, List<BizRecord> records) throws SQLException {
		// 查询meta主表
		BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByTenantIdAndBoId(tenantId, boId, null);
		// 根据boId查询返回表字段及对应属性
		List<BizFieldMeta> bList = bizFieldMetaDao.findBizFieldMetaListByBoId(boId);
		if (bizObjectMeta != null && bList != null && bList.size() > 0 && records != null && records.size() > 0) {
			// 更新租户对应增量版本
			BizCacheVersion bizCacheVersion = this.saveOrUpdateBizCacheVersion(tenantId, boId);
			StringBuffer keyFieldName = new StringBuffer();
			for (int i = 0; i < bList.size(); i++) {
				BizFieldMeta bizFieldMeta = bList.get(i);
				// 匹配是否是主键,更新的时候需要剔除掉
				if (bizObjectMeta.getKeyField().toLowerCase().equals(bizFieldMeta.getDbColumn().toLowerCase())) {
					bList.remove(i);
					keyFieldName.append(bizFieldMeta.getFieldName());
				}
			}
			for (BizRecord bizRecord : records) {
				StringBuffer sql = new StringBuffer();
				List<Object> queryList = new ArrayList<Object>();
				// 拼接SQL脚本和参数
				createUpdateQuerySQL(bizObjectMeta, bList, bizRecord, sql, queryList, keyFieldName);
				bizDao = new BizDao(sqlSessionFactory);
				// 执行
				bizDao.updateBySQL(sql.toString(), queryList);
				// 更新增量版本
				this.saveOrUpdateBizCacheRecordVersion(bizCacheVersion, bizObjectMeta.getKeyField(), bizRecord.getIntValue(keyFieldName.toString()),
						tenantId, boId, CommonContains.DELETE_FALSE);
			}
		}
		return records;
	}

	public List<BizRecord> deleteBizObject(Integer tenantId, int boId, List<BizRecord> records) throws SQLException {
		// 查询meta主表
		BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByTenantIdAndBoId(tenantId, boId, null);
		// 根据boId查询返回表字段及对应属性
		List<BizFieldMeta> bList = bizFieldMetaDao.findBizFieldMetaListByBoId(boId);
		if (bizObjectMeta != null && bList != null && bList.size() > 0 && records != null && records.size() > 0) {
			// 更新租户对应增量版本
			BizCacheVersion bizCacheVersion = this.saveOrUpdateBizCacheVersion(tenantId, boId);
			StringBuffer keyFieldName = new StringBuffer();
			for (int i = 0; i < bList.size(); i++) {
				BizFieldMeta bizFieldMeta = bList.get(i);
				// 匹配是否是主键,更新的时候需要剔除掉
				if (bizObjectMeta.getKeyField().toLowerCase().equals(bizFieldMeta.getDbColumn().toLowerCase())) {
					bList.remove(i);
					keyFieldName.append(bizFieldMeta.getFieldName());
				}
			}
			for (BizRecord bizRecord : records) {
				StringBuffer sql = new StringBuffer();
				List<Object> queryList = new ArrayList<Object>();
				// 拼接SQL脚本和参数
				createDeleteQuerySQL(bizObjectMeta, bList, bizRecord, sql, queryList, keyFieldName);
				bizDao = new BizDao(sqlSessionFactory);
				// 执行
				bizDao.deleteBySQL(sql.toString(), queryList);
				// 更新增量版本
				this.saveOrUpdateBizCacheRecordVersion(bizCacheVersion, bizObjectMeta.getKeyField(), bizRecord.getIntValue(keyFieldName.toString()),
						tenantId, boId, CommonContains.DELETE_TRUE);
			}
		}
		return records;
	}

	/**
	 * 
	 * 更新增量表操作(有则修改,无则增加).
	 *
	 * @param keyField
	 * @param keyValue
	 * @param tenantId
	 * @param boId
	 */
	private void saveOrUpdateBizCacheRecordVersion(BizCacheVersion bizCacheVersion, String keyField, Integer keyValue, Integer tenantId,
			Integer boId, Integer deleted) {
		// 查询对应boId下对应属性和字段是否有更新记录
		BizCacheRecordVersion bizCacheRecordVersion = bizCacheRecordVersionDao.findUniqueBizCacheRecordVersion(tenantId, keyField, keyValue, boId);
		if (bizCacheRecordVersion == null) {
			// 没有:构造对象并新增
			bizCacheRecordVersion = new BizCacheRecordVersion();
			bizCacheRecordVersion.setBoId(boId);
			bizCacheRecordVersion.setKeyField(keyField);
			bizCacheRecordVersion.setKeyValue(keyValue.toString());
			bizCacheRecordVersion.setTenantId(tenantId);
			bizCacheRecordVersion.setVersion(bizCacheVersion.getVersion());
			bizCacheRecordVersion.setDeleted(deleted);
			bizCacheRecordVersionDao.addBizCacheRecordVersion(bizCacheRecordVersion);
		} else {
			// 有:对相应对象的版本进行修改
			bizCacheRecordVersion.setVersion(bizCacheVersion.getVersion());
			bizCacheRecordVersion.setDeleted(deleted);
			bizCacheRecordVersionDao.updateBizCacheRecordVersion(bizCacheRecordVersion);
		}
	}

	/**
	 * 
	 * 更新增量表操作(有则修改,无则增加).
	 *
	 * @param tenantId
	 * @param boId
	 */
	private BizCacheVersion saveOrUpdateBizCacheVersion(Integer tenantId, Integer boId) {
		// 查询boId是否有更新记录
		BizCacheVersion bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, boId);
		if (bizCacheVersion == null) {
			// 没有:构造对象并新增
			bizCacheVersion = new BizCacheVersion();
			bizCacheVersion.setBoId(boId);
			bizCacheVersion.setTenantId(tenantId);
			bizCacheVersion.setVersion(1);
			bizCacheVersionDao.addBizCacheVersion(bizCacheVersion);
		} else {
			// 有:对相应对象版本号修改
			bizCacheVersion.setVersion(bizCacheVersion.getVersion() + 1);
			bizCacheVersionDao.updateBizCacheVersion(bizCacheVersion);
		}
		return bizCacheVersion;
	}

	private void createDeleteQuerySQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bList, BizRecord bizRecord, StringBuffer sql,
			List<Object> queryList, StringBuffer keyFieldName) {
		sql.append("DELETE FROM ");
		sql.append(bizObjectMeta.getDbtable());
		sql.append(" WHERE ");
		sql.append(bizObjectMeta.getKeyField() + " = ?");
		for (int i = 0; i < bList.size(); i++) {
			BizFieldMeta bizFieldMeta = bList.get(i);
			if (bizObjectMeta.getKeyField().toLowerCase().equals(bizFieldMeta.getDbColumn().toLowerCase())) {
				keyFieldName.append(bizFieldMeta.getFieldName());
			}
		}
		queryList.add(bizRecord.getValue(keyFieldName.toString()));

	}

	private void createSelectQuerySQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bList, StringBuffer sql, List<Object> queryList) {
		sql.append("SELECT ");
		for (int i = 0; i < bList.size(); i++) {
			BizFieldMeta bizFieldMeta = bList.get(i);
			if (!bizObjectMeta.getKeyField().toLowerCase().equals(bizFieldMeta.getDbColumn().toLowerCase())) {
				if (i != bList.size() - 1) {
					sql.append(bizFieldMeta.getDbColumn() + " as " + bizFieldMeta.getFieldName() + ",");
				} else {
					sql.append(bizFieldMeta.getDbColumn() + " as " + bizFieldMeta.getFieldName());
				}
			}
		}
		sql.append(" FROM ");
		sql.append(bizObjectMeta.getDbtable());
	}

	private void createInsertQuerySQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bList, BizRecord bizRecord, StringBuffer sql,
			List<Object> queryList) {
		sql.append("INSERT INTO ");
		sql.append(bizObjectMeta.getDbtable() + "(");
		for (int i = 0; i < bList.size(); i++) {
			BizFieldMeta bizFieldMeta = bList.get(i);
			if (i != bList.size() - 1) {
				sql.append(bizFieldMeta.getDbColumn() + ",");
			} else {
				sql.append(bizFieldMeta.getDbColumn());
			}
			queryList.add(bizRecord.getValue(bizFieldMeta.getFieldName()));
		}
		sql.append(")");
		sql.append(" VALUES(");
		for (int i = 0; i < queryList.size(); i++) {
			if (i != queryList.size() - 1) {
				sql.append("?,");
			} else {
				sql.append("?");
			}
		}
		sql.append(")");
	}

	private void createUpdateQuerySQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bList, BizRecord bizRecord, StringBuffer sql,
			List<Object> queryList, StringBuffer keyFieldName) {
		sql.append("UPDATE ");
		sql.append(bizObjectMeta.getDbtable());
		sql.append(" SET ");
		for (int i = 0; i < bList.size(); i++) {
			BizFieldMeta bizFieldMeta = bList.get(i);
			if (i != bList.size() - 1) {
				sql.append(bizFieldMeta.getDbColumn() + " = ?, ");
			} else {
				sql.append(bizFieldMeta.getDbColumn() + " = ?");
			}
			queryList.add(bizRecord.getValue(bizFieldMeta.getFieldName()));
		}
		sql.append(" WHERE ");
		sql.append(bizObjectMeta.getKeyField() + " = ?");
		queryList.add(bizRecord.getValue(keyFieldName.toString()));
	}

}
