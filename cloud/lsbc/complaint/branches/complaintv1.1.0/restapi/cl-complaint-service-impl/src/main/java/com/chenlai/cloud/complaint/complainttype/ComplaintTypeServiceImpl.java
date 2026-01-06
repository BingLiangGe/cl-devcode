/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complainttype;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.complaint.complaints.Complaint;
import com.chenlai.cloud.complaint.complaints.IComplaintService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 送货登记业务类
 *
 * @author hardy.cui
 */
@Service("complaintTypeService")
public class ComplaintTypeServiceImpl implements IComplaintTypeService {

	private static final String CP_COMPLAINTTYPE = "cp_complainttype";

	@Autowired
	private IComplaintTypeDao complaintTypeDao;

	@Autowired
	private IComplaintService complaintService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public void add(ComplaintType complaintType) {
		complaintTypeDao.save(complaintType);
	}

	private void findExist(ComplaintType complaintType) {
		if (StringUtils.isBlank(complaintType.getTypeCode()) || StringUtils.isBlank(complaintType.getTypeName())) {
			throw new CLException("b20004");
		}
		List<ComplaintType> findList = complaintTypeDao.findByCodeOrName(complaintType);

		// 插入数据验证
		if (findList != null && findList.size() > 0) {
			if (complaintType.getTypeId() == null) {
				throw new CLException("b20003");// 投诉类型数据重复
			} else {
				for (ComplaintType c : findList) {
					if (c.getTypeId() != complaintType.getTypeId()) {
						throw new CLException("b20003");
					}
				}
			}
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
					Integer complaintTypeId = complaintType.getTypeId();
					if (tenantId == null || complaintTypeId == null) {
						throw new CLException("b0002");
					}
					List<Complaint> complaintList = complaintService.findByComplaintTypeId(tenantId, complaintTypeId);
					if (complaintList != null && complaintList.size() > 0) {
						// 投诉类型被使用
						throw new CLException("b20006");
					}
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
			// 版本号变更
			dynamicEntityService.changeBOVersion(tenantId, CP_COMPLAINTTYPE);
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
