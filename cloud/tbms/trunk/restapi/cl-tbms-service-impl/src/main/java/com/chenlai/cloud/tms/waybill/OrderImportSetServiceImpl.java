/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.waybill;

import java.io.InputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.bizobject.service.IViewBizFieldMetaService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.CSVUtil;
import com.chenlai.cloud.paas.common.util.ExcelUtil;
import com.chenlai.cloud.paas.customer.Customer;
import com.chenlai.cloud.paas.customer.ICustomerService;

/**
 * 运单导入设置服务实现类
 *
 * @author wolf.lang
 */
@Service("OrderImportSetService")
public class OrderImportSetServiceImpl implements IOrderImportSetService {

	private static Logger logger = LoggerFactory.getLogger(OrderImportSetServiceImpl.class);

	@Autowired
	private IOrderImportSetDao orderImportSetDao;

	@Autowired
	private ICustomerService customerService;

	@Autowired
	private IViewBizFieldMetaService viewBizFieldMetaService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IWayBillChildBillsService wayBillChildBillsService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	@Override
	public void saveImportTemplate(Integer customerId, Integer orderType, Integer tenantId, Integer userId, List<? extends IDynamicEntity> tableData)
			throws SQLException {
		// 删除模板
		orderImportSetDao.deleteImportTemplate(tenantId, customerId, orderType);

		// 查询模板字段
		List<Map<String, Object>> matchFieldList = orderImportSetDao.findTemplateField(tenantId);
		if (matchFieldList != null && !matchFieldList.isEmpty()) {
			// 业务属性合集
			List<BizFieldMeta> arrays = new ArrayList<BizFieldMeta>();

			// 查询wb_waybill业务属性列表
			List<BizFieldMeta> wayBillFieldMetas = bizFieldMetaService.find(tenantId, "wb_waybill", 0);
			if (wayBillFieldMetas != null && !wayBillFieldMetas.isEmpty()) {
				arrays.addAll(wayBillFieldMetas);
			}

			// 查询wb_waybillgoods业务属性列表
			List<BizFieldMeta> wayBillGoodsFieldMetas = bizFieldMetaService.find(tenantId, "wb_waybillgoods", 0);
			if (wayBillGoodsFieldMetas != null && !wayBillGoodsFieldMetas.isEmpty()) {
				arrays.addAll(wayBillGoodsFieldMetas);
			}

			if (!arrays.isEmpty()) {
				// 业务属性编码
				String fieldCode = null;
				for (Map<String, Object> map : matchFieldList) {
					fieldCode = (String) map.get("fieldCode");
					for (BizFieldMeta meta : arrays) {
						if (meta.getFieldCode().equals(fieldCode)) {
							map.put("fieldName", meta.getFieldName());
							break;
						}
					}
				}
			}
		}

		// 创建匹配Map
		Map<String, String> matchMap = createMatchMap(matchFieldList);

		for (int i = 0, len = tableData.size(); i < len; i++) {
			IDynamicEntity entity = tableData.get(i);
			entity.put("customerId", customerId);
			entity.put("orderType", orderType);
			entity.put("tenantId", tenantId);
			entity.put("userId", userId);

			Object dbHeadNameObj = entity.getValue("dbHeadName");
			String dbHeadName = null;
			if (dbHeadNameObj != null) {
				String dbHeadNameStr = dbHeadNameObj.toString();
				String[] dbHeadNameArr = dbHeadNameStr.split("</font>");
				if (dbHeadNameArr.length > 1) {
					dbHeadName = dbHeadNameArr[1];
				} else {
					dbHeadName = dbHeadNameArr[0];
				}
			}

			Object headName = entity.getValue("headName");
			if (dbHeadName != null && headName != null) { // 数据库列明和excel头名都不为空，切相等的时候才加入entity
				if (matchMap != null && matchMap.containsKey(dbHeadName)) {
					entity.setValue("fieldName", matchMap.get(dbHeadName));
				}
			}
			Object fieldName = entity.getValue("fieldName");
			if (fieldName != null && StringUtils.isNotEmpty(fieldName.toString())) {
				orderImportSetDao.saveImportTemplate(entity);
			}
		}
	}

