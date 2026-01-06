package com.chenlai.cloud.paas.report.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.report.dao.IReportTemplateDao;
import com.chenlai.cloud.paas.report.dao.IReportTemplateTableDao;
import com.chenlai.cloud.paas.report.dao.IReportTemplateUserFieldDao;
import com.chenlai.cloud.paas.report.entity.DBDataField;
import com.chenlai.cloud.paas.report.entity.ReportTemplate;
import com.chenlai.cloud.paas.report.entity.ReportTemplateTable;
import com.chenlai.cloud.paas.report.entity.UserDefinedField;

@Service("reportTemplateService")
public class ReportTemplateServiceImpl implements IReportTemplateService {

	@Autowired
	@Qualifier("jdbcTemplate-paas")
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private IReportTemplateDao reportTemplateDao;

	@Autowired
	private IReportTemplateTableDao reportTemplateTableDao;

	@Autowired
	private IReportTemplateUserFieldDao reportTemplateUserFieldDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	private static final String bo_bizfieldmeta = "bo_bizfieldmeta";

	@Override
	public List<ReportTemplate> getTemplatesByTenantId(String tenantId) {
		List<ReportTemplate> reportTemplates = reportTemplateDao.getReportTemplateByTenantId(tenantId);

		List<ReportTemplate> result = new ArrayList<ReportTemplate>();

		for (ReportTemplate template : reportTemplates) {
			template = getTemplateByTemplateId(String.valueOf(template.getReportTemplateId()), tenantId);
			result.add(template);
		}
		return result;
	}

	@Override
	public ReportTemplate getTemplateByTemplateId(String templateId, String tenantId) {

		ReportTemplate reportTemplate = reportTemplateDao.getReportTemplateById(templateId);
		List<Map<String, List<DBDataField>>> tableList = new ArrayList<Map<String, List<DBDataField>>>();
		Map<String, List<DBDataField>> tableMapColumns = new HashMap<String, List<DBDataField>>();
		try {

			List<ReportTemplateTable> tableNames = reportTemplateTableDao.getReportTemplateTableByTenantId(templateId);

			// 获取表字段及类型
			for (ReportTemplateTable reportTable : tableNames) {
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("boCode", reportTable.getTableName());
				List<IDynamicEntity> fields = dynamicEntityService.find(Integer.parseInt(tenantId), bo_bizfieldmeta, params);

				List<DBDataField> dbFields = new ArrayList<DBDataField>();
				for (int i = 0; i < fields.size(); i++) {
					dbFields.add(new DBDataField(fields.get(i).get("fieldCode").toString(), switchFieldType(fields.get(i).get("dataType"), fields
							.get(i).get("scale")), Integer.parseInt(fields.get(i).get("length").toString())));
				}

				tableMapColumns.put(reportTable.getTableName(), dbFields);
				tableList.add(tableMapColumns);

				if (reportTable.isMaster()) {
					reportTemplate.setMasterDataSet(reportTable.getTableName());
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		reportTemplate.setTableAndColumsn(tableMapColumns);

		// 获取用户自定义字段
		Map<String, String> userDefined = new HashMap<String, String>();
		List<UserDefinedField> userDefinedFields = reportTemplateUserFieldDao.getUserDefinedFieldByTemplateId(templateId);
		for (UserDefinedField userDefinedField : userDefinedFields) {
			userDefined.put(userDefinedField.getUserDefinedFieldName(), userDefinedField.getUserDefinedFieldValue());
		}

		reportTemplate.setUserDefinedColums(userDefined);

		return reportTemplate;
	}

	@Override
	public void updateTemplate(ReportTemplate reportTemplate) {
		reportTemplateDao.updateReportTemplate(reportTemplate);
	}

	@Override
	public ReportTemplate getTemplateByTenantIdAndTemplateName(String tenantId, String templateName) {
		String templateId = reportTemplateDao.findByTenantIdAndTemplateName(tenantId, templateName);
		return this.getTemplateByTemplateId(templateId, tenantId);
	}

	/**
	 * 字段类型转换
	 *
	 * @param fieldType
	 * @param scale
	 * @return String
	 */
	private String switchFieldType(Object dataType, Object scale) {
		switch (dataType.toString()) {
		case "S":
			return "varchar";
		case "D":
			return "DateTime";
		case "N":
			if (scale.equals(2)) {
				return "Double";
			} else {
				return "Integer";
			}
		}
		return null;
	}
}
