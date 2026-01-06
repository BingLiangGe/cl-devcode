package com.chenlai.service.impl;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.StringUtils;
import com.chenlai.entity.VendorApp;

@Service("fabricDBUtils")
public class FabricDBCPUtils {
	@Autowired
	@Qualifier("common_jdbcTemplate")
	private JdbcTemplate common_jdbcTemplate;

	/**
	 * 删除数据库中文件记录
	 * 
	 * @param productName 产品名称
	 * @param fileName 文件名
	 * @author gavinzhou
	 */
	public void delete(final String productName, final String fileName) throws DataAccessException {
		String sql = "delete from upload_file where productname=? and distributedfilename=?";
		common_jdbcTemplate.update(sql, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, productName);
				ps.setString(2, fileName);
			}
		});
	}

	/**
	 * 
	 * 根据文件地址删除文件上传记录
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月21日-下午6:58:17
	 * @param fileName UUID文件名
	 * @return void
	 * @exception
	 */
	public void delByFileUrl(final String fileName) {
		if (!StringUtils.isEmpty(fileName)) {
			String delsql = "delete from upload_file where originalfilename=?";
			common_jdbcTemplate.update(delsql, new PreparedStatementSetter() {

				@Override
				public void setValues(PreparedStatement ps) throws SQLException {
					ps.setString(1, fileName);
				}
			});
		}
	}

	/**
	 * 添加文件上传记录
	 * 
	 * @param fileInfo
	 */
	public void save(final String productName, final String fileName, final Integer tenentId, final String filePath) throws DataAccessException {

		String sql = "insert into upload_file(productname,tenentid,originalfilename,distributedfilename) values(?,?,?,?)";
		common_jdbcTemplate.update(sql, new PreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, productName);
				ps.setInt(2, tenentId);
				ps.setString(3, fileName);
				ps.setString(4, filePath);
			}
		});

	}

	/**
	 * 更新数据
	 * 
	 * @param productName 产品名称
	 * @param fileName 文件名
	 * @param tenentId 租户id
	 * @param filePath 文件服务器地址
	 * @author gavinzhou
	 */
	public void update(final String productName, final String fileName, final String tenentId, final String filePath) {
		String sql = "update upload_file set distributedfilename=? where productname=? and originalfilename=? and tenentId=?";
		common_jdbcTemplate.update(sql, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, filePath);
				ps.setString(2, productName);
				ps.setString(3, fileName);
				ps.setString(4, tenentId);
			}
		});
	}

	/**
	 * 查询文件在服务器上的绝对路径
	 * 
	 * @param productName 产品名称
	 * @param distributedfilename 文件名
	 * @return 返回服务器上的文件路径
	 * @author gavinzhou
	 */
	public String queryFilePath(String productName, String fileName) throws DataAccessException {
		String sql = "select distributedfilename from upload_file uf where uf.productname='" + productName + "' and uf.originalfilename='" + fileName
				+ "'";
		String filePath = common_jdbcTemplate.queryForObject(sql, java.lang.String.class);
		return filePath;
	}

	/**
	 * 根据产品名称获取上传文件大小限制
	 * 
	 * @param productName 产品名称
	 * @return 上传文件最大限制
	 */
	public int getFileSizeByProductName(String productName) throws DataAccessException {
		String sql = "select filesize from file_max_config  fc where fc.productname='" + productName + "'";
		System.out.println("getFileSizeByProductName sql is:" + sql);
		return common_jdbcTemplate.queryForObject(sql, Integer.class);
	}

	/**
	 * 
	 * 根据productCode获取版本号
	 *
	 * @param productCode 产品
	 * @return
	 */
	public String getVersionByProductCode(String productCode) {
		String sql = "select appversion from sys_vendorapp where appcode='" + productCode + "'";
		System.out.println("checkByProductName sql is:" + sql);
		String appversion = common_jdbcTemplate.query(sql, new ResultSetExtractor<java.lang.String>() {

			@Override
			public String extractData(ResultSet rs) throws SQLException, DataAccessException {
				String strTemp = "";
				while (rs.next()) {
					strTemp = rs.getString("appversion");
				}
				return strTemp;
			}
		});
		return appversion;
	}

	/**
	 * 
	 * 根据productCode获取版本号、下载连接
	 *
	 * @param productCode 产品
	 * @return
	 */
	public Map<String, String> getLinkByProductCode(String productCode) {
		String sql = "select appcode,appversion,applink from sys_vendorapp where appcode='" + productCode + "'";
		System.out.println("checkByProductName sql is:" + sql);
		Map<String, String> appversion = common_jdbcTemplate.query(sql, new ResultSetExtractor<Map<String, String>>() {
			@Override
			public Map<String, String> extractData(ResultSet rs) throws SQLException, DataAccessException {
				Map<String, String> row = new HashMap<String, String>();
				while (rs.next()) {
					row.put(rs.getString("appcode"), rs.getString("appversion") + "&" + rs.getString("applink"));
				}
				return row;
			}
		});
		return appversion;
	}

	/**
	 * 
	 * 更新版本号
	 *
	 * @param productCode
	 */
	public void upVersionByProductCode(String productCode, String upfilepath) {
		// 获取当前版本号
		String nowVersion = getVersionByProductCode(productCode);
		if (!StringUtils.isEmpty(nowVersion)) {
			String upVersion = (Integer.parseInt(nowVersion) + 1) + "";
			String upSql = "update sys_vendorapp set appversion='" + upVersion + "',applink='" + upfilepath + "' where appcode='" + productCode + "'";
			common_jdbcTemplate.update(upSql);
		}
	}

	/**
	 * 
	 * 保存版本信息
	 *
	 * @param vendorApp
	 */
	public void saveVersion(final VendorApp vendorApp) {
		String insertSql = "insert into sys_vendorapp(appcode,appname,appversion,apptype,authcode,applink,vendorname,province,city,address,phone,startdate,enddate,status,remark)"
				+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		if (null != vendorApp) {
			common_jdbcTemplate.update(insertSql, new PreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps) throws SQLException {
					ps.setString(1, vendorApp.getAppCode());
					ps.setString(2, vendorApp.getAppName());
					ps.setString(3, vendorApp.getAppVersion());
					ps.setString(4, vendorApp.getAppType());
					ps.setString(5, vendorApp.getAuthCode());
					ps.setString(6, vendorApp.getAppLink());
					ps.setString(7, vendorApp.getVendorName());
					ps.setString(8, vendorApp.getProvince());
					ps.setString(9, vendorApp.getCity());
					ps.setString(10, vendorApp.getAddress());
					ps.setString(11, vendorApp.getPhone());
					ps.setDate(12, new Date(vendorApp.getStartDate().getTime()));
					ps.setDate(13, new Date(vendorApp.getEndDate().getTime()));
					ps.setInt(14, vendorApp.getStatus());
					ps.setString(15, vendorApp.getRemark());
				}
			});
		}
	}
}
