/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport;

import java.io.InputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.CSVUtil;
import com.chenlai.cloud.paas.common.util.ExcelUtil;

/**
 * 订单导入service 实现类
 *
 * @author abin.ge
 */
@Service("orderimportdataservice")
public class OrderImportDataServiceImpl implements IOrderImportDataService {

	@Autowired
	private IOrderImportDataDao orderImportDataDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<DynamicEntity> importStockOutOrder(InputStream in, String fileName, Integer tenantId, Integer importId, String boCode,
			String keyBoCode) throws Exception {
		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		// 得到导入文件中的数据
		List<Map<String, Object>> fileData = new ArrayList<Map<String, Object>>();
		if (StringUtils.isEmpty(fileName)) {
			return result;
		} else {
			String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
			if ("csv".equals(fileType.toLowerCase())) {
				fileData = CSVUtil.importCSVFile(in, "GBK");
			} else {
				fileData = ExcelUtil.importExcel(in);
			}
		}

		// 取出模版表的数据
		List<IDynamicEntity> importTemplates = orderImportDataDao.findImportTemplate(tenantId, importId);
		// 判断导入的文件表头是否跟模版一致
		Map<String, Object> headerColumn = new HashMap<String, Object>();
		for (int i = 0, len = importTemplates.size(); i < len; i++) {
			Map<String, Object> entity = importTemplates.get(i);
			headerColumn.put(entity.get("fieldCode").toString(), entity.get("importHeader"));
		}
		DynamicEntity entity = null;
		// 用来判断用户导入的文件的表头是否跟设置的模版一致
		Collection<Object> headerColumnSet = headerColumn.values();
		Iterator<Object> its = headerColumnSet.iterator();
		StringBuilder errMsg = new StringBuilder();
		// 导入的文件多表头
		if (!fileData.isEmpty()) {
			for (String key : fileData.get(0).keySet()) {
				if (!headerColumn.containsValue(key)) {
					errMsg.append("导入的文件多了(" + key + ")列，请在文件中删除此列。\n");
				}
			}
		} else {
			errMsg.append("请不要导入空内容的文件！");
			entity = new DynamicEntity();
			entity.setValue("errorCode", "d5000");// 回填错误信息
			entity.setValue("colErrMsg", MessageHelper.getMessage("d5000", new String[] { errMsg.toString() }));// 回填错误信息
			result.add(entity);
			return result;
		}
		// 导入的文件少表头或者错误
		while (its.hasNext()) { // 循环不为空的集合的列
			String key = (String) its.next();
			if (!fileData.get(0).keySet().contains(key)) {
				errMsg.append("导入的文件表头缺少(" + key + ")列，请更改文件。\n");
			}
		}

		/**
		 * 判断是否有必填列
		 */
		// 得到不能为空的列的Map key为db字段名，value显示的名字。
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		paramsMap.put("boCode", boCode);
		List<IDynamicEntity> bizfieldMetas = findBizfieldMetaList(paramsMap);
		Map<String, Object> notEmptyColumn = new HashMap<String, Object>();
		Map<String, Object> entityMap = null;
		for (int i = 0, len = bizfieldMetas.size(); i < len; i++) {
			entityMap = bizfieldMetas.get(i);
			Object required = entityMap.get("required");
			if (required != null && new Boolean(required.toString())) {
				notEmptyColumn.put(entityMap.get("fieldCode").toString(), entityMap.get("fieldName"));
			}
		}

		// 获得主键字符
		List<String> PrimaryKeys = new ArrayList<String>();
		Map<String, Object> keyParamsMap = new HashMap<String, Object>();
		keyParamsMap.put("boCode", keyBoCode);
		List<IDynamicEntity> bizObjectMetas = dynamicEntityService.find(tenantId, "bo_bizobjectmeta", keyParamsMap);
		if (bizObjectMetas != null && bizObjectMetas.size() > 0) {
			Object keyFieldObj = bizObjectMetas.get(0).get("keyField");
			if (keyFieldObj != null) {
				String[] PrimaryKeysStr = new String[] {};
				PrimaryKeysStr = keyFieldObj.toString().split(",");
				for (int i = 0, count = PrimaryKeysStr.length; i < count; i++) {
					if (!"tenantId".equals(PrimaryKeysStr[i])) {
						PrimaryKeys.add(PrimaryKeysStr[i]);
					}
				}
			}
		}

		// 获得模版中的所有字段
		List<String> templateColumn = new ArrayList<String>();
		for (int j = 0, size2 = importTemplates.size(); j < size2; j++) {
			Map<String, Object> importTemplate = importTemplates.get(j);
			String importHeader = null;
			if (importTemplate.get("fieldCode") != null) {
				importHeader = importTemplate.get("fieldCode").toString();
			}
			templateColumn.add(importHeader);
		}

		Set<String> notEmptyColumnSet = notEmptyColumn.keySet();
		Iterator<String> it = notEmptyColumnSet.iterator();
		while (it.hasNext()) { // 循环不为空的集合的列
			String key = it.next();
			if (!templateColumn.contains(key)) { // 如果模版中不包括对应的非空字段，则记录后提示用户
				errMsg.append("缺少(" + notEmptyColumn.get(key) + ")列，请在模版中匹配此列。\n");
			}
		}
		if (StringUtils.isNotEmpty(errMsg.toString())) { // 不为空，说明缺少列，直接返回
			entity = new DynamicEntity();
			// 列名称不正确
			entity.setValue("errorCode", "d5000");// 回填错误信息
			entity.setValue("colErrMsg", MessageHelper.getMessage("d5000", new String[] { errMsg.toString() }));// 回填错误信息
			result.add(entity);
			return result;
		}

		Map<String, Object> rowData = null;
		Map<String, Object> idMap = null;
		// 将导入的数据和模版表进行比对，让headName与fieldName关联起来
		for (int i = 0, size = fileData.size(); i < size; i++) {
			entity = new DynamicEntity();
			rowData = fileData.get(i);
			// 获得主键验证条件
			Map<String, Object> pKeyRepeatParameMap = new HashMap<String, Object>();
			if (PrimaryKeys != null && PrimaryKeys.size() > 0) {
				for (int pi = 0, count = PrimaryKeys.size(); pi < count; pi++) {
					// importTemplates
					String importHeader = null;
					String pkey = PrimaryKeys.get(pi);
					for (int imi = 0, imcount = importTemplates.size(); imi < imcount; imi++) {
						Map<String, Object> importTemplate = importTemplates.get(imi);

						String fieldCodeString = (String) importTemplate.get("fieldCode");

						if (fieldCodeString != null && fieldCodeString.equals(pkey) && !"tenantId".equals(pkey)) {
							importHeader = (String) importTemplate.get("importHeader");
							break;
						}

					}
					Object parObject = rowData.get(importHeader);
					pKeyRepeatParameMap.put(pkey, parObject);
				}
			}
			// 验证逻辑
			idMap = new HashMap<String, Object>();
			for (int j = 0, size2 = importTemplates.size(); j < size2; j++) {
				Map<String, Object> orderImportSet = importTemplates.get(j);
				Object importHeader = orderImportSet.get("importHeader");
				if (rowData.containsKey(importHeader)) {
					String fieldCode = orderImportSet.get("fieldCode").toString();

					String validataMsg = validata(tenantId, fieldCode, importHeader.toString(), rowData.get(importHeader), idMap, notEmptyColumnSet,
							boCode, PrimaryKeys, pKeyRepeatParameMap, keyBoCode);
					Object cellData = rowData.get(importHeader);
					if (StringUtils.isNotEmpty(validataMsg)) {
						errMsg.append(validataMsg);
						cellData = "<font color='red'>" + validataMsg + "</font>";
					}
					try {
						entity.setValue(fieldCode, cellData);
					} catch (Exception e) {
						entity.setValue(fieldCode, cellData);
					}
				}
			}
			if (StringUtils.isNotEmpty(errMsg.toString())) {
				entity.setValue("errorMessage", "<font color='red'>" + StringUtils.removeEnd(errMsg.toString(), ",") + "</font>");
			}
			entity.setValue("idMap", idMap);

			result.add(entity);
			errMsg = new StringBuilder();
		}

		return result;
	}

