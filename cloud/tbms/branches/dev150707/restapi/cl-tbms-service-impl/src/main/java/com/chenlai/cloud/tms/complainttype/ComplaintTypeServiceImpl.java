/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complainttype;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 送货登记业务类
 *
 * @author jerry.chen
 */
@Service("complaintTypeService")
public class ComplaintTypeServiceImpl implements IComplaintTypeService {

	@Autowired
	private IComplaintTypeDao complaintTypeDao;

	@Override
	public void add(ComplaintType complaintType) {
		complaintTypeDao.save(complaintType);
	}

	private void findExist(ComplaintType complaintType) {
		List<ComplaintType> findList = complaintTypeDao.findByCode(complaintType);
		if (findList != null && findList.size() > 0) {
			throw new CLException("t20003");// 投诉类型数据重复
		}
	}

	@Override
	public void save(Integer tenantId, List<ComplaintType> entities) {
		try {
			List<ComplaintType> insertList = ChangedEntitySplitter.getInsertedEntity(entities);
			List<ComplaintType> deleteList = ChangedEntitySplitter.getDeletedEntity(entities);
			List<ComplaintType> updateList = ChangedEntitySplitter.getUpdatedEntity(entities);

			if (insertList != null && insertList.size() > 0) {
				for (ComplaintType complaintType : insertList) {
					complaintType.setTenantId(tenantId);
					findExist(complaintType);
					this.add(complaintType);
				}
			}

			if (deleteList != null && deleteList.size() > 0) {
				for (ComplaintType complaintType : deleteList) {
					this.delete(tenantId, complaintType.getTypeId());
				}
			}

			if (updateList != null && updateList.size() > 0) {
				for (ComplaintType complaintType : updateList) {
					complaintType.setTenantId(tenantId);
					findExist(complaintType);
					this.update(complaintType);
				}
			}

		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
	}

	@Override
	public void update(ComplaintType complaintType) {
		complaintTypeDao.update(complaintType);
	}

	@Override
	public void delete(Integer tenantId, Integer typeId) {
		complaintTypeDao.delete(tenantId, typeId);
	}

	@Override
	public List<ComplaintType> find(ComplaintType complaintType) {
		return complaintTypeDao.find(complaintType);
	}

}
