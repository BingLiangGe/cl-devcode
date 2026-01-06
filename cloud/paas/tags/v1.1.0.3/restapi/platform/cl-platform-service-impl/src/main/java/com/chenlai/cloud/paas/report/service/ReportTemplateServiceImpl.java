package com.chenlai.cloud.paas.report.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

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

	@Override
	public List<ReportTemplate> getTemplatesByTenantId(String tenantId) {
		List<ReportTemplate> reportTemplates = reportTemplateDao.getReportTemplateByTenantId(tenantId);

		List<ReportTemplate> result = new ArrayList<ReportTemplate>();

		for (ReportTemplate template : reportTemplates) {
			template = getTemplateByTemplateId(String.valueOf(template.getReportTemplateId()));
			result.add(template);
		}
		return result;
	}

	@Override
	public ReportTemplate getTemplateByTemplateId(String templateId) {

		ReportTemplate reportTemplate = reportTemplateDao.getReportTemplateById(templateId);
		Connection conn;
		List<Map<String, List<DBDataField>>> tableList = new ArrayList<Map<String, List<DBDataField>>>();
		Map<String, List<DBDataField>> tableMapColumns = new HashMap<String, List<DBDataField>>();
		try {

			List<ReportTemplateTable> tableNames = reportTemplateTableDao.getReportTemplateTableByTenantId(templateId);

			// 获取表字段及类型
			conn = jdbcTemplate.getDataSource().getConnection();
			Statement st = conn.createStatement();
			ResultSetMetaData rsmd = null;
			ResultSet rs = null;
			for (ReportTemplateTable reportTable : tableNames) {

				rs = st.executeQuery("select * from " + reportTable.getTableName() + " limit 1");
				rsmd = rs.getMetaData();
				int numberOfColumns = rsmd.getColumnCount();

				List<DBDataField> dbFields = new ArrayList<DBDataField>();
				for (int i = 0; i < numberOfColumns; i++) {
					dbFields.add(new DBDataField(rsmd.getColumnName(i + 1), rsmd.getColumnTypeName(i + 1), rsmd.getColumnDisplaySize(i + 1)));
				}

				tableMapColumns.put(reportTable.getTableName(), dbFields);
				tableList.add(tableMapColumns);

				if (reportTable.isMaster()) {
					reportTemplate.setMasterDataSet(reportTable.getTableName());
				}
			}

			st.close();
			rs.close();
			conn.close();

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

}