	/**
	 * 用于校验导入的数据是否合法
	 * 
	 * @param data 校验的数据
	 * @param PrimaryKeys 主键或者联合主键
	 * @param pKeyRepeatParameMap 验证主键是否重复的条件
	 * @param keyBoCode 用于主键验证的bocode
	 * @param fieldName 校验的字段
	 * 
	 * @throws SQLException
	 */
	private String validata(Integer tenantId, String fieldCode, String importHeader, Object data, Map<String, Object> idMap,
			Set<String> notEmptyColumnSet, String boCode, List<String> PrimaryKeys, Map<String, Object> pKeyRepeatParameMap, String keyBoCode)
			throws SQLException {
		StringBuilder errMsg = new StringBuilder();

		// 校验非空字段
		if (notEmptyColumnSet.contains(fieldCode) && (data == null || StringUtils.isEmpty(data.toString()))) {
			errMsg.append(importHeader).append("不能为空,");
		}

		// 校验订单号是否唯一性
		if (PrimaryKeys.contains(fieldCode)) {
			List<IDynamicEntity> dataEntitys = dynamicEntityService.find(tenantId, keyBoCode, pKeyRepeatParameMap);
			if (dataEntitys != null && dataEntitys.size() > 0) {
				errMsg.append(importHeader).append(data).append("已存在,");
			}
		}

		// 校验业务字段合法性
		List<String> validataFieldList = orderImportDataDao.findValidataFieldList(tenantId, boCode);
		if (validataFieldList.contains(fieldCode)) {// 如果待验证字段中，包括当前传入的字段，则进行校验
			if (data != null && StringUtils.isNotEmpty(data.toString())) { // 字段不为空，才进行校验
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("fieldCode", fieldCode);
				params.put("tenantId", tenantId);
				params.put("boCode", boCode);
				Map<String, String> tableInfo = orderImportDataDao.findTableInfo(params);
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				paramsMap.put(tableInfo.get("nameField"), data.toString());
				List<IDynamicEntity> validateList = dynamicEntityService.find(tenantId, tableInfo.get("boCode"), paramsMap);
				if (CollectionUtils.isNotEmpty(validateList)) {
					idMap.put(fieldCode, validateList.get(0).get(tableInfo.get("keyField")));// 有记录，就将对应的id值存放到map中，方便保存的时候做替换操作
				} else {
					errMsg.append(fieldCode).append("不合法,");// 说明没有对应的记录，添加错误信息
				}
			}
		}
		return errMsg.toString();
	}

	@Override
	public List<IDynamicEntity> findBizfieldMetaList(Map<String, Object> params) {
		return orderImportDataDao.findBizfieldMetaList(params);
	}

}
