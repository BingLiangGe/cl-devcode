/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport.service.impl;

import java.io.InputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.CSVUtil;
import com.chenlai.cloud.paas.common.util.ExcelUtil;
import com.chenlai.cloud.paas.orderimport.IImportCacheService;
import com.chenlai.cloud.paas.orderimport.IOrderImportDataService;
import com.chenlai.cloud.paas.orderimport.dao.IImportDao;

/**
 * 订单导入service 实现类
 *
 * @author abin.ge
 */
@Service("orderimportdataservice")
public class OrderImportDataServiceImpl implements IOrderImportDataService {

	@Autowired
	private IImportDao orderImportDataDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IImportCacheService importCacheService;

	@SuppressWarnings("unchecked")
	@Override
	public List<DynamicEntity> importStockOutOrder(List<String> excelHeader, List<Map<String, Object>> dataMap, Integer tenantId, Integer importId,
			String boCode) throws Exception {
		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		if (dataMap == null || dataMap.size() == 0) {
			return result;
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
		if (!dataMap.isEmpty()) {
			for (String key : excelHeader) {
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
			if (!excelHeader.contains(key)) {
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
		// 6.查询模板的lookup字段的数据集
		List<Map<String, Object>> lookupdataList = importCacheService.findAllLookupData(tenantId, boCode);
		Map<String, Object> resultMap = lookupdataList.get(0);
		List<String> lookupFieldCodes = (List<String>) resultMap.get("lookupFieldCodes");
		Map<String, Object> lookupDataMap = (Map<String, Object>) resultMap.get("lookupDataMap");

		Map<String, Object> rowData = null;
		Map<String, Object> idMap = null;
		// 将导入的数据和模版表进行比对，让headName与fieldName关联起来
		for (int i = 0, size = dataMap.size(); i < size; i++) {
			entity = new DynamicEntity();
			rowData = dataMap.get(i);
			// 验证逻辑
			idMap = new HashMap<String, Object>();
			for (int j = 0, size2 = importTemplates.size(); j < size2; j++) {
				Map<String, Object> orderImportSet = importTemplates.get(j);
				Object importHeader = orderImportSet.get("importHeader");
				if (rowData.containsKey(importHeader)) {
					String fieldCode = orderImportSet.get("fieldCode").toString();

					String validataMsg = validata(tenantId, fieldCode, importHeader.toString(), rowData.get(importHeader), idMap, notEmptyColumnSet,
							boCode, lookupDataMap, lookupFieldCodes);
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
	 * @param lookupDataMap lookup数据集
	 * @param lookupFieldCodes TODO
	 * @param pKeyRepeatParameMap 验证主键是否重复的条件
	 * @param fieldName 校验的字段
	 * 
	 * @throws SQLException
	 */
	@SuppressWarnings("unchecked")
	private String validata(Integer tenantId, String fieldCode, String importHeader, Object data, Map<String, Object> idMap,
			Set<String> notEmptyColumnSet, String boCode, Map<String, Object> lookupDataMap, List<String> lookupFieldCodes) {
		StringBuilder errMsg = new StringBuilder();

		// 校验非空字段
		if (notEmptyColumnSet.contains(fieldCode) && (data == null || StringUtils.isEmpty(data.toString()))) {
			errMsg.append(importHeader).append("不能为空,");
		}

		// 校验业务字段合法性 并且 字段不为空，才进行校验
		if (lookupFieldCodes.contains(fieldCode) && data != null && StringUtils.isNotEmpty(data.toString())) {
			// 1. 获得该字段对应的lookup数据集信息，包括keyfield、namefield和data
			Map<String, Object> lookupMap = (Map<String, Object>) lookupDataMap.get(fieldCode);
			if (MapUtils.isNotEmpty(lookupMap)) {
				// 2. 获得该字段对应的lookup数据
				List<IDynamicEntity> lookupData = (List<IDynamicEntity>) lookupMap.get("data");
				// 主键字段
				String keyField = (String) lookupMap.get("keyField");
				// 名称字段。通过名称查找到主键
				String nameField = (String) lookupMap.get("nameField");
				if (CollectionUtils.isNotEmpty(lookupData)) {

					// 3. 查询到该字段内容对应的lookup数据集主键
					Object keyFieldValue = null;
					for (int i = 0, count = lookupData.size(); i < count; i++) {
						IDynamicEntity lookupDataItem = lookupData.get(i);
						if (lookupDataItem == null || !data.equals(lookupDataItem.get(nameField))) {
							continue;
						}
						keyFieldValue = lookupDataItem.get(keyField);
					}
					// 4. 将主键值记录下来，或者提示用户，该字段内容填写错误，没有对应的主键
					if (keyFieldValue != null) {
						idMap.put(fieldCode, keyFieldValue);// 有记录，就将对应的id值存放到map中，方便保存的时候做替换操作
					} else {
						errMsg.append(importHeader).append("输入有误");// 说明没有对应的记录，添加错误信息
					}
				}
			}
		}
		return errMsg.toString();
	}

	@Override
	public List<IDynamicEntity> findBizfieldMetaList(Map<String, Object> params) {
		List<IDynamicEntity> list = orderImportDataDao.findBizfieldMetaList(params);
		if (list == null || list.isEmpty()) {
			params.put("tenantId", 0);
			list = orderImportDataDao.findBizfieldMetaList(params);
		}

		return list;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public List<DynamicEntity> importSignBill(InputStream inputStream, String fileName, Integer tenantId, Integer importId, String boCode,
			String keyBoCode) throws Exception {
		// 签收数据列表
		List<DynamicEntity> signBillDataList = new ArrayList<DynamicEntity>();
		// 1. 得到导入文件中的数据
		List<Map<String, Object>> excelData = new ArrayList<Map<String, Object>>();
		if (StringUtils.isEmpty(fileName)) {
			return signBillDataList;
		} else {
			String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
			if ("csv".equals(fileType.toLowerCase())) {
				excelData = CSVUtil.importCSVFile(inputStream, "GBK");
			} else {
				excelData = ExcelUtil.importExcel(inputStream);
			}
		}
		// 2. 设置导入字段map
		Map<String, String> fieldMap = new HashMap<String, String>();
		fieldMap.put("orderNo", "订单编号");
		fieldMap.put("signName", "签收人");
		fieldMap.put("signExplanationId", "签收说明");
		fieldMap.put("comments", "备注");

		// 3. 判断导入文件中的数据列是否正确
		if (!excelData.isEmpty()) {
			DynamicEntity entity;
			// a. 模板中的列
			List<String> columnList = new ArrayList<String>();
			// a. 遍历导入模板中的字段
			Iterator iterator = fieldMap.entrySet().iterator();
			while (iterator.hasNext()) {
				Map.Entry entry = (Map.Entry) iterator.next();
				String value = (String) entry.getValue();
				columnList.add(value);
			}

			// b. excel中的列
			List<String> excelColumnList = new ArrayList<String>();
			Map<String, Object> excelItem = excelData.get(0);
			// b. 遍历excel第一行数据，得到列名
			Iterator excelIterator = excelItem.entrySet().iterator();
			while (excelIterator.hasNext()) {
				Map.Entry entry = (Map.Entry) excelIterator.next();
				String key = (String) entry.getKey();
				excelColumnList.add(key);
			}

			// c. 先判断列的个数是否相同
			if (columnList.size() != excelColumnList.size()) {
				entity = new DynamicEntity();
				// 列名称不正确
				entity.setValue("errorMessage", "导入文件中列总数不正确。应该为4列，分别是“订单编号”，“签收人”,“签收说明”,“备注”。");// 回填错误信息
				signBillDataList.add(entity);
				return signBillDataList;
			}
			// d. 判断每个列的列名
			StringBuilder errorStrBuilder = new StringBuilder();
			for (int i = 0, count = excelColumnList.size(); i < count; i++) {
				String excelColumn = excelColumnList.get(i);
				if (!columnList.contains(excelColumn)) {
					errorStrBuilder.append(excelColumn).append(",");
				}
			}
			// 如果有错误，就抛出异常
			if (errorStrBuilder.length() > 0) {
				errorStrBuilder.append("不是导入模板中的列。正确的列如下：“订单编号”，“签收人”,“签收说明”,“备注”。");
				entity = new DynamicEntity();
				entity.setValue("errorMessage", errorStrBuilder.toString());
				signBillDataList.add(entity);
				return signBillDataList;
			}
		}

		// 4. 把excel数据转换成签收数据
		// a. 遍历excel文件中的数据
		for (int i = 0, count = excelData.size(); i < count; i++) {
			Map<String, Object> excelItem = excelData.get(i);

			DynamicEntity signbillMap = new DynamicEntity();
			// b. 遍历导入模板中的字段
			Iterator iterator = fieldMap.entrySet().iterator();
			while (iterator.hasNext()) {
				Map.Entry entry = (Map.Entry) iterator.next();
				String key = (String) entry.getKey();
				String value = (String) entry.getValue();
				Object signbillValue = excelItem.get(value);
				// c. 把中文的key，转换为英文的key。{"订单编号": "000121"}转换为{"orderNo": "000121"}。
				if (!signbillMap.containsKey(key)) {
					signbillMap.put(key, signbillValue);
				}
			}
			// d. 把一条签收数据写到list中
			signBillDataList.add(signbillMap);
		}
		return signBillDataList;
	}

	/******************************* add by Swing Start ******************************************/
	@Override
	public List<DynamicEntity> importSimple(InputStream in, String fileName, Integer tenantId, Integer importId, String boCode, String keyBoCode)
			throws Exception {
		List<DynamicEntity> result = null;
		List<Map<String, Object>> fileData = null;
		Map<String, String> headerColumn = null;
		String fileType = null;
		try {
			if (StringUtils.isEmpty(fileName)) {
				return result;
			} else {
				fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
				if ("csv".equals(fileType.toLowerCase())) {
					fileData = CSVUtil.importCSVFile(in, "GBK");
				} else {
					fileData = ExcelUtil.importExcel(in);
				}
			}
			// 导入内容不能为空
			if (fileData == null || fileData.isEmpty()) {
				throw new CLException("import_0001");
			}
			headerColumn = getHeaderColumn(tenantId, importId);
			// 检查导读模板
			checkColumns(fileData.get(0), headerColumn);
			// 得到导入文件中的数据
			result = transferResult(fileData, headerColumn);
			return result;
		} finally {
			result = new ArrayList<DynamicEntity>();
			fileData = new ArrayList<Map<String, Object>>();
			headerColumn = null;
			fileType = null;
		}
	}

	/**
	 * 
	 * 将导入数据转换成动态对象
	 *
	 * @param importData excel导入的数据
	 * @param headerColumn
	 * @return
	 */
	private List<DynamicEntity> transferResult(List<Map<String, Object>> importData, Map<String, String> headerColumn) {
		List<DynamicEntity> resultList = new ArrayList<DynamicEntity>();
		DynamicEntity dynamicEntity = null;
		String headerName = null;
		String fieldName = null;
		for (Map<String, Object> row : importData) {
			dynamicEntity = new DynamicEntity();
			for (Map.Entry<String, Object> cell : row.entrySet()) {
				headerName = cell.getKey();
				fieldName = headerColumn.get(headerName);
				dynamicEntity.put(fieldName, cell.getValue());
			}
			resultList.add(dynamicEntity);
		}
		return resultList;
	}

	/**
	 * 
	 * 检查导入模板列明是否正确
	 *
	 * @param firstImportData 第一行记录
	 * @param headerColumn 头部信息
	 */
	private void checkColumns(Map<String, Object> firstImportData, Map<String, String> headerColumn) {
		// 判断是否少列
		for (String columnName : headerColumn.keySet()) {
			if (!firstImportData.containsKey(columnName)) {
				throw new CLException("import_0002", new String[] { columnName });
			}
		}
		// 判断数量一致,则不需要进行多余列验证。上面已经做了一轮验证
		if (firstImportData.size() == headerColumn.size()) {
			return;
		}
		// 判断多余列
		for (String columnName : firstImportData.keySet()) {
			if (!headerColumn.containsKey(columnName)) {
				throw new CLException("import_0003", new String[] { columnName });
			}
		}
	}

	/**
	 * 
	 * 获取数据配置的头部信息
	 *
	 * @param tenantId
	 * @param importId
	 * @return
	 */
	private Map<String, String> getHeaderColumn(Integer tenantId, Integer importId) {
		// 取出模版表的数据
		List<IDynamicEntity> importTemplates = orderImportDataDao.findImportTemplate(tenantId, importId);
		// 判断导入的文件表头是否跟模版一致
		Map<String, String> headerColumn = new HashMap<String, String>();
		for (int i = 0, len = importTemplates.size(); i < len; i++) {
			Map<String, Object> entity = importTemplates.get(i);
			headerColumn.put((String) entity.get("importHeader"), (String) entity.get("fieldCode"));
		}
		return headerColumn;
	}

	/******************************* add by Swing End ******************************************/

	@Override
	public Integer findImportId(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2) {
		return orderImportDataDao.findImportId(tenantId, boCode, addfield0, addfield1, addfield2);
	}
}
