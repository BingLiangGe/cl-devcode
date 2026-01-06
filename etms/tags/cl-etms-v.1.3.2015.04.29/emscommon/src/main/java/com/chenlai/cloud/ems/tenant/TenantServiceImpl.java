/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.entity.ChangedEntitySplitter;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.util.MD5Utils;
import com.chenlai.cloud.ems.util.ParamUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * 租户Service实现类
 * 
 * @auther swing.luo
 */
@Service("tenantService")
public class TenantServiceImpl implements ITenantService {

	@Autowired
	private ITenantDao tenantDao;

	public void addTenant(Tenant tenant) {
		tenantDao.addTenant(tenant);
	}

	public void saves(List<Tenant> tenants) {
		List<Tenant> insertRows = ChangedEntitySplitter.getInsertedEntity(tenants);
		List<Tenant> updateRows = ChangedEntitySplitter.getUpdatedEntity(tenants);
		String tenantName = null;
		Date startDate = null;
		Date endDate = null;
		String password = null;
		Tenant temp = null;

		// 新增记录操作
		if (insertRows != null && !insertRows.isEmpty()) {
			for (Tenant tenant : insertRows) {
				// 检查租户名称是否重复
				tenantName = StringUtils.trim(tenant.getTenantName());
				temp = this.getByName(tenantName);
				if (temp != null) {
					throw new ChenLaiException(MessageConstant.CODE_1000014, tenantName);
				}
				startDate = tenant.getStartDate();
				endDate = tenant.getEndDate();
				password = tenant.getPassword();
				tenant.setTenantName(tenantName);
				tenant.setStartDate(startDate);
				tenant.setEndDate(endDate);
				tenant.setPassword(MD5Utils.encodeStr(password));
				this.addTenant(tenant);
				// 清空密码
				tenant.setPassword(null);
			}
		}
		// 修改记录操作
		if (updateRows != null && !updateRows.isEmpty()) {
			for (Tenant tenant : updateRows) {
				tenantName = StringUtils.trim(tenant.getTenantName());
				// 检查租户名称是否重复
				temp = this.getByName(tenantName);
				if (temp != null && !temp.getTenantId().equals(tenant.getTenantId())) {
					throw new ChenLaiException(MessageConstant.CODE_1000014, tenantName);
				}
				startDate = tenant.getStartDate();
				endDate = tenant.getEndDate();
				password = tenant.getPassword();

				tenant.setTenantName(tenantName);
				tenant.setStartDate(startDate);
				tenant.setEndDate(endDate);
				tenant.setPassword(MD5Utils.encodeStr(password));
				tenantDao.updateTenant(tenant);
				// 清空密码
				tenant.setPassword(null);
			}
		}
		startDate = null;
		endDate = null;
		password = null;
	}

	public void updateStatus(Integer[] ids, Integer status) {
		for (Integer tenantId : ids) {
			tenantDao.updateStatus(tenantId, status);
		}
	}

	public Tenant getById(Integer id) {
		return tenantDao.getById(id);
	}

	public List<Tenant> getByPage(TenantModel model) {
		// 查询参数处理
		model.setTenantName(ParamUtils.replaceSQLParam(model.getTenantName()));
		int rowCount = tenantDao.getByPageCount(model);
		model.getPager().setRowCount(rowCount);
		return tenantDao.getByPage(model);
	}

	public Tenant getByName(String tenantName) {
		return tenantDao.getByName(tenantName);
	}

	public List<Tenant> getAll() {
		return tenantDao.getAll();
	}

	public void updateUser(Integer tenantId, String userName, String password) {
		tenantDao.updateUser(tenantId, userName, password);
	}

	/**
	 * PDA更新省市联动接口 查询Area表的proviceversion字段
	 * 
	 * @author demo
	 * @param version
	 */

	public List<Tenant> getProviceversion() {

		List<Tenant> tenant = tenantDao.getProviceversion();

		return tenant;
	}

	public Administrator findAdmin(String userName, String password, Integer status) {
		Administrator administrator = new Administrator();
		administrator.setUserName(userName);
		administrator.setPassword(password);
		administrator.setStatus(status);
		return tenantDao.findAdminByQueryForm(administrator);
	}

	public Administrator findAdminUser() {
		return tenantDao.findAdminUser();
	}

}
