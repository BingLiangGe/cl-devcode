package com.chenlai.cloud.paas.bizlog;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONArray;
import com.chenlai.cloud.paas.bizlog.entity.BizLog;
import com.chenlai.cloud.paas.bizlog.entity.BizLogDetail;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;

@Service("bizLogService")
public class BizLogServiceImpl implements IBizLogService {

	@Autowired
	private IBizLogDao bizLogDao;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	private static Logger logger = LoggerFactory.getLogger(BizLogServiceImpl.class);

	// 日期格式
	private static final String FORMATER_DATE = "yyyy-MM-dd HH:mm:ss";

	// 数据状态字段名称
	private static final String VALUE_RS_NAME = "rs";

	/**
	 * 模拟获取旧值
	 * 
	 * @param tenantId 租户ID
	 * @param boCode 对象编码
	 * @param bizObjectMeta 业务对象
	 * @param values 批量修改后的值列表
	 * @return
	 */
	@Override
	public List<Map<String, Object>> getOldValues(Integer tenantId, String boCode, BizObjectMeta bizObjectMeta,
			List<? extends Map<String, Object>> values) {
		String keyFields = bizObjectMeta.getKeyField();
		List<Map<String, Object>> oldValues = new ArrayList<>();
		// 主键值
		List<Object> keyValues = new ArrayList<>();
		Object keyValue = null;
		// 旧值
		Map<String, Object> oldValue = null;
		for (Map<String, Object> value : values) {
			for (String keyField : keyFields.split(",")) {
				keyValue = value.get(keyField);
				keyValues.add(keyValue);
			}
			// 如果主键值为空
			if (keyValues.isEmpty()) {
				continue;
			}
			// 获取旧值
			oldValue = getOldValue(tenantId, boCode, bizObjectMeta, keyValues);
			if (oldValue != null) {
				oldValues.add(oldValue);
			} else {
				oldValues.add(new HashMap<String, Object>()); // 加入空值，这样新值和旧值就可以按顺序一一对应，不用嵌套两个循环
			}
			keyValues.clear();
		}
		return oldValues;
	}

	/**
	 * 模拟获取对象
	 * 
	 * @param tenantId 租户ID
	 * @param boCode 对象编码
	 * @return
	 */
	@Override
	public BizObjectMeta getBizObjectMeta(Integer tenantId, String boCode) {
		return bizObjectMetaService.find(tenantId, boCode);

	}

	/**
	 * 模拟获取旧值
	 * 
	 * @param tenantId
	 * @param boCode
	 * @param bizObjectMeta
	 * @param keyValues
	 * @return
	 */
	private Map<String, Object> getOldValue(Integer tenantId, String boCode, BizObjectMeta bizObjectMeta, List<Object> keyValues) {
		return getOldValue(tenantId, boCode, bizObjectMeta, bizObjectMeta.getKeyField(), keyValues);
	}

	/**
	 * 模拟获取旧值
	 * 
	 * @param tenantId 租户ID
	 * @param boCode 业务对象名称
	 * @param bizObjectMeta 业务对象信息
	 * @param filedKey 主键属性名称
	 * @param keyValues 字段值
	 * @return
	 */
	private Map<String, Object> getOldValue(Integer tenantId, String boCode, BizObjectMeta bizObjectMeta, String keyField, List<Object> keyValues) {
		// 表的名称，拼接上库前缀名称 add by terry 2015-8-18
		StringBuffer tableName = new StringBuffer();
		if (bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
			tableName.append(bizObjectMeta.getDbschema()).append(".");
		}
		tableName.append(bizObjectMeta.getDbtable());

		return bizLogDao.findObjectValue(boCode, tenantId, tableName.toString(), Arrays.asList(keyField.toLowerCase().split(",")), keyValues);
	}

	/**
	 * 保存
	 *
	 * @param bizLog
	 */
	@Override
	public BizLog saveBizLog(BizLog bizLog) {
		// 添加产品代码
		BizObjectMeta bizObjectMeta = bizObjectMetaService.find(bizLog.getTenantId(), bizLog.getBoCode());
		if (bizObjectMeta != null) {
			bizLog.setProductCode(bizObjectMeta.getProductCode());
		}

		// 保存日志
		bizLogDao.saveBizLog(bizLog);

		// 保存日志明细
		for (BizLogDetail bizLogDetail : bizLog.getBizlogdetailList()) {
			bizLogDetail.setLogId(bizLog.getLogId());
			bizLogDao.saveBizLogDetail(bizLogDetail);
		}

		return bizLog;
	}

	@Override
	public List<IDynamicEntity> findBizLog(Map<String, Object> map) throws SQLException {

		return bizLogDao.findBizLog(map);
	}

