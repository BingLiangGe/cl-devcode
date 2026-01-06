/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ui.userpref.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.ui.userpref.dao.IUserPrefDao;
import com.chenlai.cloud.paas.ui.userpref.entity.UserPref;
import com.chenlai.cloud.paas.ui.userpref.service.IUserPrefService;

/**
 * 用户偏好SERVICE实现类
 * 
 * @author Sandy.Li
 *
 */
@Service("UserPrefService")
public class UserPrefServiceImpl implements IUserPrefService {

	@Autowired
	private IUserPrefDao userPrefDao;

	@Override
	public boolean save(List<UserPref> userprefList, Integer tenantId,
			Integer userId) {
		if (userprefList == null || userprefList.isEmpty()) {
			return false;
		}
		List<UserPref> insertRows = ChangedEntitySplitter.getInsertedEntity(userprefList);
		List<UserPref> updateRows = ChangedEntitySplitter.getUpdatedEntity(userprefList);
		//新增
		if(insertRows != null && !insertRows.isEmpty()){
			for(UserPref userpref : insertRows){
				userpref.setTenantId(tenantId);
				userpref.setUserId(userId);
				userPrefDao.insert(userpref);
			}
		}
		//更新
		if(updateRows != null && !updateRows.isEmpty()){
			for(UserPref userpref : updateRows){
				userPrefDao.update(userpref);
			}
		}
		return true;
	}

	@Override
	public List<UserPref> query(Integer menuId, Integer tenantId, Integer userId) {
		return userPrefDao.query(menuId, tenantId, userId);
	}
}