	@Override
	public List<OrderImportSet> findTemplateList(String customerId, String orderType, Integer tenantId) throws SQLException {
		Map<String, String> params = new HashMap<String, String>();
		params.put("customerId", customerId);
		params.put("orderType", orderType);
		params.put("tenantId", Integer.toString(tenantId));

		List<OrderImportSet> orderImportSets = orderImportSetDao.findTemplateList(params);

		if (CollectionUtils.isEmpty(orderImportSets)) { // 为空，说明这个客户没有配过模版
			orderImportSets = orderImportSetDao.findEmptyTemplateList(params);
		}

		for (int i = 0, len = orderImportSets.size(); i < len; i++) {
			OrderImportSet importSet = orderImportSets.get(i);
			Object required = importSet.getValue("required");
			if (required != null && StringUtils.equals(required.toString(), "1")) {
				importSet.setValue("dbHeadName", "<font color='red'> * </font>" + importSet.getValue("dbHeadName"));
			}
		}
		return orderImportSets;
	}

	@Override
	public List<Customer> findCustomers(UserSession user) {
		return customerService.findCustomers(user);
	}

	@Override
	public List<DynamicEntity> importWayBill(InputStream in, String fileName, Integer tenantId, Integer customerId, String branchCode)
			throws Exception {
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
		List<OrderImportSet> orderImportSets = findWaybillImportTemplate(tenantId, customerId);

		// 得到不能为空的列的Map key为db字段名，value显示的名字
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("businessType", "2");
		List<IDynamicEntity> waybills = dynamicEntityService.find(tenantId, "view_importexcel", paramsMap);

		Map<String, Object> notEmptyColumn = new HashMap<String, Object>();
		for (int i = 0, len = waybills.size(); i < len; i++) {
			IDynamicEntity entity = waybills.get(i);
			Object required = entity.get("required");
			if (required != null && new Boolean(required.toString())) {
				notEmptyColumn.put(entity.getValue("fieldCode").toString(), entity.getValue("fieldName"));
			}
		}

		DynamicEntity entity = null;
		// 获得模版中的所有字段
		List<String> templateColumn = new ArrayList<String>();
		List<String> templateColumnName = new ArrayList<String>();
		for (int j = 0, size2 = orderImportSets.size(); j < size2; j++) {
			OrderImportSet orderImportSet = orderImportSets.get(j);
			String fieldName = (String) orderImportSet.getValue("fieldName");
			String headName = (String) orderImportSet.getValue("headName");
			templateColumn.add(fieldName);
			templateColumnName.add(headName);
		}

		StringBuilder errMsg = new StringBuilder();
		Set<String> notEmptyColumnSet = notEmptyColumn.keySet();
		Iterator<String> it = notEmptyColumnSet.iterator();
		while (it.hasNext()) { // 循环不为空的集合的列
			String key = it.next();
			if (!templateColumn.contains(key)) { // 如果模版中不包括对应的非空字段，则记录后提示用户
				errMsg.append("缺少(" + notEmptyColumn.get(key) + ")列，请在模版中匹配此列\n");
			}
		}
		if (StringUtils.isNotEmpty(errMsg.toString())) { // 不为空，说明缺少列，直接返回
			entity = new DynamicEntity();
			entity.setValue("colErrMsg", errMsg);
			result.add(entity);
			return result;
		}

		List<Branch> branchList = branchService.findBranchAndSubBranch(branchCode, tenantId);
		List<String> branchNameList = new ArrayList<String>();
		for (Branch branch : branchList) {
			branchNameList.add(branch.getBranchName());
		}

		// 需要验证的表信息
		Map<String, Map<String, String>> allTableInfo = new HashMap<String, Map<String, String>>();

		// 校验业务字段合法性
		List<String> validataFieldList = orderImportSetDao.findValidataFieldList(tenantId);
		if ((validataFieldList == null || validataFieldList.isEmpty()) && tenantId > 0) {
			validataFieldList = orderImportSetDao.findValidataFieldList(0);
		}

		// 将导入的数据和模版表进行比对，让headName与fieldName关联起来
		for (int i = 0, size = fileData.size(); i < size; i++) {
			entity = new DynamicEntity();
			Map<String, Object> rowData = fileData.get(i);
			Map<String, Object> idMap = new HashMap<String, Object>();
			for (int j = 0, size2 = orderImportSets.size(); j < size2; j++) {
				OrderImportSet orderImportSet = orderImportSets.get(j);
				Object headName = orderImportSet.getValue("headName");
				if (rowData.containsKey(headName)) {
					String fieldName = orderImportSet.getValue("fieldName").toString();

					String validataMsg = validate(tenantId, fieldName, headName.toString(), rowData.get(headName), idMap, notEmptyColumnSet,
							branchNameList, allTableInfo, validataFieldList);
					Object cellData = rowData.get(headName);
					if (StringUtils.isNotEmpty(validataMsg)) {
						errMsg.append(validataMsg);
						cellData = "<font color='red'>" + cellData + "</font>";
					}
					try {
						if ("waybillno".equals(fieldName.toLowerCase()) || "childbill".equals(fieldName.toLowerCase())) {
							entity.setValue(fieldName, cellData);
						} else {
							entity.setValue(fieldName, Double.valueOf(cellData.toString()));
						}
					} catch (Exception e) {
						if ("<font color='red'></font>".equals(cellData)) {
							cellData = null;
						}
						entity.setValue(fieldName, cellData);
					}
				}
			}
			if (StringUtils.isNotEmpty(errMsg.toString())) {
				entity.setValue("errMsg", "<font color='red'>" + errMsg.toString() + "</font>");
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
	 * @param tenantId
	 * @param fieldName
	 * @param headName
	 * @param data
	 * @param idMap
	 * @param notEmptyColumnSet
	 * @param branchNameList
	 * @param allTableInfo
	 * @param validataFieldList
	 * @return
	 * @throws SQLException
	 */
	private String validate(Integer tenantId, String fieldName, String headName, Object data, Map<String, Object> idMap,
			Set<String> notEmptyColumnSet, List<String> branchNameList, Map<String, Map<String, String>> allTableInfo, List<String> validataFieldList)
			throws SQLException {
		StringBuilder errMsg = new StringBuilder();
		// 校验非空字段
		if (notEmptyColumnSet.contains(fieldName) && (data == null || StringUtils.isEmpty(data.toString()))) {
			errMsg.append(headName + "不能为空, ");
		}

		// 校验运单编号的唯一性
		if ("waybillNo".equals(fieldName)) {
			if (data != null && StringUtils.isNotEmpty(data.toString())) {
				List<WayBill> wayBills = wayBillService.findWayBillNo(tenantId, data.toString());
				if (wayBills != null && wayBills.size() > 0) { // 说明该运单号存在
					errMsg.append("运单号:" + data.toString() + " 已存在, ");
				}
			}
		}
		// 校验回单号的唯一性
		if ("backBillNo".equals(fieldName)) {
			if (data != null && StringUtils.isNotEmpty(data.toString())) {
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("tenantId", tenantId);
				params.put("backBillNo", data.toString());
				List<IDynamicEntity> list = dynamicEntityService.find(tenantId, "wb_waybill", params);
				if (list.size() > 0) { // 说明该运单号存在
					errMsg.append("回单号:" + data.toString() + " 已存在, ");
				}
			}
		}
		// 校验子单号的唯一性
		if ("childBill".equals(fieldName)) {
			if (data != null && StringUtils.isNotEmpty(data.toString())) {
				String childbill = data.toString();
				// 所有子单号
				List<String> values = new ArrayList<String>();
				// 子单号的录入规则：是范围的则用【-】链接，如10件：001-010，若是逐一的列出则用【,】分隔。
				if (childbill == null || "".equals(childbill)) {
					// 子单号为空，按默认条件生成规则
				} else if (childbill.contains("-")) {
					// 将子单号进行拆分
					String[] arrays = childbill.split("-");// 拆分规则

					// 起始单号
					Integer startIndex = Integer.parseInt(arrays[0]);

					// 结束单号
					Integer endIndex = Integer.parseInt(arrays[1]) + 1;

					// 子单号长度
					int length = arrays[1].length();
					for (int i = startIndex; i < endIndex; i++) {
						String billNo = String.format("%0" + length + "d", i);
						if (values.contains(billNo)) {
							throw new CLException("t1024", MessageHelper.getMessage("t1024"));
						}
						// 用于验证子单号是否重复
						values.add(billNo);
					}
				} else if (childbill.contains(",")) {
					// 将子单号进行拆分
					String[] arrays = childbill.split(",");// 拆分规则
					for (String string : arrays) {
						if (values.contains(string)) {
							throw new CLException("t1024", MessageHelper.getMessage("t1024"));
						}
						// 用于验证子单号是否重复
						values.add(string);
					}
				} else {
					if (values.contains(childbill)) {
						throw new CLException("t1024", MessageHelper.getMessage("t1024"));
					}
					// 用于验证子单号是否重复
					values.add(childbill);
				}
				// 检验子单号是否重复
				boolean flag = wayBillChildBillsService.findWayBillChildBillsCount(tenantId, -1, values);
				if (flag) {
					errMsg.append("存在重复的子单号 , ");
				}
			}
		}
		// 校验寄件网点（只能是当前登录网点或其下属网点）
		if ("senderBranch".equals(fieldName)) {
			if (data != null && StringUtils.isNotEmpty(data.toString())) {
				if (!branchNameList.contains(data)) {
					errMsg.append("寄件网点:" + data.toString() + " 只能为当前登录网点或其子网点, ");
				}
			}

		}
		// 校验客户是否有月结权限
		if ("senderCustomer".equals(fieldName)) {
			if (data != null && StringUtils.isNotEmpty(data.toString())) {
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("tenantId", tenantId);
				params.put("customerName", data.toString());
				List<IDynamicEntity> find = dynamicEntityService.find(tenantId, "pub_customer", params);
				if (find.size() < 1) {
					// errMsg.append("新客户:" + data.toString() + " 没有月结权限, ");
					idMap.put("newCustomer", "1");
				}
			}
		}

		if (validataFieldList.contains(fieldName)) {// 如果待验证字段中，包括当前传入的字段，则进行校验
			if (data != null && StringUtils.isNotEmpty(data.toString())) { // 字段不为空，才进行校验
				Map<String, String> tableInfo = null;
				if (allTableInfo.containsKey(fieldName)) { // 内存中有，这个字段的记录,直接取出来用
					tableInfo = allTableInfo.get(fieldName);
				} else {
					Map<String, Object> params = new HashMap<String, Object>();
					params.put("fieldName", fieldName);
					params.put("tenantId", tenantId);
					tableInfo = orderImportSetDao.findTableInfo(params);
					if ((tableInfo == null || tableInfo.isEmpty()) && tenantId > 0) {
						params.put("tenantId", 0);
						tableInfo = orderImportSetDao.findTableInfo(params);
					}
					allTableInfo.put(fieldName, tableInfo);
				}
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				paramsMap.put(tableInfo.get("nameField"), data.toString());

				List<IDynamicEntity> validateList = null;
				String tableName = tableInfo.get("tableName");
				validateList = dynamicEntityService.find(tenantId, tableName, paramsMap);

				if (CollectionUtils.isNotEmpty(validateList)) {
					idMap.put(fieldName, validateList.get(0).get(tableInfo.get("keyField")));// 有记录，就将对应的id值存放到map中，方便保存的时候做替换操作
				} else {
					errMsg.append(headName + " 不合法, ");// 说明没有对应的记录，添加错误信息
				}
			}
		}
		return errMsg.toString();
	}

	@Override
	public List<DynamicEntity> importWayBill(String filePath, Integer tenantId, Integer customerId) {
		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		try {
			// 得到导入的excel数据
			List<Map<String, Object>> excelData = ExcelUtil.importExcel(filePath);

			// 取出模版表的数据
			List<OrderImportSet> orderImportSets = findWaybillImportTemplate(tenantId, customerId);

			DynamicEntity entity = null;
			// 将导入的数据和模版表进行比对，让headName与fieldName关联起来
			for (int i = 0, size = excelData.size(); i < size; i++) {
				entity = new DynamicEntity();
				Map<String, Object> rowData = excelData.get(i);
				for (int j = 0, size2 = orderImportSets.size(); j < size2; j++) {
					OrderImportSet orderImportSet = orderImportSets.get(j);
					Object key = orderImportSet.getValue("headName");
					if (rowData.containsKey(key)) {
						entity.getRecord().put(orderImportSet.getValue("fieldName").toString(), rowData.get(key));
					}
				}
				result.add(entity);
			}

		} catch (Exception e) {
			logger.error("导入Excel方法异常", e);
			throw new CLException("导入Excel方法异常");
		}
		return result;
	}

	@Override
	public List<OrderImportSet> findWaybillImportTemplate(Integer tenantId, Integer customerId) {
		// 查询条件
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("customerId", customerId);

		// 调用DAO接口查询数据
		List<OrderImportSet> orderImportSets = orderImportSetDao.findWaybillImportTemplate(params);
		if (orderImportSets == null || orderImportSets.isEmpty()) {
			return orderImportSets;
		}

		// 业务属性合集
		List<BizFieldMeta> arrays = new ArrayList<BizFieldMeta>();

		// 查询wb_waybill业务属性列表
		List<BizFieldMeta> wayBillFieldMetas = bizFieldMetaService.find(tenantId, "wb_waybill", 0);
		if (wayBillFieldMetas != null && !wayBillFieldMetas.isEmpty()) {
			arrays.addAll(wayBillFieldMetas);
		}

		// 查询wb_waybillgoods业务属性列表
		List<BizFieldMeta> wayBillGoodsFieldMetas = bizFieldMetaService.find(tenantId, "wb_waybillgoods", 0);
		if (wayBillGoodsFieldMetas != null && !wayBillGoodsFieldMetas.isEmpty()) {
			arrays.addAll(wayBillGoodsFieldMetas);
		}
		if (arrays.isEmpty()) {
			return orderImportSets;
		}

		// 填充字段
		for (OrderImportSet orderImportSet : orderImportSets) {
			for (BizFieldMeta meta : arrays) {
				if (meta.getFieldCode().equals(orderImportSet.getFieldName())) {
					orderImportSet.put("dataType", meta.getDataType());
					orderImportSet.put("displayWidth", meta.getDisplayWidth());
					orderImportSet.put("aggraded", meta.getAggraded());
					break;
				}
			}
		}

		return orderImportSets;
	}

	/**
	 * 创建一个用于比较的匹配Map
	 *
	 * @param templateList
	 * @return
	 */
	private Map<String, String> createMatchMap(List<Map<String, Object>> matchFieldList) {
		int len = matchFieldList.size();
		// 将匹配项目信息放入HashMap方便下面进行匹配
		Map<String, String> matchMap = new HashMap<String, String>(len); // 传入一个HashMap可能的最大值，避免hashMap自动增长重新计算hash值而浪费性能
		for (Map<String, Object> map : matchFieldList) {
			String label = (String) map.get("fieldName");
			String name = (String) map.get("fieldCode");
			matchMap.put(label, name);
			matchMap.put(label + "required", map.get("required").toString());
		}
		return matchMap;
	}

	/**
	 * 表头和数据库字段匹配
	 *
	 * @param headerList
	 * @param matchMap
	 * @param templateList
	 * @return
	 */
	private List<DynamicEntity> matchField(List<String> headerList, Map<String, String> matchMap, List<OrderImportSet> templateList) {

		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		for (int i = 0, len = templateList.size(); i < len; i++) {
			DynamicEntity headerEntity = new DynamicEntity();

			DynamicEntity entity = templateList.get(i);
			String dbHeadName = entity.getValue("dbHeadName");
			if (dbHeadName == null) {
				continue;
			}
			String compareDBHeadName = null;
			if (dbHeadName.contains("</font>")) {
				compareDBHeadName = dbHeadName.split("</font>")[1];
			} else {
				compareDBHeadName = dbHeadName;
			}

			if (headerList.contains(compareDBHeadName)) {
				headerEntity.setValue("dbHeadName", dbHeadName);
				headerEntity.setValue("headName", compareDBHeadName);
				headerEntity.setValue("fieldName", matchMap.get(compareDBHeadName));
				result.add(headerEntity);
			} else {
				headerEntity.setValue("dbHeadName", dbHeadName);
				headerEntity.setValue("headName", "");
				headerEntity.setValue("fieldName", "");
				result.add(headerEntity);
			}
		}
		return result;
	}

	@Override
	public List<ViewBizFieldMeta> createWaybillDS(Integer tenantId, Integer customerId, boolean showErrorMsg) {
		List<OrderImportSet> orderImportSets = findWaybillImportTemplate(tenantId, customerId);
		List<ViewBizFieldMeta> rows = new ArrayList<ViewBizFieldMeta>();
		if (orderImportSets != null && orderImportSets.size() > 0) {
			// 将动态实体对象转换为满足jslet格式的数据
			ViewBizFieldMeta viewBizFieldMeta = null;

			if (showErrorMsg) {
				// 加入错误信息列(放在最前面，方便用户查看)
				viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setLabel("错误信息");
				viewBizFieldMeta.setName("errMsg");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setReadOnly(true);
				rows.add(viewBizFieldMeta);
			}

			int count = orderImportSets.size();
			for (int i = 0; i < count; i++) {
				OrderImportSet orderImportSet = orderImportSets.get(i);
				String headName = (String) orderImportSet.get("headName");
				if (StringUtils.isNotEmpty(headName)) { // 如果为空，说明没有匹配，就不显示在模版上
					viewBizFieldMeta = new ViewBizFieldMeta();
					String fieldName = (String) orderImportSet.get("fieldName");
					viewBizFieldMeta.setLabel(headName);
					viewBizFieldMeta.setName(fieldName);
					viewBizFieldMeta.setReadOnly(true);

					Object displayObj = orderImportSet.getValue("displayWidth");
					if (displayObj != null && StringUtils.isNotEmpty(displayObj.toString())) {
						viewBizFieldMeta.setDisplayWidth(Integer.valueOf(displayObj.toString()));
					}
					Object aggradedObj = orderImportSet.getValue("aggraded");
					if (aggradedObj != null && new Boolean(aggradedObj.toString())) {
						viewBizFieldMeta.setAggraded(true);
					} else {
						viewBizFieldMeta.setAggraded(false);
					}

					Object dataTypeObj = orderImportSet.getValue("dataType");
					if (dataTypeObj != null && StringUtils.isNotEmpty(dataTypeObj.toString())) {
						viewBizFieldMeta.setType(dataTypeObj.toString());
					} else if (viewBizFieldMeta.getAggraded()) {
						viewBizFieldMeta.setType("N");
					} else {
						viewBizFieldMeta.setType("S");
					}
					rows.add(viewBizFieldMeta);
				}
			}

			// 加入一个隐藏的存放id的Map的列
			viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setLabel("idMap");
			viewBizFieldMeta.setName("idMap");
			viewBizFieldMeta.setType("S");
			viewBizFieldMeta.setReadOnly(true);
			viewBizFieldMeta.setVisible(false);
			rows.add(viewBizFieldMeta);

			// 隐藏一个保费列
			viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setLabel("保费");
			viewBizFieldMeta.setName("insurance");
			viewBizFieldMeta.setType("S");
			viewBizFieldMeta.setReadOnly(true);
			viewBizFieldMeta.setVisible(false);
			rows.add(viewBizFieldMeta);
		}
		return rows;
	}

	@Override
	public boolean importTemplate(String fileName, InputStream in, Integer tenantId, String customerId, String orderType) {
		try {

			// 获得解析的Excel的数据
			List<Object> headerList = new ArrayList<Object>();

			if (StringUtils.isNotEmpty(fileName)) {
				String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
				if ("csv".equals(fileType.toLowerCase())) {
					headerList = CSVUtil.getCSVHead(in, "GBK");
				} else {
					headerList = ExcelUtil.getHeader(in);
				}
				orderImportSetDao.deleteOriginal(tenantId, customerId, orderType);// 插入之前先删除原来的模版,避免重复插入出现问题
				orderImportSetDao.saveOriginal(tenantId, customerId, orderType, headerList);
			}
			return true;

		} catch (Exception e) {
			logger.error("Excel获得表格头方法异常", e);
			throw new CLException("Excel获得表格头方法异常");
		}
	}

	@Override
	public DynamicExchangeEntity match(DynamicExchangeEntity entity, Integer customerId, String orderType, Integer tenantId) throws SQLException {
		// 查询模板
		List<OrderImportSet> templateList = findTemplateList(String.valueOf(customerId), orderType, tenantId);

		// 查询模板字段
		List<Map<String, Object>> matchFieldList = orderImportSetDao.findTemplateField(tenantId);
		if (matchFieldList != null && !matchFieldList.isEmpty()) {
			// 业务属性合集
			List<BizFieldMeta> arrays = new ArrayList<BizFieldMeta>();

			// 查询wb_waybill业务属性列表
			List<BizFieldMeta> wayBillFieldMetas = bizFieldMetaService.find(tenantId, "wb_waybill", 0);
			if (wayBillFieldMetas != null && !wayBillFieldMetas.isEmpty()) {
				arrays.addAll(wayBillFieldMetas);
			}

			// 查询wb_waybillgoods业务属性列表
			List<BizFieldMeta> wayBillGoodsFieldMetas = bizFieldMetaService.find(tenantId, "wb_waybillgoods", 0);
			if (wayBillGoodsFieldMetas != null && !wayBillGoodsFieldMetas.isEmpty()) {
				arrays.addAll(wayBillGoodsFieldMetas);
			}

			if (!arrays.isEmpty()) {
				// 业务属性编码
				String fieldCode = null;
				for (Map<String, Object> map : matchFieldList) {
					fieldCode = (String) map.get("fieldCode");
					for (BizFieldMeta meta : arrays) {
						if (meta.getFieldCode().equals(fieldCode)) {
							map.put("fieldName", meta.getFieldName());
							break;
						}
					}
				}
			}
		}

		// 创建匹配Map
		Map<String, String> matchMap = createMatchMap(matchFieldList);

		// 从模版表中获得Excel的数据
		List<String> headerList = orderImportSetDao.findExcelHead(tenantId, customerId, orderType);

		// 进行匹配
		List<DynamicEntity> result = matchField(headerList, matchMap, templateList);

		entity.setMain(result);
		return entity;

	}

	@Override
	public DynamicExchangeEntity findExcelHead(DynamicExchangeEntity entity, Integer tenantId, Integer customerId, String orderType) {
		// 从模版表中获得Excel的数据
		List<String> headerList = new ArrayList<String>();
		headerList = orderImportSetDao.findExcelHead(tenantId, customerId, orderType);
		List<DynamicEntity> entities = new ArrayList<DynamicEntity>();
		for (int i = 0, len = headerList.size(); i < len; i++) {
			DynamicEntity tempEntity = new DynamicEntity();
			tempEntity.setValue("headName", headerList.get(i));
			entities.add(tempEntity);
		}
		entity.setMain(entities);
		return entity;
	}
}