	@Override
	public boolean deleteBizLog(Integer logId, Integer tenantId) throws SQLException {

		boolean isDeleteOk = false;
		bizLogDao.deleteBizLog(logId, tenantId);
		bizLogDao.deleteBizLogDetail(logId, tenantId);
		isDeleteOk = true;
		return isDeleteOk;
	}

	@Override
	public List<IDynamicEntity> findBizLogDetail(Integer logId, Integer tenantId, Date operateTime, String boCode) {
		List<IDynamicEntity> bizLogList = bizLogDao.findBizLogDetail(logId, tenantId, operateTime, boCode);
		if (bizLogList == null || bizLogList.isEmpty()) {
			return bizLogList;
		}

		// 查询当前业务对象所有的属性
		List<BizFieldMeta> list = bizFieldMetaService.find(tenantId, boCode, 0);
		if (list == null || list.isEmpty()) {
			return bizLogList;
		}

		// 业务属性编码
		String fieldCode = null;
		boolean find = false;
		for (IDynamicEntity entity : bizLogList) {
			fieldCode = (String) entity.get("fieldCode");
			find = false;
			for (BizFieldMeta meta : list) {
				if (fieldCode.equals(meta.getFieldCode())) {
					entity.setValue("fieldName", meta.getFieldName());
					find = true;
					break;
				}
			}

			if (!find) {
				entity.setValue("fieldName", fieldCode);
			}
		}

		return bizLogList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Map<String, Object>> bizLogBefore(Object value, Integer tenantId, String boCode) {
		List<Map<String, Object>> values = new ArrayList<>();
		Map<String, Object> valueMap = null;
		if (!(value instanceof Map)) {
			try {
				// valueMap = propBean.describe(value);
			} catch (Exception e) {
				logger.error(e.getMessage() == null ? "" : e.getMessage());
			}
		} else {
			valueMap = (Map<String, Object>) value;
		}
		values.add(valueMap);
		return bizLogBefore(values, tenantId, boCode);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Map<String, Object>> bizLogBefore(List<? extends Object> values, Integer tenantId, String boCode) {

		List<Map<String, Object>> valueMaps = new ArrayList<>();
		Object valueObject = values.get(0);
		// 非Map对象
		if (!(valueObject instanceof Map)) {
			Map<String, Object> valueMap = null;
			try {
				for (Object object : values) {

					// valueMap = propBean.describe(object);
					valueMaps.add(valueMap);
				}
			} catch (Exception e) {
				logger.error(e.getMessage() == null ? "" : e.getMessage());
			}

		} else {
			valueMaps.addAll((List<Map<String, Object>>) values);
		}
		return getValue(valueMaps, tenantId, boCode);
	}

	@Override
	public void bizLogAfter(List<Map<String, Object>> oldValues, Object values, Integer tenantId, String boCode, Integer operatorId, String operator,
			BizLogAction action) {

		bizLogAfter(oldValues, values, tenantId, boCode, operatorId, operator, action, null);
	}

	@SuppressWarnings("unchecked")
	@Override
	public void bizLogAfter(List<Map<String, Object>> oldValues, Object values, Integer tenantId, String boCode, Integer operatorId, String operator,
			BizLogAction action, List<String> excludeFileNames) {
		List<Map<String, Object>> valuesList = new ArrayList<>();
		Map<String, Object> valueMap = null;
		if (!(values instanceof Map)) {
			try {
				// valueMap = propBean.describe(values);
			} catch (Exception e) {
				logger.error(e.getMessage() == null ? "" : e.getMessage());
			}
		} else {
			valueMap = (Map<String, Object>) values;
		}
		valuesList.add(valueMap);
		bizLogAfter(oldValues, valuesList, tenantId, boCode, operatorId, operator, action, excludeFileNames);

	}

	@Override
	public void bizLogAfter(List<Map<String, Object>> oldValues, List<? extends Object> values, Integer tenantId, String boCode, Integer operatorId,
			String operator, BizLogAction action) {

		bizLogAfter(oldValues, values, tenantId, boCode, operatorId, operator, action, null);

	}

	@SuppressWarnings("unchecked")
	@Override
	public void bizLogAfter(List<Map<String, Object>> oldValues, List<? extends Object> values, Integer tenantId, String boCode, Integer operatorId,
			String operator, BizLogAction action, List<String> excludeFileNames) {
		List<Map<String, Object>> valueMaps = new ArrayList<>();
		Object valueObject = values.get(0);
		// 非Map对象
		if (!(valueObject instanceof Map)) {
			Map<String, Object> valueMap = null;
			try {
				for (Object object : values) {

					// valueMap = propBean.describe(object);
					valueMaps.add(valueMap);
				}
			} catch (Exception e) {
				logger.error(e.getMessage() == null ? "" : e.getMessage());
			}

		} else {
			valueMaps.addAll((List<Map<String, Object>>) values);
		}
		saveValue(oldValues, valueMaps, tenantId, boCode, operatorId, operator, action, excludeFileNames);

	}

	private List<Map<String, Object>> getValue(List<Map<String, Object>> valueMaps, Integer tenantId, String boCode) {
		List<Map<String, Object>> oldValues = null;
		try {
			// 获取业务对象
			BizObjectMeta bizObjectMeta = getBizObjectMeta(tenantId, boCode);
			// 查询旧值
			oldValues = getOldValues(tenantId, boCode, bizObjectMeta, valueMaps);
		} catch (Exception e) {
			// 主流程错误，则返回失败
			logger.error(e.getMessage() == null ? "" : e.getMessage());
		}

		return oldValues;

	}

	private void saveValue(List<Map<String, Object>> oldValues, List<Map<String, Object>> values, Integer tenantId, String boCode,
			Integer operatorId, String operator, BizLogAction action, List<String> excludeFileNames) {

		Date operateTime = new Date();
		BizObjectMeta bizObjectMeta = getBizObjectMeta(tenantId, boCode);

		BizLog bizLog = null;
		List<BizLogDetail> bizlogdetailList = new ArrayList<>();
		BizLogDetail bizLogDetail = null;

		Map<String, Object> newValue = null;
		Object newFileValue = null;
		Map<String, Object> oldValue = null;
		Object oldFileValue = null;
		Set<String> updateKeys = null;
		String keyValues = null;
		Object reObject = null;
		String rs = "";
		try {
			for (int i = 0; i < values.size(); i++) {
				newValue = values.get(i);
				oldValue = oldValues.get(i);
				// 如果没有旧值
				if (oldValue.isEmpty()) {
					continue;
				}
				reObject = newValue.get(VALUE_RS_NAME);
				rs = reObject == null ? "" : reObject.toString();
				if (action == BizLogAction.DELETE) {
					saveDeleteLog(newValue, oldValue, operateTime, tenantId, boCode, operatorId, operator, bizObjectMeta, excludeFileNames);
				}
				if (action == BizLogAction.ALL && !StringUtils.isBlank(rs) && rs.startsWith("d")) {
					// 保存删除日志
					saveDeleteLog(newValue, oldValue, operateTime, tenantId, boCode, operatorId, operator, bizObjectMeta, excludeFileNames);
				}
				// 保存修改日志
				if ((action == BizLogAction.UPDATE) || (action == BizLogAction.ALL && !StringUtils.isBlank(rs) && rs.startsWith("u"))) {

					updateKeys = newValue.keySet();
					if (updateKeys.isEmpty()) {
						continue;
					}
					for (String key : updateKeys) {
						if (excludeFileNames != null && !excludeFileNames.isEmpty() && excludeFileNames.contains(key)) {
							continue;
						}
						newFileValue = newValue.get(key);
						if (newFileValue == null) {
							continue;
						}
						// 数据库查出来的字段名称都是小写
						oldFileValue = oldValue.get(key.toLowerCase());
						// 非表对象的字段
						if (oldFileValue == null) {
							continue;
						}
						// 是否有修改
						boolean isEquals = false;
						if (oldFileValue instanceof Date) {
							try {
								isEquals = DateUtils.isSameDay((Date) newFileValue, (Date) oldFileValue);
							} catch (Exception e) {
								try {
									isEquals = DateUtils.isSameDay(DateUtil.parseISODate(newFileValue.toString()), (Date) oldFileValue);
								} catch (Exception de) { // 其他未知日期格式
									logger.error(de.getMessage() == null ? "" : de.getMessage());
									isEquals = true;
								}
							}
						} else if (oldFileValue instanceof Number) { // 数字类型
							String newFileValueStr = newFileValue.toString();
							String oldFileValueStr = oldFileValue.toString();
							if (newFileValueStr.indexOf(".") != -1) { // double类型
								if (oldFileValueStr.indexOf(".") != -1) {// double类型
									isEquals = (Double.parseDouble(newFileValue.toString()) - Double.parseDouble(oldFileValue.toString()) == 0);
								} else {
									isEquals = (Double.parseDouble(newFileValue.toString()) - Integer.parseInt(oldFileValue.toString()) == 0);
								}
							} else { // int类型
								if (oldFileValueStr.indexOf(".") != -1) {
									isEquals = (Integer.parseInt(newFileValue.toString()) - Double.parseDouble(oldFileValue.toString()) == 0);
								} else {
									isEquals = (Integer.parseInt(newFileValue.toString()) - Integer.parseInt(oldFileValue.toString()) == 0);
								}
							}
						} else if (newFileValue instanceof JSONArray) {
							String newvalue = new String();

							// if (((JSONArray) newFileValue).size() > 0) {
							// for (int j = 0; j < ((JSONArray) newFileValue).size(); j++) {
							// newvalue += (JSONArray) newFileValue[j];
							// }
							// }
							JSONArray a = (JSONArray) newFileValue;
							for (Object object : a) {
								newvalue += object + ",";
							}
							if (newvalue != null && newvalue.contains(",")) {
								newvalue = newvalue.substring(0, newvalue.length() - 1);
							}
							isEquals = newvalue.equals(oldFileValue.toString());
							// isEquals = Arrays.equals((long[]) oldFileValue, (long[]) oldFileValue);
						} else {
							isEquals = newFileValue.toString().equals(oldFileValue.toString());
						}
						if (!isEquals) {
							bizLogDetail = new BizLogDetail();
							bizLogDetail.setTenantId(tenantId);
							bizLogDetail.setFieldCode(key);
							if (newFileValue instanceof Date) { // 统一日期格式，否则页面和数据库读取出来的格式不一样
								bizLogDetail.setFieldValue(formatDate((Date) newFileValue));
								bizLogDetail.setOldValue(formatDate((Date) oldFileValue));
							} else {
								bizLogDetail.setFieldValue(newFileValue.toString());
								bizLogDetail.setOldValue(oldFileValue.toString());
							}

							bizlogdetailList.add(bizLogDetail);
						}
					}
					if (!bizlogdetailList.isEmpty()) {
						bizLog = new BizLog();
						bizLog.setAction(BizLog.ACTION_UPDATE);
						bizLog.setBizlogdetailList(bizlogdetailList);
						bizLog.setBoCode(boCode);
						bizLog.setTenantId(tenantId);
						bizLog.setKeyField(bizObjectMeta.getKeyField());
						keyValues = "";
						for (String keyField : bizObjectMeta.getKeyField().split(",")) {
							if (!keyValues.equals("")) {
								keyValues += ",";
							}
							keyValues += newValue.get(keyField).toString();
						}
						bizLog.setKeyValue(keyValues);
						bizLog.setOperatorId(operatorId);
						bizLog.setOperator(operator);
						bizLog.setOperateTime(operateTime);
						saveBizLog(bizLog);
						// 清空
						bizlogdetailList.clear();
					}
				}
			}
		} catch (Exception e) {
			logger.error(e.getMessage() == null ? "" : e.getMessage());
		}
	}

	private void saveDeleteLog(Map<String, Object> newValue, Map<String, Object> oldValue, Date operateTime, Integer tenantId, String boCode,
			Integer operatorId, String operator, BizObjectMeta bizObjectMeta, List<String> excludeFileNames) {
		if (oldValue.isEmpty()) {
			return;
		}

		// 记录日志
		BizLog bizLog = new BizLog();
		bizLog.setAction(BizLog.ACTION_DELETE);
		bizLog.setBoCode(boCode);
		bizLog.setTenantId(tenantId);
		bizLog.setOperatorId(operatorId);
		bizLog.setOperator(operator);
		bizLog.setOperateTime(operateTime);
		List<BizLogDetail> bizlogdetailList = new ArrayList<>();
		bizLog.setBizlogdetailList(bizlogdetailList);
		// 获取业务对象
		bizLog.setKeyField(bizObjectMeta.getKeyField());
		String keyValues = "";
		for (String keyField : bizObjectMeta.getKeyField().split(",")) {
			if (!keyValues.equals("")) {
				keyValues += ",";
			}
			keyValues += newValue.get(keyField).toString();
		}
		bizLog.setKeyValue(keyValues);

		Set<String> Keys = newValue.keySet();
		if (Keys.isEmpty()) {
			return;
		}
		BizLogDetail bizLogDetail = null;
		Object oldFileValue = null;
		for (String key : Keys) {
			if (excludeFileNames != null && !excludeFileNames.isEmpty() && excludeFileNames.contains(key)) {
				continue;
			}
			oldFileValue = oldValue.get(key.toLowerCase());
			// 非表对象的字段
			if (oldFileValue == null) {
				continue;
			}
			if (oldFileValue != null && !"".equals(oldFileValue)) {

				bizLogDetail = new BizLogDetail();
				bizLogDetail.setTenantId(tenantId);
				bizLogDetail.setFieldCode(key);

				if (oldFileValue instanceof Date) { // 日期
					bizLogDetail.setFieldValue(formatDate((Date) oldFileValue));
				} else {
					bizLogDetail.setFieldValue(oldFileValue.toString());
				}
				bizlogdetailList.add(bizLogDetail);

			}
		}
		saveBizLog(bizLog);
		// 清空
	}

	/**
	 * 格式化日期
	 *
	 * @param date
	 * @return
	 */
	private String formatDate(Date date) {
		SimpleDateFormat formater = new SimpleDateFormat(FORMATER_DATE);
		return formater.format(date);
	}

}
